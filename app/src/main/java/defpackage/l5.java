package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class l5 {
    public final boolean a;
    public final String b;

    public l5(boolean z, String str) {
        this.a = z;
        this.b = str;
    }

    public static l5 a(l5 l5Var, boolean z, String str, int i) {
        if ((i & 1) != 0) {
            z = l5Var.a;
        }
        if ((i & 2) != 0) {
            str = l5Var.b;
        }
        l5Var.getClass();
        str.getClass();
        return new l5(z, str);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l5)) {
            return false;
        }
        l5 l5Var = (l5) obj;
        return this.a == l5Var.a && oz3.d(this.b, l5Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Boolean.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "AddApplicationState(isSearching=" + this.a + ", searchingText=" + this.b + ")";
    }

    public /* synthetic */ l5() {
        this(false, "");
    }
}
