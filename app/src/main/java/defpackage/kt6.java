package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class kt6 extends t54 implements z83 {
    public final /* synthetic */ lt6 V;
    public final /* synthetic */ long W;
    public final /* synthetic */ int X;
    public final /* synthetic */ int Y;
    public final /* synthetic */ vn4 Z;
    public final /* synthetic */ tl5 a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kt6(lt6 lt6Var, long j, int i, int i2, vn4 vn4Var, tl5 tl5Var) {
        super(1);
        this.V = lt6Var;
        this.W = j;
        this.X = i;
        this.Y = i2;
        this.Z = vn4Var;
        this.a0 = tl5Var;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        sl5.k((sl5) obj, this.a0, this.V.k0.a(this.W, (((long) this.Y) & 4294967295L) | (((long) this.X) << 32), this.Z.getLayoutDirection()));
        return mm7.a;
    }
}
