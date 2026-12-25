package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class on3 {
    public static final cr1 a = new cr1("call-context");
    public static final pu b;

    static {
        sj7 sj7VarD;
        pb1 pb1VarA = m26.a(fn3.class);
        try {
            sj7VarD = m26.d(fn3.class, s34.c);
        } catch (Throwable unused) {
            sj7VarD = null;
        }
        b = new pu("client-config", new pj7(pb1VarA, false, sj7VarD));
    }
}
