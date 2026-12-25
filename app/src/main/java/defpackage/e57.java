package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e57 implements Runnable {
    public final /* synthetic */ g57 U;
    public final /* synthetic */ int V;
    public final /* synthetic */ int W;

    public /* synthetic */ e57(g57 g57Var, int i, int i2) {
        this.U = g57Var;
        this.V = i;
        this.W = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        g57 g57Var = this.U;
        int i = g57Var.i;
        int i2 = this.V;
        boolean z2 = true;
        if (i != i2) {
            g57Var.i = i2;
            z = true;
        } else {
            z = false;
        }
        int i3 = g57Var.h;
        int i4 = this.W;
        if (i3 != i4) {
            g57Var.h = i4;
        } else {
            z2 = z;
        }
        if (z2) {
            g57Var.e();
        }
    }
}
