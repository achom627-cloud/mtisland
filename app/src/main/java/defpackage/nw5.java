package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class nw5 implements z83 {
    public final /* synthetic */ float U;
    public final /* synthetic */ be1 V;
    public final /* synthetic */ int W;

    public /* synthetic */ nw5(float f, be1 be1Var, int i) {
        this.U = f;
        this.V = be1Var;
        this.W = i;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        Float fValueOf = Float.valueOf(this.U);
        be1 be1Var = this.V;
        xk6.j((zk6) obj, new bw5(((Number) xu9.f(fValueOf, be1Var)).floatValue(), be1Var, this.W));
        return mm7.a;
    }
}
