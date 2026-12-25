package defpackage;

import java.util.Arrays;
import java.util.List;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class bc6 {
    public static final Class a;
    public static final ym7 b;
    public static final ym7 c;

    static {
        Class<?> cls;
        Class<?> cls2;
        xw5 xw5Var = xw5.c;
        ym7 ym7Var = null;
        try {
            cls = Class.forName("androidx.datastore.preferences.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            cls = null;
        }
        a = cls;
        try {
            xw5 xw5Var2 = xw5.c;
            try {
                cls2 = Class.forName("androidx.datastore.preferences.protobuf.UnknownFieldSetSchema");
            } catch (Throwable unused2) {
                cls2 = null;
            }
            if (cls2 != null) {
                ym7Var = (ym7) cls2.getConstructor(null).newInstance(null);
            }
        } catch (Throwable unused3) {
        }
        b = ym7Var;
        c = new ym7();
    }

    public static int a(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iJ = 0;
        for (int i = 0; i < size; i++) {
            iJ += re1.j(((Integer) list.get(i)).intValue());
        }
        return iJ;
    }

    public static int b(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (re1.h(i) + 4) * size;
    }

    public static int c(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (re1.h(i) + 8) * size;
    }

    public static int d(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iJ = 0;
        for (int i = 0; i < size; i++) {
            iJ += re1.j(((Integer) list.get(i)).intValue());
        }
        return iJ;
    }

    public static int e(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iJ = 0;
        for (int i = 0; i < size; i++) {
            iJ += re1.j(((Long) list.get(i)).longValue());
        }
        return iJ;
    }

    public static int f(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            int iIntValue = ((Integer) list.get(i2)).intValue();
            i += re1.i((iIntValue >> 31) ^ (iIntValue << 1));
        }
        return i;
    }

    public static int g(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iJ = 0;
        for (int i = 0; i < size; i++) {
            long jLongValue = ((Long) list.get(i)).longValue();
            iJ += re1.j((jLongValue >> 63) ^ (jLongValue << 1));
        }
        return iJ;
    }

    public static int h(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += re1.i(((Integer) list.get(i2)).intValue());
        }
        return i;
    }

    public static int i(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iJ = 0;
        for (int i = 0; i < size; i++) {
            iJ += re1.j(((Long) list.get(i)).longValue());
        }
        return iJ;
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
    public static void k(ym7 ym7Var, Object obj, Object obj2) {
        ym7Var.getClass();
        ib3 ib3Var = (ib3) obj;
        wm7 wm7Var = ib3Var.unknownFields;
        wm7 wm7Var2 = ((ib3) obj2).unknownFields;
        wm7 wm7Var3 = wm7.f;
        if (!wm7Var3.equals(wm7Var2)) {
            if (wm7Var3.equals(wm7Var)) {
                int i = wm7Var.a + wm7Var2.a;
                int[] iArrCopyOf = Arrays.copyOf(wm7Var.b, i);
                System.arraycopy(wm7Var2.b, 0, iArrCopyOf, wm7Var.a, wm7Var2.a);
                Object[] objArrCopyOf = Arrays.copyOf(wm7Var.c, i);
                System.arraycopy(wm7Var2.c, 0, objArrCopyOf, wm7Var.a, wm7Var2.a);
                wm7Var = new wm7(i, iArrCopyOf, objArrCopyOf, true);
            } else {
                wm7Var.getClass();
                if (!wm7Var2.equals(wm7Var3)) {
                    if (!wm7Var.e) {
                        b66.b();
                        return;
                    }
                    int i2 = wm7Var.a + wm7Var2.a;
                    wm7Var.a(i2);
                    System.arraycopy(wm7Var2.b, 0, wm7Var.b, wm7Var.a, wm7Var2.a);
                    System.arraycopy(wm7Var2.c, 0, wm7Var.c, wm7Var.a, wm7Var2.a);
                    wm7Var.a = i2;
                }
            }
        }
        ib3Var.unknownFields = wm7Var;
    }

    public static boolean l(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static void m(int i, List list, i36 i36Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        re1 re1Var = (re1) i36Var.V;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                re1Var.o(i, ((Boolean) list.get(i2)).booleanValue());
                i2++;
            }
            return;
        }
        re1Var.B(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Boolean) list.get(i4)).getClass();
            Logger logger = re1.f;
            i3++;
        }
        re1Var.D(i3);
        while (i2 < list.size()) {
            re1Var.m(((Boolean) list.get(i2)).booleanValue() ? (byte) 1 : (byte) 0);
            i2++;
        }
    }

    public static void n(int i, List list, i36 i36Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        re1 re1Var = (re1) i36Var.V;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                double dDoubleValue = ((Double) list.get(i2)).doubleValue();
                re1Var.getClass();
                re1Var.t(i, Double.doubleToRawLongBits(dDoubleValue));
                i2++;
            }
            return;
        }
        re1Var.B(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Double) list.get(i4)).getClass();
            Logger logger = re1.f;
            i3 += 8;
        }
        re1Var.D(i3);
        while (i2 < list.size()) {
            re1Var.u(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
            i2++;
        }
    }

    public static void o(int i, List list, i36 i36Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        re1 re1Var = (re1) i36Var.V;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                re1Var.v(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        re1Var.B(i, 2);
        int iJ = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iJ += re1.j(((Integer) list.get(i3)).intValue());
        }
        re1Var.D(iJ);
        while (i2 < list.size()) {
            re1Var.w(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static void p(int i, List list, i36 i36Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        re1 re1Var = (re1) i36Var.V;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                re1Var.r(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        re1Var.B(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Integer) list.get(i4)).getClass();
            Logger logger = re1.f;
            i3 += 4;
        }
        re1Var.D(i3);
        while (i2 < list.size()) {
            re1Var.s(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static void q(int i, List list, i36 i36Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        re1 re1Var = (re1) i36Var.V;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                re1Var.t(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        re1Var.B(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            Logger logger = re1.f;
            i3 += 8;
        }
        re1Var.D(i3);
        while (i2 < list.size()) {
            re1Var.u(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void r(int i, List list, i36 i36Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        re1 re1Var = (re1) i36Var.V;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                float fFloatValue = ((Float) list.get(i2)).floatValue();
                re1Var.getClass();
                re1Var.r(i, Float.floatToRawIntBits(fFloatValue));
                i2++;
            }
            return;
        }
        re1Var.B(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Float) list.get(i4)).getClass();
            Logger logger = re1.f;
            i3 += 4;
        }
        re1Var.D(i3);
        while (i2 < list.size()) {
            re1Var.s(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
            i2++;
        }
    }

    public static void s(int i, List list, i36 i36Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        re1 re1Var = (re1) i36Var.V;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                re1Var.v(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        re1Var.B(i, 2);
        int iJ = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iJ += re1.j(((Integer) list.get(i3)).intValue());
        }
        re1Var.D(iJ);
        while (i2 < list.size()) {
            re1Var.w(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static void t(int i, List list, i36 i36Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        re1 re1Var = (re1) i36Var.V;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                re1Var.E(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        re1Var.B(i, 2);
        int iJ = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iJ += re1.j(((Long) list.get(i3)).longValue());
        }
        re1Var.D(iJ);
        while (i2 < list.size()) {
            re1Var.F(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void u(int i, List list, i36 i36Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        re1 re1Var = (re1) i36Var.V;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                re1Var.r(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        re1Var.B(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Integer) list.get(i4)).getClass();
            Logger logger = re1.f;
            i3 += 4;
        }
        re1Var.D(i3);
        while (i2 < list.size()) {
            re1Var.s(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static void v(int i, List list, i36 i36Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        re1 re1Var = (re1) i36Var.V;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                re1Var.t(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        re1Var.B(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            Logger logger = re1.f;
            i3 += 8;
        }
        re1Var.D(i3);
        while (i2 < list.size()) {
            re1Var.u(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void w(int i, List list, i36 i36Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        re1 re1Var = (re1) i36Var.V;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                int iIntValue = ((Integer) list.get(i2)).intValue();
                re1Var.C(i, (iIntValue >> 31) ^ (iIntValue << 1));
                i2++;
            }
            return;
        }
        re1Var.B(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            int iIntValue2 = ((Integer) list.get(i4)).intValue();
            i3 += re1.i((iIntValue2 >> 31) ^ (iIntValue2 << 1));
        }
        re1Var.D(i3);
        while (i2 < list.size()) {
            int iIntValue3 = ((Integer) list.get(i2)).intValue();
            re1Var.D((iIntValue3 >> 31) ^ (iIntValue3 << 1));
            i2++;
        }
    }

    public static void x(int i, List list, i36 i36Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        re1 re1Var = (re1) i36Var.V;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                long jLongValue = ((Long) list.get(i2)).longValue();
                re1Var.E(i, (jLongValue >> 63) ^ (jLongValue << 1));
                i2++;
            }
            return;
        }
        re1Var.B(i, 2);
        int iJ = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            long jLongValue2 = ((Long) list.get(i3)).longValue();
            iJ += re1.j((jLongValue2 >> 63) ^ (jLongValue2 << 1));
        }
        re1Var.D(iJ);
        while (i2 < list.size()) {
            long jLongValue3 = ((Long) list.get(i2)).longValue();
            re1Var.F((jLongValue3 >> 63) ^ (jLongValue3 << 1));
            i2++;
        }
    }

    public static void y(int i, List list, i36 i36Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        re1 re1Var = (re1) i36Var.V;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                re1Var.C(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        re1Var.B(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += re1.i(((Integer) list.get(i4)).intValue());
        }
        re1Var.D(i3);
        while (i2 < list.size()) {
            re1Var.D(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static void z(int i, List list, i36 i36Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        re1 re1Var = (re1) i36Var.V;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                re1Var.E(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        re1Var.B(i, 2);
        int iJ = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iJ += re1.j(((Long) list.get(i3)).longValue());
        }
        re1Var.D(iJ);
        while (i2 < list.size()) {
            re1Var.F(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static Object j(Object obj, int i, wy3 wy3Var, Object obj2, ym7 ym7Var) {
        return obj2;
    }
}
