package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class oi5 extends ku4 implements m64 {
    public float i0;
    public gi5 j0;

    @Override // defpackage.m64
    public final un4 e(vn4 vn4Var, nn4 nn4Var, long j) {
        gi5 gi5Var = this.j0;
        int iRound = (gi5Var == null || ((Number) gi5Var.getValue()).intValue() == Integer.MAX_VALUE) ? Integer.MAX_VALUE : Math.round(((Number) gi5Var.getValue()).floatValue() * this.i0);
        int iJ = iRound != Integer.MAX_VALUE ? iRound : in1.j(j);
        int i = in1.i(j);
        if (iRound == Integer.MAX_VALUE) {
            iRound = in1.h(j);
        }
        tl5 tl5VarE = nn4Var.e(jn1.a(iJ, iRound, i, in1.g(j)));
        return vn4Var.p0(tl5VarE.U, tl5VarE.V, lr2.U, new d0(tl5VarE, 13));
    }
}
