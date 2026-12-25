package defpackage;

import com.pryshedko.mtisland.R;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class n0a {
    public static kt3 a;
    public static kt3 b;

    public static final void a(lu4 lu4Var, boolean z, vd6 vd6Var, x83 x83Var, z83 z83Var, ra3 ra3Var, int i) {
        long j;
        long j2;
        long j3;
        long j4;
        long j5;
        long jB;
        String str;
        ra3 ra3Var2 = ra3Var;
        lu4Var.getClass();
        vd6Var.getClass();
        boolean z2 = vd6Var.b;
        x83Var.getClass();
        z83Var.getClass();
        ra3Var2.c0(852600066);
        int i2 = i | (ra3Var2.f(lu4Var) ? 4 : 2) | (ra3Var2.g(z) ? 32 : 16) | (ra3Var2.h(vd6Var) ? 256 : 128) | (ra3Var2.h(x83Var) ? 2048 : 1024) | (ra3Var2.h(z83Var) ? 16384 : 8192);
        if (ra3Var2.R(i2 & 1, (i2 & 9363) != 9362)) {
            if (z) {
                ra3Var2.a0(-990082101);
                j = ((hn4) ra3Var2.j(jn4.a)).a.b;
            } else {
                ra3Var2.a0(-990080778);
                j = ((hn4) ra3Var2.j(jn4.a)).a.i;
            }
            ra3Var2.p(false);
            long j6 = j;
            if (z) {
                ra3Var2.a0(-990077399);
                j2 = ((hn4) ra3Var2.j(jn4.a)).a.a;
            } else {
                ra3Var2.a0(-990076140);
                j2 = ((hn4) ra3Var2.j(jn4.a)).a.h;
            }
            ra3Var2.p(false);
            if (z) {
                ra3Var2.a0(-990072910);
                j3 = ((hn4) ra3Var2.j(jn4.a)).a.c;
            } else {
                ra3Var2.a0(-990071377);
                j3 = ((hn4) ra3Var2.j(jn4.a)).a.D;
            }
            ra3Var2.p(false);
            if (z) {
                ra3Var2.a0(-990068332);
                j4 = ((hn4) ra3Var2.j(jn4.a)).a.d;
            } else {
                ra3Var2.a0(-990066741);
                j4 = ((hn4) ra3Var2.j(jn4.a)).a.q;
            }
            ra3Var2.p(false);
            if (z) {
                ra3Var2.a0(-990063660);
                j5 = ((hn4) ra3Var2.j(jn4.a)).a.d;
            } else {
                ra3Var2.a0(-990062062);
                j5 = ((hn4) ra3Var2.j(jn4.a)).a.s;
            }
            ra3Var2.p(false);
            long j7 = j5;
            if (z2) {
                ra3Var2.a0(-990058892);
                jB = ef1.b(0.5f, ((hn4) ra3Var2.j(jn4.a)).a.A);
            } else {
                ra3Var2.a0(-990057303);
                jB = ((hn4) ra3Var2.j(jn4.a)).a.A;
            }
            ra3Var2.p(false);
            long j8 = jB;
            long j9 = j4;
            long j10 = j2;
            long j11 = j3;
            qz6 qz6VarB = wj.b(z2 ? 1.0f : 0.5f, null, null, ra3Var, 0, 30);
            qz6 qz6VarB2 = at6.b(j8, null, null, ra3Var, 0, 14);
            lu4 lu4VarC = j99.c(ln8.e(lu4Var, sq1.Y.U));
            v76 v76VarA = k76.a(0L, null, 255);
            Object objO = ra3Var.O();
            lo8 lo8Var = wk1.a;
            if (objO == lo8Var) {
                objO = hi0.e(ra3Var);
            }
            nx4 nx4Var = (nx4) objO;
            boolean z3 = (i2 & 7168) == 2048;
            Object objO2 = ra3Var.O();
            if (z3 || objO2 == lo8Var) {
                objO2 = new f55(15, x83Var);
                ra3Var.k0(objO2);
            }
            lu4 lu4VarM = ze9.m(r48.d(u58.a(lu4VarC, nx4Var, v76VarA, false, null, (x83) objO2, 28), j11, ej9.a), 16.0f, 0.0f, 0.0f, 0.0f, 14);
            f96 f96VarA = e96.a(i18.a, ro3.f0, ra3Var, 48);
            int iHashCode = Long.hashCode(ra3Var.T);
            qk5 qk5VarL = ra3Var.l();
            lu4 lu4VarD = x29.d(ra3Var, lu4VarM);
            qk1.h.getClass();
            ra3Var.e0();
            boolean z4 = ra3Var.S;
            e04 e04Var = u64.M0;
            if (z4) {
                ra3Var.k(e04Var);
            } else {
                ra3Var.n0();
            }
            xj1 xj1Var = m7a.a0;
            t58.e(xj1Var, ra3Var, f96VarA);
            xj1 xj1Var2 = m7a.Z;
            t58.e(xj1Var2, ra3Var, qk5VarL);
            Integer numValueOf = Integer.valueOf(iHashCode);
            xj1 xj1Var3 = m7a.b0;
            t58.e(xj1Var3, ra3Var, numValueOf);
            t58.d(ra3Var);
            xj1 xj1Var4 = m7a.Y;
            t58.e(xj1Var4, ra3Var, lu4VarD);
            float fFloatValue = ((Number) qz6VarB.getValue()).floatValue();
            iu4 iu4Var = iu4.b;
            lu4 lu4VarA = s1a.a(iu4Var, fFloatValue);
            float f = st6.x;
            lu4 lu4VarD2 = r48.d(nt6.k(lu4VarA, f, f), j10, sq1.Z.U);
            b30 b30Var = ro3.Z;
            sn4 sn4VarD = o70.d(b30Var, false);
            int iHashCode2 = Long.hashCode(ra3Var.T);
            qk5 qk5VarL2 = ra3Var.l();
            lu4 lu4VarD3 = x29.d(ra3Var, lu4VarD2);
            ra3Var.e0();
            if (ra3Var.S) {
                ra3Var.k(e04Var);
            } else {
                ra3Var.n0();
            }
            t58.e(xj1Var, ra3Var, sn4VarD);
            t58.e(xj1Var2, ra3Var, qk5VarL2);
            hi0.r(iHashCode2, ra3Var, xj1Var3, ra3Var);
            t58.e(xj1Var4, ra3Var, lu4VarD3);
            m0a.a(vd6Var.c, vd6Var.d, nt6.i(iu4Var, 24.0f), j6, ra3Var, 28032);
            ra3Var.p(true);
            lu4 lu4VarC2 = hi0.c(1.0f, s1a.a(nt6.p(ze9.m(iu4Var, 16.0f, 16.0f, 0.0f, 16.0f, 4), 3), ((Number) qz6VarB.getValue()).floatValue()), true);
            hh1 hh1VarA = gh1.a(i18.c, ro3.h0, ra3Var, 0);
            int iHashCode3 = Long.hashCode(ra3Var.T);
            qk5 qk5VarL3 = ra3Var.l();
            lu4 lu4VarD4 = x29.d(ra3Var, lu4VarC2);
            ra3Var.e0();
            if (ra3Var.S) {
                ra3Var.k(e04Var);
            } else {
                ra3Var.n0();
            }
            t58.e(xj1Var, ra3Var, hh1VarA);
            t58.e(xj1Var2, ra3Var, qk5VarL3);
            hi0.r(iHashCode3, ra3Var, xj1Var3, ra3Var);
            t58.e(xj1Var4, ra3Var, lu4VarD4);
            String strD = p6a.d(R.string.profile_title_resolution_px, new Object[]{Integer.valueOf(vd6Var.c), Integer.valueOf(vd6Var.d)}, ra3Var);
            int i3 = 2;
            lu4 lu4VarP = nt6.p(iu4Var, 2);
            i07 i07Var = jn4.a;
            nc7.b(strD, lu4VarP, j9, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((hn4) ra3Var.j(i07Var)).b.k, ra3Var, 48, 0, 131064);
            lu4 lu4VarP2 = nt6.p(ze9.m(iu4Var, 0.0f, 4.0f, 0.0f, 0.0f, 13), 2);
            String strC = p6a.c(vd6Var.e == qd6.U ? R.string.profile_settings_portrait : R.string.profile_settings_landscape, ra3Var);
            if (z) {
                ra3Var.a0(1008895679);
                str = " " + p6a.c(R.string.profile_settings_current, ra3Var);
                ra3Var.p(false);
            } else {
                ra3Var.a0(1211053846);
                ra3Var.p(false);
                str = "";
            }
            nc7.b(uq1.k(strC, str), lu4VarP2, j7, null, 0L, n63.a0, null, 0L, null, 0L, 0, false, 0, 0, hd7.a(((hn4) ra3Var.j(i07Var)).b.k, 0L, jaa.f(14), null, null, 0L, 0L, null, null, 0, 16777213), ra3Var, 1572864, 0, 131000);
            ra3Var.p(true);
            dt7 dt7Var = (dt7) ra3Var.j(xq7.f);
            m7a.h0.n(ln8.e(nt6.n(ze9.m(nt6.e(iu4Var, 40.0f), 16.0f, 0.0f, 0.0f, 0.0f, 14), 2.0f), t86.a(100)), 0.0f, ((ef1) qz6VarB2.getValue()).a, ra3Var, 3072);
            lu4 lu4VarB = nt6.b(iu4Var, 1.0f);
            Object objO3 = ra3Var.O();
            if (objO3 == lo8Var) {
                objO3 = hi0.e(ra3Var);
            }
            nx4 nx4Var2 = (nx4) objO3;
            int i4 = 57344 & i2;
            boolean zH = ra3Var.h(dt7Var) | (i4 == 16384) | ((i2 & 896) == 256 || ra3Var.h(vd6Var));
            Object objO4 = ra3Var.O();
            if (zH || objO4 == lo8Var) {
                objO4 = new sm5(dt7Var, z83Var, vd6Var, i3);
                ra3Var.k0(objO4);
            }
            lu4 lu4VarK = ze9.k(u58.a(lu4VarB, nx4Var2, null, false, null, (x83) objO4, 28), 16.0f, 0.0f, 2);
            sn4 sn4VarD2 = o70.d(b30Var, false);
            int iHashCode4 = Long.hashCode(ra3Var.T);
            qk5 qk5VarL4 = ra3Var.l();
            lu4 lu4VarD5 = x29.d(ra3Var, lu4VarK);
            ra3Var.e0();
            if (ra3Var.S) {
                ra3Var.k(e04Var);
            } else {
                ra3Var.n0();
            }
            t58.e(xj1Var, ra3Var, sn4VarD2);
            t58.e(xj1Var2, ra3Var, qk5VarL4);
            hi0.r(iHashCode4, ra3Var, xj1Var3, ra3Var);
            t58.e(xj1Var4, ra3Var, lu4VarD5);
            boolean z5 = vd6Var.b;
            boolean zH2 = ra3Var.h(dt7Var) | (i4 == 16384);
            Object objO5 = ra3Var.O();
            if (zH2 || objO5 == lo8Var) {
                objO5 = new gl2(z83Var, dt7Var, 5);
                ra3Var.k0(objO5);
            }
            z83 z83Var2 = (z83) objO5;
            boolean zH3 = ra3Var.h(dt7Var);
            Object objO6 = ra3Var.O();
            if (zH3 || objO6 == lo8Var) {
                objO6 = new a51(dt7Var, 14);
                ra3Var.k0(objO6);
            }
            et9.a(z5, z83Var2, x79.k(iu4Var, (x83) objO6), i29.c(-1681425091, new aw4(11, vd6Var), ra3Var), false, null, ra3Var, 3072);
            ra3Var2 = ra3Var;
            ra3Var2.p(true);
            ra3Var2.p(true);
        } else {
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new g6(lu4Var, z, vd6Var, x83Var, z83Var, i);
        }
    }

    public static final kt3 b() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.AddCircle", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarI = j33.i(12.0f, 2.0f);
        bj5VarI.d(6.48f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
        bj5VarI.m(4.48f, 10.0f, 10.0f, 10.0f);
        bj5VarI.m(10.0f, -4.48f, 10.0f, -10.0f);
        bj5VarI.l(17.52f, 2.0f, 12.0f, 2.0f);
        uq1.t(bj5VarI, 16.0f, 13.0f, -3.0f, 3.0f);
        bj5VarI.e(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
        bj5VarI.m(-1.0f, -0.45f, -1.0f, -1.0f);
        bj5VarI.o(-3.0f);
        bj5VarI.h(8.0f, 13.0f);
        bj5VarI.e(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        bj5VarI.m(0.45f, -1.0f, 1.0f, -1.0f);
        bj5VarI.g(3.0f);
        bj5VarI.h(11.0f, 8.0f);
        bj5VarI.e(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        bj5VarI.m(1.0f, 0.45f, 1.0f, 1.0f);
        bj5VarI.o(3.0f);
        bj5VarI.g(3.0f);
        bj5VarI.e(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        bj5VarI.m(-0.45f, 1.0f, -1.0f, 1.0f);
        bj5VarI.c();
        jt3.a(jt3Var, bj5VarI.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }

    public static final kt3 c() {
        kt3 kt3Var = b;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.Folder", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5Var = new bj5(0);
        bj5Var.j(9.17f, 6.0f);
        bj5Var.i(2.0f, 2.0f);
        bj5Var.f(20.0f);
        bj5Var.o(10.0f);
        bj5Var.f(4.0f);
        bj5Var.n(6.0f);
        bj5Var.g(5.17f);
        bj5Var.j(10.0f, 4.0f);
        bj5Var.f(4.0f);
        bj5Var.e(-1.1f, 0.0f, -1.99f, 0.9f, -1.99f, 2.0f);
        bj5Var.h(2.0f, 18.0f);
        bj5Var.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        bj5Var.g(16.0f);
        bj5Var.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        bj5Var.n(8.0f);
        bj5Var.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        bj5Var.g(-8.0f);
        bj5Var.i(-2.0f, -2.0f);
        bj5Var.c();
        jt3.a(jt3Var, bj5Var.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        b = kt3VarB;
        return kt3VarB;
    }
}
