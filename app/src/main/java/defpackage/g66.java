package defpackage;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class g66 implements Serializable {
    public final Throwable U;

    public g66(Throwable th) {
        th.getClass();
        this.U = th;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof g66) {
            return oz3.d(this.U, ((g66) obj).U);
        }
        return false;
    }

    public final int hashCode() {
        return this.U.hashCode();
    }

    public final String toString() {
        return "Failure(" + this.U + ')';
    }
}
