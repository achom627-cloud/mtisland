package defpackage;

import android.graphics.Path;
import android.graphics.RectF;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ms4 implements mo6 {
    public final boolean a;
    public final boolean b;

    public ms4(boolean z, boolean z2) {
        this.a = z;
        this.b = z2;
    }

    @Override // defpackage.mo6
    public final c89 a(long j, d64 d64Var, dc2 dc2Var) {
        float f;
        float f2;
        float f3;
        d64Var.getClass();
        dc2Var.getClass();
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L));
        if (fIntBitsToFloat <= 0.0f || fIntBitsToFloat2 <= 0.0f) {
            return new de5(new x16(0.0f, 0.0f, fIntBitsToFloat, fIntBitsToFloat2));
        }
        float fMin = Math.min(fIntBitsToFloat, fIntBitsToFloat2) / 2.0f;
        boolean z = this.b;
        boolean z2 = this.a;
        float fMin2 = Math.min(((z2 || z) ? 0.22f : 0.4f) * fIntBitsToFloat2, fMin);
        float f4 = fMin2 * 0.38f;
        float f5 = z2 ? fMin : fMin2;
        float f6 = z ? fMin : fMin2;
        zf zfVarA = bg.a();
        Path path = zfVarA.a;
        zfVarA.i(f5, 0.0f);
        zfVarA.h(fIntBitsToFloat - f6, 0.0f);
        if (z) {
            float f7 = fIntBitsToFloat - (fMin * 2.0f);
            if (zfVarA.b == null) {
                zfVarA.b = new RectF();
            }
            RectF rectF = zfVarA.b;
            rectF.getClass();
            rectF.set(f7, 0.0f, fIntBitsToFloat, fIntBitsToFloat2);
            RectF rectF2 = zfVarA.b;
            rectF2.getClass();
            path.arcTo(rectF2, -90.0f, 180.0f, false);
            f3 = fIntBitsToFloat2;
            f2 = f4;
            f = 180.0f;
        } else {
            float f8 = fIntBitsToFloat - f4;
            f = 180.0f;
            zfVarA.f(f8, 0.0f, fIntBitsToFloat, f4, fIntBitsToFloat, fMin2);
            f2 = f4;
            zfVarA.h(fIntBitsToFloat, fIntBitsToFloat2 - fMin2);
            f3 = fIntBitsToFloat2;
            zfVarA.f(fIntBitsToFloat, fIntBitsToFloat2 - f2, f8, f3, fIntBitsToFloat - fMin2, fIntBitsToFloat2);
        }
        zfVarA.h(f5, f3);
        if (z2) {
            float f9 = fMin * 2.0f;
            if (zfVarA.b == null) {
                zfVarA.b = new RectF();
            }
            RectF rectF3 = zfVarA.b;
            rectF3.getClass();
            rectF3.set(0.0f, 0.0f, f9, f3);
            RectF rectF4 = zfVarA.b;
            rectF4.getClass();
            path.arcTo(rectF4, 90.0f, f, false);
        } else {
            float f10 = f2;
            zfVarA.f(f10, f3, 0.0f, f3 - f2, 0.0f, f3 - fMin2);
            zfVarA.h(0.0f, fMin2);
            zfVarA.f(0.0f, f10, f10, 0.0f, fMin2, 0.0f);
        }
        zfVarA.e();
        return new ce5(zfVarA);
    }
}
