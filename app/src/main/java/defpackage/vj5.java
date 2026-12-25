package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class vj5 extends zj5 {
    public final float c;
    public final float d;
    public final float e;
    public final float f;

    public vj5(float f, float f2, float f3, float f4) {
        super(2);
        this.c = f;
        this.d = f2;
        this.e = f3;
        this.f = f4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vj5)) {
            return false;
        }
        vj5 vj5Var = (vj5) obj;
        return Float.compare(this.c, vj5Var.c) == 0 && Float.compare(this.d, vj5Var.d) == 0 && Float.compare(this.e, vj5Var.e) == 0 && Float.compare(this.f, vj5Var.f) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f) + kq5.d(this.e, kq5.d(this.d, Float.hashCode(this.c) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sbP = hi0.p("RelativeReflectiveCurveTo(dx1=", this.c, ", dy1=", this.d, ", dx2=");
        sbP.append(this.e);
        sbP.append(", dy2=");
        sbP.append(this.f);
        sbP.append(")");
        return sbP.toString();
    }
}
