package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class o81 {
    public final o9 a;
    public final z83 b;
    public final d03 c;
    public final boolean d;

    public o81(o9 o9Var, z83 z83Var, d03 d03Var, boolean z) {
        this.a = o9Var;
        this.b = z83Var;
        this.c = d03Var;
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o81)) {
            return false;
        }
        o81 o81Var = (o81) obj;
        return oz3.d(this.a, o81Var.a) && oz3.d(this.b, o81Var.b) && oz3.d(this.c, o81Var.c) && this.d == o81Var.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "ChangeSize(alignment=" + this.a + ", size=" + this.b + ", animationSpec=" + this.c + ", clip=" + this.d + ")";
    }
}
