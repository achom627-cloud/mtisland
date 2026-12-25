package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class kj8 implements Runnable {
    public final /* synthetic */ vh8 U;
    public final /* synthetic */ boolean V;
    public final /* synthetic */ rj8 W;

    public kj8(rj8 rj8Var, vh8 vh8Var, boolean z) {
        this.U = vh8Var;
        this.V = z;
        this.W = rj8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.W.t.a(this.U, this.V);
    }
}
