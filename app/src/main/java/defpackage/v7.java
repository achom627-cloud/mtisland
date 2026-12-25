package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class v7 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public final /* synthetic */ w7 Z;
    public final /* synthetic */ boolean a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ v7(w7 w7Var, boolean z, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.Z = w7Var;
        this.a0 = z;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        gr1 gr1Var = (gr1) obj;
        rp1 rp1Var = (rp1) obj2;
        switch (i) {
            case 0:
                ((v7) v(rp1Var, gr1Var)).x(mm7Var);
                break;
            case 1:
                ((v7) v(rp1Var, gr1Var)).x(mm7Var);
                break;
            default:
                ((v7) v(rp1Var, gr1Var)).x(mm7Var);
                break;
        }
        return mm7Var;
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        boolean z = this.a0;
        w7 w7Var = this.Z;
        switch (i) {
            case 0:
                return new v7(w7Var, z, rp1Var, 0);
            case 1:
                return new v7(w7Var, z, rp1Var, 1);
            default:
                return new v7(w7Var, z, rp1Var, 2);
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        boolean z = this.a0;
        w7 w7Var = this.Z;
        switch (i) {
            case 0:
                fy9.e(obj);
                w7Var.p(z);
                break;
            case 1:
                fy9.e(obj);
                f89.g(w7Var.e.m().a, false, true, new i41(2, w7Var.w, z));
                break;
            default:
                fy9.e(obj);
                w7Var.e.m().j0(w7Var.w, z);
                break;
        }
        return mm7Var;
    }
}
