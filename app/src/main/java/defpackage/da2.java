package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class da2 extends lw2 {
    public static final da2 X;
    public fr1 W;

    static {
        int i = v87.c;
        int i2 = v87.d;
        long j = v87.e;
        String str = v87.a;
        da2 da2Var = new da2();
        da2Var.W = new fr1(i, i2, j, str);
        X = da2Var;
    }

    @Override // defpackage.zq1
    public final void T(xq1 xq1Var, Runnable runnable) {
        fr1.m(this.W, runnable, 6);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new UnsupportedOperationException("Dispatchers.Default cannot be closed");
    }

    @Override // defpackage.zq1
    public final void o0(xq1 xq1Var, Runnable runnable) {
        fr1.m(this.W, runnable, 2);
    }

    @Override // defpackage.zq1
    public final String toString() {
        return "Dispatchers.Default";
    }

    @Override // defpackage.zq1
    public final zq1 u0(int i) {
        gaa.a(i);
        return i >= v87.c ? this : super.u0(i);
    }
}
