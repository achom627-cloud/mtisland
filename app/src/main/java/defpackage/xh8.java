package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class xh8 implements Runnable {
    public final lb8 U;

    public xh8(lb8 lb8Var) {
        this.U = lb8Var;
    }

    public abstract void a();

    @Override // java.lang.Runnable
    public final void run() {
        lb8 lb8Var = this.U;
        lb8 lb8VarA = lb8Var.a();
        try {
            a();
        } finally {
            lb8Var.b(lb8VarA);
        }
    }
}
