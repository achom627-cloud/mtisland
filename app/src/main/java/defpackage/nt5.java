package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class nt5 {
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final boolean e;
    public final o9 f;
    public final float g;
    public final float h;

    public nt5(float f, float f2, float f3, float f4, boolean z, o9 o9Var, float f5, float f6) {
        o9Var.getClass();
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        this.e = z;
        this.f = o9Var;
        this.g = f5;
        this.h = f6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nt5)) {
            return false;
        }
        nt5 nt5Var = (nt5) obj;
        return ch2.b(this.a, nt5Var.a) && ch2.b(this.b, nt5Var.b) && ch2.b(this.c, nt5Var.c) && ch2.b(this.d, nt5Var.d) && this.e == nt5Var.e && oz3.d(this.f, nt5Var.f) && ch2.b(this.g, nt5Var.g) && ch2.b(this.h, nt5Var.h);
    }

    public final int hashCode() {
        return Float.hashCode(this.h) + kq5.d(this.g, (this.f.hashCode() + kq5.g(kq5.d(this.d, kq5.d(this.c, kq5.d(this.b, Float.hashCode(this.a) * 31, 31), 31), 31), 31, this.e)) * 31, 31);
    }

    public final String toString() {
        String strC = ch2.c(this.a);
        String strC2 = ch2.c(this.b);
        String strC3 = ch2.c(this.c);
        String strC4 = ch2.c(this.d);
        String strC5 = ch2.c(this.g);
        String strC6 = ch2.c(this.h);
        StringBuilder sbO = uq1.o("PreviewMiniPart(x=", strC, ", y=", strC2, ", w=");
        hi0.w(sbO, strC3, ", h=", strC4, ", isText=");
        sbO.append(this.e);
        sbO.append(", alignment=");
        sbO.append(this.f);
        sbO.append(", inset=");
        return hi0.m(sbO, strC5, ", iconSize=", strC6, ")");
    }
}
