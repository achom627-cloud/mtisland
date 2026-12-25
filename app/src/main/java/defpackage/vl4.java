package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class vl4 {
    public static final tl4 a;
    public static final tl4 b;

    static {
        xw5 xw5Var = xw5.c;
        tl4 tl4Var = null;
        try {
            tl4Var = (tl4) Class.forName("androidx.datastore.preferences.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = tl4Var;
        b = new tl4();
    }
}
