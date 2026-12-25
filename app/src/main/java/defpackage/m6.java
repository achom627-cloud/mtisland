package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class m6 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public final /* synthetic */ n6 Z;
    public final /* synthetic */ boolean a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m6(n6 n6Var, boolean z, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.Z = n6Var;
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
                ((m6) v(rp1Var, gr1Var)).x(mm7Var);
                break;
            default:
                ((m6) v(rp1Var, gr1Var)).x(mm7Var);
                break;
        }
        return mm7Var;
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        boolean z = this.a0;
        n6 n6Var = this.Z;
        switch (i) {
            case 0:
                return new m6(n6Var, z, rp1Var, 0);
            default:
                return new m6(n6Var, z, rp1Var, 1);
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        boolean z = this.a0;
        n6 n6Var = this.Z;
        switch (i) {
            case 0:
                fy9.e(obj);
                f89.g(n6Var.e.m().a, false, true, new i41(3, n6Var.w, z));
                break;
            default:
                fy9.e(obj);
                n6Var.e.m().j0(n6Var.w, z);
                break;
        }
        return mm7Var;
    }
}
