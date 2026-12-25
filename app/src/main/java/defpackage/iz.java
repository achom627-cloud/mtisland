package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class iz {
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final float f;

    public iz(float f, float f2, float f3, float f4, float f5, float f6) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        this.e = f5;
        this.f = f6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof iz)) {
            return false;
        }
        iz izVar = (iz) obj;
        return Float.compare(this.a, izVar.a) == 0 && Float.compare(this.b, izVar.b) == 0 && Float.compare(this.c, izVar.c) == 0 && Float.compare(this.d, izVar.d) == 0 && Float.compare(this.e, izVar.e) == 0 && Float.compare(this.f, izVar.f) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f) + kq5.d(this.e, kq5.d(this.d, kq5.d(this.c, kq5.d(this.b, Float.hashCode(this.a) * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbP = hi0.p("BarParams(phase1=", this.a, ", phase2=", this.b, ", f1=");
        hi0.v(sbP, this.c, ", f2=", this.d, ", ampBias=");
        sbP.append(this.e);
        sbP.append(", centerBoost=");
        sbP.append(this.f);
        sbP.append(")");
        return sbP.toString();
    }
}
