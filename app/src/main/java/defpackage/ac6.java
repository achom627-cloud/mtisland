package defpackage;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ac6 {
    public static final Class a;
    public static final xm7 b;
    public static final xm7 c;

    static {
        Class<?> cls;
        Class<?> cls2;
        Class cls3 = mb.a;
        xm7 xm7Var = null;
        try {
            cls = Class.forName("com.google.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            cls = null;
        }
        a = cls;
        try {
            Class cls4 = mb.a;
            try {
                cls2 = Class.forName("com.google.protobuf.UnknownFieldSetSchema");
            } catch (Throwable unused2) {
                cls2 = null;
            }
            if (cls2 != null) {
                xm7Var = (xm7) cls2.getConstructor(null).newInstance(null);
            }
        } catch (Throwable unused3) {
        }
        b = xm7Var;
        c = new xm7();
    }

    public static int a(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof ex3)) {
            int iF = 0;
            while (i < size) {
                iF += se1.f(((Integer) list.get(i)).intValue());
                i++;
            }
            return iF;
        }
        ex3 ex3Var = (ex3) list;
        int iF2 = 0;
        while (i < size) {
            iF2 += se1.f(ex3Var.e(i));
            i++;
        }
        return iF2;
    }

    public static int b(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (se1.d(i) + 4) * size;
    }

    public static int c(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (se1.d(i) + 8) * size;
    }

    public static int d(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof ex3)) {
            int iF = 0;
            while (i < size) {
                iF += se1.f(((Integer) list.get(i)).intValue());
                i++;
            }
            return iF;
        }
        ex3 ex3Var = (ex3) list;
        int iF2 = 0;
        while (i < size) {
            iF2 += se1.f(ex3Var.e(i));
            i++;
        }
        return iF2;
    }

    public static int e(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof ig4)) {
            int iF = 0;
            while (i < size) {
                iF += se1.f(((Long) list.get(i)).longValue());
                i++;
            }
            return iF;
        }
        ig4 ig4Var = (ig4) list;
        int iF2 = 0;
        while (i < size) {
            iF2 += se1.f(ig4Var.e(i));
            i++;
        }
        return iF2;
    }

    public static int f(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof ex3)) {
            int iB = 0;
            while (i < size) {
                iB += se1.b(((Integer) list.get(i)).intValue());
                i++;
            }
            return iB;
        }
        ex3 ex3Var = (ex3) list;
        int iB2 = 0;
        while (i < size) {
            iB2 += se1.b(ex3Var.e(i));
            i++;
        }
        return iB2;
    }

    public static int g(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof ig4)) {
            int iC = 0;
            while (i < size) {
                iC += se1.c(((Long) list.get(i)).longValue());
                i++;
            }
            return iC;
        }
        ig4 ig4Var = (ig4) list;
        int iC2 = 0;
        while (i < size) {
            iC2 += se1.c(ig4Var.e(i));
            i++;
        }
        return iC2;
    }

    public static int h(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof ex3)) {
            int iE = 0;
            while (i < size) {
                iE += se1.e(((Integer) list.get(i)).intValue());
                i++;
            }
            return iE;
        }
        ex3 ex3Var = (ex3) list;
        int iE2 = 0;
        while (i < size) {
            iE2 += se1.e(ex3Var.e(i));
            i++;
        }
        return iE2;
    }

    public static int i(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof ig4)) {
            int iF = 0;
            while (i < size) {
                iF += se1.f(((Long) list.get(i)).longValue());
                i++;
            }
            return iF;
        }
        ig4 ig4Var = (ig4) list;
        int iF2 = 0;
        while (i < size) {
            iF2 += se1.f(ig4Var.e(i));
            i++;
        }
        return iF2;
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
    public static void k(xm7 xm7Var, Object obj, Object obj2) {
        xm7Var.getClass();
        hb3 hb3Var = (hb3) obj;
        vm7 vm7Var = hb3Var.unknownFields;
        vm7 vm7Var2 = ((hb3) obj2).unknownFields;
        vm7 vm7Var3 = vm7.f;
        if (!vm7Var3.equals(vm7Var2)) {
            if (vm7Var3.equals(vm7Var)) {
                int i = vm7Var.a + vm7Var2.a;
                int[] iArrCopyOf = Arrays.copyOf(vm7Var.b, i);
                System.arraycopy(vm7Var2.b, 0, iArrCopyOf, vm7Var.a, vm7Var2.a);
                Object[] objArrCopyOf = Arrays.copyOf(vm7Var.c, i);
                System.arraycopy(vm7Var2.c, 0, objArrCopyOf, vm7Var.a, vm7Var2.a);
                vm7Var = new vm7(i, iArrCopyOf, objArrCopyOf, true);
            } else {
                vm7Var.getClass();
                if (!vm7Var2.equals(vm7Var3)) {
                    if (!vm7Var.e) {
                        b66.b();
                        return;
                    }
                    int i2 = vm7Var.a + vm7Var2.a;
                    vm7Var.a(i2);
                    System.arraycopy(vm7Var2.b, 0, vm7Var.b, vm7Var.a, vm7Var2.a);
                    System.arraycopy(vm7Var2.c, 0, vm7Var.c, vm7Var.a, vm7Var2.a);
                    vm7Var.a = i2;
                }
            }
        }
        hb3Var.unknownFields = vm7Var;
    }

    public static boolean l(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static void m(int i, List list, i86 i86Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        boolean z2 = list instanceof n50;
        se1 se1Var = (se1) i86Var.V;
        int i2 = 0;
        if (z2) {
            if (z) {
                se1Var.r(i, 2);
                se1Var.t(0);
                return;
            }
            return;
        }
        if (!z) {
            while (i2 < list.size()) {
                se1Var.h(i, ((Boolean) list.get(i2)).booleanValue());
                i2++;
            }
            return;
        }
        se1Var.r(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Boolean) list.get(i4)).getClass();
            boolean z3 = se1.b;
            i3++;
        }
        se1Var.t(i3);
        while (i2 < list.size()) {
            se1Var.g(((Boolean) list.get(i2)).booleanValue() ? (byte) 1 : (byte) 0);
            i2++;
        }
    }

    public static void n(int i, List list, i86 i86Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        boolean z2 = list instanceof lg2;
        se1 se1Var = (se1) i86Var.V;
        int i2 = 0;
        if (!z2) {
            if (!z) {
                while (i2 < list.size()) {
                    double dDoubleValue = ((Double) list.get(i2)).doubleValue();
                    se1Var.getClass();
                    se1Var.l(i, Double.doubleToRawLongBits(dDoubleValue));
                    i2++;
                }
                return;
            }
            se1Var.r(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Double) list.get(i4)).getClass();
                boolean z3 = se1.b;
                i3 += 8;
            }
            se1Var.t(i3);
            while (i2 < list.size()) {
                se1Var.m(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                i2++;
            }
            return;
        }
        lg2 lg2Var = (lg2) list;
        if (!z) {
            while (i2 < 0) {
                lg2Var.e(i2);
                double d = lg2Var.V[i2];
                se1Var.getClass();
                se1Var.l(i, Double.doubleToRawLongBits(d));
                i2++;
            }
            return;
        }
        se1Var.r(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < 0; i6++) {
            lg2Var.e(i6);
            double d2 = lg2Var.V[i6];
            boolean z4 = se1.b;
            i5 += 8;
        }
        se1Var.t(i5);
        while (i2 < 0) {
            lg2Var.e(i2);
            se1Var.m(Double.doubleToRawLongBits(lg2Var.V[i2]));
            i2++;
        }
    }

    public static void o(int i, List list, i86 i86Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        boolean z2 = list instanceof ex3;
        se1 se1Var = (se1) i86Var.V;
        int i2 = 0;
        if (!z2) {
            if (!z) {
                while (i2 < list.size()) {
                    se1Var.n(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            se1Var.r(i, 2);
            int iF = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iF += se1.f(((Integer) list.get(i3)).intValue());
            }
            se1Var.t(iF);
            while (i2 < list.size()) {
                se1Var.o(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        ex3 ex3Var = (ex3) list;
        if (!z) {
            while (i2 < 0) {
                se1Var.n(i, ex3Var.e(i2));
                i2++;
            }
            return;
        }
        se1Var.r(i, 2);
        int iF2 = 0;
        for (int i4 = 0; i4 < 0; i4++) {
            iF2 += se1.f(ex3Var.e(i4));
        }
        se1Var.t(iF2);
        while (i2 < 0) {
            se1Var.o(ex3Var.e(i2));
            i2++;
        }
    }

    public static void p(int i, List list, i86 i86Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        boolean z2 = list instanceof ex3;
        se1 se1Var = (se1) i86Var.V;
        int i2 = 0;
        if (!z2) {
            if (!z) {
                while (i2 < list.size()) {
                    se1Var.j(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            se1Var.r(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Integer) list.get(i4)).getClass();
                boolean z3 = se1.b;
                i3 += 4;
            }
            se1Var.t(i3);
            while (i2 < list.size()) {
                se1Var.k(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        ex3 ex3Var = (ex3) list;
        if (!z) {
            while (i2 < 0) {
                se1Var.j(i, ex3Var.e(i2));
                i2++;
            }
            return;
        }
        se1Var.r(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < 0; i6++) {
            ex3Var.e(i6);
            boolean z4 = se1.b;
            i5 += 4;
        }
        se1Var.t(i5);
        while (i2 < 0) {
            se1Var.k(ex3Var.e(i2));
            i2++;
        }
    }

    public static void q(int i, List list, i86 i86Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        boolean z2 = list instanceof ig4;
        se1 se1Var = (se1) i86Var.V;
        int i2 = 0;
        if (!z2) {
            if (!z) {
                while (i2 < list.size()) {
                    se1Var.l(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            se1Var.r(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Long) list.get(i4)).getClass();
                boolean z3 = se1.b;
                i3 += 8;
            }
            se1Var.t(i3);
            while (i2 < list.size()) {
                se1Var.m(((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        ig4 ig4Var = (ig4) list;
        if (!z) {
            while (i2 < 0) {
                se1Var.l(i, ig4Var.e(i2));
                i2++;
            }
            return;
        }
        se1Var.r(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < 0; i6++) {
            ig4Var.e(i6);
            boolean z4 = se1.b;
            i5 += 8;
        }
        se1Var.t(i5);
        while (i2 < 0) {
            se1Var.m(ig4Var.e(i2));
            i2++;
        }
    }

    public static void r(int i, List list, i86 i86Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        boolean z2 = list instanceof c13;
        se1 se1Var = (se1) i86Var.V;
        int i2 = 0;
        if (!z2) {
            if (!z) {
                while (i2 < list.size()) {
                    float fFloatValue = ((Float) list.get(i2)).floatValue();
                    se1Var.getClass();
                    se1Var.j(i, Float.floatToRawIntBits(fFloatValue));
                    i2++;
                }
                return;
            }
            se1Var.r(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Float) list.get(i4)).getClass();
                boolean z3 = se1.b;
                i3 += 4;
            }
            se1Var.t(i3);
            while (i2 < list.size()) {
                se1Var.k(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                i2++;
            }
            return;
        }
        c13 c13Var = (c13) list;
        if (!z) {
            while (i2 < 0) {
                c13Var.e(i2);
                float f = c13Var.V[i2];
                se1Var.getClass();
                se1Var.j(i, Float.floatToRawIntBits(f));
                i2++;
            }
            return;
        }
        se1Var.r(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < 0; i6++) {
            c13Var.e(i6);
            float f2 = c13Var.V[i6];
            boolean z4 = se1.b;
            i5 += 4;
        }
        se1Var.t(i5);
        while (i2 < 0) {
            c13Var.e(i2);
            se1Var.k(Float.floatToRawIntBits(c13Var.V[i2]));
            i2++;
        }
    }

    public static void s(int i, List list, i86 i86Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        boolean z2 = list instanceof ex3;
        se1 se1Var = (se1) i86Var.V;
        int i2 = 0;
        if (!z2) {
            if (!z) {
                while (i2 < list.size()) {
                    se1Var.n(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            se1Var.r(i, 2);
            int iF = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iF += se1.f(((Integer) list.get(i3)).intValue());
            }
            se1Var.t(iF);
            while (i2 < list.size()) {
                se1Var.o(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        ex3 ex3Var = (ex3) list;
        if (!z) {
            while (i2 < 0) {
                se1Var.n(i, ex3Var.e(i2));
                i2++;
            }
            return;
        }
        se1Var.r(i, 2);
        int iF2 = 0;
        for (int i4 = 0; i4 < 0; i4++) {
            iF2 += se1.f(ex3Var.e(i4));
        }
        se1Var.t(iF2);
        while (i2 < 0) {
            se1Var.o(ex3Var.e(i2));
            i2++;
        }
    }

    public static void t(int i, List list, i86 i86Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        boolean z2 = list instanceof ig4;
        se1 se1Var = (se1) i86Var.V;
        int i2 = 0;
        if (!z2) {
            if (!z) {
                while (i2 < list.size()) {
                    se1Var.u(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            se1Var.r(i, 2);
            int iF = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iF += se1.f(((Long) list.get(i3)).longValue());
            }
            se1Var.t(iF);
            while (i2 < list.size()) {
                se1Var.v(((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        ig4 ig4Var = (ig4) list;
        if (!z) {
            while (i2 < 0) {
                se1Var.u(i, ig4Var.e(i2));
                i2++;
            }
            return;
        }
        se1Var.r(i, 2);
        int iF2 = 0;
        for (int i4 = 0; i4 < 0; i4++) {
            iF2 += se1.f(ig4Var.e(i4));
        }
        se1Var.t(iF2);
        while (i2 < 0) {
            se1Var.v(ig4Var.e(i2));
            i2++;
        }
    }

    public static void u(int i, List list, i86 i86Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        boolean z2 = list instanceof ex3;
        se1 se1Var = (se1) i86Var.V;
        int i2 = 0;
        if (!z2) {
            if (!z) {
                while (i2 < list.size()) {
                    se1Var.j(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            se1Var.r(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Integer) list.get(i4)).getClass();
                boolean z3 = se1.b;
                i3 += 4;
            }
            se1Var.t(i3);
            while (i2 < list.size()) {
                se1Var.k(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        ex3 ex3Var = (ex3) list;
        if (!z) {
            while (i2 < 0) {
                se1Var.j(i, ex3Var.e(i2));
                i2++;
            }
            return;
        }
        se1Var.r(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < 0; i6++) {
            ex3Var.e(i6);
            boolean z4 = se1.b;
            i5 += 4;
        }
        se1Var.t(i5);
        while (i2 < 0) {
            se1Var.k(ex3Var.e(i2));
            i2++;
        }
    }

    public static void v(int i, List list, i86 i86Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        boolean z2 = list instanceof ig4;
        se1 se1Var = (se1) i86Var.V;
        int i2 = 0;
        if (!z2) {
            if (!z) {
                while (i2 < list.size()) {
                    se1Var.l(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            se1Var.r(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Long) list.get(i4)).getClass();
                boolean z3 = se1.b;
                i3 += 8;
            }
            se1Var.t(i3);
            while (i2 < list.size()) {
                se1Var.m(((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        ig4 ig4Var = (ig4) list;
        if (!z) {
            while (i2 < 0) {
                se1Var.l(i, ig4Var.e(i2));
                i2++;
            }
            return;
        }
        se1Var.r(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < 0; i6++) {
            ig4Var.e(i6);
            boolean z4 = se1.b;
            i5 += 8;
        }
        se1Var.t(i5);
        while (i2 < 0) {
            se1Var.m(ig4Var.e(i2));
            i2++;
        }
    }

    public static void w(int i, List list, i86 i86Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        boolean z2 = list instanceof ex3;
        se1 se1Var = (se1) i86Var.V;
        int i2 = 0;
        if (!z2) {
            if (!z) {
                while (i2 < list.size()) {
                    int iIntValue = ((Integer) list.get(i2)).intValue();
                    se1Var.s(i, (iIntValue >> 31) ^ (iIntValue << 1));
                    i2++;
                }
                return;
            }
            se1Var.r(i, 2);
            int iB = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iB += se1.b(((Integer) list.get(i3)).intValue());
            }
            se1Var.t(iB);
            while (i2 < list.size()) {
                int iIntValue2 = ((Integer) list.get(i2)).intValue();
                se1Var.t((iIntValue2 >> 31) ^ (iIntValue2 << 1));
                i2++;
            }
            return;
        }
        ex3 ex3Var = (ex3) list;
        if (!z) {
            while (i2 < 0) {
                int iE = ex3Var.e(i2);
                se1Var.s(i, (iE >> 31) ^ (iE << 1));
                i2++;
            }
            return;
        }
        se1Var.r(i, 2);
        int iB2 = 0;
        for (int i4 = 0; i4 < 0; i4++) {
            iB2 += se1.b(ex3Var.e(i4));
        }
        se1Var.t(iB2);
        while (i2 < 0) {
            int iE2 = ex3Var.e(i2);
            se1Var.t((iE2 >> 31) ^ (iE2 << 1));
            i2++;
        }
    }

    public static void x(int i, List list, i86 i86Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        boolean z2 = list instanceof ig4;
        se1 se1Var = (se1) i86Var.V;
        int i2 = 0;
        if (!z2) {
            if (!z) {
                while (i2 < list.size()) {
                    long jLongValue = ((Long) list.get(i2)).longValue();
                    se1Var.u(i, (jLongValue >> 63) ^ (jLongValue << 1));
                    i2++;
                }
                return;
            }
            se1Var.r(i, 2);
            int iC = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iC += se1.c(((Long) list.get(i3)).longValue());
            }
            se1Var.t(iC);
            while (i2 < list.size()) {
                long jLongValue2 = ((Long) list.get(i2)).longValue();
                se1Var.v((jLongValue2 >> 63) ^ (jLongValue2 << 1));
                i2++;
            }
            return;
        }
        ig4 ig4Var = (ig4) list;
        if (!z) {
            while (i2 < 0) {
                long jE = ig4Var.e(i2);
                se1Var.u(i, (jE >> 63) ^ (jE << 1));
                i2++;
            }
            return;
        }
        se1Var.r(i, 2);
        int iC2 = 0;
        for (int i4 = 0; i4 < 0; i4++) {
            iC2 += se1.c(ig4Var.e(i4));
        }
        se1Var.t(iC2);
        while (i2 < 0) {
            long jE2 = ig4Var.e(i2);
            se1Var.v((jE2 >> 63) ^ (jE2 << 1));
            i2++;
        }
    }

    public static void y(int i, List list, i86 i86Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        boolean z2 = list instanceof ex3;
        se1 se1Var = (se1) i86Var.V;
        int i2 = 0;
        if (!z2) {
            if (!z) {
                while (i2 < list.size()) {
                    se1Var.s(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            se1Var.r(i, 2);
            int iE = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iE += se1.e(((Integer) list.get(i3)).intValue());
            }
            se1Var.t(iE);
            while (i2 < list.size()) {
                se1Var.t(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        ex3 ex3Var = (ex3) list;
        if (!z) {
            while (i2 < 0) {
                se1Var.s(i, ex3Var.e(i2));
                i2++;
            }
            return;
        }
        se1Var.r(i, 2);
        int iE2 = 0;
        for (int i4 = 0; i4 < 0; i4++) {
            iE2 += se1.e(ex3Var.e(i4));
        }
        se1Var.t(iE2);
        while (i2 < 0) {
            se1Var.t(ex3Var.e(i2));
            i2++;
        }
    }

    public static void z(int i, List list, i86 i86Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        boolean z2 = list instanceof ig4;
        se1 se1Var = (se1) i86Var.V;
        int i2 = 0;
        if (!z2) {
            if (!z) {
                while (i2 < list.size()) {
                    se1Var.u(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            se1Var.r(i, 2);
            int iF = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iF += se1.f(((Long) list.get(i3)).longValue());
            }
            se1Var.t(iF);
            while (i2 < list.size()) {
                se1Var.v(((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        ig4 ig4Var = (ig4) list;
        if (!z) {
            while (i2 < 0) {
                se1Var.u(i, ig4Var.e(i2));
                i2++;
            }
            return;
        }
        se1Var.r(i, 2);
        int iF2 = 0;
        for (int i4 = 0; i4 < 0; i4++) {
            iF2 += se1.f(ig4Var.e(i4));
        }
        se1Var.t(iF2);
        while (i2 < 0) {
            se1Var.v(ig4Var.e(i2));
            i2++;
        }
    }

    public static Object j(Object obj, int i, vy3 vy3Var, Object obj2, xm7 xm7Var) {
        return obj2;
    }
}
