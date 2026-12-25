package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ol2 extends e67 implements n93 {
    public final /* synthetic */ sl2 Y;
    public final /* synthetic */ boolean Z;
    public final /* synthetic */ boolean a0;
    public final /* synthetic */ long b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ol2(long j, rp1 rp1Var, sl2 sl2Var, boolean z, boolean z2) {
        super(2, rp1Var);
        this.Y = sl2Var;
        this.Z = z;
        this.a0 = z2;
        this.b0 = j;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        ol2 ol2Var = (ol2) v((rp1) obj2, (gr1) obj);
        mm7 mm7Var = mm7.a;
        ol2Var.x(mm7Var);
        return mm7Var;
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        return new ol2(this.b0, rp1Var, this.Y, this.Z, this.a0);
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        fy9.e(obj);
        long j = this.b0;
        sl2 sl2Var = this.Y;
        xq7.I(sl2Var, new nl2(j, (rp1) null, sl2Var, this.Z, this.a0));
        return mm7.a;
    }
}
