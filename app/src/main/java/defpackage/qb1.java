package defpackage;

import java.util.ArrayList;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class qb1 {
    public final String a;
    public final ArrayList b = new ArrayList();
    public final HashSet c = new HashSet();
    public final ArrayList d = new ArrayList();
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();

    public qb1(String str) {
        this.a = str;
    }

    public static void a(qb1 qb1Var, String str, rl6 rl6Var) {
        qb1Var.getClass();
        rl6Var.getClass();
        if (!qb1Var.c.add(str)) {
            StringBuilder sbN = uq1.n("Element with name '", str, "' is already registered in ");
            sbN.append(qb1Var.a);
            throw new IllegalArgumentException(sbN.toString().toString());
        }
        qb1Var.b.add(str);
        qb1Var.d.add(rl6Var);
        qb1Var.e.add(kr2.U);
        qb1Var.f.add(false);
    }
}
