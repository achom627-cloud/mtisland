package defpackage;

import android.graphics.PathMeasure;
import com.pryshedko.mtisland.utils.shizuku.ShadeBlockUserService;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class k2a {
    public static kt3 a;

    public static final void a(int i, dx2 dx2Var, int i2, boolean z, sq1 sq1Var, z83 z83Var, ra3 ra3Var, int i3) {
        ra3 ra3Var2 = ra3Var;
        ra3Var2.c0(-1712026660);
        int i4 = i3 | (ra3Var2.d(i) ? 4 : 2) | (ra3Var2.d(dx2Var.ordinal()) ? 32 : 16) | (ra3Var2.d(i2) ? 256 : 128) | (ra3Var2.g(z) ? 2048 : 1024) | (ra3Var2.d(sq1Var.ordinal()) ? 16384 : 8192) | (ra3Var2.h(z83Var) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND);
        if (ra3Var2.R(i4 & 1, (74899 & i4) != 74898)) {
            dt7 dt7Var = (dt7) ra3Var2.j(xq7.f);
            boolean zBooleanValue = ((Boolean) ra3Var2.j(xq7.g)).booleanValue();
            iu4 iu4Var = iu4.b;
            lu4 lu4VarE = ln8.e(nt6.f(ze9.m(nt6.c(iu4Var, 1.0f), 16.0f, (sq1Var == sq1.V || sq1Var == sq1.Y) ? 0.0f : 2.0f, 16.0f, 0.0f, 8), st6.n, Float.NaN), sq1Var.U);
            boolean zH = ra3Var2.h(dt7Var);
            Object objO = ra3Var2.O();
            lo8 lo8Var = wk1.a;
            if (zH || objO == lo8Var) {
                objO = new a51(dt7Var, 11);
                ra3Var2.k0(objO);
            }
            lu4 lu4VarK = x79.k(lu4VarE, (x83) objO);
            v76 v76VarA = k76.a(0L, null, 255);
            Object objO2 = ra3Var2.O();
            if (objO2 == lo8Var) {
                objO2 = hi0.e(ra3Var2);
            }
            nx4 nx4Var = (nx4) objO2;
            int i5 = i4 & 458752;
            boolean zH2 = ra3Var2.h(dt7Var) | (i5 == 131072) | ((i4 & 7168) == 2048);
            Object objO3 = ra3Var2.O();
            if (zH2 || objO3 == lo8Var) {
                objO3 = new yv2(dt7Var, z83Var, z, 3);
                ra3Var2.k0(objO3);
            }
            lu4 lu4VarA = u58.a(lu4VarK, nx4Var, v76VarA, false, null, (x83) objO3, 28);
            i07 i07Var = jn4.a;
            lu4 lu4VarL = ze9.l(r48.d(lu4VarA, ((hn4) ra3Var2.j(i07Var)).a.I, sq1Var.U), 16.0f, 16.0f, 8.0f, 16.0f);
            f96 f96VarA = e96.a(i18.a, ro3.f0, ra3Var2, 48);
            int iHashCode = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL = ra3Var2.l();
            lu4 lu4VarD = x29.d(ra3Var2, lu4VarL);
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
            s4a.b(iu4Var, dx2Var.c(zBooleanValue), dx2Var.a(zBooleanValue), i, ra3Var2, ((i4 << 9) & 7168) | 6);
            nc7.b(p6a.c(i2, ra3Var2), ze9.k(new k74(1.0f, true), 16.0f, 0.0f, 2), ((hn4) ra3Var2.j(i07Var)).a.q, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((hn4) ra3Var2.j(i07Var)).b.k, ra3Var, 0, 0, 131064);
            ra3Var2 = ra3Var;
            boolean zH3 = ra3Var2.h(dt7Var) | (i5 == 131072);
            Object objO4 = ra3Var2.O();
            if (zH3 || objO4 == lo8Var) {
                objO4 = new gl2(dt7Var, z83Var, 3);
                ra3Var2.k0(objO4);
            }
            z83 z83Var2 = (z83) objO4;
            boolean zH4 = ra3Var2.h(dt7Var);
            Object objO5 = ra3Var2.O();
            if (zH4 || objO5 == lo8Var) {
                objO5 = new a51(dt7Var, 12);
                ra3Var2.k0(objO5);
            }
            f68.a(z, z83Var2, x79.k(iu4Var, (x83) objO5), false, null, ra3Var2, (i4 >> 9) & 14, 56);
            ra3Var2.p(true);
        } else {
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new q31(i, dx2Var, i2, z, sq1Var, z83Var, i3, 2);
        }
    }

    public static final void b(int i, ra3 ra3Var, int i2) {
        ra3Var.c0(-1458028111);
        int i3 = i2 | (ra3Var.d(i) ? 4 : 2);
        if (ra3Var.R(i3 & 1, (i3 & 3) != 2)) {
            lu4 lu4VarJ = ze9.j(nt6.p(nt6.f(iu4.b, et1.d, Float.NaN), 2), et1.c + 4.0f, 10.0f);
            String strC = p6a.c(i, ra3Var);
            i07 i07Var = jn4.a;
            nc7.b(strC, lu4VarJ, ((hn4) ra3Var.j(i07Var)).a.q, null, 0L, null, null, 0L, new z87(5), 0L, 2, false, 2, 0, ((hn4) ra3Var.j(i07Var)).b.f, ra3Var, 0, 24960, 109560);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new z61(i, i2, 7);
        }
    }

    public static final void c(boolean z, x83 x83Var, p93 p93Var, ra3 ra3Var, int i) {
        ra3 ra3Var2;
        x83Var.getClass();
        p93Var.getClass();
        ra3Var.c0(370796181);
        int i2 = (ra3Var.g(z) ? 4 : 2) | i | (ra3Var.h(p93Var) ? 256 : 128);
        if (ra3Var.R(i2 & 1, (i2 & 147) != 146)) {
            Object objO = ra3Var.O();
            if (objO == wk1.a) {
                objO = new xs1(14, x83Var);
                ra3Var.k0(objO);
            }
            ra3Var2 = ra3Var;
            gb9.a((x83) objO, 0.0f, false, i29.c(-1570726998, new eh3(z, x83Var, p93Var), ra3Var), ra3Var2, 3072, 6);
        } else {
            ra3Var2 = ra3Var;
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new eh3(z, x83Var, p93Var, i);
        }
    }

    public static final ag d() {
        return new ag(new PathMeasure());
    }

    public static final void e(List list, Set set, x83 x83Var, z83 z83Var, ra3 ra3Var, int i) {
        ra3 ra3Var2;
        list.getClass();
        x83Var.getClass();
        z83Var.getClass();
        ra3Var.c0(1013526599);
        int i2 = (ra3Var.f(list) ? 4 : 2) | i | (ra3Var.f(set) ? 32 : 16) | (ra3Var.h(z83Var) ? 2048 : 1024);
        if (ra3Var.R(i2 & 1, (i2 & 1171) != 1170)) {
            Object objO = ra3Var.O();
            if (objO == wk1.a) {
                objO = new xs1(15, x83Var);
                ra3Var.k0(objO);
            }
            ra3Var2 = ra3Var;
            gb9.a((x83) objO, 0.0f, false, i29.c(-1249141934, new e8(23, list, set, z83Var), ra3Var), ra3Var2, 3072, 6);
        } else {
            ra3Var2 = ra3Var;
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new vq3(list, set, x83Var, z83Var, i, 12);
        }
    }

    public static final kt3 f() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.SettingsInputComponent", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarI = j33.i(5.0f, 2.0f);
        bj5VarI.e(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        bj5VarI.l(3.0f, 1.45f, 3.0f, 2.0f);
        bj5VarI.o(4.0f);
        bj5VarI.f(2.0f);
        bj5VarI.d(1.45f, 6.0f, 1.0f, 6.45f, 1.0f, 7.0f);
        bj5VarI.o(5.0f);
        bj5VarI.g(6.0f);
        bj5VarI.n(7.0f);
        bj5VarI.e(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        bj5VarI.f(5.0f);
        bj5VarI.n(2.0f);
        bj5VarI.c();
        bj5VarI.j(9.0f, 16.0f);
        bj5VarI.e(0.0f, 1.3f, 0.84f, 2.4f, 2.0f, 2.82f);
        bj5VarI.n(22.0f);
        bj5VarI.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        bj5VarI.g(0.0f);
        bj5VarI.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        bj5VarI.o(-3.18f);
        bj5VarI.e(1.16f, -0.41f, 2.0f, -1.51f, 2.0f, -2.82f);
        bj5VarI.o(-2.0f);
        bj5VarI.f(9.0f);
        bj5VarI.n(16.0f);
        bj5VarI.c();
        bj5VarI.j(1.0f, 16.0f);
        bj5VarI.e(0.0f, 1.3f, 0.84f, 2.4f, 2.0f, 2.82f);
        bj5VarI.n(22.0f);
        bj5VarI.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        bj5VarI.g(0.0f);
        bj5VarI.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        bj5VarI.o(-3.18f);
        bj5VarI.d(6.16f, 18.4f, 7.0f, 17.3f, 7.0f, 16.0f);
        bj5VarI.o(-2.0f);
        bj5VarI.f(1.0f);
        bj5VarI.n(16.0f);
        bj5VarI.c();
        bj5VarI.j(21.0f, 6.0f);
        bj5VarI.n(2.0f);
        bj5VarI.e(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        bj5VarI.m(-1.0f, 0.45f, -1.0f, 1.0f);
        bj5VarI.o(4.0f);
        bj5VarI.g(-1.0f);
        bj5VarI.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        bj5VarI.o(5.0f);
        bj5VarI.g(6.0f);
        bj5VarI.n(7.0f);
        bj5VarI.e(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        bj5VarI.f(21.0f);
        bj5VarI.c();
        bj5VarI.j(13.0f, 2.0f);
        bj5VarI.e(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        bj5VarI.m(-1.0f, 0.45f, -1.0f, 1.0f);
        bj5VarI.o(4.0f);
        bj5VarI.g(-1.0f);
        bj5VarI.d(9.45f, 6.0f, 9.0f, 6.45f, 9.0f, 7.0f);
        bj5VarI.o(5.0f);
        bj5VarI.g(6.0f);
        bj5VarI.n(7.0f);
        bj5VarI.e(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        kq5.v(bj5VarI, -1.0f, 2.0f, 17.0f, 16.0f);
        bj5VarI.e(0.0f, 1.3f, 0.84f, 2.4f, 2.0f, 2.82f);
        bj5VarI.n(22.0f);
        bj5VarI.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        bj5VarI.g(0.0f);
        bj5VarI.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        bj5VarI.o(-3.18f);
        bj5VarI.e(1.16f, -0.41f, 2.0f, -1.51f, 2.0f, -2.82f);
        bj5VarI.o(-2.0f);
        bj5VarI.g(-6.0f);
        bj5VarI.n(16.0f);
        bj5VarI.c();
        jt3.a(jt3Var, bj5VarI.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }
}
