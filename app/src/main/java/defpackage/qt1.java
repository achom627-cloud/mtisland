package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class qt1 extends f66 implements n93 {
    public final /* synthetic */ int W;
    public int X;
    public /* synthetic */ Object Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qt1(int i, int i2, rp1 rp1Var) {
        super(i, rp1Var);
        this.W = i2;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.W;
        hr1 hr1Var = hr1.U;
        mm7 mm7Var = mm7.a;
        k67 k67Var = (k67) obj;
        rp1 rp1Var = (rp1) obj2;
        switch (i) {
            case 0:
                return ((qt1) v(rp1Var, k67Var)).x(mm7Var);
            case 1:
                ((qt1) v(rp1Var, k67Var)).x(mm7Var);
                return hr1Var;
            case 2:
                ((qt1) v(rp1Var, k67Var)).x(mm7Var);
                return hr1Var;
            default:
                return ((qt1) v(rp1Var, k67Var)).x(mm7Var);
        }
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        switch (this.W) {
            case 0:
                qt1 qt1Var = new qt1(2, 0, rp1Var);
                qt1Var.Y = obj;
                return qt1Var;
            case 1:
                qt1 qt1Var2 = new qt1(2, 1, rp1Var);
                qt1Var2.Y = obj;
                return qt1Var2;
            case 2:
                qt1 qt1Var3 = new qt1(2, 2, rp1Var);
                qt1Var3.Y = obj;
                return qt1Var3;
            default:
                qt1 qt1Var4 = new qt1(2, 3, rp1Var);
                qt1Var4.Y = obj;
                return qt1Var4;
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.W;
        hr1 hr1Var = hr1.U;
        switch (i) {
            case 0:
                k67 k67Var = (k67) this.Y;
                int i2 = this.X;
                if (i2 != 0) {
                    if (i2 == 1) {
                        fy9.e(obj);
                        return obj;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                this.Y = null;
                this.X = 1;
                Object objB = i87.b(k67Var, this, 2);
                return objB == hr1Var ? hr1Var : objB;
            case 1:
                k67 k67Var2 = (k67) this.Y;
                int i3 = this.X;
                if (i3 != 0 && i3 != 1) {
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                do {
                    this.Y = k67Var2;
                    this.X = 1;
                } while (k67Var2.c(eq5.V, this) != hr1Var);
                return hr1Var;
            case 2:
                k67 k67Var3 = (k67) this.Y;
                int i4 = this.X;
                if (i4 != 0 && i4 != 1) {
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                do {
                    this.Y = k67Var3;
                    this.X = 1;
                } while (k67Var3.c(eq5.V, this) != hr1Var);
                return hr1Var;
            default:
                k67 k67Var4 = (k67) this.Y;
                int i5 = this.X;
                if (i5 != 0) {
                    if (i5 == 1) {
                        fy9.e(obj);
                        return obj;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                this.Y = null;
                this.X = 1;
                Object objI = i87.i(k67Var4, eq5.V, this);
                return objI == hr1Var ? hr1Var : objI;
        }
    }
}
