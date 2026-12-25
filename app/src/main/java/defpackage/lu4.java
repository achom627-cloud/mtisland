package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public interface lu4 {
    Object a(n93 n93Var, Object obj);

    boolean b(z83 z83Var);

    default lu4 c(lu4 lu4Var) {
        return lu4Var == iu4.b ? this : new sh1(this, lu4Var);
    }
}
