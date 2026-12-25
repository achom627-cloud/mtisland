package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class kp0 {
    public final boolean a;
    public final boolean b;
    public final long c;
    public final long d;
    public final float e;
    public final float f;

    public kp0(boolean z, boolean z2, long j, long j2, float f, float f2) {
        this.a = z;
        this.b = z2;
        this.c = j;
        this.d = j2;
        this.e = f;
        this.f = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kp0)) {
            return false;
        }
        kp0 kp0Var = (kp0) obj;
        return this.a == kp0Var.a && this.b == kp0Var.b && this.c == kp0Var.c && this.d == kp0Var.d && Float.compare(this.e, kp0Var.e) == 0 && Float.compare(this.f, kp0Var.f) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f) + kq5.d(this.e, uq1.c(uq1.c(kq5.g(Boolean.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CapsuleColorSettings(isDayDefault=");
        sb.append(this.a);
        sb.append(", isNightDefault=");
        sb.append(this.b);
        sb.append(", dayColorCombinationId=");
        sb.append(this.c);
        kq5.A(sb, ", nightColorCombinationId=", this.d, ", dayColorTransparency=");
        sb.append(this.e);
        sb.append(", nightColorTransparency=");
        sb.append(this.f);
        sb.append(")");
        return sb.toString();
    }
}
