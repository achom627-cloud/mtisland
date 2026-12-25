package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ud4 {
    public static final sd4 a;
    public static final sd4 b;

    static {
        xw5 xw5Var = xw5.c;
        sd4 sd4Var = null;
        try {
            sd4Var = (sd4) Class.forName("androidx.datastore.preferences.protobuf.ListFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = sd4Var;
        b = new sd4();
    }
}
