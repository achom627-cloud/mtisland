package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class jv2 implements Runnable, Comparable, mf2 {
    public long U;
    public int V = -1;
    private volatile Object _heap;

    public jv2(long j) {
        this.U = j;
    }

    @Override // defpackage.mf2
    public final void a() {
        synchronized (this) {
            try {
                Object obj = this._heap;
                v2 v2Var = o79.a;
                if (obj == v2Var) {
                    return;
                }
                kv2 kv2Var = obj instanceof kv2 ? (kv2) obj : null;
                if (kv2Var != null) {
                    synchronized (kv2Var) {
                        Object obj2 = this._heap;
                        if ((obj2 instanceof de7 ? (de7) obj2 : null) != null) {
                            kv2Var.b(this.V);
                        }
                    }
                }
                this._heap = v2Var;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final int c(long j, kv2 kv2Var, lv2 lv2Var) {
        synchronized (this) {
            if (this._heap == o79.a) {
                return 2;
            }
            synchronized (kv2Var) {
                try {
                    jv2[] jv2VarArr = kv2Var.a;
                    jv2 jv2Var = jv2VarArr != null ? jv2VarArr[0] : null;
                    if (lv2.c0.get(lv2Var) == 1) {
                        return 1;
                    }
                    if (jv2Var == null) {
                        kv2Var.c = j;
                    } else {
                        long j2 = jv2Var.U;
                        if (j2 - j < 0) {
                            j = j2;
                        }
                        if (j - kv2Var.c > 0) {
                            kv2Var.c = j;
                        }
                    }
                    long j3 = this.U;
                    long j4 = kv2Var.c;
                    if (j3 - j4 < 0) {
                        this.U = j4;
                    }
                    kv2Var.a(this);
                    return 0;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        long j = this.U - ((jv2) obj).U;
        if (j > 0) {
            return 1;
        }
        return j < 0 ? -1 : 0;
    }

    public final void d(kv2 kv2Var) {
        if (this._heap != o79.a) {
            this._heap = kv2Var;
        } else {
            ev2.o("Failed requirement.");
        }
    }

    public String toString() {
        return "Delayed[nanos=" + this.U + ']';
    }
}
