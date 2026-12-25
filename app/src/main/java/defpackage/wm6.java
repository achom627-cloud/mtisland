package defpackage;

import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class wm6 {
    public static kt3 a;

    public static sm6 a(sm6 sm6Var) {
        jl4 jl4Var = sm6Var.U;
        jl4Var.b();
        return jl4Var.c0 > 0 ? sm6Var : sm6.V;
    }

    public static final kt3 b() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.GraphicEq", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5Var = new bj5(0);
        bj5Var.j(7.0f, 18.0f);
        bj5Var.g(2.0f);
        bj5Var.h(9.0f, 6.0f);
        j33.s(bj5Var, 7.0f, 6.0f, 12.0f);
        bj5Var.j(11.0f, 22.0f);
        uq1.C(bj5Var, 2.0f, 13.0f, 2.0f, -2.0f);
        bj5Var.o(20.0f);
        bj5Var.c();
        bj5Var.j(3.0f, 14.0f);
        bj5Var.g(2.0f);
        bj5Var.o(-4.0f);
        bj5Var.h(3.0f, 10.0f);
        bj5Var.o(4.0f);
        bj5Var.c();
        bj5Var.j(15.0f, 18.0f);
        uq1.C(bj5Var, 2.0f, 17.0f, 6.0f, -2.0f);
        bj5Var.o(12.0f);
        bj5Var.c();
        bj5Var.j(19.0f, 10.0f);
        bj5Var.o(4.0f);
        bj5Var.g(2.0f);
        bj5Var.o(-4.0f);
        bj5Var.g(-2.0f);
        bj5Var.c();
        jt3.a(jt3Var, bj5Var.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }

    public static LinkedHashSet c(Set set, Object obj) {
        set.getClass();
        LinkedHashSet linkedHashSet = new LinkedHashSet(xl4.d(set.size()));
        boolean z = false;
        for (Object obj2 : set) {
            boolean z2 = true;
            if (!z && oz3.d(obj2, obj)) {
                z = true;
                z2 = false;
            }
            if (z2) {
                linkedHashSet.add(obj2);
            }
        }
        return linkedHashSet;
    }

    public static Set d(Set set, Iterable iterable) {
        set.getClass();
        iterable.getClass();
        Collection<?> collectionM0 = iterable instanceof Collection ? (Collection) iterable : df1.m0(iterable);
        if (collectionM0.isEmpty()) {
            return df1.r0(set);
        }
        if (!(collectionM0 instanceof Set)) {
            LinkedHashSet linkedHashSet = new LinkedHashSet(set);
            linkedHashSet.removeAll(collectionM0);
            return linkedHashSet;
        }
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        for (Object obj : set) {
            if (!((Set) collectionM0).contains(obj)) {
                linkedHashSet2.add(obj);
            }
        }
        return linkedHashSet2;
    }

    public static LinkedHashSet e(Set set, Iterable iterable) {
        int size;
        set.getClass();
        iterable.getClass();
        Integer numValueOf = iterable instanceof Collection ? Integer.valueOf(((Collection) iterable).size()) : null;
        if (numValueOf != null) {
            size = set.size() + numValueOf.intValue();
        } else {
            size = set.size() * 2;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(xl4.d(size));
        linkedHashSet.addAll(set);
        df1.w(linkedHashSet, iterable);
        return linkedHashSet;
    }

    public static LinkedHashSet f(Set set, Object obj) {
        set.getClass();
        LinkedHashSet linkedHashSet = new LinkedHashSet(xl4.d(set.size() + 1));
        linkedHashSet.addAll(set);
        linkedHashSet.add(obj);
        return linkedHashSet;
    }

    public static Set g(Object obj) {
        Set setSingleton = Collections.singleton(obj);
        setSingleton.getClass();
        return setSingleton;
    }
}
