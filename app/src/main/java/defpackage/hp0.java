package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class hp0 {
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final w76 f;
    public final float g;
    public final boolean h;
    public final boolean i;
    public final boolean j;
    public final boolean k;
    public final boolean l;
    public final boolean m;
    public final boolean n;

    public hp0(long j, long j2, long j3, long j4, long j5, w76 w76Var, float f, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7) {
        w76Var.getClass();
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
        this.e = j5;
        this.f = w76Var;
        this.g = f;
        this.h = z;
        this.i = z2;
        this.j = z3;
        this.k = z4;
        this.l = z5;
        this.m = z6;
        this.n = z7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hp0)) {
            return false;
        }
        hp0 hp0Var = (hp0) obj;
        return ef1.d(this.a, hp0Var.a) && ef1.d(this.b, hp0Var.b) && ef1.d(this.c, hp0Var.c) && ef1.d(this.d, hp0Var.d) && ef1.d(this.e, hp0Var.e) && this.f == hp0Var.f && ch2.b(this.g, hp0Var.g) && this.h == hp0Var.h && this.i == hp0Var.i && this.j == hp0Var.j && this.k == hp0Var.k && this.l == hp0Var.l && this.m == hp0Var.m && this.n == hp0Var.n;
    }

    public final int hashCode() {
        int i = ef1.k;
        return Boolean.hashCode(this.n) + kq5.g(kq5.g(kq5.g(kq5.g(kq5.g(kq5.g(kq5.d(this.g, (this.f.hashCode() + uq1.c(uq1.c(uq1.c(uq1.c(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e)) * 31, 31), 31, this.h), 31, this.i), 31, this.j), 31, this.k), 31, this.l), 31, this.m);
    }

    public final String toString() {
        String strJ = ef1.j(this.a);
        String strJ2 = ef1.j(this.b);
        String strJ3 = ef1.j(this.c);
        String strJ4 = ef1.j(this.d);
        String strJ5 = ef1.j(this.e);
        String strC = ch2.c(this.g);
        StringBuilder sbO = uq1.o("CapsuleCardStyle(finalBackgroundColor=", strJ, ", finalOutlineColor=", strJ2, ", finalLightColor=");
        hi0.w(sbO, strJ3, ", finalRippleColor=", strJ4, ", finalShadowColor=");
        sbO.append(strJ5);
        sbO.append(", rippleStyle=");
        sbO.append(this.f);
        sbO.append(", outlineWidth=");
        sbO.append(strC);
        sbO.append(", outline=");
        sbO.append(this.h);
        sbO.append(", softLight=");
        sbO.append(this.i);
        sbO.append(", ripple=");
        sbO.append(this.j);
        sbO.append(", shadow=");
        sbO.append(this.k);
        sbO.append(", gradient=");
        sbO.append(this.l);
        sbO.append(", bouncyEffect=");
        sbO.append(this.m);
        sbO.append(", grain=");
        sbO.append(this.n);
        sbO.append(")");
        return sbO.toString();
    }
}
