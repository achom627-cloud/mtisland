package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class f92 {
    public static final mb2 a;

    static {
        String property;
        mb2 mb2Var;
        int i = m77.a;
        try {
            property = System.getProperty("kotlinx.coroutines.main.delay");
        } catch (SecurityException unused) {
            property = null;
        }
        if (property != null ? Boolean.parseBoolean(property) : false) {
            da2 da2Var = af2.a;
            ei3 ei3Var = yj4.a;
            ei3 ei3Var2 = ei3Var.Z;
            mb2Var = ei3Var;
            if (ei3Var == null) {
                mb2Var = e92.f0;
            }
        } else {
            mb2Var = e92.f0;
        }
        a = mb2Var;
    }
}
