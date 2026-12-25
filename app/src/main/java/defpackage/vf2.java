package defpackage;

import android.graphics.RenderEffect;
import android.graphics.RuntimeShader;
import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class vf2 implements z83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ long V;
    public final /* synthetic */ long W;
    public final /* synthetic */ Object X;

    public /* synthetic */ vf2(long j, zg5 zg5Var, long j2) {
        this.U = 2;
        this.V = j;
        this.X = zg5Var;
        this.W = j2;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        Object obj2 = this.X;
        long j = this.V;
        switch (i) {
            case 0:
                RuntimeShader runtimeShader = (RuntimeShader) obj2;
                v66 v66Var = (v66) obj;
                v66Var.getClass();
                if (Build.VERSION.SDK_INT < 33 || runtimeShader == null) {
                    v66Var.j(1);
                } else {
                    float fB = v66Var.n0.b() * 1.0f;
                    if (fB < 1.0f) {
                        fB = 1.0f;
                    }
                    runtimeShader.setFloatUniform("resolution", Float.intBitsToFloat((int) (v66Var.l0 >> 32)), Float.intBitsToFloat((int) (v66Var.l0 & 4294967295L)));
                    runtimeShader.setFloatUniform("pixelSize", fB);
                    runtimeShader.setFloatUniform("ditherPower", xu9.b(0.7f, 0.0f, 1.0f));
                    runtimeShader.setFloatUniform("quantLevels", 16.0f);
                    long j2 = ef1.j;
                    runtimeShader.setFloatUniform("tintColor", !ef1.d(j, j2) ? ef1.i(j) : 0.0f, !ef1.d(j, j2) ? ef1.h(j) : 0.0f, !ef1.d(j, j2) ? ef1.f(j) : 0.0f, !ef1.d(j, j2) ? ef1.e(j) : 0.0f);
                    long j3 = this.W;
                    runtimeShader.setFloatUniform("darkColor", !ef1.d(j3, j2) ? ef1.i(j3) : 0.0f, !ef1.d(j3, j2) ? ef1.h(j3) : 0.0f, !ef1.d(j3, j2) ? ef1.f(j3) : 0.0f, ef1.d(j3, j2) ? 0.0f : ef1.e(j3));
                    RenderEffect renderEffectCreateRuntimeShaderEffect = RenderEffect.createRuntimeShaderEffect(runtimeShader, "composable");
                    renderEffectCreateRuntimeShaderEffect.getClass();
                    v66Var.k(new tg(renderEffectCreateRuntimeShaderEffect));
                }
                return mm7Var;
            case 1:
                x83 x83Var = (x83) obj2;
                long j4 = this.W;
                lj2 lj2Var = (lj2) obj;
                lj2Var.getClass();
                float fC = lj2Var.C(4.0f);
                float fC2 = lj2Var.C(4.0f);
                int iFloor = (int) Math.floor((Float.intBitsToFloat((int) (lj2Var.d() >> 32)) + fC2) / (fC2 + fC));
                if (iFloor < 2) {
                    iFloor = 2;
                }
                float fIntBitsToFloat = (Float.intBitsToFloat((int) (lj2Var.d() >> 32)) - fC) / (iFloor - 1);
                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (lj2Var.d() & 4294967295L)) / 2.0f;
                float f = fC / 2.0f;
                char c = ' ';
                float fB2 = xu9.b(((Number) x83Var.c()).floatValue(), 0.0f, 1.0f) * Float.intBitsToFloat((int) (lj2Var.d() >> 32));
                int i2 = 0;
                while (i2 < iFloor) {
                    float f2 = (i2 * fIntBitsToFloat) + f;
                    char c2 = c;
                    int i3 = i2;
                    lj2.x(lj2Var, ef1.b(ef1.e(j) * 0.35f, j), f, (((long) Float.floatToRawIntBits(f2)) << c2) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L), null, 0, 120);
                    if (fB2 > f2 - f) {
                        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (lj2Var.d() & 4294967295L));
                        ic1 ic1VarJ = lj2Var.J();
                        long jY = ic1VarJ.y();
                        ic1VarJ.q().m();
                        try {
                            ((i36) ic1VarJ.V).F(0.0f, 0.0f, fB2, fIntBitsToFloat3, 1);
                            lj2 lj2Var2 = lj2Var;
                            float f3 = f;
                            lj2.x(lj2Var2, j4, f3, (((long) Float.floatToRawIntBits(f2)) << c2) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L), null, 0, 120);
                            f = f3;
                            lj2Var = lj2Var2;
                            uq1.r(ic1VarJ, jY);
                        } catch (Throwable th) {
                            uq1.r(ic1VarJ, jY);
                            throw th;
                        }
                    }
                    i2 = i3 + 1;
                    c = c2;
                }
                return mm7Var;
            default:
                zg5 zg5Var = (zg5) obj2;
                long j5 = this.W;
                lj2 lj2Var3 = (lj2) obj;
                lj2Var3.getClass();
                float fIntBitsToFloat4 = Float.intBitsToFloat((int) (j >> 32));
                float fIntBitsToFloat5 = Float.intBitsToFloat((int) (j & 4294967295L));
                ((i36) lj2Var3.J().V).U(fIntBitsToFloat4, fIntBitsToFloat5);
                try {
                    zg5.h(zg5Var, lj2Var3, j5, null, 6);
                    return mm7Var;
                } finally {
                    ((i36) lj2Var3.J().V).U(-fIntBitsToFloat4, -fIntBitsToFloat5);
                }
        }
    }

    public /* synthetic */ vf2(Object obj, long j, long j2, int i) {
        this.U = i;
        this.X = obj;
        this.V = j;
        this.W = j2;
    }
}
