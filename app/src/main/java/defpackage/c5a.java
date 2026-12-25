package defpackage;

import com.pryshedko.mtisland.R;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class c5a {
    public static kt3 a;
    public static kt3 b;

    public static final void a(lu4 lu4Var, k21 k21Var, x83 x83Var, z83 z83Var, z83 z83Var2, ra3 ra3Var, int i) {
        boolean z;
        long j;
        long j2;
        String str;
        String str2;
        ra3 ra3Var2 = ra3Var;
        ra3Var2.c0(1839343421);
        int i2 = i | (ra3Var2.h(k21Var) ? 32 : 16) | (ra3Var2.h(x83Var) ? 256 : 128) | (ra3Var2.h(z83Var) ? 2048 : 1024) | (ra3Var2.h(z83Var2) ? 16384 : 8192);
        if (ra3Var2.R(i2 & 1, (i2 & 9363) != 9362)) {
            lu4 lu4VarP = nt6.p(nt6.c(lu4Var, 1.0f), 3);
            hh1 hh1VarA = gh1.a(i18.c, ro3.h0, ra3Var2, 0);
            int iHashCode = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL = ra3Var2.l();
            lu4 lu4VarD = x29.d(ra3Var2, lu4VarP);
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
            t58.e(xj1Var, ra3Var2, hh1VarA);
            xj1 xj1Var2 = m7a.Z;
            t58.e(xj1Var2, ra3Var2, qk5VarL);
            Integer numValueOf = Integer.valueOf(iHashCode);
            xj1 xj1Var3 = m7a.b0;
            t58.e(xj1Var3, ra3Var2, numValueOf);
            t58.d(ra3Var2);
            xj1 xj1Var4 = m7a.Y;
            t58.e(xj1Var4, ra3Var2, lu4VarD);
            j26 j26Var = new j26();
            Object objO = ra3Var2.O();
            String str3 = "";
            lo8 lo8Var = wk1.a;
            if (objO == lo8Var) {
                if (k21Var == null || (str2 = k21Var.G) == null) {
                    str2 = "";
                }
                objO = a5a.k(str2);
                ra3Var2.k0(objO);
            }
            j26Var.U = (oy4) objO;
            j26 j26Var2 = new j26();
            Object objO2 = ra3Var2.O();
            if (objO2 == lo8Var) {
                if (k21Var != null && (str = k21Var.H) != null) {
                    str3 = str;
                }
                objO2 = a5a.k(str3);
                ra3Var2.k0(objO2);
            }
            j26Var2.U = (oy4) objO2;
            f79.c(new tz(k21Var, j26Var, z83Var, j26Var2, z83Var2, (rp1) null), ra3Var2, k21Var != null ? Long.valueOf(k21Var.a) : null);
            f79.d(k21Var != null ? k21Var.G : null, k21Var != null ? k21Var.H : null, new cs(j26Var, k21Var, j26Var2, null, 1), ra3Var2);
            iu4 iu4Var = iu4.b;
            lu4 lu4VarM = ze9.m(iu4Var, 0.0f, 22.0f, 0.0f, 0.0f, 13);
            a30 a30Var = ro3.e0;
            is isVar = i18.a;
            f96 f96VarA = e96.a(isVar, a30Var, ra3Var2, 0);
            int iHashCode2 = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL2 = ra3Var2.l();
            lu4 lu4VarD2 = x29.d(ra3Var2, lu4VarM);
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
            lu4 lu4VarM2 = ze9.m(nt6.p(g96.b(iu4Var, 1.0f), 3), 24.0f, 0.0f, 0.0f, 0.0f, 14);
            a30 a30Var2 = ro3.f0;
            nc7.b(p6a.c(R.string.add_barcode_content, ra3Var2), nt6.p(lu4VarM2, 2), p58.f(ra3Var2).a, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, p58.g(ra3Var2).h, ra3Var, 0, 0, 131064);
            ra3Var.p(true);
            Object objO3 = ra3Var.O();
            if (objO3 == lo8Var) {
                objO3 = t86.b(st6.d);
                ra3Var.k0(objO3);
            }
            s86 s86Var = (s86) objO3;
            long j3 = ef1.i;
            ma7 ma7VarN = cn2.n(p58.f(ra3Var).q, p58.f(ra3Var).q, j3, j3, j3, j3, j3, ra3Var, 2147469260);
            lu4 lu4VarM3 = ze9.m(iu4Var, 0.0f, 14.0f, 0.0f, 0.0f, 13);
            f96 f96VarA2 = e96.a(isVar, a30Var2, ra3Var, 48);
            int iHashCode3 = Long.hashCode(ra3Var.T);
            qk5 qk5VarL3 = ra3Var.l();
            lu4 lu4VarD3 = x29.d(ra3Var, lu4VarM3);
            ra3Var.e0();
            if (ra3Var.S) {
                ra3Var.k(e04Var);
            } else {
                ra3Var.n0();
            }
            t58.e(xj1Var, ra3Var, f96VarA2);
            t58.e(xj1Var2, ra3Var, qk5VarL3);
            hi0.r(iHashCode3, ra3Var, xj1Var3, ra3Var);
            t58.e(xj1Var4, ra3Var, lu4VarD3);
            lu4 lu4VarM4 = ze9.m(g96.b(iu4Var, 1.0f), 16.0f, 0.0f, 16.0f, 0.0f, 10);
            float f = st6.B;
            lu4 lu4VarD4 = r48.d(nt6.e(lu4VarM4, f), p58.f(ra3Var).D, s86Var);
            f96 f96VarA3 = e96.a(isVar, a30Var2, ra3Var, 48);
            int iHashCode4 = Long.hashCode(ra3Var.T);
            qk5 qk5VarL4 = ra3Var.l();
            lu4 lu4VarD5 = x29.d(ra3Var, lu4VarD4);
            ra3Var.e0();
            if (ra3Var.S) {
                ra3Var.k(e04Var);
            } else {
                ra3Var.n0();
            }
            t58.e(xj1Var, ra3Var, f96VarA3);
            t58.e(xj1Var2, ra3Var, qk5VarL4);
            hi0.r(iHashCode4, ra3Var, xj1Var3, ra3Var);
            t58.e(xj1Var4, ra3Var, lu4VarD5);
            n9a.b((String) ((oy4) j26Var.U).getValue(), new hc(1, j26Var), x79.d(g96.b(ze9.k(iu4Var, 0.0f, 0.0f, 2), 1.0f)), false, hd7.a(p58.g(ra3Var).k, p58.f(ra3Var).q, 0L, null, null, 0L, 0L, null, null, 0, 16777214), kq7.b, null, null, null, null, true, 0, 0, null, ma7VarN, ra3Var, 12582912, 12582912, 4063064);
            kt3 kt3VarE = no8.e(R.drawable.ic_barcode, ra3Var, 6);
            lu4 lu4VarK = ze9.k(iu4Var, 16.0f, 0.0f, 2);
            CharSequence charSequence = (CharSequence) ((oy4) j26Var.U).getValue();
            if (charSequence == null || charSequence.length() == 0) {
                z = false;
                ra3Var.a0(510088505);
                j = p58.f(ra3Var).A;
                ra3Var.p(false);
            } else {
                ra3Var.a0(510090395);
                j = p58.f(ra3Var).q;
                z = false;
                ra3Var.p(false);
            }
            uq3.a(kt3VarE, null, lu4VarK, j, ra3Var, 48, 0);
            ra3Var.p(true);
            lu4 lu4VarM5 = ze9.m(iu4Var, 0.0f, 0.0f, 16.0f, 0.0f, 11);
            boolean z3 = (i2 & 896) == 256 ? true : z;
            Object objO4 = ra3Var.O();
            if (z3 || objO4 == lo8Var) {
                objO4 = new s1(7, x83Var);
                ra3Var.k0(objO4);
            }
            s2a.a(lu4VarM5, R.drawable.ic_camera, R.string.accessibility_open_scanner, (x83) objO4, ra3Var, 0);
            ra3Var.p(true);
            lu4 lu4VarD6 = r48.d(nt6.e(ze9.m(nt6.c(iu4Var, 1.0f), 16.0f, 14.0f, 16.0f, 0.0f, 8), f), p58.f(ra3Var).D, s86Var);
            f96 f96VarA4 = e96.a(isVar, a30Var2, ra3Var, 48);
            int iHashCode5 = Long.hashCode(ra3Var.T);
            qk5 qk5VarL5 = ra3Var.l();
            lu4 lu4VarD7 = x29.d(ra3Var, lu4VarD6);
            ra3Var.e0();
            if (ra3Var.S) {
                ra3Var.k(e04Var);
            } else {
                ra3Var.n0();
            }
            t58.e(xj1Var, ra3Var, f96VarA4);
            t58.e(xj1Var2, ra3Var, qk5VarL5);
            hi0.r(iHashCode5, ra3Var, xj1Var3, ra3Var);
            t58.e(xj1Var4, ra3Var, lu4VarD7);
            n9a.b((String) ((oy4) j26Var2.U).getValue(), new hc(2, j26Var2), x79.d(ze9.k(iu4Var, 0.0f, 0.0f, 2)), false, hd7.a(p58.g(ra3Var).k, p58.f(ra3Var).q, 0L, null, null, 0L, 0L, null, null, 0, 16777214), kq7.c, null, null, null, null, true, 0, 0, null, ma7VarN, ra3Var, 12583296, 12582912, 4063064);
            ra3Var2 = ra3Var;
            h5a.b(ra3Var2, g96.b(iu4Var, 1.0f));
            kt3 kt3VarE2 = no8.e(R.drawable.ic_label, ra3Var2, 6);
            lu4 lu4VarK2 = ze9.k(iu4Var, 16.0f, 0.0f, 2);
            CharSequence charSequence2 = (CharSequence) ((oy4) j26Var2.U).getValue();
            if (charSequence2 == null || charSequence2.length() == 0) {
                ra3Var2.a0(-386348362);
                j2 = p58.f(ra3Var2).A;
                ra3Var2.p(false);
            } else {
                ra3Var2.a0(-386346600);
                j2 = p58.f(ra3Var2).q;
                ra3Var2.p(false);
            }
            uq3.a(kt3VarE2, null, lu4VarK2, j2, ra3Var2, 48, 0);
            ra3Var2.p(true);
            ra3Var2.p(true);
        } else {
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new c7(lu4Var, k21Var, x83Var, z83Var, z83Var2, i);
        }
    }

    public static final kt3 b() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.Image", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5Var = new bj5(0);
        bj5Var.j(19.0f, 5.0f);
        bj5Var.o(14.0f);
        bj5Var.h(5.0f, 19.0f);
        bj5Var.h(5.0f, 5.0f);
        bj5Var.g(14.0f);
        bj5Var.k(0.0f, -2.0f);
        bj5Var.h(5.0f, 3.0f);
        bj5Var.e(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        bj5Var.o(14.0f);
        bj5Var.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        bj5Var.g(14.0f);
        bj5Var.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        bj5Var.h(21.0f, 5.0f);
        bj5Var.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        kq5.C(bj5Var, 14.14f, 11.86f, -3.0f, 3.87f);
        bj5Var.h(9.0f, 13.14f);
        bj5Var.h(6.0f, 17.0f);
        bj5Var.g(12.0f);
        bj5Var.i(-3.86f, -5.14f);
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
        jt3 jt3Var = new jt3("Outlined.SnippetFolder", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5Var = new bj5(0);
        bj5Var.j(20.0f, 6.0f);
        bj5Var.g(-8.0f);
        bj5Var.i(-2.0f, -2.0f);
        bj5Var.f(4.0f);
        bj5Var.d(2.9f, 4.0f, 2.01f, 4.9f, 2.01f, 6.0f);
        bj5Var.h(2.0f, 18.0f);
        bj5Var.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        bj5Var.g(16.0f);
        bj5Var.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        bj5Var.n(8.0f);
        bj5Var.d(22.0f, 6.9f, 21.1f, 6.0f, 20.0f, 6.0f);
        hi0.y(bj5Var, 20.0f, 18.0f, 4.0f, 18.0f);
        bj5Var.n(6.0f);
        bj5Var.g(5.17f);
        bj5Var.i(2.0f, 2.0f);
        bj5Var.f(20.0f);
        bj5Var.n(18.0f);
        bj5Var.c();
        bj5Var.j(17.5f, 12.12f);
        bj5Var.o(3.38f);
        bj5Var.i(-3.0f, 0.0f);
        bj5Var.o(-5.0f);
        bj5Var.g(1.38f);
        bj5Var.h(17.5f, 12.12f);
        bj5Var.c();
        bj5Var.j(13.0f, 9.0f);
        bj5Var.o(8.0f);
        bj5Var.i(6.0f, 0.0f);
        bj5Var.o(-5.5f);
        bj5Var.h(16.5f, 9.0f);
        bj5Var.f(13.0f);
        bj5Var.c();
        jt3.a(jt3Var, bj5Var.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        b = kt3VarB;
        return kt3VarB;
    }
}
