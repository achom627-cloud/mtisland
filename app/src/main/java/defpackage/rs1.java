package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class rs1 {
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final float f;
    public final float g;
    public final boolean h;
    public final m74 i;

    public rs1(float f, float f2, float f3, float f4, float f5, float f6, float f7, boolean z) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        this.e = f5;
        this.f = f6;
        this.g = f7;
        this.h = z;
        this.i = u8a.d(ya4.V, new qs1(this, 0));
    }

    public final zf a() {
        return (zf) this.i.getValue();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rs1)) {
            return false;
        }
        rs1 rs1Var = (rs1) obj;
        return Float.compare(this.a, rs1Var.a) == 0 && Float.compare(this.b, rs1Var.b) == 0 && Float.compare(this.c, rs1Var.c) == 0 && Float.compare(this.d, rs1Var.d) == 0 && Float.compare(this.e, rs1Var.e) == 0 && Float.compare(this.f, rs1Var.f) == 0 && Float.compare(this.g, rs1Var.g) == 0 && this.h == rs1Var.h;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.h) + kq5.d(this.g, kq5.d(this.f, kq5.d(this.e, kq5.d(this.d, kq5.d(this.c, kq5.d(this.b, Float.hashCode(this.a) * 31, 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbP = hi0.p("CurrentShapeParams(x=", this.a, ", y=", this.b, ", width=");
        hi0.v(sbP, this.c, ", height=", this.d, ", radius=");
        hi0.v(sbP, this.e, ", radiusSmooth=", this.f, ", elevation=");
        sbP.append(this.g);
        sbP.append(", simpleCorners=");
        sbP.append(this.h);
        sbP.append(")");
        return sbP.toString();
    }

    public /* synthetic */ rs1(float f, float f2, float f3, float f4, float f5, float f6, boolean z, int i) {
        this(f, f2, f3, f4, f5, (i & 32) != 0 ? 0.0f : f6, 0.0f, (i & 128) != 0 ? true : z);
    }
}
