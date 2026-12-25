package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class qj5 extends zj5 {
    public final float c;
    public final float d;
    public final float e;
    public final float f;
    public final float g;
    public final float h;

    public qj5(float f, float f2, float f3, float f4, float f5, float f6) {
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
        if (!(obj instanceof qj5)) {
            return false;
        }
        qj5 qj5Var = (qj5) obj;
        return Float.compare(this.c, qj5Var.c) == 0 && Float.compare(this.d, qj5Var.d) == 0 && Float.compare(this.e, qj5Var.e) == 0 && Float.compare(this.f, qj5Var.f) == 0 && Float.compare(this.g, qj5Var.g) == 0 && Float.compare(this.h, qj5Var.h) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.h) + kq5.d(this.g, kq5.d(this.f, kq5.d(this.e, kq5.d(this.d, Float.hashCode(this.c) * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbP = hi0.p("RelativeCurveTo(dx1=", this.c, ", dy1=", this.d, ", dx2=");
        hi0.v(sbP, this.e, ", dy2=", this.f, ", dx3=");
        sbP.append(this.g);
        sbP.append(", dy3=");
        sbP.append(this.h);
        sbP.append(")");
        return sbP.toString();
    }
}
