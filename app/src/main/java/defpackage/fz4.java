package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class fz4 {
    public final /* synthetic */ int a;
    public final ju b;
    public final Object c;

    public fz4(cz4 cz4Var) {
        this.a = 0;
        cz4Var.getClass();
        this.c = cz4Var;
        this.b = f4a.a(false);
    }

    public final boolean a() {
        switch (this.a) {
            case 0:
                break;
        }
        return this.b.b();
    }

    public final boolean b() {
        rp1 rp1Var = null;
        switch (this.a) {
            case 0:
                if (!this.b.a()) {
                    return false;
                }
                ((cz4) this.c).g(null);
                return true;
            default:
                if (!this.b.a()) {
                    return false;
                }
                qy4 qy4Var = (qy4) this.c;
                synchronized (qy4Var.W) {
                    int i = qy4Var.U - 1;
                    qy4Var.U = i;
                    if (i == 0 && !qy4Var.V) {
                        qy4Var.Z = t7a.e((gr1) qy4Var.X, null, null, new aq7(qy4Var, rp1Var, 2), 3);
                    }
                    break;
                }
                return true;
        }
    }

    public fz4(qy4 qy4Var) {
        this.a = 1;
        this.c = qy4Var;
        this.b = f4a.a(false);
    }
}
