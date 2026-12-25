package defpackage;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class f78 extends h68 {
    private static final ConcurrentMap zzd = new ConcurrentHashMap();
    private int zzb;
    protected f88 zzc;

    public f78() {
        this.zza = 0;
        this.zzb = -1;
        this.zzc = f88.f;
    }

    public static z68 c(Class cls) {
        ConcurrentMap concurrentMap = zzd;
        Object obj = concurrentMap.get(cls);
        if (obj == null) {
            d(cls);
            obj = concurrentMap.get(cls);
        }
        if (obj == null) {
            ev2.r("Default instance cannot be null.");
            return null;
        }
        if (obj instanceof z68) {
            return (z68) obj;
        }
        z68 z68Var = new z68((f78) obj);
        return concurrentMap.replace(cls, obj, z68Var) ? z68Var : (z68) concurrentMap.get(cls);
    }

    public static f78 d(Class cls) {
        ConcurrentMap concurrentMap = zzd;
        Object obj = concurrentMap.get(cls);
        if (obj == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                obj = concurrentMap.get(cls);
            } catch (ClassNotFoundException e) {
                throw new IllegalStateException("Class initialization cannot fail.", e);
            }
        }
        if (obj == null) {
            obj = (f78) ((f78) p88.a(cls)).h(6, null);
            if (obj == null) {
                throw new IllegalStateException();
            }
            concurrentMap.put(cls, obj);
        }
        return obj instanceof f78 ? (f78) obj : ((z68) obj).a;
    }

    public static void e(Class cls, f78 f78Var) {
        f78Var.k();
        zzd.put(cls, f78Var);
    }

    public static Object f(Method method, f78 f78Var, Object... objArr) {
        try {
            return method.invoke(f78Var, objArr);
        } catch (IllegalAccessException e) {
            e83.p("Couldn't use Java reflection to implement protocol message reflection.", e);
            return null;
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            e83.p("Unexpected exception thrown by generated accessor method.", cause);
            return null;
        }
    }

    public static final boolean i(f78 f78Var, boolean z) {
        Object objH = f78Var.h(1, null);
        if (objH != null) {
            if (objH instanceof Byte) {
                byte bByteValue = ((Byte) objH).byteValue();
                if (bByteValue != 1) {
                    if (bByteValue == 0) {
                        return false;
                    }
                }
            }
            boolean zC = w78.b.a(f78Var.getClass()).c(f78Var);
            if (z) {
                f78Var.h(2, true == zC ? f78Var : null);
            }
            return zC;
        }
        return true;
    }

    @Override // defpackage.h68
    public final int b(z78 z78Var) {
        int iG;
        int iG2;
        if (j()) {
            if (z78Var == null) {
                iG2 = w78.b.a(getClass()).g(this);
            } else {
                iG2 = z78Var.g(this);
            }
            if (iG2 >= 0) {
                return iG2;
            }
            ev2.r(kq5.l(iG2, "serialized size must be non-negative, was ", new StringBuilder(String.valueOf(iG2).length() + 42)));
            return 0;
        }
        int i = this.zzb & Integer.MAX_VALUE;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        if (z78Var == null) {
            iG = w78.b.a(getClass()).g(this);
        } else {
            iG = z78Var.g(this);
        }
        m(iG);
        return iG;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return w78.b.a(getClass()).a(this, (f78) obj);
    }

    public final void g(vp vpVar) {
        z78 z78VarA = w78.b.a(getClass());
        th7 th7Var = (th7) vpVar.d;
        if (th7Var == null) {
            th7Var = new th7(vpVar);
        }
        z78VarA.h(this, th7Var);
    }

    public abstract Object h(int i, f78 f78Var);

    public final int hashCode() {
        if (j()) {
            return w78.b.a(getClass()).b(this);
        }
        int i = this.zza;
        if (i != 0) {
            return i;
        }
        int iB = w78.b.a(getClass()).b(this);
        this.zza = iB;
        return iB;
    }

    public final boolean j() {
        return this.zzb < 0;
    }

    public final void k() {
        this.zzb &= Integer.MAX_VALUE;
    }

    public final y68 l() {
        return (y68) h(5, null);
    }

    public final void m(int i) {
        if (i >= 0) {
            this.zzb = i | (this.zzb & Integer.MIN_VALUE);
        } else {
            ev2.r(kq5.l(i, "serialized size must be non-negative, was ", new StringBuilder(String.valueOf(i).length() + 42)));
        }
    }

    public final String toString() {
        String string = super.toString();
        char[] cArr = t78.a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(string);
        t78.b(this, sb, 0);
        return sb.toString();
    }
}
