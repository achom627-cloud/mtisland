package defpackage;

import android.util.ArrayMap;
import java.util.Collections;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class zx4 extends td5 {
    public static zx4 e() {
        return new zx4(new TreeMap(td5.V));
    }

    public static zx4 g(zl1 zl1Var) {
        TreeMap treeMap = new TreeMap(td5.V);
        for (fw fwVar : zl1Var.f()) {
            Set<yl1> setI = zl1Var.i(fwVar);
            ArrayMap arrayMap = new ArrayMap();
            for (yl1 yl1Var : setI) {
                arrayMap.put(yl1Var, zl1Var.j(fwVar, yl1Var));
            }
            treeMap.put(fwVar, arrayMap);
        }
        return new zx4(treeMap);
    }

    public final void q(fw fwVar, yl1 yl1Var, Object obj) {
        yl1 yl1Var2;
        TreeMap treeMap = this.U;
        Map map = (Map) treeMap.get(fwVar);
        if (map == null) {
            ArrayMap arrayMap = new ArrayMap();
            treeMap.put(fwVar, arrayMap);
            arrayMap.put(yl1Var, obj);
            return;
        }
        yl1 yl1Var3 = (yl1) Collections.min(map.keySet());
        if (Objects.equals(map.get(yl1Var3), obj) || yl1Var3 != (yl1Var2 = yl1.W) || yl1Var != yl1Var2) {
            map.put(yl1Var, obj);
            return;
        }
        StringBuilder sb = new StringBuilder("Option values conflicts: ");
        sb.append(fwVar.a);
        sb.append(", existing value (");
        sb.append(yl1Var3);
        Object obj2 = map.get(yl1Var3);
        sb.append(")=");
        sb.append(obj2);
        sb.append(", conflicting (");
        sb.append(yl1Var);
        sb.append(")=");
        sb.append(obj);
        throw new IllegalArgumentException(sb.toString());
    }

    public final void r(fw fwVar, Object obj) {
        q(fwVar, yl1.X, obj);
    }

    public final void u(fw fwVar) {
        this.U.remove(fwVar);
    }
}
