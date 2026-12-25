package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class p6 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public final /* synthetic */ q6 Z;
    public final /* synthetic */ long a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p6(q6 q6Var, long j, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.Z = q6Var;
        this.a0 = j;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        gr1 gr1Var = (gr1) obj;
        rp1 rp1Var = (rp1) obj2;
        switch (i) {
            case 0:
                ((p6) v(rp1Var, gr1Var)).x(mm7Var);
                break;
            default:
                ((p6) v(rp1Var, gr1Var)).x(mm7Var);
                break;
        }
        return mm7Var;
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        switch (this.Y) {
            case 0:
                return new p6(this.Z, this.a0, rp1Var, 0);
            default:
                return new p6(this.Z, this.a0, rp1Var, 1);
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        q6 q6Var = this.Z;
        switch (i) {
            case 0:
                fy9.e(obj);
                f89.g(q6Var.e.m().a, false, true, new gn0(10, this.a0, q6Var.w));
                break;
            default:
                fy9.e(obj);
                f89.g(q6Var.e.m().a, false, true, new gn0(8, this.a0, q6Var.w));
                break;
        }
        return mm7Var;
    }
}
