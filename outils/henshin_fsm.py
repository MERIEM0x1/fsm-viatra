"""
Definition unique des regles Henshin de minimisation d'automates (algorithme de Moore),
avec :
  - generation du fichier fsm_idm/minimize.henshin
  - simulateur reproduisant la semantique Henshin (LHS/RHS, NAC, LoopUnit, SequentialUnit)
    pour verifier le resultat sur les modeles de test sans Eclipse.

Usage :
  python henshin_fsm.py gen                      -> regenere ../fsm_idm/minimize.henshin
  python henshin_fsm.py run <in.fsm> <out.fsm>   -> minimise un modele (simulation)
  python henshin_fsm.py check <in.fsm>           -> compare avec une minimisation de reference
"""
import copy
import random
import re
import sys
import xml.etree.ElementTree as ET
from pathlib import Path

ECORE = "platform:/resource/fsm_idm/FiniteStateMachine.ecore"
NS_URI = "http://www.example.org/fsm"

# ---------------------------------------------------------------------------
# 1. Specification des regles
#    noeud : (nom, type, action, {attr: valeur}  ou  {attr: (avant, apres)})
#    arete : (source, reference, cible, action)      action : preserve|create|delete
#    nac   : liste de (noeuds, aretes) ; un noeud de NAC portant le nom d'un noeud
#            de la LHS est mappe sur celui-ci.
# ---------------------------------------------------------------------------
P, C, D = "preserve", "create", "delete"

