package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class eo2 extends cu7 {
    public final v22 b;
    public final sd6 c;
    public final c82 d;
    public final be6 e;
    public final dq6 f;
    public final e06 g;
    public final g06 h;
    public final g06 i;
    public final g06 j;

    public eo2(v22 v22Var, b52 b52Var, sd6 sd6Var, ra6 ra6Var, c82 c82Var, yc2 yc2Var, be6 be6Var) {
        v22Var.getClass();
        b52Var.getClass();
        sd6Var.getClass();
        ra6Var.getClass();
        c82Var.getClass();
        yc2Var.getClass();
        be6Var.getClass();
        this.b = v22Var;
        this.c = sd6Var;
        this.d = c82Var;
        this.e = be6Var;
        dq6 dq6VarB = es9.b(0, 7, null);
        this.f = dq6VarB;
        this.g = pz9.a(dq6VarB);
        String str = (String) ra6Var.a("profile_id");
        str = str == null ? "" : str;
        t13 xv0Var = str.length() == 0 ? new xv0(c82Var.a.v(), 14) : c82Var.b(str);
        zd1 zd1VarB = lv9.b(this);
        k6a k6aVar = jq6.a;
        this.h = pz9.s(xv0Var, zd1VarB, k6aVar, null);
        tz6 tz6VarA = ws9.a(null);
        this.i = pz9.b(tz6VarA);
        this.j = pz9.s(v22Var.c(), lv9.b(this), k6aVar, Boolean.FALSE);
        tz6VarA.k(yc2Var.a(e()));
    }

    public final sd6 e() {
        sd6 sd6Var = (sd6) this.e.h.getValue();
        return sd6Var == null ? new sd6(this.c.a) : sd6Var;
    }
}
