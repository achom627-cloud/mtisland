package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class g53 extends qb2 implements qk6, ke3, kl1, l95, oi7 {
    public static final k6a q0 = new k6a(15);
    public nx4 k0;
    public final z83 l0;
    public c43 m0;
    public s84 n0;
    public z35 o0;
    public final b53 p0;

    public g53(nx4 nx4Var, int i, p pVar) {
        this.k0 = nx4Var;
        this.l0 = pVar;
        b53 b53Var = new b53(i, new mn(2, this, g53.class, "onFocusStateChange", "onFocusStateChange(Landroidx/compose/ui/focus/FocusState;Landroidx/compose/ui/focus/FocusState;)V", 0, 0, 2), 10);
        X0(b53Var);
        this.p0 = b53Var;
    }

    @Override // defpackage.ku4
    public final boolean M0() {
        return false;
    }

    @Override // defpackage.l95
    public final void Q() {
        j26 j26Var = new j26();
        b79.a(this, new zy2(4, j26Var, this));
        s84 s84Var = (s84) j26Var.U;
        if (this.p0.c1().b()) {
            s84 s84Var2 = this.n0;
            if (s84Var2 != null) {
                s84Var2.b();
            }
            if (s84Var != null) {
                s84Var.a();
            } else {
                s84Var = null;
            }
            this.n0 = s84Var;
        }
    }

    @Override // defpackage.ku4
    public final void R0() {
        s84 s84Var = this.n0;
        if (s84Var != null) {
            s84Var.b();
        }
        this.n0 = null;
    }

    public final void a1(nx4 nx4Var, e43 e43Var) {
        if (!this.h0) {
            nx4Var.b(e43Var);
            return;
        }
        t04 t04Var = (t04) ((lc0) L0()).V.Q(m7a.d0);
        t7a.e(L0(), null, null, new cz1(nx4Var, e43Var, t04Var != null ? t04Var.b0(new s61(20, nx4Var, e43Var)) : null, (rp1) null, 12), 3);
    }

    public final void b1() {
        gb gbVar;
        if (this.h0) {
            if (!this.U.h0) {
                vv3.b("visitAncestors called on an unattached node");
            }
            ku4 ku4Var = this.U.Y;
            u64 u64VarH = x99.h(this);
            while (u64VarH != null) {
                if ((((ku4) u64VarH.z0.g).X & 262144) != 0) {
                    while (ku4Var != null) {
                        if ((ku4Var.W & 262144) != 0) {
                            ku4 ku4VarB = ku4Var;
                            ty4 ty4Var = null;
                            while (ku4VarB != null) {
                                if (ku4VarB instanceof oi7) {
                                    if (h53.i0 == ((oi7) ku4VarB).t()) {
                                        return;
                                    }
                                }
                                if ((ku4VarB.W & 262144) != 0 && (ku4VarB instanceof qb2)) {
                                    int i = 0;
                                    for (ku4 ku4Var2 = ((qb2) ku4VarB).j0; ku4Var2 != null; ku4Var2 = ku4Var2.Z) {
                                        if ((ku4Var2.W & 262144) != 0) {
                                            i++;
                                            if (i == 1) {
                                                ku4VarB = ku4Var2;
                                            } else {
                                                if (ty4Var == null) {
                                                    ty4Var = new ty4(new ku4[16]);
                                                }
                                                if (ku4VarB != null) {
                                                    ty4Var.c(ku4VarB);
                                                    ku4VarB = null;
                                                }
                                                ty4Var.c(ku4Var2);
                                            }
                                        }
                                    }
                                    if (i == 1) {
                                    }
                                }
                                ku4VarB = x99.b(ty4Var);
                            }
                        }
                        ku4Var = ku4Var.Y;
                    }
                }
                u64VarH = u64VarH.u();
                ku4Var = (u64VarH == null || (gbVar = u64VarH.z0) == null) ? null : (w77) gbVar.f;
            }
        }
    }

    public final void c1(nx4 nx4Var) {
        c43 c43Var;
        if (oz3.d(this.k0, nx4Var)) {
            return;
        }
        nx4 nx4Var2 = this.k0;
        if (nx4Var2 != null && (c43Var = this.m0) != null) {
            nx4Var2.b(new d43(c43Var));
        }
        this.m0 = null;
        this.k0 = nx4Var;
    }

    @Override // defpackage.qk6
    public final void m0(zk6 zk6Var) {
        boolean zB = this.p0.c1().b();
        o34[] o34VarArr = xk6.a;
        yk6 yk6Var = wk6.l;
        o34 o34Var = xk6.a[4];
        Boolean boolValueOf = Boolean.valueOf(zB);
        yk6Var.getClass();
        zk6Var.b(yk6Var, boolValueOf);
        zk6Var.b(mk6.w, new l1(null, new pc(0, this, g53.class, "requestFocus", "requestFocus()Z", 0, 0, 3)));
    }

    @Override // defpackage.oi7
    public final Object t() {
        return q0;
    }

    @Override // defpackage.ke3
    public final void z(z35 z35Var) {
        this.o0 = z35Var;
        if (this.p0.c1().b()) {
            if (!z35Var.f1().h0) {
                b1();
                return;
            }
            z35 z35Var2 = this.o0;
            if (z35Var2 == null || !z35Var2.f1().h0) {
                return;
            }
            b1();
        }
    }
}
