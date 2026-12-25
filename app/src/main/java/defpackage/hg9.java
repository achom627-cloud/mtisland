package defpackage;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class hg9 {
    public static final rl6[] a = new rl6[0];

    public static final Set a(rl6 rl6Var) {
        rl6Var.getClass();
        if (rl6Var instanceof xc0) {
            return ((xc0) rl6Var).g();
        }
        HashSet hashSet = new HashSet(rl6Var.d());
        int iD = rl6Var.d();
        for (int i = 0; i < iD; i++) {
            hashSet.add(rl6Var.e(i));
        }
        return hashSet;
    }

    public static final rl6[] b(List list) {
        rl6[] rl6VarArr;
        if (list == null || list.isEmpty()) {
            list = null;
        }
        return (list == null || (rl6VarArr = (rl6[]) list.toArray(new rl6[0])) == null) ? a : rl6VarArr;
    }

    public static final boolean c(long j, long j2) {
        return j == j2;
    }

    public static final pb1 d(q34 q34Var) {
        q34Var.getClass();
        g34 g34VarC = q34Var.c();
        if (g34VarC instanceof pb1) {
            return (pb1) g34VarC;
        }
        if (!(g34VarC instanceof rj7)) {
            e83.y(g34VarC, "Only KClass supported as classifier, got ");
            return null;
        }
        throw new IllegalArgumentException("Captured type parameter " + g34VarC + " from generic non-reified function. Such functionality cannot be supported because " + g34VarC + " is erased, either specify serializer explicitly or make calling function inline with reified " + g34VarC + '.');
    }

    public static final void e(pb1 pb1Var) {
        pb1Var.getClass();
        String strD = pb1Var.d();
        if (strD == null) {
            strD = "<local class name not available>";
        }
        throw new xl6(kq5.o("Serializer for class '", strD, "' is not found.\nPlease ensure that class is marked as '@Serializable' and that the serialization compiler plugin is applied.\n"));
    }

    public static String f(long j) {
        return kq5.m(j, "PointerId(value=", ")");
    }

    public static final k21 g(k21 k21Var, es4 es4Var) {
        k21Var.getClass();
        es4Var.getClass();
        er3 er3Var = es4Var.a;
        er3 er3Var2 = es4Var.b;
        gr3 gr3Var = es4Var.c;
        gr3 gr3Var2 = es4Var.d;
        pq3 pq3Var = es4Var.e;
        pq3 pq3Var2 = es4Var.f;
        long j = es4Var.g;
        long j2 = es4Var.h;
        return k21.a(k21Var, 0, null, 0L, null, null, null, null, null, null, null, null, null, null, 0.0f, 0.0f, false, false, false, false, null, j, true, j, true, j2, true, j2, true, er3Var, er3Var2, gr3Var, gr3Var2, 0L, 0L, null, null, pq3Var, pq3Var2, null, -1, -1, -8386561, 32755);
    }

    public static final nv2 h(nv2 nv2Var, es4 es4Var) {
        nv2Var.getClass();
        es4Var.getClass();
        er3 er3Var = es4Var.a;
        er3 er3Var2 = es4Var.b;
        gr3 gr3Var = es4Var.c;
        gr3 gr3Var2 = es4Var.d;
        pq3 pq3Var = es4Var.e;
        pq3 pq3Var2 = es4Var.f;
        long j = es4Var.g;
        long j2 = es4Var.h;
        return nv2.a(nv2Var, gr3Var, gr3Var2, pq3Var, pq3Var2, j, j2, j, j2, true, true, true, true, 0, 0, er3Var, er3Var2, null, null, 0L, 0L, false, false, null, null, 1072939011);
    }
}
