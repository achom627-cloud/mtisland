package defpackage;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class j66 implements Serializable {
    public final Object U;

    public /* synthetic */ j66(Object obj) {
        this.U = obj;
    }

    public static final Throwable a(Object obj) {
        if (obj instanceof g66) {
            return ((g66) obj).U;
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof j66) {
            return oz3.d(this.U, ((j66) obj).U);
        }
        return false;
    }

    public final int hashCode() {
        Object obj = this.U;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public final String toString() {
        Object obj = this.U;
        if (obj instanceof g66) {
            return ((g66) obj).toString();
        }
        return "Success(" + obj + ')';
    }
}
