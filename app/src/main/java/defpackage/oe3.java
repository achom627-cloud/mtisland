package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class oe3 extends my4 {
    @Override // defpackage.my4
    public final my4 C(z83 z83Var, z83 z83Var2) {
        return (my4) ((dw6) iw6.e(new xd4(18, new i5(16, z83Var, z83Var2))));
    }

    @Override // defpackage.my4, defpackage.dw6
    public final void c() {
        synchronized (iw6.c) {
            o();
        }
    }

    @Override // defpackage.my4, defpackage.dw6
    public final void k() {
        qs9.c();
        throw null;
    }

    @Override // defpackage.my4, defpackage.dw6
    public final void l() {
        qs9.c();
        throw null;
    }

    @Override // defpackage.my4, defpackage.dw6
    public final void m() {
        iw6.a();
    }

    @Override // defpackage.my4, defpackage.dw6
    public final dw6 u(z83 z83Var) {
        return (f06) ((dw6) iw6.e(new xd4(18, new ne3(0, z83Var))));
    }

    @Override // defpackage.my4
    public final y4a w() {
        throw new IllegalStateException("Cannot apply the global snapshot directly. Call Snapshot.advanceGlobalSnapshot");
    }
}
