package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class zf7 implements o93 {
    public final /* synthetic */ ru3 U;
    public final /* synthetic */ bg7 V;
    public final /* synthetic */ boolean W;
    public final /* synthetic */ y76 X;
    public final /* synthetic */ x83 Y;

    public zf7(ru3 ru3Var, bg7 bg7Var, boolean z, y76 y76Var, x83 x83Var) {
        this.U = ru3Var;
        this.V = bg7Var;
        this.W = z;
        this.X = y76Var;
        this.Y = x83Var;
    }

    @Override // defpackage.o93
    public final Object h(Object obj, Object obj2, Object obj3) {
        ra3 ra3Var = (ra3) obj2;
        ((Number) obj3).intValue();
        ra3Var.a0(-1525724089);
        Object objO = ra3Var.O();
        if (objO == wk1.a) {
            objO = hi0.e(ra3Var);
        }
        nx4 nx4Var = (nx4) objO;
        lu4 lu4VarC = nu3.a(iu4.b, nx4Var, this.U).c(new ri7(this.V, nx4Var, null, this.W, this.X, this.Y));
        ra3Var.p(false);
        return lu4VarC;
    }
}
