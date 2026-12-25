package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class xf5 extends ku4 implements m64 {
    public wf5 i0;

    @Override // defpackage.m64
    public final un4 e(vn4 vn4Var, nn4 nn4Var, long j) {
        float fB = this.i0.b(vn4Var.getLayoutDirection());
        float fD = this.i0.d();
        float fC = this.i0.c(vn4Var.getLayoutDirection());
        float fA = this.i0.a();
        if (!((ch2.a(fB, 0.0f) >= 0) & (ch2.a(fD, 0.0f) >= 0) & (ch2.a(fC, 0.0f) >= 0) & (ch2.a(fA, 0.0f) >= 0))) {
            tv3.a("Padding must be non-negative");
        }
        int iW = vn4Var.W(fB);
        int iW2 = vn4Var.W(fC) + iW;
        int iW3 = vn4Var.W(fD);
        int iW4 = vn4Var.W(fA) + iW3;
        tl5 tl5VarE = nn4Var.e(jn1.i(-iW2, -iW4, j));
        return vn4Var.p0(jn1.g(tl5VarE.U + iW2, j), jn1.f(tl5VarE.V + iW4, j), lr2.U, new pk3(tl5VarE, iW, iW3, 3));
    }
}
