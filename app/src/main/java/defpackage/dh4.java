package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class dh4 implements c64 {
    public final ch4 U;

    public dh4(ch4 ch4Var) {
        this.U = ch4Var;
    }

    @Override // defpackage.c64
    public final boolean F() {
        return this.U.o0.f1().h0;
    }

    @Override // defpackage.c64
    public final void I(float[] fArr) {
        this.U.o0.I(fArr);
    }

    @Override // defpackage.c64
    public final long L(c64 c64Var, long j) {
        boolean z = c64Var instanceof dh4;
        ch4 ch4Var = this.U;
        if (!z) {
            ch4 ch4VarL = ym1.l(ch4Var);
            z35 z35Var = ch4VarL.o0;
            long jL = L(ch4VarL.r0, j);
            long j2 = ch4VarL.p0;
            long jG = p95.g(jL, (4294967295L & ((long) Float.floatToRawIntBits((int) (j2 & 4294967295L)))) | (Float.floatToRawIntBits((int) (j2 >> 32)) << 32));
            if (!z35Var.f1().h0) {
                vv3.b("LayoutCoordinate operations are only valid when isAttached is true");
            }
            z35Var.p1();
            z35 z35Var2 = z35Var.q0;
            if (z35Var2 != null) {
                z35Var = z35Var2;
            }
            return p95.h(jG, z35Var.L(c64Var, 0L));
        }
        ch4 ch4Var2 = ((dh4) c64Var).U;
        z35 z35Var3 = ch4Var2.o0;
        z35Var3.p1();
        ch4 ch4VarD1 = ch4Var.o0.b1(z35Var3).d1();
        if (ch4VarD1 != null) {
            long jC = lx3.c(lx3.d(ch4Var2.X0(ch4VarD1, false), h6a.e(j)), ch4Var.X0(ch4VarD1, false));
            return (((long) Float.floatToRawIntBits((int) (jC >> 32))) << 32) | (((long) Float.floatToRawIntBits((int) (jC & 4294967295L))) & 4294967295L);
        }
        ch4 ch4VarL2 = ym1.l(ch4Var2);
        long jD = lx3.d(lx3.d(ch4Var2.X0(ch4VarL2, false), ch4VarL2.p0), h6a.e(j));
        ch4 ch4VarL3 = ym1.l(ch4Var);
        long jC2 = lx3.c(jD, lx3.d(ch4Var.X0(ch4VarL3, false), ch4VarL3.p0));
        long jFloatToRawIntBits = Float.floatToRawIntBits((int) (jC2 >> 32));
        long jFloatToRawIntBits2 = ((long) Float.floatToRawIntBits((int) (jC2 & 4294967295L))) & 4294967295L;
        z35 z35Var4 = ch4VarL3.o0.q0;
        z35Var4.getClass();
        z35 z35Var5 = ch4VarL2.o0.q0;
        z35Var5.getClass();
        return z35Var4.L(z35Var5, jFloatToRawIntBits2 | (jFloatToRawIntBits << 32));
    }

    @Override // defpackage.c64
    public final void O(c64 c64Var, float[] fArr) {
        this.U.o0.O(c64Var, fArr);
    }

    @Override // defpackage.c64
    public final x16 Q(c64 c64Var, boolean z) {
        return this.U.o0.Q(c64Var, z);
    }

    @Override // defpackage.c64
    public final long S() {
        ch4 ch4Var = this.U;
        return (((long) ch4Var.U) << 32) | (((long) ch4Var.V) & 4294967295L);
    }

    @Override // defpackage.c64
    public final long T(long j) {
        return this.U.o0.T(p95.h(j, a()));
    }

    public final long a() {
        ch4 ch4Var = this.U;
        ch4 ch4VarL = ym1.l(ch4Var);
        return p95.g(L(ch4VarL.r0, 0L), ch4Var.o0.L(ch4VarL.o0, 0L));
    }

    @Override // defpackage.c64
    public final long c(long j) {
        return this.U.o0.c(p95.h(j, a()));
    }

    @Override // defpackage.c64
    public final long i(long j) {
        return p95.h(this.U.o0.i(j), a());
    }

    @Override // defpackage.c64
    public final long k(long j) {
        return this.U.o0.k(p95.h(j, a()));
    }

    @Override // defpackage.c64
    public final c64 m() {
        ch4 ch4VarD1;
        if (!F()) {
            vv3.b("LayoutCoordinate operations are only valid when isAttached is true");
        }
        z35 z35Var = ((z35) this.U.o0.o0.z0.e).q0;
        if (z35Var == null || (ch4VarD1 = z35Var.d1()) == null) {
            return null;
        }
        return ch4VarD1.r0;
    }

    @Override // defpackage.c64
    public final long u(c64 c64Var, long j) {
        return L(c64Var, j);
    }

    @Override // defpackage.c64
    public final long z(long j) {
        return p95.h(this.U.o0.z(j), a());
    }
}
