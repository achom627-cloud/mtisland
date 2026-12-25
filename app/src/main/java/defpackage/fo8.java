package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class fo8 extends ra8 {
    public final /* synthetic */ o90 a;
    public final /* synthetic */ i58 b;

    public fo8(o90 o90Var, i58 i58Var) {
        this.a = o90Var;
        this.b = i58Var;
    }

    @Override // defpackage.ra8
    public final void b(Object obj) throws Throwable {
        Object objC = this.a.c(obj);
        if (objC instanceof b91) {
            Throwable thA = c91.a(objC);
            if (thA != null) {
                throw thA;
            }
            throw new AssertionError("onMessage should never be called until responses is ready");
        }
    }

    @Override // defpackage.ra8
    public final void c(pe8 pe8Var, od8 od8Var) {
        pe8Var.getClass();
        od8Var.getClass();
        this.a.j(pe8Var.f() ? null : new qe8(pe8Var), false);
    }

    @Override // defpackage.ra8
    public final void d() throws Throwable {
        Object objC = ((o90) this.b.V).c(mm7.a);
        if (objC instanceof b91) {
            Throwable thA = c91.a(objC);
            if (thA != null) {
                throw thA;
            }
            throw new AssertionError("Should be impossible; a CONFLATED channel should never return false on offer");
        }
    }
}
