package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class h09 implements le4 {
    public static final Object X = new Object();
    public static final uu8 Y = new uu8(1, o29.class);
    public static final boolean Z;
    public static final x89 a0;
    public volatile Object U;
    public volatile xz8 V;
    public volatile e09 W;

    static {
        boolean z;
        x89 zz8Var;
        try {
            z = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
        } catch (SecurityException unused) {
            z = false;
        }
        Z = z;
        String property = System.getProperty("java.runtime.name", "");
        if (property == null || property.contains("Android")) {
            try {
                zz8Var = new d09();
            } catch (Error | Exception unused2) {
                zz8Var = new zz8();
            }
        } else {
            zz8Var = new zz8();
        }
        a0 = zz8Var;
    }

    public final void c(e09 e09Var) {
        e09Var.a = null;
        while (true) {
            e09 e09Var2 = this.W;
            if (e09Var2 != e09.c) {
                e09 e09Var3 = null;
                while (e09Var2 != null) {
                    e09 e09Var4 = e09Var2.b;
                    if (e09Var2.a != null) {
                        e09Var3 = e09Var2;
                    } else if (e09Var3 != null) {
                        e09Var3.b = e09Var4;
                        if (e09Var3.a == null) {
                        }
                    } else if (!a0.f(this, e09Var2, e09Var4)) {
                    }
                    e09Var2 = e09Var4;
                }
                return;
            }
            return;
        }
    }

    public abstract Throwable d();
}
