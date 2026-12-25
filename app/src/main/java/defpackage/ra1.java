package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ra1 extends w04 implements qa1 {
    public final f14 b0;

    public ra1(f14 f14Var) {
        this.b0 = f14Var;
    }

    @Override // defpackage.qa1
    public final boolean b(Throwable th) {
        return q().C(th);
    }

    @Override // defpackage.w04
    public final boolean r() {
        return true;
    }

    @Override // defpackage.w04
    public final void s(Throwable th) {
        this.b0.u(q());
    }
}
