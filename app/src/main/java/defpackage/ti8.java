package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ti8 implements ph8 {
    public abstract ph8 a();

    @Override // defpackage.ph8
    public final void c() {
        a().c();
    }

    @Override // defpackage.ph8
    public final void i(xf8 xf8Var) {
        a().i(xf8Var);
    }

    @Override // defpackage.ph8
    public void m(pe8 pe8Var, oh8 oh8Var, od8 od8Var) {
        throw null;
    }

    @Override // defpackage.ph8
    public final void p(od8 od8Var) {
        a().p(od8Var);
    }

    public final String toString() {
        j30 j30VarC = wd5.c(this);
        j30VarC.i(a(), "delegate");
        return j30VarC.toString();
    }
}
