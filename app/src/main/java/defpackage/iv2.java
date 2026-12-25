package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class iv2 extends jv2 {
    public final Runnable W;

    public iv2(Runnable runnable, long j) {
        super(j);
        this.W = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.W.run();
    }

    @Override // defpackage.jv2
    public final String toString() {
        return super.toString() + this.W;
    }
}
