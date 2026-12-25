package defpackage;

import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class kc9 {
    public static final int a(long j, long j2) {
        boolean zF = f(j);
        if (zF != f(j2)) {
            return zF ? -1 : 1;
        }
        int iSignum = (int) Math.signum(c(j) - c(j2));
        if (Math.min(c(j), c(j2)) >= 0.0f && e(j) != e(j2)) {
            return e(j) ? -1 : 1;
        }
        return iSignum;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00bc  */
    public static final p34 b(pb1 pb1Var, p34... p34VarArr) {
        Object obj;
        p34 p34Var;
        Field field;
        Object obj2;
        p34 p34VarD;
        Field field2;
        wl6 wl6Var;
        pb1Var.getClass();
        Class clsB = a7a.b(pb1Var);
        p34[] p34VarArr2 = (p34[]) Arrays.copyOf(p34VarArr, p34VarArr.length);
        if (clsB.isEnum() && clsB.getAnnotation(wl6.class) == null && clsB.getAnnotation(uq5.class) == null) {
            Object[] enumConstants = clsB.getEnumConstants();
            String canonicalName = clsB.getCanonicalName();
            canonicalName.getClass();
            enumConstants.getClass();
            return new gt2(canonicalName, (Enum[]) enumConstants);
        }
        p34[] p34VarArr3 = (p34[]) Arrays.copyOf(p34VarArr2, p34VarArr2.length);
        wq5 wq5Var = null;
        try {
            Field declaredField = clsB.getDeclaredField("Companion");
            declaredField.setAccessible(true);
            obj = declaredField.get(null);
        } catch (Throwable unused) {
            obj = null;
        }
        p34 p34VarD2 = obj == null ? null : d(obj, (p34[]) Arrays.copyOf(p34VarArr3, p34VarArr3.length));
        if (p34VarD2 != null) {
            return p34VarD2;
        }
        String canonicalName2 = clsB.getCanonicalName();
        if (canonicalName2 == null || y27.t(canonicalName2, "java.", false) || y27.t(canonicalName2, "kotlin.", false)) {
            p34Var = null;
        } else {
            Field[] declaredFields = clsB.getDeclaredFields();
            declaredFields.getClass();
            int length = declaredFields.length;
            Field field3 = null;
            int i = 0;
            boolean z = false;
            while (true) {
                if (i >= length) {
                    if (!z) {
                        break;
                    }
                    break;
                }
                Field field4 = declaredFields[i];
                if (oz3.d(field4.getName(), "INSTANCE") && oz3.d(field4.getType(), clsB) && Modifier.isStatic(field4.getModifiers())) {
                    if (!z) {
                        z = true;
                        field3 = field4;
                    }
                }
                i++;
                field3 = null;
                break;
            }
            if (field3 == null) {
                p34Var = null;
            } else {
                Object obj3 = field3.get(null);
                Method[] methods = clsB.getMethods();
                methods.getClass();
                int length2 = methods.length;
                Method method = null;
                int i2 = 0;
                boolean z2 = false;
                while (true) {
                    if (i2 >= length2) {
                        if (!z2) {
                            break;
                        }
                        break;
                    }
                    Method method2 = methods[i2];
                    if (oz3.d(method2.getName(), "serializer")) {
                        Class<?>[] parameterTypes = method2.getParameterTypes();
                        parameterTypes.getClass();
                        if (parameterTypes.length == 0 && oz3.d(method2.getReturnType(), p34.class)) {
                            if (!z2) {
                                z2 = true;
                                method = method2;
                            }
                        }
                    }
                    i2++;
                    method = null;
                    break;
                }
                if (method == null) {
                    p34Var = null;
                } else {
                    Object objInvoke = method.invoke(obj3, null);
                    if (objInvoke instanceof p34) {
                        p34Var = (p34) objInvoke;
                    } else {
                        p34Var = null;
                    }
                }
            }
        }
        if (p34Var != null) {
            return p34Var;
        }
        p34[] p34VarArr4 = (p34[]) Arrays.copyOf(p34VarArr2, p34VarArr2.length);
        Field[] declaredFields2 = clsB.getDeclaredFields();
        declaredFields2.getClass();
        int length3 = declaredFields2.length;
        int i3 = 0;
        while (true) {
            if (i3 >= length3) {
                field = null;
                break;
            }
            field = declaredFields2[i3];
            if (Modifier.isStatic(field.getModifiers()) && field.getType().getAnnotation(pz4.class) != null) {
                break;
            }
            i3++;
        }
        if (field == null) {
            obj2 = null;
        } else {
            try {
                field.setAccessible(true);
                obj2 = field.get(null);
            } catch (Throwable unused2) {
                obj2 = null;
            }
        }
        if (obj2 == null || (p34VarD = d(obj2, (p34[]) Arrays.copyOf(p34VarArr4, p34VarArr4.length))) == null) {
            try {
                Class<?>[] declaredClasses = clsB.getDeclaredClasses();
                declaredClasses.getClass();
                int length4 = declaredClasses.length;
                Class<?> cls = null;
                int i4 = 0;
                boolean z3 = false;
                while (true) {
                    if (i4 < length4) {
                        Class<?> cls2 = declaredClasses[i4];
                        if (cls2.getSimpleName().equals("$serializer")) {
                            if (!z3) {
                                z3 = true;
                                cls = cls2;
                            }
                        }
                        i4++;
                    } else if (!z3) {
                    }
                    cls = null;
                    break;
                }
                Object obj4 = (cls == null || (field2 = cls.getField("INSTANCE")) == null) ? null : field2.get(null);
                p34VarD = obj4 instanceof p34 ? (p34) obj4 : null;
            } catch (NoSuchFieldException unused3) {
            }
        }
        p34 p34Var2 = p34VarD;
        if (p34Var2 != null) {
            return p34Var2;
        }
        if (clsB.getAnnotation(uq5.class) != null || ((wl6Var = (wl6) clsB.getAnnotation(wl6.class)) != null && m26.a(wl6Var.with()).equals(m26.a(wq5.class)))) {
            wq5Var = new wq5(m26.a(clsB));
        }
        return wq5Var;
    }

    public static final float c(long j) {
        return Float.intBitsToFloat((int) (j >> 32));
    }

    public static final p34 d(Object obj, p34... p34VarArr) throws IllegalAccessException, InvocationTargetException {
        Class[] clsArr;
        try {
            if (p34VarArr.length == 0) {
                clsArr = new Class[0];
            } else {
                int length = p34VarArr.length;
                Class[] clsArr2 = new Class[length];
                for (int i = 0; i < length; i++) {
                    clsArr2[i] = p34.class;
                }
                clsArr = clsArr2;
            }
            Object objInvoke = obj.getClass().getDeclaredMethod("serializer", (Class[]) Arrays.copyOf(clsArr, clsArr.length)).invoke(obj, Arrays.copyOf(p34VarArr, p34VarArr.length));
            if (objInvoke instanceof p34) {
                return (p34) objInvoke;
            }
            return null;
        } catch (NoSuchMethodException unused) {
            return null;
        } catch (InvocationTargetException e) {
            Throwable cause = e.getCause();
            if (cause == null) {
                throw e;
            }
            String message = cause.getMessage();
            if (message == null) {
                message = e.getMessage();
            }
            throw new InvocationTargetException(cause, message);
        }
    }

    public static final boolean e(long j) {
        return (j & 2) != 0;
    }

    public static final boolean f(long j) {
        return (j & 1) != 0;
    }

    public static final lu4 g(lu4 lu4Var, y15 y15Var, b25 b25Var) {
        return lu4Var.c(new c25(y15Var, b25Var));
    }
}
