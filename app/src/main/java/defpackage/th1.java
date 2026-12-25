package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class th1 implements Runnable {
    public final /* synthetic */ int U;
    public final /* synthetic */ k46 V;
    public final /* synthetic */ z46 W;
    public final /* synthetic */ long X;
    public final /* synthetic */ se Y;

    public /* synthetic */ th1(k46 k46Var, z46 z46Var, long j, se seVar, int i) {
        this.U = i;
        this.V = k46Var;
        this.W = z46Var;
        this.X = j;
        this.Y = seVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.U;
        se seVar = this.Y;
        long j = this.X;
        z46 z46Var = this.W;
        k46 k46Var = this.V;
        switch (i) {
            case 0:
                k46Var.Q(z46Var, j, seVar);
                break;
            default:
                k46Var.h(z46Var, j, seVar);
                break;
        }
    }
}
