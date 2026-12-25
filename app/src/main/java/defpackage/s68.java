package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class s68 {
    public int a;
    public int b;
    public vz c;

    public static q68 d(int i, byte[] bArr) {
        q68 q68Var = new q68(i, bArr);
        try {
            q68Var.B(i);
            return q68Var;
        } catch (l78 e) {
            throw new IllegalArgumentException(e);
        }
    }

    public abstract int A();

    public abstract int B(int i);

    public abstract void C(int i);

    public abstract int a();

    public abstract boolean b();

    public abstract int c();

    public final void e() throws l78 {
        if (this.a + this.b < 100) {
            return;
        }
        b66.p("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
    }

    public final void f() {
        boolean zI;
        do {
            int iG = g();
            if (iG == 0) {
                return;
            }
            e();
            this.b++;
            zI = i(iG);
            this.b--;
        } while (zI);
    }

    public abstract int g();

    public abstract void h(int i);

    public abstract boolean i(int i);

    public abstract double j();

    public abstract float k();

    public abstract long l();

    public abstract long m();

    public abstract int n();

    public abstract long o();

    public abstract int p();

    public abstract boolean q();

    public abstract String r();

    public abstract String s();

    public abstract m68 t();

    public abstract int u();

    public abstract int v();

    public abstract int w();

    public abstract long x();

    public abstract int y();

    public abstract long z();
}
