package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class l13 {
    public final float a;
    public final float b;
    public final float c;
    public final float d;

    public l13(float f, float f2, float f3, float f4) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof l13)) {
            return false;
        }
        l13 l13Var = (l13) obj;
        if (ch2.b(this.a, l13Var.a) && ch2.b(this.b, l13Var.b) && ch2.b(this.c, l13Var.c)) {
            return ch2.b(this.d, l13Var.d);
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.d) + kq5.d(this.c, kq5.d(this.b, Float.hashCode(this.a) * 31, 31), 31);
    }
}
