package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class be7 implements wq1 {
    public final ThreadLocal U;

    public be7(ThreadLocal threadLocal) {
        this.U = threadLocal;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof be7) && oz3.d(this.U, ((be7) obj).U);
    }

    public final int hashCode() {
        return this.U.hashCode();
    }

    public final String toString() {
        return "ThreadLocalKey(threadLocal=" + this.U + ')';
    }
}
