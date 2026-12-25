package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class zs8 implements Runnable {
    public final kv8 U;
    public final xu8 V;

    public zs8(kv8 kv8Var, xu8 xu8Var) {
        this.U = kv8Var;
        this.V = xu8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.U.U != this) {
            return;
        }
        xu8 xu8Var = this.V;
        if (kt8.a0.j(this.U, this, kv8.h(xu8Var))) {
            kv8.j(this.U);
        }
    }
}
