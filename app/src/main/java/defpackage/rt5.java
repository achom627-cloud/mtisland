package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class rt5 {
    public final int a;
    public final boolean b;
    public final boolean c;
    public final boolean d;

    public rt5(int i, boolean z, boolean z2, boolean z3) {
        this.a = i;
        this.b = z;
        this.c = z2;
        this.d = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rt5)) {
            return false;
        }
        rt5 rt5Var = (rt5) obj;
        return this.a == rt5Var.a && this.b == rt5Var.b && this.c == rt5Var.c && this.d == rt5Var.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + kq5.g(kq5.g(Integer.hashCode(this.a) * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        return "PreviewPoke(count=" + this.a + ", isBounce=" + this.b + ", immediate=" + this.c + ", debounce=" + this.d + ")";
    }
}
