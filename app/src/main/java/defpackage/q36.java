package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class q36 extends t54 implements n93 {
    public final /* synthetic */ b46 V;
    public final /* synthetic */ String W;
    public final /* synthetic */ lu4 X;
    public final /* synthetic */ boolean Y;
    public final /* synthetic */ boolean Z;
    public final /* synthetic */ ij1 a0;
    public final /* synthetic */ int b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q36(b46 b46Var, String str, lu4 lu4Var, boolean z, boolean z2, ij1 ij1Var, int i) {
        super(2);
        this.V = b46Var;
        this.W = str;
        this.X = lu4Var;
        this.Y = z;
        this.Z = z2;
        this.a0 = ij1Var;
        this.b0 = i;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        gx9.a(this.V, this.W, this.X, this.Y, this.Z, this.a0, (ra3) obj, hv9.j(this.b0 | 1));
        return mm7.a;
    }
}
