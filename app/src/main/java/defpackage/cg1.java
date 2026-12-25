package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class cg1 extends cu7 {
    public final dq6 b;
    public final e06 c;
    public final int d;
    public final boolean e;
    public final tz6 f;
    public final g06 g;

    public cg1(ra6 ra6Var) {
        ra6Var.getClass();
        dq6 dq6VarB = es9.b(0, 7, null);
        this.b = dq6VarB;
        this.c = pz9.a(dq6VarB);
        Object objA = ra6Var.a("initial_color_argument");
        if (objA == null) {
            ev2.r("Required value was null.");
            throw null;
        }
        int iIntValue = ((Number) objA).intValue();
        this.d = iIntValue;
        Object objA2 = ra6Var.a("is_foreground_argument");
        if (objA2 == null) {
            ev2.r("Required value was null.");
            throw null;
        }
        this.e = ((Boolean) objA2).booleanValue();
        tz6 tz6VarA = ws9.a(Integer.valueOf(iIntValue));
        this.f = tz6VarA;
        this.g = pz9.b(tz6VarA);
    }
}
