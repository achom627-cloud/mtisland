package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class i10 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public int Z;
    public final /* synthetic */ u10 a0;
    public final /* synthetic */ k21 b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i10(u10 u10Var, k21 k21Var, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.a0 = u10Var;
        this.b0 = k21Var;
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
        return ((i10) v(rp1Var, gr1Var)).x(mm7Var);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        k21 k21Var = this.b0;
        u10 u10Var = this.a0;
        switch (i) {
            case 0:
                return new i10(u10Var, k21Var, rp1Var, 0);
            default:
                return new i10(u10Var, k21Var, rp1Var, 1);
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        k21 k21Var = this.b0;
        hr1 hr1Var = hr1.U;
        u10 u10Var = this.a0;
        mm7 mm7Var = mm7.a;
        switch (i) {
            case 0:
                int i2 = this.Z;
                if (i2 == 0) {
                    fy9.e(obj);
                    k21 k21Var2 = ((y31) u10Var.p.U.getValue()).a;
                    u10Var.e.m().a0(k21Var);
                    dq6 dq6Var = u10Var.m;
                    this.Z = 1;
                    if (dq6Var.b(k21Var2, this) == hr1Var) {
                        return hr1Var;
                    }
                } else {
                    if (i2 != 1) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fy9.e(obj);
                }
                tz6 tz6Var = u10Var.g;
                Integer num = new Integer(0);
                tz6Var.getClass();
                tz6Var.l(null, num);
                return mm7Var;
            default:
                int i3 = this.Z;
                if (i3 == 0) {
                    fy9.e(obj);
                    if (((Boolean) u10Var.l.U.getValue()).booleanValue()) {
                        k21 k21Var3 = ((y31) u10Var.p.U.getValue()).a;
                        u10Var.e.m().a0(k21Var);
                        dq6 dq6Var2 = u10Var.m;
                        this.Z = 2;
                        if (dq6Var2.b(k21Var3, this) == hr1Var) {
                            return hr1Var;
                        }
                        tz6 tz6Var2 = u10Var.g;
                        Integer num2 = new Integer(1);
                        tz6Var2.getClass();
                        tz6Var2.l(null, num2);
                    } else {
                        dq6 dq6Var3 = u10Var.q;
                        jl7 jl7Var = new jl7("unlock_pro/");
                        this.Z = 1;
                        if (dq6Var3.b(jl7Var, this) == hr1Var) {
                            return hr1Var;
                        }
                    }
                } else if (i3 == 1) {
                    fy9.e(obj);
                } else {
                    if (i3 != 2) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fy9.e(obj);
                    tz6 tz6Var3 = u10Var.g;
                    Integer num3 = new Integer(1);
                    tz6Var3.getClass();
                    tz6Var3.l(null, num3);
                }
                return mm7Var;
        }
    }
}
