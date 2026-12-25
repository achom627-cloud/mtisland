package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ot5 {
    public final float a;
    public final float b;
    public final float c;
    public final float d;

    public ot5(float f, float f2, float f3, float f4) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ot5)) {
            return false;
        }
        ot5 ot5Var = (ot5) obj;
        return ch2.b(this.a, ot5Var.a) && ch2.b(this.b, ot5Var.b) && ch2.b(this.c, ot5Var.c) && ch2.b(this.d, ot5Var.d);
    }

    public final int hashCode() {
        return Float.hashCode(this.d) + kq5.d(this.c, kq5.d(this.b, Float.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        String strC = ch2.c(this.a);
        String strC2 = ch2.c(this.b);
        return hi0.m(uq1.o("PreviewMiniRect(x=", strC, ", y=", strC2, ", w="), ch2.c(this.c), ", h=", ch2.c(this.d), ")");
    }
}
