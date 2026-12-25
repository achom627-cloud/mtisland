package defpackage;

import java.io.InputStream;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class f79 {
    public static final kf2 a = new kf2();

    public static final void a(Object obj, z83 z83Var, ra3 ra3Var) {
        boolean zF = ra3Var.f(obj);
        Object objO = ra3Var.O();
        if (zF || objO == wk1.a) {
            objO = new if2(z83Var);
            ra3Var.k0(objO);
        }
    }

    public static final void b(Object obj, Object obj2, z83 z83Var, ra3 ra3Var) {
        boolean zF = ra3Var.f(obj) | ra3Var.f(obj2);
        Object objO = ra3Var.O();
        if (zF || objO == wk1.a) {
            objO = new if2(z83Var);
            ra3Var.k0(objO);
        }
    }

    public static final void c(n93 n93Var, ra3 ra3Var, Object obj) {
        xq1 xq1Var = ra3Var.R;
        boolean zF = ra3Var.f(obj);
        Object objO = ra3Var.O();
        if (zF || objO == wk1.a) {
            objO = new v54(xq1Var, n93Var);
            ra3Var.k0(objO);
        }
    }

    public static final void d(Object obj, Object obj2, n93 n93Var, ra3 ra3Var) {
        xq1 xq1Var = ra3Var.R;
        boolean zF = ra3Var.f(obj) | ra3Var.f(obj2);
        Object objO = ra3Var.O();
        if (zF || objO == wk1.a) {
            objO = new v54(xq1Var, n93Var);
            ra3Var.k0(objO);
        }
    }

    public static final void e(Object obj, Object obj2, Object obj3, n93 n93Var, ra3 ra3Var) {
        xq1 xq1Var = ra3Var.R;
        boolean zF = ra3Var.f(obj) | ra3Var.f(obj2) | ra3Var.f(obj3);
        Object objO = ra3Var.O();
        if (zF || objO == wk1.a) {
            objO = new v54(xq1Var, n93Var);
            ra3Var.k0(objO);
        }
    }

    public static final void f(Object[] objArr, n93 n93Var, ra3 ra3Var) {
        xq1 xq1Var = ra3Var.R;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        boolean zD = ra3Var.d(objArrCopyOf.length);
        for (Object obj : objArrCopyOf) {
            zD |= ra3Var.f(obj);
        }
        Object objO = ra3Var.O();
        if (zD || objO == wk1.a) {
            ra3Var.k0(new v54(xq1Var, n93Var));
        }
    }

    public static final void g(x83 x83Var, ra3 ra3Var) {
        nd5 nd5Var = ra3Var.M.b.a;
        nd5Var.f(dd5.c);
        u79.e(nd5Var, 0, x83Var);
    }

    public static final k06 h(ix6 ix6Var) {
        ix6Var.getClass();
        return new k06(ix6Var);
    }

    public static final ic1 i(String str, x83 x83Var, z83 z83Var) {
        x83Var.getClass();
        return new ic1(str, x83Var, z83Var);
    }

    public static final gr1 j(ra3 ra3Var) {
        return new f36(ra3Var.R);
    }

    public static final mw3 k(InputStream inputStream) {
        inputStream.getClass();
        return new mw3(inputStream, new cf7());
    }

    public static void l(int i, int i2) {
        String strE;
        if (i < 0 || i >= i2) {
            if (i < 0) {
                strE = h79.e("%s (%s) must not be negative", "index", Integer.valueOf(i));
            } else {
                if (i2 < 0) {
                    ev2.o(kq5.n("negative size: ", i2));
                    return;
                }
                strE = h79.e("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i), Integer.valueOf(i2));
            }
            throw new IndexOutOfBoundsException(strE);
        }
    }

    public static void m(int i, int i2) {
        if (i < 0 || i > i2) {
            ev2.j(o(i, i2, "index"));
        }
    }

    public static void n(int i, int i2, int i3) {
        String strO;
        if (i < 0 || i2 < i || i2 > i3) {
            if (i < 0 || i > i3) {
                strO = o(i, i3, "start index");
            } else {
                strO = (i2 < 0 || i2 > i3) ? o(i2, i3, "end index") : h79.e("end index (%s) must not be less than start index (%s)", Integer.valueOf(i2), Integer.valueOf(i));
            }
            throw new IndexOutOfBoundsException(strO);
        }
    }

    public static String o(int i, int i2, String str) {
        if (i < 0) {
            return h79.e("%s (%s) must not be negative", str, Integer.valueOf(i));
        }
        if (i2 >= 0) {
            return h79.e("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i), Integer.valueOf(i2));
        }
        ev2.o(kq5.n("negative size: ", i2));
        return null;
    }
}
