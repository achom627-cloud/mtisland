package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class fl4 implements vq4 {
    public vq4[] a;

    @Override // defpackage.vq4
    public final uz5 a(Class cls) {
        for (vq4 vq4Var : this.a) {
            if (vq4Var.b(cls)) {
                return vq4Var.a(cls);
            }
        }
        b66.o("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override // defpackage.vq4
    public final boolean b(Class cls) {
        for (vq4 vq4Var : this.a) {
            if (vq4Var.b(cls)) {
                return true;
            }
        }
        return false;
    }
}
