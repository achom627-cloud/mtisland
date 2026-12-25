package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class bh5 extends ku4 implements m64, kj2 {
    public zg5 i0;
    public boolean j0;
    public o9 k0;
    public zo1 l0;
    public float m0;
    public o40 n0;

    public static boolean Y0(long j) {
        return !ht6.a(j, 9205357640488583168L) && (Float.floatToRawIntBits(Float.intBitsToFloat((int) (j & 4294967295L))) & Integer.MAX_VALUE) < 2139095040;
    }

    public static boolean Z0(long j) {
        return !ht6.a(j, 9205357640488583168L) && (Float.floatToRawIntBits(Float.intBitsToFloat((int) (j >> 32))) & Integer.MAX_VALUE) < 2139095040;
    }

    @Override // defpackage.m64
    public final int I(ah4 ah4Var, nn4 nn4Var, int i) {
        if (!X0()) {
            return nn4Var.e0(i);
        }
        long jA1 = a1(jn1.b(0, i, 0, 0, 13));
        return Math.max(in1.i(jA1), nn4Var.e0(i));
    }

    @Override // defpackage.ku4
    public final boolean M0() {
        return false;
    }

    @Override // defpackage.kj2
    public final void T(w64 w64Var) {
        cm0 cm0Var = w64Var.U;
        long jI = this.i0.i();
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(Z0(jI) ? Float.intBitsToFloat((int) (jI >> 32)) : Float.intBitsToFloat((int) (cm0Var.d() >> 32)))) << 32) | (((long) Float.floatToRawIntBits(Y0(jI) ? Float.intBitsToFloat((int) (jI & 4294967295L)) : Float.intBitsToFloat((int) (cm0Var.d() & 4294967295L)))) & 4294967295L);
        long jB = (Float.intBitsToFloat((int) (cm0Var.d() >> 32)) == 0.0f || Float.intBitsToFloat((int) (cm0Var.d() & 4294967295L)) == 0.0f) ? 0L : f0a.b(jFloatToRawIntBits, this.l0.e(jFloatToRawIntBits, cm0Var.d()));
        long jA = this.k0.a((((long) Math.round(Float.intBitsToFloat((int) (jB >> 32)))) << 32) | (((long) Math.round(Float.intBitsToFloat((int) (jB & 4294967295L)))) & 4294967295L), (((long) Math.round(Float.intBitsToFloat((int) (cm0Var.d() >> 32)))) << 32) | (((long) Math.round(Float.intBitsToFloat((int) (cm0Var.d() & 4294967295L)))) & 4294967295L), w64Var.getLayoutDirection());
        float f = (int) (jA >> 32);
        float f2 = (int) (jA & 4294967295L);
        ((i36) cm0Var.V.V).U(f, f2);
        try {
            this.i0.g(w64Var, jB, this.m0, this.n0);
            ((i36) cm0Var.V.V).U(-f, -f2);
            w64Var.a();
        } catch (Throwable th) {
            ((i36) cm0Var.V.V).U(-f, -f2);
            throw th;
        }
    }

    @Override // defpackage.m64
    public final int X(ah4 ah4Var, nn4 nn4Var, int i) {
        if (!X0()) {
            return nn4Var.X(i);
        }
        long jA1 = a1(jn1.b(0, 0, 0, i, 7));
        return Math.max(in1.j(jA1), nn4Var.X(i));
    }

    public final boolean X0() {
        return this.j0 && this.i0.i() != 9205357640488583168L;
    }

    public final long a1(long j) {
        boolean z = false;
        boolean z2 = in1.d(j) && in1.c(j);
        if (in1.f(j) && in1.e(j)) {
            z = true;
        }
        if ((!X0() && z2) || z) {
            return in1.a(j, in1.h(j), 0, in1.g(j), 0, 10);
        }
        long jI = this.i0.i();
        int iRound = Z0(jI) ? Math.round(Float.intBitsToFloat((int) (jI >> 32))) : in1.j(j);
        int iRound2 = Y0(jI) ? Math.round(Float.intBitsToFloat((int) (jI & 4294967295L))) : in1.i(j);
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(jn1.f(iRound2, j))) & 4294967295L) | (((long) Float.floatToRawIntBits(jn1.g(iRound, j))) << 32);
        if (X0()) {
            long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(!Z0(this.i0.i()) ? Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32)) : Float.intBitsToFloat((int) (this.i0.i() >> 32)))) << 32) | (((long) Float.floatToRawIntBits(!Y0(this.i0.i()) ? Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L)) : Float.intBitsToFloat((int) (this.i0.i() & 4294967295L)))) & 4294967295L);
            jFloatToRawIntBits = (Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32)) == 0.0f || Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L)) == 0.0f) ? 0L : f0a.b(jFloatToRawIntBits2, this.l0.e(jFloatToRawIntBits2, jFloatToRawIntBits));
        }
        return in1.a(j, jn1.g(Math.round(Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32))), j), 0, jn1.f(Math.round(Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L))), j), 0, 10);
    }

    @Override // defpackage.m64
    public final un4 e(vn4 vn4Var, nn4 nn4Var, long j) {
        tl5 tl5VarE = nn4Var.e(a1(j));
        return vn4Var.p0(tl5VarE.U, tl5VarE.V, lr2.U, new d0(tl5VarE, 11));
    }

    @Override // defpackage.m64
    public final int g(ah4 ah4Var, nn4 nn4Var, int i) {
        if (!X0()) {
            return nn4Var.c0(i);
        }
        long jA1 = a1(jn1.b(0, 0, 0, i, 7));
        return Math.max(in1.j(jA1), nn4Var.c0(i));
    }

    @Override // defpackage.m64
    public final int r(ah4 ah4Var, nn4 nn4Var, int i) {
        if (!X0()) {
            return nn4Var.g(i);
        }
        long jA1 = a1(jn1.b(0, i, 0, 0, 13));
        return Math.max(in1.i(jA1), nn4Var.g(i));
    }

    public final String toString() {
        return "PainterModifier(painter=" + this.i0 + ", sizeToIntrinsics=" + this.j0 + ", alignment=" + this.k0 + ", alpha=" + this.m0 + ", colorFilter=" + this.n0 + ")";
    }
}
