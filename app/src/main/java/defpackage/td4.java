package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class td4 {
    public static final rd4 a;
    public static final rd4 b;

    static {
        Class cls = mb.a;
        rd4 rd4Var = null;
        try {
            rd4Var = (rd4) Class.forName("com.google.protobuf.ListFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = rd4Var;
        b = new rd4();
    }
}
