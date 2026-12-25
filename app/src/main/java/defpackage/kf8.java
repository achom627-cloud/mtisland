package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class kf8 implements r09 {
    public final /* synthetic */ qf8 U;

    public /* synthetic */ kf8(qf8 qf8Var) {
        this.U = qf8Var;
    }

    @Override // defpackage.r09
    public void a(Object obj) {
        qf8 qf8Var = this.U;
        pe8 pe8Var = (pe8) obj;
        synchronized (qf8Var) {
            if (qf8Var.h(2)) {
                if (pe8Var.f()) {
                    qf8Var.u.b();
                } else {
                    qf8Var.f(pe8Var, true);
                }
            }
        }
    }

    @Override // defpackage.r09
    public void c(Throwable th) {
        this.U.p(th);
    }
}
