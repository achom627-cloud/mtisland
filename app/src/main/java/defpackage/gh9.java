package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class gh9 extends x79 {
    @Override // defpackage.x79
    public final void p(qk9 qk9Var, qk9 qk9Var2) {
        qk9Var.b = qk9Var2;
    }

    @Override // defpackage.x79
    public final void q(qk9 qk9Var, Thread thread) {
        qk9Var.a = thread;
    }

    @Override // defpackage.x79
    public final boolean r(np9 np9Var, u39 u39Var, u39 u39Var2) {
        synchronized (np9Var) {
            try {
                if (np9Var.V != u39Var) {
                    return false;
                }
                np9Var.V = u39Var2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.x79
    public final boolean s(np9 np9Var, Object obj, Object obj2) {
        synchronized (np9Var) {
            try {
                if (np9Var.U != obj) {
                    return false;
                }
                np9Var.U = obj2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.x79
    public final boolean t(np9 np9Var, qk9 qk9Var, qk9 qk9Var2) {
        synchronized (np9Var) {
            try {
                if (np9Var.W != qk9Var) {
                    return false;
                }
                np9Var.W = qk9Var2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
