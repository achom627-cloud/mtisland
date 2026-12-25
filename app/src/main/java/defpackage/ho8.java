package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ho8 {
    public static final ThreadLocal c = new ThreadLocal();
    public final z68 a;
    public final h68 b;

    public ho8(h68 h68Var) {
        c89.n(h68Var, "defaultInstance cannot be null");
        this.b = h68Var;
        this.a = (z68) ((f78) h68Var).h(7, null);
    }
}
