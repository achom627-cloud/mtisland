package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class u6 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public final /* synthetic */ x6 Z;
    public final /* synthetic */ boolean a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ u6(x6 x6Var, boolean z, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.Z = x6Var;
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
                ((u6) v(rp1Var, gr1Var)).x(mm7Var);
                break;
            case 1:
                ((u6) v(rp1Var, gr1Var)).x(mm7Var);
                break;
            case 2:
                ((u6) v(rp1Var, gr1Var)).x(mm7Var);
                break;
            case 3:
                ((u6) v(rp1Var, gr1Var)).x(mm7Var);
                break;
            case 4:
                ((u6) v(rp1Var, gr1Var)).x(mm7Var);
                break;
            case 5:
                ((u6) v(rp1Var, gr1Var)).x(mm7Var);
                break;
            default:
                ((u6) v(rp1Var, gr1Var)).x(mm7Var);
                break;
        }
        return mm7Var;
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        boolean z = this.a0;
        x6 x6Var = this.Z;
        switch (i) {
            case 0:
                return new u6(x6Var, z, rp1Var, 0);
            case 1:
                return new u6(x6Var, z, rp1Var, 1);
            case 2:
                return new u6(x6Var, z, rp1Var, 2);
            case 3:
                return new u6(x6Var, z, rp1Var, 3);
            case 4:
                return new u6(x6Var, z, rp1Var, 4);
            case 5:
                return new u6(x6Var, z, rp1Var, 5);
            default:
                return new u6(x6Var, z, rp1Var, 6);
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        boolean z = this.a0;
        x6 x6Var = this.Z;
        switch (i) {
            case 0:
                fy9.e(obj);
                f89.g(x6Var.e.m().a, false, true, new i41(8, x6Var.w, z));
                break;
            case 1:
                fy9.e(obj);
                f89.g(x6Var.e.m().a, false, true, new i41(9, x6Var.w, z));
                break;
            case 2:
                fy9.e(obj);
                f89.g(x6Var.e.m().a, false, true, new i41(6, x6Var.w, z));
                break;
            case 3:
                fy9.e(obj);
                f89.g(x6Var.e.m().a, false, true, new i41(11, x6Var.w, z));
                break;
            case 4:
                fy9.e(obj);
                f89.g(x6Var.e.m().a, false, true, new i41(10, x6Var.w, z));
                break;
            case 5:
                fy9.e(obj);
                f89.g(x6Var.e.m().a, false, true, new i41(5, x6Var.w, z));
                break;
            default:
                fy9.e(obj);
                x6Var.e.m().j0(x6Var.w, z);
                break;
        }
        return mm7Var;
    }
}
