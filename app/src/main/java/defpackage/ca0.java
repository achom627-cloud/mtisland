package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ca0 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public int Z;
    public final /* synthetic */ da0 a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ca0(da0 da0Var, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.a0 = da0Var;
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
        return ((ca0) v(rp1Var, gr1Var)).x(mm7Var);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        da0 da0Var = this.a0;
        switch (i) {
            case 0:
                return new ca0(da0Var, rp1Var, 0);
            case 1:
                return new ca0(da0Var, rp1Var, 1);
            default:
                return new ca0(da0Var, rp1Var, 2);
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        hr1 hr1Var = hr1.U;
        da0 da0Var = this.a0;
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
                lj ljVar = da0Var.i;
                Float f = new Float(0.0f);
                xy6 xy6VarE = u2a.e(0.7f, 400.0f, null, 4);
                this.Z = 1;
                return lj.c(ljVar, f, xy6VarE, null, null, this, 12) == hr1Var ? hr1Var : mm7Var;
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
                lj ljVar2 = da0Var.i;
                Float f2 = new Float(1.0f);
                lj7 lj7VarF = u2a.f(220, 0, nm2.a, 2);
                this.Z = 1;
                return lj.c(ljVar2, f2, lj7VarF, null, null, this, 12) == hr1Var ? hr1Var : mm7Var;
            default:
                int i4 = this.Z;
                if (i4 == 0) {
                    fy9.e(obj);
                    lj ljVar3 = da0Var.l;
                    Float f3 = new Float(1.0f);
                    lj7 lj7VarF2 = u2a.f(110, 0, nm2.a, 2);
                    this.Z = 1;
                    if (lj.c(ljVar3, f3, lj7VarF2, null, null, this, 12) != hr1Var) {
                    }
                    return hr1Var;
                }
                if (i4 != 1) {
                    if (i4 == 2) {
                        fy9.e(obj);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                lj ljVar4 = da0Var.l;
                Float f4 = new Float(0.0f);
                xy6 xy6VarE2 = u2a.e(0.55f, 400.0f, null, 4);
                this.Z = 2;
                if (lj.c(ljVar4, f4, xy6VarE2, null, null, this, 12) != hr1Var) {
                    return mm7Var;
                }
                return hr1Var;
        }
    }
}
