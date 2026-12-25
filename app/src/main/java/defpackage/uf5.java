package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class uf5 extends ku4 implements m64 {
    public float i0;
    public float j0;
    public float k0;
    public float l0;
    public boolean m0;

    @Override // defpackage.m64
    public final un4 e(vn4 vn4Var, nn4 nn4Var, long j) {
        int iW = vn4Var.W(this.k0) + vn4Var.W(this.i0);
        int iW2 = vn4Var.W(this.l0) + vn4Var.W(this.j0);
        tl5 tl5VarE = nn4Var.e(jn1.i(-iW, -iW2, j));
        return vn4Var.p0(jn1.g(tl5VarE.U + iW, j), jn1.f(tl5VarE.V + iW2, j), lr2.U, new z94(22, this, tl5VarE));
    }
}
