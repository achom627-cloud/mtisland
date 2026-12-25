package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class nb7 implements ka7 {
    public final /* synthetic */ rb7 a;

    public nb7(rb7 rb7Var) {
        this.a = rb7Var;
    }

    @Override // defpackage.ka7
    public final void a() {
        rb7 rb7Var = this.a;
        rb7Var.q.setValue(null);
        rb7Var.r.setValue(null);
    }

    @Override // defpackage.ka7
    public final void b() {
        rb7 rb7Var = this.a;
        rb7Var.q.setValue(null);
        rb7Var.r.setValue(null);
    }

    @Override // defpackage.ka7
    public final void d(long j, b66 b66Var) {
        tc7 tc7VarD;
        rb7 rb7Var = this.a;
        long jA = jk6.a(rb7Var.l(true));
        hb4 hb4Var = rb7Var.d;
        if (hb4Var == null || (tc7VarD = hb4Var.d()) == null) {
            return;
        }
        long jE = tc7VarD.e(jA);
        rb7Var.n = jE;
        rb7Var.r.setValue(new p95(jE));
        rb7Var.p = 0L;
        rb7Var.q.setValue(ai3.U);
        rb7Var.t(false);
    }

    @Override // defpackage.ka7
    public final void e(long j) {
        tc7 tc7VarD;
        ni3 ni3Var;
        rb7 rb7Var = this.a;
        rb7Var.p = p95.h(rb7Var.p, j);
        hb4 hb4Var = rb7Var.d;
        if (hb4Var == null || (tc7VarD = hb4Var.d()) == null) {
            return;
        }
        rb7Var.r.setValue(new p95(p95.h(rb7Var.n, rb7Var.p)));
        s95 s95Var = rb7Var.b;
        p95 p95VarI = rb7Var.i();
        p95VarI.getClass();
        int iK = s95Var.k(tc7VarD.b(p95VarI.a, true));
        long jA = faa.a(iK, iK);
        if (ad7.b(jA, rb7Var.n().b)) {
            return;
        }
        hb4 hb4Var2 = rb7Var.d;
        if ((hb4Var2 == null || ((Boolean) hb4Var2.q.getValue()).booleanValue()) && (ni3Var = rb7Var.j) != null) {
            ((yl5) ni3Var).a(9);
        }
        rb7Var.c.n(rb7.e(rb7Var.n().a, jA));
        rb7Var.v = new ad7(jA);
    }

    @Override // defpackage.ka7
    public final void c() {
    }

    @Override // defpackage.ka7
    public final void onCancel() {
    }
}
