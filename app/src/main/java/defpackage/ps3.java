package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ps3 extends zg5 {
    public final lr3 Z;

    public ps3(lr3 lr3Var) {
        this.Z = lr3Var;
    }

    @Override // defpackage.zg5
    public final long i() {
        lr3 lr3Var = this.Z;
        int iC = lr3Var.c();
        float f = iC > 0 ? iC : Float.NaN;
        int iB = lr3Var.b();
        return (((long) Float.floatToRawIntBits(iB > 0 ? iB : Float.NaN)) & 4294967295L) | (((long) Float.floatToRawIntBits(f)) << 32);
    }

    @Override // defpackage.zg5
    public final void j(lj2 lj2Var) {
        lr3 lr3Var = this.Z;
        int iC = lr3Var.c();
        float fIntBitsToFloat = iC > 0 ? Float.intBitsToFloat((int) (lj2Var.d() >> 32)) / iC : 1.0f;
        int iB = lr3Var.b();
        float fIntBitsToFloat2 = iB > 0 ? Float.intBitsToFloat((int) (lj2Var.d() & 4294967295L)) / iB : 1.0f;
        ic1 ic1VarJ = lj2Var.J();
        long jY = ic1VarJ.y();
        ic1VarJ.q().m();
        try {
            ((i36) ic1VarJ.V).S(fIntBitsToFloat, fIntBitsToFloat2, 0L);
            lr3Var.e(zb.a(lj2Var.J().q()));
        } finally {
            uq1.r(ic1VarJ, jY);
        }
    }
}
