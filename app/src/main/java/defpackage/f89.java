package defpackage;

import android.os.Looper;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class f89 {
    public static final qg a = new qg(2);
    public static long b = 30000;
    public static int c = 3;
    public static volatile boolean d = true;

    public static final void a(List list, int i, int i2) {
        int iC = c(i, list);
        if (iC < 0) {
            iC = -(iC + 1);
        }
        while (iC < list.size() && ((c04) list.get(iC)).b < i2) {
        }
    }

    public static final void b(iv6 iv6Var, ArrayList arrayList, int i) {
        boolean zL = iv6Var.l(i);
        int[] iArr = iv6Var.b;
        if (zL) {
            arrayList.add(iv6Var.n(i));
            return;
        }
        int i2 = iArr[(i * 5) + 3] + i;
        for (int i3 = i + 1; i3 < i2; i3 += iArr[(i3 * 5) + 3]) {
            b(iv6Var, arrayList, i3);
        }
    }

    public static final int c(int i, List list) {
        int size = list.size() - 1;
        int i2 = 0;
        while (i2 <= size) {
            int i3 = (i2 + size) >>> 1;
            int iE = oz3.e(((c04) list.get(i3)).b, i);
            if (iE < 0) {
                i2 = i3 + 1;
            } else {
                if (iE <= 0) {
                    return i3;
                }
                size = i3 - 1;
            }
        }
        return -(i2 + 1);
    }

    public static xv6 d(ug5 ug5Var, og5 og5Var, ra3 ra3Var, int i, int i2) {
        boolean z = true;
        if ((i2 & 2) != 0) {
            og5Var = new og5(1);
        }
        q82 q82VarA = sy6.a(ra3Var);
        Map map = dv7.a;
        xy6 xy6VarE = u2a.e(0.0f, 400.0f, Float.valueOf(1.0f), 1);
        Object obj = (dc2) ra3Var.j(ol1.h);
        d64 d64Var = (d64) ra3Var.j(ol1.n);
        int i3 = 4;
        boolean zF = ((((i & 14) ^ 6) > 4 && ra3Var.f(ug5Var)) || (i & 6) == 4) | ra3Var.f(q82VarA) | ra3Var.f(xy6VarE);
        if ((((i & 112) ^ 48) <= 32 || !ra3Var.f(og5Var)) && (i & 48) != 32) {
            z = false;
        }
        boolean zF2 = zF | z | ra3Var.f(obj) | ra3Var.d(d64Var.ordinal());
        Object objO = ra3Var.O();
        if (zF2 || objO == wk1.a) {
            Object xv6Var = new xv6(new uu4(i3, ug5Var, new d71(29, ug5Var, d64Var), og5Var), q82VarA, xy6VarE);
            ra3Var.k0(xv6Var);
            objO = xv6Var;
        }
        return (xv6) objO;
    }

    public static final xq1 e(c86 c86Var, boolean z, sp1 sp1Var) {
        kh7 kh7Var = (kh7) sp1Var.i().Q(kh7.V);
        xq1 xq1Var = kh7Var != null ? kh7Var.U : null;
        if (!c86Var.h()) {
            lc0 lc0Var = c86Var.a;
            if (lc0Var == null) {
                oz3.i("coroutineScope");
                throw null;
            }
            xq1 xq1Var2 = lc0Var.V;
            if (xq1Var == null) {
                xq1Var = gr2.U;
            }
            return xq1Var2.F(xq1Var);
        }
        if (xq1Var != null) {
            lc0 lc0Var2 = c86Var.a;
            if (lc0Var2 != null) {
                return lc0Var2.V.F(xq1Var);
            }
            oz3.i("coroutineScope");
            throw null;
        }
        if (z) {
            xq1 xq1Var3 = c86Var.b;
            if (xq1Var3 != null) {
                return xq1Var3;
            }
            oz3.i("transactionContext");
            throw null;
        }
        lc0 lc0Var3 = c86Var.a;
        if (lc0Var3 != null) {
            return lc0Var3.V;
        }
        oz3.i("coroutineScope");
        throw null;
    }

    public static u92 f(ug5 ug5Var, vd5 vd5Var, ra3 ra3Var, int i) {
        d64 d64Var = (d64) ra3Var.j(ol1.n);
        boolean zD = ((((i & 14) ^ 6) > 4 && ra3Var.f(ug5Var)) || (i & 6) == 4) | ra3Var.d(d64Var.ordinal());
        Object objO = ra3Var.O();
        if (zD || objO == wk1.a) {
            objO = new u92(ug5Var, vd5Var, d64Var);
            ra3Var.k0(objO);
        }
        return (u92) objO;
    }

    public static final Object g(c86 c86Var, boolean z, boolean z2, z83 z83Var) {
        c86Var.getClass();
        ThreadLocal threadLocal = c86Var.i;
        rp1 rp1Var = null;
        if (!c86Var.h && Looper.getMainLooper().getThread() == Thread.currentThread()) {
            ev2.r("Cannot access database on the main thread since it may potentially lock the UI for a long period of time.");
            return null;
        }
        if (c86Var.h() && !c86Var.i()) {
            xq1 xq1Var = (xq1) threadLocal.get();
            if ((xq1Var != null ? (kh7) xq1Var.Q(kh7.V) : null) != null) {
                ev2.r("Cannot access database on a different coroutine context inherited from a suspending transaction.");
                return null;
            }
        }
        xq1 xq1Var2 = (xq1) threadLocal.get();
        gr2 gr2Var = gr2.U;
        qu1 qu1Var = new qu1(xq1Var2 == null ? gr2Var : xq1Var2, c86Var, z2, z, z83Var, null);
        Thread.interrupted();
        return t7a.f(gr2Var, new bb1(qu1Var, rp1Var, 25));
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    public static final Object h(rp1 rp1Var, c86 c86Var, boolean z, boolean z2, z83 z83Var) throws Throwable {
        ru1 ru1Var;
        c86 c86Var2;
        boolean z3;
        boolean z4;
        z83 z83Var2;
        if (rp1Var instanceof ru1) {
            ru1Var = (ru1) rp1Var;
            int i = ru1Var.c0;
            if ((i & Integer.MIN_VALUE) != 0) {
                ru1Var.c0 = i - Integer.MIN_VALUE;
            } else {
                ru1Var = new ru1(rp1Var);
            }
        } else {
            ru1Var = new ru1(rp1Var);
        }
        ru1 ru1Var2 = ru1Var;
        Object obj = ru1Var2.b0;
        int i2 = ru1Var2.c0;
        hr1 hr1Var = hr1.U;
        if (i2 == 0) {
            fy9.e(obj);
            if (c86Var.h() && c86Var.j() && c86Var.i()) {
                ou1 ou1Var = new ou1(z2, z, c86Var, (rp1) null, z83Var, 1);
                ru1Var2.c0 = 1;
                Object objK = c86Var.k(z, ou1Var, ru1Var2);
                if (objK != hr1Var) {
                    return objK;
                }
            } else {
                ru1Var2.X = c86Var;
                ru1Var2.Y = z83Var;
                ru1Var2.Z = z;
                ru1Var2.a0 = z2;
                ru1Var2.c0 = 2;
                xq1 xq1VarE = e(c86Var, z2, ru1Var2);
                if (xq1VarE != hr1Var) {
                    c86Var2 = c86Var;
                    z3 = z;
                    obj = xq1VarE;
                    z4 = z2;
                    z83Var2 = z83Var;
                }
            }
        }
        if (i2 == 1) {
            fy9.e(obj);
            return obj;
        }
        if (i2 != 2) {
            if (i2 == 3) {
                fy9.e(obj);
                return obj;
            }
            ev2.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        boolean z5 = ru1Var2.a0;
        boolean z6 = ru1Var2.Z;
        z83 z83Var3 = ru1Var2.Y;
        c86 c86Var3 = ru1Var2.X;
        fy9.e(obj);
        z4 = z5;
        z3 = z6;
        z83Var2 = z83Var3;
        c86Var2 = c86Var3;
        pu1 pu1Var = new pu1((rp1) null, c86Var2, z3, z4, z83Var2);
        ru1Var2.X = null;
        ru1Var2.Y = null;
        ru1Var2.c0 = 3;
        Object objG = t7a.g((xq1) obj, pu1Var, ru1Var2);
        return objG == hr1Var ? hr1Var : objG;
    }

    public static final void i(mv6 mv6Var, int i, Object obj) {
        int iH = mv6Var.h(i);
        Object[] objArr = mv6Var.c;
        Object obj2 = objArr[iH];
        objArr[iH] = wk1.a;
        if (obj == obj2) {
            return;
        }
        al1.a("Slot table is out of sync (expected " + obj + ", got " + obj2 + ")");
    }
}
