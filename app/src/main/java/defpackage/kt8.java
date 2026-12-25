package defpackage;

import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class kt8 implements xu8 {
    public static final Object X = new Object();
    public static final uu8 Y = new uu8(0, kv8.class);
    public static final boolean Z;
    public static final s79 a0;
    public volatile Object U;
    public volatile ct8 V;
    public volatile ht8 W;

    static {
        s79 ft8Var;
        Throwable th;
        Throwable th2;
        boolean z = false;
        try {
            z = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
        } catch (SecurityException unused) {
        }
        Z = z;
        String property = System.getProperty("java.runtime.name", "");
        Throwable th3 = null;
        if (property == null || property.contains("Android")) {
            try {
                ft8Var = new gt8();
            } catch (Error | Exception e) {
                try {
                    ft8Var = new et8();
                } catch (Error | Exception e2) {
                    th3 = e2;
                    ft8Var = new ft8();
                }
                th = th3;
                th2 = e;
            }
        } else {
            try {
                ft8Var = new et8();
            } catch (NoClassDefFoundError unused2) {
                ft8Var = new ft8();
            }
        }
        th = null;
        th2 = null;
        a0 = ft8Var;
        if (th != null) {
            uu8 uu8Var = Y;
            Logger loggerA = uu8Var.a();
            Level level = Level.SEVERE;
            loggerA.logp(level, "com.google.common.util.concurrent.AbstractFutureState", "<clinit>", "UnsafeAtomicHelper is broken!", th2);
            uu8Var.a().logp(level, "com.google.common.util.concurrent.AbstractFutureState", "<clinit>", "AtomicReferenceFieldUpdaterAtomicHelper is broken!", th);
        }
    }

    public final void c(ht8 ht8Var) {
        ht8Var.a = null;
        while (true) {
            ht8 ht8Var2 = this.W;
            if (ht8Var2 != ht8.c) {
                ht8 ht8Var3 = null;
                while (ht8Var2 != null) {
                    ht8 ht8Var4 = ht8Var2.b;
                    if (ht8Var2.a != null) {
                        ht8Var3 = ht8Var2;
                    } else if (ht8Var3 != null) {
                        ht8Var3.b = ht8Var4;
                        if (ht8Var3.a == null) {
                        }
                    } else if (!a0.k(this, ht8Var2, ht8Var4)) {
                    }
                    ht8Var2 = ht8Var4;
                }
                return;
            }
            return;
        }
    }

    public abstract Throwable d();
}
