package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class sx2 {
    public static final qx2 a = new qx2();
    public static final qx2 b;

    static {
        Class cls = mb.a;
        qx2 qx2Var = null;
        try {
            qx2Var = (qx2) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = qx2Var;
    }
}
