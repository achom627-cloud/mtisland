package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class hs3 implements az2 {
    public final lr3 a;
    public final boolean b;
    public final nv1 c;

    public hs3(lr3 lr3Var, boolean z, nv1 nv1Var) {
        this.a = lr3Var;
        this.b = z;
        this.c = nv1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hs3)) {
            return false;
        }
        hs3 hs3Var = (hs3) obj;
        return this.a.equals(hs3Var.a) && this.b == hs3Var.b && this.c == hs3Var.c;
    }

    public final int hashCode() {
        return this.c.hashCode() + kq5.g(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return "ImageFetchResult(image=" + this.a + ", isSampled=" + this.b + ", dataSource=" + this.c + ")";
    }
}
