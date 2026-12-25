package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ie0 {
    public Object a;
    public le0 b;
    public j56 c;
    public boolean d;

    /* JADX WARN: Code duplicated, block: B:10:0x001d  */
    public final boolean a(Object obj) {
        boolean z = true;
        this.d = true;
        le0 le0Var = this.b;
        if (le0Var != null) {
            ke0 ke0Var = le0Var.V;
            ke0Var.getClass();
            if (obj == null) {
                obj = c1.a0;
            }
            if (c1.Z.b(ke0Var, null, obj)) {
                c1.d(ke0Var);
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        if (z) {
            this.a = null;
            this.b = null;
            this.c = null;
        }
        return z;
    }

    public final void b() {
        this.d = true;
        le0 le0Var = this.b;
        if (le0Var == null || !le0Var.V.cancel(true)) {
            return;
        }
        this.a = null;
        this.b = null;
        this.c = null;
    }

    public final boolean c(Throwable th) {
        this.d = true;
        le0 le0Var = this.b;
        boolean z = le0Var != null && le0Var.V.j(th);
        if (z) {
            this.a = null;
            this.b = null;
            this.c = null;
        }
        return z;
    }

    public final void finalize() {
        j56 j56Var;
        le0 le0Var = this.b;
        if (le0Var != null && !le0Var.V.isDone()) {
            le0Var.c(new w0("The completer object was garbage collected - this future would otherwise never complete. The tag was: " + this.a, 1));
        }
        if (this.d || (j56Var = this.c) == null) {
            return;
        }
        j56Var.k(null);
    }
}
