package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class a84 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public int Z;
    public final /* synthetic */ c84 a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a84(c84 c84Var, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.a0 = c84Var;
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
        return ((a84) v(rp1Var, gr1Var)).x(mm7Var);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        c84 c84Var = this.a0;
        switch (i) {
            case 0:
                return new a84(c84Var, rp1Var, 0);
            case 1:
                return new a84(c84Var, rp1Var, 1);
            case 2:
                return new a84(c84Var, rp1Var, 2);
            case 3:
                return new a84(c84Var, rp1Var, 3);
            default:
                return new a84(c84Var, rp1Var, 4);
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        c84 c84Var = this.a0;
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
                lj ljVar = c84Var.q;
                Float f = new Float(1.0f);
                this.Z = 1;
                return ljVar.h(this, f) == hr1Var ? hr1Var : mm7Var;
            case 1:
                int i3 = this.Z;
                if (i3 == 0) {
                    fy9.e(obj);
                    lj ljVar2 = c84Var.p;
                    lx3 lx3Var = new lx3(0L);
                    this.Z = 1;
                    if (ljVar2.h(this, lx3Var) == hr1Var) {
                        return hr1Var;
                    }
                } else {
                    if (i3 != 1) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fy9.e(obj);
                }
                c84Var.g(0L);
                c84Var.f(false);
                return mm7Var;
            case 2:
                int i4 = this.Z;
                if (i4 == 0) {
                    fy9.e(obj);
                    lj ljVar3 = c84Var.p;
                    this.Z = 1;
                    return ljVar3.i(this) == hr1Var ? hr1Var : mm7Var;
                }
                if (i4 == 1) {
                    fy9.e(obj);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 3:
                int i5 = this.Z;
                if (i5 == 0) {
                    fy9.e(obj);
                    lj ljVar4 = c84Var.q;
                    this.Z = 1;
                    return ljVar4.i(this) == hr1Var ? hr1Var : mm7Var;
                }
                if (i5 == 1) {
                    fy9.e(obj);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                int i6 = this.Z;
                if (i6 == 0) {
                    fy9.e(obj);
                    lj ljVar5 = c84Var.q;
                    this.Z = 1;
                    return ljVar5.i(this) == hr1Var ? hr1Var : mm7Var;
                }
                if (i6 == 1) {
                    fy9.e(obj);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
