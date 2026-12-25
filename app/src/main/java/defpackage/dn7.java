package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class dn7 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public int Z;
    public final /* synthetic */ en7 a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dn7(en7 en7Var, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.a0 = en7Var;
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
        return ((dn7) v(rp1Var, gr1Var)).x(mm7Var);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        en7 en7Var = this.a0;
        switch (i) {
            case 0:
                return new dn7(en7Var, rp1Var, 0);
            case 1:
                return new dn7(en7Var, rp1Var, 1);
            default:
                return new dn7(en7Var, rp1Var, 2);
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        en7 en7Var = this.a0;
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
                dq6 dq6Var = en7Var.g;
                jl7 jl7Var = new jl7("guide_pro_features/");
                this.Z = 1;
                return dq6Var.b(jl7Var, this) == hr1Var ? hr1Var : mm7Var;
            case 1:
                ji5 ji5Var = en7Var.f;
                int i3 = this.Z;
                if (i3 == 0) {
                    fy9.e(obj);
                    ji5Var.setValue(new Integer(((Number) ji5Var.getValue()).intValue() + 1));
                    if (((Number) ji5Var.getValue()).intValue() >= 3) {
                        tz6 tz6Var = en7Var.e;
                        Boolean bool = Boolean.TRUE;
                        tz6Var.getClass();
                        tz6Var.l(null, bool);
                        return mm7Var;
                    }
                    fy3 fy3Var = en7Var.c;
                    this.Z = 1;
                    if (fy3Var.a(false, this) == hr1Var) {
                        return hr1Var;
                    }
                } else {
                    if (i3 != 1) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fy9.e(obj);
                    ((j66) obj).getClass();
                }
                en7Var.b.i(false);
                return mm7Var;
            default:
                int i4 = this.Z;
                if (i4 == 0) {
                    fy9.e(obj);
                    fy3 fy3Var2 = en7Var.c;
                    this.Z = 1;
                    return fy3Var2.c.d(this) == hr1Var ? hr1Var : mm7Var;
                }
                if (i4 == 1) {
                    fy9.e(obj);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
