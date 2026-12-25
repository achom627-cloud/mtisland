package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class jd4 extends ld4 {
    public final String a;
    public final vc7 b;

    public jd4(String str, vc7 vc7Var) {
        this.a = str;
        this.b = vc7Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jd4)) {
            return false;
        }
        jd4 jd4Var = (jd4) obj;
        return this.a.equals(jd4Var.a) && oz3.d(this.b, jd4Var.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        vc7 vc7Var = this.b;
        return (iHashCode + (vc7Var != null ? vc7Var.hashCode() : 0)) * 31;
    }

    public final String toString() {
        return kq5.o("LinkAnnotation.Clickable(tag=", this.a, ")");
    }
}
