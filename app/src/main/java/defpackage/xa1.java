package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class xa1 {
    public final boolean a;
    public final String b;

    public xa1(boolean z, String str) {
        this.a = z;
        this.b = str;
    }

    public static xa1 a(xa1 xa1Var, boolean z, String str, int i) {
        if ((i & 1) != 0) {
            z = xa1Var.a;
        }
        if ((i & 2) != 0) {
            str = xa1Var.b;
        }
        xa1Var.getClass();
        str.getClass();
        return new xa1(z, str);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xa1)) {
            return false;
        }
        xa1 xa1Var = (xa1) obj;
        return this.a == xa1Var.a && this.b.equals(xa1Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Boolean.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "ChooseApplicationState(isSearching=" + this.a + ", searchingText=" + this.b + ")";
    }
}
