package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class zj extends t54 implements n93 {
    public final /* synthetic */ Object V;
    public final /* synthetic */ lu4 W;
    public final /* synthetic */ z83 X;
    public final /* synthetic */ o9 Y;
    public final /* synthetic */ String Z;
    public final /* synthetic */ z83 a0;
    public final /* synthetic */ p93 b0;
    public final /* synthetic */ int c0;
    public final /* synthetic */ int d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zj(Object obj, lu4 lu4Var, z83 z83Var, o9 o9Var, String str, z83 z83Var2, p93 p93Var, int i, int i2) {
        super(2);
        this.V = obj;
        this.W = lu4Var;
        this.X = z83Var;
        this.Y = o9Var;
        this.Z = str;
        this.a0 = z83Var2;
        this.b0 = p93Var;
        this.c0 = i;
        this.d0 = i2;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        ln4.b(this.V, this.W, this.X, this.Y, this.Z, this.a0, this.b0, (ra3) obj, hv9.j(this.c0 | 1), this.d0);
        return mm7.a;
    }
}
