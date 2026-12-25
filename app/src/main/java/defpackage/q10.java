package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class q10 extends e67 implements n93 {
    public final /* synthetic */ boolean Y;
    public final /* synthetic */ u10 Z;
    public final /* synthetic */ float a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q10(boolean z, u10 u10Var, float f, rp1 rp1Var) {
        super(2, rp1Var);
        this.Y = z;
        this.Z = u10Var;
        this.a0 = f;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        q10 q10Var = (q10) v((rp1) obj2, (gr1) obj);
        mm7 mm7Var = mm7.a;
        q10Var.x(mm7Var);
        return mm7Var;
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        return new q10(this.Y, this.Z, this.a0, rp1Var);
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        fy9.e(obj);
        float f = this.a0;
        boolean z = this.Y;
        u10 u10Var = this.Z;
        if (z) {
            f89.g(u10Var.e.m().a, false, true, new n41(f, u10Var.w, 0));
        } else {
            f89.g(u10Var.e.m().a, false, true, new n41(f, u10Var.w, 1));
        }
        return mm7.a;
    }
}
