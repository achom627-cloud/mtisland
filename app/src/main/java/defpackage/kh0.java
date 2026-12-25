package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public interface kh0 {
    static eb2 g(fi0 fi0Var, p8 p8Var, q8 q8Var, cy cyVar, List list, List list2, List list3, int i) {
        p8 p8Var2 = (i & 1) != 0 ? null : p8Var;
        q8 q8Var2 = (i & 2) != 0 ? null : q8Var;
        cy cyVar2 = (i & 4) != 0 ? null : cyVar;
        List list4 = (i & 8) != 0 ? null : list;
        List list5 = (i & 16) != 0 ? null : list2;
        List list6 = (i & 32) != 0 ? null : list3;
        if (!fi0Var.U.a()) {
            return tp1.a(fi0Var.W, p8Var2, q8Var2, cyVar2, null, list4, list5, list6, 8);
        }
        ev2.p("Cannot call update3A on ", fi0Var, " after close.");
        return null;
    }
}
