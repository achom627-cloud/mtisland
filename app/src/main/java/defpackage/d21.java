package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class d21 implements g21 {
    public final j21 a;
    public final long b;

    public d21(long j, j21 j21Var) {
        j21Var.getClass();
        this.a = j21Var;
        this.b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d21)) {
            return false;
        }
        d21 d21Var = (d21) obj;
        return this.a == d21Var.a && this.b == d21Var.b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "QUICK_NOTE(gesture=" + this.a + ", colorCombinationId=" + this.b + ")";
    }
}
