package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ig1 {
    public final String a;
    public final long b;
    public final int c;

    public ig1(String str, long j, int i) {
        this.a = str;
        this.b = j;
        this.c = i;
        if (str.length() == 0) {
            ev2.o("The name of a color space cannot be null and must contain at least 1 character");
            throw null;
        }
        if (i < -1 || i > 63) {
            ev2.o("The id must be between -1 and 63");
            throw null;
        }
    }

    public abstract float a(int i);

    public abstract float b(int i);

    public boolean c() {
        return false;
    }

    public abstract long d(float f, float f2, float f3);

    public abstract float e(float f, float f2, float f3);

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ig1 ig1Var = (ig1) obj;
        if (this.c == ig1Var.c && this.a.equals(ig1Var.a)) {
            return b19.a(this.b, ig1Var.b);
        }
        return false;
    }

    public abstract long f(float f, float f2, float f3, float f4, ig1 ig1Var);

    public int hashCode() {
        return uq1.c(this.a.hashCode() * 31, 31, this.b) + this.c;
    }

    public final String toString() {
        return this.a + " (id=" + this.c + ", model=" + b19.c(this.b) + ")";
    }
}
