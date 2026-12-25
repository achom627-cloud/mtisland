package defpackage;

import com.pryshedko.mtisland.R;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class fba {
    public static kt3 a;
    public static kt3 b;

    public static final void a(p11 p11Var, z83 z83Var, ra3 ra3Var, int i) {
        ra3 ra3Var2 = ra3Var;
        p11Var.getClass();
        z83Var.getClass();
        ra3Var2.c0(136566029);
        int i2 = (ra3Var2.d(p11Var.ordinal()) ? 4 : 2) | i | (ra3Var2.h(z83Var) ? 32 : 16);
        if (ra3Var2.R(i2 & 1, (i2 & 19) != 18)) {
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
            boolean z = p11Var != p11.U;
            int i3 = i2 & 112;
            boolean z2 = i3 == 32;
            Object objO = ra3Var2.O();
            lo8 lo8Var = wk1.a;
            if (z2 || objO == lo8Var) {
                objO = new pr0(2, z83Var);
                ra3Var2.k0(objO);
            }
            wf7.a(lu4VarM, R.string.card_button_style, hi0.q(z, R.string.edit_screen_btn_reset, (x83) objO, false), null, null, ra3Var2, 0, 24);
            Object objO2 = ra3Var2.O();
            if (objO2 == lo8Var) {
                Integer numValueOf = Integer.valueOf(R.drawable.icon_style_hollow);
                Integer numValueOf2 = Integer.valueOf(R.string.card_button_style_filled);
                r67 r67Var = r67.U;
                objO2 = qz8.l(new p67(numValueOf, numValueOf2, null, r67Var, null, null, null, 500), new p67(Integer.valueOf(R.drawable.ic_style_filled), Integer.valueOf(R.string.card_button_style_tonal), null, r67Var, null, null, null, 500), new p67(Integer.valueOf(R.drawable.icon_style_outline), Integer.valueOf(R.string.card_button_style_outline), null, r67Var, null, null, null, 500));
                ra3Var2.k0(objO2);
            }
            List list = (List) objO2;
            lu4 lu4VarC = nt6.c(ze9.l(iu4Var, 16.0f, 14.0f, 16.0f, 0.0f), 1.0f);
            int i4 = st6.a;
            lu4 lu4VarE = nt6.e(lu4VarC, 72.0f);
            int iOrdinal = p11Var.ordinal();
            ra4 ra4VarC = s7a.c(0, ra3Var2, true);
            boolean z3 = i3 == 32;
            Object objO3 = ra3Var2.O();
            if (z3 || objO3 == lo8Var) {
                objO3 = new u4(5, z83Var);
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
            m16VarT.d = new vo0(i, p11Var, z83Var, 5);
        }
    }

    public static final kt3 b() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("AutoMirrored.Rounded.Login", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, true, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarK = j33.k(10.3f, 7.7f, 10.3f, 7.7f);
        bj5VarK.e(-0.39f, 0.39f, -0.39f, 1.01f, 0.0f, 1.4f);
        bj5VarK.i(1.9f, 1.9f);
        bj5VarK.f(3.0f);
        bj5VarK.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        bj5VarK.o(0.0f);
        bj5VarK.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        bj5VarK.g(9.2f);
        bj5VarK.i(-1.9f, 1.9f);
        bj5VarK.e(-0.39f, 0.39f, -0.39f, 1.01f, 0.0f, 1.4f);
        bj5VarK.i(0.0f, 0.0f);
        bj5VarK.e(0.39f, 0.39f, 1.01f, 0.39f, 1.4f, 0.0f);
        bj5VarK.i(3.59f, -3.59f);
        bj5VarK.e(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
        bj5VarK.h(11.7f, 7.7f);
        bj5VarK.d(11.31f, 7.31f, 10.69f, 7.31f, 10.3f, 7.7f);
        hi0.t(bj5VarK, 20.0f, 19.0f, -7.0f);
        bj5VarK.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        bj5VarK.o(0.0f);
        bj5VarK.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        bj5VarK.g(7.0f);
        bj5VarK.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        bj5VarK.n(5.0f);
        bj5VarK.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        bj5VarK.g(-7.0f);
        bj5VarK.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        bj5VarK.o(0.0f);
        bj5VarK.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        bj5VarK.g(7.0f);
        bj5VarK.n(19.0f);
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
        jt3 jt3Var = new jt3("Outlined.Timelapse", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarI = j33.i(16.24f, 7.75f);
        bj5VarI.e(-1.17f, -1.17f, -2.7f, -1.76f, -4.24f, -1.76f);
        bj5VarI.o(6.0f);
        bj5VarI.i(-4.24f, 4.24f);
        bj5VarI.e(2.34f, 2.34f, 6.14f, 2.34f, 8.49f, 0.0f);
        bj5VarI.e(2.34f, -2.34f, 2.34f, -6.14f, -0.01f, -8.48f);
        bj5VarI.c();
        bj5VarI.j(12.0f, 1.99f);
        bj5VarI.e(-5.52f, 0.0f, -10.0f, 4.48f, -10.0f, 10.0f);
        bj5VarI.m(4.48f, 10.0f, 10.0f, 10.0f);
        bj5VarI.m(10.0f, -4.48f, 10.0f, -10.0f);
        bj5VarI.m(-4.48f, -10.0f, -10.0f, -10.0f);
        bj5VarI.c();
        bj5VarI.j(12.0f, 19.99f);
        bj5VarI.e(-4.42f, 0.0f, -8.0f, -3.58f, -8.0f, -8.0f);
        bj5VarI.m(3.58f, -8.0f, 8.0f, -8.0f);
        bj5VarI.m(8.0f, 3.58f, 8.0f, 8.0f);
        bj5VarI.m(-3.58f, 8.0f, -8.0f, 8.0f);
        bj5VarI.c();
        jt3.a(jt3Var, bj5VarI.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        b = kt3VarB;
        return kt3VarB;
    }
}
