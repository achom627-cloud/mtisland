package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ns6 implements os6 {
    public final hr0 a;

    public ns6(hr0 hr0Var) {
        this.a = hr0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ns6) && this.a.equals(((ns6) obj).a);
    }

    @Override // defpackage.os6
    public final long getId() {
        return Long.MIN_VALUE;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Notification(content=" + this.a + ")";
    }
}
