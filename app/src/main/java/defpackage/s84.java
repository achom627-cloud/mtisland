package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class s84 {
    public final Object a;
    public final t84 b;
    public int d;
    public s84 e;
    public boolean f;
    public int c = -1;
    public final ji5 g = a5a.k(null);

    public s84(Object obj, t84 t84Var) {
        this.a = obj;
        this.b = t84Var;
    }

    public final s84 a() {
        if (this.f) {
            yv3.c("Pin should not be called on an already disposed item ");
        }
        if (this.d == 0) {
            this.b.U.add(this);
            s84 s84Var = (s84) this.g.getValue();
            if (s84Var != null) {
                s84Var.a();
            } else {
                s84Var = null;
            }
            this.e = s84Var;
        }
        this.d++;
        return this;
    }

    public final void b() {
        if (this.f) {
            return;
        }
        if (this.d <= 0) {
            yv3.c("Release should only be called once");
        }
        int i = this.d - 1;
        this.d = i;
        if (i == 0) {
            this.b.U.remove(this);
            s84 s84Var = this.e;
            if (s84Var != null) {
                s84Var.b();
            }
            this.e = null;
        }
    }
}
