package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class lw9 implements w85 {
    public static final lw9 a = new lw9();
    public static final dz2 b = new dz2("featureVersion", uq1.p(zi8.h(p39.class, new a39(1))));
    public static final dz2 c = new dz2("errorCode", uq1.p(zi8.h(p39.class, new a39(2))));
    public static final dz2 d = new dz2("isColdCall", uq1.p(zi8.h(p39.class, new a39(3))));
    public static final dz2 e = new dz2("inputSize", uq1.p(zi8.h(p39.class, new a39(4))));
    public static final dz2 f = new dz2("outputSize", uq1.p(zi8.h(p39.class, new a39(5))));
    public static final dz2 g = new dz2("latencyMs", uq1.p(zi8.h(p39.class, new a39(6))));
    public static final dz2 h = new dz2("firstTokenLatencyMs", uq1.p(zi8.h(p39.class, new a39(7))));
    public static final dz2 i = new dz2("aicoreErrorCode", uq1.p(zi8.h(p39.class, new a39(9))));
    public static final dz2 j = new dz2("aicoreErrorType", uq1.p(zi8.h(p39.class, new a39(10))));

    @Override // defpackage.vr2
    public final void a(Object obj, Object obj2) {
        maa maaVar = (maa) obj;
        x85 x85Var = (x85) obj2;
        x85Var.a(b, null);
        x85Var.a(c, maaVar.a);
        x85Var.a(d, null);
        x85Var.a(e, null);
        x85Var.a(f, maaVar.b);
        x85Var.a(g, maaVar.c);
        x85Var.a(h, maaVar.d);
        x85Var.a(i, null);
        x85Var.a(j, null);
    }
}
