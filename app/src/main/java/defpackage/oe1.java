package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class oe1 {
    public int a;
    public Object b;

    public static int b(int i) {
        return (-(i & 1)) ^ (i >>> 1);
    }

    public static long c(long j) {
        return (-(j & 1)) ^ (j >>> 1);
    }

    public static le1 f(byte[] bArr, int i, int i2, boolean z) {
        le1 le1Var = new le1(bArr, i, i2, z);
        try {
            le1Var.h(i2);
            return le1Var;
        } catch (yz3 e) {
            throw new IllegalArgumentException(e);
        }
    }

    public abstract long A();

    public abstract boolean B(int i);

    public void C() throws zz3 {
        boolean zB;
        do {
            int iY = y();
            if (iY == 0) {
                return;
            }
            int i = this.a;
            if (i >= 100) {
                throw new zz3("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
            }
            this.a = i + 1;
            zB = B(iY);
            this.a--;
        } while (zB);
    }

    public abstract void a(int i);

    public abstract int d();

    public abstract boolean e();

    public abstract void g(int i);

    public abstract int h(int i);

    public abstract boolean i();

    public abstract fc0 j();

    public abstract gc0 k();

    public abstract double l();

    public abstract int m();

    public abstract int n();

    public abstract long o();

    public abstract float p();

    public abstract int q();

    public abstract long r();

    public abstract int s();

    public abstract long t();

    public abstract int u();

    public abstract long v();

    public abstract String w();

    public abstract String x();

    public abstract int y();

    public abstract int z();
}
