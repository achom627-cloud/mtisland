package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class z49 implements w85 {
    public static final z49 a = new z49();
    public static final dz2 b = new dz2("logEventKey", uq1.p(zi8.g(py8.class, new ay8(1))));
    public static final dz2 c = new dz2("eventCount", uq1.p(zi8.g(py8.class, new ay8(2))));
    public static final dz2 d = new dz2("inferenceDurationStats", uq1.p(zi8.g(py8.class, new ay8(3))));

    @Override // defpackage.vr2
    public final void a(Object obj, Object obj2) {
        j09 j09Var = (j09) obj;
        x85 x85Var = (x85) obj2;
        x85Var.a(b, j09Var.a);
        x85Var.a(c, j09Var.b);
        x85Var.a(d, j09Var.c);
    }
}
