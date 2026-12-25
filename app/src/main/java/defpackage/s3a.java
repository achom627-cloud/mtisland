package defpackage;

import com.pryshedko.mtisland.R;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class s3a {
    public static kt3 a;
    public static kt3 b;

    /* JADX WARN: Code duplicated, block: B:54:0x00da  */
    /* JADX WARN: Code duplicated, block: B:55:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:97:0x01ff  */
    public static final void a(y31 y31Var, z83 z83Var, x83 x83Var, ra3 ra3Var, int i) {
        int i2;
        z83 z83Var2;
        jr3 jr3Var;
        k21 k21Var;
        int i3;
        boolean z;
        List list;
        boolean z2;
        k21 k21Var2;
        k21 k21Var3;
        k21 k21Var4;
        ra3 ra3Var2 = ra3Var;
        xj1 xj1Var = m7a.Y;
        xj1 xj1Var2 = m7a.b0;
        xj1 xj1Var3 = m7a.Z;
        xj1 xj1Var4 = m7a.a0;
        ra3Var2.c0(-914251319);
        int i4 = i & 6;
        iu4 iu4Var = iu4.b;
        if (i4 == 0) {
            i2 = (ra3Var2.f(iu4Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? ra3Var2.f(y31Var) : ra3Var2.h(y31Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= ra3Var2.h(z83Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= ra3Var2.h(x83Var) ? 2048 : 1024;
        }
        int i5 = i2;
        if (ra3Var2.R(i5 & 1, (i2 & 1171) != 1170)) {
            lu4 lu4VarP = nt6.p(nt6.c(iu4Var, 1.0f), 3);
            hh1 hh1VarA = gh1.a(i18.c, ro3.h0, ra3Var2, 0);
            int iHashCode = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL = ra3Var2.l();
            lu4 lu4VarD = x29.d(ra3Var2, lu4VarP);
            qk1.h.getClass();
            ra3Var2.e0();
            boolean z3 = ra3Var2.S;
            e04 e04Var = u64.M0;
            if (z3) {
                ra3Var2.k(e04Var);
            } else {
                ra3Var2.n0();
            }
            t58.e(xj1Var4, ra3Var2, hh1VarA);
            t58.e(xj1Var3, ra3Var2, qk5VarL);
            t58.e(xj1Var2, ra3Var2, Integer.valueOf(iHashCode));
            t58.d(ra3Var2);
            t58.e(xj1Var, ra3Var2, lu4VarD);
            x31 x31Var = (y31Var == null || (k21Var4 = y31Var.a) == null) ? null : k21Var4.c;
            x31 x31Var2 = x31.b0;
            jr3 jr3Var2 = jr3.U;
            if (x31Var != x31Var2) {
                if (y31Var == null || (k21Var = y31Var.a) == null || (jr3Var = k21Var.o) == null) {
                    jr3Var = jr3Var2;
                }
                if (jr3Var == jr3Var2) {
                    i3 = 0;
                } else {
                    i3 = 1;
                }
            } else if (y31Var.a.S == jr3Var2) {
                i3 = 0;
            } else {
                i3 = 1;
            }
            if (((y31Var == null || (k21Var3 = y31Var.a) == null) ? null : k21Var3.c) != x31Var2) {
                if (y31Var != null && (list = y31Var.b) != null) {
                    if (!list.isEmpty()) {
                        Iterator it = list.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                if (((mr6) it.next()).v == null) {
                                }
                            }
                        }
                    }
                    z = true;
                }
                z = false;
            } else {
                z = true;
            }
            lu4 lu4VarE = nt6.e(ze9.m(iu4Var, 0.0f, 22.0f, 0.0f, 0.0f, 13), 20.0f);
            f96 f96VarA = e96.a(i18.a, ro3.f0, ra3Var2, 48);
            int iHashCode2 = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL2 = ra3Var2.l();
            lu4 lu4VarD2 = x29.d(ra3Var2, lu4VarE);
            qk1.h.getClass();
            ra3Var2.e0();
            if (ra3Var2.S) {
                ra3Var2.k(e04Var);
            } else {
                ra3Var2.n0();
            }
            t58.e(xj1Var4, ra3Var2, f96VarA);
            t58.e(xj1Var3, ra3Var2, qk5VarL2);
            t58.e(xj1Var2, ra3Var2, Integer.valueOf(iHashCode2));
            t58.d(ra3Var2);
            t58.e(xj1Var, ra3Var2, lu4VarD2);
            lu4 lu4VarP2 = nt6.p(ze9.m(nt6.p(g96.b(iu4Var, 1.0f), 3), 24.0f, 0.0f, 0.0f, 0.0f, 14), 2);
            String strC = p6a.c(R.string.add_shortcut_icon_type, ra3Var2);
            i07 i07Var = jn4.a;
            nc7.b(strC, lu4VarP2, ((hn4) ra3Var2.j(i07Var)).a.a, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((hn4) ra3Var2.j(i07Var)).b.h, ra3Var, 0, 0, 131064);
            if (z) {
                z2 = false;
            } else {
                if (((y31Var == null || (k21Var2 = y31Var.a) == null) ? null : k21Var2.o) == jr3.V) {
                    z2 = true;
                } else {
                    z2 = false;
                }
            }
            do4.e(z2, null, mn1.s, mn1.t, null, i29.c(-1077624453, new kq0(10, x83Var), ra3Var), ra3Var, 1572870, 18);
            ra3Var2 = ra3Var;
            ra3Var2.p(true);
            Object objO = ra3Var2.O();
            lo8 lo8Var = wk1.a;
            if (objO == lo8Var) {
                Integer numValueOf = Integer.valueOf(R.string.add_shortcut_icon_type_default);
                r67 r67Var = r67.U;
                objO = qz8.l(new p67(null, numValueOf, null, r67Var, null, null, null, 501), new p67(null, Integer.valueOf(R.string.add_shortcut_icon_type_themed), null, r67Var, null, null, null, 501));
                ra3Var2.k0(objO);
            }
            List list2 = (List) objO;
            lu4 lu4VarC = nt6.c(ze9.l(iu4Var, 16.0f, 14.0f, 16.0f, 0.0f), 1.0f);
            int i6 = st6.a;
            lu4 lu4VarE2 = nt6.e(lu4VarC, 56.0f);
            ra4 ra4Var = new ra4(null, null, null, null, null, new ch2(8.0f), null, false, 447);
            boolean z4 = (i5 & 896) == 256;
            Object objO2 = ra3Var2.O();
            if (z4 || objO2 == lo8Var) {
                z83Var2 = z83Var;
                objO2 = new xd4(15, z83Var2);
                ra3Var2.k0(objO2);
            } else {
                z83Var2 = z83Var;
            }
            gt9.b(lu4VarE2, list2, i3, ra4Var, false, false, false, (z83) objO2, ra3Var2, 0, 112);
            ra3Var2.p(true);
        } else {
            z83Var2 = z83Var;
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new yd(y31Var, z83Var2, x83Var, i);
        }
    }

    public static final kt3 b() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.ArrowForward", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5Var = new bj5(0);
        bj5Var.j(5.0f, 13.0f);
        bj5Var.g(11.17f);
        bj5Var.i(-4.88f, 4.88f);
        bj5Var.e(-0.39f, 0.39f, -0.39f, 1.03f, 0.0f, 1.42f);
        bj5Var.e(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        bj5Var.i(6.59f, -6.59f);
        bj5Var.e(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
        bj5Var.i(-6.58f, -6.6f);
        bj5Var.e(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
        bj5Var.e(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
        bj5Var.h(16.17f, 11.0f);
        bj5Var.f(5.0f);
        bj5Var.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        bj5Var.m(0.45f, 1.0f, 1.0f, 1.0f);
        bj5Var.c();
        jt3.a(jt3Var, bj5Var.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }

    public static final kt3 c() {
        kt3 kt3Var = b;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.Home", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5Var = new bj5(0);
        bj5Var.j(10.0f, 19.0f);
        bj5Var.o(-5.0f);
        bj5Var.g(4.0f);
        bj5Var.o(5.0f);
        bj5Var.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        bj5Var.g(3.0f);
        bj5Var.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        bj5Var.o(-7.0f);
        bj5Var.g(1.7f);
        bj5Var.e(0.46f, 0.0f, 0.68f, -0.57f, 0.33f, -0.87f);
        bj5Var.h(12.67f, 3.6f);
        bj5Var.e(-0.38f, -0.34f, -0.96f, -0.34f, -1.34f, 0.0f);
        bj5Var.i(-8.36f, 7.53f);
        bj5Var.e(-0.34f, 0.3f, -0.13f, 0.87f, 0.33f, 0.87f);
        bj5Var.f(5.0f);
        bj5Var.o(7.0f);
        bj5Var.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        bj5Var.g(3.0f);
        bj5Var.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        bj5Var.c();
        jt3.a(jt3Var, bj5Var.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        b = kt3VarB;
        return kt3VarB;
    }
}
