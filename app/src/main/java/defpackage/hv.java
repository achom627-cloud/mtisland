package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class hv implements w85 {
    public static final hv a = new hv();
    public static final dz2 b = dz2.c("eventTimeMs");
    public static final dz2 c = dz2.c("eventCode");
    public static final dz2 d = dz2.c("eventUptimeMs");
    public static final dz2 e = dz2.c("sourceExtension");
    public static final dz2 f = dz2.c("sourceExtensionJsonProto3");
    public static final dz2 g = dz2.c("timezoneOffsetSeconds");
    public static final dz2 h = dz2.c("networkConnectionInfo");

    @Override // defpackage.vr2
    public final void a(Object obj, Object obj2) {
        vf4 vf4Var = (vf4) obj;
        x85 x85Var = (x85) obj2;
        x85Var.d(b, ((vw) vf4Var).a);
        vw vwVar = (vw) vf4Var;
        x85Var.a(c, vwVar.b);
        x85Var.d(d, vwVar.c);
        x85Var.a(e, vwVar.d);
        x85Var.a(f, vwVar.e);
        x85Var.d(g, vwVar.f);
        x85Var.a(h, vwVar.g);
    }
}
