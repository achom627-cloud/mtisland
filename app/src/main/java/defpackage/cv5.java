package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class cv5 extends e0 implements q81, gr1, il6 {
    public final o90 Z;

    public cv5(xq1 xq1Var, o90 o90Var) {
        super(xq1Var, true);
        this.Z = o90Var;
    }

    @Override // defpackage.il6
    public final Object b(rp1 rp1Var, Object obj) {
        return this.Z.b(rp1Var, obj);
    }

    @Override // defpackage.il6
    public final Object c(Object obj) {
        return this.Z.c(obj);
    }

    @Override // defpackage.q81
    public final g90 iterator() {
        o90 o90Var = this.Z;
        o90Var.getClass();
        return new g90(o90Var);
    }

    @Override // defpackage.f14, defpackage.t04, defpackage.q81
    public final void m(CancellationException cancellationException) {
        if (isCancelled()) {
            return;
        }
        if (cancellationException == null) {
            cancellationException = new u04(B(), null, this);
        }
        w(cancellationException);
    }

    @Override // defpackage.q81
    public final gh5 n() {
        return this.Z.n();
    }

    @Override // defpackage.q81
    public final Object o(e67 e67Var) {
        o90 o90Var = this.Z;
        o90Var.getClass();
        return o90.L(o90Var, e67Var);
    }

    @Override // defpackage.q81
    public final Object q() {
        return this.Z.q();
    }

    @Override // defpackage.q81
    public final Object s(mh1 mh1Var) {
        o90 o90Var = this.Z;
        o90Var.getClass();
        return o90.M(o90Var, mh1Var);
    }

    @Override // defpackage.f14
    public final void w(Throwable th) {
        CancellationException u04Var = th != null ? (CancellationException) th : null;
        if (u04Var == null) {
            u04Var = new u04(B(), th, this);
        }
        this.Z.j(u04Var, true);
        u(u04Var);
    }

    @Override // defpackage.e0
    public final void y0(Throwable th, boolean z) {
        if (this.Z.j(th, false) || z) {
            return;
        }
        j69.b(this.Y, th);
    }

    @Override // defpackage.e0
    public final void z0(Object obj) {
        this.Z.h(null);
    }
}
