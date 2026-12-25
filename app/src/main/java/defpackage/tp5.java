package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class tp5 implements o93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ float V;
    public final /* synthetic */ float W;

    public /* synthetic */ tp5(float f, float f2, int i) {
        this.U = i;
        this.V = f;
        this.W = f2;
    }

    @Override // defpackage.o93
    public final Object h(Object obj, Object obj2, Object obj3) {
        int i = this.U;
        lr2 lr2Var = lr2.U;
        float f = this.W;
        float f2 = this.V;
        vn4 vn4Var = (vn4) obj;
        nn4 nn4Var = (nn4) obj2;
        in1 in1Var = (in1) obj3;
        switch (i) {
            case 0:
                vn4Var.getClass();
                nn4Var.getClass();
                int iW = vn4Var.W(f2);
                tl5 tl5VarE = nn4Var.e(jn1.b(iW, iW, 0, 0, 12));
                return vn4Var.p0(ln4.i(tl5VarE.U * f), ln4.i(tl5VarE.V * f), lr2Var, new q60(tl5VarE, f, 4));
            default:
                vn4Var.getClass();
                nn4Var.getClass();
                int iW2 = vn4Var.W(f2);
                int iW3 = vn4Var.W(f);
                int i2 = iW2 * 2;
                int iJ = in1.j(in1Var.a) + i2;
                long j = in1Var.a;
                int iH = in1.d(j) ? in1.h(j) + i2 : in1.h(j);
                int i3 = iW3 * 2;
                int i4 = in1.i(j) + i3;
                boolean zC = in1.c(j);
                int iG = in1.g(j);
                if (zC) {
                    iG += i3;
                }
                if (iH < iJ || iG < i4 || iJ < 0 || i4 < 0) {
                    xv3.a("maxWidth must be >= than minWidth,\nmaxHeight must be >= than minHeight,\nminWidth and minHeight must be >= 0");
                }
                tl5 tl5VarE2 = nn4Var.e(jn1.h(iJ, iH, i4, iG));
                int i5 = tl5VarE2.U - i2;
                if (i5 < 0) {
                    i5 = 0;
                }
                int i6 = tl5VarE2.V - i3;
                return vn4Var.p0(i5, i6 >= 0 ? i6 : 0, lr2Var, new pk3(tl5VarE2, iW2, iW3, 4));
        }
    }
}
