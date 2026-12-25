package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class j94 extends d9a {
    public final cf a = new cf(7);

    public j94(z83 z83Var) {
        z83Var.n(this);
    }

    public static void g(j94 j94Var, Object obj, o93 o93Var, int i) {
        if ((i & 1) != 0) {
            obj = null;
        }
        j94Var.a.a(1, new i94(obj != null ? new h84(2, obj) : null, new an3(24), new ij1(-857469575, true, new xf(5, o93Var))));
    }

    @Override // defpackage.d9a
    public final cf e() {
        return this.a;
    }

    public final void h(int i, z83 z83Var, z83 z83Var2, ij1 ij1Var) {
        this.a.a(i, new i94(z83Var, z83Var2, ij1Var));
    }
}
