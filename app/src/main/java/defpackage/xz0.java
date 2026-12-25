package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class xz0 implements zz0 {
    public final g21 a;
    public final boolean b;
    public final long c;

    public xz0(g21 g21Var, boolean z, long j) {
        g21Var.getClass();
        this.a = g21Var;
        this.b = z;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xz0)) {
            return false;
        }
        xz0 xz0Var = (xz0) obj;
        return oz3.d(this.a, xz0Var.a) && this.b == xz0Var.b && this.c == xz0Var.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + kq5.g(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Expanded(content=");
        sb.append(this.a);
        sb.append(", isPopup=");
        sb.append(this.b);
        sb.append(", popupDelay=");
        return j33.p(sb, this.c, ")");
    }

    public /* synthetic */ xz0(g21 g21Var, int i) {
        this((i & 1) != 0 ? y11.a : g21Var, false, 3000L);
    }
}
