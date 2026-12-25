package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class bv5 implements oy4, gr1 {
    public final /* synthetic */ oy4 U;
    public final xq1 V;

    public bv5(oy4 oy4Var, xq1 xq1Var) {
        this.U = oy4Var;
        this.V = xq1Var;
    }

    @Override // defpackage.gr1
    public final xq1 g() {
        return this.V;
    }

    @Override // defpackage.qz6
    public final Object getValue() {
        return this.U.getValue();
    }

    @Override // defpackage.oy4
    public final void setValue(Object obj) {
        this.U.setValue(obj);
    }
}
