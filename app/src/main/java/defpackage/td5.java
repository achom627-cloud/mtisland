package defpackage;

import android.util.ArrayMap;
import java.util.Collections;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public class td5 implements zl1 {
    public static final qg V;
    public static final td5 W;
    public final TreeMap U;

    static {
        qg qgVar = new qg(6);
        V = qgVar;
        W = new td5(new TreeMap(qgVar));
    }

    public td5(TreeMap treeMap) {
        this.U = treeMap;
    }

    public static td5 d(zl1 zl1Var) {
        if (td5.class.equals(zl1Var.getClass())) {
            return (td5) zl1Var;
        }
        TreeMap treeMap = new TreeMap(V);
        for (fw fwVar : zl1Var.f()) {
            Set<yl1> setI = zl1Var.i(fwVar);
            ArrayMap arrayMap = new ArrayMap();
            for (yl1 yl1Var : setI) {
                arrayMap.put(yl1Var, zl1Var.j(fwVar, yl1Var));
            }
            treeMap.put(fwVar, arrayMap);
        }
        return new td5(treeMap);
    }

    @Override // defpackage.zl1
    public final boolean a(fw fwVar) {
        return this.U.containsKey(fwVar);
    }

    @Override // defpackage.zl1
    public final yl1 b(fw fwVar) {
        Map map = (Map) this.U.get(fwVar);
        if (map != null) {
            return (yl1) Collections.min(map.keySet());
        }
        e83.y(fwVar, "Option does not exist: ");
        return null;
    }

    @Override // defpackage.zl1
    public final Object c(fw fwVar, Object obj) {
        Map map = (Map) this.U.get(fwVar);
        return map == null ? obj : map.get((yl1) Collections.min(map.keySet()));
    }

    @Override // defpackage.zl1
    public final Set f() {
        return Collections.unmodifiableSet(this.U.keySet());
    }

    @Override // defpackage.zl1
    public final Object h(fw fwVar) {
        Map map = (Map) this.U.get(fwVar);
        if (map != null) {
            return map.get((yl1) Collections.min(map.keySet()));
        }
        e83.y(fwVar, "Option does not exist: ");
        return null;
    }

    @Override // defpackage.zl1
    public final Set i(fw fwVar) {
        Map map = (Map) this.U.get(fwVar);
        return map == null ? Collections.EMPTY_SET : Collections.unmodifiableSet(map.keySet());
    }

    @Override // defpackage.zl1
    public final Object j(fw fwVar, yl1 yl1Var) {
        Map map = (Map) this.U.get(fwVar);
        if (map == null) {
            e83.y(fwVar, "Option does not exist: ");
            return null;
        }
        if (map.containsKey(yl1Var)) {
            return map.get(yl1Var);
        }
        e83.w("Option does not exist: ", fwVar, " with priority=", yl1Var);
        return null;
    }

    @Override // defpackage.zl1
    public final void k(d11 d11Var) {
        for (Map.Entry entry : this.U.tailMap(new fw("camera2.captureRequest.option.", Void.class, null)).entrySet()) {
            if (!((fw) entry.getKey()).a.startsWith("camera2.captureRequest.option.")) {
                return;
            }
            fw fwVar = (fw) entry.getKey();
            e11 e11Var = (e11) d11Var.V;
            zl1 zl1Var = (zl1) d11Var.W;
            fwVar.getClass();
            e11Var.V.q(fwVar, zl1Var.b(fwVar), zl1Var.h(fwVar));
        }
    }
}
