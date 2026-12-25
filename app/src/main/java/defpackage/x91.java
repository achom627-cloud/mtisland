package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class x91 {
    public final int a;
    public final String b;
    public final String c;

    public x91(int i, String str, String str2) {
        str.getClass();
        this.a = i;
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x91)) {
            return false;
        }
        x91 x91Var = (x91) obj;
        return this.a == x91Var.a && oz3.d(this.b, x91Var.b) && this.c.equals(x91Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + kq5.f(Integer.hashCode(this.a) * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ChargingMetric(kind=");
        sb.append(this.a);
        sb.append(", value=");
        sb.append(this.b);
        sb.append(", unit=");
        return kq5.q(sb, this.c, ")");
    }
}
