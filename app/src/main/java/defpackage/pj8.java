package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class pj8 implements Runnable {
    public final /* synthetic */ int U;
    public final /* synthetic */ x8a V;

    public /* synthetic */ pj8(x8a x8aVar, int i) {
        this.U = i;
        this.V = x8aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = 2;
        switch (this.U) {
            case 0:
                x8a x8aVar = this.V;
                rj8 rj8Var = (rj8) x8aVar.X;
                rj8Var.A = null;
                if (rj8Var.x == null) {
                    nj8 nj8Var = (nj8) x8aVar.W;
                    if (rj8Var.u == nj8Var) {
                        rj8Var.v = nj8Var;
                        rj8Var.u = null;
                        rj8Var.m.t();
                        rj8Var.i(db8.V);
                        String strB = x8a.B(rj8Var.m.t());
                        String str = (String) rj8Var.m.t().a.get(rb8.e);
                        if (str == null) {
                            str = "";
                        }
                        String strA = x8a.A((ke8) rj8Var.m.t().a.get(vx9.a));
                        String str2 = rj8Var.z;
                        sd8 sd8Var = rj8Var.y.a;
                        dd8 dd8Var = wn8.c;
                        jx8 jx8VarQ = nw8.q(str2);
                        Object[] objArr = {strB, str};
                        m89.j(2, objArr);
                        sd8Var.d(dd8Var, jx8VarQ, nw8.r(2, objArr));
                        dd8 dd8Var2 = wn8.e;
                        jx8 jx8VarQ2 = nw8.q(str2);
                        Object[] objArr2 = {strA, strB, str};
                        m89.j(3, objArr2);
                        sd8Var.k(dd8Var2, 1L, jx8VarQ2, nw8.r(3, objArr2));
                    }
                } else {
                    c89.k("Unexpected non-null activeTransport", rj8Var.v == null);
                    ((nj8) x8aVar.W).b(rj8Var.x);
                }
                break;
            default:
                x8a x8aVar2 = this.V;
                rj8 rj8Var2 = (rj8) x8aVar2.X;
                rj8Var2.s.remove((nj8) x8aVar2.W);
                if (rj8Var2.w.a == db8.Y && rj8Var2.s.isEmpty()) {
                    jj8 jj8Var = new jj8(rj8Var2, i);
                    we8 we8Var = rj8Var2.l;
                    we8Var.b(jj8Var);
                    we8Var.a();
                    break;
                }
                break;
        }
    }
}
