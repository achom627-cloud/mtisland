package defpackage;

import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ub1 {
    public static final ub1 c = new ub1();
    public final HashMap a = new HashMap();
    public final HashMap b = new HashMap();

    public static void b(HashMap map, tb1 tb1Var, rb4 rb4Var, Class cls) {
        rb4 rb4Var2 = (rb4) map.get(tb1Var);
        if (rb4Var2 == null || rb4Var == rb4Var2) {
            if (rb4Var2 == null) {
                map.put(tb1Var, rb4Var);
            }
        } else {
            String name = tb1Var.b.getName();
            String name2 = cls.getName();
            ev2.o(kq5.r(uq1.o("Method ", name, " in ", name2, " already declared with different @OnLifecycleEvent value: previous value "), String.valueOf(rb4Var2), ", new value ", String.valueOf(rb4Var)));
        }
    }

    public final sb1 a(Class cls, Method[] methodArr) {
        int i;
        Class superclass = cls.getSuperclass();
        HashMap map = new HashMap();
        HashMap map2 = this.a;
        if (superclass != null) {
            sb1 sb1VarA = (sb1) map2.get(superclass);
            if (sb1VarA == null) {
                sb1VarA = a(superclass, null);
            }
            map.putAll(sb1VarA.b);
        }
        for (Class<?> cls2 : cls.getInterfaces()) {
            sb1 sb1VarA2 = (sb1) map2.get(cls2);
            if (sb1VarA2 == null) {
                sb1VarA2 = a(cls2, null);
            }
            for (Map.Entry entry : sb1VarA2.b.entrySet()) {
                b(map, (tb1) entry.getKey(), (rb4) entry.getValue(), cls);
            }
        }
        if (methodArr == null) {
            try {
                methodArr = cls.getDeclaredMethods();
            } catch (NoClassDefFoundError e) {
                throw new IllegalArgumentException("The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor.", e);
            }
        }
        boolean z = false;
        for (Method method : methodArr) {
            mb5 mb5Var = (mb5) method.getAnnotation(mb5.class);
            if (mb5Var != null) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length <= 0) {
                    i = 0;
                } else {
                    if (!fc4.class.isAssignableFrom(parameterTypes[0])) {
                        ev2.o("invalid parameter type. Must be one and instanceof LifecycleOwner");
                        return null;
                    }
                    i = 1;
                }
                rb4 rb4VarValue = mb5Var.value();
                if (parameterTypes.length > 1) {
                    if (!rb4.class.isAssignableFrom(parameterTypes[1])) {
                        ev2.o("invalid parameter type. second arg must be an event");
                        return null;
                    }
                    if (rb4VarValue != rb4.ON_ANY) {
                        ev2.o("Second arg is supported only for ON_ANY value");
                        return null;
                    }
                    i = 2;
                }
                if (parameterTypes.length > 2) {
                    ev2.o("cannot have more than 2 params");
                    return null;
                }
                b(map, new tb1(i, method), rb4VarValue, cls);
                z = true;
            }
        }
        sb1 sb1Var = new sb1(map);
        map2.put(cls, sb1Var);
        this.b.put(cls, Boolean.valueOf(z));
        return sb1Var;
    }
}
