package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class wf5 {
    public final float a;
    public final float b;
    public final float c;
    public final float d;

    public wf5(float f, float f2, float f3, float f4) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        if (!((f >= 0.0f) & (f2 >= 0.0f) & (f3 >= 0.0f)) || !(f4 >= 0.0f)) {
            tv3.a("Padding must be non-negative");
        }
    }

    public final float a() {
        return this.d;
    }

    public final float b(d64 d64Var) {
        return d64Var == d64.U ? this.a : this.c;
    }

    public final float c(d64 d64Var) {
        return d64Var == d64.U ? this.c : this.a;
    }

    public final float d() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof wf5)) {
            return false;
        }
        wf5 wf5Var = (wf5) obj;
        return ch2.b(this.a, wf5Var.a) && ch2.b(this.b, wf5Var.b) && ch2.b(this.c, wf5Var.c) && ch2.b(this.d, wf5Var.d);
    }

    public final int hashCode() {
        return Float.hashCode(this.d) + kq5.d(this.c, kq5.d(this.b, Float.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        String strC = ch2.c(this.a);
        String strC2 = ch2.c(this.b);
        return hi0.m(uq1.o("PaddingValues(start=", strC, ", top=", strC2, ", end="), ch2.c(this.c), ", bottom=", ch2.c(this.d), ")");
    }
}
