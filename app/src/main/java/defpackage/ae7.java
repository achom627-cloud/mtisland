package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ae7 {
    public static final ThreadLocal a = new ThreadLocal();

    public static gv2 a() {
        ThreadLocal threadLocal = a;
        gv2 gv2Var = (gv2) threadLocal.get();
        if (gv2Var != null) {
            return gv2Var;
        }
        t40 t40Var = new t40(Thread.currentThread());
        threadLocal.set(t40Var);
        return t40Var;
    }
}
