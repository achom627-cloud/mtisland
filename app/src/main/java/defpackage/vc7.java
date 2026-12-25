package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class vc7 {
    public final px6 a;
    public final px6 b;
    public final px6 c;
    public final px6 d;

    public vc7(px6 px6Var, px6 px6Var2, px6 px6Var3, px6 px6Var4) {
        this.a = px6Var;
        this.b = px6Var2;
        this.c = px6Var3;
        this.d = px6Var4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof vc7)) {
            return false;
        }
        vc7 vc7Var = (vc7) obj;
        return oz3.d(this.a, vc7Var.a) && oz3.d(this.b, vc7Var.b) && oz3.d(this.c, vc7Var.c) && oz3.d(this.d, vc7Var.d);
    }

    public final int hashCode() {
        px6 px6Var = this.a;
        int iHashCode = (px6Var != null ? px6Var.hashCode() : 0) * 31;
        px6 px6Var2 = this.b;
        int iHashCode2 = (iHashCode + (px6Var2 != null ? px6Var2.hashCode() : 0)) * 31;
        px6 px6Var3 = this.c;
        int iHashCode3 = (iHashCode2 + (px6Var3 != null ? px6Var3.hashCode() : 0)) * 31;
        px6 px6Var4 = this.d;
        return iHashCode3 + (px6Var4 != null ? px6Var4.hashCode() : 0);
    }
}
