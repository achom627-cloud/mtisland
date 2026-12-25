package defpackage;

import java.lang.reflect.Field;
import java.security.PrivilegedExceptionAction;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class d09 extends x89 {
    public static final Unsafe b;
    public static final long c;
    public static final long d;
    public static final long e;
    public static final long f;
    public static final long g;

    static {
        Unsafe unsafeK;
        try {
            try {
                unsafeK = Unsafe.getUnsafe();
            } catch (SecurityException unused) {
                try {
                    unsafeK = (Unsafe) Class.forName("java.security.AccessController").getMethod("doPrivileged", PrivilegedExceptionAction.class).invoke(null, tt8.b);
                } catch (Exception unused2) {
                    unsafeK = k();
                    Unsafe unsafe = unsafeK;
                }
            }
            try {
                d = unsafeK.objectFieldOffset(h09.class.getDeclaredField("W"));
                c = unsafeK.objectFieldOffset(h09.class.getDeclaredField("V"));
                e = unsafeK.objectFieldOffset(h09.class.getDeclaredField("U"));
                f = unsafeK.objectFieldOffset(e09.class.getDeclaredField("a"));
                g = unsafeK.objectFieldOffset(e09.class.getDeclaredField("b"));
                b = unsafeK;
            } catch (NoSuchFieldException e2) {
                e83.r(e2);
            }
        } catch (Exception e3) {
            e83.p("Could not initialize intrinsics", e3);
        }
    }

    public static /* synthetic */ Unsafe k() throws IllegalAccessException {
        for (Field field : Unsafe.class.getDeclaredFields()) {
            field.setAccessible(true);
            Object obj = field.get(null);
            if (Unsafe.class.isInstance(obj)) {
                return (Unsafe) Unsafe.class.cast(obj);
            }
        }
        throw new NoSuchFieldError("the Unsafe");
    }

    @Override // defpackage.x89
    public final void d(e09 e09Var, Thread thread) {
        b.putObject(e09Var, f, thread);
    }

    @Override // defpackage.x89
    public final void e(e09 e09Var, e09 e09Var2) {
        b.putObject(e09Var, g, e09Var2);
    }

    @Override // defpackage.x89
    public final boolean f(h09 h09Var, e09 e09Var, e09 e09Var2) {
        return b09.a(b, h09Var, d, e09Var, e09Var2);
    }

    @Override // defpackage.x89
    public final boolean g(h09 h09Var, xz8 xz8Var, xz8 xz8Var2) {
        return c09.a(b, h09Var, c, xz8Var, xz8Var2);
    }

    @Override // defpackage.x89
    public final e09 h(o29 o29Var) {
        e09 e09Var;
        e09 e09Var2 = e09.c;
        do {
            e09Var = o29Var.W;
            if (e09Var2 == e09Var) {
                break;
            }
        } while (!f(o29Var, e09Var, e09Var2));
        return e09Var;
    }

    @Override // defpackage.x89
    public final xz8 i(o29 o29Var) {
        xz8 xz8Var;
        xz8 xz8Var2 = xz8.d;
        do {
            xz8Var = o29Var.V;
            if (xz8Var2 == xz8Var) {
                break;
            }
        } while (!g(o29Var, xz8Var, xz8Var2));
        return xz8Var;
    }

    @Override // defpackage.x89
    public final boolean j(h09 h09Var, Object obj, Object obj2) {
        return a09.a(b, h09Var, e, obj, obj2);
    }
}