RULES = [
    dict(
        name="initMarking",
        desc="Marque comme distinguables (distinguished=true) chaque couple (final, non final), "
             "dans les deux sens. NAC : le couple n'est pas deja marque.",
        nodes=[("A", "Automaton", P, {}),
               ("f", "State", P, {"isFinal": "true"}),
               ("n", "State", P, {"isFinal": "false"}),
               ("T1", "Tag", C, {"distinguished": "true"}),
               ("T2", "Tag", C, {"distinguished": "true"})],
        edges=[("A", "states", "f", P), ("A", "states", "n", P),
               ("A", "tags", "T1", C), ("T1", "firstState", "f", C), ("T1", "secondState", "n", C),
               ("A", "tags", "T2", C), ("T2", "firstState", "n", C), ("T2", "secondState", "f", C)],
        nacs=[([("T0", "Tag", {}), ("f", "State", {}), ("n", "State", {})],
               [("T0", "firstState", "f"), ("T0", "secondState", "n")])],
    ),
    dict(
        name="markEquivalentStates",
        desc="Cree un Tag non distingue (distinguished=false) pour chaque couple ordonne (p,q), p<>q, "
             "qui n'a pas encore de Tag : hypothese initiale 'p et q sont equivalents'.",
        nodes=[("A", "Automaton", P, {}), ("p", "State", P, {}), ("q", "State", P, {}),
               ("T", "Tag", C, {"distinguished": "false"})],
        edges=[("A", "states", "p", P), ("A", "states", "q", P),
               ("A", "tags", "T", C), ("T", "firstState", "p", C), ("T", "secondState", "q", C)],
        nacs=[([("T0", "Tag", {}), ("p", "State", {}), ("q", "State", {})],
               [("T0", "firstState", "p"), ("T0", "secondState", "q")])],
    ),
    dict(
        name="propagateMarking",
        injective=False,
        params=[("a", "EBoolean")],
        desc="Propagation (point fixe) : si p --a--> pn et q --a--> qn avec (pn,qn) distingue, "
             "alors (p,q) devient distingue. Matching non injectif (pn peut etre egal a p ou q).",
        nodes=[("p", "State", P, {}), ("q", "State", P, {}),
               ("pn", "State", P, {}), ("qn", "State", P, {}),
               ("tp", "Transition", P, {"garde": "a"}), ("tq", "Transition", P, {"garde": "a"}),
               ("T1", "Tag", P, {"distinguished": ("false", "true")}),
               ("T2", "Tag", P, {"distinguished": "true"})],
        edges=[("tp", "sourceState", "p", P), ("tp", "targetState", "pn", P),
               ("tq", "sourceState", "q", P), ("tq", "targetState", "qn", P),
               ("T1", "firstState", "p", P), ("T1", "secondState", "q", P),
               ("T2", "firstState", "pn", P), ("T2", "secondState", "qn", P)],
        nacs=[],
    ),
    dict(
        name="selectRepresenter",
        desc="Debut de mergeStates : elit l'etat p qui va remplacer tous ses etats equivalents "
             "(representer = true). p doit avoir au moins un equivalent q (Tag non distingue). "
             "Appliquee une fois par tour : quand plus aucun couple equivalent n'existe, elle echoue "
             "et la boucle de fusion s'arrete.",
        nodes=[("p", "State", P, {"representer": ("false", "true")}),
               ("q", "State", P, {"representer": "false"}),
               ("T", "Tag", P, {"distinguished": "false"})],
        edges=[("T", "firstState", "p", P), ("T", "secondState", "q", P)],
        nacs=[],
    ),
    dict(
        name="transferInitial",
        desc="Si un etat q equivalent au representant p est initial, p devient l'etat initial.",
        nodes=[("p", "State", P, {"representer": "true", "isInitial": ("false", "true")}),
               ("q", "State", P, {"representer": "false", "isInitial": ("true", "false")}),
               ("T", "Tag", P, {"distinguished": "false"})],
        edges=[("T", "firstState", "p", P), ("T", "secondState", "q", P)],
        nacs=[],
    ),
    dict(
        name="redirectTransitions",
        desc="Toute transition qui arrive sur un etat q equivalent au representant p est "
             "redirigee vers p.",
        nodes=[("p", "State", P, {"representer": "true"}), ("q", "State", P, {"representer": "false"}),
               ("T", "Tag", P, {"distinguished": "false"}), ("t", "Transition", P, {})],
        edges=[("T", "firstState", "p", P), ("T", "secondState", "q", P),
               ("t", "targetState", "q", D), ("t", "targetState", "p", C)],
        nacs=[],
    ),
    dict(
        name="deleteRedundantTransition",
        checkDangling=False,
        desc="Supprime les transitions sortantes d'un etat q equivalent au representant p "
             "(p possede deja les memes transitions, a equivalence pres).",
        nodes=[("A", "Automaton", P, {}), ("p", "State", P, {"representer": "true"}),
               ("q", "State", P, {"representer": "false"}),
               ("T", "Tag", P, {"distinguished": "false"}), ("t", "Transition", D, {})],
        edges=[("T", "firstState", "p", P), ("T", "secondState", "q", P),
               ("A", "transitions", "t", D), ("t", "sourceState", "q", D)],
        nacs=[],
    ),
    dict(
        name="deleteMergedState",
        checkDangling=False,
        params=[("pn", "EString"), ("qn", "EString")],
        desc="Supprime l'etat non representant q ; le nom du representant p recoit le nom de q "
             "(ex. S4 + S1 -> S4_S1).",
        nodes=[("A", "Automaton", P, {}),
               ("p", "State", P, {"representer": "true", "name": ("pn", "pn + '_' + qn")}),
               ("q", "State", D, {"representer": "false", "name": "qn"}),
               ("T", "Tag", P, {"distinguished": "false"})],
        edges=[("T", "firstState", "p", P), ("T", "secondState", "q", D), ("A", "states", "q", D)],
        nacs=[],
    ),
    dict(
        name="resetRepresenter",
        desc="Fin de mergeStates : remet representer a false sur le representant de la classe "
             "qui vient d'etre fusionnee.",
        nodes=[("p", "State", P, {"representer": ("true", "false")})],
        edges=[],
        nacs=[],
    ),
    dict(
        name="cleanTags",
        checkDangling=False,
        desc="Supprime tous les Tags (marques auxiliaires) apres la fusion.",
        nodes=[("A", "Automaton", P, {}), ("T", "Tag", D, {})],
        edges=[("A", "tags", "T", D)],
        nacs=[],
    ),
]

