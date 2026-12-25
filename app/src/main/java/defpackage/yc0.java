package defpackage;

import android.graphics.RenderEffect;
import android.graphics.RuntimeShader;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class yc0 {
    public final RuntimeShader a;
    public float b;
    public float c;
    public float d;
    public float e;
    public ef1 f;
    public tg g;

    public yc0(String str) {
        str.getClass();
        this.a = vl2.b(str);
        this.b = Float.NaN;
        this.c = Float.NaN;
        this.d = Float.NaN;
        this.e = Float.NaN;
    }

    public final p00 a(float f, float f2, float f3, long j, float f4, boolean z) {
        tg tgVar = this.g;
        if (tgVar != null && f == this.b && f2 == this.c && f3 == this.d && ef1.c(j, this.f) && (!z || f4 == this.e)) {
            return tgVar;
        }
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.f = new ef1(j);
        this.e = f4;
        this.a.setFloatUniform("resolution", f, f2);
        this.a.setFloatUniform("depth", f3);
        if (z) {
            this.a.setFloatUniform("dp", f4);
        }
        boolean zD = ef1.d(j, ef1.j);
        this.a.setFloatUniform("tintColor", !zD ? ef1.i(j) : 0.0f, !zD ? ef1.h(j) : 0.0f, !zD ? ef1.f(j) : 0.0f, zD ? 0.0f : ef1.e(j));
        RenderEffect renderEffectCreateRuntimeShaderEffect = RenderEffect.createRuntimeShaderEffect(this.a, "composable");
        renderEffectCreateRuntimeShaderEffect.getClass();
        tg tgVar2 = new tg(renderEffectCreateRuntimeShaderEffect);
        this.g = tgVar2;
        return tgVar2;
    }
}
