package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public interface ju4 extends lu4 {
    @Override // defpackage.lu4
    default Object a(n93 n93Var, Object obj) {
        return n93Var.k(obj, this);
    }

    @Override // defpackage.lu4
    default boolean b(z83 z83Var) {
        return ((Boolean) z83Var.n(this)).booleanValue();
    }
}
