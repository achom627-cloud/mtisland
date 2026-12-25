package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ve8 implements Runnable {
    public final Runnable U;
    public boolean V;
    public boolean W;

    public ve8(Runnable runnable) {
        this.U = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.V) {
            return;
        }
        this.W = true;
        this.U.run();
    }
}
