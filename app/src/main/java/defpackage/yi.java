package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class yi {
    public final Float a;
    public final int b;
    public final km2 c;
    public final int d;

    public yi(Float f, int i, km2 km2Var, int i2) {
        km2Var.getClass();
        this.a = f;
        this.b = i;
        this.c = km2Var;
        this.d = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yi)) {
            return false;
        }
        yi yiVar = (yi) obj;
        return oz3.d(this.a, yiVar.a) && this.b == yiVar.b && oz3.d(this.c, yiVar.c) && this.d == yiVar.d;
    }

    public final int hashCode() {
        Float f = this.a;
        return Integer.hashCode(this.d) + ((this.c.hashCode() + hi0.x(this.b, (f == null ? 0 : f.hashCode()) * 31, 31)) * 31);
    }

    public final String toString() {
        return "AnimSegment(target=" + this.a + ", duration=" + this.b + ", easing=" + this.c + ", delay=" + this.d + ")";
    }
}
