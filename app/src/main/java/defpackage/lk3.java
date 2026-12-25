package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class lk3 {
    public final int a;
    public final int b;
    public final boolean c;
    public final Integer d;
    public final x83 e;

    public lk3(int i, int i2, boolean z, Integer num, x83 x83Var) {
        x83Var.getClass();
        this.a = i;
        this.b = i2;
        this.c = z;
        this.d = num;
        this.e = x83Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lk3)) {
            return false;
        }
        lk3 lk3Var = (lk3) obj;
        return this.a == lk3Var.a && this.b == lk3Var.b && this.c == lk3Var.c && oz3.d(this.d, lk3Var.d) && oz3.d(this.e, lk3Var.e);
    }

    public final int hashCode() {
        int iG = kq5.g(hi0.x(this.b, Integer.hashCode(this.a) * 31, 31), 31, this.c);
        Integer num = this.d;
        return this.e.hashCode() + ((iG + (num == null ? 0 : num.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sbN = hi0.n(this.a, this.b, "HoldMenuItem(icon=", ", title=", ", isDestructive=");
        sbN.append(this.c);
        sbN.append(", lottieIcon=");
        sbN.append(this.d);
        sbN.append(", onClick=");
        sbN.append(this.e);
        sbN.append(")");
        return sbN.toString();
    }
}
