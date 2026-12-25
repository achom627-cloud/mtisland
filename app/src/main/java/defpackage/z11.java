package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class z11 implements g21 {
    public final j21 a;
    public final us6 b;

    public z11(j21 j21Var, us6 us6Var) {
        us6Var.getClass();
        this.a = j21Var;
        this.b = us6Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z11)) {
            return false;
        }
        z11 z11Var = (z11) obj;
        return this.a == z11Var.a && oz3.d(this.b, z11Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "NOTIFICATION(gesture=" + this.a + ", notification=" + this.b + ")";
    }
}
