package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class z26 extends e5a {
    public final e5a a;
    public final int b;

    public z26(e5a e5aVar, int i) {
        this.a = e5aVar;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof z26)) {
            return false;
        }
        z26 z26Var = (z26) obj;
        return z26Var.a.equals(this.a) && z26Var.b == this.b;
    }

    public final int hashCode() {
        return this.a.hashCode() + (this.b * 31);
    }
}