# Arbre des unites : regle = "nom" ; ("loop", nom, enfant) ; ("seq", nom, description, strict, [enfants])
def L(rule):
    return ("loop", "loop_" + rule, rule)


UNITS = ("seq", "Minimize", "Unite racine : minimisation complete d'un automate deterministe "
         "complet (seconde option de l'enonce : enchainement de Loop Units).", False, [
    L("initMarking"),
    L("markEquivalentStates"),
    L("propagateMarking"),
    ("loop", "loop_mergeStates",
     ("seq", "mergeStates", "Fusion d'une classe d'equivalence : election du representant, transfert "
      "de l'etat initial, redirection des transitions, suppression des etats non representants. "
      "Strict : echoue (et arrete loop_mergeStates) quand selectRepresenter ne trouve plus de couple "
      "equivalent.", True,
      ["selectRepresenter", L("transferInitial"), L("redirectTransitions"),
       L("deleteRedundantTransition"), L("deleteMergedState"), "resetRepresenter"])),
    L("cleanTags"),
])


REF_TYPE = {  # reference -> (classe proprietaire)
    "states": "Automaton", "transitions": "Automaton", "tags": "Automaton",
    "sourceState": "Transition", "targetState": "Transition",
    "firstState": "Tag", "secondState": "Tag",
}


def norm_attr(v):
    return v if isinstance(v, tuple) else (v, v)


# ---------------------------------------------------------------------------
# 2. Generation du fichier .henshin
# ---------------------------------------------------------------------------
class Ids:
    def __init__(self):
        self.n = 0

    def __call__(self):
        self.n += 1
        return f"_fsm{self.n:04d}"


def esc(s):
    return s.replace("&", "&amp;").replace("<", "&lt;").replace('"', "&quot;").replace("'", "&apos;")


def gen_graph(gid, name, nodes, edges, ids, indent):
    """nodes: list of (nom, type, attrs{f:v}); edges: list of (s, ref, t). Retourne (xml, {nom: id})."""
    nid = {n[0]: ids() for n in nodes}
    eid = [ids() for _ in edges]
    inc = {k: [] for k in nid}
    out = {k: [] for k in nid}
    for i, (s, _, t) in enumerate(edges):
        out[s].append(eid[i])
        inc[t].append(eid[i])
    sp = " " * indent
    x = [f'{sp}<{gid[0]} xmi:id="{gid[1]}" name="{name}">']
    for (nm, ty, attrs) in nodes:
        a = f' name="{nm}"'
        if inc[nm]:
            a += f' incoming="{" ".join(inc[nm])}"'
        if out[nm]:
            a += f' outgoing="{" ".join(out[nm])}"'
        x.append(f'{sp}  <nodes xmi:id="{nid[nm]}"{a}>')
        x.append(f'{sp}    <type href="{ECORE}#//{ty}"/>')
        for f, v in attrs.items():
            x.append(f'{sp}    <attributes xmi:id="{ids()}" value="{esc(v)}">')
            owner = "NamedElement" if f == "name" else ty
            x.append(f'{sp}      <type href="{ECORE}#//{owner}/{f}"/>')
            x.append(f'{sp}    </attributes>')
        x.append(f'{sp}  </nodes>')
    for i, (s, r, t) in enumerate(edges):
        x.append(f'{sp}  <edges xmi:id="{eid[i]}" source="{nid[s]}" target="{nid[t]}">')
        x.append(f'{sp}    <type href="{ECORE}#//{REF_TYPE[r]}/{r}"/>')
        x.append(f'{sp}  </edges>')
    return x, nid


