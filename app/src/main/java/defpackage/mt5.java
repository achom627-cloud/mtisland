package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class mt5 {
    public final float a;
    public final float b;
    public final nt5 c;
    public final nt5 d;
    public final ot5 e;
    public final float f;
    public final float g;
    public final float h;

    public mt5(float f, float f2, nt5 nt5Var, nt5 nt5Var2, ot5 ot5Var, float f3, float f4, float f5) {
        this.a = f;
        this.b = f2;
        this.c = nt5Var;
        this.d = nt5Var2;
        this.e = ot5Var;
        this.f = f3;
        this.g = f4;
        this.h = f5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mt5)) {
            return false;
        }
        mt5 mt5Var = (mt5) obj;
        return ch2.b(this.a, mt5Var.a) && ch2.b(this.b, mt5Var.b) && this.c.equals(mt5Var.c) && this.d.equals(mt5Var.d) && oz3.d(this.e, mt5Var.e) && ch2.b(this.f, mt5Var.f) && ch2.b(this.g, mt5Var.g) && ch2.b(this.h, mt5Var.h);
    }

    public final int hashCode() {
        int iHashCode = (this.d.hashCode() + ((this.c.hashCode() + kq5.d(this.b, Float.hashCode(this.a) * 31, 31)) * 31)) * 31;
        ot5 ot5Var = this.e;
        return Float.hashCode(this.h) + kq5.d(this.g, kq5.d(this.f, (iHashCode + (ot5Var == null ? 0 : ot5Var.hashCode())) * 31, 31), 31);
    }

    public final String toString() {
        String strC = ch2.c(this.a);
        String strC2 = ch2.c(this.b);
        String strC3 = ch2.c(this.f);
        String strC4 = ch2.c(this.g);
        String strC5 = ch2.c(this.h);
        StringBuilder sbO = uq1.o("PreviewMiniGeometry(totalW=", strC, ", totalH=", strC2, ", left=");
        sbO.append(this.c);
        sbO.append(", right=");
        sbO.append(this.d);
        sbO.append(", camera=");
        sbO.append(this.e);
        sbO.append(", textSize=");
        sbO.append(strC3);
        sbO.append(", textPadding=");
        return hi0.m(sbO, strC4, ", textBackgroundInset=", strC5, ")");
    }
}
