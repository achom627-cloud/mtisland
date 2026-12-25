package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class yv5 extends cu7 {
    public final c82 b;
    public final be6 c;
    public final g06 d;
    public final g06 e;
    public final g06 f;
    public final g06 g;
    public final dq6 h;
    public final e06 i;
    public volatile long j;

    public yv5(ra6 ra6Var, v22 v22Var, c82 c82Var, sy1 sy1Var, b52 b52Var, be6 be6Var) {
        ra6Var.getClass();
        v22Var.getClass();
        c82Var.getClass();
        sy1Var.getClass();
        b52Var.getClass();
        be6Var.getClass();
        tz6 tz6Var = be6Var.h;
        this.b = c82Var;
        this.c = be6Var;
        Object objA = ra6Var.a("profile_id");
        rp1 rp1Var = null;
        if (objA == null) {
            ev2.r("Required value was null.");
            throw null;
        }
        String str = (String) objA;
        this.d = pz9.s(c82Var.b(str), lv9.b(this), jq6.a(), null);
        this.e = pz9.s(new su0(7, new t13[]{c82Var.b(str), tz6Var, sy1Var.c(), c82Var.c()}, new xv5(5, null)), lv9.b(this), jq6.a(), null);
        this.f = pz9.s(new x72(c82Var.b(str), tz6Var, new n5(3, 9, rp1Var), 2), lv9.b(this), jq6.a(), Boolean.TRUE);
        this.g = pz9.s(b52Var.d(), lv9.b(this), jq6.a(), new dp0());
        dq6 dq6VarB = es9.b(0, 7, null);
        this.h = dq6VarB;
        this.i = pz9.a(dq6VarB);
        v22Var.b();
    }

    public final void e(z83 z83Var) {
        xq7.I(this, new nt0(this, z83Var, (rp1) null));
    }
}
