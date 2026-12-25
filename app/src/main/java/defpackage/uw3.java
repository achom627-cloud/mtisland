package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public class uw3 extends qw3 implements m64 {
    public fy7 k0;

    public uw3(fy7 fy7Var) {
        this.k0 = fy7Var;
    }

    @Override // defpackage.qw3
    public final fy7 X0(fy7 fy7Var) {
        return new jm7(fy7Var, this.k0);
    }

    @Override // defpackage.qw3
    public final void Y0() {
        super.Y0();
        k8a.b(this);
    }

    @Override // defpackage.m64
    public final un4 e(vn4 vn4Var, nn4 nn4Var, long j) {
        int iD = this.j0.d(vn4Var, vn4Var.getLayoutDirection()) - this.i0.d(vn4Var, vn4Var.getLayoutDirection());
        int iB = this.j0.b(vn4Var) - this.i0.b(vn4Var);
        int iC = (this.j0.c(vn4Var, vn4Var.getLayoutDirection()) - this.i0.c(vn4Var, vn4Var.getLayoutDirection())) + iD;
        int iA = (this.j0.a(vn4Var) - this.i0.a(vn4Var)) + iB;
        tl5 tl5VarE = nn4Var.e(jn1.i(-iC, -iA, j));
        return vn4Var.p0(jn1.g(tl5VarE.U + iC, j), jn1.f(tl5VarE.V + iA, j), lr2.U, new pk3(tl5VarE, iD, iB, 1));
    }
}
