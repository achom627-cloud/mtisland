package defpackage;

import android.os.Trace;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class zt extends zg5 implements c36 {
    public static final zl o0 = new zl(9);
    public o40 b0;
    public boolean c0;
    public t04 d0;
    public gr1 f0;
    public bu j0;
    public tt k0;
    public final tz6 l0;
    public final tz6 m0;
    public final g06 n0;
    public final ji5 Z = a5a.k(null);
    public float a0 = 1.0f;
    public long e0 = 9205357640488583168L;
    public z83 g0 = o0;
    public zo1 h0 = yo1.b;
    public int i0 = 1;

    public zt(tt ttVar) {
        this.k0 = ttVar;
        this.l0 = ws9.a(ttVar);
        tz6 tz6VarA = ws9.a(ut.a);
        this.m0 = tz6VarA;
        this.n0 = pz9.b(tz6VarA);
    }

    public static final ct3 k(zt ztVar, ct3 ct3Var, boolean z) {
        zs3 zs3VarA = ct3.a(ct3Var);
        zs3VarA.d = new fw3(13, ct3Var, ztVar);
        bt3 bt3Var = ct3Var.s;
        if (bt3Var.g == null) {
            zs3VarA.l = pt6.a;
        }
        if (bt3Var.h == null) {
            zo1 zo1Var = ztVar.h0;
            int i = vq7.b;
            zs3VarA.m = (oz3.d(zo1Var, yo1.b) || oz3.d(zo1Var, yo1.d)) ? kb6.V : kb6.U;
        }
        if (bt3Var.i == null) {
            zs3VarA.n = rr5.V;
        }
        if (z) {
            gr2 gr2Var = gr2.U;
            zs3VarA.f = gr2Var;
            zs3VarA.g = gr2Var;
            zs3VarA.h = gr2Var;
        }
        return zs3VarA.a();
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0048  */
    /* JADX WARN: Code duplicated, block: B:13:0x0051  */
    /* JADX WARN: Code duplicated, block: B:14:0x0054  */
    /* JADX WARN: Code duplicated, block: B:16:0x0057  */
    /* JADX WARN: Code duplicated, block: B:19:0x0062  */
    /* JADX WARN: Code duplicated, block: B:21:0x0067  */
    /* JADX WARN: Code duplicated, block: B:23:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:24:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:11:0x0048, please report this as an issue */
    public static final void l(zt ztVar, yt ytVar) {
        gt3 gt3Var;
        Object objA;
        c36 c36Var;
        c36 c36Var2;
        tz6 tz6Var = ztVar.m0;
        yt ytVar2 = (yt) tz6Var.getValue();
        yt ytVar3 = (yt) ztVar.g0.n(ytVar);
        tz6Var.k(ytVar3);
        if (!(ytVar3 instanceof xt)) {
            if (ytVar3 instanceof vt) {
                gt3Var = ((vt) ytVar3).b;
            }
            ztVar.Z.setValue(ytVar3.a());
            if (ytVar2.a() != ytVar3.a()) {
                objA = ytVar2.a();
                if (objA instanceof c36) {
                    c36Var = (c36) objA;
                } else {
                    c36Var = null;
                }
                if (c36Var != null) {
                    c36Var.c();
                }
                Object objA2 = ytVar3.a();
                c36Var2 = objA2 instanceof c36 ? (c36) objA2 : null;
                if (c36Var2 != null) {
                    c36Var2.a();
                }
            }
        }
        gt3Var = ((xt) ytVar3).b;
        ((n45) gx9.b(gt3Var.g(), ft3.a)).getClass();
        ztVar.Z.setValue(ytVar3.a());
        if (ytVar2.a() != ytVar3.a()) {
            objA = ytVar2.a();
            if (objA instanceof c36) {
                c36Var = (c36) objA;
            } else {
                c36Var = null;
            }
            if (c36Var != null) {
                c36Var.c();
            }
            Object objA3 = ytVar3.a();
            if (objA3 instanceof c36) {
            }
            if (c36Var2 != null) {
                c36Var2.a();
            }
        }
    }

    @Override // defpackage.c36
    public final void a() {
        Trace.beginSection("AsyncImagePainter.onRemembered");
        try {
            Object objM = m();
            c36 c36Var = objM instanceof c36 ? (c36) objM : null;
            if (c36Var != null) {
                c36Var.a();
            }
            n();
            this.c0 = true;
        } finally {
            Trace.endSection();
        }
    }

    @Override // defpackage.c36
    public final void b() {
        t04 t04Var = this.d0;
        if (t04Var != null) {
            t04Var.m(null);
        }
        this.d0 = null;
        Object objM = m();
        c36 c36Var = objM instanceof c36 ? (c36) objM : null;
        if (c36Var != null) {
            c36Var.b();
        }
        this.c0 = false;
    }

    @Override // defpackage.c36
    public final void c() {
        t04 t04Var = this.d0;
        if (t04Var != null) {
            t04Var.m(null);
        }
        this.d0 = null;
        Object objM = m();
        c36 c36Var = objM instanceof c36 ? (c36) objM : null;
        if (c36Var != null) {
            c36Var.c();
        }
        this.c0 = false;
    }

    @Override // defpackage.zg5
    public final boolean d(float f) {
        this.a0 = f;
        return true;
    }

    @Override // defpackage.zg5
    public final boolean e(o40 o40Var) {
        this.b0 = o40Var;
        return true;
    }

    @Override // defpackage.zg5
    public final long i() {
        zg5 zg5VarM = m();
        if (zg5VarM != null) {
            return zg5VarM.i();
        }
        return 9205357640488583168L;
    }

    @Override // defpackage.zg5
    public final void j(lj2 lj2Var) {
        long jD = lj2Var.d();
        if (!ht6.a(this.e0, jD)) {
            this.e0 = jD;
        }
        zg5 zg5VarM = m();
        if (zg5VarM != null) {
            zg5VarM.g(lj2Var, lj2Var.d(), this.a0, this.b0);
        }
    }

    public final zg5 m() {
        return (zg5) this.Z.getValue();
    }

    public final void n() {
        tt ttVar = this.k0;
        if (ttVar == null) {
            return;
        }
        gr1 gr1Var = this.f0;
        rp1 rp1Var = null;
        if (gr1Var == null) {
            oz3.i("scope");
            throw null;
        }
        q qVar = new q(this, ttVar, rp1Var, 10);
        xq1 xq1VarG = gr1Var.g();
        int i = vq7.b;
        vq1 vq1VarQ = xq1VarG.Q(sv4.W);
        zq1 zq1Var = vq1VarQ instanceof zq1 ? (zq1) vq1VarQ : null;
        jr1 jr1Var = jr1.X;
        dz6 dz6VarD = (zq1Var == null || zq1Var.equals(af2.b)) ? t7a.d(gr1Var, af2.b, jr1Var, qVar) : t7a.d(l69.a(new gb2(gr1Var.g())), new hb2(zq1Var), jr1Var, qVar);
        t04 t04Var = this.d0;
        if (t04Var != null) {
            t04Var.m(null);
        }
        this.d0 = dz6VarD;
    }

    public final void o(tt ttVar) {
        if (oz3.d(this.k0, ttVar)) {
            return;
        }
        this.k0 = ttVar;
        if (ttVar == null) {
            t04 t04Var = this.d0;
            if (t04Var != null) {
                t04Var.m(null);
            }
            this.d0 = null;
        } else if (this.c0) {
            n();
        }
        if (ttVar != null) {
            tz6 tz6Var = this.l0;
            tz6Var.getClass();
            tz6Var.l(null, ttVar);
        }
    }
}
