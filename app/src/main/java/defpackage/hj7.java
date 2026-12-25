package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class hj7 implements wn1, w00 {
    public final boolean a;
    public final ArrayList b = new ArrayList();
    public final int c;
    public final g13 d;
    public final g13 e;
    public final g13 f;

    public hj7(a10 a10Var, qp6 qp6Var) {
        this.a = qp6Var.e;
        this.c = qp6Var.a;
        g13 g13VarE = qp6Var.b.e();
        this.d = g13VarE;
        g13 g13VarE2 = qp6Var.c.e();
        this.e = g13VarE2;
        g13 g13VarE3 = qp6Var.d.e();
        this.f = g13VarE3;
        a10Var.d(g13VarE);
        a10Var.d(g13VarE2);
        a10Var.d(g13VarE3);
        g13VarE.a(this);
        g13VarE2.a(this);
        g13VarE3.a(this);
    }

    @Override // defpackage.w00
    public final void b() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.b;
            if (i >= arrayList.size()) {
                return;
            }
            ((w00) arrayList.get(i)).b();
            i++;
        }
    }

    public final void d(w00 w00Var) {
        this.b.add(w00Var);
    }

    @Override // defpackage.wn1
    public final void c(List list, List list2) {
    }
}
