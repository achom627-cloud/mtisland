package defpackage;

import android.content.Context;
import android.util.Log;
import com.pryshedko.mtisland.R;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class v48 {
    public static kt3 a;

    public static final void a(final q05 q05Var, k00 k00Var, ra3 ra3Var, final int i) {
        final int i2;
        final k00 k00Var2;
        int i3;
        q05Var.getClass();
        ra3Var.c0(1613550858);
        int i4 = (ra3Var.h(q05Var) ? 4 : 2) | i | 16;
        final int i5 = 0;
        int i6 = 1;
        if (ra3Var.R(i4 & 1, (i4 & 19) != 18)) {
            ra3Var.W();
            if ((i & 1) == 0 || ra3Var.A()) {
                ju7 ju7VarA = if4.a(ra3Var);
                if (ju7VarA == null) {
                    ev2.r("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    return;
                } else {
                    i3 = i4 & (-113);
                    k00Var2 = (k00) fz8.c(m26.a(k00.class), ju7VarA, o3a.c(iz8.d(ju7VarA), ra3Var), iz8.c(ju7VarA), ra3Var);
                }
            } else {
                ra3Var.U();
                i3 = i4 & (-113);
                k00Var2 = k00Var;
            }
            ra3Var.q();
            Context context = (Context) ra3Var.j(id.b);
            Object obj = (fc4) ra3Var.j(df4.a);
            xl4.b(k00Var2.c, q05Var, ra3Var, (i3 << 3) & 112);
            Object objO = ra3Var.O();
            Object obj2 = wk1.a;
            if (objO == obj2) {
                objO = new bu5(context);
                ra3Var.k0(objO);
            }
            Object obj3 = (bu5) objO;
            boolean zF = ra3Var.f(k00Var2);
            Object objO2 = ra3Var.O();
            rp1 rp1Var = null;
            if (zF || objO2 == obj2) {
                try {
                    objO2 = new lz(new x(11, k00Var2));
                } catch (Exception e) {
                    Log.w("BarcodeAnalyzer", "ML Kit barcode scanner is unavailable", e);
                    objO2 = null;
                }
                ra3Var.k0(objO2);
            }
            lz lzVar = (lz) objO2;
            if (lzVar == null) {
                ra3Var.a0(20197056);
                boolean zH = ra3Var.h(k00Var2);
                Object objO3 = ra3Var.O();
                if (zH || objO3 == obj2) {
                    objO3 = new i7(k00Var2, rp1Var, i6);
                    ra3Var.k0(objO3);
                }
                f79.c((n93) objO3, ra3Var, mm7.a);
                ra3Var.p(false);
                m16 m16VarT = ra3Var.t();
                if (m16VarT != null) {
                    m16VarT.d = new n93(q05Var, k00Var2, i, i5) { // from class: c00
                        public final /* synthetic */ int U;
                        public final /* synthetic */ q05 V;
                        public final /* synthetic */ k00 W;

                        {
                            this.U = i5;
                        }

                        @Override // defpackage.n93
                        public final Object k(Object obj4, Object obj5) {
                            int i7 = this.U;
                            mm7 mm7Var = mm7.a;
                            k00 k00Var3 = this.W;
                            q05 q05Var2 = this.V;
                            ra3 ra3Var2 = (ra3) obj4;
                            ((Integer) obj5).getClass();
                            switch (i7) {
                                case 0:
                                    v48.a(q05Var2, k00Var3, ra3Var2, hv9.j(1));
                                    break;
                                default:
                                    v48.a(q05Var2, k00Var3, ra3Var2, hv9.j(1));
                                    break;
                            }
                            return mm7Var;
                        }
                    };
                    return;
                }
                return;
            }
            ra3Var.a0(20281624);
            ra3Var.p(false);
            boolean zH2 = ra3Var.h(lzVar);
            Object objO4 = ra3Var.O();
            if (zH2 || objO4 == obj2) {
                objO4 = new kz(lzVar, i6);
                ra3Var.k0(objO4);
            }
            f79.a(lzVar, (z83) objO4, ra3Var);
            boolean zH3 = ra3Var.h(context) | ra3Var.h(obj3) | ra3Var.h(lzVar) | ra3Var.h(obj);
            Object objO5 = ra3Var.O();
            if (zH3 || objO5 == obj2) {
                Object n7Var = new n7(context, obj, obj3, lzVar, 3);
                ra3Var.k0(n7Var);
                objO5 = n7Var;
            }
            f79.b(obj, obj3, (z83) objO5, ra3Var);
            xz2 xz2Var = nt6.c;
            sn4 sn4VarD = o70.d(ro3.V, false);
            int iHashCode = Long.hashCode(ra3Var.T);
            qk5 qk5VarL = ra3Var.l();
            lu4 lu4VarD = x29.d(ra3Var, xz2Var);
            qk1.h.getClass();
            ra3Var.e0();
            boolean z = ra3Var.S;
            x83 x83Var = u64.M0;
            if (z) {
                ra3Var.k(x83Var);
            } else {
                ra3Var.n0();
            }
            xj1 xj1Var = m7a.a0;
            t58.e(xj1Var, ra3Var, sn4VarD);
            xj1 xj1Var2 = m7a.Z;
            t58.e(xj1Var2, ra3Var, qk5VarL);
            Integer numValueOf = Integer.valueOf(iHashCode);
            xj1 xj1Var3 = m7a.b0;
            t58.e(xj1Var3, ra3Var, numValueOf);
            t58.d(ra3Var);
            xj1 xj1Var4 = m7a.Y;
            t58.e(xj1Var4, ra3Var, lu4VarD);
            boolean zH4 = ra3Var.h(obj3);
            Object objO6 = ra3Var.O();
            if (zH4 || objO6 == obj2) {
                objO6 = new x(12, obj3);
                ra3Var.k0(objO6);
            }
            ok4.b((z83) objO6, xz2Var, null, ra3Var, 48, 4);
            nr7 nr7Var = iw9.b;
            iu4 iu4Var = iu4.b;
            lu4 lu4VarC = nt6.c(iw9.f(iu4Var, nr7Var), 1.0f);
            int i7 = st6.a;
            lu4 lu4VarE = nt6.e(lu4VarC, 56.0f);
            f96 f96VarA = e96.a(i18.a, ro3.f0, ra3Var, 48);
            int iHashCode2 = Long.hashCode(ra3Var.T);
            qk5 qk5VarL2 = ra3Var.l();
            lu4 lu4VarD2 = x29.d(ra3Var, lu4VarE);
            ra3Var.e0();
            if (ra3Var.S) {
                ra3Var.k(x83Var);
            } else {
                ra3Var.n0();
            }
            t58.e(xj1Var, ra3Var, f96VarA);
            t58.e(xj1Var2, ra3Var, qk5VarL2);
            hi0.r(iHashCode2, ra3Var, xj1Var3, ra3Var);
            t58.e(xj1Var4, ra3Var, lu4VarD2);
            lu4 lu4VarM = ze9.m(iu4Var, 24.0f, 0.0f, 0.0f, 0.0f, 14);
            boolean zH5 = ra3Var.h(k00Var2);
            Object objO7 = ra3Var.O();
            if (zH5 || objO7 == obj2) {
                objO7 = new o8(7, k00Var2);
                ra3Var.k0(objO7);
            }
            kk8.a(lu4VarM, R.drawable.ic_arrow_back, (x83) objO7, ra3Var, 0);
            i2 = 1;
            ra3Var.p(true);
            ra3Var.p(true);
        } else {
            i2 = 1;
            ra3Var.U();
            k00Var2 = k00Var;
        }
        m16 m16VarT2 = ra3Var.t();
        if (m16VarT2 != null) {
            m16VarT2.d = new n93(q05Var, k00Var2, i, i2) { // from class: c00
                public final /* synthetic */ int U;
                public final /* synthetic */ q05 V;
                public final /* synthetic */ k00 W;

                {
                    this.U = i2;
                }

                @Override // defpackage.n93
                public final Object k(Object obj4, Object obj5) {
                    int i8 = this.U;
                    mm7 mm7Var = mm7.a;
                    k00 k00Var3 = this.W;
                    q05 q05Var2 = this.V;
                    ra3 ra3Var2 = (ra3) obj4;
                    ((Integer) obj5).getClass();
                    switch (i8) {
                        case 0:
                            v48.a(q05Var2, k00Var3, ra3Var2, hv9.j(1));
                            break;
                        default:
                            v48.a(q05Var2, k00Var3, ra3Var2, hv9.j(1));
                            break;
                    }
                    return mm7Var;
                }
            };
        }
    }

    public static final void b(boolean z, gp0 gp0Var, pg1 pg1Var, int i, ra3 ra3Var, int i2) {
        gp0Var.getClass();
        pg1Var.getClass();
        ra3Var.c0(359301655);
        int i3 = i2 | (ra3Var.g(z) ? 4 : 2) | (ra3Var.f(gp0Var) ? 32 : 16) | (ra3Var.f(pg1Var) ? 256 : 128) | (ra3Var.d(i) ? 2048 : 1024);
        int i4 = 0;
        if (ra3Var.R(i3 & 1, (i3 & 1171) != 1170)) {
            fg1 fg1VarM = xq7.m((Context) ra3Var.j(id.b), z);
            long j = fg1VarM.A;
            boolean zE = ((i3 & 112) == 32) | ((i3 & 896) == 256) | ra3Var.e(j) | ((i3 & 14) == 4);
            Object objO = ra3Var.O();
            lo8 lo8Var = wk1.a;
            if (zE || objO == lo8Var) {
                objO = saa.f(gp0Var, pg1Var, j, z);
                ra3Var.k0(objO);
            }
            hp0 hp0Var = (hp0) objO;
            ic1 ic1VarY = f58.y(ra3Var);
            qz6 qz6VarB = at6.b(fg1VarM.D, u2a.f(i, 0, mn1.a, 2), null, ra3Var, 0, 12);
            int i5 = st6.a;
            s86 s86VarB = t86.b(32.0f);
            lu4 lu4VarD = r48.d(ln8.e(nt6.e(ze9.l(nt6.c(iu4.b, 1.0f), 16.0f, 14.0f, 16.0f, 0.0f), 168.0f), s86VarB), ((ef1) qz6VarB.getValue()).a, s86VarB);
            Object objO2 = ra3Var.O();
            if (objO2 == lo8Var) {
                objO2 = new c60(26);
                ra3Var.k0(objO2);
            }
            b7a.a(pk6.a(lu4VarD, (z83) objO2), null, i29.c(-203641235, new d71(i4, hp0Var, ic1VarY), ra3Var), ra3Var, 3072, 6);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new fl(z, gp0Var, pg1Var, i, i2);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:59:0x015e, code lost:
    
        if (((java.lang.Number) (1 < r8.size() ? r8.get(1) : 0)).intValue() >= 35) goto L112;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void c(defpackage.n83 r22, java.lang.String... r23) {
        /*
            Method dump skipped, instruction units count: 859
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v48.c(n83, java.lang.String[]):void");
    }

    public static final String d(String str) {
        return kq5.o("\"", y27.r(str, "\"", "\"\""), "\"");
    }

    public static final kt3 e() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.Tune", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5Var = new bj5(0);
        bj5Var.j(3.0f, 17.0f);
        bj5Var.o(2.0f);
        bj5Var.g(6.0f);
        bj5Var.o(-2.0f);
        hi0.z(bj5Var, 3.0f, 17.0f, 3.0f, 5.0f);
        bj5Var.o(2.0f);
        bj5Var.g(10.0f);
        bj5Var.h(13.0f, 5.0f);
        hi0.z(bj5Var, 3.0f, 5.0f, 13.0f, 21.0f);
        bj5Var.o(-2.0f);
        bj5Var.g(8.0f);
        bj5Var.o(-2.0f);
        bj5Var.g(-8.0f);
        bj5Var.o(-2.0f);
        bj5Var.g(-2.0f);
        bj5Var.o(6.0f);
        bj5Var.g(2.0f);
        bj5Var.c();
        bj5Var.j(7.0f, 9.0f);
        bj5Var.o(2.0f);
        bj5Var.h(3.0f, 11.0f);
        bj5Var.o(2.0f);
        bj5Var.g(4.0f);
        bj5Var.o(2.0f);
        bj5Var.g(2.0f);
        hi0.A(bj5Var, 9.0f, 9.0f, 7.0f, 9.0f);
        bj5Var.j(21.0f, 13.0f);
        bj5Var.o(-2.0f);
        bj5Var.h(11.0f, 11.0f);
        bj5Var.o(2.0f);
        bj5Var.g(10.0f);
        bj5Var.c();
        bj5Var.j(15.0f, 9.0f);
        bj5Var.g(2.0f);
        bj5Var.h(17.0f, 7.0f);
        uq1.C(bj5Var, 4.0f, 21.0f, 5.0f, -4.0f);
        uq1.A(bj5Var, 17.0f, 3.0f, -2.0f, 6.0f);
        jt3.a(jt3Var, bj5Var.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }
}
