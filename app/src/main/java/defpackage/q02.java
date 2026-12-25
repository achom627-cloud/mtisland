package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class q02 extends e67 implements n93 {
    public /* synthetic */ Object Y;
    public final /* synthetic */ boolean Z;
    public final /* synthetic */ d12 a0;
    public final /* synthetic */ boolean b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q02(boolean z, d12 d12Var, boolean z2, rp1 rp1Var) {
        super(2, rp1Var);
        this.Z = z;
        this.a0 = d12Var;
        this.b0 = z2;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        q02 q02Var = (q02) v((rp1) obj2, (dy4) obj);
        mm7 mm7Var = mm7.a;
        q02Var.x(mm7Var);
        return mm7Var;
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        q02 q02Var = new q02(this.Z, this.a0, this.b0, rp1Var);
        q02Var.Y = obj;
        return q02Var;
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        dy4 dy4Var = (dy4) this.Y;
        fy9.e(obj);
        ty1 ty1Var = this.a0.b;
        dy4Var.e(this.Z ? ty1Var.S0 : ty1Var.T0, Boolean.valueOf(this.b0));
        return mm7.a;
    }
}
