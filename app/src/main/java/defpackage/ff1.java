package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ff1 {
    public final long a;
    public final int b;

    public /* synthetic */ ff1(int i, int i2) {
        this((i2 & 2) != 0 ? -1 : i, 0L);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ff1)) {
            return false;
        }
        ff1 ff1Var = (ff1) obj;
        return this.a == ff1Var.a && this.b == ff1Var.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "ColorCombinationOne(id=" + this.a + ", color=" + this.b + ")";
    }

    public ff1(int i, long j) {
        this.a = j;
        this.b = i;
    }
}
