package defpackage;

import android.graphics.Paint;
import android.graphics.RuntimeShader;
import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class pz5 {
    public static final String a = (String) ok7.t.getValue();

    public static final void a(final boolean z, final lu4 lu4Var, final long j, final float f, final float f2, ra3 ra3Var, final int i) {
        ra3 ra3Var2;
        m16 m16VarT;
        n93 n93Var;
        ra3Var.c0(-2119130904);
        int i2 = i | (ra3Var.g(z) ? 4 : 2) | (ra3Var.e(j) ? 256 : 128);
        if (ra3Var.R(i2 & 1, (74899 & i2) != 74898)) {
            if (Build.VERSION.SDK_INT < 33) {
                m16VarT = ra3Var.t();
                if (m16VarT == null) {
                    return;
                }
                final int i3 = 0;
                n93Var = new n93(z, lu4Var, j, f, f2, i, i3) { // from class: nz5
                    public final /* synthetic */ int U;
                    public final /* synthetic */ boolean V;
                    public final /* synthetic */ lu4 W;
                    public final /* synthetic */ long X;
                    public final /* synthetic */ float Y;
                    public final /* synthetic */ float Z;

                    {
                        this.U = i3;
                    }

                    @Override // defpackage.n93
                    public final Object k(Object obj, Object obj2) {
                        int i4 = this.U;
                        mm7 mm7Var = mm7.a;
                        switch (i4) {
                            case 0:
                                ((Integer) obj2).getClass();
                                int iJ = hv9.j(224305);
                                pz5.a(this.V, this.W, this.X, this.Y, this.Z, (ra3) obj, iJ);
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                int iJ2 = hv9.j(224305);
                                pz5.a(this.V, this.W, this.X, this.Y, this.Z, (ra3) obj, iJ2);
                                break;
                        }
                        return mm7Var;
                    }
                };
            } else {
                Object objO = ra3Var.O();
                lo8 lo8Var = wk1.a;
                if (objO == lo8Var) {
                    vl2.g();
                    objO = vl2.b(a);
                    ra3Var.k0(objO);
                }
                final RuntimeShader runtimeShaderA = vl2.a(objO);
                Object objO2 = ra3Var.O();
                Object obj = objO2;
                if (objO2 == lo8Var) {
                    Paint paint = new Paint();
                    paint.setAntiAlias(true);
                    ra3Var.k0(paint);
                    obj = paint;
                }
                final Paint paint2 = (Paint) obj;
                final qz6 qz6VarB = wj.b(z ? 1.0f : 0.0f, u2a.f(1800, 0, nm2.b, 2), "rain_amount", ra3Var, 3072, 20);
                ra3 ra3Var3 = ra3Var;
                Object objO3 = ra3Var3.O();
                if (objO3 == lo8Var) {
                    objO3 = j33.g(0.0f, ra3Var3);
                }
                final fi5 fi5Var = (fi5) objO3;
                Object objO4 = ra3Var3.O();
                if (objO4 == lo8Var) {
                    objO4 = new xi5(fi5Var, (rp1) null, 5);
                    ra3Var3.k0(objO4);
                }
                f79.c((n93) objO4, ra3Var3, mm7.a);
                boolean zH = ra3Var3.h(runtimeShaderA) | ((i2 & 896) == 256) | ra3Var3.f(qz6VarB) | ra3Var3.h(paint2);
                Object objO5 = ra3Var3.O();
                if (zH || objO5 == lo8Var) {
                    z83 z83Var = new z83() { // from class: oz5
                        @Override // defpackage.z83
                        public final Object n(Object obj2) {
                            RuntimeShader runtimeShader = runtimeShaderA;
                            lj2 lj2Var = (lj2) obj2;
                            lj2Var.getClass();
                            runtimeShader.setFloatUniform("resolution", Float.intBitsToFloat((int) (lj2Var.d() >> 32)), Float.intBitsToFloat((int) (lj2Var.d() & 4294967295L)));
                            long j2 = j;
                            runtimeShader.setFloatUniform("color", ef1.i(j2), ef1.h(j2), ef1.f(j2), ef1.e(j2));
                            runtimeShader.setFloatUniform("time", fi5Var.i());
                            runtimeShader.setFloatUniform("rainAmount", ((Number) qz6VarB.getValue()).floatValue());
                            runtimeShader.setFloatUniform("speed", xu9.b(f, 0.2f, 8.0f));
                            runtimeShader.setFloatUniform("density", xu9.b(f2, 0.05f, 1.0f));
                            runtimeShader.setFloatUniform("dropSize", xu9.b(0.008f, 0.002f, 0.03f));
                            Paint paint3 = paint2;
                            paint3.setShader(runtimeShader);
                            paint3.setAlpha(255);
                            if (z2a.a(lj2Var)) {
                                zb.a(lj2Var.J().q()).drawRect(0.0f, 0.0f, Float.intBitsToFloat((int) (lj2Var.d() >> 32)), Float.intBitsToFloat((int) (lj2Var.d() & 4294967295L)), paint3);
                            }
                            return mm7.a;
                        }
                    };
                    ra3Var3.k0(z83Var);
                    objO5 = z83Var;
                }
                naa.a(lu4Var, (z83) objO5, ra3Var3, 6);
                ra3Var2 = ra3Var3;
            }
            m16VarT.d = n93Var;
        }
        ra3 ra3Var4 = ra3Var;
        ra3Var4.U();
        ra3Var2 = ra3Var4;
        m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            final int i4 = 1;
            n93Var = new n93(z, lu4Var, j, f, f2, i, i4) { // from class: nz5
                public final /* synthetic */ int U;
                public final /* synthetic */ boolean V;
                public final /* synthetic */ lu4 W;
                public final /* synthetic */ long X;
                public final /* synthetic */ float Y;
                public final /* synthetic */ float Z;

                {
                    this.U = i4;
                }

                @Override // defpackage.n93
                public final Object k(Object obj2, Object obj3) {
                    int i5 = this.U;
                    mm7 mm7Var = mm7.a;
                    switch (i5) {
                        case 0:
                            ((Integer) obj3).getClass();
                            int iJ = hv9.j(224305);
                            pz5.a(this.V, this.W, this.X, this.Y, this.Z, (ra3) obj2, iJ);
                            break;
                        default:
                            ((Integer) obj3).getClass();
                            int iJ2 = hv9.j(224305);
                            pz5.a(this.V, this.W, this.X, this.Y, this.Z, (ra3) obj2, iJ2);
                            break;
                    }
                    return mm7Var;
                }
            };
            m16VarT.d = n93Var;
        }
    }
}
