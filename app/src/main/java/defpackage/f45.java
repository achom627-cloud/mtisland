package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class f45 extends f0 implements t04 {
    public static final f45 V = new f45(m7a.d0);

    @Override // defpackage.t04
    public final qa1 E(f14 f14Var) {
        return g45.U;
    }

    @Override // defpackage.t04
    public final uu4 G() {
        throw new UnsupportedOperationException("This job is always active");
    }

    @Override // defpackage.t04
    public final CancellationException U() {
        throw new IllegalStateException("This job is always active");
    }

    @Override // defpackage.t04
    public final boolean Z() {
        return false;
    }

    @Override // defpackage.t04
    public final mf2 b0(z83 z83Var) {
        return g45.U;
    }

    @Override // defpackage.t04
    public final boolean h() {
        return true;
    }

    @Override // defpackage.t04
    public final boolean isCancelled() {
        return false;
    }

    @Override // defpackage.t04
    public final Object s0(rp1 rp1Var) {
        throw new UnsupportedOperationException("This job is always active");
    }

    @Override // defpackage.t04
    public final boolean start() {
        return false;
    }

    public final String toString() {
        return "NonCancellable";
    }

    @Override // defpackage.t04
    public final mf2 v(boolean z, boolean z2, z83 z83Var) {
        return g45.U;
    }

    @Override // defpackage.t04, defpackage.q81
    public final void m(CancellationException cancellationException) {
    }
}
