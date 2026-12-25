package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class dr3 extends cu7 {
    public final dq6 b;
    public final e06 c;
    public final tz6 d;
    public final tz6 e;
    public final g06 f;
    public final g06 g;

    public dr3(ra6 ra6Var) {
        ra6Var.getClass();
        dq6 dq6VarB = es9.b(0, 7, null);
        this.b = dq6VarB;
        this.c = pz9.a(dq6VarB);
        Object objA = ra6Var.a("initial_icon_argument");
        if (objA == null) {
            ev2.r("Required value was null.");
            throw null;
        }
        String str = (String) objA;
        Object objA2 = ra6Var.a("initial_icon_type_argument");
        if (objA2 == null) {
            ev2.r("Required value was null.");
            throw null;
        }
        int iIntValue = ((Number) objA2).intValue();
        tz6 tz6VarA = ws9.a(str);
        this.d = tz6VarA;
        tz6 tz6VarA2 = ws9.a(Integer.valueOf(iIntValue));
        this.e = tz6VarA2;
        this.f = pz9.b(tz6VarA);
        this.g = pz9.b(tz6VarA2);
    }
}
