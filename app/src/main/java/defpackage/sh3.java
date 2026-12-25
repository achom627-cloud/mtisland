package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class sh3 extends cu7 {
    public final dq6 b;
    public final e06 c;
    public final rh3 d;

    public sh3(ra6 ra6Var) {
        ra6Var.getClass();
        dq6 dq6VarB = es9.b(0, 7, null);
        this.b = dq6VarB;
        this.c = pz9.a(dq6VarB);
        Object objA = ra6Var.a("initial_guide_type");
        if (objA == null) {
            ev2.r("Required value was null.");
            throw null;
        }
        this.d = (rh3) rh3.i0.get(((Number) objA).intValue());
    }
}
