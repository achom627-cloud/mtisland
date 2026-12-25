package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class p87 {
    public final w5a a = new w5a();

    public p87(zw7 zw7Var) {
        zw7 zw7Var2 = new zw7(16, this);
        zw7Var.getClass();
        ((w5a) zw7Var.V).b(q87.a, new zw7(5, zw7Var2));
    }

    public final boolean a(Exception exc) {
        w5a w5aVar = this.a;
        w5aVar.getClass();
        ni9.f(exc, "Exception must not be null");
        synchronized (w5aVar.a) {
            try {
                if (w5aVar.c) {
                    return false;
                }
                w5aVar.c = true;
                w5aVar.f = exc;
                w5aVar.b.x(w5aVar);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public p87() {
    }
}
