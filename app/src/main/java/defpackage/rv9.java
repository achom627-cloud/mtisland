package defpackage;

import android.content.Context;
import com.pryshedko.mtisland.R;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class rv9 {
    public static kt3 a;
    public static kt3 b;

    public static final void a(qx0 qx0Var, lu4 lu4Var, ra3 ra3Var, int i) {
        ra3 ra3Var2 = ra3Var;
        lu4Var.getClass();
        ra3Var2.c0(860292981);
        int i2 = i | (ra3Var2.h(qx0Var) ? 4 : 2) | (ra3Var2.f(lu4Var) ? 32 : 16);
        if (ra3Var2.R(i2 & 1, (i2 & 19) != 18)) {
            Context context = (Context) ra3Var2.j(id.b);
            fg1 fg1VarA = sh9.a(context);
            Object objO = ra3Var2.O();
            lo8 lo8Var = wk1.a;
            if (objO == lo8Var) {
                objO = a5a.k(new ch2(0.0f));
                ra3Var2.k0(objO);
            }
            oy4 oy4Var = (oy4) objO;
            lu4 lu4VarC = lu4Var.c(nt6.c);
            boolean zH = ra3Var2.h(context);
            Object objO2 = ra3Var2.O();
            if (zH || objO2 == lo8Var) {
                objO2 = new mz(oy4Var, context, 7);
                ra3Var2.k0(objO2);
            }
            lu4 lu4VarC2 = ld9.c(lu4VarC, (z83) objO2);
            sn4 sn4VarD = o70.d(ro3.Z, false);
            int iHashCode = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL = ra3Var2.l();
            lu4 lu4VarD = x29.d(ra3Var2, lu4VarC2);
            qk1.h.getClass();
            ra3Var2.e0();
            boolean z = ra3Var2.S;
            e04 e04Var = u64.M0;
            if (z) {
                ra3Var2.k(e04Var);
            } else {
                ra3Var2.n0();
            }
            xj1 xj1Var = m7a.a0;
            t58.e(xj1Var, ra3Var2, sn4VarD);
            xj1 xj1Var2 = m7a.Z;
            t58.e(xj1Var2, ra3Var2, qk5VarL);
            Integer numValueOf = Integer.valueOf(iHashCode);
            xj1 xj1Var3 = m7a.b0;
            t58.e(xj1Var3, ra3Var2, numValueOf);
            t58.d(ra3Var2);
            xj1 xj1Var4 = m7a.Y;
            t58.e(xj1Var4, ra3Var2, lu4VarD);
            iu4 iu4Var = iu4.b;
            lu4 lu4VarC3 = nt6.c(iu4Var, 1.0f);
            int i3 = st6.a;
            lu4 lu4VarE = nt6.e(lu4VarC3, 48.0f);
            f96 f96VarA = e96.a(i18.a, ro3.f0, ra3Var2, 48);
            int iHashCode2 = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL2 = ra3Var2.l();
            lu4 lu4VarD2 = x29.d(ra3Var2, lu4VarE);
            ra3Var2.e0();
            if (ra3Var2.S) {
                ra3Var2.k(e04Var);
            } else {
                ra3Var2.n0();
            }
            t58.e(xj1Var, ra3Var2, f96VarA);
            t58.e(xj1Var2, ra3Var2, qk5VarL2);
            hi0.r(iHashCode2, ra3Var2, xj1Var3, ra3Var2);
            t58.e(xj1Var4, ra3Var2, lu4VarD2);
            lu4 lu4VarC4 = hi0.c(1.0f, nt6.p(iu4Var, 3), true);
            hh1 hh1VarA = gh1.a(i18.c, ro3.h0, ra3Var2, 0);
            int iHashCode3 = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL3 = ra3Var2.l();
            lu4 lu4VarD3 = x29.d(ra3Var2, lu4VarC4);
            ra3Var2.e0();
            if (ra3Var2.S) {
                ra3Var2.k(e04Var);
            } else {
                ra3Var2.n0();
            }
            t58.e(xj1Var, ra3Var2, hh1VarA);
            t58.e(xj1Var2, ra3Var2, qk5VarL3);
            hi0.r(iHashCode3, ra3Var2, xj1Var3, ra3Var2);
            t58.e(xj1Var4, ra3Var2, lu4VarD3);
            lu4 lu4VarP = nt6.p(iu4Var, 3);
            String strC = p6a.c(R.string.warning_enable_any_feature, ra3Var2);
            long j = fg1VarA.a;
            i07 i07Var = jn4.a;
            nc7.b(strC, lu4VarP, j, null, 0L, null, null, 0L, null, 0L, 2, false, 3, 0, ((hn4) ra3Var2.j(i07Var)).b.h, ra3Var, 48, 24960, 110584);
            ra3Var.p(true);
            s86 s86VarA = t86.a(100);
            if (((Number) a5a.c(qx0Var.C, ra3Var).getValue()).intValue() == 3) {
                ra3Var.a0(486167631);
                lu4 lu4VarE2 = ln8.e(ze9.m(nt6.e(nt6.p(iu4Var, 3), st6.h), 16.0f, 0.0f, 0.0f, 0.0f, 14), s86VarA);
                boolean z2 = (i2 & 14) == 4 || ra3Var.h(qx0Var);
                Object objO3 = ra3Var.O();
                if (z2 || objO3 == lo8Var) {
                    objO3 = new oz(qx0Var, 13);
                    ra3Var.k0(objO3);
                }
                nc7.b(p6a.c(R.string.warning_enable_any_feature_action_disable, ra3Var), nt6.p(ze9.k(r48.d(u58.b(lu4VarE2, false, null, null, (x83) objO3, 15), fg1VarA.a, s86VarA), 16.0f, 0.0f, 2), 2), fg1VarA.b, null, 0L, null, null, 0L, new z87(3), 0L, 0, false, 0, 0, ((hn4) ra3Var.j(i07Var)).b.m, ra3Var, 0, 0, 130040);
                ra3Var2 = ra3Var;
                ra3Var2.p(false);
            } else {
                ra3Var.a0(487041304);
                lu4 lu4VarE3 = ln8.e(ze9.m(nt6.e(nt6.p(iu4Var, 3), st6.h), 16.0f, 0.0f, 0.0f, 0.0f, 14), s86VarA);
                boolean zH2 = ((i2 & 14) == 4 || ra3Var.h(qx0Var)) | ra3Var.h(context);
                Object objO4 = ra3Var.O();
                if (zH2 || objO4 == lo8Var) {
                    objO4 = new fv7(qx0Var, context);
                    ra3Var.k0(objO4);
                }
                nc7.b(p6a.c(R.string.warning_enable_any_feature_action, ra3Var), nt6.p(ze9.k(r48.d(u58.b(lu4VarE3, false, null, null, (x83) objO4, 15), fg1VarA.j, s86VarA), 16.0f, 0.0f, 2), 2), fg1VarA.k, null, 0L, null, null, 0L, new z87(3), 0L, 0, false, 0, 0, ((hn4) ra3Var.j(i07Var)).b.m, ra3Var, 0, 0, 130040);
                ra3Var2 = ra3Var;
                ra3Var2.p(false);
            }
            ra3Var2.p(true);
            ra3Var2.p(true);
        } else {
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new ar(qx0Var, lu4Var, i, 2);
        }
    }

    public static final kt3 b() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.ExpandMore", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarK = j33.k(15.88f, 9.29f, 12.0f, 13.17f);
        bj5VarK.h(8.12f, 9.29f);
        bj5VarK.e(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
        bj5VarK.e(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
        bj5VarK.i(4.59f, 4.59f);
        bj5VarK.e(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        bj5VarK.i(4.59f, -4.59f);
        bj5VarK.e(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
        bj5VarK.e(-0.39f, -0.38f, -1.03f, -0.39f, -1.42f, 0.0f);
        bj5VarK.c();
        jt3.a(jt3Var, bj5VarK.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }

    public static final kt3 c() {
        kt3 kt3Var = b;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.Refresh", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarI = j33.i(17.65f, 6.35f);
        bj5VarI.e(-1.63f, -1.63f, -3.94f, -2.57f, -6.48f, -2.31f);
        bj5VarI.e(-3.67f, 0.37f, -6.69f, 3.35f, -7.1f, 7.02f);
        bj5VarI.d(3.52f, 15.91f, 7.27f, 20.0f, 12.0f, 20.0f);
        bj5VarI.e(3.19f, 0.0f, 5.93f, -1.87f, 7.21f, -4.56f);
        bj5VarI.e(0.32f, -0.67f, -0.16f, -1.44f, -0.9f, -1.44f);
        bj5VarI.e(-0.37f, 0.0f, -0.72f, 0.2f, -0.88f, 0.53f);
        bj5VarI.e(-1.13f, 2.43f, -3.84f, 3.97f, -6.8f, 3.31f);
        bj5VarI.e(-2.22f, -0.49f, -4.01f, -2.3f, -4.48f, -4.52f);
        bj5VarI.d(5.31f, 9.44f, 8.26f, 6.0f, 12.0f, 6.0f);
        bj5VarI.e(1.66f, 0.0f, 3.14f, 0.69f, 4.22f, 1.78f);
        bj5VarI.i(-1.51f, 1.51f);
        bj5VarI.e(-0.63f, 0.63f, -0.19f, 1.71f, 0.7f, 1.71f);
        bj5VarI.f(19.0f);
        bj5VarI.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        bj5VarI.n(6.41f);
        bj5VarI.e(0.0f, -0.89f, -1.08f, -1.34f, -1.71f, -0.71f);
        bj5VarI.i(-0.64f, 0.65f);
        bj5VarI.c();
        jt3.a(jt3Var, bj5VarI.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        b = kt3VarB;
        return kt3VarB;
    }
}
