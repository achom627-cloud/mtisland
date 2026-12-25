package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ya1 extends cu7 {
    public final sd6 b;
    public final h72 c;
    public final dq6 d;
    public final e06 e;
    public final j21 f;
    public final tz6 g;
    public final g06 h;
    public final x72 i;

    public ya1(ra6 ra6Var, sd6 sd6Var, es esVar, h72 h72Var) {
        ra6Var.getClass();
        sd6Var.getClass();
        esVar.getClass();
        h72Var.getClass();
        this.b = sd6Var;
        this.c = h72Var;
        rp1 rp1Var = null;
        dq6 dq6VarB = es9.b(0, 7, null);
        this.d = dq6VarB;
        this.e = pz9.a(dq6VarB);
        Object objA = ra6Var.a("gesture_type_argument");
        if (objA == null) {
            ev2.r("Required value was null.");
            throw null;
        }
        this.f = (j21) j21.b0.get(((Number) objA).intValue());
        tz6 tz6VarA = ws9.a(new xa1(false, ""));
        this.g = tz6VarA;
        g06 g06VarB = pz9.b(tz6VarA);
        this.h = g06VarB;
        this.i = new x72(esVar.e, g06VarB, new n5(3, 4, rp1Var), 2);
    }
}
