package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class pn0 extends e67 implements n93 {
    public /* synthetic */ int Y;
    public final /* synthetic */ int Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pn0(int i, rp1 rp1Var) {
        super(2, rp1Var);
        this.Z = i;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        return ((pn0) v((rp1) obj2, Integer.valueOf(((Number) obj).intValue()))).x(mm7.a);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        pn0 pn0Var = new pn0(this.Z, rp1Var);
        pn0Var.Y = ((Number) obj).intValue();
        return pn0Var;
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        fy9.e(obj);
        return Boolean.valueOf(i != this.Z);
    }
}
