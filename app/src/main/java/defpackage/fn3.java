package defpackage;

import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class fn3 {
    public final LinkedHashMap a = new LinkedHashMap();
    public final LinkedHashMap b = new LinkedHashMap();
    public final LinkedHashMap c = new LinkedHashMap();
    public z83 d = new an3(1);
    public boolean e = true;
    public boolean f = true;

    public fn3() {
        int i = qm5.a;
    }

    public final void a(pn3 pn3Var, z83 z83Var) {
        pn3Var.getClass();
        pu key = pn3Var.getKey();
        LinkedHashMap linkedHashMap = this.b;
        linkedHashMap.put(pn3Var.getKey(), new xt1((z83) linkedHashMap.get(key), z83Var, 1));
        pu key2 = pn3Var.getKey();
        LinkedHashMap linkedHashMap2 = this.a;
        if (linkedHashMap2.containsKey(key2)) {
            return;
        }
        linkedHashMap2.put(pn3Var.getKey(), new ip1(22, pn3Var));
    }
}
