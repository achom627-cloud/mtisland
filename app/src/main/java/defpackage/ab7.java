package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ab7 {
    public final z20 a;
    public final z20 b;

    public ab7() {
        z20 z20Var = ro3.h0;
        this.a = z20Var;
        this.b = z20Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ab7)) {
            return false;
        }
        ab7 ab7Var = (ab7) obj;
        return oz3.d(this.a, ab7Var.a) && oz3.d(this.b, ab7Var.b);
    }

    public final int hashCode() {
        return Float.hashCode(this.b.a) + kq5.d(this.a.a, Boolean.hashCode(false) * 31, 31);
    }

    public final String toString() {
        return "Inside(isAlwaysMinimized=false, minimizedAlignment=" + this.a + ", expandedAlignment=" + this.b + ")";
    }
}
