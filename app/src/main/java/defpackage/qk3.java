package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class qk3 implements sn4 {
    public final /* synthetic */ ec5 a;
    public final /* synthetic */ float b;
    public final /* synthetic */ uk3 c;
    public final /* synthetic */ oy4 d;
    public final /* synthetic */ fi5 e;

    public qk3(ec5 ec5Var, float f, uk3 uk3Var, oy4 oy4Var, fi5 fi5Var) {
        this.a = ec5Var;
        this.b = f;
        this.c = uk3Var;
        this.d = oy4Var;
        this.e = fi5Var;
    }

    @Override // defpackage.sn4
    public final un4 f(vn4 vn4Var, List list, long j) {
        vn4Var.getClass();
        list.getClass();
        int iW = vn4Var.W(rk3.n);
        int iW2 = vn4Var.W(rk3.o);
        nn4 nn4Var = (nn4) df1.F(list);
        int iW3 = vn4Var.W(rk3.r);
        int iH = in1.h(j) - (iW * 2);
        if (iH < 0) {
            iH = 0;
        }
        tl5 tl5VarE = nn4Var.e(jn1.b(0, Math.min(iW3, iH), 0, 0, 13));
        x16 x16Var = this.a.a;
        int iH2 = in1.h(j);
        int iG = in1.g(j);
        int iW4 = iG - vn4Var.W(this.b);
        if (iW4 < 0) {
            iW4 = 0;
        }
        long jC = x16Var.c();
        float f = x16Var.d;
        Boolean boolValueOf = Boolean.valueOf(Float.intBitsToFloat((int) (jC & 4294967295L)) > ((float) iW4) * 0.6f || (((float) iW2) + f) + ((float) tl5VarE.V) > ((float) (iW4 - iW)));
        oy4 oy4Var = this.d;
        oy4Var.setValue(boolValueOf);
        int i = ln4.i(Float.intBitsToFloat((int) (x16Var.c() >> 32)) - (tl5VarE.U / 2.0f));
        int i2 = (iH2 - tl5VarE.U) - iW;
        if (i2 < iW) {
            i2 = iW;
        }
        int iC = xu9.c(i, iW, i2);
        int i3 = ln4.i(((Boolean) oy4Var.getValue()).booleanValue() ? (x16Var.b - iW2) - tl5VarE.V : f + iW2);
        int i4 = (iW4 - tl5VarE.V) - iW;
        if (i4 < iW) {
            i4 = iW;
        }
        int iC2 = xu9.c(i3, iW, i4);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (x16Var.c() >> 32));
        float f2 = iC;
        float f3 = fIntBitsToFloat - f2;
        int i5 = tl5VarE.U;
        this.e.k(xu9.b(f3 / (i5 >= 1 ? i5 : 1), 0.0f, 1.0f));
        this.c.e = new x16(f2, iC2, tl5VarE.U + iC, tl5VarE.V + iC2);
        return vn4Var.p0(iH2, iG, lr2.U, new pk3(tl5VarE, iC, iC2, 0));
    }
}
