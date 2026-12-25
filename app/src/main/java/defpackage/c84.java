package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class c84 {
    public final gr1 a;
    public final rg3 b;
    public final nz2 c;
    public d03 d;
    public d03 e;
    public d03 f;
    public boolean g;
    public final ji5 h;
    public final ji5 i;
    public final ji5 j;
    public final ji5 k;
    public long l;
    public long m;
    public long n;
    public tg3 o;
    public final lj p;
    public final lj q;
    public final ji5 r;

    public c84(gr1 gr1Var, rg3 rg3Var, nz2 nz2Var) {
        this.a = gr1Var;
        this.b = rg3Var;
        this.c = nz2Var;
        Boolean bool = Boolean.FALSE;
        this.h = a5a.k(bool);
        this.i = a5a.k(bool);
        this.j = a5a.k(bool);
        this.k = a5a.k(bool);
        this.l = 9223372034707292159L;
        this.m = 0L;
        this.n = 9223372034707292159L;
        this.o = rg3Var != null ? rg3Var.b() : null;
        this.p = new lj(new lx3(0L), hv9.g, null, 12);
        this.q = new lj(Float.valueOf(1.0f), hv9.a, null, 12);
        this.r = a5a.k(new lx3(0L));
    }

    public final void a() {
        tg3 tg3Var = this.o;
        d03 d03Var = this.d;
        boolean zBooleanValue = ((Boolean) this.i.getValue()).booleanValue();
        gr1 gr1Var = this.a;
        rp1 rp1Var = null;
        if (zBooleanValue || d03Var == null || tg3Var == null) {
            if (b()) {
                if (tg3Var != null) {
                    tg3Var.g(1.0f);
                }
                t7a.e(gr1Var, null, null, new a84(this, rp1Var, 0), 3);
                return;
            }
            return;
        }
        d(true);
        boolean zB = b();
        boolean z = !zB;
        if (!zB) {
            tg3Var.g(0.0f);
        }
        t7a.e(gr1Var, null, null, new on(z, this, d03Var, tg3Var, null, 3), 3);
    }

    public final boolean b() {
        return ((Boolean) this.j.getValue()).booleanValue();
    }

    public final void c() {
        rg3 rg3Var;
        boolean zBooleanValue = ((Boolean) this.h.getValue()).booleanValue();
        int i = 3;
        gr1 gr1Var = this.a;
        rp1 rp1Var = null;
        if (zBooleanValue) {
            f(false);
            t7a.e(gr1Var, null, null, new a84(this, rp1Var, 2), 3);
        }
        if (((Boolean) this.i.getValue()).booleanValue()) {
            d(false);
            t7a.e(gr1Var, null, null, new a84(this, rp1Var, i), 3);
        }
        if (b()) {
            e(false);
            t7a.e(gr1Var, null, null, new a84(this, rp1Var, 4), 3);
        }
        this.g = false;
        g(0L);
        this.l = 9223372034707292159L;
        tg3 tg3Var = this.o;
        if (tg3Var != null && (rg3Var = this.b) != null) {
            rg3Var.a(tg3Var);
        }
        this.o = null;
        this.d = null;
        this.f = null;
        this.e = null;
    }

    public final void d(boolean z) {
        this.i.setValue(Boolean.valueOf(z));
    }

    public final void e(boolean z) {
        this.j.setValue(Boolean.valueOf(z));
    }

    public final void f(boolean z) {
        this.h.setValue(Boolean.valueOf(z));
    }

    public final void g(long j) {
        this.r.setValue(new lx3(j));
    }
}
