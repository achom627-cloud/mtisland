package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class hb3 extends n0 {
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    private static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    static final int UNINITIALIZED_HASH_CODE = 0;
    static final int UNINITIALIZED_SERIALIZED_SIZE = Integer.MAX_VALUE;
    private static final Map<Class<?>, hb3> defaultInstanceMap = new ConcurrentHashMap();
    private int memoizedSerializedSize;
    protected vm7 unknownFields;

    public hb3() {
        this.memoizedHashCode = 0;
        this.memoizedSerializedSize = -1;
        this.unknownFields = vm7.f;
    }

    public static hb3 h(Class cls) {
        Map<Class<?>, hb3> map = defaultInstanceMap;
        hb3 hb3Var = map.get(cls);
        if (hb3Var == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                hb3Var = map.get(cls);
            } catch (ClassNotFoundException e) {
                throw new IllegalStateException("Class initialization cannot fail.", e);
            }
        }
        if (hb3Var != null) {
            return hb3Var;
        }
        hb3 hb3Var2 = (hb3) ((hb3) tn7.b(cls)).g(6);
        if (hb3Var2 == null) {
            throw new IllegalStateException();
        }
        map.put(cls, hb3Var2);
        return hb3Var2;
    }

    public static Object i(Method method, hb3 hb3Var, Object... objArr) {
        try {
            return method.invoke(hb3Var, objArr);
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

    public static final boolean j(hb3 hb3Var, boolean z) {
        byte bByteValue = ((Byte) hb3Var.g(1)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        ww5 ww5Var = ww5.c;
        ww5Var.getClass();
        boolean zC = ww5Var.a(hb3Var.getClass()).c(hb3Var);
        if (z) {
            hb3Var.g(2);
        }
        return zC;
    }

    public static hb3 n(hb3 hb3Var, InputStream inputStream) throws yz3 {
        oe1 oe1VarF = inputStream == null ? oe1.f(xy3.a, 0, 0, false) : new me1(inputStream);
        nx2 nx2VarA = nx2.a();
        hb3 hb3VarM = hb3Var.m();
        try {
            ww5 ww5Var = ww5.c;
            ww5Var.getClass();
            wb6 wb6VarA = ww5Var.a(hb3VarM.getClass());
            vz vzVar = (vz) oe1VarF.b;
            if (vzVar == null) {
                vzVar = new vz(oe1VarF);
            }
            wb6VarA.i(hb3VarM, vzVar, nx2VarA);
            wb6VarA.b(hb3VarM);
            if (j(hb3VarM, true)) {
                return hb3VarM;
            }
            throw new yz3(new hm7().getMessage());
        } catch (hm7 e) {
            throw new yz3(e.getMessage());
        } catch (yz3 e2) {
            if (e2.U) {
                throw new yz3(e2.getMessage(), e2);
            }
            throw e2;
        } catch (IOException e3) {
            if (e3.getCause() instanceof yz3) {
                throw ((yz3) e3.getCause());
            }
            throw new yz3(e3.getMessage(), e3);
        } catch (RuntimeException e4) {
            if (e4.getCause() instanceof yz3) {
                throw ((yz3) e4.getCause());
            }
            throw e4;
        }
    }

    public static hb3 o(hb3 hb3Var, byte[] bArr) throws yz3 {
        int length = bArr.length;
        nx2 nx2VarA = nx2.a();
        if (length != 0) {
            hb3 hb3VarM = hb3Var.m();
            try {
                ww5 ww5Var = ww5.c;
                ww5Var.getClass();
                wb6 wb6VarA = ww5Var.a(hb3VarM.getClass());
                qs qsVar = new qs();
                nx2VarA.getClass();
                wb6VarA.h(hb3VarM, bArr, 0, length, qsVar);
                wb6VarA.b(hb3VarM);
                hb3Var = hb3VarM;
            } catch (hm7 e) {
                throw new yz3(e.getMessage());
            } catch (IndexOutOfBoundsException unused) {
                throw yz3.g();
            } catch (yz3 e2) {
                if (e2.U) {
                    throw new yz3(e2.getMessage(), e2);
                }
                throw e2;
            } catch (IOException e3) {
                if (e3.getCause() instanceof yz3) {
                    throw ((yz3) e3.getCause());
                }
                throw new yz3(e3.getMessage(), e3);
            }
        }
        if (hb3Var == null || j(hb3Var, true)) {
            return hb3Var;
        }
        throw new yz3(new hm7().getMessage());
    }

    public static void p(Class cls, hb3 hb3Var) {
        hb3Var.l();
        defaultInstanceMap.put(cls, hb3Var);
    }

    @Override // defpackage.n0
    public final int b(wb6 wb6Var) {
        int iG;
        int iG2;
        if (k()) {
            if (wb6Var == null) {
                ww5 ww5Var = ww5.c;
                ww5Var.getClass();
                iG2 = ww5Var.a(getClass()).g(this);
            } else {
                iG2 = wb6Var.g(this);
            }
            if (iG2 >= 0) {
                return iG2;
            }
            ev2.r(kq5.n("serialized size must be non-negative, was ", iG2));
            return 0;
        }
        int i = this.memoizedSerializedSize;
        if ((i & Integer.MAX_VALUE) != Integer.MAX_VALUE) {
            return i & Integer.MAX_VALUE;
        }
        if (wb6Var == null) {
            ww5 ww5Var2 = ww5.c;
            ww5Var2.getClass();
            iG = ww5Var2.a(getClass()).g(this);
        } else {
            iG = wb6Var.g(this);
        }
        q(iG);
        return iG;
    }

    @Override // defpackage.n0
    public final void d(se1 se1Var) {
        ww5 ww5Var = ww5.c;
        ww5Var.getClass();
        wb6 wb6VarA = ww5Var.a(getClass());
        i86 i86Var = se1Var.a;
        if (i86Var == null) {
            i86Var = new i86(se1Var);
        }
        wb6VarA.e(this, i86Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ww5 ww5Var = ww5.c;
        ww5Var.getClass();
        return ww5Var.a(getClass()).j(this, (hb3) obj);
    }

    public final db3 f() {
        return (db3) g(5);
    }

    public abstract Object g(int i);

    public final int hashCode() {
        if (k()) {
            ww5 ww5Var = ww5.c;
            ww5Var.getClass();
            return ww5Var.a(getClass()).f(this);
        }
        if (this.memoizedHashCode == 0) {
            ww5 ww5Var2 = ww5.c;
            ww5Var2.getClass();
            this.memoizedHashCode = ww5Var2.a(getClass()).f(this);
        }
        return this.memoizedHashCode;
    }

    public final boolean k() {
        return (this.memoizedSerializedSize & MUTABLE_FLAG_MASK) != 0;
    }

    public final void l() {
        this.memoizedSerializedSize &= Integer.MAX_VALUE;
    }

    public final hb3 m() {
        return (hb3) g(4);
    }

    public final void q(int i) {
        if (i < 0) {
            ev2.r(kq5.n("serialized size must be non-negative, was ", i));
        } else {
            this.memoizedSerializedSize = (i & Integer.MAX_VALUE) | (this.memoizedSerializedSize & MUTABLE_FLAG_MASK);
        }
    }

    public final db3 r() {
        db3 db3Var = (db3) g(5);
        if (db3Var.U.equals(this)) {
            return db3Var;
        }
        db3Var.c();
        db3.d(db3Var.V, this);
        return db3Var;
    }

    public final String toString() {
        String string = super.toString();
        char[] cArr = wq4.a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(string);
        wq4.c(this, sb, 0);
        return sb.toString();
    }
}
