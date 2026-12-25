package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public interface xn8 {
    public static final xn8 a;

    static {
        xn8 uh8Var;
        try {
            Class.forName("java.time.Instant");
            uh8Var = new hj8();
        } catch (ClassNotFoundException unused) {
            uh8Var = new uh8();
        }
        a = uh8Var;
    }

    long zza();
}
