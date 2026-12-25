package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class se1 {
    public static final boolean b = tn7.e;
    public i86 a;

    public static int a(int i, ec0 ec0Var) {
        int iD = d(i);
        int size = ec0Var.size();
        return e(size) + size + iD;
    }

    public static int b(int i) {
        return e((i >> 31) ^ (i << 1));
    }

    public static int c(long j) {
        return f((j >> 63) ^ (j << 1));
    }

    public static int d(int i) {
        return e(i << 3);
    }

    public static int e(int i) {
        return hi0.a(i, 9, 352) >>> 6;
    }

    public static int f(long j) {
        return (640 - (Long.numberOfLeadingZeros(j) * 9)) >>> 6;
    }

    public abstract void g(byte b2);

    public abstract void h(int i, boolean z);

    public abstract void i(int i, ec0 ec0Var);

    public abstract void j(int i, int i2);

    public abstract void k(int i);

    public abstract void l(int i, long j);

    public abstract void m(long j);

    public abstract void n(int i, int i2);

    public abstract void o(int i);

    public abstract void p(byte[] bArr, int i, int i2);

    public abstract void q(String str, int i);

    public abstract void r(int i, int i2);

    public abstract void s(int i, int i2);

    public abstract void t(int i);

    public abstract void u(int i, long j);

    public abstract void v(long j);
}
