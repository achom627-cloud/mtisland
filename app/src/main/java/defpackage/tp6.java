package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class tp6 {
    public final s86 a;
    public final s86 b;
    public final s86 c;
    public final s86 d;
    public final s86 e;
    public final s86 f;
    public final s86 g;
    public final s86 h;

    public tp6() {
        s86 s86Var = xo6.a;
        s86 s86Var2 = xo6.b;
        s86 s86Var3 = xo6.c;
        s86 s86Var4 = xo6.d;
        s86 s86Var5 = xo6.f;
        s86 s86Var6 = xo6.e;
        s86 s86Var7 = xo6.g;
        s86 s86Var8 = xo6.h;
        this.a = s86Var;
        this.b = s86Var2;
        this.c = s86Var3;
        this.d = s86Var4;
        this.e = s86Var5;
        this.f = s86Var6;
        this.g = s86Var7;
        this.h = s86Var8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tp6)) {
            return false;
        }
        tp6 tp6Var = (tp6) obj;
        return oz3.d(this.a, tp6Var.a) && oz3.d(this.b, tp6Var.b) && oz3.d(this.c, tp6Var.c) && oz3.d(this.d, tp6Var.d) && oz3.d(this.e, tp6Var.e) && oz3.d(this.f, tp6Var.f) && oz3.d(this.g, tp6Var.g) && oz3.d(this.h, tp6Var.h);
    }

    public final int hashCode() {
        return this.h.hashCode() + ((this.g.hashCode() + ((this.f.hashCode() + ((this.e.hashCode() + ((this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "Shapes(extraSmall=" + this.a + ", small=" + this.b + ", medium=" + this.c + ", large=" + this.d + ", largeIncreased=" + this.f + ", extraLarge=" + this.e + ", extralargeIncreased=" + this.g + ", extraExtraLarge=" + this.h + ")";
    }
}
