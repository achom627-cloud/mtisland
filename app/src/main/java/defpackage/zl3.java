package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class zl3 implements ft6 {
    public final a73 U;
    public boolean V;
    public final /* synthetic */ dm3 W;

    public zl3(dm3 dm3Var) {
        this.W = dm3Var;
        this.U = new a73(((i06) dm3Var.c.X).U.j());
    }

    @Override // defpackage.ft6
    public final void a0(long j, c90 c90Var) {
        if (this.V) {
            ev2.r("closed");
            return;
        }
        if (j == 0) {
            return;
        }
        i06 i06Var = (i06) this.W.c.X;
        if (i06Var.W) {
            ev2.r("closed");
            return;
        }
        i06Var.V.g0(j);
        i06Var.g();
        i06Var.n0("\r\n");
        i06Var.a0(j, c90Var);
        i06Var.n0("\r\n");
    }

    @Override // defpackage.ft6, java.lang.AutoCloseable, java.nio.channels.Channel
    public final synchronized void close() {
        if (this.V) {
            return;
        }
        this.V = true;
        ((i06) this.W.c.X).n0("0\r\n\r\n");
        ((i06) this.W.c.X).flush();
        a73 a73Var = this.U;
        cf7 cf7Var = a73Var.e;
        a73Var.e = cf7.d;
        cf7Var.a();
        cf7Var.b();
        this.W.d = 3;
    }

    @Override // defpackage.ft6, java.io.Flushable
    public final synchronized void flush() {
        if (this.V) {
            return;
        }
        ((i06) this.W.c.X).flush();
    }

    @Override // defpackage.ft6
    public final cf7 j() {
        return this.U;
    }
}
