package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class gy9 implements w85 {
    public static final gy9 a = new gy9();
    public static final dz2 b = new dz2("locales", uq1.p(zi8.h(p39.class, new a39(1))));
    public static final dz2 c = new dz2("preferredModes", uq1.p(zi8.h(p39.class, new a39(2))));
    public static final dz2 d = new dz2("selectedMode", uq1.p(zi8.h(p39.class, new a39(3))));

    @Override // defpackage.vr2
    public final void a(Object obj, Object obj2) {
        p48 p48Var = (p48) obj;
        x85 x85Var = (x85) obj2;
        x85Var.a(b, p48Var.a);
        x85Var.a(c, p48Var.b);
        x85Var.a(d, null);
    }
}
