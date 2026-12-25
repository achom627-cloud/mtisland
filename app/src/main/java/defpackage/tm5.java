package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class tm5 {
    public final boolean a;
    public final x83 b;
    public final x83 c;
    public final x83 d;
    public final x83 e;
    public final an5 f;
    public final an5 g;
    public final boolean h;
    public final boolean i;

    public tm5(boolean z, x83 x83Var, x83 x83Var2, x83 x83Var3, x83 x83Var4, an5 an5Var, an5 an5Var2, boolean z2, boolean z3) {
        this.a = z;
        this.b = x83Var;
        this.c = x83Var2;
        this.d = x83Var3;
        this.e = x83Var4;
        this.f = an5Var;
        this.g = an5Var2;
        this.h = z2;
        this.i = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tm5)) {
            return false;
        }
        tm5 tm5Var = (tm5) obj;
        return this.a == tm5Var.a && oz3.d(this.b, tm5Var.b) && oz3.d(this.c, tm5Var.c) && oz3.d(this.d, tm5Var.d) && oz3.d(this.e, tm5Var.e) && oz3.d(this.f, tm5Var.f) && oz3.d(this.g, tm5Var.g) && this.h == tm5Var.h && this.i == tm5Var.i;
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.a) * 31;
        x83 x83Var = this.b;
        int iHashCode2 = (iHashCode + (x83Var == null ? 0 : x83Var.hashCode())) * 31;
        x83 x83Var2 = this.c;
        int iHashCode3 = (iHashCode2 + (x83Var2 == null ? 0 : x83Var2.hashCode())) * 31;
        x83 x83Var3 = this.d;
        int iHashCode4 = (iHashCode3 + (x83Var3 == null ? 0 : x83Var3.hashCode())) * 31;
        x83 x83Var4 = this.e;
        int iHashCode5 = (iHashCode4 + (x83Var4 == null ? 0 : x83Var4.hashCode())) * 31;
        an5 an5Var = this.f;
        int iHashCode6 = (iHashCode5 + (an5Var == null ? 0 : an5Var.hashCode())) * 31;
        an5 an5Var2 = this.g;
        return Boolean.hashCode(this.i) + kq5.g((iHashCode6 + (an5Var2 != null ? an5Var2.hashCode() : 0)) * 31, 31, this.h);
    }

    public final String toString() {
        return "PlayerActions(isPodcast=" + this.a + ", open=" + this.b + ", playPause=" + this.c + ", next=" + this.d + ", previous=" + this.e + ", buttonOne=" + this.f + ", buttonTwo=" + this.g + ", isPrevAvailable=" + this.h + ", isNextAvailable=" + this.i + ")";
    }
}
