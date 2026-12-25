package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class c21 implements e21 {
    public final j21 a;
    public final String b;
    public final int c;
    public final int d;

    public c21(j21 j21Var, String str, int i, int i2) {
        j21Var.getClass();
        str.getClass();
        this.a = j21Var;
        this.b = str;
        this.c = i;
        this.d = i2;
    }

    @Override // defpackage.e21
    public final int a() {
        return this.c;
    }

    @Override // defpackage.e21
    public final int b() {
        return this.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c21)) {
            return false;
        }
        c21 c21Var = (c21) obj;
        return this.a == c21Var.a && oz3.d(this.b, c21Var.b) && this.c == c21Var.c && this.d == c21Var.d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + hi0.x(this.c, kq5.f(this.a.hashCode() * 31, 31, this.b), 31);
    }

    public final String toString() {
        return "QR(gesture=" + this.a + ", qrText=" + this.b + ", widthSize=" + this.c + ", heightSize=" + this.d + ")";
    }
}
