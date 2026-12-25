package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class cr3 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public int Z;
    public final /* synthetic */ dr3 a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cr3(dr3 dr3Var, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.a0 = dr3Var;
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
        return ((cr3) v(rp1Var, gr1Var)).x(mm7Var);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        dr3 dr3Var = this.a0;
        switch (i) {
            case 0:
                return new cr3(dr3Var, rp1Var, 0);
            default:
                return new cr3(dr3Var, rp1Var, 1);
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        hr1 hr1Var = hr1.U;
        dr3 dr3Var = this.a0;
        switch (i) {
            case 0:
                int i2 = this.Z;
                if (i2 == 0) {
                    fy9.e(obj);
                    dq6 dq6Var = dr3Var.b;
                    this.Z = 1;
                    return dq6Var.b(kl7.a, this) == hr1Var ? hr1Var : mm7Var;
                }
                if (i2 == 1) {
                    fy9.e(obj);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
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
                dq6 dq6Var2 = dr3Var.b;
                nl7 nl7Var = new nl7((String) dr3Var.f.U.getValue(), ((Number) dr3Var.g.U.getValue()).intValue());
                this.Z = 1;
                return dq6Var2.b(nl7Var, this) == hr1Var ? hr1Var : mm7Var;
        }
    }
}
