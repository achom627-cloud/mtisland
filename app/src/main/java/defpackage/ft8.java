package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ft8 extends s79 {
    @Override // defpackage.s79
    public final ct8 e(kv8 kv8Var) {
        ct8 ct8Var;
        ct8 ct8Var2 = ct8.d;
        synchronized (kv8Var) {
            try {
                ct8Var = kv8Var.V;
                if (ct8Var != ct8Var2) {
                    kv8Var.V = ct8Var2;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return ct8Var;
    }

    @Override // defpackage.s79
    public final ht8 f(kv8 kv8Var) {
        ht8 ht8Var;
        ht8 ht8Var2 = ht8.c;
        synchronized (kv8Var) {
            try {
                ht8Var = kv8Var.W;
                if (ht8Var != ht8Var2) {
                    kv8Var.W = ht8Var2;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return ht8Var;
    }

    @Override // defpackage.s79
    public final void g(ht8 ht8Var, ht8 ht8Var2) {
        ht8Var.b = ht8Var2;
    }

    @Override // defpackage.s79
    public final void h(ht8 ht8Var, Thread thread) {
        ht8Var.a = thread;
    }

    @Override // defpackage.s79
    public final boolean i(kv8 kv8Var, ct8 ct8Var, ct8 ct8Var2) {
        synchronized (kv8Var) {
            try {
                if (kv8Var.V != ct8Var) {
                    return false;
                }
                kv8Var.V = ct8Var2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.s79
    public final boolean j(kt8 kt8Var, Object obj, Object obj2) {
        synchronized (kt8Var) {
            try {
                if (kt8Var.U != obj) {
                    return false;
                }
                kt8Var.U = obj2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.s79
    public final boolean k(kt8 kt8Var, ht8 ht8Var, ht8 ht8Var2) {
        synchronized (kt8Var) {
            try {
                if (kt8Var.W != ht8Var) {
                    return false;
                }
                kt8Var.W = ht8Var2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
