package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ej2 extends ni2 {
    public gj2 D0;
    public boolean E0;
    public o93 F0;
    public o93 G0;
    public boolean H0;

    @Override // defpackage.ni2
    public final Object e1(mi2 mi2Var, mi2 mi2Var2) {
        Object objA;
        vd5 vd5Var = this.k0;
        return (vd5Var != null && (objA = this.D0.a(new hf(mi2Var, this, vd5Var, (rp1) null, 6), mi2Var2)) == hr1.U) ? objA : mm7.a;
    }

    @Override // defpackage.ni2
    public final void j1(long j) {
        if (!this.h0 || oz3.d(this.F0, dj2.a)) {
            return;
        }
        t7a.e(L0(), null, jr1.X, new nt0(this, j, (rp1) null, 2), 1);
    }

    @Override // defpackage.ni2
    public final void k1(sh2 sh2Var) {
        vd5 vd5Var;
        if (!this.h0 || oz3.d(this.G0, dj2.b) || (vd5Var = this.k0) == null) {
            return;
        }
        t7a.e(L0(), null, jr1.X, new hf(this, sh2Var, vd5Var, (rp1) null, 7), 1);
    }

    @Override // defpackage.ni2
    public final boolean p1() {
        return this.E0;
    }
}
