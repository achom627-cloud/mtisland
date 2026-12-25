package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class zf6 {
    public final int a;
    public final dx2 b;
    public final int c;

    public zf6(int i, int i2, dx2 dx2Var) {
        dx2Var.getClass();
        this.a = i;
        this.b = dx2Var;
        this.c = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zf6)) {
            return false;
        }
        zf6 zf6Var = (zf6) obj;
        return this.a == zf6Var.a && this.b == zf6Var.b && this.c == zf6Var.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + ((this.b.hashCode() + (Integer.hashCode(this.a) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SectionVisual(icon=");
        sb.append(this.a);
        sb.append(", color=");
        sb.append(this.b);
        sb.append(", title=");
        return hi0.j(this.c, ")", sb);
    }
}
