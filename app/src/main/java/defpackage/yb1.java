package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class yb1 implements o93 {
    public final /* synthetic */ ru3 U;
    public final /* synthetic */ boolean V;
    public final /* synthetic */ y76 W;
    public final /* synthetic */ x83 X;

    public yb1(ru3 ru3Var, boolean z, y76 y76Var, x83 x83Var) {
        this.U = ru3Var;
        this.V = z;
        this.W = y76Var;
        this.X = x83Var;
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
        lu4 lu4VarC = nu3.a(iu4.b, nx4Var, this.U).c(new xb1(nx4Var, null, false, this.V, null, this.W, this.X));
        ra3Var.p(false);
        return lu4VarC;
    }
}
