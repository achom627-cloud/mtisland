package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class co2 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public int Z;
    public final /* synthetic */ eo2 a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ co2(eo2 eo2Var, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.a0 = eo2Var;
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
            case 2:
                break;
            case 3:
                break;
        }
        return ((co2) v(rp1Var, gr1Var)).x(mm7Var);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        eo2 eo2Var = this.a0;
        switch (i) {
            case 0:
                return new co2(eo2Var, rp1Var, 0);
            case 1:
                return new co2(eo2Var, rp1Var, 1);
            case 2:
                return new co2(eo2Var, rp1Var, 2);
            case 3:
                return new co2(eo2Var, rp1Var, 3);
            default:
                return new co2(eo2Var, rp1Var, 4);
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        hr1 hr1Var = hr1.U;
        eo2 eo2Var = this.a0;
        switch (i) {
            case 0:
                int i2 = this.Z;
                if (i2 == 0) {
                    fy9.e(obj);
                    dq6 dq6Var = eo2Var.f;
                    this.Z = 1;
                    return dq6Var.b(kl7.a, this) == hr1Var ? hr1Var : mm7Var;
                }
                if (i2 == 1) {
                    fy9.e(obj);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 1:
                int i3 = this.Z;
                if (i3 == 0) {
                    fy9.e(obj);
                    v22 v22Var = eo2Var.b;
                    this.Z = 1;
                    if (v22Var.h(this) != hr1Var) {
                    }
                    return hr1Var;
                }
                if (i3 != 1) {
                    if (i3 == 2) {
                        fy9.e(obj);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                dq6 dq6Var2 = eo2Var.f;
                List list = wc6.b;
                jl7 jl7Var = new jl7("screen_with_switch/true", true);
                this.Z = 2;
                if (dq6Var2.b(jl7Var, this) != hr1Var) {
                    return mm7Var;
                }
                return hr1Var;
            case 2:
                int i4 = this.Z;
                if (i4 != 0) {
                    if (i4 == 1) {
                        fy9.e(obj);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                vd6 vd6Var = (vd6) eo2Var.h.U.getValue();
                if (vd6Var == null) {
                    return mm7Var;
                }
                int i5 = ln4.i((eo2Var.e().e - vd6Var.h) / 2.0f);
                c82 c82Var = eo2Var.d;
                vd6 vd6VarB = vd6.b(vd6Var, null, false, 0, 0, null, i5, 0, 0, 0, 0.0f, 0.0f, false, 0, null, 0.0f, null, false, null, null, false, null, null, false, false, false, null, null, 134217695);
                this.Z = 1;
                return c82Var.e(vd6VarB, this) == hr1Var ? hr1Var : mm7Var;
            case 3:
                int i6 = this.Z;
                if (i6 != 0) {
                    if (i6 == 1) {
                        fy9.e(obj);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                vd6 vd6Var2 = (vd6) eo2Var.h.U.getValue();
                if (vd6Var2 == null) {
                    return mm7Var;
                }
                int i7 = ln4.i((eo2Var.e().g - vd6Var2.i) / 2.0f);
                c82 c82Var2 = eo2Var.d;
                vd6 vd6VarB2 = vd6.b(vd6Var2, null, false, 0, 0, null, 0, i7, 0, 0, 0.0f, 0.0f, false, 0, null, 0.0f, null, false, null, null, false, null, null, false, false, false, null, null, 134217663);
                this.Z = 1;
                return c82Var2.e(vd6VarB2, this) == hr1Var ? hr1Var : mm7Var;
            default:
                int i8 = this.Z;
                if (i8 != 0) {
                    if (i8 == 1) {
                        fy9.e(obj);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                sc2 sc2Var = (sc2) eo2Var.i.U.getValue();
                vd6 vd6Var3 = (vd6) eo2Var.h.U.getValue();
                if (sc2Var == null || vd6Var3 == null) {
                    return mm7Var;
                }
                c82 c82Var3 = eo2Var.d;
                vd6 vd6VarB3 = vd6.b(vd6Var3, null, false, 0, 0, null, ln4.i(sc2Var.c), ln4.i(sc2Var.d), ln4.i(sc2Var.e), ln4.i(sc2Var.f), 0.0f, 0.0f, false, 0, null, 0.0f, null, false, null, null, false, null, null, false, false, false, null, null, 134217247);
                this.Z = 1;
                return c82Var3.e(vd6VarB3, this) == hr1Var ? hr1Var : mm7Var;
        }
    }
}
