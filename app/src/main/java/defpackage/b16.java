package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class b16 {
    public final jj4 a;
    public final ts8 b;
    public final Object c = new Object();

    public b16(jj4 jj4Var, ts8 ts8Var) {
        this.a = jj4Var;
        this.b = ts8Var;
    }

    public final void a(long j) {
        synchronized (this.c) {
            h16 h16Var = (h16) this.a.W;
            h16Var.U = j;
            h16Var.h(j);
        }
    }
}
