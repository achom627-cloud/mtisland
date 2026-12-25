package defpackage;

import com.pryshedko.mtisland.R;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ft {
    public static final y20 a = new y20(-1.0f);
    public static final y20 b = new y20(1.0f);
    public static kt3 c;
    public static kt3 d;

    public static final void a(h21 h21Var, z83 z83Var, ra3 ra3Var, int i) {
        ra3 ra3Var2 = ra3Var;
        h21Var.getClass();
        z83Var.getClass();
        ra3Var2.c0(1421282898);
        int i2 = 4;
        int i3 = (ra3Var2.d(h21Var.ordinal()) ? 4 : 2) | i | (ra3Var2.h(z83Var) ? 32 : 16);
        if (ra3Var2.R(i3 & 1, (i3 & 19) != 18)) {
            oq oqVar = (oq) ra3Var2.j(nq.a);
            h21 h21Var2 = (oqVar == null || !oqVar.a) ? h21.V : h21.W;
            iu4 iu4Var = iu4.b;
            lu4 lu4VarP = nt6.p(nt6.c(iu4Var, 1.0f), 3);
            hh1 hh1VarA = gh1.a(i18.c, ro3.h0, ra3Var2, 0);
            int iHashCode = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL = ra3Var2.l();
            lu4 lu4VarD = x29.d(ra3Var2, lu4VarP);
            qk1.h.getClass();
            ra3Var2.e0();
            if (ra3Var2.S) {
                ra3Var2.k(u64.M0);
            } else {
                ra3Var2.n0();
            }
            t58.e(m7a.a0, ra3Var2, hh1VarA);
            t58.e(m7a.Z, ra3Var2, qk5VarL);
            t58.e(m7a.b0, ra3Var2, Integer.valueOf(iHashCode));
            t58.d(ra3Var2);
            t58.e(m7a.Y, ra3Var2, lu4VarD);
            lu4 lu4VarM = ze9.m(iu4Var, 0.0f, 22.0f, 0.0f, 0.0f, 13);
            boolean z = h21Var != h21Var2;
            int i4 = i3 & 112;
            boolean zD = (i4 == 32) | ra3Var2.d(h21Var2.ordinal());
            Object objO = ra3Var2.O();
            lo8 lo8Var = wk1.a;
            if (zD || objO == lo8Var) {
                objO = new up0(i2, z83Var, h21Var2);
                ra3Var2.k0(objO);
            }
            wf7.a(lu4VarM, R.string.card_design, hi0.q(z, R.string.edit_screen_btn_reset, (x83) objO, false), null, null, ra3Var2, 0, 24);
            Object objO2 = ra3Var2.O();
            if (objO2 == lo8Var) {
                Integer numValueOf = Integer.valueOf(R.drawable.ic_card_design_classic);
                Integer numValueOf2 = Integer.valueOf(R.string.card_design_classic);
                r67 r67Var = r67.U;
                objO2 = qz8.l(new p67(numValueOf, numValueOf2, null, r67Var, null, null, null, 500), new p67(Integer.valueOf(R.drawable.ic_card_design_expressive), Integer.valueOf(R.string.card_design_expressive), null, r67Var, null, null, null, 500));
                ra3Var2.k0(objO2);
            }
            List list = (List) objO2;
            lu4 lu4VarC = nt6.c(ze9.l(iu4Var, 16.0f, 14.0f, 16.0f, 0.0f), 1.0f);
            int i5 = st6.a;
            lu4 lu4VarE = nt6.e(lu4VarC, 56.0f);
            int iOrdinal = h21Var.ordinal();
            ra4 ra4VarC = s7a.c(1, ra3Var2, false);
            boolean z2 = i4 == 32;
            Object objO3 = ra3Var2.O();
            if (z2 || objO3 == lo8Var) {
                objO3 = new u4(6, z83Var);
                ra3Var2.k0(objO3);
            }
            gt9.b(lu4VarE, list, iOrdinal, ra4VarC, false, false, false, (z83) objO3, ra3Var, 0, 112);
            ra3Var2 = ra3Var;
            ra3Var2.p(true);
        } else {
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new vo0(i, h21Var, z83Var, 6);
        }
    }

    public static final kt3 b() {
        kt3 kt3Var = c;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("AutoMirrored.Rounded.Logout", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, true, 96);
        int i = as7.a;
        long j = ef1.b;
        ex6 ex6Var = new ex6(j);
        bj5 bj5VarV = j33.v(5.0f, 5.0f, 6.0f);
        bj5VarV.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        bj5VarV.o(0.0f);
        bj5VarV.e(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        bj5VarV.f(5.0f);
        bj5VarV.d(3.9f, 3.0f, 3.0f, 3.9f, 3.0f, 5.0f);
        bj5VarV.o(14.0f);
        bj5VarV.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        bj5VarV.g(6.0f);
        bj5VarV.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        bj5VarV.o(0.0f);
        bj5VarV.e(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        bj5VarV.f(5.0f);
        bj5VarV.n(5.0f);
        bj5VarV.c();
        jt3.a(jt3Var, bj5VarV.a, 0, ex6Var);
        ex6 ex6Var2 = new ex6(j);
        bj5 bj5VarW = j33.w(20.65f, 11.65f, -2.79f, -2.79f);
        bj5VarW.d(17.54f, 8.54f, 17.0f, 8.76f, 17.0f, 9.21f);
        bj5VarW.n(11.0f);
        bj5VarW.g(-7.0f);
        bj5VarW.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        bj5VarW.o(0.0f);
        bj5VarW.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        bj5VarW.g(7.0f);
        bj5VarW.o(1.79f);
        bj5VarW.e(0.0f, 0.45f, 0.54f, 0.67f, 0.85f, 0.35f);
        bj5VarW.i(2.79f, -2.79f);
        bj5VarW.d(20.84f, 12.16f, 20.84f, 11.84f, 20.65f, 11.65f);
        bj5VarW.c();
        jt3.a(jt3Var, bj5VarW.a, 0, ex6Var2);
        kt3 kt3VarB = jt3Var.b();
        c = kt3VarB;
        return kt3VarB;
    }

    public static final kt3 c() {
        kt3 kt3Var = d;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.Timeline", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarI = j33.i(23.0f, 8.0f);
        bj5VarI.e(0.0f, 1.1f, -0.9f, 2.0f, -2.0f, 2.0f);
        bj5VarI.e(-0.18f, 0.0f, -0.35f, -0.02f, -0.51f, -0.07f);
        bj5VarI.i(-3.56f, 3.55f);
        bj5VarI.d(16.98f, 13.64f, 17.0f, 13.82f, 17.0f, 14.0f);
        bj5VarI.e(0.0f, 1.1f, -0.9f, 2.0f, -2.0f, 2.0f);
        bj5VarI.m(-2.0f, -0.9f, -2.0f, -2.0f);
        bj5VarI.e(0.0f, -0.18f, 0.02f, -0.36f, 0.07f, -0.52f);
        bj5VarI.i(-2.55f, -2.55f);
        bj5VarI.d(10.36f, 10.98f, 10.18f, 11.0f, 10.0f, 11.0f);
        bj5VarI.e(-0.18f, 0.0f, -0.36f, -0.02f, -0.52f, -0.07f);
        bj5VarI.i(-4.55f, 4.56f);
        bj5VarI.d(4.98f, 15.65f, 5.0f, 15.82f, 5.0f, 16.0f);
        bj5VarI.e(0.0f, 1.1f, -0.9f, 2.0f, -2.0f, 2.0f);
        bj5VarI.m(-2.0f, -0.9f, -2.0f, -2.0f);
        bj5VarI.m(0.9f, -2.0f, 2.0f, -2.0f);
        bj5VarI.e(0.18f, 0.0f, 0.35f, 0.02f, 0.51f, 0.07f);
        bj5VarI.i(4.56f, -4.55f);
        bj5VarI.d(8.02f, 9.36f, 8.0f, 9.18f, 8.0f, 9.0f);
        bj5VarI.e(0.0f, -1.1f, 0.9f, -2.0f, 2.0f, -2.0f);
        bj5VarI.m(2.0f, 0.9f, 2.0f, 2.0f);
        bj5VarI.e(0.0f, 0.18f, -0.02f, 0.36f, -0.07f, 0.52f);
        bj5VarI.i(2.55f, 2.55f);
        bj5VarI.d(14.64f, 12.02f, 14.82f, 12.0f, 15.0f, 12.0f);
        bj5VarI.e(0.18f, 0.0f, 0.36f, 0.02f, 0.52f, 0.07f);
        bj5VarI.i(3.55f, -3.56f);
        bj5VarI.d(19.02f, 8.35f, 19.0f, 8.18f, 19.0f, 8.0f);
        bj5VarI.e(0.0f, -1.1f, 0.9f, -2.0f, 2.0f, -2.0f);
        bj5VarI.l(23.0f, 6.9f, 23.0f, 8.0f);
        bj5VarI.c();
        jt3.a(jt3Var, bj5VarI.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        d = kt3VarB;
        return kt3VarB;
    }
}
