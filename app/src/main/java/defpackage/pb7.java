package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class pb7 implements ka7 {
    public ad7 b;
    public final /* synthetic */ rb7 d;
    public boolean a = true;
    public b66 c = ro3.q0;

    public pb7(rb7 rb7Var) {
        this.d = rb7Var;
    }

    @Override // defpackage.ka7
    public final void a() {
        f();
    }

    @Override // defpackage.ka7
    public final void d(long j, b66 b66Var) {
        long j2;
        tc7 tc7VarD;
        tc7 tc7VarD2;
        rb7 rb7Var = this.d;
        ji5 ji5Var = rb7Var.q;
        if (rb7Var.k() && ((ai3) ji5Var.getValue()) == null) {
            ji5Var.setValue(ai3.W);
            rb7Var.s = -1;
            this.a = true;
            this.c = b66Var;
            rb7Var.o();
            hb4 hb4Var = rb7Var.d;
            if (hb4Var == null || (tc7VarD2 = hb4Var.d()) == null || !tc7VarD2.c(j)) {
                j2 = j;
                hb4 hb4Var2 = rb7Var.d;
                if (hb4Var2 != null && (tc7VarD = hb4Var2.d()) != null) {
                    int iK = rb7Var.b.k(tc7VarD.b(j2, true));
                    ac7 ac7VarE = rb7.e(rb7Var.n().a, faa.a(iK, iK));
                    rb7Var.h(false);
                    ni3 ni3Var = rb7Var.j;
                    if (ni3Var != null) {
                        ((yl5) ni3Var).a(0);
                    }
                    rb7Var.c.n(ac7VarE);
                    rb7Var.v = new ad7(ac7VarE.b);
                }
                this.a = false;
            } else {
                if (rb7Var.n().a.V.length() == 0) {
                    return;
                }
                rb7Var.h(false);
                long jC = rb7.c(rb7Var, ac7.a(rb7Var.n(), null, ad7.b, 5), j, true, false, this.c, true, new oi3(0));
                j2 = j;
                rb7Var.o = new ad7(jC);
                this.b = new ad7(jC);
            }
            rb7Var.q(ci3.U);
            rb7Var.n = j2;
            rb7Var.r.setValue(new p95(j2));
            rb7Var.p = 0L;
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0096  */
    /* JADX WARN: Code duplicated, block: B:23:0x009a  */
    /* JADX WARN: Code duplicated, block: B:24:0x00a1  */
    @Override // defpackage.ka7
    public final void e(long j) {
        tc7 tc7VarD;
        ad7 ad7Var;
        int iB;
        long jC;
        rb7 rb7Var = this.d;
        if (!rb7Var.k() || rb7Var.n().a.V.length() == 0) {
            return;
        }
        rb7Var.p = p95.h(rb7Var.p, j);
        hb4 hb4Var = rb7Var.d;
        if (hb4Var != null && (tc7VarD = hb4Var.d()) != null) {
            rb7Var.r.setValue(new p95(p95.h(rb7Var.n, rb7Var.p)));
            if (rb7Var.o == null) {
                p95 p95VarI = rb7Var.i();
                p95VarI.getClass();
                if (tc7VarD.c(p95VarI.a)) {
                    ad7Var = rb7Var.o;
                    if (ad7Var != null) {
                        iB = (int) (ad7Var.a >> 32);
                    } else {
                        iB = tc7VarD.b(rb7Var.n, false);
                    }
                    p95 p95VarI2 = rb7Var.i();
                    p95VarI2.getClass();
                    int iB2 = tc7VarD.b(p95VarI2.a, false);
                    if (rb7Var.o != null && iB == iB2) {
                        return;
                    }
                    ac7 ac7VarN = rb7Var.n();
                    p95 p95VarI3 = rb7Var.i();
                    p95VarI3.getClass();
                    jC = rb7.c(rb7Var, ac7VarN, p95VarI3.a, false, false, this.c, true, new oi3(9));
                } else {
                    int iK = rb7Var.b.k(tc7VarD.b(rb7Var.n, true));
                    s95 s95Var = rb7Var.b;
                    p95 p95VarI4 = rb7Var.i();
                    p95VarI4.getClass();
                    b66 b66Var = iK == s95Var.k(tc7VarD.b(p95VarI4.a, true)) ? ro3.q0 : ro3.r0;
                    ac7 ac7VarN2 = rb7Var.n();
                    p95 p95VarI5 = rb7Var.i();
                    p95VarI5.getClass();
                    jC = rb7.c(rb7Var, ac7VarN2, p95VarI5.a, false, false, b66Var, true, new oi3(9));
                }
            } else {
                ad7Var = rb7Var.o;
                if (ad7Var != null) {
                    iB = (int) (ad7Var.a >> 32);
                } else {
                    iB = tc7VarD.b(rb7Var.n, false);
                }
                p95 p95VarI6 = rb7Var.i();
                p95VarI6.getClass();
                int iB3 = tc7VarD.b(p95VarI6.a, false);
                if (rb7Var.o != null) {
                }
                ac7 ac7VarN3 = rb7Var.n();
                p95 p95VarI7 = rb7Var.i();
                p95VarI7.getClass();
                jC = rb7.c(rb7Var, ac7VarN3, p95VarI7.a, false, false, this.c, true, new oi3(9));
            }
            this.b = new ad7(jC);
            if (!ad7.a(jC, rb7Var.o)) {
                this.a = false;
            }
        }
        rb7Var.t(false);
    }

    public final void f() {
        rb7 rb7Var = this.d;
        rb7Var.q.setValue(null);
        rb7Var.r.setValue(null);
        this.c = ro3.q0;
        rb7Var.t(true);
        ad7 ad7Var = this.b;
        boolean zC = ad7.c(ad7Var != null ? ad7Var.a : rb7Var.n().b);
        rb7Var.q(zC ? ci3.W : ci3.V);
        hb4 hb4Var = rb7Var.d;
        if (hb4Var != null) {
            hb4Var.m.setValue(Boolean.valueOf(!zC && s9a.d(rb7Var, true)));
        }
        hb4 hb4Var2 = rb7Var.d;
        if (hb4Var2 != null) {
            hb4Var2.n.setValue(Boolean.valueOf(!zC && s9a.d(rb7Var, false)));
        }
        hb4 hb4Var3 = rb7Var.d;
        if (hb4Var3 != null) {
            hb4Var3.o.setValue(Boolean.valueOf(zC && s9a.d(rb7Var, true)));
        }
        if (this.a) {
            rb7.b(rb7Var, rb7Var.o);
        }
        rb7Var.o = null;
    }

    @Override // defpackage.ka7
    public final void onCancel() {
        f();
    }

    @Override // defpackage.ka7
    public final void b() {
    }

    @Override // defpackage.ka7
    public final void c() {
    }
}
