package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class zn7 extends ku4 implements m64 {
    public float i0;
    public float j0;

    @Override // defpackage.m64
    public final int I(ah4 ah4Var, nn4 nn4Var, int i) {
        int iE0 = nn4Var.e0(i);
        int iW = !Float.isNaN(this.j0) ? ah4Var.W(this.j0) : 0;
        return iE0 < iW ? iW : iE0;
    }

    @Override // defpackage.m64
    public final int X(ah4 ah4Var, nn4 nn4Var, int i) {
        int iX = nn4Var.X(i);
        int iW = !Float.isNaN(this.i0) ? ah4Var.W(this.i0) : 0;
        return iX < iW ? iW : iX;
    }

    @Override // defpackage.m64
    public final un4 e(vn4 vn4Var, nn4 nn4Var, long j) {
        int iJ;
        int i;
        if (Float.isNaN(this.i0) || in1.j(j) != 0) {
            iJ = in1.j(j);
        } else {
            int iW = vn4Var.W(this.i0);
            iJ = in1.h(j);
            if (iW < 0) {
                iW = 0;
            }
            if (iW <= iJ) {
                iJ = iW;
            }
        }
        int iH = in1.h(j);
        if (Float.isNaN(this.j0) || in1.i(j) != 0) {
            i = in1.i(j);
        } else {
            int iW2 = vn4Var.W(this.j0);
            i = in1.g(j);
            int i2 = iW2 >= 0 ? iW2 : 0;
            if (i2 <= i) {
                i = i2;
            }
        }
        tl5 tl5VarE = nn4Var.e(jn1.a(iJ, iH, i, in1.g(j)));
        return vn4Var.p0(tl5VarE.U, tl5VarE.V, lr2.U, new d0(tl5VarE, 27));
    }

    @Override // defpackage.m64
    public final int g(ah4 ah4Var, nn4 nn4Var, int i) {
        int iC0 = nn4Var.c0(i);
        int iW = !Float.isNaN(this.i0) ? ah4Var.W(this.i0) : 0;
        return iC0 < iW ? iW : iC0;
    }

    @Override // defpackage.m64
    public final int r(ah4 ah4Var, nn4 nn4Var, int i) {
        int iG = nn4Var.g(i);
        int iW = !Float.isNaN(this.j0) ? ah4Var.W(this.j0) : 0;
        return iG < iW ? iW : iG;
    }
}
