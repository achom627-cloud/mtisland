package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class pl0 implements o43 {
    public static final pl0 a = new pl0();
    public static Boolean b;

    @Override // defpackage.o43
    public final boolean b() {
        Boolean bool = b;
        if (bool != null) {
            return bool.booleanValue();
        }
        throw uq1.f("canFocus is read before it is written");
    }

    @Override // defpackage.o43
    public final void c(boolean z) {
        b = Boolean.valueOf(z);
    }
}
