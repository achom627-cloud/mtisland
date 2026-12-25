package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class uj4 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public int Z;
    public final /* synthetic */ xj4 a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ uj4(xj4 xj4Var, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.a0 = xj4Var;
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
        return ((uj4) v(rp1Var, gr1Var)).x(mm7Var);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        xj4 xj4Var = this.a0;
        switch (i) {
            case 0:
                return new uj4(xj4Var, rp1Var, 0);
            case 1:
                return new uj4(xj4Var, rp1Var, 1);
            default:
                return new uj4(xj4Var, rp1Var, 2);
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        Object objA;
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        xj4 xj4Var = this.a0;
        hr1 hr1Var = hr1.U;
        switch (i) {
            case 0:
                int i2 = this.Z;
                if (i2 == 0) {
                    fy9.e(obj);
                    fy3 fy3Var = xj4Var.d;
                    this.Z = 1;
                    objA = fy3Var.a(true, this);
                    if (objA == hr1Var) {
                        return hr1Var;
                    }
                } else {
                    if (i2 != 1) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fy9.e(obj);
                    objA = ((j66) obj).U;
                }
                if (objA instanceof g66) {
                    return mm7Var;
                }
                ((gy3) objA).getClass();
                return mm7Var;
            case 1:
                int i3 = this.Z;
                if (i3 == 0) {
                    fy9.e(obj);
                    v22 v22Var = xj4Var.b;
                    this.Z = 1;
                    return v22Var.p(this) == hr1Var ? hr1Var : mm7Var;
                }
                if (i3 == 1) {
                    fy9.e(obj);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                int i4 = this.Z;
                if (i4 == 0) {
                    fy9.e(obj);
                    b52 b52Var = xj4Var.c;
                    this.Z = 1;
                    return b52Var.o(hf5.U, this) == hr1Var ? hr1Var : mm7Var;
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
