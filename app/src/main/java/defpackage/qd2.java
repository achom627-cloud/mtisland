package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class qd2 {
    public final boolean a;
    public final boolean b;
    public final ag6 c;
    public final boolean d;
    public final boolean e;
    public final String f;
    public final int g;

    public qd2(int i, boolean z, boolean z2) {
        this.a = true;
        this.b = true;
        this.c = ag6.U;
        this.d = z;
        this.e = z2;
        this.f = "";
        this.g = 2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qd2)) {
            return false;
        }
        qd2 qd2Var = (qd2) obj;
        return this.a == qd2Var.a && this.b == qd2Var.b && this.c == qd2Var.c && this.d == qd2Var.d && this.e == qd2Var.e && this.g == qd2Var.g;
    }

    public final int hashCode() {
        return (kq5.g(kq5.g((this.c.hashCode() + kq5.g(Boolean.hashCode(this.a) * 31, 31, this.b)) * 31, 31, this.d), 31, this.e) + this.g) * 31;
    }

    public qd2(int i, boolean z) {
        this(224, (i & 4) != 0 ? true : z, true);
    }
}
