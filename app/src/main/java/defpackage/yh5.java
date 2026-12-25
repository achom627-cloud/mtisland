package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class yh5 implements jm {
    public final int a;
    public final int b;
    public final long c;
    public final ec7 d;
    public final cm5 e;
    public final bd4 f;
    public final int g;
    public final int h;
    public final yc7 i;

    public yh5(int i, int i2, long j, ec7 ec7Var, cm5 cm5Var, bd4 bd4Var, int i3, int i4, yc7 yc7Var) {
        this.a = i;
        this.b = i2;
        this.c = j;
        this.d = ec7Var;
        this.e = cm5Var;
        this.f = bd4Var;
        this.g = i3;
        this.h = i4;
        this.i = yc7Var;
        if (kd7.a(j, kd7.c) || kd7.c(j) >= 0.0f) {
            return;
        }
        wv3.b("lineHeight can't be negative (" + kd7.c(j) + ")");
    }

    public final yh5 a(yh5 yh5Var) {
        return yh5Var == null ? this : zh5.a(this, yh5Var.a, yh5Var.b, yh5Var.c, yh5Var.d, yh5Var.e, yh5Var.f, yh5Var.g, yh5Var.h, yh5Var.i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yh5)) {
            return false;
        }
        yh5 yh5Var = (yh5) obj;
        return this.a == yh5Var.a && this.b == yh5Var.b && kd7.a(this.c, yh5Var.c) && oz3.d(this.d, yh5Var.d) && oz3.d(this.e, yh5Var.e) && oz3.d(this.f, yh5Var.f) && this.g == yh5Var.g && this.h == yh5Var.h && oz3.d(this.i, yh5Var.i);
    }

    public final int hashCode() {
        int iX = hi0.x(this.b, Integer.hashCode(this.a) * 31, 31);
        ld7[] ld7VarArr = kd7.b;
        int iC = uq1.c(iX, 31, this.c);
        ec7 ec7Var = this.d;
        int iHashCode = (iC + (ec7Var != null ? ec7Var.hashCode() : 0)) * 31;
        cm5 cm5Var = this.e;
        int iHashCode2 = (iHashCode + (cm5Var != null ? cm5Var.hashCode() : 0)) * 31;
        bd4 bd4Var = this.f;
        int iX2 = hi0.x(this.h, hi0.x(this.g, (iHashCode2 + (bd4Var != null ? bd4Var.hashCode() : 0)) * 31, 31), 31);
        yc7 yc7Var = this.i;
        return iX2 + (yc7Var != null ? yc7Var.hashCode() : 0);
    }

    public final String toString() {
        String strA = z87.a(this.a);
        String strA2 = ja7.a(this.b);
        String strF = kd7.f(this.c);
        String strA3 = vc4.a(this.g);
        String strA4 = qp3.a(this.h);
        StringBuilder sbO = uq1.o("ParagraphStyle(textAlign=", strA, ", textDirection=", strA2, ", lineHeight=");
        sbO.append(strF);
        sbO.append(", textIndent=");
        sbO.append(this.d);
        sbO.append(", platformStyle=");
        sbO.append(this.e);
        sbO.append(", lineHeightStyle=");
        sbO.append(this.f);
        sbO.append(", lineBreak=");
        hi0.w(sbO, strA3, ", hyphens=", strA4, ", textMotion=");
        sbO.append(this.i);
        sbO.append(")");
        return sbO.toString();
    }
}
