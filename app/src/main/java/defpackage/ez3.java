package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ez3 extends iz3 {
    public hz3 j0;
    public boolean k0;

    @Override // defpackage.iz3, defpackage.m64
    public final int I(ah4 ah4Var, nn4 nn4Var, int i) {
        return this.j0 == hz3.U ? nn4Var.e0(i) : nn4Var.g(i);
    }

    @Override // defpackage.iz3
    public final long X0(nn4 nn4Var, long j) {
        int iE0 = this.j0 == hz3.U ? nn4Var.e0(in1.h(j)) : nn4Var.g(in1.h(j));
        if (iE0 < 0) {
            iE0 = 0;
        }
        if (iE0 < 0) {
            xv3.a("height must be >= 0");
        }
        return jn1.h(0, Integer.MAX_VALUE, iE0, iE0);
    }

    @Override // defpackage.iz3
    public final boolean Y0() {
        return this.k0;
    }

    @Override // defpackage.iz3, defpackage.m64
    public final int r(ah4 ah4Var, nn4 nn4Var, int i) {
        return this.j0 == hz3.U ? nn4Var.e0(i) : nn4Var.g(i);
    }
}
