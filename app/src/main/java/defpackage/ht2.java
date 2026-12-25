package defpackage;

import android.graphics.Paint;
import android.graphics.RuntimeShader;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ht2 implements z83 {
    public final /* synthetic */ int U = 0;
    public final /* synthetic */ long V;
    public final /* synthetic */ float W;
    public final /* synthetic */ float X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object a0;

    public /* synthetic */ ht2(fy6 fy6Var, x83 x83Var, long j, float f, float f2, um2 um2Var) {
        this.Y = fy6Var;
        this.Z = x83Var;
        this.V = j;
        this.W = f;
        this.X = f2;
        this.a0 = um2Var;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) throws Throwable {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        Object obj2 = this.a0;
        Object obj3 = this.Z;
        Object obj4 = this.Y;
        switch (i) {
            case 0:
                RuntimeShader runtimeShader = (RuntimeShader) obj4;
                lj2 lj2Var = (lj2) obj;
                lj2Var.getClass();
                runtimeShader.setFloatUniform("resolution", Float.intBitsToFloat((int) (lj2Var.d() >> 32)), Float.intBitsToFloat((int) (lj2Var.d() & 4294967295L)));
                long j = this.V;
                runtimeShader.setFloatUniform("color", ef1.i(j), ef1.h(j), ef1.f(j), 1.0f);
                runtimeShader.setFloatUniform("time", ((fi5) obj3).i());
                runtimeShader.setFloatUniform("startRadius", this.W);
                runtimeShader.setFloatUniform("endRadius", this.X);
                runtimeShader.setFloatUniform("playAmount", ((Number) ((qz6) obj2).getValue()).floatValue());
                if (z2a.a(lj2Var)) {
                    am0 am0VarQ = lj2Var.J().q();
                    Paint paint = new Paint();
                    paint.setAntiAlias(true);
                    paint.setShader(runtimeShader);
                    zb.a(am0VarQ).drawRect(0.0f, 0.0f, Float.intBitsToFloat((int) (lj2Var.d() >> 32)), Float.intBitsToFloat((int) (lj2Var.d() & 4294967295L)), paint);
                }
                break;
            default:
                w64 w64Var = (w64) obj;
                w64Var.getClass();
                ay6.h(w64Var, (fy6) obj4, (x83) obj3, this.V, this.W, this.X, (um2) obj2);
                w64Var.a();
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ ht2(RuntimeShader runtimeShader, long j, float f, float f2, fi5 fi5Var, qz6 qz6Var) {
        this.Y = runtimeShader;
        this.V = j;
        this.W = f;
        this.X = f2;
        this.Z = fi5Var;
        this.a0 = qz6Var;
    }
}
