package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class el4 implements uq4 {
    public uq4[] a;

    @Override // defpackage.uq4
    public final tz5 a(Class cls) {
        for (uq4 uq4Var : this.a) {
            if (uq4Var.b(cls)) {
                return uq4Var.a(cls);
            }
        }
        b66.o("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override // defpackage.uq4
    public final boolean b(Class cls) {
        for (uq4 uq4Var : this.a) {
            if (uq4Var.b(cls)) {
                return true;
            }
        }
        return false;
    }
}
