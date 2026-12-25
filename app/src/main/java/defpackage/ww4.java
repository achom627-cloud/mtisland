package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ww4 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public int Z;
    public final /* synthetic */ bx4 a0;
    public final /* synthetic */ boolean b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ww4(bx4 bx4Var, boolean z, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.a0 = bx4Var;
        this.b0 = z;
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
        return ((ww4) v(rp1Var, gr1Var)).x(mm7Var);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        boolean z = this.b0;
        bx4 bx4Var = this.a0;
        switch (i) {
            case 0:
                return new ww4(bx4Var, z, rp1Var, 0);
            case 1:
                return new ww4(bx4Var, z, rp1Var, 1);
            case 2:
                return new ww4(bx4Var, z, rp1Var, 2);
            default:
                return new ww4(bx4Var, z, rp1Var, 3);
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        boolean z = this.b0;
        bx4 bx4Var = this.a0;
        hr1 hr1Var = hr1.U;
        switch (i) {
            case 0:
                int i2 = this.Z;
                if (i2 == 0) {
                    fy9.e(obj);
                    sy1 sy1Var = bx4Var.b;
                    this.Z = 1;
                    return sy1Var.p(z, this) == hr1Var ? hr1Var : mm7Var;
                }
                if (i2 == 1) {
                    fy9.e(obj);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 1:
                int i3 = this.Z;
                if (i3 == 0) {
                    fy9.e(obj);
                    sy1 sy1Var2 = bx4Var.b;
                    this.Z = 1;
                    return sy1Var2.n(z, this) == hr1Var ? hr1Var : mm7Var;
                }
                if (i3 == 1) {
                    fy9.e(obj);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 2:
                int i4 = this.Z;
                if (i4 == 0) {
                    fy9.e(obj);
                    sy1 sy1Var3 = bx4Var.b;
                    this.Z = 1;
                    return sy1Var3.r(z, this) == hr1Var ? hr1Var : mm7Var;
                }
                if (i4 == 1) {
                    fy9.e(obj);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                int i5 = this.Z;
                if (i5 == 0) {
                    fy9.e(obj);
                    sy1 sy1Var4 = bx4Var.b;
                    this.Z = 1;
                    return sy1Var4.t(z, this) == hr1Var ? hr1Var : mm7Var;
                }
                if (i5 == 1) {
                    fy9.e(obj);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
