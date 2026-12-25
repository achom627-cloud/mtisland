package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class pq0 extends e67 implements n93 {
    public /* synthetic */ float Y;
    public final /* synthetic */ qz6 Z;
    public final /* synthetic */ zz0 a0;
    public final /* synthetic */ float b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pq0(qz6 qz6Var, zz0 zz0Var, float f, rp1 rp1Var) {
        super(2, rp1Var);
        this.Z = qz6Var;
        this.a0 = zz0Var;
        this.b0 = f;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        return ((pq0) v((rp1) obj2, Float.valueOf(((Number) obj).floatValue()))).x(mm7.a);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        pq0 pq0Var = new pq0(this.Z, this.a0, this.b0, rp1Var);
        pq0Var.Y = ((Number) obj).floatValue();
        return pq0Var;
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        float f = this.Y;
        fy9.e(obj);
        return Boolean.valueOf(oz3.d(this.Z.getValue(), this.a0) && Math.abs(f - this.b0) > 0.5f);
    }
}
