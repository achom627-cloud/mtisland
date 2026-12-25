package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class kx9 {
    public static kt3 a;
    public static kt3 b;

    public static int A(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof g78)) {
            int iA = 0;
            while (i < size) {
                int iIntValue = ((Integer) list.get(i)).intValue();
                iA += hi0.a((iIntValue >> 31) ^ (iIntValue + iIntValue), 9, 352) >>> 6;
                i++;
            }
            return iA;
        }
        g78 g78Var = (g78) list;
        int iA2 = 0;
        while (i < size) {
            int iC = g78Var.c(i);
            iA2 += hi0.a((iC >> 31) ^ (iC + iC), 9, 352) >>> 6;
            i++;
        }
        return iA2;
    }

    public static int B(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return ((hi0.a(i << 3, 9, 352) >>> 6) + 4) * size;
    }

    public static int C(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return ((hi0.a(i << 3, 9, 352) >>> 6) + 8) * size;
    }

    public static int D(int i, h68 h68Var, z78 z78Var) {
        int iNumberOfLeadingZeros = (352 - (Integer.numberOfLeadingZeros(i << 3) * 9)) >>> 6;
        return iNumberOfLeadingZeros + iNumberOfLeadingZeros + h68Var.b(z78Var);
    }

    public static boolean E(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static final kt3 a() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.FactCheck", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        long j = ef1.b;
        ex6 ex6Var = new ex6(j);
        bj5 bj5VarJ = j33.j(20.0f, 3.0f, 4.0f);
        bj5VarJ.d(2.9f, 3.0f, 2.0f, 3.9f, 2.0f, 5.0f);
        bj5VarJ.o(14.0f);
        bj5VarJ.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        bj5VarJ.g(16.0f);
        bj5VarJ.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        bj5VarJ.n(5.0f);
        bj5VarJ.d(22.0f, 3.9f, 21.1f, 3.0f, 20.0f, 3.0f);
        bj5VarJ.c();
        bj5VarJ.j(20.0f, 19.0f);
        bj5VarJ.f(4.0f);
        bj5VarJ.n(5.0f);
        bj5VarJ.g(16.0f);
        bj5VarJ.n(19.0f);
        bj5VarJ.c();
        jt3.a(jt3Var, bj5VarJ.a, 1, ex6Var);
        ex6 ex6Var2 = new ex6(j);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new lj5(19.41f, 10.42f));
        arrayList.add(new sj5(-1.42f, -1.42f));
        arrayList.add(new sj5(-3.17f, 3.17f));
        arrayList.add(new sj5(-1.41f, -1.42f));
        arrayList.add(new sj5(-1.41f, 1.41f));
        arrayList.add(new sj5(2.82f, 2.84f));
        hj5 hj5Var = hj5.c;
        arrayList.add(hj5Var);
        jt3.a(jt3Var, arrayList, 1, ex6Var2);
        ex6 ex6Var3 = new ex6(j);
        ArrayList arrayList2 = new ArrayList(32);
        arrayList2.add(new lj5(5.0f, 7.0f));
        arrayList2.add(new rj5(5.0f));
        arrayList2.add(new xj5(2.0f));
        arrayList2.add(new rj5(-5.0f));
        arrayList2.add(hj5Var);
        jt3.a(jt3Var, arrayList2, 1, ex6Var3);
        ex6 ex6Var4 = new ex6(j);
        ArrayList arrayList3 = new ArrayList(32);
        arrayList3.add(new lj5(5.0f, 11.0f));
        arrayList3.add(new rj5(5.0f));
        arrayList3.add(new xj5(2.0f));
        arrayList3.add(new rj5(-5.0f));
        arrayList3.add(hj5Var);
        jt3.a(jt3Var, arrayList3, 1, ex6Var4);
        ex6 ex6Var5 = new ex6(j);
        ArrayList arrayList4 = new ArrayList(32);
        arrayList4.add(new lj5(5.0f, 15.0f));
        arrayList4.add(new rj5(5.0f));
        arrayList4.add(new xj5(2.0f));
        arrayList4.add(new rj5(-5.0f));
        arrayList4.add(hj5Var);
        jt3.a(jt3Var, arrayList4, 1, ex6Var5);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }

    public static final kt3 b() {
        kt3 kt3Var = b;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.Replay10", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarK = j33.k(11.99f, 5.0f, 11.99f, 2.21f);
        bj5VarK.e(0.0f, -0.45f, -0.54f, -0.67f, -0.85f, -0.35f);
        bj5VarK.h(7.35f, 5.65f);
        bj5VarK.e(-0.2f, 0.2f, -0.2f, 0.51f, 0.0f, 0.71f);
        bj5VarK.i(3.79f, 3.79f);
        bj5VarK.e(0.31f, 0.31f, 0.85f, 0.09f, 0.85f, -0.35f);
        bj5VarK.h(11.99f, 7.0f);
        bj5VarK.e(3.73f, 0.0f, 6.68f, 3.42f, 5.86f, 7.29f);
        bj5VarK.e(-0.47f, 2.27f, -2.31f, 4.1f, -4.57f, 4.57f);
        bj5VarK.e(-3.57f, 0.75f, -6.75f, -1.7f, -7.23f, -5.01f);
        bj5VarK.e(-0.06f, -0.48f, -0.48f, -0.85f, -0.98f, -0.85f);
        bj5VarK.e(-0.6f, 0.0f, -1.08f, 0.53f, -1.0f, 1.13f);
        bj5VarK.e(0.62f, 4.39f, 4.8f, 7.64f, 9.53f, 6.72f);
        bj5VarK.e(3.12f, -0.61f, 5.63f, -3.12f, 6.24f, -6.24f);
        bj5VarK.e(0.99f, -5.13f, -2.9f, -9.61f, -7.85f, -9.61f);
        uq1.t(bj5VarK, 10.89f, 16.0f, -0.85f, -3.26f);
        bj5VarK.i(-1.01f, 0.31f);
        bj5VarK.o(-0.69f);
        bj5VarK.i(1.77f, -0.63f);
        bj5VarK.g(0.09f);
        hi0.z(bj5VarK, 10.89f, 16.0f, 15.17f, 14.24f);
        bj5VarK.e(0.0f, 0.32f, -0.03f, 0.6f, -0.1f, 0.82f);
        bj5VarK.m(-0.17f, 0.42f, -0.29f, 0.57f);
        bj5VarK.m(-0.28f, 0.26f, -0.45f, 0.33f);
        bj5VarK.m(-0.37f, 0.1f, -0.59f, 0.1f);
        bj5VarK.m(-0.41f, -0.03f, -0.59f, -0.1f);
        bj5VarK.m(-0.33f, -0.18f, -0.46f, -0.33f);
        bj5VarK.m(-0.23f, -0.34f, -0.3f, -0.57f);
        bj5VarK.m(-0.11f, -0.5f, -0.11f, -0.82f);
        bj5VarK.o(-0.74f);
        bj5VarK.e(0.0f, -0.32f, 0.03f, -0.6f, 0.1f, -0.82f);
        bj5VarK.m(0.17f, -0.42f, 0.29f, -0.57f);
        bj5VarK.m(0.28f, -0.26f, 0.45f, -0.33f);
        bj5VarK.m(0.37f, -0.1f, 0.59f, -0.1f);
        bj5VarK.m(0.41f, 0.03f, 0.59f, 0.1f);
        bj5VarK.m(0.33f, 0.18f, 0.46f, 0.33f);
        bj5VarK.m(0.23f, 0.34f, 0.3f, 0.57f);
        bj5VarK.m(0.11f, 0.5f, 0.11f, 0.82f);
        bj5VarK.o(0.74f);
        bj5VarK.c();
        bj5VarK.j(14.32f, 13.38f);
        bj5VarK.e(0.0f, -0.19f, -0.01f, -0.35f, -0.04f, -0.48f);
        bj5VarK.m(-0.07f, -0.23f, -0.12f, -0.31f);
        bj5VarK.m(-0.11f, -0.14f, -0.19f, -0.17f);
        bj5VarK.m(-0.16f, -0.05f, -0.25f, -0.05f);
        bj5VarK.m(-0.18f, 0.02f, -0.25f, 0.05f);
        bj5VarK.m(-0.14f, 0.09f, -0.19f, 0.17f);
        bj5VarK.m(-0.09f, 0.18f, -0.12f, 0.31f);
        bj5VarK.m(-0.04f, 0.29f, -0.04f, 0.48f);
        bj5VarK.o(0.97f);
        bj5VarK.e(0.0f, 0.19f, 0.01f, 0.35f, 0.04f, 0.48f);
        bj5VarK.m(0.07f, 0.24f, 0.12f, 0.32f);
        bj5VarK.m(0.11f, 0.14f, 0.19f, 0.17f);
        bj5VarK.m(0.16f, 0.05f, 0.25f, 0.05f);
        bj5VarK.m(0.18f, -0.02f, 0.25f, -0.05f);
        bj5VarK.m(0.14f, -0.09f, 0.19f, -0.17f);
        bj5VarK.m(0.09f, -0.19f, 0.11f, -0.32f);
        bj5VarK.m(0.04f, -0.29f, 0.04f, -0.48f);
        bj5VarK.o(-0.97f);
        bj5VarK.c();
        jt3.a(jt3Var, bj5VarK.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        b = kt3VarB;
        return kt3VarB;
    }

    public static void c(Object obj, Object obj2) {
        v68 v68Var = ((b78) obj2).zzb;
        if (v68Var.a.isEmpty()) {
            return;
        }
        b78 b78Var = (b78) obj;
        v68 v68Var2 = b78Var.zzb;
        if (v68Var2.b) {
            b78Var.zzb = v68Var2.clone();
        }
        b78Var.zzb.getClass();
        c88 c88Var = v68Var.a;
        c88Var.c();
        if (c88Var.V <= 0) {
            return;
        }
        c88Var.a();
        throw null;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static void d(Object obj, Object obj2) {
        f78 f78Var = (f78) obj;
        f88 f88Var = f78Var.zzc;
        f88 f88Var2 = ((f78) obj2).zzc;
        f88 f88Var3 = f88.f;
        if (!f88Var3.equals(f88Var2)) {
            if (f88Var3.equals(f88Var)) {
                int i = f88Var.a + f88Var2.a;
                int[] iArrCopyOf = Arrays.copyOf(f88Var.b, i);
                System.arraycopy(f88Var2.b, 0, iArrCopyOf, f88Var.a, f88Var2.a);
                Object[] objArrCopyOf = Arrays.copyOf(f88Var.c, i);
                System.arraycopy(f88Var2.c, 0, objArrCopyOf, f88Var.a, f88Var2.a);
                f88Var = new f88(i, iArrCopyOf, objArrCopyOf, true);
            } else {
                f88Var.getClass();
                if (!f88Var2.equals(f88Var3)) {
                    if (!f88Var.e) {
                        b66.b();
                        return;
                    }
                    int i2 = f88Var.a + f88Var2.a;
                    f88Var.d(i2);
                    System.arraycopy(f88Var2.b, 0, f88Var.b, f88Var.a, f88Var2.a);
                    System.arraycopy(f88Var2.c, 0, f88Var.c, f88Var.a, f88Var2.a);
                    f88Var.a = i2;
                }
            }
        }
        f78Var.zzc = f88Var;
    }

    public static Object e(Object obj, int i, h78 h78Var, h48 h48Var, Object obj2) {
        if (h48Var == null) {
            return obj2;
        }
        if (h78Var == null) {
            Iterator it = h78Var.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Integer) it.next()).intValue();
                if (!h48Var.a(iIntValue)) {
                    obj2 = f(i, obj, obj2, iIntValue);
                    it.remove();
                }
            }
            return obj2;
        }
        int size = h78Var.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            Integer num = (Integer) h78Var.get(i3);
            int iIntValue2 = num.intValue();
            if (h48Var.a(iIntValue2)) {
                if (i3 != i2) {
                    h78Var.set(i2, num);
                }
                i2++;
            } else {
                obj2 = f(i, obj, obj2, iIntValue2);
            }
        }
        if (i2 != size) {
            h78Var.subList(i2, size).clear();
        }
        return obj2;
    }

    public static Object f(int i, Object obj, Object obj2, int i2) {
        if (obj2 == null) {
            obj2 = cn2.A(obj);
        }
        ((f88) obj2).c(i << 3, Long.valueOf(i2));
        return obj2;
    }

    public static void g(int i, List list, th7 th7Var, boolean z) throws ae1 {
        if (list == null || list.isEmpty()) {
            return;
        }
        vp vpVar = (vp) th7Var.V;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                vpVar.z(i, Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                i2++;
            }
            return;
        }
        vpVar.t(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Double) list.get(i4)).getClass();
            i3 += 8;
        }
        vpVar.I(i3);
        while (i2 < list.size()) {
            vpVar.O(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
            i2++;
        }
    }

    public static void h(int i, List list, th7 th7Var, boolean z) throws ae1 {
        if (list == null || list.isEmpty()) {
            return;
        }
        vp vpVar = (vp) th7Var.V;
        int i2 = 0;
        if (!(list instanceof x68)) {
            if (!z) {
                while (i2 < list.size()) {
                    vpVar.x(i, Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                    i2++;
                }
                return;
            }
            vpVar.t(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Float) list.get(i4)).getClass();
                i3 += 4;
            }
            vpVar.I(i3);
            while (i2 < list.size()) {
                vpVar.J(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                i2++;
            }
            return;
        }
        x68 x68Var = (x68) list;
        if (!z) {
            while (i2 < x68Var.W) {
                x68Var.e(i2);
                vpVar.x(i, Float.floatToRawIntBits(x68Var.V[i2]));
                i2++;
            }
            return;
        }
        vpVar.t(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < x68Var.W; i6++) {
            x68Var.e(i6);
            float f = x68Var.V[i6];
            i5 += 4;
        }
        vpVar.I(i5);
        while (i2 < x68Var.W) {
            x68Var.e(i2);
            vpVar.J(Float.floatToRawIntBits(x68Var.V[i2]));
            i2++;
        }
    }

    public static void i(int i, List list, th7 th7Var, boolean z) throws ae1 {
        if (list == null || list.isEmpty()) {
            return;
        }
        vp vpVar = (vp) th7Var.V;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                vpVar.y(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        vpVar.t(i, 2);
        int iNumberOfLeadingZeros = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iNumberOfLeadingZeros += (640 - (Long.numberOfLeadingZeros(((Long) list.get(i3)).longValue()) * 9)) >>> 6;
        }
        vpVar.I(iNumberOfLeadingZeros);
        while (i2 < list.size()) {
            vpVar.M(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void j(int i, List list, th7 th7Var, boolean z) throws ae1 {
        if (list == null || list.isEmpty()) {
            return;
        }
        vp vpVar = (vp) th7Var.V;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                vpVar.y(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        vpVar.t(i, 2);
        int iNumberOfLeadingZeros = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iNumberOfLeadingZeros += (640 - (Long.numberOfLeadingZeros(((Long) list.get(i3)).longValue()) * 9)) >>> 6;
        }
        vpVar.I(iNumberOfLeadingZeros);
        while (i2 < list.size()) {
            vpVar.M(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void k(int i, List list, th7 th7Var, boolean z) throws ae1 {
        if (list == null || list.isEmpty()) {
            return;
        }
        vp vpVar = (vp) th7Var.V;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                long jLongValue = ((Long) list.get(i2)).longValue();
                vpVar.y(i, (jLongValue >> 63) ^ (jLongValue + jLongValue));
                i2++;
            }
            return;
        }
        vpVar.t(i, 2);
        int iNumberOfLeadingZeros = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            long jLongValue2 = ((Long) list.get(i3)).longValue();
            iNumberOfLeadingZeros += (640 - (Long.numberOfLeadingZeros((jLongValue2 >> 63) ^ (jLongValue2 + jLongValue2)) * 9)) >>> 6;
        }
        vpVar.I(iNumberOfLeadingZeros);
        while (i2 < list.size()) {
            long jLongValue3 = ((Long) list.get(i2)).longValue();
            vpVar.M((jLongValue3 >> 63) ^ (jLongValue3 + jLongValue3));
            i2++;
        }
    }

    public static void l(int i, List list, th7 th7Var, boolean z) throws ae1 {
        if (list == null || list.isEmpty()) {
            return;
        }
        vp vpVar = (vp) th7Var.V;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                vpVar.z(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        vpVar.t(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            i3 += 8;
        }
        vpVar.I(i3);
        while (i2 < list.size()) {
            vpVar.O(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void m(int i, List list, th7 th7Var, boolean z) throws ae1 {
        if (list == null || list.isEmpty()) {
            return;
        }
        vp vpVar = (vp) th7Var.V;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                vpVar.z(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        vpVar.t(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            i3 += 8;
        }
        vpVar.I(i3);
        while (i2 < list.size()) {
            vpVar.O(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void n(int i, List list, th7 th7Var, boolean z) throws ae1 {
        if (list == null || list.isEmpty()) {
            return;
        }
        vp vpVar = (vp) th7Var.V;
        int i2 = 0;
        if (!(list instanceof g78)) {
            if (!z) {
                while (i2 < list.size()) {
                    vpVar.u(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            vpVar.t(i, 2);
            int iNumberOfLeadingZeros = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iNumberOfLeadingZeros += (640 - (Long.numberOfLeadingZeros(((Integer) list.get(i3)).intValue()) * 9)) >>> 6;
            }
            vpVar.I(iNumberOfLeadingZeros);
            while (i2 < list.size()) {
                vpVar.H(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        g78 g78Var = (g78) list;
        if (!z) {
            while (i2 < g78Var.W) {
                vpVar.u(i, g78Var.c(i2));
                i2++;
            }
            return;
        }
        vpVar.t(i, 2);
        int iNumberOfLeadingZeros2 = 0;
        for (int i4 = 0; i4 < g78Var.W; i4++) {
            iNumberOfLeadingZeros2 += (640 - (Long.numberOfLeadingZeros(g78Var.c(i4)) * 9)) >>> 6;
        }
        vpVar.I(iNumberOfLeadingZeros2);
        while (i2 < g78Var.W) {
            vpVar.H(g78Var.c(i2));
            i2++;
        }
    }

    public static void o(int i, List list, th7 th7Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        vp vpVar = (vp) th7Var.V;
        int i2 = 0;
        if (!(list instanceof g78)) {
            if (!z) {
                while (i2 < list.size()) {
                    vpVar.w(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            vpVar.t(i, 2);
            int iNumberOfLeadingZeros = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iNumberOfLeadingZeros += (352 - (Integer.numberOfLeadingZeros(((Integer) list.get(i3)).intValue()) * 9)) >>> 6;
            }
            vpVar.I(iNumberOfLeadingZeros);
            while (i2 < list.size()) {
                vpVar.I(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        g78 g78Var = (g78) list;
        if (!z) {
            while (i2 < g78Var.W) {
                vpVar.w(i, g78Var.c(i2));
                i2++;
            }
            return;
        }
        vpVar.t(i, 2);
        int iNumberOfLeadingZeros2 = 0;
        for (int i4 = 0; i4 < g78Var.W; i4++) {
            iNumberOfLeadingZeros2 += (352 - (Integer.numberOfLeadingZeros(g78Var.c(i4)) * 9)) >>> 6;
        }
        vpVar.I(iNumberOfLeadingZeros2);
        while (i2 < g78Var.W) {
            vpVar.I(g78Var.c(i2));
            i2++;
        }
    }

    public static void p(int i, List list, th7 th7Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        vp vpVar = (vp) th7Var.V;
        int i2 = 0;
        if (!(list instanceof g78)) {
            if (!z) {
                while (i2 < list.size()) {
                    int iIntValue = ((Integer) list.get(i2)).intValue();
                    vpVar.w(i, (iIntValue >> 31) ^ (iIntValue + iIntValue));
                    i2++;
                }
                return;
            }
            vpVar.t(i, 2);
            int iA = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                int iIntValue2 = ((Integer) list.get(i3)).intValue();
                iA += hi0.a((iIntValue2 >> 31) ^ (iIntValue2 + iIntValue2), 9, 352) >>> 6;
            }
            vpVar.I(iA);
            while (i2 < list.size()) {
                int iIntValue3 = ((Integer) list.get(i2)).intValue();
                vpVar.I((iIntValue3 >> 31) ^ (iIntValue3 + iIntValue3));
                i2++;
            }
            return;
        }
        g78 g78Var = (g78) list;
        if (!z) {
            while (i2 < g78Var.W) {
                int iC = g78Var.c(i2);
                vpVar.w(i, (iC >> 31) ^ (iC + iC));
                i2++;
            }
            return;
        }
        vpVar.t(i, 2);
        int iA2 = 0;
        for (int i4 = 0; i4 < g78Var.W; i4++) {
            int iC2 = g78Var.c(i4);
            iA2 += hi0.a((iC2 >> 31) ^ (iC2 + iC2), 9, 352) >>> 6;
        }
        vpVar.I(iA2);
        while (i2 < g78Var.W) {
            int iC3 = g78Var.c(i2);
            vpVar.I((iC3 >> 31) ^ (iC3 + iC3));
            i2++;
        }
    }

    public static void q(int i, List list, th7 th7Var, boolean z) throws ae1 {
        if (list == null || list.isEmpty()) {
            return;
        }
        vp vpVar = (vp) th7Var.V;
        int i2 = 0;
        if (!(list instanceof g78)) {
            if (!z) {
                while (i2 < list.size()) {
                    vpVar.x(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            vpVar.t(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Integer) list.get(i4)).getClass();
                i3 += 4;
            }
            vpVar.I(i3);
            while (i2 < list.size()) {
                vpVar.J(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        g78 g78Var = (g78) list;
        if (!z) {
            while (i2 < g78Var.W) {
                vpVar.x(i, g78Var.c(i2));
                i2++;
            }
            return;
        }
        vpVar.t(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < g78Var.W; i6++) {
            g78Var.c(i6);
            i5 += 4;
        }
        vpVar.I(i5);
        while (i2 < g78Var.W) {
            vpVar.J(g78Var.c(i2));
            i2++;
        }
    }

    public static void r(int i, List list, th7 th7Var, boolean z) throws ae1 {
        if (list == null || list.isEmpty()) {
            return;
        }
        vp vpVar = (vp) th7Var.V;
        int i2 = 0;
        if (!(list instanceof g78)) {
            if (!z) {
                while (i2 < list.size()) {
                    vpVar.x(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            vpVar.t(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Integer) list.get(i4)).getClass();
                i3 += 4;
            }
            vpVar.I(i3);
            while (i2 < list.size()) {
                vpVar.J(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        g78 g78Var = (g78) list;
        if (!z) {
            while (i2 < g78Var.W) {
                vpVar.x(i, g78Var.c(i2));
                i2++;
            }
            return;
        }
        vpVar.t(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < g78Var.W; i6++) {
            g78Var.c(i6);
            i5 += 4;
        }
        vpVar.I(i5);
        while (i2 < g78Var.W) {
            vpVar.J(g78Var.c(i2));
            i2++;
        }
    }

    public static void s(int i, List list, th7 th7Var, boolean z) throws ae1 {
        if (list == null || list.isEmpty()) {
            return;
        }
        vp vpVar = (vp) th7Var.V;
        int i2 = 0;
        if (!(list instanceof g78)) {
            if (!z) {
                while (i2 < list.size()) {
                    vpVar.u(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            vpVar.t(i, 2);
            int iNumberOfLeadingZeros = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iNumberOfLeadingZeros += (640 - (Long.numberOfLeadingZeros(((Integer) list.get(i3)).intValue()) * 9)) >>> 6;
            }
            vpVar.I(iNumberOfLeadingZeros);
            while (i2 < list.size()) {
                vpVar.H(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        g78 g78Var = (g78) list;
        if (!z) {
            while (i2 < g78Var.W) {
                vpVar.u(i, g78Var.c(i2));
                i2++;
            }
            return;
        }
        vpVar.t(i, 2);
        int iNumberOfLeadingZeros2 = 0;
        for (int i4 = 0; i4 < g78Var.W; i4++) {
            iNumberOfLeadingZeros2 += (640 - (Long.numberOfLeadingZeros(g78Var.c(i4)) * 9)) >>> 6;
        }
        vpVar.I(iNumberOfLeadingZeros2);
        while (i2 < g78Var.W) {
            vpVar.H(g78Var.c(i2));
            i2++;
        }
    }

    public static void t(int i, List list, th7 th7Var, boolean z) throws ae1 {
        if (list == null || list.isEmpty()) {
            return;
        }
        vp vpVar = (vp) th7Var.V;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                boolean zBooleanValue = ((Boolean) list.get(i2)).booleanValue();
                vpVar.I(i << 3);
                vpVar.G(zBooleanValue ? (byte) 1 : (byte) 0);
                i2++;
            }
            return;
        }
        vpVar.t(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Boolean) list.get(i4)).getClass();
            i3++;
        }
        vpVar.I(i3);
        while (i2 < list.size()) {
            vpVar.G(((Boolean) list.get(i2)).booleanValue() ? (byte) 1 : (byte) 0);
            i2++;
        }
    }

    public static int u(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iNumberOfLeadingZeros = 0;
        for (int i = 0; i < size; i++) {
            iNumberOfLeadingZeros += (640 - (Long.numberOfLeadingZeros(((Long) list.get(i)).longValue()) * 9)) >>> 6;
        }
        return iNumberOfLeadingZeros;
    }

    public static int v(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iNumberOfLeadingZeros = 0;
        for (int i = 0; i < size; i++) {
            iNumberOfLeadingZeros += (640 - (Long.numberOfLeadingZeros(((Long) list.get(i)).longValue()) * 9)) >>> 6;
        }
        return iNumberOfLeadingZeros;
    }

    public static int w(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iNumberOfLeadingZeros = 0;
        for (int i = 0; i < size; i++) {
            long jLongValue = ((Long) list.get(i)).longValue();
            iNumberOfLeadingZeros += (640 - (Long.numberOfLeadingZeros((jLongValue >> 63) ^ (jLongValue + jLongValue)) * 9)) >>> 6;
        }
        return iNumberOfLeadingZeros;
    }

    public static int x(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof g78)) {
            int iNumberOfLeadingZeros = 0;
            while (i < size) {
                iNumberOfLeadingZeros += (640 - (Long.numberOfLeadingZeros(((Integer) list.get(i)).intValue()) * 9)) >>> 6;
                i++;
            }
            return iNumberOfLeadingZeros;
        }
        g78 g78Var = (g78) list;
        int iNumberOfLeadingZeros2 = 0;
        while (i < size) {
            iNumberOfLeadingZeros2 += (640 - (Long.numberOfLeadingZeros(g78Var.c(i)) * 9)) >>> 6;
            i++;
        }
        return iNumberOfLeadingZeros2;
    }

    public static int y(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof g78)) {
            int iNumberOfLeadingZeros = 0;
            while (i < size) {
                iNumberOfLeadingZeros += (640 - (Long.numberOfLeadingZeros(((Integer) list.get(i)).intValue()) * 9)) >>> 6;
                i++;
            }
            return iNumberOfLeadingZeros;
        }
        g78 g78Var = (g78) list;
        int iNumberOfLeadingZeros2 = 0;
        while (i < size) {
            iNumberOfLeadingZeros2 += (640 - (Long.numberOfLeadingZeros(g78Var.c(i)) * 9)) >>> 6;
            i++;
        }
        return iNumberOfLeadingZeros2;
    }

    public static int z(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof g78)) {
            int iNumberOfLeadingZeros = 0;
            while (i < size) {
                iNumberOfLeadingZeros += (352 - (Integer.numberOfLeadingZeros(((Integer) list.get(i)).intValue()) * 9)) >>> 6;
                i++;
            }
            return iNumberOfLeadingZeros;
        }
        g78 g78Var = (g78) list;
        int iNumberOfLeadingZeros2 = 0;
        while (i < size) {
            iNumberOfLeadingZeros2 += (352 - (Integer.numberOfLeadingZeros(g78Var.c(i)) * 9)) >>> 6;
            i++;
        }
        return iNumberOfLeadingZeros2;
    }
}
