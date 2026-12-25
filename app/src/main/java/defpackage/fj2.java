package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class fj2 implements x83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ v94 V;

    public /* synthetic */ fj2(v94 v94Var, int i) {
        this.U = i;
        this.V = v94Var;
    }

    @Override // defpackage.x83
    public final Object c() {
        int i = this.U;
        v94 v94Var = this.V;
        switch (i) {
            case 0:
                return Boolean.valueOf(v94Var.j.b());
            case 1:
                return Integer.valueOf(((int) (v94Var.j().i() & 4294967295L)) - v94Var.j().q);
            case 2:
                int size = v94Var.j().o - v94Var.j().l.size();
                return Float.valueOf(xu9.b(v94Var.h() / (size >= 1 ? size : 1), 0.0f, 1.0f));
            case 3:
                return Boolean.valueOf(v94Var.j().o == 0);
            case 4:
                return Integer.valueOf(v94Var.j().o);
            case 5:
                return Integer.valueOf(((o94) v94Var.f.getValue()).k);
            case 6:
                return new ch5(Integer.valueOf(v94Var.h()), Integer.valueOf(v94Var.i()));
            default:
                return new ij7(Integer.valueOf(v94Var.h()), Integer.valueOf(v94Var.i()), Boolean.valueOf(v94Var.j.b()));
        }
    }
}
