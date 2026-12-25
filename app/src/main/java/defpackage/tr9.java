package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class tr9 {
    public Object a;
    public xz9 b;
    public v3a c;
    public boolean d;

    public final void a(Object obj) {
        this.d = true;
        xz9 xz9Var = this.b;
        if (xz9Var != null) {
            tx9 tx9Var = xz9Var.V;
            tx9Var.getClass();
            if (obj == null) {
                obj = np9.a0;
            }
            if (np9.Z.s(tx9Var, null, obj)) {
                np9.d(tx9Var);
                this.a = null;
                this.b = null;
                this.c = null;
            }
        }
    }

    public final void finalize() {
        v3a v3aVar;
        xz9 xz9Var = this.b;
        if (xz9Var != null) {
            tx9 tx9Var = xz9Var.V;
            if (!tx9Var.isDone()) {
                if (np9.Z.s(tx9Var, null, new y09(new w0("The completer object was garbage collected - this future would otherwise never complete. The tag was: ".concat(String.valueOf(this.a)), 4)))) {
                    np9.d(tx9Var);
                }
            }
        }
        if (this.d || (v3aVar = this.c) == null) {
            return;
        }
        v3aVar.i(null);
    }
}
