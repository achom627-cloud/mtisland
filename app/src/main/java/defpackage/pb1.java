package defpackage;

import java.lang.reflect.Constructor;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class pb1 implements nb1, u44, g34 {
    public static final Map V;
    public final Class U;

    static {
        List listL = qz8.l(x83.class, z83.class, n93.class, o93.class, p93.class, q93.class, r93.class, s93.class, t93.class, u93.class, y83.class, a93.class, b93.class, c93.class, d93.class, e93.class, f93.class, g93.class, h93.class, i93.class, k93.class, l93.class, m93.class);
        ArrayList arrayList = new ArrayList(ye1.r(listL, 10));
        int i = 0;
        for (Object obj : listL) {
            int i2 = i + 1;
            if (i < 0) {
                qz8.q();
                throw null;
            }
            arrayList.add(new ch5((Class) obj, Integer.valueOf(i)));
            i = i2;
        }
        V = xl4.i(arrayList);
    }

    public pb1(Class cls) {
        cls.getClass();
        this.U = cls;
    }

    @Override // defpackage.u44
    public final GenericDeclaration a() {
        return this.U;
    }

    @Override // defpackage.nb1
    public final Class b() {
        return this.U;
    }

    public final String c() {
        String strB;
        Class cls = this.U;
        cls.getClass();
        String strConcat = null;
        if (cls.isAnonymousClass() || cls.isLocalClass()) {
            return null;
        }
        if (!cls.isArray()) {
            String strB2 = xl8.b(cls.getName());
            return strB2 == null ? cls.getCanonicalName() : strB2;
        }
        Class<?> componentType = cls.getComponentType();
        if (componentType.isPrimitive() && (strB = xl8.b(componentType.getName())) != null) {
            strConcat = strB.concat("Array");
        }
        return strConcat == null ? "kotlin.Array" : strConcat;
    }

    public final String d() {
        String strC;
        Class cls = this.U;
        cls.getClass();
        String strConcat = null;
        if (cls.isAnonymousClass()) {
            return null;
        }
        if (!cls.isLocalClass()) {
            if (!cls.isArray()) {
                String strC2 = xl8.c(cls.getName());
                return strC2 == null ? cls.getSimpleName() : strC2;
            }
            Class<?> componentType = cls.getComponentType();
            if (componentType.isPrimitive() && (strC = xl8.c(componentType.getName())) != null) {
                strConcat = strC.concat("Array");
            }
            return strConcat == null ? "Array" : strConcat;
        }
        String simpleName = cls.getSimpleName();
        Method enclosingMethod = cls.getEnclosingMethod();
        if (enclosingMethod != null) {
            return r27.T(simpleName, enclosingMethod.getName() + '$', simpleName);
        }
        Constructor<?> enclosingConstructor = cls.getEnclosingConstructor();
        if (enclosingConstructor == null) {
            int iD = r27.D(simpleName, '$', 0, 6);
            return iD == -1 ? simpleName : simpleName.substring(iD + 1, simpleName.length());
        }
        return r27.T(simpleName, enclosingConstructor.getName() + '$', simpleName);
    }

    public final boolean e(Object obj) {
        Class clsC = this.U;
        clsC.getClass();
        Map map = V;
        map.getClass();
        Integer num = (Integer) map.get(clsC);
        if (num != null) {
            return qj7.h(num.intValue(), obj);
        }
        if (clsC.isPrimitive()) {
            clsC = a7a.c(m26.a(clsC));
        }
        return clsC.isInstance(obj);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof pb1) && a7a.c(this).equals(a7a.c((pb1) obj));
    }

    public final int hashCode() {
        return a7a.c(this).hashCode();
    }

    public final String toString() {
        return this.U.toString() + " (Kotlin reflection is not available)";
    }
}
