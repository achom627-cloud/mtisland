package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class jl7 extends wl7 {
    public final String a;
    public final boolean b;

    public jl7(String str) {
        this.a = str;
        this.b = false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jl7)) {
            return false;
        }
        jl7 jl7Var = (jl7) obj;
        return oz3.d(this.a, jl7Var.a) && this.b == jl7Var.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Navigate(route=" + this.a + ", clearBackStack=" + this.b + ")";
    }

    public jl7(String str, boolean z) {
        this.a = str;
        this.b = z;
    }
}
