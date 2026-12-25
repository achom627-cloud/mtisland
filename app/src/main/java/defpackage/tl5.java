package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class tl5 {
    public int U;
    public int V;
    public long W = 0;
    public long X = ul5.b;
    public long Y = 0;

    public abstract int i0(p9 p9Var);

    public int j0() {
        return (int) (this.W & 4294967295L);
    }

    public Object l() {
        return null;
    }

    public int l0() {
        return (int) (this.W >> 32);
    }

    public final void m0() {
        this.U = xu9.c((int) (this.W >> 32), in1.j(this.X), in1.h(this.X));
        int iC = xu9.c((int) (this.W & 4294967295L), in1.i(this.X), in1.g(this.X));
        this.V = iC;
        int i = this.U;
        long j = this.W;
        this.Y = (((long) ((i - ((int) (j >> 32))) / 2)) << 32) | (4294967295L & ((long) ((iC - ((int) (j & 4294967295L))) / 2)));
    }

    public abstract void n0(long j, float f, z83 z83Var);

    public void o0(long j, float f, tg3 tg3Var) {
        n0(j, f, null);
    }

    public final void q0(long j) {
        if (tx3.a(this.W, j)) {
            return;
        }
        this.W = j;
        m0();
    }

    public final void u0(long j) {
        if (in1.b(this.X, j)) {
            return;
        }
        this.X = j;
        m0();
    }
}
