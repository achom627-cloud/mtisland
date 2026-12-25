package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class o53 implements m53 {
    public final qe a;
    public final re b;
    public final e26 c;
    public final s53 d;
    public final o83 e;
    public final ip1 f;

    public o53(qe qeVar, re reVar) {
        e26 e26Var = p53.a;
        s53 s53Var = new s53(p53.b);
        o83 o83Var = new o83(17);
        this.a = qeVar;
        this.b = reVar;
        this.c = e26Var;
        this.d = s53Var;
        this.e = o83Var;
        this.f = new ip1(13, this);
    }

    public final bk7 a(xj7 xj7Var) {
        e26 e26Var = this.c;
        s61 s61Var = new s61(21, this, xj7Var);
        synchronized (((lo8) e26Var.V)) {
            bk7 bk7Var = (bk7) ((ij4) e26Var.W).c(xj7Var);
            if (bk7Var != null) {
                if (bk7Var.d()) {
                    return bk7Var;
                }
            }
            try {
                bk7 bk7Var2 = (bk7) s61Var.n(new yj7(0, e26Var, xj7Var));
                synchronized (((lo8) e26Var.V)) {
                    if (((ij4) e26Var.W).c(xj7Var) == null && bk7Var2.d()) {
                        ((ij4) e26Var.W).d(xj7Var, bk7Var2);
                    }
                }
                return bk7Var2;
            } catch (Exception e) {
                throw new IllegalStateException("Could not load font", e);
            }
        }
    }

    public final bk7 b(n53 n53Var, n63 n63Var, int i, int i2) {
        re reVar = this.b;
        reVar.getClass();
        int i3 = reVar.U;
        n63 n63Var2 = (i3 == 0 || i3 == Integer.MAX_VALUE) ? n63Var : new n63(xu9.c(n63Var.U + i3, 1, 1000));
        this.a.getClass();
        return a(new xj7(n53Var, n63Var2, i, i2, null));
    }
}
