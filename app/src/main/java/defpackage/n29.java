package defpackage;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class n29 extends hy8 {
    private static final Map zzb = new ConcurrentHashMap();
    protected z89 zzc;
    private int zzd;

    public n29() {
        this.zza = 0;
        this.zzd = -1;
        this.zzc = z89.f;
    }

    public static void f(Class cls, n29 n29Var) {
        n29Var.e();
        zzb.put(cls, n29Var);
    }

    public static final boolean i(n29 n29Var, boolean z) {
        byte bByteValue = ((Byte) n29Var.j(1)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        boolean zG = p69.b.a(n29Var.getClass()).g(n29Var);
        if (z) {
            n29Var.j(2);
        }
        return zG;
    }

    public static n29 m(Class cls) {
        Map map = zzb;
        n29 n29Var = (n29) map.get(cls);
        if (n29Var == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                n29Var = (n29) map.get(cls);
            } catch (ClassNotFoundException e) {
                throw new IllegalStateException("Class initialization cannot fail.", e);
            }
        }
        if (n29Var != null) {
            return n29Var;
        }
        n29 n29Var2 = (n29) ((n29) t99.c(cls)).j(6);
        if (n29Var2 == null) {
            throw new IllegalStateException();
        }
        map.put(cls, n29Var2);
        return n29Var2;
    }

    public static Object n(Method method, n29 n29Var, Object... objArr) {
        try {
            return method.invoke(n29Var, objArr);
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

    @Override // defpackage.hy8
    public final void a(vp vpVar) {
        e79 e79VarA = p69.b.a(getClass());
        zw7 zw7Var = (zw7) vpVar.d;
        if (zw7Var == null) {
            zw7Var = new zw7(vpVar);
        }
        e79VarA.c(this, zw7Var);
    }

    @Override // defpackage.hy8
    public final int c(e79 e79Var) {
        if (h()) {
            int iH = e79Var.h(this);
            if (iH >= 0) {
                return iH;
            }
            ev2.r(kq5.n("serialized size must be non-negative, was ", iH));
            return 0;
        }
        int i = this.zzd & Integer.MAX_VALUE;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int iH2 = e79Var.h(this);
        if (iH2 >= 0) {
            this.zzd = (this.zzd & Integer.MIN_VALUE) | iH2;
            return iH2;
        }
        ev2.r(kq5.n("serialized size must be non-negative, was ", iH2));
        return 0;
    }

    @Override // defpackage.hy8
    public final int d() {
        if (h()) {
            int iH = p69.b.a(getClass()).h(this);
            if (iH >= 0) {
                return iH;
            }
            ev2.r(kq5.n("serialized size must be non-negative, was ", iH));
            return 0;
        }
        int i = this.zzd & Integer.MAX_VALUE;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int iH2 = p69.b.a(getClass()).h(this);
        if (iH2 >= 0) {
            this.zzd = (this.zzd & Integer.MIN_VALUE) | iH2;
            return iH2;
        }
        ev2.r(kq5.n("serialized size must be non-negative, was ", iH2));
        return 0;
    }

    public final void e() {
        this.zzd &= Integer.MAX_VALUE;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return p69.b.a(getClass()).e(this, (n29) obj);
    }

    public final void g() {
        this.zzd = (this.zzd & Integer.MIN_VALUE) | Integer.MAX_VALUE;
    }

    public final boolean h() {
        return (this.zzd & Integer.MIN_VALUE) != 0;
    }

    public final int hashCode() {
        if (h()) {
            return p69.b.a(getClass()).f(this);
        }
        int i = this.zza;
        if (i != 0) {
            return i;
        }
        int iF = p69.b.a(getClass()).f(this);
        this.zza = iF;
        return iF;
    }

    public abstract Object j(int i);

    public final b29 k() {
        return (b29) j(5);
    }

    public final b29 l() {
        b29 b29Var = (b29) j(5);
        n29 n29Var = b29Var.U;
        if (!n29Var.getClass().isInstance(this)) {
            ev2.o("mergeFrom(MessageLite) can only merge messages of the same type.");
            return null;
        }
        if (!n29Var.equals(this)) {
            if (!b29Var.V.h()) {
                n29 n29Var2 = (n29) b29Var.U.j(4);
                p69.b.a(n29Var2.getClass()).b(n29Var2, b29Var.V);
                b29Var.V = n29Var2;
            }
            n29 n29Var3 = b29Var.V;
            p69.b.a(n29Var3.getClass()).b(n29Var3, this);
        }
        return b29Var;
    }

    public final String toString() {
        String string = super.toString();
        char[] cArr = x59.a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(string);
        x59.c(this, sb, 0);
        return sb.toString();
    }
}
