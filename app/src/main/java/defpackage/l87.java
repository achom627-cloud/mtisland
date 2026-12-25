package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class l87 implements pl {
    public final es7 a;
    public final oj7 b;
    public Object c;
    public Object d;
    public hm e;
    public hm f;
    public final hm g;
    public long h;
    public hm i;

    public l87(yl ylVar, oj7 oj7Var, Object obj, Object obj2, hm hmVar) {
        this.a = ylVar.a(oj7Var);
        this.b = oj7Var;
        this.c = obj2;
        this.d = obj;
        this.e = (hm) oj7Var.a.n(obj);
        z83 z83Var = oj7Var.a;
        this.f = (hm) z83Var.n(obj2);
        this.g = hmVar != null ? w2a.b(hmVar) : ((hm) z83Var.n(obj)).c();
        this.h = -1L;
    }

    @Override // defpackage.pl
    public final boolean a() {
        return this.a.a();
    }

    @Override // defpackage.pl
    public final Object b(long j) {
        if (g(j)) {
            return this.c;
        }
        hm hmVarP = this.a.p(j, this.e, this.f, this.g);
        int iB = hmVarP.b();
        for (int i = 0; i < iB; i++) {
            if (Float.isNaN(hmVarP.a(i))) {
                yr5.b("AnimationVector cannot contain a NaN. " + hmVarP + ". Animation: " + this + ", playTimeNanos: " + j);
            }
        }
        return this.b.b.n(hmVarP);
    }

    @Override // defpackage.pl
    public final long c() {
        if (this.h < 0) {
            this.h = this.a.b(this.e, this.f, this.g);
        }
        return this.h;
    }

    @Override // defpackage.pl
    public final oj7 d() {
        return this.b;
    }

    @Override // defpackage.pl
    public final Object e() {
        return this.c;
    }

    @Override // defpackage.pl
    public final hm f(long j) {
        if (!g(j)) {
            return this.a.l(j, this.e, this.f, this.g);
        }
        hm hmVar = this.i;
        if (hmVar != null) {
            return hmVar;
        }
        hm hmVarQ = this.a.q(this.e, this.f, this.g);
        this.i = hmVarQ;
        return hmVarQ;
    }

    public final void h(Object obj) {
        if (oz3.d(obj, this.d)) {
            return;
        }
        this.d = obj;
        this.e = (hm) this.b.a.n(obj);
        this.i = null;
        this.h = -1L;
    }

    public final void i(Object obj) {
        if (oz3.d(this.c, obj)) {
            return;
        }
        this.c = obj;
        this.f = (hm) this.b.a.n(obj);
        this.i = null;
        this.h = -1L;
    }

    public final String toString() {
        return "TargetBasedAnimation: " + this.d + " -> " + this.c + ",initial velocity: " + this.g + ", duration: " + (c() / 1000000) + " ms,animationSpec: " + this.a;
    }
}
