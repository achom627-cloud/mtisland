package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class x36 extends t54 implements n93 {
    public final /* synthetic */ q74 V;
    public final /* synthetic */ b46 W;
    public final /* synthetic */ String X;
    public final /* synthetic */ lu4 Y;
    public final /* synthetic */ boolean Z;
    public final /* synthetic */ lu4 a0;
    public final /* synthetic */ ij1 b0;
    public final /* synthetic */ int c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x36(q74 q74Var, b46 b46Var, String str, lu4 lu4Var, boolean z, lu4 lu4Var2, ij1 ij1Var, int i) {
        super(2);
        this.V = q74Var;
        this.W = b46Var;
        this.X = str;
        this.Y = lu4Var;
        this.Z = z;
        this.a0 = lu4Var2;
        this.b0 = ij1Var;
        this.c0 = i;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        ix9.a(this.V, this.W, this.X, this.Y, this.Z, this.a0, this.b0, (ra3) obj, hv9.j(this.c0 | 1));
        return mm7.a;
    }
}
