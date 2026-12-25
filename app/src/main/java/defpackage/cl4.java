package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class cl4 extends nz9 {
    public final c4 b;

    public cl4(c4 c4Var) {
        this.b = c4Var;
    }

    public final void d(Object obj, i36 i36Var) {
        h4 h4Var = this.b.a;
        if (h4Var != null) {
            h4Var.d(obj, i36Var);
        } else {
            ev2.r("Launcher has not been initialized");
        }
    }
}
