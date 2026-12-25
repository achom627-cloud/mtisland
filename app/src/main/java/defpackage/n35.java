package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class n35 {
    public static final l35 a;
    public static final l35 b;

    static {
        Class cls = mb.a;
        l35 l35Var = null;
        try {
            l35Var = (l35) Class.forName("com.google.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = l35Var;
        b = new l35();
    }
}
