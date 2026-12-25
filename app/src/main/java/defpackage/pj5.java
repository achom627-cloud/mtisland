package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class pj5 extends zj5 {
    public final float c;
    public final float d;
    public final float e;
    public final boolean f;
    public final boolean g;
    public final float h;
    public final float i;

    public pj5(float f, float f2, float f3, boolean z, boolean z2, float f4, float f5) {
        super(3);
        this.c = f;
        this.d = f2;
        this.e = f3;
        this.f = z;
        this.g = z2;
        this.h = f4;
        this.i = f5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pj5)) {
            return false;
        }
        pj5 pj5Var = (pj5) obj;
        return Float.compare(this.c, pj5Var.c) == 0 && Float.compare(this.d, pj5Var.d) == 0 && Float.compare(this.e, pj5Var.e) == 0 && this.f == pj5Var.f && this.g == pj5Var.g && Float.compare(this.h, pj5Var.h) == 0 && Float.compare(this.i, pj5Var.i) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.i) + kq5.d(this.h, kq5.g(kq5.g(kq5.d(this.e, kq5.d(this.d, Float.hashCode(this.c) * 31, 31), 31), 31, this.f), 31, this.g), 31);
    }

    public final String toString() {
        StringBuilder sbP = hi0.p("RelativeArcTo(horizontalEllipseRadius=", this.c, ", verticalEllipseRadius=", this.d, ", theta=");
        sbP.append(this.e);
        sbP.append(", isMoreThanHalf=");
        sbP.append(this.f);
        sbP.append(", isPositiveArc=");
        sbP.append(this.g);
        sbP.append(", arcStartDx=");
        sbP.append(this.h);
        sbP.append(", arcStartDy=");
        sbP.append(this.i);
        sbP.append(")");
        return sbP.toString();
    }
}