def gen_henshin(path):
    ids = Ids()
    mod_id = ids()
    lines = ['<?xml version="1.0" encoding="UTF-8"?>',
             '<henshin:Module xmi:version="2.0" xmlns:xmi="http://www.omg.org/XMI" '
             'xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance" '
             'xmlns:ecore="http://www.eclipse.org/emf/2002/Ecore" '
             'xmlns:henshin="http://www.eclipse.org/emf/2011/Henshin" '
             f'xmi:id="{mod_id}" name="minimize" '
             'description="Minimisation d\'automates finis deterministes (algorithme de Moore / table de marquage)">',
             f'  <imports href="{ECORE}#/"/>']
    rule_id, loop_id, phase_id = {}, {}, {}
    rule_xml = []
    for r in RULES:
        rid = ids()
        rule_id[r["name"]] = rid
        a = f' xmi:id="{rid}" name="{r["name"]}" description="{esc(r["desc"])}"'
        if r.get("injective", True) is False:
            a += ' injectiveMatching="false"'
        if r.get("checkDangling", True) is False:
            a += ' checkDangling="false"'
        x = [f'  <units xsi:type="henshin:Rule"{a}>']
        for pn, pt in r.get("params", []):
            x.append(f'    <parameters xmi:id="{ids()}" name="{pn}" kind="VAR">')
            x.append(f'      <type xsi:type="ecore:EDataType" href="http://www.eclipse.org/emf/2002/Ecore#//{pt}"/>')
            x.append('    </parameters>')
        lhs_nodes = [(n, t, {f: norm_attr(v)[0] for f, v in at.items()}) for n, t, act, at in r["nodes"] if act != C]
        rhs_nodes = [(n, t, {f: norm_attr(v)[1] for f, v in at.items() if act != D}) for n, t, act, at in r["nodes"] if act != D]
        lhs_edges = [(s, f, t) for s, f, t, act in r["edges"] if act != C]
        rhs_edges = [(s, f, t) for s, f, t, act in r["edges"] if act != D]
        lid, rhid = ids(), ids()
        lx, lmap = gen_graph(("lhs", lid), "Lhs", lhs_nodes, lhs_edges, ids, 4)
        # NACs
        if r["nacs"]:
            formula = []
            nac_blocks = []
            for k, (nn, ne) in enumerate(r["nacs"]):
                nested = ids()
                cx, cmap = gen_graph(("conclusion", ids()), "Nac" if len(r["nacs"]) == 1 else f"Nac{k}", nn, ne, ids, 10)
                maps = [f'          <mappings xmi:id="{ids()}" origin="{lmap[n]}" image="{cmap[n]}"/>'
                        for n, _, _ in nn if n in lmap]
                nac_blocks.append((nested, cx, maps))
            if len(nac_blocks) > 1:
                raise NotImplementedError("une seule NAC par regle")
            nested, cx, maps = nac_blocks[0]
            formula = [f'      <formula xsi:type="henshin:Not" xmi:id="{ids()}">',
                       f'        <child xsi:type="henshin:NestedCondition" xmi:id="{nested}">']
            formula += cx + ['          </conclusion>'] + maps
            formula += ['        </child>', '      </formula>']
            lx += formula
        lx.append('    </lhs>')
        rx, rmap = gen_graph(("rhs", rhid), "Rhs", rhs_nodes, rhs_edges, ids, 4)
        rx.append('    </rhs>')
        x += lx + rx
        for n, _, act, _ in r["nodes"]:
            if act == P:
                x.append(f'    <mappings xmi:id="{ids()}" origin="{lmap[n]}" image="{rmap[n]}"/>')
        x.append('  </units>')
        rule_xml += x
    # unites (parcours de l'arbre UNITS)
    unit_xml = []

    def emit(u):
        if isinstance(u, str):
            return rule_id[u]
        uid = ids()
        if u[0] == "loop":
            child = emit(u[2])
            unit_xml.insert(0, f'  <units xsi:type="henshin:LoopUnit" xmi:id="{uid}" name="{u[1]}" subUnit="{child}"/>')
        else:
            kids = [emit(c) for c in u[4]]
            unit_xml.insert(0, f'  <units xsi:type="henshin:SequentialUnit" xmi:id="{uid}" name="{u[1]}" '
                               f'description="{esc(u[2])}" strict="{str(u[3]).lower()}" subUnits="{" ".join(kids)}"/>')
        return uid
    emit(UNITS)
    lines += unit_xml + rule_xml + ['</henshin:Module>', '']
    Path(path).write_text("\n".join(lines), encoding="utf-8")


