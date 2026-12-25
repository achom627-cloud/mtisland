package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ie8 extends sa8 {
    @Override // defpackage.sa8
    public final void b(int i) {
        g().b(i);
    }

    @Override // defpackage.sa8
    public void c(String str, Throwable th) {
        throw null;
    }

    @Override // defpackage.sa8
    public final void d() {
        g().d();
    }

    @Override // defpackage.sa8
    public final boolean f() {
        return g().f();
    }

    public abstract sa8 g();

    public final String toString() {
        j30 j30VarC = wd5.c(this);
        j30VarC.i(g(), "delegate");
        return j30VarC.toString();
    }
}
