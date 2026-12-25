package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class l1a {
    public static final ma3 a(ma3 ma3Var) {
        if (ma3Var == null) {
            ma3Var = null;
        }
        if (ma3Var != null) {
            return ma3Var;
        }
        al1.b("Inconsistent composition");
        ev2.q();
        return null;
    }

    public static p8 b(int i) {
        Object next;
        Iterator it = p8.b.iterator();
        while (it.hasNext()) {
            next = it.next();
            if (((p8) next).a == i) {
                return (p8) next;
            }
        }
        next = null;
        return (p8) next;
    }

    public static final k56 c(sc7 sc7Var, int i) {
        rc7 rc7Var = sc7Var.a;
        vv4 vv4Var = sc7Var.b;
        if (rc7Var.a.V.length() != 0) {
            int iD = vv4Var.d(i);
            if ((i != 0 && iD == vv4Var.d(i - 1)) || (i != rc7Var.a.V.length() && iD == vv4Var.d(i + 1))) {
                return sc7Var.a(i);
            }
        }
        return sc7Var.h(i);
    }
}
