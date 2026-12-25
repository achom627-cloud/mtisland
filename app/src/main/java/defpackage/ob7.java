package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ob7 implements ka7 {
    public final /* synthetic */ rb7 a;
    public final /* synthetic */ boolean b;

    public ob7(rb7 rb7Var, boolean z) {
        this.a = rb7Var;
        this.b = z;
    }

    @Override // defpackage.ka7
    public final void a() {
        rb7 rb7Var = this.a;
        rb7Var.q.setValue(null);
        rb7Var.r.setValue(null);
        rb7Var.t(true);
    }

    @Override // defpackage.ka7
    public final void b() {
        rb7 rb7Var = this.a;
        rb7Var.q.setValue(null);
        rb7Var.r.setValue(null);
        rb7Var.t(true);
    }

    @Override // defpackage.ka7
    public final void c() {
        tc7 tc7VarD;
        boolean z = this.b;
        ai3 ai3Var = z ? ai3.V : ai3.W;
        rb7 rb7Var = this.a;
        rb7Var.q.setValue(ai3Var);
        long jA = jk6.a(rb7Var.l(z));
        hb4 hb4Var = rb7Var.d;
        if (hb4Var == null || (tc7VarD = hb4Var.d()) == null) {
            return;
        }
        long jE = tc7VarD.e(jA);
        rb7Var.n = jE;
        rb7Var.r.setValue(new p95(jE));
        rb7Var.p = 0L;
        rb7Var.s = -1;
        hb4 hb4Var2 = rb7Var.d;
        if (hb4Var2 != null) {
            hb4Var2.q.setValue(Boolean.TRUE);
        }
        rb7Var.t(false);
    }

    @Override // defpackage.ka7
    public final void e(long j) {
        rb7 rb7Var = this.a;
        long jH = p95.h(rb7Var.p, j);
        rb7Var.p = jH;
        rb7Var.r.setValue(new p95(p95.h(rb7Var.n, jH)));
        ac7 ac7VarN = rb7Var.n();
        p95 p95VarI = rb7Var.i();
        p95VarI.getClass();
        rb7.c(rb7Var, ac7VarN, p95VarI.a, false, this.b, ro3.t0, true, new oi3(9));
        rb7Var.t(false);
    }

    @Override // defpackage.ka7
    public final void d(long j, b66 b66Var) {
    }

    @Override // defpackage.ka7
    public final void onCancel() {
    }
}
