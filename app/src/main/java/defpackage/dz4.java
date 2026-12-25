package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class dz4 implements ul0, dw7 {
    public final wl0 U;
    public final /* synthetic */ ez4 V;

    public dz4(ez4 ez4Var, wl0 wl0Var) {
        this.V = ez4Var;
        this.U = wl0Var;
    }

    @Override // defpackage.ul0
    public final boolean a(Throwable th) {
        return this.U.a(th);
    }

    @Override // defpackage.dw7
    public final void b(og6 og6Var, int i) {
        this.U.b(og6Var, i);
    }

    @Override // defpackage.rp1
    public final xq1 i() {
        return this.U.Y;
    }

    @Override // defpackage.rp1
    public final void j(Object obj) {
        this.U.j(obj);
    }

    @Override // defpackage.ul0
    public final void l(Object obj, o93 o93Var) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = ez4.d0;
        ez4 ez4Var = this.V;
        atomicReferenceFieldUpdater.set(ez4Var, null);
        h84 h84Var = new h84(13, ez4Var, this);
        this.U.G((mm7) obj, h84Var);
    }

    @Override // defpackage.ul0
    public final v2 p(Object obj, o93 o93Var) {
        ez4 ez4Var = this.V;
        g8 g8Var = new g8(21, ez4Var, this);
        v2 v2VarK = this.U.K((mm7) obj, g8Var);
        if (v2VarK != null) {
            ez4.d0.set(ez4Var, null);
        }
        return v2VarK;
    }

    @Override // defpackage.ul0
    public final void t(Object obj) {
        this.U.t(obj);
    }
}
