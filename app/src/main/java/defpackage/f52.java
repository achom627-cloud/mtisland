package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class f52 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public /* synthetic */ Object Z;
    public final /* synthetic */ long a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f52(long j, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.a0 = j;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        switch (i) {
            case 0:
                return ((f52) v((rp1) obj2, (x9) obj)).x(mm7Var);
            default:
                ((f52) v((rp1) obj2, (vf6) obj)).x(mm7Var);
                return mm7Var;
        }
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        switch (this.Y) {
            case 0:
                f52 f52Var = new f52(this.a0, rp1Var, 0);
                f52Var.Z = obj;
                return f52Var;
            default:
                f52 f52Var2 = new f52(this.a0, rp1Var, 1);
                f52Var2.Z = obj;
                return f52Var2;
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        long j = this.a0;
        switch (i) {
            case 0:
                x9 x9Var = (x9) this.Z;
                fy9.e(obj);
                w9 w9Var = (w9) x9Var.r();
                vy3 vy3VarU = x9Var.u();
                vy3VarU.getClass();
                int i2 = 0;
                for (Object obj2 : vy3VarU) {
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        qz8.q();
                        throw null;
                    }
                    z75 z75Var = (z75) ((a85) obj2).r();
                    if (((a85) z75Var.V).e0() == j && !((a85) z75Var.V).i0()) {
                        z75Var.c();
                        a85.A((a85) z75Var.V, 1L);
                        z75Var.c();
                        a85.E((a85) z75Var.V, true);
                    }
                    if (((a85) z75Var.V).f0() == j && !((a85) z75Var.V).j0()) {
                        z75Var.c();
                        a85.B((a85) z75Var.V, 1L);
                        z75Var.c();
                        a85.F((a85) z75Var.V, true);
                    }
                    if (((a85) z75Var.V).g0() == j && !((a85) z75Var.V).k0()) {
                        z75Var.c();
                        a85.C((a85) z75Var.V, 1L);
                        z75Var.c();
                        a85.G((a85) z75Var.V, true);
                    }
                    if (((a85) z75Var.V).h0() == j && !((a85) z75Var.V).l0()) {
                        z75Var.c();
                        a85.D((a85) z75Var.V, 1L);
                        z75Var.c();
                        a85.H((a85) z75Var.V, true);
                    }
                    if (((a85) z75Var.V).Z() == j && ((a85) z75Var.V).b0()) {
                        z75Var.c();
                        a85.v((a85) z75Var.V, 1L);
                        z75Var.c();
                        a85.x((a85) z75Var.V, false);
                    }
                    if (((a85) z75Var.V).a0() == j && ((a85) z75Var.V).c0()) {
                        z75Var.c();
                        a85.w((a85) z75Var.V, 1L);
                        z75Var.c();
                        a85.y((a85) z75Var.V, false);
                    }
                    w9Var.g(i2, (a85) z75Var.a());
                    i2 = i3;
                }
                return w9Var.a();
            default:
                fy9.e(obj);
                wf6 wf6Var = ((vf6) this.Z).a;
                wf6Var.d(wf6Var.k, j, 1);
                return mm7.a;
        }
    }
}
