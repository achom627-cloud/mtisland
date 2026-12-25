package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class au4 {
    public final ag6 a = ag6.U;
    public final boolean b = true;
    public final boolean c = true;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof au4)) {
            return false;
        }
        au4 au4Var = (au4) obj;
        return this.a == au4Var.a && this.c == au4Var.c && this.b == au4Var.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + kq5.g(this.a.hashCode() * 31, 29791, this.b);
    }
}
