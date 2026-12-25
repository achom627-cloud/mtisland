package defpackage;

import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class l89 {
    public static kt3 a;

    public static final void a(qh3 qh3Var, q05 q05Var, ra3 ra3Var, int i) {
        ra3 ra3Var2;
        q05Var.getClass();
        ra3Var.c0(-1832234305);
        int i2 = 16;
        int i3 = i | 2 | (ra3Var.h(q05Var) ? 32 : 16);
        int i4 = 0;
        if (ra3Var.R(i3 & 1, (i3 & 19) != 18)) {
            ra3Var.W();
            if ((i & 1) == 0 || ra3Var.A()) {
                ju7 ju7VarA = if4.a(ra3Var);
                if (ju7VarA == null) {
                    ev2.r("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    return;
                }
                qh3Var = (qh3) fz8.c(m26.a(qh3.class), ju7VarA, o3a.c(iz8.d(ju7VarA), ra3Var), iz8.c(ju7VarA), ra3Var);
            } else {
                ra3Var.U();
            }
            int i5 = i3 & (-15);
            ra3Var.q();
            boolean zBooleanValue = ((Boolean) ra3Var.j(xq7.g)).booleanValue();
            xl4.b(qh3Var.c, q05Var, ra3Var, i5 & 112);
            boolean zH = ra3Var.h(qh3Var);
            Object objO = ra3Var.O();
            if (zH || objO == wk1.a) {
                objO = new nh3(qh3Var, i4);
                ra3Var.k0(objO);
            }
            ra3Var2 = ra3Var;
            gb9.a((x83) objO, 0.0f, false, i29.c(1178908234, new fn(zBooleanValue, qh3Var, 3), ra3Var), ra3Var2, 3072, 6);
        } else {
            ra3Var2 = ra3Var;
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new yn2(i, qh3Var, q05Var, i2);
        }
    }

    public static final void b(int i, float f, ra3 ra3Var, int i2) {
        ra3Var.c0(-357236205);
        int i3 = (ra3Var.d(i) ? 4 : 2) | i2;
        int i4 = 0;
        if (ra3Var.R(i3 & 1, (i3 & 19) != 18)) {
            s86 s86VarC = t86.c(40.0f, 40.0f, 40.0f, 40.0f);
            lu4 lu4VarB = t18.b(f, nt6.c(iu4.b, 1.0f), false);
            float f2 = et1.b;
            lu4 lu4VarD = s27.d(ln8.e(ze9.m(lu4VarB, f2, 0.0f, f2, 0.0f, 10), s86VarC), 2.0f, ((hn4) ra3Var.j(jn4.a)).a.A, s86VarC);
            sn4 sn4VarD = o70.d(ro3.V, false);
            int iHashCode = Long.hashCode(ra3Var.T);
            qk5 qk5VarL = ra3Var.l();
            lu4 lu4VarD2 = x29.d(ra3Var, lu4VarD);
            qk1.h.getClass();
            ra3Var.e0();
            if (ra3Var.S) {
                ra3Var.k(u64.M0);
            } else {
                ra3Var.n0();
            }
            t58.e(m7a.a0, ra3Var, sn4VarD);
            t58.e(m7a.Z, ra3Var, qk5VarL);
            t58.e(m7a.b0, ra3Var, Integer.valueOf(iHashCode));
            t58.d(ra3Var);
            t58.e(m7a.Y, ra3Var, lu4VarD2);
            e5a.b(r89.b(i, ra3Var, i3 & 14), "", nt6.c, null, null, 0.0f, null, ra3Var, 440, 120);
            ra3Var.p(true);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new oh3(i, f, i2, i4);
        }
    }

    public static final long c(ug5 ug5Var) {
        return ln4.j(((fi5) ug5Var.d.Y).i() * ug5Var.o()) + (((long) ug5Var.k()) * ((long) ug5Var.o()));
    }

    public static final kt3 d() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.Dashboard", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarV = j33.v(4.0f, 13.0f, 6.0f);
        bj5VarV.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        bj5VarV.h(11.0f, 4.0f);
        bj5VarV.e(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        bj5VarV.h(4.0f, 3.0f);
        bj5VarV.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        bj5VarV.o(8.0f);
        bj5VarV.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        hi0.t(bj5VarV, 4.0f, 21.0f, 6.0f);
        bj5VarV.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        bj5VarV.o(-4.0f);
        bj5VarV.e(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        bj5VarV.h(4.0f, 15.0f);
        bj5VarV.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        bj5VarV.o(4.0f);
        bj5VarV.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        hi0.t(bj5VarV, 14.0f, 21.0f, 6.0f);
        bj5VarV.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        bj5VarV.o(-8.0f);
        bj5VarV.e(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        bj5VarV.g(-6.0f);
        bj5VarV.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        bj5VarV.o(8.0f);
        bj5VarV.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        kq5.u(bj5VarV, 13.0f, 4.0f, 4.0f);
        bj5VarV.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        bj5VarV.g(6.0f);
        bj5VarV.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        bj5VarV.h(21.0f, 4.0f);
        bj5VarV.e(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        bj5VarV.g(-6.0f);
        bj5VarV.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        bj5VarV.c();
        jt3.a(jt3Var, bj5VarV.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }

    public static ArrayList e(Object... objArr) {
        int i;
        long length = ((long) objArr.length) + 5;
        if (length > 2147483647L) {
            i = Integer.MAX_VALUE;
        } else {
            i = length < -2147483648L ? Integer.MIN_VALUE : (int) length;
        }
        ArrayList arrayList = new ArrayList(i);
        Collections.addAll(arrayList, objArr);
        return arrayList;
    }
}
