package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class hb4 {
    public final ji5 A;
    public final ji5 B;
    public ia7 a;
    public final m16 b;
    public final bx6 c;
    public final ds1 d;
    public jc7 e;
    public final ji5 f;
    public final ji5 g;
    public c64 h;
    public final ji5 i;
    public nm j;
    public final ji5 k;
    public final ji5 l;
    public final ji5 m;
    public final ji5 n;
    public final ji5 o;
    public boolean p;
    public final ji5 q;
    public final g44 r;
    public final ji5 s;
    public final ji5 t;
    public z83 u;
    public final bq1 v;
    public final bq1 w;
    public final bq1 x;
    public final sf y;
    public long z;

    public hb4(ia7 ia7Var, m16 m16Var, bx6 bx6Var) {
        this.a = ia7Var;
        this.b = m16Var;
        this.c = bx6Var;
        ds1 ds1Var = new ds1(5, false);
        nm nmVar = om.a;
        long j = ad7.b;
        ac7 ac7Var = new ac7(nmVar, j, (ad7) null);
        ds1Var.V = ac7Var;
        ds1Var.W = new op2(nmVar, ac7Var.b);
        this.d = ds1Var;
        Boolean bool = Boolean.FALSE;
        this.f = a5a.k(bool);
        this.g = a5a.k(new ch2(0.0f));
        this.i = a5a.k(null);
        this.k = a5a.k(ci3.U);
        this.l = a5a.k(bool);
        this.m = a5a.k(bool);
        this.n = a5a.k(bool);
        this.o = a5a.k(bool);
        this.p = true;
        this.q = a5a.k(Boolean.TRUE);
        this.r = new g44(bx6Var);
        this.s = a5a.k(bool);
        this.t = a5a.k(bool);
        this.u = new an3(28);
        this.v = new bq1(this, 1);
        this.w = new bq1(this, 2);
        this.x = new bq1(this, 3);
        this.y = j2a.b();
        this.z = ef1.j;
        this.A = a5a.k(new ad7(j));
        this.B = a5a.k(new ad7(j));
    }

    public final ci3 a() {
        return (ci3) this.k.getValue();
    }

    public final boolean b() {
        return ((Boolean) this.f.getValue()).booleanValue();
    }

    public final c64 c() {
        c64 c64Var = this.h;
        if (c64Var == null || !c64Var.F()) {
            return null;
        }
        return c64Var;
    }

    public final tc7 d() {
        return (tc7) this.i.getValue();
    }

    public final void e(long j) {
        this.B.setValue(new ad7(j));
    }

    public final void f(long j) {
        this.A.setValue(new ad7(j));
    }
}
