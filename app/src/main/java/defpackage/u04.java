package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class u04 extends CancellationException implements wp1 {
    public final transient t04 U;

    public u04(String str, Throwable th, f14 f14Var) {
        super(str);
        this.U = f14Var;
        if (th != null) {
            initCause(th);
        }
    }

    @Override // defpackage.wp1
    public final /* bridge */ /* synthetic */ Throwable a() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof u04)) {
            return false;
        }
        u04 u04Var = (u04) obj;
        if (!oz3.d(u04Var.getMessage(), getMessage())) {
            return false;
        }
        Object obj2 = u04Var.U;
        if (obj2 == null) {
            obj2 = f45.V;
        }
        Object obj3 = this.U;
        if (obj3 == null) {
            obj3 = f45.V;
        }
        return oz3.d(obj2, obj3) && oz3.d(u04Var.getCause(), getCause());
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    public final int hashCode() {
        String message = getMessage();
        message.getClass();
        int iHashCode = message.hashCode() * 31;
        Object obj = this.U;
        if (obj == null) {
            obj = f45.V;
        }
        int iHashCode2 = (obj.hashCode() + iHashCode) * 31;
        Throwable cause = getCause();
        return iHashCode2 + (cause != null ? cause.hashCode() : 0);
    }

    @Override // java.lang.Throwable
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("; job=");
        Object obj = this.U;
        if (obj == null) {
            obj = f45.V;
        }
        sb.append(obj);
        return sb.toString();
    }
}
