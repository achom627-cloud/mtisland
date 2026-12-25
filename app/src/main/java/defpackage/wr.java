package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class wr implements ab3 {
    public volatile yu1 U;
    public final Object V = new Object();
    public final o83 W;

    public wr(o83 o83Var) {
        this.W = o83Var;
    }

    @Override // defpackage.ab3
    public final Object d() {
        if (this.U == null) {
            synchronized (this.V) {
                try {
                    if (this.U == null) {
                        this.U = this.W.r();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.U;
    }
}
