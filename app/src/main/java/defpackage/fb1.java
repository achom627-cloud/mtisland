package defpackage;

import android.graphics.RenderEffect;
import android.graphics.RuntimeShader;
import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class fb1 implements z83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ RuntimeShader V;

    public /* synthetic */ fb1(RuntimeShader runtimeShader, int i) {
        this.U = i;
        this.V = runtimeShader;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        RuntimeShader runtimeShader = this.V;
        v66 v66Var = (v66) obj;
        switch (i) {
            case 0:
                v66Var.getClass();
                if (Build.VERSION.SDK_INT >= 33 && runtimeShader != null) {
                    runtimeShader.setFloatUniform("resolution", Float.intBitsToFloat((int) (v66Var.l0 >> 32)), Float.intBitsToFloat((int) (4294967295L & v66Var.l0)));
                    runtimeShader.setFloatUniform("offset", v66Var.n0.b() * 1.5f);
                    RenderEffect renderEffectCreateRuntimeShaderEffect = RenderEffect.createRuntimeShaderEffect(runtimeShader, "composable");
                    renderEffectCreateRuntimeShaderEffect.getClass();
                    v66Var.k(new tg(renderEffectCreateRuntimeShaderEffect));
                }
                break;
            default:
                v66Var.getClass();
                v66Var.i(true);
                v66Var.j(1);
                if (Build.VERSION.SDK_INT >= 33 && runtimeShader != null) {
                    runtimeShader.setFloatUniform("resolution", Float.intBitsToFloat((int) (v66Var.l0 >> 32)), Float.intBitsToFloat((int) (4294967295L & v66Var.l0)));
                    float fB = v66Var.n0.b() * 1.25f;
                    if (fB < 1.0f) {
                        fB = 1.0f;
                    }
                    runtimeShader.setFloatUniform("pixelSize", fB);
                    runtimeShader.setFloatUniform("gridOutline", xu9.b(0.02f, 0.0f, 1.0f));
                    runtimeShader.setFloatUniform("quantLevels", 0.0f);
                    RenderEffect renderEffectCreateRuntimeShaderEffect2 = RenderEffect.createRuntimeShaderEffect(runtimeShader, "composable");
                    renderEffectCreateRuntimeShaderEffect2.getClass();
                    v66Var.k(new tg(renderEffectCreateRuntimeShaderEffect2));
                }
                break;
        }
        return mm7Var;
    }
}
