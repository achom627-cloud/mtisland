package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class lz3 extends iz3 {
    public hz3 j0;
    public boolean k0;

    @Override // defpackage.iz3, defpackage.m64
    public final int X(ah4 ah4Var, nn4 nn4Var, int i) {
        return this.j0 == hz3.U ? nn4Var.X(i) : nn4Var.c0(i);
    }

    @Override // defpackage.iz3
    public final long X0(nn4 nn4Var, long j) {
        int iX = this.j0 == hz3.U ? nn4Var.X(in1.g(j)) : nn4Var.c0(in1.g(j));
        if (iX < 0) {
            iX = 0;
        }
        if (iX < 0) {
            xv3.a("width must be >= 0");
        }
        return jn1.h(iX, iX, 0, Integer.MAX_VALUE);
    }

    @Override // defpackage.iz3
    public final boolean Y0() {
        return this.k0;
    }

    @Override // defpackage.iz3, defpackage.m64
    public final int g(ah4 ah4Var, nn4 nn4Var, int i) {
        return this.j0 == hz3.U ? nn4Var.X(i) : nn4Var.c0(i);
    }
}
