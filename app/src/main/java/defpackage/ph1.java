package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ph1 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public int Z;
    public final /* synthetic */ qh1 a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ph1(qh1 qh1Var, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.a0 = qh1Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        gr1 gr1Var = (gr1) obj;
        rp1 rp1Var = (rp1) obj2;
        switch (i) {
            case 0:
                break;
            case 1:
                break;
        }
        return ((ph1) v(rp1Var, gr1Var)).x(mm7Var);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        qh1 qh1Var = this.a0;
        switch (i) {
            case 0:
                return new ph1(qh1Var, rp1Var, 0);
            case 1:
                return new ph1(qh1Var, rp1Var, 1);
            default:
                return new ph1(qh1Var, rp1Var, 2);
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        hr1 hr1Var = hr1.U;
        qh1 qh1Var = this.a0;
        switch (i) {
            case 0:
                int i2 = this.Z;
                if (i2 == 0) {
                    fy9.e(obj);
                    long jC = ((yt7) d39.b(qh1Var, ol1.t)).c();
                    this.Z = 1;
                    if (u99.b(jC, this) == hr1Var) {
                        return hr1Var;
                    }
                } else {
                    if (i2 != 1) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fy9.e(obj);
                }
                x83 x83Var = qh1Var.E0;
                if (x83Var != null) {
                    x83Var.c();
                }
                if (qh1Var.F0) {
                    ((yl5) ((ni3) d39.b(qh1Var, ol1.l))).a(0);
                }
                qh1Var.M0 = true;
                dz6 dz6Var = qh1Var.K0;
                if (dz6Var != null) {
                    dz6Var.m(null);
                }
                qh1Var.K0 = null;
                qh1Var.J0 = null;
                return mm7Var;
            case 1:
                int i3 = this.Z;
                if (i3 == 0) {
                    fy9.e(obj);
                    long jC2 = ((yt7) d39.b(qh1Var, ol1.t)).c();
                    this.Z = 1;
                    if (u99.b(jC2, this) == hr1Var) {
                        return hr1Var;
                    }
                } else {
                    if (i3 != 1) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fy9.e(obj);
                }
                x83 x83Var2 = qh1Var.E0;
                if (x83Var2 != null) {
                    x83Var2.c();
                }
                if (qh1Var.F0) {
                    ((yl5) ((ni3) d39.b(qh1Var, ol1.l))).a(0);
                }
                qh1Var.T0 = true;
                dz6 dz6Var2 = qh1Var.R0;
                if (dz6Var2 != null) {
                    dz6Var2.m(null);
                }
                qh1Var.R0 = null;
                qh1Var.Q0 = null;
                return mm7Var;
            default:
                int i4 = this.Z;
                if (i4 == 0) {
                    fy9.e(obj);
                    long jC3 = ((yt7) d39.b(qh1Var, ol1.t)).c();
                    this.Z = 1;
                    if (u99.b(jC3, this) == hr1Var) {
                        return hr1Var;
                    }
                } else {
                    if (i4 != 1) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fy9.e(obj);
                }
                x83 x83Var3 = qh1Var.E0;
                if (x83Var3 == null) {
                    return mm7Var;
                }
                x83Var3.c();
                return mm7Var;
        }
    }
}
