package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ij5 extends zj5 {
    public final float c;
    public final float d;
    public final float e;
    public final float f;
    public final float g;
    public final float h;

    public ij5(float f, float f2, float f3, float f4, float f5, float f6) {
        super(2);
        this.c = f;
        this.d = f2;
        this.e = f3;
        this.f = f4;
        this.g = f5;
        this.h = f6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ij5)) {
            return false;
        }
        ij5 ij5Var = (ij5) obj;
        return Float.compare(this.c, ij5Var.c) == 0 && Float.compare(this.d, ij5Var.d) == 0 && Float.compare(this.e, ij5Var.e) == 0 && Float.compare(this.f, ij5Var.f) == 0 && Float.compare(this.g, ij5Var.g) == 0 && Float.compare(this.h, ij5Var.h) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.h) + kq5.d(this.g, kq5.d(this.f, kq5.d(this.e, kq5.d(this.d, Float.hashCode(this.c) * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbP = hi0.p("CurveTo(x1=", this.c, ", y1=", this.d, ", x2=");
        hi0.v(sbP, this.e, ", y2=", this.f, ", x3=");
        sbP.append(this.g);
        sbP.append(", y3=");
        sbP.append(this.h);
        sbP.append(")");
        return sbP.toString();
    }
}
