package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class b20 implements z97 {
    public final ij1 a;
    public final az4 b = new az4();
    public final ji5 c = a5a.k(null);

    public b20(ij1 ij1Var) {
        this.a = ij1Var;
    }

    @Override // defpackage.z97
    public final Object a(q97 q97Var, e67 e67Var) {
        Object objB = az4.b(this.b, new xa(this, new a20(q97Var), null, 3), e67Var);
        return objB == hr1.U ? objB : mm7.a;
    }

    public final void b(final x83 x83Var, ra3 ra3Var, final int i) {
        final x83 x83Var2;
        ra3 ra3Var2;
        ra3Var.c0(723898654);
        int i2 = (ra3Var.f(this) ? 32 : 16) | i;
        final int i3 = 0;
        final int i4 = 1;
        if (ra3Var.R(i2 & 1, (i2 & 19) != 18)) {
            a20 a20Var = (a20) this.c.getValue();
            if (a20Var == null) {
                m16 m16VarT = ra3Var.t();
                if (m16VarT != null) {
                    m16VarT.d = new n93(this, x83Var, i, i3) { // from class: z10
                        public final /* synthetic */ int U;
                        public final /* synthetic */ b20 V;
                        public final /* synthetic */ x83 W;

                        {
                            this.U = i3;
                            this.V = this;
                        }

                        @Override // defpackage.n93
                        public final Object k(Object obj, Object obj2) {
                            int i5 = this.U;
                            mm7 mm7Var = mm7.a;
                            x83 x83Var3 = this.W;
                            b20 b20Var = this.V;
                            ra3 ra3Var3 = (ra3) obj;
                            ((Integer) obj2).getClass();
                            switch (i5) {
                                case 0:
                                    b20Var.b(x83Var3, ra3Var3, hv9.j(7));
                                    break;
                                default:
                                    b20Var.b(x83Var3, ra3Var3, hv9.j(7));
                                    break;
                            }
                            return mm7Var;
                        }
                    };
                    return;
                }
                return;
            }
            x83Var2 = x83Var;
            ra3Var2 = ra3Var;
            this.a.o(a20Var, a20Var.a, x83Var2, ra3Var2, 384);
        } else {
            x83Var2 = x83Var;
            ra3Var2 = ra3Var;
            ra3Var2.U();
        }
        m16 m16VarT2 = ra3Var2.t();
        if (m16VarT2 != null) {
            m16VarT2.d = new n93(this, x83Var2, i, i4) { // from class: z10
                public final /* synthetic */ int U;
                public final /* synthetic */ b20 V;
                public final /* synthetic */ x83 W;

                {
                    this.U = i4;
                    this.V = this;
                }

                @Override // defpackage.n93
                public final Object k(Object obj, Object obj2) {
                    int i5 = this.U;
                    mm7 mm7Var = mm7.a;
                    x83 x83Var3 = this.W;
                    b20 b20Var = this.V;
                    ra3 ra3Var3 = (ra3) obj;
                    ((Integer) obj2).getClass();
                    switch (i5) {
                        case 0:
                            b20Var.b(x83Var3, ra3Var3, hv9.j(7));
                            break;
                        default:
                            b20Var.b(x83Var3, ra3Var3, hv9.j(7));
                            break;
                    }
                    return mm7Var;
                }
            };
        }
    }
}
