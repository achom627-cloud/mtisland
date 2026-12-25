package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class na5 implements x83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ oa5 V;

    public /* synthetic */ na5(oa5 oa5Var, int i) {
        this.U = i;
        this.V = oa5Var;
    }

    @Override // defpackage.x83
    public final Object c() {
        int i = this.U;
        oa5 oa5Var = this.V;
        switch (i) {
            case 0:
                synchronized (oa5.g) {
                    oa5.f.remove(((aj5) oa5Var.e.getValue()).U.s());
                }
                return mm7.a;
            default:
                up0 up0Var = oa5Var.d;
                aj5 aj5Var = (aj5) up0Var.c();
                if (c.a(aj5Var) != -1) {
                    return sv4.l(aj5Var.U.s(), true);
                }
                e83.m("OkioStorage requires absolute paths, but did not get an absolute path from producePath = ", up0Var, ", instead got ", aj5Var);
                return null;
        }
    }
}
