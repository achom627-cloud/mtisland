package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class nu0 {
    public final long a;
    public final boolean b;
    public final boolean c;
    public final long d;

    public nu0(long j, boolean z, boolean z2, long j2) {
        this.a = j;
        this.b = z;
        this.c = z2;
        this.d = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nu0)) {
            return false;
        }
        nu0 nu0Var = (nu0) obj;
        return this.a == nu0Var.a && this.b == nu0Var.b && this.c == nu0Var.c && this.d == nu0Var.d;
    }

    public final int hashCode() {
        return Long.hashCode(this.d) + kq5.g(kq5.g(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CardConfigKey(id=");
        sb.append(this.a);
        sb.append(", isEnabled=");
        sb.append(this.b);
        sb.append(", sliderHideVolume=");
        sb.append(this.c);
        sb.append(", disableDuration=");
        return j33.p(sb, this.d, ")");
    }
}
