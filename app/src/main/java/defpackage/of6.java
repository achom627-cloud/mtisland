package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class of6 {
    public static final of6 e = new of6(mf6.V, 0.0f, ps2.X, new nf6(1, 0, null));
    public final mf6 a;
    public final float b;
    public final x83 c;
    public final z83 d;

    public of6(mf6 mf6Var, float f, x83 x83Var, z83 z83Var) {
        this.a = mf6Var;
        this.b = f;
        this.c = x83Var;
        this.d = z83Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof of6)) {
            return false;
        }
        of6 of6Var = (of6) obj;
        return this.a == of6Var.a && Float.compare(this.b, of6Var.b) == 0 && this.c.equals(of6Var.c) && this.d.equals(of6Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + kq5.d(this.b, this.a.hashCode() * 31, 31)) * 31);
    }

    public final String toString() {
        return "ScrollInfo(direction=" + this.a + ", speedMultiplier=" + this.b + ", maxScrollDistanceProvider=" + this.c + ", onScroll=" + this.d + ')';
    }
}
