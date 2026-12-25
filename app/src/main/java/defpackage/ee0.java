package defpackage;

import java.io.Serializable;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ee0 implements f34, Serializable, u44 {
    public transient f34 U;
    public final Object V;
    public final Class W;
    public final String X;
    public final String Y;
    public final boolean Z;

    public ee0(Object obj, Class cls, String str, String str2, boolean z) {
        this.V = obj;
        this.W = cls;
        this.X = str;
        this.Y = str2;
        this.Z = z;
    }

    @Override // defpackage.u44
    public final GenericDeclaration a() {
        nb1 nb1VarF = f();
        String str = this.Y;
        String strV = r27.V(str, '(');
        if (strV.equals("<init>")) {
            throw new UnsupportedOperationException("Generic Java constructors are not supported: " + nb1VarF + '/' + str);
        }
        Method[] declaredMethods = nb1VarF.b().getDeclaredMethods();
        declaredMethods.getClass();
        for (Method method : declaredMethods) {
            if (oz3.d(method.getName(), strV)) {
                StringBuilder sb = new StringBuilder();
                sb.append(method.getName());
                sb.append("(");
                Class<?>[] parameterTypes = method.getParameterTypes();
                parameterTypes.getClass();
                for (Class<?> cls : parameterTypes) {
                    cls.getClass();
                    s7a.a(sb, cls);
                }
                sb.append(")");
                Class<?> returnType = method.getReturnType();
                returnType.getClass();
                s7a.a(sb, returnType);
                if (sb.toString().equals(str)) {
                    return method;
                }
            }
        }
        return null;
    }

    public abstract f34 b();

    public final nb1 f() {
        boolean z = this.Z;
        Class cls = this.W;
        if (!z) {
            return m26.a(cls);
        }
        m26.a.getClass();
        return new sf5(cls);
    }
}
