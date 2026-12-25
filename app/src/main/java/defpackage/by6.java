package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class by6 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public int Z;
    public final /* synthetic */ fy6 a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ by6(fy6 fy6Var, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.a0 = fy6Var;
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
        return ((by6) v(rp1Var, gr1Var)).x(mm7Var);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        switch (this.Y) {
            case 0:
                return new by6(this.a0, rp1Var, 0);
            case 1:
                return new by6(this.a0, rp1Var, 1);
            default:
                return new by6(this.a0, rp1Var, 2);
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        hr1 hr1Var = hr1.U;
        fy6 fy6Var = this.a0;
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
                lj ljVar = fy6Var.n;
                Float f = new Float(0.0f);
                lj7 lj7VarF = u2a.f(320, 0, nm2.a, 2);
                this.Z = 1;
                return lj.c(ljVar, f, lj7VarF, null, null, this, 12) == hr1Var ? hr1Var : mm7Var;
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
                lj ljVar2 = fy6Var.n;
                Float f2 = new Float(1.0f);
                lj7 lj7VarF2 = u2a.f(220, 0, nm2.b, 2);
                this.Z = 1;
                return lj.c(ljVar2, f2, lj7VarF2, null, null, this, 12) == hr1Var ? hr1Var : mm7Var;
            default:
                int i4 = this.Z;
                if (i4 == 0) {
                    fy9.e(obj);
                    lj ljVar3 = fy6Var.v;
                    Float f3 = new Float(1.0f);
                    this.Z = 1;
                    if (ljVar3.h(this, f3) != hr1Var) {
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
                lj ljVar4 = fy6Var.v;
                Float f4 = new Float(0.0f);
                lj7 lj7VarF3 = u2a.f(520, 0, nm2.a, 2);
                this.Z = 2;
                if (lj.c(ljVar4, f4, lj7VarF3, null, null, this, 12) != hr1Var) {
                    return mm7Var;
                }
                return hr1Var;
        }
    }
}