# ---------------------------------------------------------------------------
# 3. Simulateur (semantique Henshin simplifiee mais fidele pour ces regles)
# ---------------------------------------------------------------------------
class Model:
    def __init__(self):
        self.objs = {}   # id -> dict(type, attrs, refs{f: [ids]})
        self.n = 0

    def new(self, ty, **attrs):
        self.n += 1
        oid = f"o{self.n}"
        defaults = {"State": {"isInitial": False, "isFinal": False, "representer": False, "name": ""},
                    "Tag": {"distinguished": False}, "Transition": {"garde": False, "name": ""},
                    "Automaton": {"name": ""}}[ty]
        a = dict(defaults)
        a.update(attrs)
        self.objs[oid] = {"type": ty, "attrs": a, "refs": {}}
        return oid

    def refs(self, o, f):
        return self.objs[o]["refs"].setdefault(f, [])

    def add(self, s, f, t):
        if t not in self.refs(s, f):
            self.refs(s, f).append(t)

    def remove_edge(self, s, f, t):
        if t in self.refs(s, f):
            self.refs(s, f).remove(t)

    def has(self, s, f, t):
        return t in self.objs[s]["refs"].get(f, [])

    def delete(self, o):
        del self.objs[o]
        for ob in self.objs.values():
            for f, l in ob["refs"].items():
                if o in l:
                    l.remove(o)

    def of_type(self, ty):
        return [o for o, d in self.objs.items() if d["type"] == ty]


def ev(expr, env):
    py = expr.replace("true", "True").replace("false", "False")
    return eval(py, {"__builtins__": {}}, dict(env))


def attr_ok(model, o, attrs, env, side=0):
    """attrs {f: v|(v_lhs,v_rhs)}; lie les parametres libres (VAR) au premier passage."""
    for f, v in attrs.items():
        v = norm_attr(v)[side]
        val = model.objs[o]["attrs"][f]
        if re.fullmatch(r"[A-Za-z_]\w*", v) and v not in ("true", "false"):
            if v in env:
                if env[v] != val:
                    return False
            else:
                env[v] = val
        else:
            if ev(v, env) != val:
                return False
    return True


def find_matches(model, nodes, edges, injective, fixed=None, env=None, first_only=False, exclude=()):
    fixed = dict(fixed or {})
    env = dict(env or {})
    todo = [n for n in nodes if n[0] not in fixed]
    res = []

    def edges_ok(m):
        for s, f, t in edges:
            if s in m and t in m and not model.has(m[s], f, m[t]):
                return False
        return True

    def rec(i, m, env):
        if first_only and res:
            return
        if i == len(todo):
            res.append((dict(m), dict(env)))
            return
        nm, ty, attrs = todo[i]
        used = set(m.values()) | set(exclude)
        for o in model.of_type(ty):
            if injective and o in used:
                continue
            e2 = dict(env)
            if not attr_ok(model, o, attrs, e2):
                continue
            m[nm] = o
            if edges_ok(m):
                rec(i + 1, m, e2)
            del m[nm]
    # attributs des noeuds deja fixes (NAC)
    for nm, ty, attrs in nodes:
        if nm in fixed and not attr_ok(model, fixed[nm], attrs, env):
            return []
    if not edges_ok(fixed):
        return []
    rec(0, fixed, env)
    return res


