package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class om7 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final double f;
    public final String g;
    public final boolean h;
    public final boolean i;

    public om7(String str, String str2, String str3, String str4, String str5, double d, String str6, boolean z, boolean z2) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = d;
        this.g = str6;
        this.h = z;
        this.i = z2;
    }

    public static om7 a(om7 om7Var, String str, int i) {
        String str2 = om7Var.a;
        if ((i & 2) != 0) {
            str = om7Var.b;
        }
        return new om7(str2, str, om7Var.c, om7Var.d, om7Var.e, om7Var.f, om7Var.g, om7Var.h, om7Var.i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof om7)) {
            return false;
        }
        om7 om7Var = (om7) obj;
        return this.a.equals(om7Var.a) && this.b.equals(om7Var.b) && this.c.equals(om7Var.c) && this.d.equals(om7Var.d) && this.e.equals(om7Var.e) && Double.compare(this.f, om7Var.f) == 0 && this.g.equals(om7Var.g) && this.h == om7Var.h && this.i == om7Var.i;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.i) + kq5.g(kq5.f((Double.hashCode(this.f) + kq5.f(kq5.f(kq5.f(kq5.f(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e)) * 31, 31, this.g), 31, this.h);
    }

    public final String toString() {
        StringBuilder sbO = uq1.o("UniversalPurchase(id=", this.a, ", name=", this.b, ", token=");
        hi0.w(sbO, this.c, ", price=", this.d, ", type=");
        sbO.append(this.e);
        sbO.append(", priceF=");
        sbO.append(this.f);
        sbO.append(", currencyF=");
        sbO.append(this.g);
        sbO.append(", isTrial=");
        sbO.append(this.h);
        sbO.append(", isBest=");
        sbO.append(this.i);
        sbO.append(")");
        return sbO.toString();
    }
}
