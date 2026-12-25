package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class zf1 implements x83 {
    public final /* synthetic */ dt7 U;
    public final /* synthetic */ long V;
    public final /* synthetic */ cg1 W;
    public final /* synthetic */ fi5 X;
    public final /* synthetic */ fi5 Y;
    public final /* synthetic */ fi5 Z;
    public final /* synthetic */ oy4 a0;
    public final /* synthetic */ oy4 b0;

    public zf1(long j, cg1 cg1Var, oy4 oy4Var, oy4 oy4Var2, fi5 fi5Var, fi5 fi5Var2, fi5 fi5Var3, dt7 dt7Var) {
        this.U = dt7Var;
        this.V = j;
        this.W = cg1Var;
        this.X = fi5Var;
        this.Y = fi5Var2;
        this.Z = fi5Var3;
        this.a0 = oy4Var;
        this.b0 = oy4Var2;
    }

    @Override // defpackage.x83
    public final Object c() {
        this.U.d();
        d19.c(this.W, this.X, this.Y, this.Z, this.a0, this.V, false);
        this.b0.setValue(new ef1(this.V));
        return mm7.a;
    }
}
