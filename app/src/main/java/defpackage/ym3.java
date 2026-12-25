package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ym3 implements mo3 {
    public final yn3 U;
    public final no7 V;
    public final wl1 W;
    public final lj3 X;

    public ym3(no3 no3Var) {
        this.U = no3Var.b;
        this.V = no3Var.a.b();
        this.W = no3Var.f;
        this.X = no3Var.c.H();
    }

    @Override // defpackage.mo3
    public final no7 T() {
        return this.V;
    }

    @Override // defpackage.wn3
    public final hj3 a() {
        return this.X;
    }

    @Override // defpackage.mo3
    public final wl1 getAttributes() {
        return this.W;
    }

    @Override // defpackage.mo3
    public final yn3 o0() {
        return this.U;
    }

    @Override // defpackage.mo3
    public final en3 y() {
        throw new IllegalStateException("Call is not initialized");
    }
}
