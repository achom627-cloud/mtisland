package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ui8 implements vh8 {
    @Override // defpackage.hc8
    public final ic8 a() {
        return f().a();
    }

    @Override // defpackage.fl8
    public void b(pe8 pe8Var) {
        f().b(pe8Var);
    }

    @Override // defpackage.fl8
    public final Runnable c(bl8 bl8Var) {
        return f().c(bl8Var);
    }

    @Override // defpackage.vh8
    public final fa8 d() {
        return f().d();
    }

    @Override // defpackage.rh8
    public nh8 e(ng5 ng5Var, od8 od8Var, ia8 ia8Var, wa8[] wa8VarArr) {
        throw null;
    }

    public abstract vh8 f();

    public final String toString() {
        j30 j30VarC = wd5.c(this);
        j30VarC.i(f(), "delegate");
        return j30VarC.toString();
    }
}
