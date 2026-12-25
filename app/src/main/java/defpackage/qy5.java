package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class qy5 extends t54 implements n93 {
    public final /* synthetic */ String V;
    public final /* synthetic */ lu4 W;
    public final /* synthetic */ py5 X;
    public final /* synthetic */ gg2 Y;
    public final /* synthetic */ tm9 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qy5(String str, lu4 lu4Var, py5 py5Var, gg2 gg2Var, tm9 tm9Var, int i) {
        super(2);
        this.V = str;
        this.W = lu4Var;
        this.X = py5Var;
        this.Y = gg2Var;
        this.Z = tm9Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        tm9 tm9Var = this.Z;
        qt9.a(this.V, this.W, this.X, this.Y, tm9Var, (ra3) obj, 49);
        return mm7.a;
    }
}
