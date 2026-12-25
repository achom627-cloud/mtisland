package defpackage;

import android.graphics.RuntimeShader;
import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class da0 {
    public final gr1 a;
    public final tw6 b;
    public final RuntimeShader c;
    public final float[] d;
    public final float[] e;
    public tg f;
    public final lj g;
    public final ji5 h;
    public final lj i;
    public dz6 j;
    public final ji5 k;
    public final lj l;
    public dz6 m;

    public da0(gr1 gr1Var) {
        RuntimeShader runtimeShaderB;
        gr1Var.getClass();
        this.a = gr1Var;
        this.b = new tw6();
        if (Build.VERSION.SDK_INT >= 33) {
            vl2.g();
            runtimeShaderB = vl2.b(ba0.a);
        } else {
            runtimeShaderB = null;
        }
        this.c = runtimeShaderB;
        this.d = new float[27];
        float[] fArr = new float[27];
        for (int i = 0; i < 27; i++) {
            fArr[i] = Float.NaN;
        }
        this.e = fArr;
        this.g = pk4.a(0.0f);
        this.h = a5a.k(new p95(9205357640488583168L));
        this.i = pk4.a(0.0f);
        this.k = a5a.k(new p95(9205357640488583168L));
        this.l = pk4.a(0.0f);
    }
}
