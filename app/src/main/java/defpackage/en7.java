package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class en7 extends cu7 {
    public final x30 b;
    public final fy3 c;
    public final g06 d;
    public final tz6 e;
    public final ji5 f;
    public final dq6 g;
    public final e06 h;
    public final tz6 i;
    public final g06 j;
    public final g06 k;
    public final e06 l;
    public final AtomicBoolean m;

    public en7(x30 x30Var, g32 g32Var, fy3 fy3Var) {
        x30Var.getClass();
        g32Var.getClass();
        fy3Var.getClass();
        this.b = x30Var;
        this.c = fy3Var;
        t13 t13VarD = g32Var.d();
        da2 da2Var = af2.a;
        t13 t13VarN = pz9.n(t13VarD, o92.W);
        zd1 zd1VarB = lv9.b(this);
        lz6 lz6VarA = jq6.a();
        Boolean bool = Boolean.FALSE;
        this.d = pz9.s(t13VarN, zd1VarB, lz6VarA, bool);
        ws9.a(bool);
        this.e = ws9.a(bool);
        this.f = a5a.k(0);
        dq6 dq6VarB = es9.b(0, 7, null);
        this.g = dq6VarB;
        this.h = pz9.a(dq6VarB);
        tz6 tz6VarA = ws9.a(null);
        this.i = tz6VarA;
        this.j = pz9.b(tz6VarA);
        g23 g23Var = new g23(x30Var.j, new un6(this, null, 9), 3);
        zd1 zd1VarB2 = lv9.b(this);
        lz6 lz6VarA2 = jq6.a();
        kr2 kr2Var = kr2.U;
        this.k = pz9.s(g23Var, zd1VarB2, lz6VarA2, kr2Var);
        pz9.s(x30Var.k, lv9.b(this), jq6.a(), kr2Var);
        this.l = x30Var.g;
        this.m = new AtomicBoolean(false);
    }

    @Override // defpackage.cu7
    public final void d() {
        this.b.m();
    }

    public final void e(om7 om7Var) {
        tz6 tz6Var;
        Object value;
        do {
            tz6Var = this.i;
            value = tz6Var.getValue();
        } while (!tz6Var.j(value, om7.a(om7Var, null, 511)));
    }
}
