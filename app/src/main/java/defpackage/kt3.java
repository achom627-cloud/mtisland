package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class kt3 {
    public static int k;
    public static final fa6 l = new fa6(17);
    public final String a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final zr7 f;
    public final long g;
    public final int h;
    public final boolean i;
    public final int j;

    public kt3(String str, float f, float f2, float f3, float f4, zr7 zr7Var, long j, int i, boolean z) {
        int i2;
        synchronized (l) {
            i2 = k;
            k = i2 + 1;
        }
        this.a = str;
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = f4;
        this.f = zr7Var;
        this.g = j;
        this.h = i;
        this.i = z;
        this.j = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kt3)) {
            return false;
        }
        kt3 kt3Var = (kt3) obj;
        return oz3.d(this.a, kt3Var.a) && ch2.b(this.b, kt3Var.b) && ch2.b(this.c, kt3Var.c) && this.d == kt3Var.d && this.e == kt3Var.e && this.f.equals(kt3Var.f) && ef1.d(this.g, kt3Var.g) && this.h == kt3Var.h && this.i == kt3Var.i;
    }

    public final int hashCode() {
        int iHashCode = (this.f.hashCode() + kq5.d(this.e, kq5.d(this.d, kq5.d(this.c, kq5.d(this.b, this.a.hashCode() * 31, 31), 31), 31), 31)) * 31;
        int i = ef1.k;
        return Boolean.hashCode(this.i) + hi0.x(this.h, uq1.c(iHashCode, 31, this.g), 31);
    }
}
