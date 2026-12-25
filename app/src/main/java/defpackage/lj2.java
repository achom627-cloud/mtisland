package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public interface lj2 extends dc2 {
    static /* synthetic */ void D0(lj2 lj2Var, ye yeVar, long j, float f, o40 o40Var, int i, int i2) {
        if ((i2 & 2) != 0) {
            j = 0;
        }
        long j2 = j;
        if ((i2 & 4) != 0) {
            f = 1.0f;
        }
        float f2 = f;
        if ((i2 & 32) != 0) {
            i = 3;
        }
        lj2Var.H(yeVar, j2, f2, o40Var, i);
    }

    static /* synthetic */ void G0(lj2 lj2Var, zf zfVar, long j, float f, mj2 mj2Var, int i) {
        if ((i & 4) != 0) {
            f = 1.0f;
        }
        float f2 = f;
        if ((i & 8) != 0) {
            mj2Var = vz2.a;
        }
        lj2Var.n(zfVar, j, f2, mj2Var, 3);
    }

    static /* synthetic */ void H0(lj2 lj2Var, x80 x80Var, long j, long j2, float f, float f2, int i) {
        int i2 = (i & 16) != 0 ? 0 : 1;
        if ((i & 64) != 0) {
            f2 = 1.0f;
        }
        lj2Var.t0(x80Var, j, j2, f, i2, f2);
    }

    static long J0(long j, long j2) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32)) - Float.intBitsToFloat((int) (j2 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L)) - Float.intBitsToFloat((int) (j2 & 4294967295L));
        return (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L);
    }

    static /* synthetic */ void K(lj2 lj2Var, long j, long j2, long j3, long j4, mj2 mj2Var, float f, int i) {
        long j5 = (i & 2) != 0 ? 0L : j2;
        lj2Var.q(j, j5, (i & 4) != 0 ? J0(lj2Var.d(), j5) : j3, j4, (i & 16) != 0 ? vz2.a : mj2Var, (i & 32) != 0 ? 1.0f : f, 3);
    }

    static /* synthetic */ void K0(lj2 lj2Var, x80 x80Var, long j, long j2, long j3, mj2 mj2Var, int i) {
        if ((i & 2) != 0) {
            j = 0;
        }
        long j4 = j;
        lj2Var.y(x80Var, j4, (i & 4) != 0 ? J0(lj2Var.d(), j4) : j2, j3, 1.0f, (i & 32) != 0 ? vz2.a : mj2Var);
    }

    static /* synthetic */ void R(lj2 lj2Var, go6 go6Var, float f, long j, int i, int i2) {
        if ((i2 & 64) != 0) {
            i = 3;
        }
        lj2Var.G(go6Var, f, j, i);
    }

    static void Y(lj2 lj2Var, ye yeVar, long j, long j2, float f, o40 o40Var, int i, int i2) {
        lj2Var.V(yeVar, 0L, j, (i2 & 16) != 0 ? j : j2, (i2 & 32) != 0 ? 1.0f : f, o40Var, (i2 & 512) != 0 ? 1 : i);
    }

    static /* synthetic */ void h0(lj2 lj2Var, x80 x80Var, long j, long j2, float f, mj2 mj2Var, int i, int i2) {
        if ((i2 & 2) != 0) {
            j = 0;
        }
        long j3 = j;
        lj2Var.f(x80Var, j3, (i2 & 4) != 0 ? J0(lj2Var.d(), j3) : j2, (i2 & 8) != 0 ? 1.0f : f, (i2 & 16) != 0 ? vz2.a : mj2Var, (i2 & 64) != 0 ? 3 : i);
    }

    static /* synthetic */ void w(lj2 lj2Var, zf zfVar, x80 x80Var, float f, a37 a37Var, int i) {
        if ((i & 4) != 0) {
            f = 1.0f;
        }
        float f2 = f;
        mj2 mj2Var = a37Var;
        if ((i & 8) != 0) {
            mj2Var = vz2.a;
        }
        lj2Var.h(zfVar, x80Var, f2, mj2Var, (i & 32) != 0 ? 3 : 0);
    }

    static /* synthetic */ void x(lj2 lj2Var, long j, float f, long j2, a37 a37Var, int i, int i2) {
        if ((i2 & 2) != 0) {
            f = ht6.d(lj2Var.d()) / 2.0f;
        }
        float f2 = f;
        if ((i2 & 4) != 0) {
            j2 = lj2Var.d0();
        }
        long j3 = j2;
        mj2 mj2Var = a37Var;
        if ((i2 & 16) != 0) {
            mj2Var = vz2.a;
        }
        lj2Var.a0(j, f2, j3, mj2Var, (i2 & 64) != 0 ? 3 : i);
    }

    static /* synthetic */ void x0(lj2 lj2Var, long j, long j2, long j3, float f, o40 o40Var, int i, int i2) {
        long j4 = (i2 & 2) != 0 ? 0L : j2;
        lj2Var.f0(j, j4, (i2 & 4) != 0 ? J0(lj2Var.d(), j4) : j3, (i2 & 8) != 0 ? 1.0f : f, (i2 & 32) != 0 ? null : o40Var, (i2 & 64) != 0 ? 3 : i);
    }

    void G(go6 go6Var, float f, long j, int i);

    void H(ye yeVar, long j, float f, o40 o40Var, int i);

    void I0(long j, float f, float f2, long j2, long j3, mj2 mj2Var);

    ic1 J();

    void V(ye yeVar, long j, long j2, long j3, float f, o40 o40Var, int i);

    void a0(long j, float f, long j2, mj2 mj2Var, int i);

    default long d() {
        return J().y();
    }

    default long d0() {
        return e4a.c(J().y());
    }

    void f(x80 x80Var, long j, long j2, float f, mj2 mj2Var, int i);

    void f0(long j, long j2, long j3, float f, o40 o40Var, int i);

    d64 getLayoutDirection();

    void h(zf zfVar, x80 x80Var, float f, mj2 mj2Var, int i);

    void n(zf zfVar, long j, float f, mj2 mj2Var, int i);

    void q(long j, long j2, long j3, long j4, mj2 mj2Var, float f, int i);

    void r0(long j, long j2, long j3, float f, int i, int i2);

    void t0(x80 x80Var, long j, long j2, float f, int i, float f2);

    void y(x80 x80Var, long j, long j2, long j3, float f, mj2 mj2Var);
}
