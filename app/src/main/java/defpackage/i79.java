package defpackage;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class i79 {
    public static final hu4 a;

    static {
        int i = my8.a;
        a = new hu4(29);
    }

    public static void a(int i, List list, zw7 zw7Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        vp vpVar = (vp) zw7Var.V;
        int i2 = 0;
        if (!(list instanceof q29)) {
            if (!z) {
                while (i2 < list.size()) {
                    int iIntValue = ((Integer) list.get(i2)).intValue();
                    vpVar.L(i, (iIntValue >> 31) ^ (iIntValue + iIntValue));
                    i2++;
                }
                return;
            }
            vpVar.K(i, 2);
            int iT = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                int iIntValue2 = ((Integer) list.get(i3)).intValue();
                iT += vp.T((iIntValue2 >> 31) ^ (iIntValue2 + iIntValue2));
            }
            vpVar.N(iT);
            while (i2 < list.size()) {
                int iIntValue3 = ((Integer) list.get(i2)).intValue();
                vpVar.N((iIntValue3 >> 31) ^ (iIntValue3 + iIntValue3));
                i2++;
            }
            return;
        }
        q29 q29Var = (q29) list;
        if (!z) {
            while (i2 < q29Var.W) {
                int iC = q29Var.c(i2);
                vpVar.L(i, (iC >> 31) ^ (iC + iC));
                i2++;
            }
            return;
        }
        vpVar.K(i, 2);
        int iT2 = 0;
        for (int i4 = 0; i4 < q29Var.W; i4++) {
            int iC2 = q29Var.c(i4);
            iT2 += vp.T((iC2 >> 31) ^ (iC2 + iC2));
        }
        vpVar.N(iT2);
        while (i2 < q29Var.W) {
            int iC3 = q29Var.c(i2);
            vpVar.N((iC3 >> 31) ^ (iC3 + iC3));
            i2++;
        }
    }

    public static void b(int i, List list, zw7 zw7Var, boolean z) throws ae1 {
        if (list == null || list.isEmpty()) {
            return;
        }
        vp vpVar = (vp) zw7Var.V;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                long jLongValue = ((Long) list.get(i2)).longValue();
                vpVar.P(i, (jLongValue >> 63) ^ (jLongValue + jLongValue));
                i2++;
            }
            return;
        }
        vpVar.K(i, 2);
        int iU = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            long jLongValue2 = ((Long) list.get(i3)).longValue();
            iU += vp.U((jLongValue2 >> 63) ^ (jLongValue2 + jLongValue2));
        }
        vpVar.N(iU);
        while (i2 < list.size()) {
            long jLongValue3 = ((Long) list.get(i2)).longValue();
            vpVar.R((jLongValue3 >> 63) ^ (jLongValue3 + jLongValue3));
            i2++;
        }
    }

    public static void c(int i, List list, zw7 zw7Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        vp vpVar = (vp) zw7Var.V;
        int i2 = 0;
        if (!(list instanceof q29)) {
            if (!z) {
                while (i2 < list.size()) {
                    vpVar.L(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            vpVar.K(i, 2);
            int iT = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iT += vp.T(((Integer) list.get(i3)).intValue());
            }
            vpVar.N(iT);
            while (i2 < list.size()) {
                vpVar.N(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        q29 q29Var = (q29) list;
        if (!z) {
            while (i2 < q29Var.W) {
                vpVar.L(i, q29Var.c(i2));
                i2++;
            }
            return;
        }
        vpVar.K(i, 2);
        int iT2 = 0;
        for (int i4 = 0; i4 < q29Var.W; i4++) {
            iT2 += vp.T(q29Var.c(i4));
        }
        vpVar.N(iT2);
        while (i2 < q29Var.W) {
            vpVar.N(q29Var.c(i2));
            i2++;
        }
    }

    public static void d(int i, List list, zw7 zw7Var, boolean z) throws ae1 {
        if (list == null || list.isEmpty()) {
            return;
        }
        vp vpVar = (vp) zw7Var.V;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                vpVar.P(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        vpVar.K(i, 2);
        int iU = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iU += vp.U(((Long) list.get(i3)).longValue());
        }
        vpVar.N(iU);
        while (i2 < list.size()) {
            vpVar.R(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static boolean e(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static int f(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof q29)) {
            int iU = 0;
            while (i < size) {
                iU += vp.U(((Integer) list.get(i)).intValue());
                i++;
            }
            return iU;
        }
        q29 q29Var = (q29) list;
        int iU2 = 0;
        while (i < size) {
            iU2 += vp.U(q29Var.c(i));
            i++;
        }
        return iU2;
    }

    public static int g(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (vp.T(i << 3) + 4) * size;
    }

    public static int h(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (vp.T(i << 3) + 8) * size;
    }

    public static int i(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof q29)) {
            int iU = 0;
            while (i < size) {
                iU += vp.U(((Integer) list.get(i)).intValue());
                i++;
            }
            return iU;
        }
        q29 q29Var = (q29) list;
        int iU2 = 0;
        while (i < size) {
            iU2 += vp.U(q29Var.c(i));
            i++;
        }
        return iU2;
    }

    public static int j(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iU = 0;
        for (int i = 0; i < size; i++) {
            iU += vp.U(((Long) list.get(i)).longValue());
        }
        return iU;
    }

    public static int k(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof q29)) {
            int iT = 0;
            while (i < size) {
                int iIntValue = ((Integer) list.get(i)).intValue();
                iT += vp.T((iIntValue >> 31) ^ (iIntValue + iIntValue));
                i++;
            }
            return iT;
        }
        q29 q29Var = (q29) list;
        int iT2 = 0;
        while (i < size) {
            int iC = q29Var.c(i);
            iT2 += vp.T((iC >> 31) ^ (iC + iC));
            i++;
        }
        return iT2;
    }

    public static int l(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iU = 0;
        for (int i = 0; i < size; i++) {
            long jLongValue = ((Long) list.get(i)).longValue();
            iU += vp.U((jLongValue >> 63) ^ (jLongValue + jLongValue));
        }
        return iU;
    }

    public static int m(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof q29)) {
            int iT = 0;
            while (i < size) {
                iT += vp.T(((Integer) list.get(i)).intValue());
                i++;
            }
            return iT;
        }
        q29 q29Var = (q29) list;
        int iT2 = 0;
        while (i < size) {
            iT2 += vp.T(q29Var.c(i));
            i++;
        }
        return iT2;
    }

    public static int n(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iU = 0;
        for (int i = 0; i < size; i++) {
            iU += vp.U(((Long) list.get(i)).longValue());
        }
        return iU;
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
    public static void o(Object obj, Object obj2) {
        n29 n29Var = (n29) obj;
        z89 z89Var = n29Var.zzc;
        z89 z89Var2 = ((n29) obj2).zzc;
        z89 z89Var3 = z89.f;
        if (!z89Var3.equals(z89Var2)) {
            if (z89Var3.equals(z89Var)) {
                int i = z89Var.a + z89Var2.a;
                int[] iArrCopyOf = Arrays.copyOf(z89Var.b, i);
                System.arraycopy(z89Var2.b, 0, iArrCopyOf, z89Var.a, z89Var2.a);
                Object[] objArrCopyOf = Arrays.copyOf(z89Var.c, i);
                System.arraycopy(z89Var2.c, 0, objArrCopyOf, z89Var.a, z89Var2.a);
                z89Var = new z89(i, iArrCopyOf, objArrCopyOf, true);
            } else {
                z89Var.getClass();
                if (!z89Var2.equals(z89Var3)) {
                    if (!z89Var.e) {
                        b66.b();
                        return;
                    }
                    int i2 = z89Var.a + z89Var2.a;
                    z89Var.e(i2);
                    System.arraycopy(z89Var2.b, 0, z89Var.b, z89Var.a, z89Var2.a);
                    System.arraycopy(z89Var2.c, 0, z89Var.c, z89Var.a, z89Var2.a);
                    z89Var.a = i2;
                }
            }
        }
        n29Var.zzc = z89Var;
    }

    public static void p(int i, List list, zw7 zw7Var, boolean z) throws ae1 {
        if (list == null || list.isEmpty()) {
            return;
        }
        vp vpVar = (vp) zw7Var.V;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                boolean zBooleanValue = ((Boolean) list.get(i2)).booleanValue();
                vpVar.N(i << 3);
                vpVar.s(zBooleanValue ? (byte) 1 : (byte) 0);
                i2++;
            }
            return;
        }
        vpVar.K(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Boolean) list.get(i4)).getClass();
            i3++;
        }
        vpVar.N(i3);
        while (i2 < list.size()) {
            vpVar.s(((Boolean) list.get(i2)).booleanValue() ? (byte) 1 : (byte) 0);
            i2++;
        }
    }

    public static void q(int i, List list, zw7 zw7Var, boolean z) throws ae1 {
        if (list == null || list.isEmpty()) {
            return;
        }
        vp vpVar = (vp) zw7Var.V;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                vpVar.C(i, Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                i2++;
            }
            return;
        }
        vpVar.K(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Double) list.get(i4)).getClass();
            i3 += 8;
        }
        vpVar.N(i3);
        while (i2 < list.size()) {
            vpVar.D(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
            i2++;
        }
    }

    public static void r(int i, List list, zw7 zw7Var, boolean z) throws ae1 {
        if (list == null || list.isEmpty()) {
            return;
        }
        vp vpVar = (vp) zw7Var.V;
        int i2 = 0;
        if (!(list instanceof q29)) {
            if (!z) {
                while (i2 < list.size()) {
                    vpVar.E(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            vpVar.K(i, 2);
            int iU = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iU += vp.U(((Integer) list.get(i3)).intValue());
            }
            vpVar.N(iU);
            while (i2 < list.size()) {
                vpVar.F(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        q29 q29Var = (q29) list;
        if (!z) {
            while (i2 < q29Var.W) {
                vpVar.E(i, q29Var.c(i2));
                i2++;
            }
            return;
        }
        vpVar.K(i, 2);
        int iU2 = 0;
        for (int i4 = 0; i4 < q29Var.W; i4++) {
            iU2 += vp.U(q29Var.c(i4));
        }
        vpVar.N(iU2);
        while (i2 < q29Var.W) {
            vpVar.F(q29Var.c(i2));
            i2++;
        }
    }

    public static void s(int i, List list, zw7 zw7Var, boolean z) throws ae1 {
        if (list == null || list.isEmpty()) {
            return;
        }
        vp vpVar = (vp) zw7Var.V;
        int i2 = 0;
        if (!(list instanceof q29)) {
            if (!z) {
                while (i2 < list.size()) {
                    vpVar.A(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            vpVar.K(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Integer) list.get(i4)).getClass();
                i3 += 4;
            }
            vpVar.N(i3);
            while (i2 < list.size()) {
                vpVar.B(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        q29 q29Var = (q29) list;
        if (!z) {
            while (i2 < q29Var.W) {
                vpVar.A(i, q29Var.c(i2));
                i2++;
            }
            return;
        }
        vpVar.K(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < q29Var.W; i6++) {
            q29Var.c(i6);
            i5 += 4;
        }
        vpVar.N(i5);
        while (i2 < q29Var.W) {
            vpVar.B(q29Var.c(i2));
            i2++;
        }
    }

    public static void t(int i, List list, zw7 zw7Var, boolean z) throws ae1 {
        if (list == null || list.isEmpty()) {
            return;
        }
        vp vpVar = (vp) zw7Var.V;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                vpVar.C(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        vpVar.K(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            i3 += 8;
        }
        vpVar.N(i3);
        while (i2 < list.size()) {
            vpVar.D(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void u(int i, List list, zw7 zw7Var, boolean z) throws ae1 {
        if (list == null || list.isEmpty()) {
            return;
        }
        vp vpVar = (vp) zw7Var.V;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                vpVar.A(i, Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                i2++;
            }
            return;
        }
        vpVar.K(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Float) list.get(i4)).getClass();
            i3 += 4;
        }
        vpVar.N(i3);
        while (i2 < list.size()) {
            vpVar.B(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
            i2++;
        }
    }

    public static void v(int i, List list, zw7 zw7Var, boolean z) throws ae1 {
        if (list == null || list.isEmpty()) {
            return;
        }
        vp vpVar = (vp) zw7Var.V;
        int i2 = 0;
        if (!(list instanceof q29)) {
            if (!z) {
                while (i2 < list.size()) {
                    vpVar.E(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            vpVar.K(i, 2);
            int iU = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iU += vp.U(((Integer) list.get(i3)).intValue());
            }
            vpVar.N(iU);
            while (i2 < list.size()) {
                vpVar.F(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        q29 q29Var = (q29) list;
        if (!z) {
            while (i2 < q29Var.W) {
                vpVar.E(i, q29Var.c(i2));
                i2++;
            }
            return;
        }
        vpVar.K(i, 2);
        int iU2 = 0;
        for (int i4 = 0; i4 < q29Var.W; i4++) {
            iU2 += vp.U(q29Var.c(i4));
        }
        vpVar.N(iU2);
        while (i2 < q29Var.W) {
            vpVar.F(q29Var.c(i2));
            i2++;
        }
    }

    public static void w(int i, List list, zw7 zw7Var, boolean z) throws ae1 {
        if (list == null || list.isEmpty()) {
            return;
        }
        vp vpVar = (vp) zw7Var.V;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                vpVar.P(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        vpVar.K(i, 2);
        int iU = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iU += vp.U(((Long) list.get(i3)).longValue());
        }
        vpVar.N(iU);
        while (i2 < list.size()) {
            vpVar.R(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void x(int i, List list, zw7 zw7Var, boolean z) throws ae1 {
        if (list == null || list.isEmpty()) {
            return;
        }
        vp vpVar = (vp) zw7Var.V;
        int i2 = 0;
        if (!(list instanceof q29)) {
            if (!z) {
                while (i2 < list.size()) {
                    vpVar.A(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            vpVar.K(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Integer) list.get(i4)).getClass();
                i3 += 4;
            }
            vpVar.N(i3);
            while (i2 < list.size()) {
                vpVar.B(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        q29 q29Var = (q29) list;
        if (!z) {
            while (i2 < q29Var.W) {
                vpVar.A(i, q29Var.c(i2));
                i2++;
            }
            return;
        }
        vpVar.K(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < q29Var.W; i6++) {
            q29Var.c(i6);
            i5 += 4;
        }
        vpVar.N(i5);
        while (i2 < q29Var.W) {
            vpVar.B(q29Var.c(i2));
            i2++;
        }
    }

    public static void y(int i, List list, zw7 zw7Var, boolean z) throws ae1 {
        if (list == null || list.isEmpty()) {
            return;
        }
        vp vpVar = (vp) zw7Var.V;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                vpVar.C(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        vpVar.K(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            i3 += 8;
        }
        vpVar.N(i3);
        while (i2 < list.size()) {
            vpVar.D(((Long) list.get(i2)).longValue());
            i2++;
        }
    }
}
