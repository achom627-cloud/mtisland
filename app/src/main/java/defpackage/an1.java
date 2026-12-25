package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class an1 extends bn1 {
    public final d76 e;
    public final d76 f;
    public final float[] g;

    public an1(d76 d76Var, d76 d76Var2) {
        float[] fArrG;
        super(d76Var2, d76Var, d76Var2, null);
        this.e = d76Var;
        this.f = d76Var2;
        float[] fArr = (float[]) i86.Y.V;
        dx7 dx7Var = d76Var.d;
        float[] fArr2 = d76Var.i;
        dx7 dx7Var2 = d76Var2.d;
        float[] fArr3 = d76Var2.j;
        if (n19.c(dx7Var, dx7Var2)) {
            fArrG = n19.g(fArr3, fArr2);
        } else {
            float[] fArrA = dx7Var.a();
            float[] fArrA2 = dx7Var2.a();
            dx7 dx7Var3 = c99.b;
            fArrG = n19.g(n19.c(dx7Var2, dx7Var3) ? fArr3 : n19.f(n19.g(n19.b(fArr, fArrA2, new float[]{0.964212f, 1.0f, 0.825188f}), d76Var2.i)), n19.c(dx7Var, dx7Var3) ? fArr2 : n19.g(n19.b(fArr, fArrA, new float[]{0.964212f, 1.0f, 0.825188f}), fArr2));
        }
        this.g = fArrG;
    }

    @Override // defpackage.bn1
    public final long a(long j) {
        float fI = ef1.i(j);
        float fH = ef1.h(j);
        float f = ef1.f(j);
        float fE = ef1.e(j);
        z66 z66Var = this.e.p;
        float fA = (float) z66Var.a(fI);
        float fA2 = (float) z66Var.a(fH);
        float fA3 = (float) z66Var.a(f);
        float[] fArr = this.g;
        float f2 = (fArr[6] * fA3) + (fArr[3] * fA2) + (fArr[0] * fA);
        float f3 = (fArr[7] * fA3) + (fArr[4] * fA2) + (fArr[1] * fA);
        float f4 = (fArr[8] * fA3) + (fArr[5] * fA2) + (fArr[2] * fA);
        d76 d76Var = this.f;
        float fA4 = (float) d76Var.m.a(f2);
        z66 z66Var2 = d76Var.m;
        return hw4.a(fA4, (float) z66Var2.a(f3), (float) z66Var2.a(f4), fE, d76Var);
    }
}
