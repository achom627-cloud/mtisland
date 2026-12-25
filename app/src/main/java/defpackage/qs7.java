package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class qs7 {
    public final boolean a;
    public final ps7 b;
    public final int c;
    public final mv1[] d;
    public int e;
    public final float[] f;
    public final float[] g;
    public final float[] h;

    public qs7(boolean z, ps7 ps7Var) {
        int i;
        this.a = z;
        this.b = ps7Var;
        if (z && ps7Var.equals(ps7.U)) {
            ev2.r("Lsq2 not (yet) supported for differential axes");
            throw null;
        }
        int iOrdinal = ps7Var.ordinal();
        if (iOrdinal == 0) {
            i = 3;
        } else {
            if (iOrdinal != 1) {
                ev2.m();
                throw null;
            }
            i = 2;
        }
        this.c = i;
        this.d = new mv1[20];
        this.f = new float[20];
        this.g = new float[20];
        this.h = new float[3];
    }

    public final void a(float f, long j) {
        int i = (this.e + 1) % 20;
        this.e = i;
        mv1[] mv1VarArr = this.d;
        mv1 mv1Var = mv1VarArr[i];
        if (mv1Var != null) {
            mv1Var.a = j;
            mv1Var.b = f;
        } else {
            mv1 mv1Var2 = new mv1();
            mv1Var2.a = j;
            mv1Var2.b = f;
            mv1VarArr[i] = mv1Var2;
        }
    }

    public final float b() {
        boolean z;
        ps7 ps7Var;
        float[] fArr;
        int i;
        float[] fArr2;
        int i2;
        float f;
        float f2;
        float fSignum;
        int i3 = this.e;
        mv1[] mv1VarArr = this.d;
        mv1 mv1Var = mv1VarArr[i3];
        if (mv1Var == null) {
            return 0.0f;
        }
        int i4 = 0;
        mv1 mv1Var2 = mv1Var;
        do {
            mv1 mv1Var3 = mv1VarArr[i3];
            z = this.a;
            ps7Var = this.b;
            float[] fArr3 = this.f;
            fArr = this.g;
            if (mv1Var3 == null) {
                i = i4;
                fArr2 = fArr3;
                i2 = 1;
                f = 0.0f;
            } else {
                long j = mv1Var.a;
                i = i4;
                f = 0.0f;
                long j2 = mv1Var3.a;
                float f3 = j - j2;
                fArr2 = fArr3;
                i2 = 1;
                float fAbs = Math.abs(j2 - mv1Var2.a);
                mv1Var2 = (ps7Var == ps7.U || z) ? mv1Var3 : mv1Var;
                if (f3 <= 100.0f && fAbs <= 40.0f) {
                    fArr2[i] = mv1Var3.b;
                    fArr[i] = -f3;
                    if (i3 == 0) {
                        i3 = 20;
                    }
                    i3--;
                    i4 = i + 1;
                }
            }
            i4 = i;
            break;
        } while (i4 < 20);
        if (i4 < this.c) {
            return f;
        }
        int iOrdinal = ps7Var.ordinal();
        if (iOrdinal == 0) {
            try {
                float[] fArr4 = this.h;
                ro8.e(fArr, fArr2, i4, fArr4);
                f2 = fArr4[1];
            } catch (IllegalArgumentException unused) {
                f2 = f;
            }
            fSignum = f2;
        } else {
            if (iOrdinal != i2) {
                ev2.m();
                return f;
            }
            int i5 = i4 - i2;
            float f4 = fArr[i5];
            int i6 = i5;
            float f5 = f;
            while (i6 > 0) {
                int i7 = i6 - 1;
                float f6 = fArr[i7];
                if (f4 != f6) {
                    float f7 = (z ? -fArr2[i7] : fArr2[i6] - fArr2[i7]) / (f4 - f6);
                    float fAbs2 = (Math.abs(f7) * (f7 - (Math.signum(f5) * ((float) Math.sqrt(Math.abs(f5) * 2.0f))))) + f5;
                    if (i6 == i5) {
                        fAbs2 *= 0.5f;
                    }
                    f5 = fAbs2;
                }
                i6--;
                f4 = f6;
            }
            fSignum = Math.signum(f5) * ((float) Math.sqrt(Math.abs(f5) * 2.0f));
        }
        return fSignum * 1000.0f;
    }

    public final float c(float f) {
        if (f <= 0.0f) {
            vv3.b("maximumVelocity should be a positive value. You specified=" + f);
        }
        float fB = b();
        if (fB == 0.0f || Float.isNaN(fB)) {
            return 0.0f;
        }
        if (fB <= 0.0f) {
            float f2 = -f;
            if (fB < f2) {
                return f2;
            }
        } else if (fB > f) {
            return f;
        }
        return fB;
    }

    public /* synthetic */ qs7() {
        this(false, ps7.U);
    }

    public qs7(boolean z) {
        this(z, ps7.V);
    }
}
