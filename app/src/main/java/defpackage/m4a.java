package defpackage;

import com.pryshedko.mtisland.R;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class m4a {
    public static kt3 a;

    public static final void a(boolean z, z83 z83Var, ra3 ra3Var, int i) {
        z83Var.getClass();
        ra3Var.c0(-1490304723);
        int i2 = (ra3Var.g(z) ? 4 : 2) | i | (ra3Var.h(z83Var) ? 32 : 16);
        if (ra3Var.R(i2 & 1, (i2 & 19) != 18)) {
            Object objO = ra3Var.O();
            lo8 lo8Var = wk1.a;
            if (objO == lo8Var) {
                Integer numValueOf = Integer.valueOf(R.drawable.ic_brightness_curve_linear);
                Integer numValueOf2 = Integer.valueOf(R.string.brightness_method_linear);
                r67 r67Var = r67.U;
                objO = qz8.l(new p67(numValueOf, numValueOf2, null, r67Var, null, null, null, 500), new p67(Integer.valueOf(R.drawable.ic_brightness_curve_system), Integer.valueOf(R.string.brightness_method_system), null, r67Var, null, null, null, 500));
                ra3Var.k0(objO);
            }
            List list = (List) objO;
            iu4 iu4Var = iu4.b;
            lu4 lu4VarC = nt6.c(iu4Var, 1.0f);
            hh1 hh1VarA = gh1.a(i18.c, ro3.h0, ra3Var, 0);
            int iHashCode = Long.hashCode(ra3Var.T);
            qk5 qk5VarL = ra3Var.l();
            lu4 lu4VarD = x29.d(ra3Var, lu4VarC);
            qk1.h.getClass();
            ra3Var.e0();
            if (ra3Var.S) {
                ra3Var.k(u64.M0);
            } else {
                ra3Var.n0();
            }
            t58.e(m7a.a0, ra3Var, hh1VarA);
            t58.e(m7a.Z, ra3Var, qk5VarL);
            t58.e(m7a.b0, ra3Var, Integer.valueOf(iHashCode));
            t58.d(ra3Var);
            t58.e(m7a.Y, ra3Var, lu4VarD);
            lu4 lu4VarM = ze9.m(iu4Var, 0.0f, 22.0f, 0.0f, 0.0f, 13);
            int i3 = i2 & 112;
            boolean z2 = i3 == 32;
            Object objO2 = ra3Var.O();
            if (z2 || objO2 == lo8Var) {
                objO2 = new dt5(3, z83Var);
                ra3Var.k0(objO2);
            }
            wf7.a(lu4VarM, R.string.brightness_method_title, hi0.q(z, R.string.edit_screen_btn_reset, (x83) objO2, false), null, null, ra3Var, 0, 24);
            lu4 lu4VarC2 = nt6.c(ze9.l(iu4Var, 16.0f, 14.0f, 16.0f, 0.0f), 1.0f);
            int i4 = st6.a;
            lu4 lu4VarE = nt6.e(lu4VarC2, 56.0f);
            ra4 ra4VarC = s7a.c(1, ra3Var, false);
            boolean z3 = i3 == 32;
            Object objO3 = ra3Var.O();
            if (z3 || objO3 == lo8Var) {
                objO3 = new xd4(16, z83Var);
                ra3Var.k0(objO3);
            }
            gt9.b(lu4VarE, list, z ? 1 : 0, ra4VarC, false, false, false, (z83) objO3, ra3Var, 0, 112);
            ra3Var.p(true);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new xo0(i, 3, z83Var, z);
        }
    }

    public static final void b(int i, x83 x83Var, x83 x83Var2, ra3 ra3Var, int i2) {
        e04 e04Var;
        x83 x83Var3 = x83Var;
        ra3 ra3Var2 = ra3Var;
        x83Var3.getClass();
        x83Var2.getClass();
        ra3Var2.c0(-1990913306);
        int i3 = i2 | (ra3Var2.d(i) ? 4 : 2) | (ra3Var2.h(x83Var3) ? 32 : 16) | (ra3Var2.h(x83Var2) ? 256 : 128);
        if (ra3Var2.R(i3 & 1, (i3 & 147) != 146)) {
            hh1 hh1VarA = gh1.a(i18.c, ro3.h0, ra3Var2, 0);
            int iHashCode = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL = ra3Var2.l();
            iu4 iu4Var = iu4.b;
            lu4 lu4VarD = x29.d(ra3Var2, iu4Var);
            qk1.h.getClass();
            ra3Var2.e0();
            boolean z = ra3Var2.S;
            e04 e04Var2 = u64.M0;
            if (z) {
                ra3Var2.k(e04Var2);
            } else {
                ra3Var2.n0();
            }
            xj1 xj1Var = m7a.a0;
            t58.e(xj1Var, ra3Var2, hh1VarA);
            xj1 xj1Var2 = m7a.Z;
            t58.e(xj1Var2, ra3Var2, qk5VarL);
            Integer numValueOf = Integer.valueOf(iHashCode);
            xj1 xj1Var3 = m7a.b0;
            t58.e(xj1Var3, ra3Var2, numValueOf);
            t58.d(ra3Var2);
            xj1 xj1Var4 = m7a.Y;
            t58.e(xj1Var4, ra3Var2, lu4VarD);
            lu4 lu4VarM = ze9.m(iu4Var, 0.0f, 22.0f, 0.0f, 0.0f, 13);
            a30 a30Var = ro3.e0;
            is isVar = i18.a;
            f96 f96VarA = e96.a(isVar, a30Var, ra3Var2, 0);
            int iHashCode2 = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL2 = ra3Var2.l();
            lu4 lu4VarD2 = x29.d(ra3Var2, lu4VarM);
            ra3Var2.e0();
            if (ra3Var2.S) {
                ra3Var2.k(e04Var2);
            } else {
                ra3Var2.n0();
            }
            t58.e(xj1Var, ra3Var2, f96VarA);
            t58.e(xj1Var2, ra3Var2, qk5VarL2);
            hi0.r(iHashCode2, ra3Var2, xj1Var3, ra3Var2);
            t58.e(xj1Var4, ra3Var2, lu4VarD2);
            lu4 lu4VarM2 = ze9.m(nt6.p(g96.b(iu4Var, 1.0f), 3), 24.0f, 0.0f, 0.0f, 0.0f, 14);
            a30 a30Var2 = ro3.f0;
            nc7.b(p6a.c(R.string.add_slider_calibrate_brightness_title, ra3Var2), nt6.p(lu4VarM2, 2), p58.f(ra3Var2).a, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, p58.g(ra3Var2).h, ra3Var, 0, 0, 131064);
            lu4 lu4VarP = nt6.p(ln8.e(nt6.r(ze9.m(iu4Var, 0.0f, 0.0f, 16.0f, 0.0f, 11)), t86.a(100)), 2);
            boolean z2 = (i3 & 896) == 256;
            Object objO = ra3Var.O();
            lo8 lo8Var = wk1.a;
            if (z2 || objO == lo8Var) {
                objO = new f55(24, x83Var2);
                ra3Var.k0(objO);
            }
            nc7.b(p6a.c(R.string.main_dynamic_cards_info, ra3Var), ze9.k(w2a.c(lu4VarP, (x83) objO, ra3Var), 8.0f, 0.0f, 2), p58.f(ra3Var).f, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, p58.g(ra3Var).h, ra3Var, 0, 0, 131064);
            ra3Var.p(true);
            lu4 lu4VarM3 = ze9.m(iu4Var, 0.0f, 14.0f, 0.0f, 0.0f, 13);
            f96 f96VarA2 = e96.a(isVar, a30Var2, ra3Var, 48);
            int iHashCode3 = Long.hashCode(ra3Var.T);
            qk5 qk5VarL3 = ra3Var.l();
            lu4 lu4VarD3 = x29.d(ra3Var, lu4VarM3);
            ra3Var.e0();
            if (ra3Var.S) {
                e04Var = e04Var2;
                ra3Var.k(e04Var);
            } else {
                e04Var = e04Var2;
                ra3Var.n0();
            }
            t58.e(xj1Var, ra3Var, f96VarA2);
            t58.e(xj1Var2, ra3Var, qk5VarL3);
            hi0.r(iHashCode3, ra3Var, xj1Var3, ra3Var);
            t58.e(xj1Var4, ra3Var, lu4VarD3);
            lu4 lu4VarF = nt6.f(ze9.l(g96.b(iu4Var, 1.0f), 16.0f, 0.0f, 16.0f, 0.0f), st6.c, Float.NaN);
            sq1 sq1Var = sq1.Y;
            lu4 lu4VarM4 = ze9.m(r48.d(ln8.e(lu4VarF, sq1Var.U), p58.f(ra3Var).D, sq1Var.U), 16.0f, 0.0f, 0.0f, 0.0f, 14);
            sn4 sn4VarD = o70.d(ro3.V, false);
            int iHashCode4 = Long.hashCode(ra3Var.T);
            qk5 qk5VarL4 = ra3Var.l();
            lu4 lu4VarD4 = x29.d(ra3Var, lu4VarM4);
            ra3Var.e0();
            if (ra3Var.S) {
                ra3Var.k(e04Var);
            } else {
                ra3Var.n0();
            }
            t58.e(xj1Var, ra3Var, sn4VarD);
            t58.e(xj1Var2, ra3Var, qk5VarL4);
            hi0.r(iHashCode4, ra3Var, xj1Var3, ra3Var);
            t58.e(xj1Var4, ra3Var, lu4VarD4);
            lu4 lu4VarA = t70.a.a(iu4Var, ro3.Y);
            f96 f96VarA3 = e96.a(isVar, a30Var2, ra3Var, 48);
            int iHashCode5 = Long.hashCode(ra3Var.T);
            qk5 qk5VarL5 = ra3Var.l();
            lu4 lu4VarD5 = x29.d(ra3Var, lu4VarA);
            ra3Var.e0();
            if (ra3Var.S) {
                ra3Var.k(e04Var);
            } else {
                ra3Var.n0();
            }
            t58.e(xj1Var, ra3Var, f96VarA3);
            t58.e(xj1Var2, ra3Var, qk5VarL5);
            hi0.r(iHashCode5, ra3Var, xj1Var3, ra3Var);
            t58.e(xj1Var4, ra3Var, lu4VarD5);
            nc7.b(uq1.k(p6a.c(R.string.add_slider_brightness_maximum, ra3Var), " "), null, p58.f(ra3Var).q, null, 0L, null, null, 0L, null, 0L, 2, false, 1, 0, p58.g(ra3Var).h, ra3Var, 0, 24960, 110586);
            ra3Var2 = ra3Var;
            ln4.b(String.valueOf(i), null, mn1.r, null, "maxBrightness", null, y49.a, ra3Var2, 1597440, 42);
            ra3Var2.p(true);
            ra3Var2.p(true);
            lu4 lu4VarM5 = ze9.m(iu4Var, 0.0f, 0.0f, 16.0f, 0.0f, 11);
            boolean z3 = (i3 & 112) == 32;
            Object objO2 = ra3Var2.O();
            if (z3 || objO2 == lo8Var) {
                x83Var3 = x83Var;
                objO2 = new f55(25, x83Var3);
                ra3Var2.k0(objO2);
            } else {
                x83Var3 = x83Var;
            }
            s2a.a(lu4VarM5, R.drawable.ic_reset_brightness, R.string.accessibility_open_calibrate_brightness, (x83) objO2, ra3Var2, 0);
            ra3Var2.p(true);
            ra3Var2.p(true);
        } else {
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new xq(i, x83Var3, x83Var2, i2, 16);
        }
    }

    public static final kt3 c() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.Audiotrack", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarI = kq5.i(12.0f, 5.0f, 8.55f);
        bj5VarI.e(-0.94f, -0.54f, -2.1f, -0.75f, -3.33f, -0.32f);
        bj5VarI.e(-1.34f, 0.48f, -2.37f, 1.67f, -2.61f, 3.07f);
        bj5VarI.e(-0.46f, 2.74f, 1.86f, 5.08f, 4.59f, 4.65f);
        bj5VarI.e(1.96f, -0.31f, 3.35f, -2.11f, 3.35f, -4.1f);
        bj5VarI.n(7.0f);
        bj5VarI.g(2.0f);
        bj5VarI.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        bj5VarI.m(-0.9f, -2.0f, -2.0f, -2.0f);
        bj5VarI.g(-2.0f);
        bj5VarI.e(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        bj5VarI.c();
        jt3.a(jt3Var, bj5VarI.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }

    public static final boolean d(String str) {
        str.getClass();
        return (str.equals("GET") || str.equals("HEAD")) ? false : true;
    }
}
