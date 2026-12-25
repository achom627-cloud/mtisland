package defpackage;

import java.lang.reflect.Field;
import java.security.PrivilegedExceptionAction;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class gt8 extends s79 {
    public static final Unsafe c;
    public static final long d;
    public static final long e;
    public static final long f;
    public static final long g;
    public static final long h;

    static {
        Unsafe unsafeL;
        try {
            try {
                unsafeL = Unsafe.getUnsafe();
            } catch (SecurityException unused) {
                try {
                    unsafeL = (Unsafe) Class.forName("java.security.AccessController").getMethod("doPrivileged", PrivilegedExceptionAction.class).invoke(null, new tt8(0));
                } catch (Exception unused2) {
                    unsafeL = l();
                    Unsafe unsafe = unsafeL;
                }
            }
            try {
                e = unsafeL.objectFieldOffset(kt8.class.getDeclaredField("W"));
                d = unsafeL.objectFieldOffset(kt8.class.getDeclaredField("V"));
                f = unsafeL.objectFieldOffset(kt8.class.getDeclaredField("U"));
                g = unsafeL.objectFieldOffset(ht8.class.getDeclaredField("a"));
                h = unsafeL.objectFieldOffset(ht8.class.getDeclaredField("b"));
                c = unsafeL;
            } catch (NoSuchFieldException e2) {
                e83.r(e2);
            }
        } catch (Exception e3) {
            e83.p("Could not initialize intrinsics", e3);
        }
    }

    public static /* synthetic */ Unsafe l() throws IllegalAccessException {
        for (Field field : Unsafe.class.getDeclaredFields()) {
            field.setAccessible(true);
            Object obj = field.get(null);
            if (Unsafe.class.isInstance(obj)) {
                return (Unsafe) Unsafe.class.cast(obj);
            }
        }
        throw new NoSuchFieldError("the Unsafe");
    }

    @Override // defpackage.s79
    public final ct8 e(kv8 kv8Var) {
        ct8 ct8Var;
        ct8 ct8Var2 = ct8.d;
        do {
            ct8Var = kv8Var.V;
            if (ct8Var2 == ct8Var) {
                break;
            }
        } while (!i(kv8Var, ct8Var, ct8Var2));
        return ct8Var;
    }

    @Override // defpackage.s79
    public final ht8 f(kv8 kv8Var) {
        ht8 ht8Var;
        ht8 ht8Var2 = ht8.c;
        do {
            ht8Var = kv8Var.W;
            if (ht8Var2 == ht8Var) {
                break;
            }
        } while (!k(kv8Var, ht8Var, ht8Var2));
        return ht8Var;
    }

    @Override // defpackage.s79
    public final void g(ht8 ht8Var, ht8 ht8Var2) {
        c.putObject(ht8Var, h, ht8Var2);
    }

    @Override // defpackage.s79
    public final void h(ht8 ht8Var, Thread thread) {
        c.putObject(ht8Var, g, thread);
    }

    @Override // defpackage.s79
    public final boolean i(kv8 kv8Var, ct8 ct8Var, ct8 ct8Var2) {
        return qt8.a(c, kv8Var, d, ct8Var, ct8Var2);
    }

    @Override // defpackage.s79
    public final boolean j(kt8 kt8Var, Object obj, Object obj2) {
        return qt8.a(c, kt8Var, f, obj, obj2);
    }

    @Override // defpackage.s79
    public final boolean k(kt8 kt8Var, ht8 ht8Var, ht8 ht8Var2) {
        return qt8.a(c, kt8Var, e, ht8Var, ht8Var2);
    }
}
