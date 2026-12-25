package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class sh1 implements lu4 {
    public final lu4 b;
    public final lu4 c;

    public sh1(lu4 lu4Var, lu4 lu4Var2) {
        this.b = lu4Var;
        this.c = lu4Var2;
    }

    @Override // defpackage.lu4
    public final Object a(n93 n93Var, Object obj) {
        return this.c.a(n93Var, this.b.a(n93Var, obj));
    }

    @Override // defpackage.lu4
    public final boolean b(z83 z83Var) {
        return this.b.b(z83Var) && this.c.b(z83Var);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof sh1)) {
            return false;
        }
        sh1 sh1Var = (sh1) obj;
        return this.b.equals(sh1Var.b) && oz3.d(this.c, sh1Var.c);
    }

    public final int hashCode() {
        return (this.c.hashCode() * 31) + this.b.hashCode();
    }

    public final String toString() {
        StringBuilder sb = (StringBuilder) a(new z4(27), new StringBuilder("["));
        sb.append("]");
        return sb.toString();
    }
}
