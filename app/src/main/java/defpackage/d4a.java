package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class d4a {
    public static kt3 a;

    public static final void a(Object obj, lu4 lu4Var, ra3 ra3Var) {
        e4a.a(new cu(obj, (st) ra3Var.j(bf4.a), ct6.a((Context) ra3Var.j(id.b))), lu4Var, zt.o0, ro3.Z, yo1.b, ra3Var, 48, 0);
    }

    public static wd1 b(List list, z83 z83Var, n93 n93Var) {
        Object next;
        list.getClass();
        Iterator it = list.iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                Comparable comparable = (Comparable) z83Var.n(next);
                do {
                    Object next2 = it.next();
                    Comparable comparable2 = (Comparable) z83Var.n(next2);
                    if (comparable.compareTo(comparable2) < 0) {
                        next = next2;
                        comparable = comparable2;
                    }
                } while (it.hasNext());
            }
        } else {
            next = null;
        }
        if (next == null) {
            b66.l("Unable to build char tree from an empty list");
            return null;
        }
        ((Number) z83Var.n(next)).intValue();
        if (!list.isEmpty()) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                if (((Number) z83Var.n(it2.next())).intValue() == 0) {
                    ev2.o("There should be no empty entries");
                    return null;
                }
            }
        }
        ArrayList arrayList = new ArrayList();
        c(arrayList, list, 0, z83Var, n93Var);
        arrayList.trimToSize();
        new et((char) 0, kr2.U, arrayList);
        return new wd1(11);
    }

    public static void c(ArrayList arrayList, List list, int i, z83 z83Var, n93 n93Var) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : list) {
            Character ch = (Character) n93Var.k(obj, Integer.valueOf(i));
            ch.getClass();
            Object arrayList2 = linkedHashMap.get(ch);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                linkedHashMap.put(ch, arrayList2);
            }
            ((List) arrayList2).add(obj);
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            char cCharValue = ((Character) entry.getKey()).charValue();
            List list2 = (List) entry.getValue();
            int i2 = i + 1;
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = new ArrayList();
            for (Object obj2 : list2) {
                if (((Number) z83Var.n(obj2)).intValue() > i2) {
                    arrayList4.add(obj2);
                }
            }
            c(arrayList3, arrayList4, i2, z83Var, n93Var);
            arrayList3.trimToSize();
            ArrayList arrayList5 = new ArrayList();
            for (Object obj3 : list2) {
                if (((Number) z83Var.n(obj3)).intValue() == i2) {
                    arrayList5.add(obj3);
                }
            }
            arrayList.add(new et(cCharValue, arrayList5, arrayList3));
        }
    }

    public static final kt3 d() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.HowToReg", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarI = j33.i(11.0f, 12.0f);
        bj5VarI.e(2.21f, 0.0f, 4.0f, -1.79f, 4.0f, -4.0f);
        bj5VarI.m(-1.79f, -4.0f, -4.0f, -4.0f);
        bj5VarI.m(-4.0f, 1.79f, -4.0f, 4.0f);
        bj5VarI.m(1.79f, 4.0f, 4.0f, 4.0f);
        bj5VarI.c();
        bj5VarI.j(11.0f, 6.0f);
        bj5VarI.e(1.1f, 0.0f, 2.0f, 0.9f, 2.0f, 2.0f);
        bj5VarI.m(-0.9f, 2.0f, -2.0f, 2.0f);
        bj5VarI.m(-2.0f, -0.9f, -2.0f, -2.0f);
        bj5VarI.m(0.9f, -2.0f, 2.0f, -2.0f);
        bj5VarI.c();
        bj5VarI.j(5.0f, 18.0f);
        bj5VarI.e(0.2f, -0.63f, 2.57f, -1.68f, 4.96f, -1.94f);
        bj5VarI.i(2.04f, -2.0f);
        bj5VarI.e(-0.39f, -0.04f, -0.68f, -0.06f, -1.0f, -0.06f);
        bj5VarI.e(-2.67f, 0.0f, -8.0f, 1.34f, -8.0f, 4.0f);
        bj5VarI.o(2.0f);
        bj5VarI.g(9.0f);
        bj5VarI.i(-2.0f, -2.0f);
        hi0.z(bj5VarI, 5.0f, 18.0f, 20.6f, 12.5f);
        bj5VarI.i(-5.13f, 5.17f);
        bj5VarI.i(-2.07f, -2.08f);
        bj5VarI.h(12.0f, 17.0f);
        j33.x(bj5VarI, 3.47f, 3.5f, 22.0f, 13.91f);
        jt3.a(jt3Var, bj5VarI.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }
}
