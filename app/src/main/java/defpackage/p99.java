package defpackage;

import java.lang.annotation.Annotation;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class p99 {
    public static final tm9 a = new tm9(14);
    public static kt3 b;

    public static dk3 a(vn vnVar, gu7 gu7Var) {
        su1 su1Var = (su1) ((za2) at9.c(vnVar, za2.class));
        o74 o74VarA = su1Var.a();
        ic1 ic1Var = new ic1(su1Var.a, su1Var.b);
        gu7Var.getClass();
        return new dk3(o74VarA, gu7Var, ic1Var);
    }

    public static final int b(rl6 rl6Var, i14 i14Var, String str) {
        rl6Var.getClass();
        i14Var.getClass();
        str.getClass();
        e(i14Var, rl6Var);
        int iA = rl6Var.a(str);
        if (iA != -3 || !i14Var.a.i) {
            return iA;
        }
        i36 i36Var = i14Var.c;
        zy2 zy2Var = new zy2(12, rl6Var, i14Var);
        i36Var.getClass();
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) i36Var.V;
        Map map = (Map) concurrentHashMap.get(rl6Var);
        tm9 tm9Var = a;
        Object obj = map != null ? map.get(tm9Var) : null;
        Object objC = obj != null ? obj : null;
        if (objC == null) {
            objC = zy2Var.c();
            Object concurrentHashMap2 = concurrentHashMap.get(rl6Var);
            if (concurrentHashMap2 == null) {
                concurrentHashMap2 = new ConcurrentHashMap(2);
                concurrentHashMap.put(rl6Var, concurrentHashMap2);
            }
            ((Map) concurrentHashMap2).put(tm9Var, objC);
        }
        Integer num = (Integer) ((Map) objC).get(str);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    public static final kt3 c() {
        kt3 kt3Var = b;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.Pause", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarI = j33.i(8.0f, 19.0f);
        bj5VarI.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        bj5VarI.h(10.0f, 7.0f);
        bj5VarI.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        bj5VarI.m(-2.0f, 0.9f, -2.0f, 2.0f);
        bj5VarI.o(10.0f);
        bj5VarI.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        kq5.u(bj5VarI, 14.0f, 7.0f, 10.0f);
        bj5VarI.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        bj5VarI.m(2.0f, -0.9f, 2.0f, -2.0f);
        bj5VarI.h(18.0f, 7.0f);
        bj5VarI.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        bj5VarI.m(-2.0f, 0.9f, -2.0f, 2.0f);
        bj5VarI.c();
        jt3.a(jt3Var, bj5VarI.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        b = kt3VarB;
        return kt3VarB;
    }

    public static final boolean d(i14 i14Var, rl6 rl6Var) {
        rl6Var.getClass();
        i14Var.getClass();
        if (i14Var.a.b) {
            return true;
        }
        List annotations = rl6Var.getAnnotations();
        if (annotations != null && annotations.isEmpty()) {
            return false;
        }
        Iterator it = annotations.iterator();
        while (it.hasNext()) {
            if (((Annotation) it.next()) instanceof e24) {
                return true;
            }
        }
        return false;
    }

    public static final void e(i14 i14Var, rl6 rl6Var) {
        rl6Var.getClass();
        i14Var.getClass();
        oz3.d(rl6Var.c(), c37.b);
    }

    public static void f(int i, int i2) {
        String strE;
        if (i < 0 || i >= i2) {
            if (i < 0) {
                strE = r99.e("%s (%s) must not be negative", "index", Integer.valueOf(i));
            } else {
                if (i2 < 0) {
                    ev2.o(kq5.l(i2, "negative size: ", new StringBuilder(String.valueOf(i2).length() + 15)));
                    return;
                }
                strE = r99.e("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i), Integer.valueOf(i2));
            }
            throw new IndexOutOfBoundsException(strE);
        }
    }

    public static void g(int i, int i2) {
        if (i < 0 || i > i2) {
            ev2.j(i(i, i2, "index"));
        }
    }

    public static void h(int i, int i2, int i3) {
        String strI;
        if (i < 0 || i2 < i || i2 > i3) {
            if (i < 0 || i > i3) {
                strI = i(i, i3, "start index");
            } else {
                strI = (i2 < 0 || i2 > i3) ? i(i2, i3, "end index") : r99.e("end index (%s) must not be less than start index (%s)", Integer.valueOf(i2), Integer.valueOf(i));
            }
            throw new IndexOutOfBoundsException(strI);
        }
    }

    public static String i(int i, int i2, String str) {
        if (i < 0) {
            return r99.e("%s (%s) must not be negative", str, Integer.valueOf(i));
        }
        if (i2 >= 0) {
            return r99.e("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i), Integer.valueOf(i2));
        }
        ev2.o(kq5.l(i2, "negative size: ", new StringBuilder(String.valueOf(i2).length() + 15)));
        return null;
    }
}
