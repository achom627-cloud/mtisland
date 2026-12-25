package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class uu0 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public int Z;
    public final /* synthetic */ xc3 a0;
    public final /* synthetic */ qx0 b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ uu0(xc3 xc3Var, qx0 qx0Var, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.a0 = xc3Var;
        this.b0 = qx0Var;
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
        }
        return ((uu0) v(rp1Var, gr1Var)).x(mm7Var);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        qx0 qx0Var = this.b0;
        xc3 xc3Var = this.a0;
        switch (i) {
            case 0:
                return new uu0(xc3Var, qx0Var, rp1Var, 0);
            default:
                return new uu0(xc3Var, qx0Var, rp1Var, 1);
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        qx0 qx0Var = this.b0;
        xc3 xc3Var = this.a0;
        hr1 hr1Var = hr1.U;
        mm7 mm7Var = mm7.a;
        switch (i) {
            case 0:
                int i2 = this.Z;
                if (i2 == 0) {
                    fy9.e(obj);
                    int i3 = xc3Var.p;
                    String str = xc3Var.o;
                    if (str.length() > 0) {
                        xz0 xz0Var = new xz0(new c21(xc3Var.b, str, i3, i3), 6);
                        tz6 tz6Var = qx0Var.H;
                        this.Z = 1;
                        tz6Var.b(xz0Var, this);
                        if (mm7Var == hr1Var) {
                            return hr1Var;
                        }
                    }
                } else {
                    if (i2 != 1) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fy9.e(obj);
                }
                return mm7Var;
            default:
                int i4 = this.Z;
                if (i4 == 0) {
                    fy9.e(obj);
                    int i5 = xc3Var.j;
                    int i6 = xc3Var.k;
                    int i7 = xc3Var.i;
                    int i8 = xc3Var.n;
                    boolean z = xc3Var.l;
                    boolean z2 = xc3Var.m;
                    if (i7 != 0) {
                        xz0 xz0Var2 = new xz0(new f21(xc3Var.b, i7, i8, z, z2, i5, i6), 6);
                        tz6 tz6Var2 = qx0Var.H;
                        this.Z = 1;
                        tz6Var2.b(xz0Var2, this);
                        if (mm7Var == hr1Var) {
                            return hr1Var;
                        }
                    }
                } else {
                    if (i4 != 1) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fy9.e(obj);
                }
                return mm7Var;
        }
    }
}
