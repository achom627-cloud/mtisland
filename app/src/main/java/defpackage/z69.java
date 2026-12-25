package defpackage;

import android.content.Context;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class z69 {
    public static final void a(mr6 mr6Var, k21 k21Var, y61 y61Var, ra3 ra3Var, int i) {
        Object next;
        mr6Var.getClass();
        k21Var.getClass();
        y61Var.getClass();
        boolean z = y61Var.a;
        ra3Var.c0(592290317);
        int i2 = i | (ra3Var.h(mr6Var) ? 4 : 2) | (ra3Var.h(k21Var) ? 32 : 16) | (ra3Var.h(y61Var) ? 256 : 128);
        if (ra3Var.R(i2 & 1, (i2 & 147) != 146)) {
            pg1 pg1Var = (pg1) ra3Var.j(xq7.a);
            bu1 bu1VarB = wd5.b(k21Var.q, ra3Var, 0);
            boolean zF = ra3Var.f(mr6Var.s);
            Object objO = ra3Var.O();
            if (zF || objO == wk1.a) {
                Iterator it = xm4.a.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!((tm4) next).a.equals(mr6Var.s));
                objO = (tm4) next;
                if (objO == null) {
                    objO = (tm4) df1.P(xm4.a);
                }
                ra3Var.k0(objO);
            }
            tm4 tm4Var = (tm4) objO;
            Context context = (Context) ra3Var.j(id.b);
            if1 if1VarB = pg1Var.b(Boolean.valueOf(k21Var.s), Long.valueOf(k21Var.r));
            boolean z2 = k21Var.o == jr3.V;
            b49.b(false, false, i29.c(-1528415582, new f61(k21Var, bu1VarB, z2 ? if1VarB.c(z) : sh9.b(context).p, tm4Var, mr6Var, z2 ? if1VarB.b(z) : sh9.b(context).q), ra3Var), ra3Var, 438);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new x61(mr6Var, k21Var, y61Var, i, 1);
        }
    }

    public static oy4 b() {
        return new ji5(mm7.a, lo8.Z);
    }

    public static void c(int i, int i2) {
        String strB;
        if (i < 0 || i >= i2) {
            if (i < 0) {
                strB = b79.b("%s (%s) must not be negative", "index", Integer.valueOf(i));
            } else {
                if (i2 < 0) {
                    ev2.o(kq5.n("negative size: ", i2));
                    return;
                }
                strB = b79.b("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i), Integer.valueOf(i2));
            }
            throw new IndexOutOfBoundsException(strB);
        }
    }

    public static void d(int i, int i2, int i3) {
        String strF;
        if (i < 0 || i2 < i || i2 > i3) {
            if (i < 0 || i > i3) {
                strF = f(i, i3, "start index");
            } else {
                strF = (i2 < 0 || i2 > i3) ? f(i2, i3, "end index") : b79.b("end index (%s) must not be less than start index (%s)", Integer.valueOf(i2), Integer.valueOf(i));
            }
            throw new IndexOutOfBoundsException(strF);
        }
    }

    public static void e(String str, boolean z) {
        if (z) {
            return;
        }
        ev2.r(str);
    }

    public static String f(int i, int i2, String str) {
        if (i < 0) {
            return b79.b("%s (%s) must not be negative", str, Integer.valueOf(i));
        }
        if (i2 >= 0) {
            return b79.b("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i), Integer.valueOf(i2));
        }
        ev2.o(kq5.n("negative size: ", i2));
        return null;
    }
}
