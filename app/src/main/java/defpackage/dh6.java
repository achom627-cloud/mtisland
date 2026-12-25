package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class dh6 {
    public final int a;
    public final int b;
    public final Integer c;
    public boolean d;

    public dh6(int i, int i2, Integer num, int i3) {
        num = (i3 & 4) != 0 ? null : num;
        this.a = i;
        this.b = i2;
        this.c = num;
        this.d = false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dh6)) {
            return false;
        }
        dh6 dh6Var = (dh6) obj;
        return this.a == dh6Var.a && this.b == dh6Var.b && oz3.d(this.c, dh6Var.c) && this.d == dh6Var.d;
    }

    public final int hashCode() {
        int iX = hi0.x(this.b, Integer.hashCode(this.a) * 31, 31);
        Integer num = this.c;
        return Boolean.hashCode(this.d) + ((iX + (num == null ? 0 : num.hashCode())) * 31);
    }

    public final String toString() {
        boolean z = this.d;
        StringBuilder sbN = hi0.n(this.a, this.b, "SelectItem(id=", ", iconResourceId=", ", textResourceId=");
        sbN.append(this.c);
        sbN.append(", isPro=");
        sbN.append(z);
        sbN.append(")");
        return sbN.toString();
    }
}
