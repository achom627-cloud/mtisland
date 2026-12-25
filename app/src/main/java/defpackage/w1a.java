package defpackage;

import android.graphics.BlendMode;
import com.pryshedko.mtisland.R;
import com.pryshedko.mtisland.utils.shizuku.ShadeBlockUserService;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class w1a {
    public static kt3 a;

    public static final void a(int i, int i2, x83 x83Var, x83 x83Var2, n93 n93Var, ra3 ra3Var, int i3) {
        ra3 ra3Var2 = ra3Var;
        x83Var.getClass();
        x83Var2.getClass();
        ra3Var2.c0(1916059490);
        int i4 = i3 | (ra3Var2.d(i) ? 4 : 2) | (ra3Var2.h(x83Var) ? 2048 : 1024) | (ra3Var2.h(x83Var2) ? 16384 : 8192) | (ra3Var2.h(n93Var) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND);
        if (ra3Var2.R(i4 & 1, (74771 & i4) != 74770)) {
            iu4 iu4Var = iu4.b;
            lu4 lu4VarC = nt6.c(iu4Var, 1.0f);
            int i5 = st6.a;
            lu4 lu4VarE = nt6.e(lu4VarC, 56.0f);
            f96 f96VarA = e96.a(i18.d, ro3.f0, ra3Var2, 54);
            int iHashCode = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL = ra3Var2.l();
            lu4 lu4VarD = x29.d(ra3Var2, lu4VarE);
            qk1.h.getClass();
            ra3Var2.e0();
            if (ra3Var2.S) {
                ra3Var2.k(u64.M0);
            } else {
                ra3Var2.n0();
            }
            t58.e(m7a.a0, ra3Var2, f96VarA);
            t58.e(m7a.Z, ra3Var2, qk5VarL);
            t58.e(m7a.b0, ra3Var2, Integer.valueOf(iHashCode));
            t58.d(ra3Var2);
            t58.e(m7a.Y, ra3Var2, lu4VarD);
            lu4 lu4VarF = j33.f(ze9.m(iu4Var, 24.0f, 0.0f, 0.0f, 0.0f, 14));
            boolean z = (i4 & 7168) == 2048;
            Object objO = ra3Var2.O();
            if (z || objO == wk1.a) {
                objO = new xs1(12, x83Var);
                ra3Var2.k0(objO);
            }
            kk8.a(lu4VarF, R.drawable.ic_arrow_back, (x83) objO, ra3Var2, 0);
            lu4 lu4VarP = nt6.p(ze9.m(nt6.b(g96.b(nt6.c(iu4Var, 1.0f), 1.0f), 1.0f), 20.0f, 0.0f, 0.0f, 0.0f, 14), 2);
            String strC = p6a.c(i, ra3Var2);
            i07 i07Var = jn4.a;
            nc7.b(strC, lu4VarP, ((hn4) ra3Var2.j(i07Var)).a.q, null, 0L, n63.d0, null, 0L, null, 0L, 0, false, 0, 0, ((hn4) ra3Var2.j(i07Var)).b.g, ra3Var, 1572864, 0, 131000);
            ra3Var2 = ra3Var;
            do4.e(false, null, mn1.s, mn1.t, null, i29.c(-2134108514, new kq0(5, x83Var2), ra3Var2), ra3Var2, 1572918, 18);
            if (n93Var == null) {
                ra3Var2.a0(-1336547117);
            } else {
                ra3Var2.a0(1203811566);
                n93Var.k(ra3Var2, Integer.valueOf((i4 >> 15) & 14));
            }
            ra3Var2.p(false);
            ra3Var2.p(true);
        } else {
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new ui(i, i2, x83Var, x83Var2, n93Var, i3);
        }
    }

    public static final kt3 b() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.Sensors", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarI = j33.i(8.54f, 8.54f);
        bj5VarI.e(0.35f, 0.35f, 0.37f, 0.88f, 0.1f, 1.29f);
        bj5VarI.d(8.24f, 10.45f, 8.0f, 11.2f, 8.0f, 12.0f);
        bj5VarI.e(0.0f, 0.8f, 0.24f, 1.55f, 0.64f, 2.17f);
        bj5VarI.e(0.27f, 0.41f, 0.24f, 0.95f, -0.11f, 1.29f);
        bj5VarI.e(-0.43f, 0.43f, -1.17f, 0.4f, -1.51f, -0.11f);
        bj5VarI.d(6.38f, 14.4f, 6.0f, 13.24f, 6.0f, 12.0f);
        bj5VarI.e(0.0f, -1.21f, 0.36f, -2.33f, 0.97f, -3.28f);
        bj5VarI.d(7.33f, 8.18f, 8.08f, 8.08f, 8.54f, 8.54f);
        bj5VarI.c();
        bj5VarI.j(15.46f, 15.46f);
        bj5VarI.e(0.43f, 0.43f, 1.17f, 0.4f, 1.51f, -0.11f);
        bj5VarI.d(17.62f, 14.4f, 18.0f, 13.24f, 18.0f, 12.0f);
        bj5VarI.e(0.0f, -1.24f, -0.38f, -2.4f, -1.03f, -3.36f);
        bj5VarI.e(-0.34f, -0.5f, -1.08f, -0.54f, -1.51f, -0.11f);
        bj5VarI.e(-0.35f, 0.35f, -0.37f, 0.88f, -0.11f, 1.29f);
        bj5VarI.d(15.76f, 10.45f, 16.0f, 11.2f, 16.0f, 12.0f);
        bj5VarI.e(0.0f, 0.8f, -0.24f, 1.55f, -0.64f, 2.17f);
        bj5VarI.d(15.09f, 14.58f, 15.12f, 15.12f, 15.46f, 15.46f);
        bj5VarI.c();
        bj5VarI.j(12.0f, 10.0f);
        bj5VarI.e(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        bj5VarI.m(0.9f, 2.0f, 2.0f, 2.0f);
        bj5VarI.m(2.0f, -0.9f, 2.0f, -2.0f);
        bj5VarI.l(13.1f, 10.0f, 12.0f, 10.0f);
        bj5VarI.c();
        bj5VarI.j(18.32f, 18.32f);
        bj5VarI.e(0.42f, 0.42f, 1.12f, 0.39f, 1.5f, -0.08f);
        bj5VarI.d(21.18f, 16.53f, 22.0f, 14.36f, 22.0f, 12.0f);
        bj5VarI.m(-0.82f, -4.53f, -2.18f, -6.24f);
        bj5VarI.e(-0.37f, -0.47f, -1.07f, -0.5f, -1.5f, -0.08f);
        bj5VarI.e(-0.36f, 0.36f, -0.4f, 0.92f, -0.08f, 1.32f);
        bj5VarI.e(1.1f, 1.37f, 1.76f, 3.11f, 1.76f, 5.0f);
        bj5VarI.m(-0.66f, 3.63f, -1.76f, 5.0f);
        bj5VarI.d(17.92f, 17.39f, 17.96f, 17.96f, 18.32f, 18.32f);
        bj5VarI.c();
        bj5VarI.j(5.68f, 5.68f);
        bj5VarI.e(-0.42f, -0.42f, -1.12f, -0.39f, -1.5f, 0.08f);
        bj5VarI.d(2.82f, 7.47f, 2.0f, 9.64f, 2.0f, 12.0f);
        bj5VarI.m(0.82f, 4.53f, 2.18f, 6.24f);
        bj5VarI.e(0.37f, 0.47f, 1.07f, 0.5f, 1.5f, 0.08f);
        bj5VarI.e(0.36f, -0.36f, 0.4f, -0.92f, 0.08f, -1.32f);
        bj5VarI.d(4.66f, 15.63f, 4.0f, 13.89f, 4.0f, 12.0f);
        bj5VarI.m(0.66f, -3.63f, 1.76f, -5.0f);
        bj5VarI.d(6.08f, 6.61f, 6.04f, 6.04f, 5.68f, 5.68f);
        bj5VarI.c();
        jt3.a(jt3Var, bj5VarI.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }

    public static final BlendMode c(int i) {
        if (i == 0) {
            return BlendMode.CLEAR;
        }
        if (i == 1) {
            return BlendMode.SRC;
        }
        if (i == 2) {
            return BlendMode.DST;
        }
        if (i == 3) {
            return BlendMode.SRC_OVER;
        }
        if (i == 4) {
            return BlendMode.DST_OVER;
        }
        if (i == 5) {
            return BlendMode.SRC_IN;
        }
        if (i == 6) {
            return BlendMode.DST_IN;
        }
        if (i == 7) {
            return BlendMode.SRC_OUT;
        }
        if (i == 8) {
            return BlendMode.DST_OUT;
        }
        if (i == 9) {
            return BlendMode.SRC_ATOP;
        }
        if (i == 10) {
            return BlendMode.DST_ATOP;
        }
        if (i == 11) {
            return BlendMode.XOR;
        }
        if (i == 12) {
            return BlendMode.PLUS;
        }
        if (i == 13) {
            return BlendMode.MODULATE;
        }
        if (i == 14) {
            return BlendMode.SCREEN;
        }
        if (i == 15) {
            return BlendMode.OVERLAY;
        }
        if (i == 16) {
            return BlendMode.DARKEN;
        }
        if (i == 17) {
            return BlendMode.LIGHTEN;
        }
        if (i == 18) {
            return BlendMode.COLOR_DODGE;
        }
        if (i == 19) {
            return BlendMode.COLOR_BURN;
        }
        if (i == 20) {
            return BlendMode.HARD_LIGHT;
        }
        if (i == 21) {
            return BlendMode.SOFT_LIGHT;
        }
        if (i == 22) {
            return BlendMode.DIFFERENCE;
        }
        if (i == 23) {
            return BlendMode.EXCLUSION;
        }
        if (i == 24) {
            return BlendMode.MULTIPLY;
        }
        if (i == 25) {
            return BlendMode.HUE;
        }
        if (i == 26) {
            return BlendMode.SATURATION;
        }
        if (i == 27) {
            return BlendMode.COLOR;
        }
        return i == 28 ? BlendMode.LUMINOSITY : BlendMode.SRC_OVER;
    }
}
