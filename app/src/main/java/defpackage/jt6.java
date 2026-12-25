package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class jt6 {
    public final lj a;
    public long b;

    public jt6(lj ljVar, long j) {
        this.a = ljVar;
        this.b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof jt6) {
            jt6 jt6Var = (jt6) obj;
            if (this.a == jt6Var.a && tx3.a(this.b, jt6Var.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "AnimData(anim=" + this.a + ", startSize=" + tx3.b(this.b) + ")";
    }
}
