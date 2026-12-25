package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public interface sd8 {
    /* JADX WARN: Code duplicated, block: B:7:0x0010  */
    default void d(dd8 dd8Var, List list, List list2) {
        boolean z;
        if (list != null) {
            if (list.size() == dd8Var.b.b0) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        jx8 jx8Var = dd8Var.b;
        jx8 jx8Var2 = dd8Var.c;
        c89.f(jx8Var.b0, "Incorrect number of required labels provided. Expected: %s", z);
        c89.f(jx8Var2.b0, "Incorrect number of optional labels provided. Expected: %s", list2 != null && list2.size() == jx8Var2.b0);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0010  */
    default void k(dd8 dd8Var, long j, List list, List list2) {
        boolean z;
        if (list != null) {
            if (list.size() == dd8Var.b.b0) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        jx8 jx8Var = dd8Var.b;
        jx8 jx8Var2 = dd8Var.c;
        c89.f(jx8Var.b0, "Incorrect number of required labels provided. Expected: %s", z);
        c89.f(jx8Var2.b0, "Incorrect number of optional labels provided. Expected: %s", list2 != null && list2.size() == jx8Var2.b0);
    }
}
