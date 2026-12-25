package defpackage;

import android.content.Context;
import android.widget.EdgeEffect;
import com.pryshedko.mtisland.R;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class vh9 {
    public static kt3 a;

    /* JADX WARN: Code duplicated, block: B:47:0x01e7  */
    public static final void a(qx0 qx0Var, lu4 lu4Var, ra3 ra3Var, int i) {
        int i2;
        qx0 qx0Var2;
        boolean z;
        Object objO;
        qx0 qx0Var3 = qx0Var;
        ra3 ra3Var2 = ra3Var;
        lu4Var.getClass();
        ra3Var2.c0(-1505111331);
        int i3 = i | (ra3Var2.h(qx0Var3) ? 4 : 2) | (ra3Var2.f(lu4Var) ? 32 : 16);
        if (ra3Var2.R(i3 & 1, (i3 & 19) != 18)) {
            Context context = (Context) ra3Var2.j(id.b);
            fg1 fg1VarA = sh9.a(context);
            Object objO2 = ra3Var2.O();
            lo8 lo8Var = wk1.a;
            if (objO2 == lo8Var) {
                objO2 = a5a.k(new ch2(0.0f));
                ra3Var2.k0(objO2);
            }
            oy4 oy4Var = (oy4) objO2;
            lu4 lu4VarC = lu4Var.c(nt6.c);
            boolean zH = ra3Var2.h(context);
            Object objO3 = ra3Var2.O();
            int i4 = 3;
            if (zH || objO3 == lo8Var) {
                objO3 = new mz(oy4Var, context, i4);
                ra3Var2.k0(objO3);
            }
            lu4 lu4VarC2 = ld9.c(lu4VarC, (z83) objO3);
            sn4 sn4VarD = o70.d(ro3.Z, false);
            int iHashCode = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL = ra3Var2.l();
            lu4 lu4VarD = x29.d(ra3Var2, lu4VarC2);
            qk1.h.getClass();
            ra3Var2.e0();
            boolean z2 = ra3Var2.S;
            e04 e04Var = u64.M0;
            if (z2) {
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
            int i5 = st6.a;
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
            String strC = p6a.c(R.string.pro_feature_card_text, ra3Var2);
            long j = fg1VarA.a;
            i07 i07Var = jn4.a;
            i2 = 1;
            nc7.b(strC, lu4VarP, j, null, 0L, null, null, 0L, null, 0L, 2, false, 3, 0, ((hn4) ra3Var2.j(i07Var)).b.h, ra3Var, 48, 24960, 110584);
            ra3Var.p(true);
            s86 s86VarA = t86.a(100);
            lu4 lu4VarE2 = ln8.e(ze9.m(nt6.e(nt6.p(iu4Var, 3), st6.h), 16.0f, 0.0f, 0.0f, 0.0f, 14), s86VarA);
            if ((i3 & 14) != 4) {
                qx0Var2 = qx0Var;
                if (!ra3Var.h(qx0Var2)) {
                    z = false;
                }
                objO = ra3Var.O();
                if (z || objO == lo8Var) {
                    objO = new oz(qx0Var2, 8);
                    ra3Var.k0(objO);
                }
                qx0Var3 = qx0Var;
                nc7.b(p6a.c(R.string.main_screen_unlock_pro, ra3Var), nt6.p(ze9.k(r48.d(u58.b(lu4VarE2, false, null, null, (x83) objO, 15), fg1VarA.a, s86VarA), 16.0f, 0.0f, 2), 2), fg1VarA.b, null, 0L, null, null, 0L, new z87(3), 0L, 0, false, 0, 0, ((hn4) ra3Var.j(i07Var)).b.m, ra3Var, 0, 0, 130040);
                ra3Var2 = ra3Var;
                ra3Var2.p(true);
                ra3Var2.p(true);
            } else {
                qx0Var2 = qx0Var;
            }
            z = true;
            objO = ra3Var.O();
            if (z) {
                objO = new oz(qx0Var2, 8);
                ra3Var.k0(objO);
            } else {
                objO = new oz(qx0Var2, 8);
                ra3Var.k0(objO);
            }
            qx0Var3 = qx0Var;
            nc7.b(p6a.c(R.string.main_screen_unlock_pro, ra3Var), nt6.p(ze9.k(r48.d(u58.b(lu4VarE2, false, null, null, (x83) objO, 15), fg1VarA.a, s86VarA), 16.0f, 0.0f, 2), 2), fg1VarA.b, null, 0L, null, null, 0L, new z87(3), 0L, 0, false, 0, 0, ((hn4) ra3Var.j(i07Var)).b.m, ra3Var, 0, 0, 130040);
            ra3Var2 = ra3Var;
            ra3Var2.p(true);
            ra3Var2.p(true);
        } else {
            i2 = 1;
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new ar(qx0Var3, lu4Var, i, i2);
        }
    }

    public static float b(EdgeEffect edgeEffect, float f, float f2, dc2 dc2Var) {
        float distance;
        float f3 = sm2.a;
        double dB = dc2Var.b() * 386.0878f * 160.0f * 0.84f;
        double dAbs = Math.abs(f) * 0.35f;
        double d = ((double) sm2.a) * dB;
        float fExp = (float) (Math.exp((sm2.b / sm2.c) * Math.log(dAbs / d)) * d);
        try {
            distance = edgeEffect.getDistance();
        } catch (Throwable unused) {
            distance = 0.0f;
        }
        if (fExp > distance * f2) {
            return 0.0f;
        }
        edgeEffect.onAbsorb(ln4.i(f));
        return f;
    }

    public static final kt3 c() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.PortableWifiOff", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarK = j33.k(3.42f, 2.36f, 2.01f, 3.78f);
        bj5VarK.h(4.1f, 5.87f);
        bj5VarK.d(2.79f, 7.57f, 2.0f, 9.69f, 2.0f, 12.0f);
        bj5VarK.e(0.0f, 3.7f, 2.01f, 6.92f, 4.99f, 8.65f);
        bj5VarK.i(1.0f, -1.73f);
        bj5VarK.d(5.61f, 17.53f, 4.0f, 14.96f, 4.0f, 12.0f);
        bj5VarK.e(0.0f, -1.76f, 0.57f, -3.38f, 1.53f, -4.69f);
        bj5VarK.i(1.43f, 1.44f);
        bj5VarK.d(6.36f, 9.68f, 6.0f, 10.8f, 6.0f, 12.0f);
        bj5VarK.e(0.0f, 2.22f, 1.21f, 4.15f, 3.0f, 5.19f);
        bj5VarK.i(1.0f, -1.74f);
        bj5VarK.e(-1.19f, -0.7f, -2.0f, -1.97f, -2.0f, -3.45f);
        bj5VarK.e(0.0f, -0.65f, 0.17f, -1.25f, 0.44f, -1.79f);
        bj5VarK.i(1.58f, 1.58f);
        bj5VarK.h(10.0f, 12.0f);
        bj5VarK.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        bj5VarK.i(0.21f, -0.02f);
        bj5VarK.i(7.52f, 7.52f);
        j33.x(bj5VarK, 1.41f, -1.41f, 3.42f, 2.36f);
        bj5VarK.j(17.71f, 13.82f);
        bj5VarK.e(0.18f, -0.57f, 0.29f, -1.19f, 0.29f, -1.82f);
        bj5VarK.e(0.0f, -3.31f, -2.69f, -6.0f, -6.0f, -6.0f);
        bj5VarK.e(-0.63f, 0.0f, -1.25f, 0.11f, -1.82f, 0.29f);
        bj5VarK.i(1.72f, 1.72f);
        bj5VarK.e(0.03f, 0.0f, 0.06f, -0.01f, 0.1f, -0.01f);
        bj5VarK.e(2.21f, 0.0f, 4.0f, 1.79f, 4.0f, 4.0f);
        bj5VarK.e(0.0f, 0.04f, -0.01f, 0.07f, -0.01f, 0.11f);
        bj5VarK.i(1.72f, 1.71f);
        bj5VarK.c();
        bj5VarK.j(12.0f, 4.0f);
        bj5VarK.e(4.42f, 0.0f, 8.0f, 3.58f, 8.0f, 8.0f);
        bj5VarK.e(0.0f, 1.2f, -0.29f, 2.32f, -0.77f, 3.35f);
        bj5VarK.i(1.49f, 1.49f);
        bj5VarK.d(21.53f, 15.4f, 22.0f, 13.76f, 22.0f, 12.0f);
        bj5VarK.e(0.0f, -5.52f, -4.48f, -10.0f, -10.0f, -10.0f);
        bj5VarK.e(-1.76f, 0.0f, -3.4f, 0.48f, -4.84f, 1.28f);
        bj5VarK.i(1.48f, 1.48f);
        bj5VarK.d(9.66f, 4.28f, 10.8f, 4.0f, 12.0f, 4.0f);
        bj5VarK.c();
        jt3.a(jt3Var, bj5VarK.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }
}
