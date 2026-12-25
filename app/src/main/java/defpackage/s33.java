package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class s33 implements t13 {
    public final /* synthetic */ t13 U;
    public final /* synthetic */ c86 V;
    public final /* synthetic */ boolean W;
    public final /* synthetic */ z83 X;

    public s33(t13 t13Var, c86 c86Var, boolean z, z83 z83Var) {
        this.U = t13Var;
        this.V = c86Var;
        this.W = z;
        this.X = z83Var;
    }

    @Override // defpackage.t13
    public final Object a(u13 u13Var, rp1 rp1Var) {
        Object objA = this.U.a(new r33(u13Var, this.V, this.W, this.X), rp1Var);
        return objA == hr1.U ? objA : mm7.a;
    }
}
