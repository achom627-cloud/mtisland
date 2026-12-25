package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class oe9 implements w85 {
    public static final oe9 a = new oe9();
    public static final dz2 b = new dz2("imageFormat", uq1.p(zi8.g(py8.class, new ay8(1))));
    public static final dz2 c = new dz2("originalImageSize", uq1.p(zi8.g(py8.class, new ay8(2))));
    public static final dz2 d = new dz2("compressedImageSize", uq1.p(zi8.g(py8.class, new ay8(3))));
    public static final dz2 e = new dz2("isOdmlImage", uq1.p(zi8.g(py8.class, new ay8(4))));

    @Override // defpackage.vr2
    public final void a(Object obj, Object obj2) {
        ru9 ru9Var = (ru9) obj;
        x85 x85Var = (x85) obj2;
        x85Var.a(b, ru9Var.a);
        x85Var.a(c, ru9Var.b);
        x85Var.a(d, null);
        x85Var.a(e, null);
    }
}
