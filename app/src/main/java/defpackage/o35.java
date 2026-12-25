package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class o35 {
    public static final m35 a;
    public static final m35 b;

    static {
        xw5 xw5Var = xw5.c;
        m35 m35Var = null;
        try {
            m35Var = (m35) Class.forName("androidx.datastore.preferences.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = m35Var;
        b = new m35();
    }
}
