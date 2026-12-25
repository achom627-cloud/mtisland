package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ce0 {
    public final gr1 a;
    public final tz6 b;
    public final g06 c;
    public dz6 d;
    public sd0 e;

    public ce0(gr1 gr1Var) {
        this.a = gr1Var;
        tz6 tz6VarA = ws9.a(null);
        this.b = tz6VarA;
        this.c = pz9.b(tz6VarA);
    }

    public final void a(sd0 sd0Var) {
        String str = sd0Var.c;
        Long l = sd0Var.f;
        long j = 0;
        if (l != null) {
            long jCurrentTimeMillis = System.currentTimeMillis() - l.longValue();
            if (jCurrentTimeMillis >= 0) {
                j = jCurrentTimeMillis;
            }
        }
        jd0 jd0Var = new jd0(str, j, sd0Var.b, sd0Var.d, sd0Var.g, l != null);
        tz6 tz6Var = this.b;
        tz6Var.getClass();
        tz6Var.l(null, jd0Var);
    }

    public final void b(sd0 sd0Var) {
        if (oz3.d(sd0Var, this.e)) {
            return;
        }
        this.e = sd0Var;
        dz6 dz6Var = this.d;
        rp1 rp1Var = null;
        if (dz6Var != null) {
            dz6Var.m(null);
        }
        this.d = null;
        if (sd0Var == null) {
            this.b.k(null);
            return;
        }
        a(sd0Var);
        if (sd0Var.f != null) {
            this.d = t7a.e(this.a, af2.a, null, new q(this, sd0Var, rp1Var, 17), 2);
        }
    }
}
