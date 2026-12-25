package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class a1 extends ty9 {
    @Override // defpackage.ty9
    public final boolean a(c1 c1Var, y0 y0Var, y0 y0Var2) {
        synchronized (c1Var) {
            try {
                if (c1Var.V != y0Var) {
                    return false;
                }
                c1Var.V = y0Var2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.ty9
    public final boolean b(c1 c1Var, Object obj, Object obj2) {
        synchronized (c1Var) {
            try {
                if (c1Var.U != obj) {
                    return false;
                }
                c1Var.U = obj2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.ty9
    public final boolean c(c1 c1Var, b1 b1Var, b1 b1Var2) {
        synchronized (c1Var) {
            try {
                if (c1Var.W != b1Var) {
                    return false;
                }
                c1Var.W = b1Var2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.ty9
    public final void f(b1 b1Var, b1 b1Var2) {
        b1Var.b = b1Var2;
    }

    @Override // defpackage.ty9
    public final void g(b1 b1Var, Thread thread) {
        b1Var.a = thread;
    }
}
