package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ye7 {
    public final int a;
    public final int b;
    public final int c;

    public ye7(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ye7)) {
            return false;
        }
        ye7 ye7Var = (ye7) obj;
        return this.a == ye7Var.a && this.b == ye7Var.b && this.c == ye7Var.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + hi0.x(this.b, Integer.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        return hi0.j(this.c, ")", hi0.n(this.a, this.b, "TileKey(grainPx=", ", contrastX10=", ", seed="));
    }
}
