package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.RenderEffect;
import android.graphics.RuntimeShader;
import android.graphics.Shader;
import com.pryshedko.mtisland.utils.shizuku.ShadeBlockUserService;
import java.util.Random;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class sf2 {
    public final RuntimeShader a;
    public final RuntimeShader b;
    public final cf c;
    public final RenderEffect d;
    public float e;
    public RenderEffect f;
    public final pe0 g;
    public final float[] h;
    public final float[] i;
    public final float[] j;

    public sf2() {
        float f;
        vl2.g();
        RuntimeShader runtimeShaderB = vl2.b(uf2.a);
        BitmapShader bitmapShader = oc9.b;
        if (bitmapShader == null) {
            Random random = new Random(20261121L);
            float[] fArr = new float[256];
            float[] fArr2 = new float[256];
            for (int i = 0; i < 256; i++) {
                double dNextDouble = random.nextDouble() * 2.0d * 3.141592653589793d;
                fArr[i] = (float) Math.cos(dNextDouble);
                fArr2[i] = (float) Math.sin(dNextDouble);
            }
            char c = 16;
            float[] fArr3 = new float[16];
            int i2 = 0;
            while (true) {
                f = 0.5f;
                if (i2 >= 16) {
                    break;
                }
                fArr3[i2] = (i2 + 0.5f) / 16.0f;
                i2++;
            }
            float[] fArr4 = new float[16];
            for (int i3 = 0; i3 < 16; i3++) {
                float f2 = fArr3[i3];
                fArr4[i3] = ((((6.0f * f2) - 15.0f) * f2) + 10.0f) * f2 * f2 * f2;
            }
            int[] iArr = new int[ShadeBlockUserService.DISABLE_EXPAND];
            int i4 = 0;
            while (i4 < 256) {
                int i5 = i4 / 16;
                int i6 = i4 % 16;
                int i7 = (i5 + 1) % 16;
                char c2 = c;
                int i8 = 0;
                while (i8 < 256) {
                    int i9 = i8 / 16;
                    int i10 = i8 % 16;
                    int i11 = (i9 + 1) % 16;
                    float f3 = fArr3[i10];
                    float f4 = fArr3[i6];
                    int i12 = i5 * 16;
                    int i13 = i12 + i9;
                    float f5 = (fArr2[i13] * f4) + (fArr[i13] * f3);
                    int i14 = i12 + i11;
                    float f6 = f3 - 1.0f;
                    float f7 = (fArr2[i14] * f4) + (fArr[i14] * f6);
                    int i15 = i7 * 16;
                    int i16 = i15 + i9;
                    float f8 = f4 - 1.0f;
                    float f9 = (fArr2[i16] * f8) + (fArr[i16] * f3);
                    int i17 = i15 + i11;
                    float f10 = (fArr2[i17] * f8) + (fArr[i17] * f6);
                    float f11 = fArr4[i10];
                    float f12 = ((f7 - f5) * f11) + f5;
                    iArr[(i4 * 256) + i8] = (ln4.i(xu9.b((((((((f10 - f9) * f11) + f9) - f12) * fArr4[i6]) + f12) * 0.75f) + f, 0.0f, 1.0f) * 255.0f) << 24) | 16777215;
                    i8++;
                    f = 0.5f;
                }
                i4++;
                c = c2;
                f = 0.5f;
            }
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iArr, 256, 256, Bitmap.Config.ARGB_8888);
            bitmapCreateBitmap.getClass();
            Shader.TileMode tileMode = Shader.TileMode.REPEAT;
            bitmapShader = new BitmapShader(bitmapCreateBitmap, tileMode, tileMode);
            bitmapShader.setFilterMode(2);
            oc9.b = bitmapShader;
        }
        runtimeShaderB.setInputShader("in_noiseTex", bitmapShader);
        this.a = runtimeShaderB;
        vl2.g();
        this.b = vl2.b(uf2.b);
        this.c = new cf(4);
        RenderEffect renderEffectCreateOffsetEffect = RenderEffect.createOffsetEffect(0.0f, 0.0f);
        renderEffectCreateOffsetEffect.getClass();
        this.d = renderEffectCreateOffsetEffect;
        this.e = -1.0f;
        pe0 pe0Var = new pe0();
        pe0Var.c = 1.0f;
        pe0Var.d = 1.0f;
        pe0Var.f = 1.0f;
        this.g = pe0Var;
        this.h = new float[60];
        this.i = new float[60];
        this.j = new float[15];
    }

    public final void a(int i, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9) {
        RuntimeShader runtimeShader = this.a;
        String[] strArr = uf2.c;
        runtimeShader.setFloatUniform(strArr[i], f, f2, f3, f4);
        RuntimeShader runtimeShader2 = this.a;
        String[] strArr2 = uf2.d;
        runtimeShader2.setFloatUniform(strArr2[i], f5, f6, f7, f8);
        RuntimeShader runtimeShader3 = this.a;
        String[] strArr3 = uf2.e;
        float f10 = 1.0f / f6;
        float f11 = 1.0f / f3;
        runtimeShader3.setFloatUniform(strArr3[i], f10, f11, f9, 0.0f);
        this.b.setFloatUniform(strArr[i], f, f2, f3, f4);
        this.b.setFloatUniform(strArr2[i], f5, f6, f7, f8);
        this.b.setFloatUniform(strArr3[i], f10, f11, f9, 0.0f);
    }
}
