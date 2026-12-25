package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class cs0 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public int Z;
    public final /* synthetic */ lj a0;
    public final /* synthetic */ int b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cs0(lj ljVar, int i, rp1 rp1Var, int i2) {
        super(2, rp1Var);
        this.Y = i2;
        this.a0 = ljVar;
        this.b0 = i;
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
        return ((cs0) v(rp1Var, gr1Var)).x(mm7Var);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        switch (this.Y) {
            case 0:
                return new cs0(this.a0, this.b0, rp1Var, 0);
            case 1:
                return new cs0(this.a0, this.b0, rp1Var, 1);
            default:
                return new cs0(this.a0, this.b0, rp1Var, 2);
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        int i2 = this.b0;
        hr1 hr1Var = hr1.U;
        switch (i) {
            case 0:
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
                Float f = new Float(1.0f);
                lj7 lj7VarF = u2a.f(i2, 0, hs0.e, 2);
                this.Z = 1;
                return lj.c(this.a0, f, lj7VarF, null, null, this, 12) == hr1Var ? hr1Var : mm7Var;
            case 1:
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
                Float f2 = new Float(1.0f);
                lj7 lj7VarF2 = u2a.f(i2, 0, nm2.d, 2);
                this.Z = 1;
                return lj.c(this.a0, f2, lj7VarF2, null, null, this, 12) == hr1Var ? hr1Var : mm7Var;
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
                Float f3 = new Float(150.0f);
                lj7 lj7VarF3 = u2a.f(i2, 0, nm2.d, 2);
                this.Z = 1;
                return lj.c(this.a0, f3, lj7VarF3, null, null, this, 12) == hr1Var ? hr1Var : mm7Var;
        }
    }
}
