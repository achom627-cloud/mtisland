package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class bw2 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public int Z;
    public final /* synthetic */ cw2 a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bw2(cw2 cw2Var, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.a0 = cw2Var;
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
        }
        return ((bw2) v(rp1Var, gr1Var)).x(mm7Var);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        cw2 cw2Var = this.a0;
        switch (i) {
            case 0:
                return new bw2(cw2Var, rp1Var, 0);
            case 1:
                return new bw2(cw2Var, rp1Var, 1);
            case 2:
                return new bw2(cw2Var, rp1Var, 2);
            default:
                return new bw2(cw2Var, rp1Var, 3);
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        cw2 cw2Var = this.a0;
        hr1 hr1Var = hr1.U;
        switch (i) {
            case 0:
                int i2 = this.Z;
                if (i2 != 0) {
                    if (i2 == 1) {
                        fy9.e(obj);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                Boolean bool = (Boolean) cw2Var.c.U.getValue();
                if (!(bool != null ? bool.booleanValue() : false)) {
                    return mm7Var;
                }
                s62 s62Var = cw2Var.b;
                this.Z = 1;
                return s62Var.l(this) == hr1Var ? hr1Var : mm7Var;
            case 1:
                int i3 = this.Z;
                if (i3 != 0) {
                    if (i3 == 1) {
                        fy9.e(obj);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                dq6 dq6Var = cw2Var.M;
                jl7 jl7Var = new jl7("edit_group_events/");
                this.Z = 1;
                return dq6Var.b(jl7Var, this) == hr1Var ? hr1Var : mm7Var;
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
                dq6 dq6Var2 = cw2Var.M;
                List list = td2.b;
                jl7 jl7Var2 = new jl7(td2.c(rh3.U));
                this.Z = 1;
                return dq6Var2.b(jl7Var2, this) == hr1Var ? hr1Var : mm7Var;
            default:
                int i5 = this.Z;
                if (i5 != 0) {
                    if (i5 == 1) {
                        fy9.e(obj);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                dq6 dq6Var3 = cw2Var.M;
                jl7 jl7Var3 = new jl7("unlock_pro/");
                this.Z = 1;
                return dq6Var3.b(jl7Var3, this) == hr1Var ? hr1Var : mm7Var;
        }
    }
}
