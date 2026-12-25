package defpackage;

import android.content.Context;
import android.content.res.Resources;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class x19 {
    public static final ij1 a = new ij1(-490047, false, new mj1(29));
    public static final ij1 b = new ij1(767190922, false, new uj1(0));
    public static kt3 c;

    public static int a(Comparable comparable, Comparable comparable2) {
        if (comparable == null) {
            return comparable2 == null ? 0 : -1;
        }
        if (comparable2 == null) {
            return 1;
        }
        return comparable.compareTo(comparable2);
    }

    public static String b(xr xrVar, int i) {
        xrVar.getClass();
        if (i <= 16777215) {
            return String.valueOf(i);
        }
        try {
            Context context = xrVar.U;
            context.getClass();
            String resourceName = context.getResources().getResourceName(i);
            resourceName.getClass();
            return resourceName;
        } catch (Resources.NotFoundException unused) {
            return String.valueOf(i);
        }
    }

    public static ll6 c(j05 j05Var) {
        j05Var.getClass();
        return nl6.d(j05Var, new ib4(25));
    }

    public static final kt3 d() {
        kt3 kt3Var = c;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("AutoMirrored.Outlined.VolumeDown", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, true, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarI = kq5.i(16.0f, 7.97f, 8.05f);
        bj5VarI.e(1.48f, -0.73f, 2.5f, -2.25f, 2.5f, -4.02f);
        bj5VarI.e(0.0f, -1.77f, -1.02f, -3.29f, -2.5f, -4.03f);
        bj5VarI.c();
        bj5VarI.j(5.0f, 9.0f);
        bj5VarI.o(6.0f);
        bj5VarI.g(4.0f);
        bj5VarI.i(5.0f, 5.0f);
        bj5VarI.h(14.0f, 4.0f);
        hi0.A(bj5VarI, 9.0f, 9.0f, 5.0f, 9.0f);
        bj5VarI.j(12.0f, 8.83f);
        bj5VarI.o(6.34f);
        bj5VarI.h(9.83f, 13.0f);
        kq5.B(bj5VarI, 7.0f, 13.0f, -2.0f, 2.83f);
        bj5VarI.h(12.0f, 8.83f);
        bj5VarI.c();
        jt3.a(jt3Var, bj5VarI.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        c = kt3VarB;
        return kt3VarB;
    }

    public static Comparable e(ch2 ch2Var, ch2 ch2Var2) {
        return ch2Var.compareTo(ch2Var2) >= 0 ? ch2Var : ch2Var2;
    }
}
