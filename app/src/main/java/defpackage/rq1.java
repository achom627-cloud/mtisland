package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class rq1 {
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final float[] e;

    public rq1(float f, float f2) {
        this.a = f;
        this.b = f2;
        float f3 = (f2 + 1.0f) * f;
        this.c = f3;
        this.d = 0.29289323f * f;
        float[] fArr = new float[26];
        if (f > 0.0f) {
            float f4 = (1.0f - f2) * 1.5707964f;
            float fSin = ((float) Math.sin(f4 / 2.0f)) * f * ((float) Math.sqrt(2.0d));
            float f5 = 1.5707964f - f4;
            float f6 = 4.0f;
            double d = f2 * 0.7853982f;
            float fTan = ((float) Math.tan(f5 / 4.0f)) * f * ((float) Math.cos(d));
            float fTan2 = ((float) Math.tan(d)) * fTan;
            float f7 = (((f3 - fSin) - fTan) - fTan2) / 3.0f;
            float f8 = 2.0f * f7;
            float f9 = f3 - f8;
            float f10 = (f3 - f8) - f7;
            float f11 = ((f3 - f8) - f7) - fTan;
            float f12 = 1.0f;
            float fAtan2 = (float) Math.atan2(fTan2 - f, f11 - f);
            fArr[0] = f3;
            boolean z = true;
            fArr[1] = 0.0f;
            int i = 1;
            while (i < 13) {
                if (i <= 8) {
                    float f13 = i / 8.0f;
                    float f14 = f12 - f13;
                    int i2 = i * 2;
                    float f15 = f14 * 3.0f;
                    float f16 = (f15 * f13 * f13 * f10) + (f14 * f15 * f13 * f9) + (f14 * f14 * f14 * this.c);
                    float f17 = f13 * f13 * f13;
                    fArr[i2] = (f17 * f11) + f16;
                    fArr[i2 + 1] = f17 * fTan2;
                } else {
                    int i3 = i * 2;
                    float f18 = this.a;
                    double d2 = (((i - 8) / f6) * ((-2.3561945f) - fAtan2)) + fAtan2;
                    fArr[i3] = (((float) Math.cos(d2)) * f18) + f18;
                    float f19 = this.a;
                    fArr[i3 + 1] = (((float) Math.sin(d2)) * f19) + f19;
                }
                i++;
                z = z;
                f6 = 4.0f;
                f12 = 1.0f;
            }
        }
        this.e = fArr;
    }
}
