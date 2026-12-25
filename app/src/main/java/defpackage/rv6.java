package defpackage;

import android.graphics.Path;
import android.graphics.RectF;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class rv6 {
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final float f;
    public final float g;
    public final float h;

    public rv6(float f, float f2) {
        this.a = f;
        float f3 = (f2 + 1.0f) * f;
        this.b = f3;
        float f4 = (1.0f - f2) * 90.0f;
        this.c = f4;
        float fSin = ((float) Math.sin((float) Math.toRadians(f4 / 2.0f))) * f * ((float) Math.sqrt(2.0d));
        this.d = fSin;
        double d = f2 * 45.0f;
        float fTan = f * ((float) Math.tan((float) Math.toRadians((90.0f - f4) / 4.0f))) * ((float) Math.cos((float) Math.toRadians(d)));
        this.e = fTan;
        float fTan2 = ((float) Math.tan((float) Math.toRadians(d))) * fTan;
        this.f = fTan2;
        float f5 = (((f3 - fSin) - fTan) - fTan2) / 3.0f;
        this.g = f5;
        this.h = f5 * 2.0f;
    }

    public static final float b(float f, rv6 rv6Var, float f2, float f3, float f4, float f5) {
        return (f5 * f3) + (f4 * f2) + (f - (rv6Var.b * f2));
    }

    public static final float c(float f, rv6 rv6Var, float f2, float f3, float f4, float f5) {
        return (f5 * f3) + (f4 * f2) + (f - (rv6Var.b * f2));
    }

    public final void a(zf zfVar, float f, float f2, float f3, float f4, float f5, float f6) {
        float fB = b(f, this, f3, f5, this.h, 0.0f);
        float fC = c(f2, this, f4, f6, this.h, 0.0f);
        float f7 = this.h;
        float f8 = this.g;
        float f9 = f7 + f8;
        float fB2 = b(f, this, f3, f5, f9, 0.0f);
        float fC2 = c(f2, this, f4, f6, f9, 0.0f);
        float f10 = this.e;
        float f11 = f9 + f10;
        zfVar.f(fB, fC, fB2, fC2, b(f, this, f3, f5, f11, this.f), c(f2, this, f4, f6, f11, this.f));
        float f12 = this.c;
        if (f12 > 0.01f) {
            float f13 = this.a;
            float f14 = (f13 * f5) + (f - (f13 * f3));
            float f15 = (f13 * f6) + (f2 - (f13 * f4));
            float f16 = f14 - f13;
            float f17 = f15 - f13;
            float f18 = f14 + f13;
            float f19 = f15 + f13;
            float degrees = ((float) Math.toDegrees(Math.atan2(f4 - f6, f3 - f5))) - (f12 / 2.0f);
            if (zfVar.b == null) {
                zfVar.b = new RectF();
            }
            RectF rectF = zfVar.b;
            rectF.getClass();
            rectF.set(f16, f17, f18, f19);
            Path path = zfVar.a;
            RectF rectF2 = zfVar.b;
            rectF2.getClass();
            path.arcTo(rectF2, degrees, f12, false);
        }
        float f20 = this.d;
        float f21 = this.f;
        float f22 = f11 + f20 + f21;
        float f23 = f21 + f20;
        float f24 = f23 + f10;
        float fB3 = b(f, this, f3, f5, f22, f24);
        float fC3 = c(f2, this, f4, f6, f22, f24);
        float f25 = f23 + f8 + f10;
        float fB4 = b(f, this, f3, f5, f22, f25);
        float fC4 = c(f2, this, f4, f6, f22, f25);
        float f26 = f23 + f7 + f8 + f10;
        zfVar.f(fB3, fC3, fB4, fC4, b(f, this, f3, f5, f22, f26), c(f2, this, f4, f6, f22, f26));
    }
}
