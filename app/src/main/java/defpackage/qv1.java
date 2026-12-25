package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class qv1 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public /* synthetic */ Object Z;
    public final /* synthetic */ sy1 a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qv1(sy1 sy1Var, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.a0 = sy1Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        dy4 dy4Var = (dy4) obj;
        rp1 rp1Var = (rp1) obj2;
        switch (i) {
            case 0:
                ((qv1) v(rp1Var, dy4Var)).x(mm7Var);
                break;
            case 1:
                ((qv1) v(rp1Var, dy4Var)).x(mm7Var);
                break;
            default:
                ((qv1) v(rp1Var, dy4Var)).x(mm7Var);
                break;
        }
        return mm7Var;
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        sy1 sy1Var = this.a0;
        switch (i) {
            case 0:
                qv1 qv1Var = new qv1(sy1Var, rp1Var, 0);
                qv1Var.Z = obj;
                return qv1Var;
            case 1:
                qv1 qv1Var2 = new qv1(sy1Var, rp1Var, 1);
                qv1Var2.Z = obj;
                return qv1Var2;
            default:
                qv1 qv1Var3 = new qv1(sy1Var, rp1Var, 2);
                qv1Var3.Z = obj;
                return qv1Var3;
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        sy1 sy1Var = this.a0;
        dy4 dy4Var = (dy4) this.Z;
        switch (i) {
            case 0:
                fy9.e(obj);
                dy4Var.e(sy1Var.b.u, Boolean.TRUE);
                break;
            case 1:
                fy9.e(obj);
                dy4Var.e(sy1Var.b.W, Boolean.TRUE);
                break;
            default:
                fy9.e(obj);
                ty1 ty1Var = sy1Var.b;
                Integer num = (Integer) dy4Var.c(ty1Var.w);
                hi0.s((num != null ? num.intValue() : 0) + 1, dy4Var, ty1Var.w);
                break;
        }
        return mm7Var;
    }
}
