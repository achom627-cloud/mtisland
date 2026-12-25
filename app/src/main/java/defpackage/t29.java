package defpackage;

import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class t29 {
    public static final ij1 a = new ij1(1906680770, false, new uj1(3));
    public static final ij1 b = new ij1(-169951011, false, new uj1(4));
    public static final ij1 c = new ij1(-1434813512, false, new uj1(5));
    public static final ij1 d = new ij1(97870895, false, new uj1(6));
    public static final ij1 e = new ij1(130347715, false, new yj1(6));
    public static final ij1 f = new ij1(-603843591, false, new yj1(7));
    public static final ij1 g = new ij1(-1477038005, false, new yj1(8));
    public static final ij1 h = new ij1(-1499976795, false, new yj1(9));
    public static final ij1 i = new ij1(-805940143, false, new uj1(7));
    public static final ij1 j = new ij1(-1562888113, false, new uj1(8));
    public static kt3 k;

    public static final kt3 a() {
        kt3 kt3Var = k;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.Warning", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i2 = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarV = j33.v(4.47f, 21.0f, 15.06f);
        bj5VarV.e(1.54f, 0.0f, 2.5f, -1.67f, 1.73f, -3.0f);
        bj5VarV.h(13.73f, 4.99f);
        bj5VarV.e(-0.77f, -1.33f, -2.69f, -1.33f, -3.46f, 0.0f);
        bj5VarV.h(2.74f, 18.0f);
        bj5VarV.e(-0.77f, 1.33f, 0.19f, 3.0f, 1.73f, 3.0f);
        bj5VarV.c();
        bj5VarV.j(12.0f, 14.0f);
        bj5VarV.e(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        bj5VarV.o(-2.0f);
        bj5VarV.e(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        bj5VarV.m(1.0f, 0.45f, 1.0f, 1.0f);
        bj5VarV.o(2.0f);
        bj5VarV.e(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
        uq1.t(bj5VarV, 13.0f, 18.0f, -2.0f, -2.0f);
        bj5VarV.g(2.0f);
        bj5VarV.o(2.0f);
        bj5VarV.c();
        jt3.a(jt3Var, bj5VarV.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        k = kt3VarB;
        return kt3VarB;
    }

    public static final y05 b(z83 z83Var) {
        z05 z05Var = new z05();
        z83Var.n(z05Var);
        boolean z = z05Var.b;
        boolean z2 = z05Var.c;
        int i2 = z05Var.d;
        boolean z3 = z05Var.e;
        boolean z4 = z05Var.f;
        fy4 fy4Var = z05Var.a;
        return new y05(z, z2, i2, z3, z4, fy4Var.V, fy4Var.W);
    }

    public static final boolean c(Throwable th, x83 x83Var) {
        List listAsList;
        Object objInvoke;
        th.getClass();
        Integer num = p04.a;
        ad2 ad2Var = null;
        if (num == null || num.intValue() >= 19) {
            Throwable[] suppressed = th.getSuppressed();
            suppressed.getClass();
            listAsList = Arrays.asList(suppressed);
            listAsList.getClass();
        } else {
            Method method = zl5.b;
            if (method == null || (objInvoke = method.invoke(th, null)) == null) {
                listAsList = kr2.U;
            } else {
                listAsList = Arrays.asList((Throwable[]) objInvoke);
                listAsList.getClass();
            }
        }
        int size = listAsList.size();
        boolean z = false;
        for (int i2 = 0; i2 < size; i2++) {
            if (((Throwable) listAsList.get(i2)) instanceof ad2) {
                return false;
            }
        }
        try {
            nk1 nk1Var = (nk1) x83Var.c();
            if (nk1Var != null) {
                boolean z2 = nk1Var.b;
                List list = nk1Var.a;
                if (z2) {
                    int size2 = list.size();
                    for (int i3 = 0; i3 < size2; i3++) {
                        ((ok1) list.get(i3)).getClass();
                    }
                } else if (!list.isEmpty()) {
                    z = true;
                }
            }
            if (z) {
                nk1Var.getClass();
                ad2Var = new ad2(nk1Var);
            }
        } catch (Throwable th2) {
            ad2Var = th2;
        }
        if (ad2Var != null) {
            fv9.a(th, ad2Var);
        }
        return z;
    }
}
