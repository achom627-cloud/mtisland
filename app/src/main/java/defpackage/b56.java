package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class b56 extends vj0 {
    public final cv7 a;
    public final List b;
    public final gg3 c;
    public final ye0 d;

    public b56(cv7 cv7Var, List list, gg3 gg3Var, ye0 ye0Var) {
        this.a = cv7Var;
        this.b = list;
        this.c = gg3Var;
        this.d = ye0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof b56) {
            b56 b56Var = (b56) obj;
            return this.a == b56Var.a && this.b.equals(b56Var.b) && this.c == b56Var.c && this.d == b56Var.d;
        }
        return false;
    }

    public final int hashCode() {
        return this.d.hashCode() + kq5.g((this.c.hashCode() + uq1.d(this.b, this.a.hashCode() * 31, 31)) * 31, 31, false);
    }

    public final String toString() {
        return "RequestOpen(virtualCamera=" + this.a + ", sharedCameraIds=" + this.b + ", graphListener=" + this.c + ", isPrewarm=false, isForegroundObserver=" + this.d + ')';
    }
}
