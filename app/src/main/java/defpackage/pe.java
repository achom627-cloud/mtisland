package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class pe {
    public static final float[] a;

    static {
        float f;
        float fX;
        float f2;
        float f3;
        float f4;
        float f5;
        float fX2;
        float f6;
        float f7;
        float f8;
        float[] fArr = new float[101];
        a = fArr;
        float[] fArr2 = new float[101];
        float f9 = 0.0f;
        int i = 0;
        float f10 = 0.0f;
        while (true) {
            float f11 = 1.0f;
            if (i >= 100) {
                fArr2[100] = 1.0f;
                fArr[100] = 1.0f;
                return;
            }
            float f12 = i / 100.0f;
            float f13 = 1.0f;
            while (true) {
                f = 2.0f;
                fX = uq1.x(f13, f9, 2.0f, f9);
                f2 = f11 - fX;
                f3 = fX * 3.0f * f2;
                f4 = fX * fX * fX;
                float fZ = uq1.z(fX, 0.35000002f, f2 * 0.175f, f3) + f4;
                f5 = f11;
                if (Math.abs(fZ - f12) < 1.0E-5d) {
                    break;
                }
                if (fZ > f12) {
                    f13 = fX;
                } else {
                    f9 = fX;
                }
                f11 = f5;
            }
            float f14 = 0.5f;
            fArr[i] = (((f2 * 0.5f) + fX) * f3) + f4;
            float f15 = f5;
            while (true) {
                fX2 = uq1.x(f15, f10, f, f10);
                f6 = f5 - fX2;
                f7 = fX2 * 3.0f * f6;
                f8 = fX2 * fX2 * fX2;
                float fZ2 = uq1.z(f6, f14, fX2, f7) + f8;
                if (Math.abs(fZ2 - f12) >= 1.0E-5d) {
                    if (fZ2 > f12) {
                        f15 = fX2;
                    } else {
                        f10 = fX2;
                    }
                    f14 = 0.5f;
                    f = 2.0f;
                }
            }
            fArr2[i] = (((fX2 * 0.35000002f) + (f6 * 0.175f)) * f7) + f8;
            i++;
        }
    }

    public static oe a(float f) {
        float f2 = 0.0f;
        float f3 = 1.0f;
        float fB = xu9.b(f, 0.0f, 1.0f);
        int i = (int) (100.0f * fB);
        if (i < 100) {
            float f4 = i / 100.0f;
            int i2 = i + 1;
            float[] fArr = a;
            float f5 = fArr[i];
            float f6 = (fArr[i2] - f5) / ((i2 / 100.0f) - f4);
            float fB2 = uq1.b(fB, f4, f6, f5);
            f2 = f6;
            f3 = fB2;
        }
        return new oe(f3, f2);
    }
}
