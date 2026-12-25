package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ul4 {
    public static final sl4 a;
    public static final sl4 b;

    static {
        Class cls = mb.a;
        sl4 sl4Var = null;
        try {
            sl4Var = (sl4) Class.forName("com.google.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = sl4Var;
        b = new sl4();
    }
}
