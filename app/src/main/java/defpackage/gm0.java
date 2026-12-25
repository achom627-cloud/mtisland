package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class gm0 implements tm0 {
    public final a55 a;

    public gm0(a55 a55Var) {
        a55Var.getClass();
        this.a = a55Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof gm0) && this.a == ((gm0) obj).a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "CapsuleNotes(action=" + this.a + ")";
    }
}
