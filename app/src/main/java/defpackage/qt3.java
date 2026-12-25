package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class qt3 {
    public static final qt3 g = new qt3(false, 0, true, 1, 1, kf4.W);
    public final boolean a;
    public final int b;
    public final boolean c;
    public final int d;
    public final int e;
    public final kf4 f;

    public qt3(boolean z, int i, boolean z2, int i2, int i3, kf4 kf4Var) {
        this.a = z;
        this.b = i;
        this.c = z2;
        this.d = i2;
        this.e = i3;
        this.f = kf4Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qt3)) {
            return false;
        }
        qt3 qt3Var = (qt3) obj;
        return this.a == qt3Var.a && this.b == qt3Var.b && this.c == qt3Var.c && this.d == qt3Var.d && this.e == qt3Var.e && oz3.d(this.f, qt3Var.f);
    }

    public final int hashCode() {
        return this.f.U.hashCode() + hi0.x(this.e, hi0.x(this.d, kq5.g(hi0.x(this.b, Boolean.hashCode(this.a) * 31, 31), 31, this.c), 31), 961);
    }

    public final String toString() {
        return "ImeOptions(singleLine=" + this.a + ", capitalization=" + i44.a(this.b) + ", autoCorrect=" + this.c + ", keyboardType=" + k44.a(this.d) + ", imeAction=" + pt3.a(this.e) + ", platformImeOptions=null, hintLocales=" + this.f + ")";
    }
}
