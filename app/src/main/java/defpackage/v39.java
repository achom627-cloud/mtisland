package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class v39 implements tb5, jb5, gb5 {
    public final /* synthetic */ int U;
    public final Executor V;
    public final Object W;
    public final Object X;

    public v39(Executor executor, gb5 gb5Var) {
        this.U = 0;
        this.W = new Object();
        this.V = executor;
        this.X = gb5Var;
    }

    public final void a(w5a w5aVar) {
        int i = 25;
        boolean z = false;
        switch (this.U) {
            case 0:
                if (w5aVar.d) {
                    synchronized (this.W) {
                        break;
                    }
                    this.V.execute(new lq8(2, this));
                    return;
                }
                return;
            case 1:
                synchronized (this.W) {
                    break;
                }
                this.V.execute(new ca3(this, w5aVar, z, i));
                return;
            case 2:
                if (w5aVar.f() || w5aVar.d) {
                    return;
                }
                synchronized (this.W) {
                    break;
                }
                this.V.execute(new ju8(this, w5aVar, z, i));
                return;
            case 3:
                if (w5aVar.f()) {
                    synchronized (this.W) {
                        break;
                    }
                    this.V.execute(new ca3(this, w5aVar, z, 26));
                    return;
                }
                return;
            default:
                this.V.execute(new ca3(this, w5aVar, z, 27));
                return;
        }
    }

    @Override // defpackage.gb5
    public void b() {
        ((w5a) this.X).i();
    }

    @Override // defpackage.tb5
    public void e(Object obj) {
        ((w5a) this.X).h(obj);
    }

    @Override // defpackage.jb5
    public void o(Exception exc) {
        ((w5a) this.X).g(exc);
    }

    public v39(Executor executor, hb5 hb5Var) {
        this.U = 1;
        this.W = new Object();
        this.V = executor;
        this.X = hb5Var;
    }

    public v39(Executor executor, jb5 jb5Var) {
        this.U = 2;
        this.W = new Object();
        this.V = executor;
        this.X = jb5Var;
    }

    public v39(Executor executor, tb5 tb5Var) {
        this.U = 3;
        this.W = new Object();
        this.V = executor;
        this.X = tb5Var;
    }

    public v39(Executor executor, zw7 zw7Var, w5a w5aVar) {
        this.U = 4;
        this.V = executor;
        this.W = zw7Var;
        this.X = w5aVar;
    }
}
