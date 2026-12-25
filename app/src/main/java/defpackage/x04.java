package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class x04 extends wl0 {
    public final f14 e0;

    public x04(rp1 rp1Var, f14 f14Var) {
        super(1, rp1Var);
        this.e0 = f14Var;
    }

    @Override // defpackage.wl0
    public final String D() {
        return "AwaitContinuation";
    }

    @Override // defpackage.wl0
    public final Throwable s(f14 f14Var) {
        Throwable thC;
        Object objS = this.e0.S();
        if (!(objS instanceof z04) || (thC = ((z04) objS).c()) == null) {
            return objS instanceof hi1 ? ((hi1) objS).a : f14Var.U();
        }
        return thC;
    }
}
