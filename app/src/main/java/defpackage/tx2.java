package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class tx2 {
    public static final rx2 a = new rx2();
    public static final rx2 b;

    static {
        xw5 xw5Var = xw5.c;
        rx2 rx2Var = null;
        try {
            rx2Var = (rx2) Class.forName("androidx.datastore.preferences.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = rx2Var;
    }
}
