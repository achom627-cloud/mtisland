package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class qz8 implements ou7 {
    public static final ij1 a = new ij1(552811482, false, new sj1(0));
    public static kt3 b;

    public static ArrayList d(Object... objArr) {
        return objArr.length == 0 ? new ArrayList() : new ArrayList(new ns(objArr, true));
    }

    public static int e(ArrayList arrayList, Comparable comparable) {
        int size = arrayList.size();
        arrayList.getClass();
        o(arrayList.size(), size);
        int i = size - 1;
        int i2 = 0;
        while (i2 <= i) {
            int i3 = (i2 + i) >>> 1;
            int iA = x19.a((Comparable) arrayList.get(i3), comparable);
            if (iA < 0) {
                i2 = i3 + 1;
            } else {
                if (iA <= 0) {
                    return i3;
                }
                i = i3 - 1;
            }
        }
        return -(i2 + 1);
    }

    public static pd4 f(pd4 pd4Var) {
        pd4Var.j();
        pd4Var.W = true;
        return pd4Var.V > 0 ? pd4Var : pd4.X;
    }

    public static pd4 g() {
        return new pd4(10);
    }

    public static ox3 h(Collection collection) {
        collection.getClass();
        return new ox3(0, collection.size() - 1, 1);
    }

    public static int i(List list) {
        list.getClass();
        return list.size() - 1;
    }

    public static final kt3 j() {
        kt3 kt3Var = b;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.Movie", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5Var = new bj5(0);
        bj5Var.j(4.0f, 6.47f);
        bj5Var.h(5.76f, 10.0f);
        bj5Var.f(20.0f);
        bj5Var.o(8.0f);
        bj5Var.f(4.0f);
        bj5Var.n(6.47f);
        bj5Var.j(22.0f, 4.0f);
        bj5Var.g(-4.0f);
        bj5Var.i(2.0f, 4.0f);
        bj5Var.g(-3.0f);
        bj5Var.i(-2.0f, -4.0f);
        bj5Var.g(-2.0f);
        bj5Var.i(2.0f, 4.0f);
        bj5Var.g(-3.0f);
        bj5Var.i(-2.0f, -4.0f);
        bj5Var.f(8.0f);
        bj5Var.i(2.0f, 4.0f);
        bj5Var.f(7.0f);
        bj5Var.h(5.0f, 4.0f);
        bj5Var.f(4.0f);
        bj5Var.e(-1.1f, 0.0f, -1.99f, 0.9f, -1.99f, 2.0f);
        bj5Var.h(2.0f, 18.0f);
        bj5Var.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        bj5Var.g(16.0f);
        bj5Var.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        bj5Var.n(4.0f);
        bj5Var.c();
        jt3.a(jt3Var, bj5Var.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        b = kt3VarB;
        return kt3VarB;
    }

    public static List k(Object obj) {
        List listSingletonList = Collections.singletonList(obj);
        listSingletonList.getClass();
        return listSingletonList;
    }

    public static List l(Object... objArr) {
        if (objArr.length <= 0) {
            return kr2.U;
        }
        List listAsList = Arrays.asList(objArr);
        listAsList.getClass();
        return listAsList;
    }

    public static ArrayList m(Object... objArr) {
        return objArr.length == 0 ? new ArrayList() : new ArrayList(new ns(objArr, true));
    }

    public static final List n(List list) {
        int size = list.size();
        if (size != 0) {
            return size != 1 ? list : k(list.get(0));
        }
        return kr2.U;
    }

    public static final void o(int i, int i2) {
        if (i2 < 0) {
            ev2.o(j33.m(i2, "fromIndex (0) is greater than toIndex (", ")."));
        } else {
            if (i2 <= i) {
                return;
            }
            ev2.j(kq5.k(i2, i, "toIndex (", ") is greater than size (", ")."));
        }
    }

    public static void p() {
        throw new ArithmeticException("Count overflow has happened.");
    }

    public static void q() {
        throw new ArithmeticException("Index overflow has happened.");
    }

    @Override // defpackage.ou7
    public void b() {
    }

    @Override // defpackage.ou7
    public void c() {
    }
}
