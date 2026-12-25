package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RenderNode;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class g2a {
    public static kt3 a;

    public static final Bitmap a(ye yeVar) {
        if (yeVar instanceof ye) {
            return yeVar.a;
        }
        b66.o("Unable to obtain android.graphics.Bitmap");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x00ab  */
    public static final void b(lj2 lj2Var, tg3 tg3Var) {
        Object obj;
        float f;
        float f2;
        Matrix matrix;
        am0 am0VarQ = lj2Var.J().q();
        tg3 tg3Var2 = (tg3) lj2Var.J().W;
        xg3 xg3Var = tg3Var.a;
        xg3 xg3Var2 = tg3Var.a;
        RenderNode renderNode = xg3Var.c;
        if (tg3Var.s) {
            return;
        }
        long j = tg3Var.h;
        Canvas canvasA = zb.a(am0VarQ);
        boolean zIsHardwareAccelerated = canvasA.isHardwareAccelerated();
        if (zIsHardwareAccelerated) {
            obj = null;
        } else {
            long j2 = tg3Var.t;
            float f3 = (int) (j2 >> 32);
            float f4 = f3 - tg3Var.v;
            float f5 = (int) (j2 & 4294967295L);
            float f6 = f5 - tg3Var.w;
            long j3 = tg3Var.u;
            float f7 = f3 + ((int) (j3 >> 32)) + tg3Var.x;
            float f8 = f5 + ((int) (j3 & 4294967295L)) + tg3Var.y;
            float f9 = xg3Var2.h;
            int i = xg3Var.i;
            if (f9 >= 1.0f && i == 3) {
                if (xg3Var.F != 1) {
                    canvasA.save();
                    f2 = f6;
                    f = f4;
                    canvasA = canvasA;
                    obj = null;
                }
                canvasA.translate(f, f2);
                matrix = xg3Var.f;
                if (matrix == null) {
                    matrix = new Matrix();
                    xg3Var.f = matrix;
                }
                renderNode.getMatrix(matrix);
                matrix.preTranslate(tg3Var.v, tg3Var.w);
                canvasA.concat(matrix);
                tg3Var.h = p95.g(tg3Var.h, (((long) Float.floatToRawIntBits(tg3Var.v)) << 32) | (((long) Float.floatToRawIntBits(tg3Var.w)) & 4294967295L));
            }
            sf sfVarB = tg3Var.p;
            if (sfVarB == null) {
                sfVarB = j2a.b();
                tg3Var.p = sfVarB;
            }
            sfVarB.f(f9);
            sfVarB.g(i);
            sfVarB.i(null);
            Paint paint = (Paint) sfVarB.c;
            f = f4;
            obj = null;
            f2 = f6;
            canvasA = canvasA;
            canvasA.saveLayer(f, f2, f7, f8, paint);
            canvasA.translate(f, f2);
            matrix = xg3Var.f;
            if (matrix == null) {
                matrix = new Matrix();
                xg3Var.f = matrix;
            }
            renderNode.getMatrix(matrix);
            matrix.preTranslate(tg3Var.v, tg3Var.w);
            canvasA.concat(matrix);
            tg3Var.h = p95.g(tg3Var.h, (((long) Float.floatToRawIntBits(tg3Var.v)) << 32) | (((long) Float.floatToRawIntBits(tg3Var.w)) & 4294967295L));
        }
        tg3Var.a();
        if (!renderNode.hasDisplayList()) {
            try {
                tg3Var.f();
            } catch (Throwable unused) {
            }
        }
        boolean z = false;
        boolean z2 = xg3Var2.o > 0.0f;
        if (z2) {
            am0VarQ.s();
        }
        boolean z3 = !zIsHardwareAccelerated && tg3Var.A;
        if (z3) {
            am0VarQ.m();
            c89 c89VarD = tg3Var.d();
            if (c89VarD instanceof de5) {
                am0.l(am0VarQ, ((de5) c89VarD).a);
            } else if (c89VarD instanceof ee5) {
                zf zfVarA = tg3Var.m;
                if (zfVarA != null) {
                    zfVarA.l();
                } else {
                    zfVarA = bg.a();
                    tg3Var.m = zfVarA;
                }
                zf.c(zfVarA, ((ee5) c89VarD).a);
                am0VarQ.d(zfVarA, 1);
            } else {
                if (!(c89VarD instanceof ce5)) {
                    ev2.m();
                    return;
                }
                am0VarQ.d(((ce5) c89VarD).a, 1);
            }
        }
        if (tg3Var2 != null) {
            jh jhVar = tg3Var2.r;
            if (!jhVar.a) {
                uv3.a("Only add dependencies during a tracking");
            }
            iy4 iy4Var = (iy4) jhVar.d;
            if (iy4Var != null) {
                iy4Var.a(tg3Var);
            } else if (((tg3) jhVar.b) != null) {
                iy4 iy4Var2 = sb6.a;
                iy4 iy4Var3 = new iy4();
                tg3 tg3Var3 = (tg3) jhVar.b;
                tg3Var3.getClass();
                iy4Var3.a(tg3Var3);
                iy4Var3.a(tg3Var);
                jhVar.d = iy4Var3;
                jhVar.b = obj;
            } else {
                jhVar.b = tg3Var;
            }
            iy4 iy4Var4 = (iy4) jhVar.e;
            if (iy4Var4 != null) {
                z = !iy4Var4.l(tg3Var);
            } else if (((tg3) jhVar.c) != tg3Var) {
                z = true;
            } else {
                jhVar.c = obj;
            }
            if (z) {
                tg3Var.q++;
            }
        }
        yb ybVar = (yb) am0VarQ;
        if (ybVar.a.isHardwareAccelerated()) {
            ybVar.a.drawRenderNode(renderNode);
        } else {
            cm0 cm0Var = tg3Var.o;
            if (cm0Var == null) {
                cm0Var = new cm0();
                tg3Var.o = cm0Var;
            }
            ic1 ic1Var = cm0Var.V;
            dc2 dc2Var = tg3Var.b;
            d64 d64Var = tg3Var.c;
            long jF = m6a.f(tg3Var.u);
            dc2 dc2VarS = ic1Var.s();
            d64 d64VarU = ic1Var.u();
            am0 am0VarQ2 = ic1Var.q();
            long jY = ic1Var.y();
            tg3 tg3Var4 = (tg3) ic1Var.W;
            ic1Var.F(dc2Var);
            ic1Var.G(d64Var);
            ic1Var.E(am0VarQ);
            ic1Var.H(jF);
            ic1Var.W = tg3Var;
            am0VarQ.m();
            try {
                tg3Var.c(cm0Var);
                am0VarQ.j();
                ic1Var.F(dc2VarS);
                ic1Var.G(d64VarU);
                ic1Var.E(am0VarQ2);
                ic1Var.H(jY);
                ic1Var.W = tg3Var4;
            } catch (Throwable th) {
                am0VarQ.j();
                ic1Var.F(dc2VarS);
                ic1Var.G(d64VarU);
                ic1Var.E(am0VarQ2);
                ic1Var.H(jY);
                ic1Var.W = tg3Var4;
                throw th;
            }
        }
        if (z3) {
            am0VarQ.j();
        }
        if (z2) {
            am0VarQ.o();
        }
        if (!zIsHardwareAccelerated) {
            canvasA.restore();
        }
        tg3Var.h = j;
    }

    public static final kt3 c() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.SettingsBackupRestore", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarI = j33.i(11.77f, 3.0f);
        bj5VarI.e(-2.65f, 0.07f, -5.0f, 1.28f, -6.6f, 3.16f);
        bj5VarI.h(3.85f, 4.85f);
        bj5VarI.d(3.54f, 4.54f, 3.0f, 4.76f, 3.0f, 5.21f);
        bj5VarI.n(9.5f);
        bj5VarI.d(3.0f, 9.78f, 3.22f, 10.0f, 3.5f, 10.0f);
        bj5VarI.g(4.29f);
        bj5VarI.e(0.45f, 0.0f, 0.67f, -0.54f, 0.35f, -0.85f);
        bj5VarI.h(6.59f, 7.59f);
        bj5VarI.d(7.88f, 6.02f, 9.82f, 5.0f, 12.0f, 5.0f);
        bj5VarI.e(4.32f, 0.0f, 7.74f, 3.94f, 6.86f, 8.41f);
        bj5VarI.e(-0.54f, 2.77f, -2.81f, 4.98f, -5.58f, 5.47f);
        bj5VarI.e(-3.8f, 0.68f, -7.18f, -1.74f, -8.05f, -5.16f);
        bj5VarI.d(5.11f, 13.3f, 4.71f, 13.0f, 4.27f, 13.0f);
        bj5VarI.g(0.0f);
        bj5VarI.e(-0.65f, 0.0f, -1.14f, 0.61f, -0.98f, 1.23f);
        bj5VarI.d(4.28f, 18.12f, 7.8f, 21.0f, 12.0f, 21.0f);
        bj5VarI.e(5.06f, 0.0f, 9.14f, -4.17f, 9.0f, -9.26f);
        bj5VarI.d(20.86f, 6.86f, 16.65f, 2.88f, 11.77f, 3.0f);
        bj5VarI.c();
        bj5VarI.j(14.0f, 12.0f);
        bj5VarI.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        bj5VarI.m(-2.0f, 0.9f, -2.0f, 2.0f);
        bj5VarI.m(0.9f, 2.0f, 2.0f, 2.0f);
        bj5VarI.l(14.0f, 13.1f, 14.0f, 12.0f);
        bj5VarI.c();
        jt3.a(jt3Var, bj5VarI.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }

    public static final Bitmap.Config d(int i) {
        if (i == 0) {
            return Bitmap.Config.ARGB_8888;
        }
        if (i == 1) {
            return Bitmap.Config.ALPHA_8;
        }
        if (i == 2) {
            return Bitmap.Config.RGB_565;
        }
        if (i == 3) {
            return Bitmap.Config.RGBA_F16;
        }
        return i == 4 ? Bitmap.Config.HARDWARE : Bitmap.Config.ARGB_8888;
    }
}
