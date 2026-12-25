package defpackage;

import android.view.ViewParent;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class vg3 implements nf5 {
    public tg3 U;
    public final rg3 V;
    public final uc W;
    public n93 X;
    public x83 Y;
    public boolean a0;
    public float[] c0;
    public boolean d0;
    public int h0;
    public c89 j0;
    public boolean k0;
    public boolean l0;
    public boolean n0;
    public long Z = 9223372034707292159L;
    public final float[] b0 = mn4.a();
    public dc2 e0 = la9.a();
    public d64 f0 = d64.U;
    public final cm0 g0 = new cm0();
    public long i0 = qh7.b;
    public boolean m0 = true;
    public final ip1 o0 = new ip1(17, this);

    public vg3(tg3 tg3Var, rg3 rg3Var, uc ucVar, n93 n93Var, x83 x83Var) {
        this.U = tg3Var;
        this.V = rg3Var;
        this.W = ucVar;
        this.X = n93Var;
        this.Y = x83Var;
    }

    public final float[] a() {
        float[] fArrA = this.c0;
        if (fArrA == null) {
            fArrA = mn4.a();
            this.c0 = fArrA;
        }
        if (this.l0) {
            this.l0 = false;
            float[] fArrB = b();
            if (this.m0) {
                return fArrB;
            }
            if (!p6a.b(fArrB, fArrA)) {
                fArrA[0] = Float.NaN;
                return null;
            }
        } else if (Float.isNaN(fArrA[0])) {
            return null;
        }
        return fArrA;
    }

    public final float[] b() {
        boolean z = this.k0;
        float[] fArr = this.b0;
        if (z) {
            tg3 tg3Var = this.U;
            long jC = tg3Var.z;
            if ((9223372034707292159L & jC) == 9205357640488583168L) {
                jC = e4a.c(m6a.f(this.Z));
            }
            float fIntBitsToFloat = Float.intBitsToFloat((int) (jC >> 32));
            float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jC & 4294967295L));
            xg3 xg3Var = tg3Var.a;
            float f = xg3Var.m;
            float f2 = xg3Var.n;
            float f3 = xg3Var.r;
            float f4 = xg3Var.s;
            float f5 = xg3Var.t;
            float f6 = xg3Var.k;
            float f7 = xg3Var.l;
            double d = ((double) f3) * 0.017453292519943295d;
            float fSin = (float) Math.sin(d);
            float fCos = (float) Math.cos(d);
            float f8 = -fSin;
            float f9 = (f2 * fCos) - (0.0f * fSin);
            float f10 = (0.0f * fCos) + (f2 * fSin);
            double d2 = ((double) f4) * 0.017453292519943295d;
            float fSin2 = (float) Math.sin(d2);
            float fCos2 = (float) Math.cos(d2);
            float f11 = -fSin2;
            float f12 = fSin * fSin2;
            float f13 = fSin * fCos2;
            float f14 = fCos * fSin2;
            float f15 = fCos * fCos2;
            float f16 = (f10 * fSin2) + (f * fCos2);
            float f17 = (f10 * fCos2) + ((-f) * fSin2);
            double d3 = ((double) f5) * 0.017453292519943295d;
            float fSin3 = (float) Math.sin(d3);
            float fCos3 = (float) Math.cos(d3);
            float f18 = -fSin3;
            float f19 = (fCos3 * f12) + (f18 * fCos2);
            float f20 = (f12 * fSin3) + (fCos2 * fCos3);
            float f21 = fSin3 * fCos;
            float f22 = f20 * f6;
            float f23 = f21 * f6;
            float f24 = ((fSin3 * f13) + (fCos3 * f11)) * f6;
            float f25 = f19 * f7;
            float f26 = fCos * fCos3 * f7;
            float f27 = ((fCos3 * f13) + (f18 * f11)) * f7;
            float f28 = f14 * 1.0f;
            float f29 = f8 * 1.0f;
            float f30 = f15 * 1.0f;
            if (fArr.length >= 16) {
                fArr[0] = f22;
                fArr[1] = f23;
                fArr[2] = f24;
                fArr[3] = 0.0f;
                fArr[4] = f25;
                fArr[5] = f26;
                fArr[6] = f27;
                fArr[7] = 0.0f;
                fArr[8] = f28;
                fArr[9] = f29;
                fArr[10] = f30;
                fArr[11] = 0.0f;
                float f31 = -fIntBitsToFloat;
                fArr[12] = ((f22 * f31) - (fIntBitsToFloat2 * f25)) + f16 + fIntBitsToFloat;
                fArr[13] = ((f23 * f31) - (fIntBitsToFloat2 * f26)) + f9 + fIntBitsToFloat2;
                fArr[14] = ((f31 * f24) - (fIntBitsToFloat2 * f27)) + f17;
                fArr[15] = 1.0f;
            }
            this.k0 = false;
            this.m0 = s58.d(fArr);
        }
        return fArr;
    }

    public final void c() {
        if (this.d0 || this.a0) {
            return;
        }
        this.W.invalidate();
        f(true);
    }

    public final void d(long j) {
        boolean zK = uc.k();
        uc ucVar = this.W;
        if (zK) {
            ucVar.L(-4.0f);
        }
        tg3 tg3Var = this.U;
        if (!lx3.b(tg3Var.t, j)) {
            tg3Var.t = j;
            tg3Var.i(j, tg3Var.u);
        }
        ViewParent parent = ucVar.getParent();
        if (parent != null) {
            parent.onDescendantInvalidated(ucVar, ucVar);
        }
    }

    public final void e(long j) {
        if (tx3.a(j, this.Z)) {
            return;
        }
        if (uc.k()) {
            this.W.L(-4.0f);
        }
        this.Z = j;
        c();
    }

    public final void f(boolean z) {
        if (z != this.d0) {
            this.d0 = z;
            uc ucVar = this.W;
            yx4 yx4Var = ucVar.x0;
            boolean z2 = ucVar.z0;
            if (!z) {
                if (z2) {
                    return;
                }
                yx4Var.k(this);
                yx4 yx4Var2 = ucVar.y0;
                if (yx4Var2 != null) {
                    yx4Var2.k(this);
                    return;
                }
                return;
            }
            if (!z2) {
                yx4Var.a(this);
                return;
            }
            yx4 yx4Var3 = ucVar.y0;
            if (yx4Var3 == null) {
                yx4Var3 = new yx4();
                ucVar.y0 = yx4Var3;
            }
            yx4Var3.a(this);
        }
    }

    public final void g() {
        uc.k();
        if (this.d0) {
            if (!qh7.a(this.i0, qh7.b) && !tx3.a(this.U.u, this.Z)) {
                tg3 tg3Var = this.U;
                float fIntBitsToFloat = Float.intBitsToFloat((int) (this.i0 >> 32)) * ((int) (this.Z >> 32));
                tg3Var.h((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (this.i0 & 4294967295L)) * ((int) (this.Z & 4294967295L)))) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32));
            }
            this.U.e(this.e0, this.f0, this.Z, this.o0);
            f(false);
        }
    }
}
