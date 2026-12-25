package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class td9 implements w85 {
    public static final td9 a = new td9();
    public static final dz2 b = new dz2("maxMs", uq1.p(zi8.g(py8.class, new ay8(1))));
    public static final dz2 c = new dz2("minMs", uq1.p(zi8.g(py8.class, new ay8(2))));
    public static final dz2 d = new dz2("avgMs", uq1.p(zi8.g(py8.class, new ay8(3))));
    public static final dz2 e = new dz2("firstQuartileMs", uq1.p(zi8.g(py8.class, new ay8(4))));
    public static final dz2 f = new dz2("medianMs", uq1.p(zi8.g(py8.class, new ay8(5))));
    public static final dz2 g = new dz2("thirdQuartileMs", uq1.p(zi8.g(py8.class, new ay8(6))));

    @Override // defpackage.vr2
    public final void a(Object obj, Object obj2) {
        fu9 fu9Var = (fu9) obj;
        x85 x85Var = (x85) obj2;
        x85Var.a(b, fu9Var.a);
        x85Var.a(c, fu9Var.b);
        x85Var.a(d, fu9Var.c);
        x85Var.a(e, fu9Var.d);
        x85Var.a(f, fu9Var.e);
        x85Var.a(g, fu9Var.f);
    }
}
