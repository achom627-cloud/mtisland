package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class fd7 {
    public final String a;
    public String b;
    public boolean c = false;
    public xh5 d = null;

    public fd7(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fd7)) {
            return false;
        }
        fd7 fd7Var = (fd7) obj;
        return oz3.d(this.a, fd7Var.a) && oz3.d(this.b, fd7Var.b) && this.c == fd7Var.c && oz3.d(this.d, fd7Var.d);
    }

    public final int hashCode() {
        int iG = kq5.g(kq5.f(this.a.hashCode() * 31, 31, this.b), 31, this.c);
        xh5 xh5Var = this.d;
        return iG + (xh5Var == null ? 0 : xh5Var.hashCode());
    }

    public final String toString() {
        return "TextSubstitution(layoutCache=" + this.d + ", isShowingSubstitution=" + this.c + ")";
    }
}
