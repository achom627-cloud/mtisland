package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class nq {
    public static final ql1 a = new ql1(new e4(14));

    public static final void a(final lq lqVar, lu4 lu4Var, wf5 wf5Var, ra3 ra3Var, final int i, final int i2) {
        int i3;
        final lu4 lu4Var2;
        final wf5 wf5Var2;
        m16 m16VarT;
        n93 n93Var;
        final wf5 wf5VarD;
        lu4 lu4Var3;
        lqVar.getClass();
        ra3Var.c0(-1252643130);
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 = i | 48;
        } else {
            i3 = (ra3Var.f(lu4Var) ? 32 : 16) | i;
        }
        int i5 = i3 | (((i2 & 4) == 0 && ra3Var.f(wf5Var)) ? 256 : 128);
        boolean z = false;
        if (ra3Var.R(i5 & 1, (i5 & 147) != 146)) {
            ra3Var.W();
            if ((i & 1) == 0 || ra3Var.A()) {
                lu4 lu4Var4 = i4 != 0 ? iu4.b : lu4Var;
                if ((i2 & 4) != 0) {
                    i5 &= -897;
                    wf5VarD = ze9.d(16.0f, 22.0f, 16.0f, 0.0f, 8);
                } else {
                    wf5VarD = wf5Var;
                }
                lu4Var3 = lu4Var4;
            } else {
                ra3Var.U();
                if ((i2 & 4) != 0) {
                    i5 &= -897;
                }
                lu4Var3 = lu4Var;
                wf5VarD = wf5Var;
            }
            ra3Var.q();
            oq oqVar = (oq) ra3Var.j(a);
            if (oqVar == null) {
                m16VarT = ra3Var.t();
                if (m16VarT == null) {
                    return;
                }
                final int i6 = 0;
                final lu4 lu4Var5 = lu4Var3;
                n93Var = new n93(lqVar, lu4Var5, wf5VarD, i, i2, i6) { // from class: mq
                    public final /* synthetic */ int U;
                    public final /* synthetic */ lq V;
                    public final /* synthetic */ lu4 W;
                    public final /* synthetic */ wf5 X;
                    public final /* synthetic */ int Y;

                    {
                        this.U = i6;
                        this.Y = i2;
                    }

                    @Override // defpackage.n93
                    public final Object k(Object obj, Object obj2) {
                        int i7 = this.U;
                        mm7 mm7Var = mm7.a;
                        switch (i7) {
                            case 0:
                                ((Integer) obj2).getClass();
                                int iJ = hv9.j(7);
                                nq.a(this.V, this.W, this.X, (ra3) obj, iJ, this.Y);
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                int iJ2 = hv9.j(7);
                                nq.a(this.V, this.W, this.X, (ra3) obj, iJ2, this.Y);
                                break;
                        }
                        return mm7Var;
                    }
                };
            } else {
                wf5 wf5Var3 = wf5VarD;
                if ((oqVar.a || lqVar.X) && !oqVar.b.contains(lqVar.U)) {
                    z = true;
                }
                do4.d(z, lu4Var3, ts2.e(null, 3).a(ts2.d()), ts2.g(null, 3).a(ts2.l()), null, i29.c(391707886, new v21(3, lqVar, oqVar, wf5Var3), ra3Var), ra3Var, (i5 & 112) | 200064, 16);
                lu4Var2 = lu4Var3;
                wf5Var2 = wf5Var3;
            }
            m16VarT.d = n93Var;
        }
        ra3Var.U();
        lu4Var2 = lu4Var;
        wf5Var2 = wf5Var;
        m16VarT = ra3Var.t();
        if (m16VarT != null) {
            final int i7 = 1;
            n93Var = new n93(lqVar, lu4Var2, wf5Var2, i, i2, i7) { // from class: mq
                public final /* synthetic */ int U;
                public final /* synthetic */ lq V;
                public final /* synthetic */ lu4 W;
                public final /* synthetic */ wf5 X;
                public final /* synthetic */ int Y;

                {
                    this.U = i7;
                    this.Y = i2;
                }

                @Override // defpackage.n93
                public final Object k(Object obj, Object obj2) {
                    int i8 = this.U;
                    mm7 mm7Var = mm7.a;
                    switch (i8) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int iJ = hv9.j(7);
                            nq.a(this.V, this.W, this.X, (ra3) obj, iJ, this.Y);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int iJ2 = hv9.j(7);
                            nq.a(this.V, this.W, this.X, (ra3) obj, iJ2, this.Y);
                            break;
                    }
                    return mm7Var;
                }
            };
            m16VarT.d = n93Var;
        }
    }

    public static final void b(lq lqVar, ra3 ra3Var, int i) {
        lq lqVar2;
        ra3 ra3Var2;
        ra3Var.c0(-2123192399);
        if (ra3Var.R(i & 1, (i & 3) != 2)) {
            lu4 lu4VarF = nt6.f(iu4.b, 1.0f, Float.NaN);
            sn4 sn4VarD = o70.d(ro3.V, false);
            int iHashCode = Long.hashCode(ra3Var.T);
            qk5 qk5VarL = ra3Var.l();
            lu4 lu4VarD = x29.d(ra3Var, lu4VarF);
            qk1.h.getClass();
            ra3Var.e0();
            if (ra3Var.S) {
                ra3Var.k(u64.M0);
            } else {
                ra3Var.n0();
            }
            t58.e(m7a.a0, ra3Var, sn4VarD);
            t58.e(m7a.Z, ra3Var, qk5VarL);
            t58.e(m7a.b0, ra3Var, Integer.valueOf(iHashCode));
            t58.d(ra3Var);
            t58.e(m7a.Y, ra3Var, lu4VarD);
            lqVar2 = lqVar;
            ra3Var2 = ra3Var;
            a(lqVar2, null, null, ra3Var2, 6, 6);
            ra3Var2.p(true);
        } else {
            lqVar2 = lqVar;
            ra3Var2 = ra3Var;
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new a0(lqVar2, i, 4);
        }
    }
}