def rule_matches(model, r):
    inj = r.get("injective", True)
    lhs_nodes = [(n, t, at) for n, t, act, at in r["nodes"] if act != C]
    lhs_edges = [(s, f, t) for s, f, t, act in r["edges"] if act != C]
    out = []
    for m, env in find_matches(model, lhs_nodes, lhs_edges, inj):
        blocked = False
        for nn, ne in r["nacs"]:
            fixed = {n: m[n] for n, _, _ in nn if n in m}
            # comme Henshin : en matching injectif, les noeuds de la NAC ne peuvent pas
            # reprendre l'image d'un noeud de la LHS qui ne leur est pas mappe
            excl = {o for n, o in m.items() if n not in fixed} if inj else ()
            if find_matches(model, nn, ne, inj, fixed=fixed, env=env, first_only=True, exclude=excl):
                blocked = True
                break
        if not blocked:
            out.append((m, env))
    return out


def apply(model, r, m, env):
    m = dict(m)
    for s, f, t, act in r["edges"]:
        if act == D:
            model.remove_edge(m[s], f, m[t])
    for n, ty, act, at in r["nodes"]:
        if act == D:
            model.delete(m[n])
    for n, ty, act, at in r["nodes"]:
        if act == C:
            m[n] = model.new(ty)
    for n, ty, act, at in r["nodes"]:
        if act == D:
            continue
        for f, v in at.items():
            model.objs[m[n]]["attrs"][f] = ev(norm_attr(v)[1], env)
    for s, f, t, act in r["edges"]:
        if act == C:
            model.add(m[s], f, m[t])


def exec_unit(model, u, rng, counts, byname):
    if isinstance(u, str):
        ms = rule_matches(model, byname[u])
        if not ms:
            return False
        m, env = rng.choice(ms)
        apply(model, byname[u], m, env)
        counts[u] = counts.get(u, 0) + 1
        return True
    if u[0] == "loop":
        for _ in range(100000):
            if not exec_unit(model, u[2], rng, counts, byname):
                return True
        raise RuntimeError("boucle infinie : " + u[1])
    snap = (copy.deepcopy(model.objs), model.n, dict(counts))
    for c in u[4]:
        if not exec_unit(model, c, rng, counts, byname) and u[3]:
            model.objs, model.n = copy.deepcopy(snap[0]), snap[1]
            counts.clear(); counts.update(snap[2])
            return False
    return True


def minimize(model, seed=0):
    rng = random.Random(seed)
    byname = {r["name"]: r for r in RULES}
    counts = {r["name"]: 0 for r in RULES}
    exec_unit(model, UNITS, rng, counts, byname)
    return list(counts.items())


# ---------------------------------------------------------------------------
# 4. Lecture / ecriture des modeles .fsm (XMI)
# ---------------------------------------------------------------------------
def load_fsm(path):
    root = ET.parse(path).getroot()
    m = Model()
    a = m.new("Automaton", name=root.get("name", ""))
    sts = []
    for s in root.findall("states"):
        sts.append(m.new("State", name=s.get("name"), isInitial=s.get("isInitial") == "true",
                         isFinal=s.get("isFinal") == "true"))
        m.add(a, "states", sts[-1])
    idx = lambda ref: int(ref.split(".")[-1])
    for t in root.findall("transitions"):
        o = m.new("Transition", name=t.get("name"), garde=t.get("garde") == "true")
        m.add(a, "transitions", o)
        m.add(o, "sourceState", sts[idx(t.get("sourceState"))])
        m.add(o, "targetState", sts[idx(t.get("targetState"))])
    return m, a


