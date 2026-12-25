package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class u76 {
    public final boolean a;
    public final float b;
    public final dg1 c;
    public final t76 d;
    public final p76 e;
    public final r76 f;
    public final n76 g;

    public u76(boolean z, float f, ub2 ub2Var, t76 t76Var, p76 p76Var, r76 r76Var, n76 n76Var) {
        this.a = z;
        this.b = f;
        this.c = ub2Var;
        this.d = t76Var;
        this.e = p76Var;
        this.f = r76Var;
        this.g = n76Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u76)) {
            return false;
        }
        u76 u76Var = (u76) obj;
        return this.a == u76Var.a && ch2.b(this.b, u76Var.b) && oz3.d(this.c, u76Var.c) && this.d.equals(u76Var.d) && this.e.equals(u76Var.e) && this.f.equals(u76Var.f) && this.g.equals(u76Var.g);
    }

    public final int hashCode() {
        return this.g.hashCode() + ((this.f.hashCode() + ((this.e.hashCode() + ((this.d.hashCode() + ((this.c.hashCode() + kq5.d(this.b, Boolean.hashCode(this.a) * 31, 31)) * 31)) * 31)) * 31)) * 31);
    }
}
