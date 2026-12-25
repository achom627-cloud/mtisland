package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class be1 {
    public final float a;
    public final float b;

    public be1(float f, float f2) {
        this.a = f;
        this.b = f2;
    }

    public final boolean a(Float f, Float f2) {
        return f.floatValue() <= f2.floatValue();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof be1)) {
            return false;
        }
        float f = this.a;
        float f2 = this.b;
        if (f > f2) {
            be1 be1Var = (be1) obj;
            if (be1Var.a > be1Var.b) {
                return true;
            }
        }
        be1 be1Var2 = (be1) obj;
        return f == be1Var2.a && f2 == be1Var2.b;
    }

    public final int hashCode() {
        float f = this.a;
        float f2 = this.b;
        if (f > f2) {
            return -1;
        }
        return Float.hashCode(f2) + (Float.hashCode(f) * 31);
    }

    public final String toString() {
        return this.a + ".." + this.b;
    }
}
