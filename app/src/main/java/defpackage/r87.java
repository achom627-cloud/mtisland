package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class r87 extends n87 {
    public final Runnable W;

    public r87(Runnable runnable, long j, boolean z) {
        super(j, z);
        this.W = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.W.run();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Task[");
        Runnable runnable = this.W;
        sb.append(runnable.getClass().getSimpleName());
        sb.append('@');
        sb.append(o82.c(runnable));
        sb.append(", ");
        sb.append(this.U);
        sb.append(", ");
        sb.append(this.V ? "Blocking" : "Non-blocking");
        sb.append(']');
        return sb.toString();
    }
}
