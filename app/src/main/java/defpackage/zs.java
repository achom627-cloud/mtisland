package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class zs {
    public static final int a;

    static {
        Object g66Var;
        try {
            String property = System.getProperty("kotlinx.serialization.json.pool.size");
            g66Var = property != null ? y27.u(property) : null;
        } catch (Throwable th) {
            g66Var = new g66(th);
        }
        Integer num = (Integer) (g66Var instanceof g66 ? null : g66Var);
        a = num != null ? num.intValue() : 2097152;
    }
}
