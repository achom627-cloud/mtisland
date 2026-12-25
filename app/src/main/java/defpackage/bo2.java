package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class bo2 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public int Z;
    public final /* synthetic */ eo2 a0;
    public final /* synthetic */ float b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bo2(eo2 eo2Var, float f, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.a0 = eo2Var;
        this.b0 = f;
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
        return ((bo2) v(rp1Var, gr1Var)).x(mm7Var);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        float f = this.b0;
        eo2 eo2Var = this.a0;
        switch (i) {
            case 0:
                return new bo2(eo2Var, f, rp1Var, 0);
            case 1:
                return new bo2(eo2Var, f, rp1Var, 1);
            case 2:
                return new bo2(eo2Var, f, rp1Var, 2);
            default:
                return new bo2(eo2Var, f, rp1Var, 3);
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        float f = this.b0;
        hr1 hr1Var = hr1.U;
        eo2 eo2Var = this.a0;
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
                vd6 vd6Var = (vd6) eo2Var.h.U.getValue();
                if (vd6Var == null) {
                    return mm7Var;
                }
                c82 c82Var = eo2Var.d;
                vd6 vd6VarB = vd6.b(vd6Var, null, false, 0, 0, null, 0, 0, 0, ln4.i(f), 0.0f, 0.0f, false, 0, null, 0.0f, null, false, null, null, false, null, null, false, false, false, null, null, 134217471);
                this.Z = 1;
                return c82Var.e(vd6VarB, this) == hr1Var ? hr1Var : mm7Var;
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
                vd6 vd6Var2 = (vd6) eo2Var.h.U.getValue();
                if (vd6Var2 == null) {
                    return mm7Var;
                }
                c82 c82Var2 = eo2Var.d;
                vd6 vd6VarB2 = vd6.b(vd6Var2, null, false, 0, 0, null, ln4.i(f), 0, 0, 0, 0.0f, 0.0f, false, 0, null, 0.0f, null, false, null, null, false, null, null, false, false, false, null, null, 134217695);
                this.Z = 1;
                return c82Var2.e(vd6VarB2, this) == hr1Var ? hr1Var : mm7Var;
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
                vd6 vd6Var3 = (vd6) eo2Var.h.U.getValue();
                if (vd6Var3 == null) {
                    return mm7Var;
                }
                c82 c82Var3 = eo2Var.d;
                vd6 vd6VarB3 = vd6.b(vd6Var3, null, false, 0, 0, null, 0, ln4.i(f), 0, 0, 0.0f, 0.0f, false, 0, null, 0.0f, null, false, null, null, false, null, null, false, false, false, null, null, 134217663);
                this.Z = 1;
                return c82Var3.e(vd6VarB3, this) == hr1Var ? hr1Var : mm7Var;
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
                vd6 vd6Var4 = (vd6) eo2Var.h.U.getValue();
                if (vd6Var4 == null) {
                    return mm7Var;
                }
                c82 c82Var4 = eo2Var.d;
                vd6 vd6VarB4 = vd6.b(vd6Var4, null, false, 0, 0, null, 0, 0, ln4.i(f), 0, 0.0f, 0.0f, false, 0, null, 0.0f, null, false, null, null, false, null, null, false, false, false, null, null, 134217599);
                this.Z = 1;
                return c82Var4.e(vd6VarB4, this) == hr1Var ? hr1Var : mm7Var;
        }
    }
}
