package defpackage;

import android.util.Log;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class h29 {
    public static final ij1 a = new ij1(197483451, false, new uj1(1));
    public static final ij1 b = new ij1(-71681927, false, new uj1(2));
    public static kt3 c;

    public static void a(n05 n05Var, String str, List list, ij1 ij1Var) {
        t15 t15Var = n05Var.f;
        t15Var.getClass();
        e70 e70Var = new e70((d70) t15Var.b(k39.a(d70.class)), str, ij1Var, 0);
        int size = list.size();
        for (int i = 0; i < size; i++) {
            qz4 qz4Var = (qz4) list.get(i);
            e70Var.c.put(qz4Var.a, qz4Var.b);
        }
        n05Var.h.add(e70Var.a());
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0095 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:31:0x0096  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v1, types: [int] */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1, types: [int] */
    /* JADX WARN: Type inference failed for: r12v3 */
    public static Method b(Method[] methodArr, String str, Class... clsArr) throws NoSuchMethodException {
        Method method;
        Object obj;
        int length = methodArr.length;
        boolean z = false;
        int i = 0;
        while (i < length) {
            method = methodArr[i];
            if (str.equals(method.getName()) || y27.t(method.getName(), str.concat("-"), z)) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                Class<?>[] clsArr2 = (Class[]) Arrays.copyOf(clsArr, clsArr.length);
                if (parameterTypes.length == clsArr2.length) {
                    ArrayList arrayList = new ArrayList(parameterTypes.length);
                    int length2 = parameterTypes.length;
                    boolean z2 = z;
                    ?? r12 = z2;
                    for (?? r11 = z2; r11 < length2; r11++) {
                        Class<?> cls = parameterTypes[r11];
                        int i2 = r12 + 1;
                        Class<?> cls2 = clsArr2[r12];
                        cls.getClass();
                        pb1 pb1VarA = m26.a(cls);
                        cls2.getClass();
                        arrayList.add(Boolean.valueOf(pb1VarA.equals(m26.a(cls2)) || cls.isAssignableFrom(cls2)));
                        r12 = i2;
                    }
                    if (!arrayList.isEmpty()) {
                        int size = arrayList.size();
                        int i3 = 0;
                        do {
                            if (i3 < size) {
                                obj = arrayList.get(i3);
                                i3++;
                            }
                        } while (((Boolean) obj).booleanValue());
                    }
                    if (method != null) {
                        return method;
                    }
                    throw new NoSuchMethodException(str.concat(" not found"));
                }
                continue;
            }
            i++;
            z = false;
        }
        method = null;
        if (method != null) {
            return method;
        }
        throw new NoSuchMethodException(str.concat(" not found"));
    }

    public static Method c(Class cls, String str, Object... objArr) {
        ArrayList arrayList = new ArrayList();
        int length = objArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            Object obj = objArr[i];
            Class<?> cls2 = obj != null ? obj.getClass() : null;
            if (cls2 != null) {
                arrayList.add(cls2);
            }
            i++;
        }
        Class[] clsArr = (Class[]) arrayList.toArray(new Class[0]);
        try {
            try {
                int length2 = clsArr.length;
                int iCeil = length2 == 0 ? 1 : (int) Math.ceil(((double) length2) / 10.0d);
                Class cls3 = Integer.TYPE;
                ox3 ox3VarI = xu9.i(0, iCeil);
                ArrayList arrayList2 = new ArrayList(ye1.r(ox3VarI, 10));
                Iterator it = ox3VarI.iterator();
                while (((nx3) it).X) {
                    ((m91) it).nextInt();
                    arrayList2.add(cls3);
                }
                Class[] clsArr2 = (Class[]) arrayList2.toArray(new Class[0]);
                Method[] declaredMethods = cls.getDeclaredMethods();
                bj5 bj5Var = new bj5(3);
                ArrayList arrayList3 = bj5Var.a;
                bj5Var.b(clsArr);
                arrayList3.add(ra3.class);
                bj5Var.b(clsArr2);
                return b(declaredMethods, str, (Class[]) arrayList3.toArray(new Class[arrayList3.size()]));
            } catch (ReflectiveOperationException unused) {
                return null;
            }
        } catch (ReflectiveOperationException unused2) {
            for (Method method : cls.getDeclaredMethods()) {
                if (!oz3.d(method.getName(), str)) {
                    if (!y27.t(method.getName(), str + "-", false)) {
                    }
                }
                return method;
            }
            return null;
        }
    }

    public static final kt3 d() {
        kt3 kt3Var = c;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("AutoMirrored.Rounded.VolumeOff", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, true, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarI = j33.i(3.63f, 3.63f);
        bj5VarI.e(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
        bj5VarI.h(7.29f, 8.7f);
        bj5VarI.h(7.0f, 9.0f);
        bj5VarI.h(4.0f, 9.0f);
        bj5VarI.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        bj5VarI.o(4.0f);
        bj5VarI.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        bj5VarI.g(3.0f);
        bj5VarI.i(3.29f, 3.29f);
        bj5VarI.e(0.63f, 0.63f, 1.71f, 0.18f, 1.71f, -0.71f);
        bj5VarI.o(-4.17f);
        bj5VarI.i(4.18f, 4.18f);
        bj5VarI.e(-0.49f, 0.37f, -1.02f, 0.68f, -1.6f, 0.91f);
        bj5VarI.e(-0.36f, 0.15f, -0.58f, 0.53f, -0.58f, 0.92f);
        bj5VarI.e(0.0f, 0.72f, 0.73f, 1.18f, 1.39f, 0.91f);
        bj5VarI.e(0.8f, -0.33f, 1.55f, -0.77f, 2.22f, -1.31f);
        bj5VarI.i(1.34f, 1.34f);
        bj5VarI.e(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        bj5VarI.e(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
        bj5VarI.h(5.05f, 3.63f);
        bj5VarI.e(-0.39f, -0.39f, -1.02f, -0.39f, -1.42f, 0.0f);
        bj5VarI.c();
        bj5VarI.j(19.0f, 12.0f);
        bj5VarI.e(0.0f, 0.82f, -0.15f, 1.61f, -0.41f, 2.34f);
        bj5VarI.i(1.53f, 1.53f);
        bj5VarI.e(0.56f, -1.17f, 0.88f, -2.48f, 0.88f, -3.87f);
        bj5VarI.e(0.0f, -3.83f, -2.4f, -7.11f, -5.78f, -8.4f);
        bj5VarI.e(-0.59f, -0.23f, -1.22f, 0.23f, -1.22f, 0.86f);
        bj5VarI.o(0.19f);
        bj5VarI.e(0.0f, 0.38f, 0.25f, 0.71f, 0.61f, 0.85f);
        bj5VarI.d(17.18f, 6.54f, 19.0f, 9.06f, 19.0f, 12.0f);
        kq5.C(bj5VarI, 10.29f, 5.71f, -0.17f, 0.17f);
        bj5VarI.h(12.0f, 7.76f);
        bj5VarI.h(12.0f, 6.41f);
        bj5VarI.e(0.0f, -0.89f, -1.08f, -1.33f, -1.71f, -0.7f);
        bj5VarI.c();
        bj5VarI.j(16.5f, 12.0f);
        bj5VarI.e(0.0f, -1.77f, -1.02f, -3.29f, -2.5f, -4.03f);
        bj5VarI.o(1.79f);
        bj5VarI.i(2.48f, 2.48f);
        bj5VarI.e(0.01f, -0.08f, 0.02f, -0.16f, 0.02f, -0.24f);
        bj5VarI.c();
        jt3.a(jt3Var, bj5VarI.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        c = kt3VarB;
        return kt3VarB;
    }

    public static void e(String str, String str2, ra3 ra3Var, Object... objArr) {
        try {
            Class<?> cls = Class.forName(str);
            Method methodC = c(cls, str2, Arrays.copyOf(objArr, objArr.length));
            if (methodC != null) {
                methodC.setAccessible(true);
                if (Modifier.isStatic(methodC.getModifiers())) {
                    f(methodC, null, ra3Var, Arrays.copyOf(objArr, objArr.length));
                    return;
                } else {
                    f(methodC, cls.getConstructor(null).newInstance(null), ra3Var, Arrays.copyOf(objArr, objArr.length));
                    return;
                }
            }
            throw new NoSuchMethodException("Composable " + str + "." + str2 + " not found");
        } catch (Exception e) {
            Log.w("PreviewLogger", j33.o("Failed to invoke Composable Method '", str, ".", str2, "'"), null);
            throw e;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:63:0x00da  */
    /* JADX WARN: Code duplicated, block: B:69:0x00eb  */
    public static void f(Method method, Object obj, ra3 ra3Var, Object... objArr) throws IllegalAccessException, InvocationTargetException {
        Object objValueOf;
        Class<?>[] parameterTypes = method.getParameterTypes();
        int i = -1;
        int length = parameterTypes.length - 1;
        if (length >= 0) {
            while (true) {
                int i2 = length - 1;
                if (oz3.d(parameterTypes[length], ra3.class)) {
                    i = length;
                    break;
                } else if (i2 < 0) {
                    break;
                } else {
                    length = i2;
                }
            }
        }
        int i3 = i + 1;
        int iCeil = (i != 0 ? (int) Math.ceil(((double) ((obj != null ? 1 : 0) + i)) / 10.0d) : 1) + i3;
        int length2 = method.getParameterTypes().length;
        if ((length2 != iCeil ? (int) Math.ceil(((double) i) / 31.0d) : 0) + iCeil != length2) {
            ev2.r("params don't add up to total params");
            return;
        }
        Object[] objArr2 = new Object[length2];
        for (int i4 = 0; i4 < length2; i4++) {
            if (i4 < 0 || i4 >= i) {
                if (i4 == i) {
                    objValueOf = ra3Var;
                } else if (i3 <= i4 && i4 < iCeil) {
                    objValueOf = 0;
                } else {
                    if (iCeil > i4 || i4 >= length2) {
                        ev2.r("Unexpected index");
                        return;
                    }
                    objValueOf = 2097151;
                }
            } else if (i4 < 0 || i4 >= objArr.length) {
                switch (method.getParameterTypes()[i4].getName()) {
                    case "double":
                        objValueOf = Double.valueOf(0.0d);
                        break;
                    case "int":
                        objValueOf = 0;
                        break;
                    case "byte":
                        objValueOf = (byte) 0;
                        break;
                    case "char":
                        objValueOf = (char) 0;
                        break;
                    case "long":
                        objValueOf = 0L;
                        break;
                    case "boolean":
                        objValueOf = Boolean.FALSE;
                        break;
                    case "float":
                        objValueOf = Float.valueOf(0.0f);
                        break;
                    case "short":
                        objValueOf = (short) 0;
                        break;
                    default:
                        objValueOf = null;
                        break;
                }
            } else {
                objValueOf = objArr[i4];
            }
            objArr2[i4] = objValueOf;
        }
        method.invoke(obj, Arrays.copyOf(objArr2, length2));
    }
}
