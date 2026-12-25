package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class vg6 {
    public final boolean a;
    public final String b;

    public vg6(boolean z, String str) {
        this.a = z;
        this.b = str;
    }

    public static vg6 a(vg6 vg6Var, boolean z, String str, int i) {
        if ((i & 1) != 0) {
            z = vg6Var.a;
        }
        if ((i & 2) != 0) {
            str = vg6Var.b;
        }
        vg6Var.getClass();
        str.getClass();
        return new vg6(z, str);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vg6)) {
            return false;
        }
        vg6 vg6Var = (vg6) obj;
        return this.a == vg6Var.a && this.b.equals(vg6Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Boolean.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "SelectAppsState(isSearching=" + this.a + ", searchingText=" + this.b + ")";
    }
}
