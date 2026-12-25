package defpackage;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ib3 extends o0 {
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    private static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    static final int UNINITIALIZED_HASH_CODE = 0;
    static final int UNINITIALIZED_SERIALIZED_SIZE = Integer.MAX_VALUE;
    private static Map<Object, ib3> defaultInstanceMap = new ConcurrentHashMap();
    private int memoizedSerializedSize;
    protected wm7 unknownFields;

    public ib3() {
        this.memoizedHashCode = 0;
        this.memoizedSerializedSize = -1;
        this.unknownFields = wm7.f;
    }

    public static ib3 d(Class cls) {
        ib3 ib3Var = defaultInstanceMap.get(cls);
        if (ib3Var == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                ib3Var = defaultInstanceMap.get(cls);
            } catch (ClassNotFoundException e) {
                throw new IllegalStateException("Class initialization cannot fail.", e);
            }
        }
        if (ib3Var != null) {
            return ib3Var;
        }
        ib3 ib3Var2 = (ib3) ((ib3) un7.d(cls)).c(6);
        if (ib3Var2 == null) {
            throw new IllegalStateException();
        }
        defaultInstanceMap.put(cls, ib3Var2);
        return ib3Var2;
    }

    public static Object e(Method method, ib3 ib3Var, Object... objArr) {
        try {
            return method.invoke(ib3Var, objArr);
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

    public static final boolean f(ib3 ib3Var, boolean z) {
        byte bByteValue = ((Byte) ib3Var.c(1)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        xw5 xw5Var = xw5.c;
        xw5Var.getClass();
        boolean zC = xw5Var.a(ib3Var.getClass()).c(ib3Var);
        if (z) {
            ib3Var.c(2);
        }
        return zC;
    }

    public static void j(Class cls, ib3 ib3Var) {
        ib3Var.h();
        defaultInstanceMap.put(cls, ib3Var);
    }

    @Override // defpackage.o0
    public final int a(xb6 xb6Var) {
        int iF;
        int iF2;
        if (g()) {
            if (xb6Var == null) {
                xw5 xw5Var = xw5.c;
                xw5Var.getClass();
                iF2 = xw5Var.a(getClass()).f(this);
            } else {
                iF2 = xb6Var.f(this);
            }
            if (iF2 >= 0) {
                return iF2;
            }
            ev2.r(kq5.n("serialized size must be non-negative, was ", iF2));
            return 0;
        }
        int i = this.memoizedSerializedSize;
        if ((i & Integer.MAX_VALUE) != Integer.MAX_VALUE) {
            return i & Integer.MAX_VALUE;
        }
        if (xb6Var == null) {
            xw5 xw5Var2 = xw5.c;
            xw5Var2.getClass();
            iF = xw5Var2.a(getClass()).f(this);
        } else {
            iF = xb6Var.f(this);
        }
        k(iF);
        return iF;
    }

    @Override // defpackage.o0
    public final void b(re1 re1Var) {
        xw5 xw5Var = xw5.c;
        xw5Var.getClass();
        xb6 xb6VarA = xw5Var.a(getClass());
        i36 i36Var = re1Var.a;
        if (i36Var == null) {
            i36Var = new i36(re1Var);
        }
        xb6VarA.h(this, i36Var);
    }

    public abstract Object c(int i);

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        xw5 xw5Var = xw5.c;
        xw5Var.getClass();
        return xw5Var.a(getClass()).i(this, (ib3) obj);
    }

    public final boolean g() {
        return (this.memoizedSerializedSize & MUTABLE_FLAG_MASK) != 0;
    }

    public final void h() {
        this.memoizedSerializedSize &= Integer.MAX_VALUE;
    }

    public final int hashCode() {
        if (g()) {
            xw5 xw5Var = xw5.c;
            xw5Var.getClass();
            return xw5Var.a(getClass()).e(this);
        }
        if (this.memoizedHashCode == 0) {
            xw5 xw5Var2 = xw5.c;
            xw5Var2.getClass();
            this.memoizedHashCode = xw5Var2.a(getClass()).e(this);
        }
        return this.memoizedHashCode;
    }

    public final ib3 i() {
        return (ib3) c(4);
    }

    public final void k(int i) {
        if (i < 0) {
            ev2.r(kq5.n("serialized size must be non-negative, was ", i));
        } else {
            this.memoizedSerializedSize = (i & Integer.MAX_VALUE) | (this.memoizedSerializedSize & MUTABLE_FLAG_MASK);
        }
    }

    public final String toString() {
        String string = super.toString();
        char[] cArr = xq4.a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(string);
        xq4.c(this, sb, 0);
        return sb.toString();
    }
}
