package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class yz2 extends ku4 implements m64 {
    public me2 i0;
    public float j0;

    @Override // defpackage.m64
    public final un4 e(vn4 vn4Var, nn4 nn4Var, long j) {
        int iJ;
        int iH;
        int iG;
        int i;
        if (!in1.d(j) || this.i0 == me2.U) {
            iJ = in1.j(j);
            iH = in1.h(j);
        } else {
            int iRound = Math.round(in1.h(j) * this.j0);
            int iJ2 = in1.j(j);
            iJ = in1.h(j);
            if (iRound < iJ2) {
                iRound = iJ2;
            }
            if (iRound <= iJ) {
                iJ = iRound;
            }
            iH = iJ;
        }
        if (!in1.c(j) || this.i0 == me2.V) {
            int i2 = in1.i(j);
            int iG2 = in1.g(j);
            iG = i2;
            i = iG2;
        } else {
            int iRound2 = Math.round(in1.g(j) * this.j0);
            int i3 = in1.i(j);
            iG = in1.g(j);
            if (iRound2 < i3) {
                iRound2 = i3;
            }
            if (iRound2 <= iG) {
                iG = iRound2;
            }
            i = iG;
        }
        tl5 tl5VarE = nn4Var.e(jn1.a(iJ, iH, iG, i));
        return vn4Var.p0(tl5VarE.U, tl5VarE.V, lr2.U, new d0(tl5VarE, 5));
    }
}
