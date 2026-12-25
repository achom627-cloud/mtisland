package defpackage;

import android.os.Build;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class w59 {
    public static final ij1 a = new ij1(-1759434350, false, new xj1(2, (byte) 0));

    public static final void a(us6 us6Var, ra3 ra3Var, int i) {
        er3 er3Var;
        p11 p11Var;
        h21 h21Var;
        us6Var.getClass();
        ra3Var.c0(1359000866);
        int i2 = i | (ra3Var.h(us6Var) ? 4 : 2);
        if (ra3Var.R(i2 & 1, (i2 & 3) != 2)) {
            qx0 qx0Var = (qx0) ra3Var.j(xq7.b);
            ed0 ed0Var = (ed0) ra3Var.j(xq7.c);
            boolean z = ed0Var.Q;
            boolean zD = j89.d(ra3Var);
            float f = ed0Var.s;
            float f2 = ed0Var.r;
            oy4 oy4VarC = a5a.c(qx0Var.r0, ra3Var);
            rt0 rt0Var = (rt0) oy4VarC.getValue();
            long j = rt0Var != null ? rt0Var.h : 0L;
            rt0 rt0Var2 = (rt0) oy4VarC.getValue();
            if (rt0Var2 == null || (er3Var = rt0Var2.g) == null) {
                er3Var = er3.W;
            }
            rt0 rt0Var3 = (rt0) oy4VarC.getValue();
            if (rt0Var3 == null || (p11Var = rt0Var3.i) == null) {
                p11Var = p11.U;
            }
            rt0 rt0Var4 = (rt0) oy4VarC.getValue();
            boolean z2 = rt0Var4 != null ? rt0Var4.j : true;
            rt0 rt0Var5 = (rt0) oy4VarC.getValue();
            int i3 = rt0Var5 != null ? rt0Var5.k : 0;
            rt0 rt0Var6 = (rt0) oy4VarC.getValue();
            if (rt0Var6 == null || (h21Var = rt0Var6.l) == null) {
                h21Var = h21.V;
            }
            boolean zH = ra3Var.h(qx0Var);
            Object objO = ra3Var.O();
            h21 h21Var2 = h21Var;
            Object obj = wk1.a;
            if (zH || objO == obj) {
                objO = new zq(qx0Var, 6);
                ra3Var.k0(objO);
            }
            z83 z83Var = (z83) objO;
            boolean zH2 = ra3Var.h(qx0Var);
            Object objO2 = ra3Var.O();
            if (zH2 || objO2 == obj) {
                objO2 = new oz(qx0Var, 6);
                ra3Var.k0(objO2);
            }
            uc9.c(zD, z, j, er3Var, p11Var, z2, i3, h21Var2, us6Var, f, f2, z83Var, (x83) objO2, ra3Var, 134217728 | ((i2 << 24) & 234881024), 0);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new aw4(us6Var, i, 3);
        }
    }

    public static final boolean b(long j, long j2) {
        return j == j2;
    }

    public static boolean c(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            String str2 = Build.MODEL;
            str2.getClass();
            String upperCase = str2.toUpperCase(Locale.ROOT);
            upperCase.getClass();
            if (y27.t(upperCase, str, false)) {
                return true;
            }
        }
        return false;
    }

    public static String d(long j) {
        int i = (int) (j >> 32);
        int i2 = (int) (j & 4294967295L);
        return Float.intBitsToFloat(i) == Float.intBitsToFloat(i2) ? kq5.o("CornerRadius.circular(", o1a.d(Float.intBitsToFloat(i)), ")") : j33.o("CornerRadius.elliptical(", o1a.d(Float.intBitsToFloat(i)), ", ", o1a.d(Float.intBitsToFloat(i2)), ")");
    }
}
