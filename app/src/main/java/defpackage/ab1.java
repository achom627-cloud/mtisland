package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ab1 {
    public final boolean a;
    public final String b;

    public ab1(boolean z, String str) {
        this.a = z;
        this.b = str;
    }

    public static ab1 a(ab1 ab1Var, boolean z, String str, int i) {
        if ((i & 1) != 0) {
            z = ab1Var.a;
        }
        if ((i & 2) != 0) {
            str = ab1Var.b;
        }
        ab1Var.getClass();
        str.getClass();
        return new ab1(z, str);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ab1)) {
            return false;
        }
        ab1 ab1Var = (ab1) obj;
        return this.a == ab1Var.a && this.b.equals(ab1Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Boolean.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "ChooseNotificationApplicationState(isSearching=" + this.a + ", searchingText=" + this.b + ")";
    }
}
