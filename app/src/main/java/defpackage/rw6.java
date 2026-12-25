package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class rw6 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public int Z;
    public /* synthetic */ Object a0;
    public final /* synthetic */ n93 b0;
    public final /* synthetic */ oy4 c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ rw6(n93 n93Var, oy4 oy4Var, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.b0 = n93Var;
        this.c0 = oy4Var;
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
        return ((rw6) v(rp1Var, gr1Var)).x(mm7Var);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        switch (this.Y) {
            case 0:
                rw6 rw6Var = new rw6(this.b0, this.c0, rp1Var, 0);
                rw6Var.a0 = obj;
                return rw6Var;
            case 1:
                rw6 rw6Var2 = new rw6(this.b0, this.c0, rp1Var, 1);
                rw6Var2.a0 = obj;
                return rw6Var2;
            default:
                rw6 rw6Var3 = new rw6(this.b0, this.c0, rp1Var, 2);
                rw6Var3.a0 = obj;
                return rw6Var3;
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        oy4 oy4Var = this.c0;
        n93 n93Var = this.b0;
        hr1 hr1Var = hr1.U;
        switch (i) {
            case 0:
                int i2 = this.Z;
                if (i2 == 0) {
                    fy9.e(obj);
                    bv5 bv5Var = new bv5(oy4Var, ((gr1) this.a0).g());
                    this.Z = 1;
                    return n93Var.k(bv5Var, this) == hr1Var ? hr1Var : mm7Var;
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
                    bv5 bv5Var2 = new bv5(oy4Var, ((gr1) this.a0).g());
                    this.Z = 1;
                    return n93Var.k(bv5Var2, this) == hr1Var ? hr1Var : mm7Var;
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
                    bv5 bv5Var3 = new bv5(oy4Var, ((gr1) this.a0).g());
                    this.Z = 1;
                    return n93Var.k(bv5Var3, this) == hr1Var ? hr1Var : mm7Var;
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
