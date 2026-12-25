package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class u20 {
    public final ba1 a;
    public final int b;
    public final float c;
    public final float d;
    public final int e;
    public final double f;
    public final long g;

    public u20(ba1 ba1Var, int i, float f, float f2, int i2, double d, long j) {
        this.a = ba1Var;
        this.b = i;
        this.c = f;
        this.d = f2;
        this.e = i2;
        this.f = d;
        this.g = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u20)) {
            return false;
        }
        u20 u20Var = (u20) obj;
        return this.a == u20Var.a && this.b == u20Var.b && Float.compare(this.c, u20Var.c) == 0 && Float.compare(this.d, u20Var.d) == 0 && this.e == u20Var.e && Double.compare(this.f, u20Var.f) == 0 && this.g == u20Var.g;
    }

    public final int hashCode() {
        return Long.hashCode(this.g) + ((Double.hashCode(this.f) + hi0.x(this.e, kq5.d(this.d, kq5.d(this.c, hi0.x(this.b, this.a.hashCode() * 31, 31), 31), 31), 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BatteryInformation(chargingStatus=");
        sb.append(this.a);
        sb.append(", percentage=");
        sb.append(this.b);
        sb.append(", voltage=");
        hi0.v(sb, this.c, ", temp=", this.d, ", currentNowMA=");
        sb.append(this.e);
        sb.append(", currentW=");
        sb.append(this.f);
        sb.append(", timeLeft=");
        sb.append(this.g);
        sb.append(")");
        return sb.toString();
    }
}
