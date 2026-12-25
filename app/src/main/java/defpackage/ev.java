package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ev implements w85 {
    public static final ev a = new ev();
    public static final dz2 b = dz2.c("sdkVersion");
    public static final dz2 c = dz2.c("model");
    public static final dz2 d = dz2.c("hardware");
    public static final dz2 e = dz2.c("device");
    public static final dz2 f = dz2.c("product");
    public static final dz2 g = dz2.c("osBuild");
    public static final dz2 h = dz2.c("manufacturer");
    public static final dz2 i = dz2.c("fingerprint");
    public static final dz2 j = dz2.c("locale");
    public static final dz2 k = dz2.c("country");
    public static final dz2 l = dz2.c("mccMnc");
    public static final dz2 m = dz2.c("applicationBuild");

    @Override // defpackage.vr2
    public final void a(Object obj, Object obj2) {
        dc dcVar = (dc) obj;
        x85 x85Var = (x85) obj2;
        x85Var.a(b, ((wv) dcVar).a);
        wv wvVar = (wv) dcVar;
        x85Var.a(c, wvVar.b);
        x85Var.a(d, wvVar.c);
        x85Var.a(e, wvVar.d);
        x85Var.a(f, wvVar.e);
        x85Var.a(g, wvVar.f);
        x85Var.a(h, wvVar.g);
        x85Var.a(i, wvVar.h);
        x85Var.a(j, wvVar.i);
        x85Var.a(k, wvVar.j);
        x85Var.a(l, wvVar.k);
        x85Var.a(m, wvVar.l);
    }
}
