package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class w03 {
    public final float a;
    public final float b;
    public final long c;

    public w03(float f, float f2, long j) {
        this.a = f;
        this.b = f2;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w03)) {
            return false;
        }
        w03 w03Var = (w03) obj;
        return Float.compare(this.a, w03Var.a) == 0 && Float.compare(this.b, w03Var.b) == 0 && this.c == w03Var.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + kq5.d(this.b, Float.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        return j33.p(hi0.p("FlingInfo(initialVelocity=", this.a, ", distance=", this.b, ", duration="), this.c, ")");
    }
}
