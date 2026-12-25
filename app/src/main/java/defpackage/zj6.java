package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class zj6 {
    public final k56 a;
    public final int b;
    public final long c;

    public zj6(k56 k56Var, int i, long j) {
        this.a = k56Var;
        this.b = i;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zj6)) {
            return false;
        }
        zj6 zj6Var = (zj6) obj;
        return this.a == zj6Var.a && this.b == zj6Var.b && this.c == zj6Var.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + hi0.x(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AnchorInfo(direction=");
        sb.append(this.a);
        sb.append(", offset=");
        sb.append(this.b);
        sb.append(", selectableId=");
        return j33.p(sb, this.c, ")");
    }
}
