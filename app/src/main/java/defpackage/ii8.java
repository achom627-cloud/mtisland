package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ii8 implements Runnable {
    public final /* synthetic */ boolean U;
    public final /* synthetic */ ca3 V;

    public ii8(ca3 ca3Var, boolean z) {
        this.U = z;
        this.V = ca3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z = this.U;
        ca3 ca3Var = this.V;
        if (z) {
            ki8 ki8Var = (ki8) ca3Var.W;
            ki8Var.m = true;
            if (ki8Var.i > 0) {
                lv8 lv8Var = ki8Var.l;
                lv8Var.a = false;
                lv8Var.a();
            }
        }
        ((ki8) ca3Var.W).p = false;
    }
}
