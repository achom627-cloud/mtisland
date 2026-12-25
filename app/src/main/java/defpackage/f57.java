package defpackage;

import android.util.Size;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class f57 extends db2 {
    public final le0 n;
    public final ie0 o;
    public db2 p;
    public m57 q;

    public f57(int i, Size size) {
        super(i, size);
        ie0 ie0Var = new ie0();
        ie0Var.c = new j56();
        le0 le0Var = new le0(ie0Var);
        ie0Var.b = le0Var;
        ie0Var.a = uq1.class;
        try {
            this.o = ie0Var;
            ie0Var.a = "SettableFuture hashCode: " + hashCode();
        } catch (Exception e) {
            le0Var.c(e);
        }
        this.n = le0Var;
    }

    @Override // defpackage.db2
    public final void a() {
        super.a();
        saa.e(new b57(this, 2));
    }

    @Override // defpackage.db2
    public final le4 f() {
        return this.n;
    }

    public final boolean g(db2 db2Var, Runnable runnable) {
        boolean z;
        Size size = this.h;
        saa.a();
        db2Var.getClass();
        int i = db2Var.i;
        Size size2 = db2Var.h;
        db2 db2Var2 = this.p;
        if (db2Var2 == db2Var) {
            return false;
        }
        bj9.f("A different provider has been set. To change the provider, call SurfaceEdge#invalidate before calling SurfaceEdge#setProvider", db2Var2 == null);
        bj9.b("The provider's size(" + size + ") must match the parent(" + size2 + ")", size.equals(size2));
        int i2 = this.i;
        bj9.b(kq5.k(i2, i, "The provider's format(", ") must match the parent(", ")"), i2 == i);
        synchronized (this.a) {
            z = this.c;
        }
        bj9.f("The parent is closed. Call SurfaceEdge#invalidate() before setting a new provider.", !z);
        this.p = db2Var;
        d89.h(true, db2Var.c(), this.o, faa.c());
        db2Var.d();
        d89.g(this.e).a(new c57(db2Var, 1), faa.c());
        d89.g(db2Var.g).a(runnable, faa.g());
        return true;
    }
}