def save_fsm(model, a, path, name=None):
    sts = model.refs(a, "states")
    trs = model.refs(a, "transitions")
    si = {s: i for i, s in enumerate(sts)}
    ti = {t: i for i, t in enumerate(trs)}
    nm = name or model.objs[a]["attrs"]["name"]
    x = ['<?xml version="1.0" encoding="UTF-8"?>',
         f'<fsm:Automaton xmi:version="2.0" xmlns:xmi="http://www.omg.org/XMI" xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance" xmlns:fsm="{NS_URI}" xsi:schemaLocation="{NS_URI} ../FiniteStateMachine.ecore" name="{nm}">']
    for s in sts:
        at = model.objs[s]["attrs"]
        out = [t for t in trs if model.refs(t, "sourceState") == [s]]
        extra = (' isInitial="true"' if at["isInitial"] else "") + (' isFinal="true"' if at["isFinal"] else "")
        og = f' outgoingTransitions="{" ".join("//@transitions.%d" % ti[t] for t in out)}"' if out else ""
        x.append(f'  <states name="{at["name"]}"{extra}{og}/>')
    for t in trs:
        at = model.objs[t]["attrs"]
        s = model.refs(t, "sourceState")[0]
        d = model.refs(t, "targetState")[0]
        x.append(f'  <transitions name="{at["name"]}" garde="{str(at["garde"]).lower()}" '
                 f'sourceState="//@states.{si[s]}" targetState="//@states.{si[d]}"/>')
    x.append('</fsm:Automaton>')
    Path(path).write_text("\n".join(x) + "\n", encoding="utf-8")


def describe(model, a):
    lines = []
    for s in model.refs(a, "states"):
        at = model.objs[s]["attrs"]
        flags = ("I" if at["isInitial"] else "-") + ("F" if at["isFinal"] else "-")
        lines.append(f"  {at['name']:<12} [{flags}]")
    for t in model.refs(a, "transitions"):
        at = model.objs[t]["attrs"]
        s = model.objs[model.refs(t, "sourceState")[0]]["attrs"]["name"]
        d = model.objs[model.refs(t, "targetState")[0]]["attrs"]["name"]
        lines.append(f"  {at['name']:<4}: {s} --{str(at['garde']).lower()}--> {d}")
    return "\n".join(lines)


# Minimisation de reference (Moore classique) pour verifier le simulateur
def reference_classes(model, a):
    sts = model.refs(a, "states")
    delta = {}
    for t in model.refs(a, "transitions"):
        delta[(model.refs(t, "sourceState")[0], model.objs[t]["attrs"]["garde"])] = model.refs(t, "targetState")[0]
    part = {s: model.objs[s]["attrs"]["isFinal"] for s in sts}
    while True:
        sig = {s: (part[s], part[delta[(s, False)]], part[delta[(s, True)]]) for s in sts}
        ids_ = {v: i for i, v in enumerate(sorted(set(sig.values()), key=str))}
        new = {s: ids_[sig[s]] for s in sts}
        if len(set(new.values())) == len(set(part.values())):
            break
        part = new
    classes = {}
    for s in sts:
        classes.setdefault(part[s], set()).add(model.objs[s]["attrs"]["name"])
    return sorted(sorted(c) for c in classes.values())


if __name__ == "__main__":
    here = Path(__file__).resolve().parent
    cmd = sys.argv[1] if len(sys.argv) > 1 else "gen"
    if cmd == "gen":
        out = here.parent / "fsm_idm" / "minimize.henshin"
        gen_henshin(out)
        print("ecrit :", out)
    elif cmd == "run":
        m, a = load_fsm(sys.argv[2])
        print("AVANT :\n" + describe(m, a))
        trace = minimize(m)
        print("Applications des regles :", ", ".join(f"{n} x{k}" for n, k in trace))
        print("APRES :\n" + describe(m, a))
        print("Tags restants :", len(m.of_type("Tag")))
        save_fsm(m, a, sys.argv[3], name=m.objs[a]["attrs"]["name"] + "_minimise")
        print("ecrit :", sys.argv[3])
    elif cmd == "check":
        ok = True
        for seed in range(25):
            m, a = load_fsm(sys.argv[2])
            ref = reference_classes(m, a)
            minimize(m, seed)
            names = sorted(sorted(model_name.split("_")) for model_name in
                           (m.objs[s]["attrs"]["name"] for s in m.refs(a, "states")))
            if names != ref or m.of_type("Tag"):
                ok = False
                print("ECHEC seed", seed, names, ref)
        print(sys.argv[2], "reference :", ref, "->", "OK (25 ordres d'application aleatoires)" if ok else "KO")
