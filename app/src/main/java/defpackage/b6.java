package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class b6 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public final /* synthetic */ e6 Z;
    public final /* synthetic */ boolean a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b6(e6 e6Var, boolean z, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.Z = e6Var;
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
                ((b6) v(rp1Var, gr1Var)).x(mm7Var);
                break;
            default:
                ((b6) v(rp1Var, gr1Var)).x(mm7Var);
                break;
        }
        return mm7Var;
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        boolean z = this.a0;
        e6 e6Var = this.Z;
        switch (i) {
            case 0:
                return new b6(e6Var, z, rp1Var, 0);
            default:
                return new b6(e6Var, z, rp1Var, 1);
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        boolean z = this.a0;
        e6 e6Var = this.Z;
        switch (i) {
            case 0:
                fy9.e(obj);
                e6Var.p(z);
                break;
            default:
                fy9.e(obj);
                f89.g(e6Var.e.m().a, false, true, new i41(13, e6Var.w, z));
                break;
        }
        return mm7Var;
    }
}
