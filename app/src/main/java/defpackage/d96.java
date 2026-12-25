package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class d96 {
    public float a = 0.0f;
    public boolean b = true;
    public j79 c = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d96)) {
            return false;
        }
        d96 d96Var = (d96) obj;
        return Float.compare(this.a, d96Var.a) == 0 && this.b == d96Var.b && oz3.d(this.c, d96Var.c);
    }

    public final int hashCode() {
        int iG = kq5.g(Float.hashCode(this.a) * 31, 31, this.b);
        j79 j79Var = this.c;
        return (iG + (j79Var == null ? 0 : j79Var.hashCode())) * 31;
    }

    public final String toString() {
        return "RowColumnParentData(weight=" + this.a + ", fill=" + this.b + ", crossAxisAlignment=" + this.c + ", flowLayoutData=null)";
    }
}
