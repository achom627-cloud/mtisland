package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class hn4 {
    public final fg1 a;
    public final ck7 b;
    public final tp6 c;
    public final gv4 d;

    public hn4(fg1 fg1Var, ck7 ck7Var, tp6 tp6Var, gv4 gv4Var) {
        this.a = fg1Var;
        this.b = ck7Var;
        this.c = tp6Var;
        this.d = gv4Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || hn4.class != obj.getClass()) {
            return false;
        }
        hn4 hn4Var = (hn4) obj;
        return oz3.d(this.a, hn4Var.a) && this.b.equals(hn4Var.b) && oz3.d(this.c, hn4Var.c) && oz3.d(this.d, hn4Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "Values(colorScheme=" + this.a + ", typography=" + this.b + ", shapes=" + this.c + ", motionScheme=" + this.d + ")";
    }
}
