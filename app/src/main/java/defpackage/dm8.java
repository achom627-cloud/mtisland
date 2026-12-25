package defpackage;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class dm8 implements xj8 {
    public static final Logger b = Logger.getLogger(dm8.class.getName());
    public static final Constructor c;
    public static final Method d;
    public static final RuntimeException e;
    public static final Object[] f;
    public final Object a;

    static {
        Throwable th;
        Method method;
        Method method2;
        Constructor<?> constructor;
        try {
            Class<?> cls = Class.forName("java.util.concurrent.atomic.LongAdder");
            method2 = cls.getMethod("add", Long.TYPE);
            try {
                cls.getMethod("sum", null);
                Constructor<?>[] constructors = cls.getConstructors();
                int length = constructors.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        constructor = null;
                        break;
                    }
                    constructor = constructors[i];
                    if (constructor.getParameterTypes().length == 0) {
                        break;
                    } else {
                        i++;
                    }
                }
                th = null;
            } catch (Throwable th2) {
                th = th2;
                method = method2;
                b.logp(Level.FINE, "io.grpc.internal.ReflectionLongAdderCounter", "<clinit>", "LongAdder can not be found via reflection, this is normal for JDK7 and below", th);
                method2 = method;
                constructor = null;
            }
        } catch (Throwable th3) {
            th = th3;
            method = null;
        }
        if (th != null || constructor == null) {
            c = null;
            d = null;
            e = new RuntimeException(th);
        } else {
            c = constructor;
            d = method2;
            e = null;
        }
        f = new Object[]{1L};
    }

    public dm8() {
        RuntimeException runtimeException = e;
        if (runtimeException != null) {
            throw runtimeException;
        }
        try {
            this.a = c.newInstance(null);
        } catch (IllegalAccessException e2) {
            e83.r(e2);
            throw null;
        } catch (InstantiationException e3) {
            e83.r(e3);
            throw null;
        } catch (InvocationTargetException e4) {
            e83.r(e4);
            throw null;
        }
    }

    @Override // defpackage.xj8
    public final void zza() {
        try {
            d.invoke(this.a, f);
        } catch (IllegalAccessException e2) {
            e83.r(e2);
        } catch (InvocationTargetException e3) {
            e83.r(e3);
        }
    }
}
