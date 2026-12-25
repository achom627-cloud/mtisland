package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class v66 implements dc2 {
    public int U;
    public float V = 1.0f;
    public float W = 1.0f;
    public float X = 1.0f;
    public float Y;
    public float Z;
    public float a0;
    public long b0;
    public long c0;
    public float d0;
    public float e0;
    public float f0;
    public float g0;
    public long h0;
    public mo6 i0;
    public boolean j0;
    public int k0;
    public long l0;
    public x54 m0;
    public dc2 n0;
    public d64 o0;
    public p00 p0;
    public int q0;
    public c89 r0;

    public v66() {
        long j = wg3.a;
        this.b0 = j;
        this.c0 = j;
        this.g0 = 8.0f;
        this.h0 = qh7.b;
        this.i0 = ej9.a;
        this.k0 = 0;
        this.l0 = 9205357640488583168L;
        this.m0 = x54.a;
        this.n0 = la9.a();
        this.o0 = d64.U;
        this.q0 = 3;
    }

    public final void D(long j) {
        if (qh7.a(this.h0, j)) {
            return;
        }
        this.U |= 4096;
        this.h0 = j;
    }

    public final void F(float f) {
        if (this.Y == f) {
            return;
        }
        this.U |= 8;
        this.Y = f;
    }

    public final void I(float f) {
        if (this.Z == f) {
            return;
        }
        this.U |= 16;
        this.Z = f;
    }

    public final void a() {
        r(1.0f);
        s(1.0f);
        c(1.0f);
        F(0.0f);
        I(0.0f);
        t(0.0f);
        long j = wg3.a;
        e(j);
        z(j);
        l(0.0f);
        m(0.0f);
        p(0.0f);
        g(8.0f);
        D(qh7.b);
        u(ej9.a);
        i(false);
        k(null);
        if (this.q0 != 3) {
            this.U |= 524288;
            this.q0 = 3;
        }
        j(0);
        x54 x54Var = x54.a;
        if (!oz3.d(this.m0, x54Var)) {
            this.U |= 1048576;
            this.m0 = x54Var;
        }
        this.l0 = 9205357640488583168L;
        this.r0 = null;
        this.U = 0;
    }

    @Override // defpackage.dc2
    public final float b() {
        return this.n0.b();
    }

    public final void c(float f) {
        if (this.X == f) {
            return;
        }
        this.U |= 4;
        this.X = f;
    }

    public final void e(long j) {
        if (ef1.d(this.b0, j)) {
            return;
        }
        this.U |= 64;
        this.b0 = j;
    }

    public final void g(float f) {
        if (this.g0 == f) {
            return;
        }
        this.U |= 2048;
        this.g0 = f;
    }

    public final void i(boolean z) {
        if (this.j0 != z) {
            this.U |= 16384;
            this.j0 = z;
        }
    }

    public final void j(int i) {
        if (this.k0 == i) {
            return;
        }
        this.U |= 32768;
        this.k0 = i;
    }

    public final void k(p00 p00Var) {
        if (oz3.d(this.p0, p00Var)) {
            return;
        }
        this.U |= 131072;
        this.p0 = p00Var;
    }

    public final void l(float f) {
        if (this.d0 == f) {
            return;
        }
        this.U |= 256;
        this.d0 = f;
    }

    public final void m(float f) {
        if (this.e0 == f) {
            return;
        }
        this.U |= 512;
        this.e0 = f;
    }

    @Override // defpackage.dc2
    public final float o() {
        return this.n0.o();
    }

    public final void p(float f) {
        if (this.f0 == f) {
            return;
        }
        this.U |= 1024;
        this.f0 = f;
    }

    public final void r(float f) {
        if (this.V == f) {
            return;
        }
        this.U |= 1;
        this.V = f;
    }

    public final void s(float f) {
        if (this.W == f) {
            return;
        }
        this.U |= 2;
        this.W = f;
    }

    public final void t(float f) {
        if (this.a0 == f) {
            return;
        }
        this.U |= 32;
        this.a0 = f;
    }

    public final void u(mo6 mo6Var) {
        if (oz3.d(this.i0, mo6Var)) {
            return;
        }
        this.U |= 8192;
        this.i0 = mo6Var;
    }

    public final void z(long j) {
        if (ef1.d(this.c0, j)) {
            return;
        }
        this.U |= 128;
        this.c0 = j;
    }
}
