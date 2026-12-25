package defpackage;

import android.view.Choreographer;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ei implements Choreographer.FrameCallback {
    public final /* synthetic */ wl0 U;
    public final /* synthetic */ z83 V;

    public ei(wl0 wl0Var, fi fiVar, z83 z83Var) {
        this.U = wl0Var;
        this.V = z83Var;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        Object g66Var;
        try {
            g66Var = this.V.n(Long.valueOf(j));
        } catch (Throwable th) {
            g66Var = new g66(th);
        }
        this.U.j(g66Var);
    }
}
