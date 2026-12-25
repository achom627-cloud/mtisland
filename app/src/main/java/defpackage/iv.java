package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class iv implements w85 {
    public static final iv a = new iv();
    public static final dz2 b = dz2.c("requestTimeMs");
    public static final dz2 c = dz2.c("requestUptimeMs");
    public static final dz2 d = dz2.c("clientInfo");
    public static final dz2 e = dz2.c("logSource");
    public static final dz2 f = dz2.c("logSourceName");
    public static final dz2 g = dz2.c("logEvent");
    public static final dz2 h = dz2.c("qosTier");

    @Override // defpackage.vr2
    public final void a(Object obj, Object obj2) {
        yf4 yf4Var = (yf4) obj;
        x85 x85Var = (x85) obj2;
        x85Var.d(b, ((ww) yf4Var).a);
        ww wwVar = (ww) yf4Var;
        x85Var.d(c, wwVar.b);
        x85Var.a(d, wwVar.c);
        x85Var.a(e, wwVar.d);
        x85Var.a(f, wwVar.e);
        x85Var.a(g, wwVar.f);
        x85Var.a(h, oy5.U);
    }
}
