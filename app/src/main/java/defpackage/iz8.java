package defpackage;

import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class iz8 {
    public static final ij1 a = new ij1(221664395, false, new mj1(9));
    public static final ij1 b = new ij1(2069481880, false, new mj1(10));
    public static kt3 c;

    public static final boolean a(ArrayList arrayList) {
        List list;
        long j;
        if (arrayList.size() >= 2) {
            if (arrayList.size() <= 1) {
                list = kr2.U;
            } else {
                ArrayList arrayList2 = new ArrayList();
                Object obj = arrayList.get(0);
                int size = arrayList.size() - 1;
                int i = 0;
                while (i < size) {
                    i++;
                    Object obj2 = arrayList.get(i);
                    sk6 sk6Var = (sk6) obj2;
                    sk6 sk6Var2 = (sk6) obj;
                    arrayList2.add(new p95((((long) Float.floatToRawIntBits(Math.abs(Float.intBitsToFloat((int) (sk6Var2.g().c() >> 32)) - Float.intBitsToFloat((int) (sk6Var.g().c() >> 32))))) << 32) | (((long) Float.floatToRawIntBits(Math.abs(Float.intBitsToFloat((int) (sk6Var2.g().c() & 4294967295L)) - Float.intBitsToFloat((int) (sk6Var.g().c() & 4294967295L))))) & 4294967295L)));
                    obj = obj2;
                }
                list = arrayList2;
            }
            if (list.size() == 1) {
                j = ((p95) df1.F(list)).a;
            } else {
                if (list.isEmpty()) {
                    je4.c("Empty collection can't be reduced.");
                }
                Object objF = df1.F(list);
                int size2 = list.size() - 1;
                if (1 <= size2) {
                    int i2 = 1;
                    while (true) {
                        objF = new p95(p95.h(((p95) objF).a, ((p95) list.get(i2)).a));
                        if (i2 == size2) {
                            break;
                        }
                        i2++;
                    }
                }
                j = ((p95) objF).a;
            }
            if (Float.intBitsToFloat((int) (4294967295L & j)) >= Float.intBitsToFloat((int) (j >> 32))) {
                return false;
            }
        }
        return true;
    }

    public static final kt3 b() {
        kt3 kt3Var = c;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.Mouse", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarI = j33.i(20.0f, 9.0f);
        bj5VarI.e(-0.04f, -4.39f, -3.6f, -7.93f, -8.0f, -7.93f);
        bj5VarI.l(4.04f, 4.61f, 4.0f, 9.0f);
        bj5VarI.o(6.0f);
        bj5VarI.e(0.0f, 4.42f, 3.58f, 8.0f, 8.0f, 8.0f);
        bj5VarI.m(8.0f, -3.58f, 8.0f, -8.0f);
        hi0.z(bj5VarI, 20.0f, 9.0f, 18.0f, 9.0f);
        bj5VarI.g(-5.0f);
        bj5VarI.h(13.0f, 3.16f);
        bj5VarI.e(2.81f, 0.47f, 4.96f, 2.9f, 5.0f, 5.84f);
        hi0.y(bj5VarI, 11.0f, 3.16f, 11.0f, 9.0f);
        bj5VarI.h(6.0f, 9.0f);
        bj5VarI.e(0.04f, -2.94f, 2.19f, -5.37f, 5.0f, -5.84f);
        bj5VarI.c();
        bj5VarI.j(18.0f, 15.0f);
        bj5VarI.e(0.0f, 3.31f, -2.69f, 6.0f, -6.0f, 6.0f);
        bj5VarI.m(-6.0f, -2.69f, -6.0f, -6.0f);
        bj5VarI.o(-4.0f);
        bj5VarI.g(12.0f);
        bj5VarI.o(4.0f);
        bj5VarI.c();
        jt3.a(jt3Var, bj5VarI.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        c = kt3VarB;
        return kt3VarB;
    }

    public static final cs1 c(ju7 ju7Var) {
        return ju7Var instanceof yi3 ? ((yi3) ju7Var).f() : as1.b;
    }

    public static final gu7 d(ju7 ju7Var) {
        return ju7Var instanceof yi3 ? ((yi3) ju7Var).e() : ab2.b;
    }

    public static final void e(i2 i2Var, sk6 sk6Var) {
        Object objG = sk6Var.k().U.g(wk6.g);
        if (objG == null) {
            objG = null;
        }
        if (objG != null) {
            e83.s();
            return;
        }
        sk6 sk6VarL = sk6Var.l();
        if (sk6VarL == null) {
            return;
        }
        Object objG2 = sk6VarL.k().U.g(wk6.e);
        if (objG2 == null) {
            objG2 = null;
        }
        if (objG2 != null) {
            Object objG3 = sk6VarL.k().U.g(wk6.f);
            ve1 ve1Var = (ve1) (objG3 != null ? objG3 : null);
            if (ve1Var == null || (ve1Var.a >= 0 && ve1Var.b >= 0)) {
                if (sk6Var.k().U.c(wk6.K)) {
                    ArrayList arrayList = new ArrayList();
                    List listI = sk6VarL.i((4 & 1) != 0 ? !sk6VarL.b : false, (4 & 2) == 0);
                    int size = listI.size();
                    int i = 0;
                    for (int i2 = 0; i2 < size; i2++) {
                        sk6 sk6Var2 = (sk6) listI.get(i2);
                        if (sk6Var2.k().U.c(wk6.K)) {
                            arrayList.add(sk6Var2);
                            if (sk6Var2.c.v() < sk6Var.c.v()) {
                                i++;
                            }
                        }
                    }
                    if (arrayList.isEmpty()) {
                        return;
                    }
                    boolean zA = a(arrayList);
                    int i3 = zA ? 0 : i;
                    int i4 = zA ? i : 0;
                    Object objG4 = sk6Var.k().U.g(wk6.K);
                    if (objG4 == null) {
                        objG4 = Boolean.FALSE;
                    }
                    i2Var.a.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(i3, 1, i4, 1, false, ((Boolean) objG4).booleanValue()));
                }
            }
        }
    }
}
