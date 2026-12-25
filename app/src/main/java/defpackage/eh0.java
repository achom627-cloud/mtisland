package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class eh0 implements gh0 {
    public final l03 b;
    public final f18 c;
    public final we0 d;

    public eh0(bj0 bj0Var, vt2 vt2Var, l03 l03Var, k43 k43Var, h17 h17Var, ch7 ch7Var, hj4 hj4Var, c18 c18Var, f18 f18Var, we0 we0Var, xp7 xp7Var, cq7 cq7Var, nt7 nt7Var) {
        bj0Var.getClass();
        vt2Var.getClass();
        l03Var.getClass();
        k43Var.getClass();
        h17Var.getClass();
        ch7Var.getClass();
        hj4Var.getClass();
        c18Var.getClass();
        f18Var.getClass();
        we0Var.getClass();
        xp7Var.getClass();
        cq7Var.getClass();
        nt7Var.getClass();
        this.b = l03Var;
        this.c = f18Var;
        this.d = we0Var;
    }

    @Override // defpackage.gh0
    public final void a() {
        this.c.a();
    }

    @Override // defpackage.gh0
    public final void b(fm6 fm6Var) {
        this.c.b(fm6Var);
    }

    @Override // defpackage.gh0
    public final zl1 c() {
        i36 i36Var;
        xe0 xe0Var = this.d.a;
        synchronized (xe0Var.U) {
            bg0 bg0VarA = xe0Var.W.a();
            e11 e11Var = new e11(0);
            bg0VarA.k(new d11(0, e11Var, bg0VarA));
            i36Var = new i36(td5.d(e11Var.V));
        }
        return i36Var;
    }

    @Override // defpackage.gh0
    public final void d(zl1 zl1Var) {
        zl1Var.getClass();
        we0 we0Var = this.d;
        e11 e11Var = new e11(0);
        zl1Var.k(new d11(0, e11Var, zl1Var));
        td5 td5VarD = td5.d(e11Var.V);
        we0Var.getClass();
        xe0 xe0Var = we0Var.a;
        synchronized (xe0Var.U) {
            for (fw fwVar : td5VarD.f()) {
                fwVar.getClass();
                xe0Var.W.V.q(fwVar, yl1.U, td5VarD.h(fwVar));
            }
        }
        ei1 ei1VarA = we0Var.a.a(we0Var.d, true);
        ie0 ie0Var = new ie0();
        ie0Var.c = new j56();
        le0 le0Var = new le0(ie0Var);
        ie0Var.b = le0Var;
        ie0Var.a = uq1.class;
        try {
            ei1VarA.b0(new s61(7, ie0Var, ei1VarA));
            ie0Var.a = "addCaptureRequestOptions";
        } catch (Exception e) {
            le0Var.c(e);
        }
        d89.g(le0Var);
    }

    @Override // defpackage.gh0
    public final void e() {
        we0 we0Var = this.d;
        xe0 xe0Var = we0Var.a;
        synchronized (xe0Var.U) {
            xe0Var.W = new ag0(0);
        }
        ei1 ei1VarA = we0Var.a.a(we0Var.d, true);
        ie0 ie0Var = new ie0();
        ie0Var.c = new j56();
        le0 le0Var = new le0(ie0Var);
        ie0Var.b = le0Var;
        ie0Var.a = uq1.class;
        try {
            ei1VarA.b0(new s61(7, ie0Var, ei1VarA));
            ie0Var.a = "clearCaptureRequestOptions";
        } catch (Exception e) {
            le0Var.c(e);
        }
        d89.g(le0Var);
    }

    @Override // defpackage.gh0
    public final void f(int i) {
        boolean z = true;
        this.b.c(i, true);
        if (i != 1 && i != 0) {
            z = false;
        }
        this.c.c(z);
    }

    @Override // defpackage.gh0
    public final void g(cs3 cs3Var) {
        this.b.getClass();
    }
}
