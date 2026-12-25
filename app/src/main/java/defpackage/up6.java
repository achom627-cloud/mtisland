package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class up6 {
    public final s86 a;
    public final s86 b;
    public final s86 c;

    public up6() {
        s86 s86VarB = t86.b(4.0f);
        s86 s86VarB2 = t86.b(4.0f);
        s86 s86VarB3 = t86.b(0.0f);
        this.a = s86VarB;
        this.b = s86VarB2;
        this.c = s86VarB3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof up6)) {
            return false;
        }
        up6 up6Var = (up6) obj;
        return oz3.d(this.a, up6Var.a) && oz3.d(this.b, up6Var.b) && oz3.d(this.c, up6Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "Shapes(small=" + this.a + ", medium=" + this.b + ", large=" + this.c + ")";
    }
}
