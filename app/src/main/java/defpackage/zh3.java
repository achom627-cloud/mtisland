package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class zh3 {
    public final int a;
    public final float[] b;
    public final float[] c;
    public final float[] d;
    public final float[] e;
    public final float[] f;
    public final float[] g;
    public final float[] h;
    public final float[] i;
    public final float[] j;
    public final int[] k;
    public int l;

    public zh3(int i) {
        this.a = i;
        this.b = new float[i];
        this.c = new float[i];
        this.d = new float[i];
        this.e = new float[i];
        this.f = new float[i];
        this.g = new float[i];
        this.h = new float[i];
        this.i = new float[i];
        this.j = new float[i];
        this.k = new int[i];
    }

    public final void a(float f, float f2, float f3, float f4, float f5, float f6, rz5 rz5Var) {
        rz5Var.getClass();
        int i = this.l;
        if (i >= this.a) {
            return;
        }
        this.l = i + 1;
        this.b[i] = f;
        this.c[i] = f2;
        this.d[i] = f3;
        this.e[i] = f4;
        this.f[i] = 0.0f;
        this.g[i] = f5;
        this.h[i] = f6;
        this.i[i] = rz5Var.c() * 6.2831855f;
        this.j[i] = (rz5Var.c() * 7.0f) + 5.0f;
        this.k[i] = rz5Var.e(3);
    }

    public final void b(float f, float f2) {
        float fExp = (float) Math.exp((-f2) * f);
        int i = 0;
        while (true) {
            int i2 = this.l;
            if (i >= i2) {
                return;
            }
            float[] fArr = this.f;
            float f3 = fArr[i] + f;
            fArr[i] = f3;
            float[] fArr2 = this.g;
            float f4 = fArr2[i];
            float[] fArr3 = this.e;
            float[] fArr4 = this.d;
            float[] fArr5 = this.c;
            float[] fArr6 = this.b;
            if (f3 >= f4) {
                int i3 = i2 - 1;
                this.l = i3;
                if (i != i3) {
                    fArr6[i] = fArr6[i3];
                    fArr5[i] = fArr5[i3];
                    fArr4[i] = fArr4[i3];
                    fArr3[i] = fArr3[i3];
                    fArr[i] = fArr[i3];
                    fArr2[i] = fArr2[i3];
                    float[] fArr7 = this.h;
                    fArr7[i] = fArr7[i3];
                    float[] fArr8 = this.i;
                    fArr8[i] = fArr8[i3];
                    float[] fArr9 = this.j;
                    fArr9[i] = fArr9[i3];
                    int[] iArr = this.k;
                    iArr[i] = iArr[i3];
                }
            } else {
                fArr4[i] = fArr4[i] * fExp;
                fArr3[i] = fArr3[i] * fExp;
                fArr6[i] = (fArr4[i] * f) + fArr6[i];
                fArr5[i] = (fArr3[i] * f) + fArr5[i];
                i++;
            }
        }
    }
}
