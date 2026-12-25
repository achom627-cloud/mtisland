package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class gt6 {
    public static final gt6 c;
    public final he2 a;
    public final he2 b;

    static {
        ge2 ge2Var = ge2.a;
        c = new gt6(ge2Var, ge2Var);
    }

    public gt6(he2 he2Var, he2 he2Var2) {
        this.a = he2Var;
        this.b = he2Var2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gt6)) {
            return false;
        }
        gt6 gt6Var = (gt6) obj;
        return this.a.equals(gt6Var.a) && this.b.equals(gt6Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Size(width=" + this.a + ", height=" + this.b + ")";
    }
}
