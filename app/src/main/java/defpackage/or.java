package defpackage;

import android.content.Context;
import com.pryshedko.mtisland.R;
import com.pryshedko.mtisland.utils.shizuku.ShadeBlockUserService;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class or {
    public static final s86 a = t86.b(22.0f);
    public static final s86 b = t86.b(24.0f);
    public static final float c = 8.0f;
    public static final float d = 6.0f;
    public static final float e = 4.0f;
    public static final float f = 8.0f;
    public static final long g = jaa.g(1.2f, 8589934592L);

    public static final void a(oq3 oq3Var, int i, lu4 lu4Var, ra3 ra3Var, int i2) {
        oq3Var.getClass();
        ra3Var.c0(-1934738470);
        int i3 = i2 | (ra3Var.h(oq3Var) ? 4 : 2) | (ra3Var.d(i) ? 32 : 16) | (ra3Var.f(lu4Var) ? 256 : 128);
        if (ra3Var.R(i3 & 1, (i3 & 147) != 146)) {
            boolean z = ((i3 & 14) == 4 || ra3Var.f(oq3Var)) | ((i3 & 112) == 32);
            Object objO = ra3Var.O();
            Object obj = wk1.a;
            if (z || objO == obj) {
                objO = new ye(oq3Var.b(i));
                ra3Var.k0(objO);
            }
            ye yeVar = (ye) objO;
            Object objO2 = ra3Var.O();
            if (objO2 == obj) {
                objO2 = pk4.a(0.0f);
                ra3Var.k0(objO2);
            }
            lj ljVar = (lj) objO2;
            boolean zH = ra3Var.h(ljVar);
            Object objO3 = ra3Var.O();
            if (zH || objO3 == obj) {
                objO3 = new dr(ljVar, null, 0);
                ra3Var.k0(objO3);
            }
            f79.c((n93) objO3, ra3Var, mm7.a);
            String str = oq3Var.a;
            boolean zH2 = ra3Var.h(ljVar);
            Object objO4 = ra3Var.O();
            if (zH2 || objO4 == obj) {
                objO4 = new wq(ljVar, 0);
                ra3Var.k0(objO4);
            }
            e5a.c(yeVar, str, j89.b(lu4Var, (z83) objO4), null, null, ra3Var, 0, 248);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new xq(oq3Var, i, lu4Var, i2, 0);
        }
    }

    public static final void b(qx0 qx0Var, lu4 lu4Var, ra3 ra3Var, int i) {
        lu4 lu4Var2;
        ra3 ra3Var2;
        int i2;
        r43 r43Var;
        qx0 qx0Var2 = qx0Var;
        lu4Var.getClass();
        ra3Var.c0(-1987808229);
        int i3 = (ra3Var.h(qx0Var2) ? 4 : 2) | i | (ra3Var.f(lu4Var) ? 32 : 16);
        int i4 = 0;
        if (ra3Var.R(i3 & 1, (i3 & 19) != 18)) {
            oy4 oy4VarC = a5a.c(qx0Var2.X0, ra3Var);
            int i5 = i3 & 14;
            boolean z = i5 == 4 || ra3Var.h(qx0Var2);
            Object objO = ra3Var.O();
            lo8 lo8Var = wk1.a;
            if (z || objO == lo8Var) {
                objO = new zq(qx0Var2, i4);
                ra3Var.k0(objO);
            }
            mm7 mm7Var = mm7.a;
            f79.a(mm7Var, (z83) objO, ra3Var);
            Object objO2 = ra3Var.O();
            if (objO2 == lo8Var) {
                objO2 = new r43();
                ra3Var.k0(objO2);
            }
            r43 r43Var2 = (r43) objO2;
            bx6 bx6Var = (bx6) ra3Var.j(ol1.q);
            WeakHashMap weakHashMap = cz7.w;
            Boolean bool = (Boolean) g68.f(ra3Var).c.d.getValue();
            boolean zBooleanValue = bool.booleanValue();
            Object objO3 = ra3Var.O();
            if (objO3 == lo8Var) {
                objO3 = a5a.k(Boolean.FALSE);
                ra3Var.k0(objO3);
            }
            oy4 oy4Var = (oy4) objO3;
            boolean zG = ra3Var.g(zBooleanValue) | (i5 == 4 || ra3Var.h(qx0Var2));
            Object objO4 = ra3Var.O();
            rp1 rp1Var = null;
            if (zG || objO4 == lo8Var) {
                objO4 = new er(zBooleanValue, qx0Var2, oy4Var, null);
                ra3Var.k0(objO4);
            }
            f79.c((n93) objO4, ra3Var, bool);
            boolean zF = (i5 == 4 || ra3Var.h(qx0Var2)) | ra3Var.f(bx6Var);
            Object objO5 = ra3Var.O();
            if (zF || objO5 == lo8Var) {
                r43Var = r43Var2;
                q5 q5Var = new q5(qx0Var, r43Var, bx6Var, rp1Var, 1);
                ra3Var.k0(q5Var);
                objO5 = q5Var;
            } else {
                r43Var = r43Var2;
            }
            f79.c((n93) objO5, ra3Var, mm7Var);
            if (((xc3) oy4VarC.getValue()).w == rr.X) {
                ra3Var.a0(215424120);
                long j = ((xc3) oy4VarC.getValue()).x;
                if (j == 0) {
                    j = 2;
                }
                long j2 = j;
                lu4Var2 = lu4Var;
                qx0Var2 = qx0Var;
                ra3Var2 = ra3Var;
                d(qx0Var2, lu4Var2, r43Var, j2, ra3Var2, 392 | i5 | (i3 & 112));
                i2 = 0;
                ra3Var2.p(false);
            } else {
                qx0Var2 = qx0Var;
                r43 r43Var3 = r43Var;
                lu4Var2 = lu4Var;
                ra3Var2 = ra3Var;
                i2 = 0;
                ra3Var2.a0(215538882);
                c(qx0Var2, lu4Var2, r43Var3, ra3Var2, 392 | i5 | (i3 & 112));
                ra3Var2.p(false);
            }
        } else {
            lu4Var2 = lu4Var;
            ra3Var2 = ra3Var;
            i2 = 0;
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new ar(qx0Var2, lu4Var2, i, i2);
        }
    }

    public static final void c(qx0 qx0Var, lu4 lu4Var, r43 r43Var, ra3 ra3Var, int i) {
        ra3Var.c0(956999870);
        int i2 = i | (ra3Var.h(qx0Var) ? 4 : 2) | (ra3Var.f(lu4Var) ? 32 : 16);
        if (ra3Var.R(i2 & 1, (i2 & 147) != 146)) {
            dc2 dc2Var = (dc2) ra3Var.j(ol1.h);
            Context context = (Context) ra3Var.j(id.b);
            dk5 dk5Var = (dk5) ra3Var.j(xq7.e);
            fg1 fg1VarA = sh9.a(context);
            lu4 lu4VarC = lu4Var.c(nt6.c);
            sn4 sn4VarD = o70.d(ro3.Z, false);
            int iHashCode = Long.hashCode(ra3Var.T);
            qk5 qk5VarL = ra3Var.l();
            lu4 lu4VarD = x29.d(ra3Var, lu4VarC);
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
            iu4 iu4Var = iu4.b;
            lu4 lu4VarC2 = nt6.c(iu4Var, 1.0f);
            int i3 = st6.a;
            lu4 lu4VarE = nt6.e(lu4VarC2, 48.0f);
            a30 a30Var = ro3.f0;
            f96 f96VarA = e96.a(i18.a, a30Var, ra3Var, 48);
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
            oy4 oy4VarC = a5a.c(qx0Var.Y0, ra3Var);
            int i4 = i2 & 14;
            f(qx0Var, r43Var, rv4.a(new k74(1.0f, true), null, 3), fg1VarA.F, fg1VarA.q, ef1.b(0.45f, fg1VarA.A), fg1VarA.a, t86.b(20.0f), ra3Var, i4 | 56);
            int iW = dc2Var.W(st6.m);
            boolean zD = ra3Var.d(iW);
            Object objO = ra3Var.O();
            Object obj = wk1.a;
            if (zD || objO == obj) {
                dk5Var.getClass();
                objO = dk5.a(er3.W, iW);
                ra3Var.k0(objO);
            }
            zf zfVar = (zf) objO;
            lu4 lu4VarA = rv4.a(iu4Var, u2a.e(0.85f, 400.0f, null, 4), 2);
            boolean zF = ra3Var.f(oy4VarC) | ra3Var.f(fg1VarA) | ra3Var.d(iW) | (i4 == 4 || ra3Var.h(qx0Var)) | ra3Var.h(zfVar);
            Object objO2 = ra3Var.O();
            if (zF || objO2 == obj) {
                Object d5Var = new d5(oy4VarC, fg1VarA, iW, qx0Var, zfVar);
                ra3Var.k0(d5Var);
                objO2 = d5Var;
            }
            s8a.b(lu4VarA, null, null, null, a30Var, null, false, null, (z83) objO2, ra3Var, 12779520, 350);
            ra3Var.p(true);
            ra3Var.p(true);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new e8(i, 2, qx0Var, lu4Var, r43Var);
        }
    }

    public static final void d(final qx0 qx0Var, lu4 lu4Var, r43 r43Var, long j, ra3 ra3Var, int i) {
        ra3 ra3Var2 = ra3Var;
        ra3Var2.c0(558123934);
        int i2 = i | (ra3Var2.h(qx0Var) ? 4 : 2) | (ra3Var2.f(lu4Var) ? 32 : 16) | (ra3Var2.e(j) ? 2048 : 1024);
        if (ra3Var2.R(i2 & 1, (i2 & 1171) != 1170)) {
            pg1 pg1Var = (pg1) ra3Var2.j(xq7.a);
            boolean zD = j89.d(ra3Var2);
            boolean zF = ra3Var2.f(pg1Var) | ((i2 & 7168) == 2048);
            Object objO = ra3Var2.O();
            lo8 lo8Var = wk1.a;
            if (zF || objO == lo8Var) {
                objO = pg1Var.d(Long.valueOf(j));
                ra3Var2.k0(objO);
            }
            hf1 hf1Var = (hf1) objO;
            final qz6 qz6VarB = at6.b(hf1Var.c(zD), null, "searchPrimary", ra3Var2, 384, 10);
            final qz6 qz6VarB2 = at6.b(hf1Var.d(zD), null, "searchSecondary", ra3Var, 384, 10);
            final qz6 qz6VarB3 = at6.b(hf1Var.b(zD), null, "searchOnSecondary", ra3Var, 384, 10);
            oy4 oy4VarC = a5a.c(qx0Var.Y0, ra3Var);
            final dc2 dc2Var = (dc2) ra3Var.j(ol1.h);
            final int iW = dc2Var.W(40.0f);
            ra3Var.a0(-513777150);
            float fF0 = dc2Var.F0(((ed0) ra3Var.j(xq7.c)).n);
            ra3Var.p(false);
            lu4 lu4VarK = ze9.k(lu4Var.c(nt6.c), 0.0f, fF0, 1);
            hh1 hh1VarA = gh1.a(i18.c, ro3.h0, ra3Var, 6);
            int iHashCode = Long.hashCode(ra3Var.T);
            qk5 qk5VarL = ra3Var.l();
            lu4 lu4VarD = x29.d(ra3Var, lu4VarK);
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
            iu4 iu4Var = iu4.b;
            lu4 lu4VarC = nt6.c(iu4Var, 1.0f);
            int i3 = st6.a;
            f(qx0Var, r43Var, nt6.e(lu4VarC, 48.0f), ((ef1) qz6VarB2.getValue()).a, ((ef1) qz6VarB3.getValue()).a, ef1.b(0.55f, ((ef1) qz6VarB3.getValue()).a), ((ef1) qz6VarB3.getValue()).a, b, ra3Var, 12582968 | (i2 & 14));
            final List listH0 = df1.h0(df1.x((List) oy4VarC.getValue(), 3), 2);
            final wc7 wc7VarC = caa.c(ra3Var);
            final hd7 hd7VarA = hd7.a(((hn4) ra3Var.j(jn4.a)).b.n, 0L, 0L, n63.c0, null, 0L, g, null, null, 0, 16646139);
            boolean zF2 = ra3Var.f(hd7VarA);
            Object objO2 = ra3Var.O();
            if (zF2 || objO2 == lo8Var) {
                objO2 = Integer.valueOf((int) (wc7.a(wc7VarC, "A", hd7VarA, 1, 0L, 1004).c & 4294967295L));
                ra3Var.k0(objO2);
            }
            final int iIntValue = ((Number) objO2).intValue();
            b7a.a(nt6.c(iu4Var, 1.0f), null, i29.c(1060460906, new o93() { // from class: vq
                @Override // defpackage.o93
                public final Object h(Object obj, Object obj2, Object obj3) {
                    List list;
                    boolean z;
                    hd7 hd7Var;
                    boolean z2;
                    Object objValueOf;
                    vq vqVar = this;
                    xj1 xj1Var = m7a.Y;
                    xj1 xj1Var2 = m7a.b0;
                    xj1 xj1Var3 = m7a.Z;
                    xj1 xj1Var4 = m7a.a0;
                    u70 u70Var = (u70) obj;
                    ra3 ra3Var3 = (ra3) obj2;
                    int iIntValue2 = ((Integer) obj3).intValue();
                    u70Var.getClass();
                    if ((iIntValue2 & 6) == 0) {
                        iIntValue2 |= ra3Var3.f(u70Var) ? 4 : 2;
                    }
                    boolean z3 = false;
                    if (ra3Var3.R(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                        float fD = ((u70Var.d() - 16.0f) / 3.0f) - (or.f * 2.0f);
                        dc2 dc2Var2 = dc2Var;
                        int iW2 = dc2Var2.W(fD);
                        if (iW2 < 1) {
                            iW2 = 1;
                        }
                        hh1 hh1VarA2 = gh1.a(i18.c, ro3.h0, ra3Var3, 0);
                        int iHashCode2 = Long.hashCode(ra3Var3.T);
                        qk5 qk5VarL2 = ra3Var3.l();
                        iu4 iu4Var2 = iu4.b;
                        lu4 lu4VarD2 = x29.d(ra3Var3, iu4Var2);
                        qk1.h.getClass();
                        ra3Var3.e0();
                        boolean z4 = ra3Var3.S;
                        e04 e04Var = u64.M0;
                        if (z4) {
                            ra3Var3.k(e04Var);
                        } else {
                            ra3Var3.n0();
                        }
                        t58.e(xj1Var4, ra3Var3, hh1VarA2);
                        t58.e(xj1Var3, ra3Var3, qk5VarL2);
                        t58.e(xj1Var2, ra3Var3, Integer.valueOf(iHashCode2));
                        t58.d(ra3Var3);
                        t58.e(xj1Var, ra3Var3, lu4VarD2);
                        ra3Var3.a0(-440054231);
                        int i4 = 0;
                        for (Object obj4 : listH0) {
                            int i5 = i4 + 1;
                            if (i4 < 0) {
                                qz8.q();
                                throw null;
                            }
                            List list2 = (List) obj4;
                            boolean zF3 = ra3Var3.f(list2) | ra3Var3.d(iW2);
                            hd7 hd7Var2 = hd7VarA;
                            boolean zF4 = zF3 | ra3Var3.f(hd7Var2);
                            Object objO3 = ra3Var3.O();
                            lo8 lo8Var2 = wk1.a;
                            if (zF4 || objO3 == lo8Var2) {
                                if (list2 == null || !list2.isEmpty()) {
                                    Iterator it = list2.iterator();
                                    while (true) {
                                        if (!it.hasNext()) {
                                            list = list2;
                                            z = z3;
                                            break;
                                        }
                                        oq3 oq3Var = (oq3) it.next();
                                        list = list2;
                                        if (r27.x(r27.Z(oq3Var.a).toString(), ' ')) {
                                            String str = oq3Var.a;
                                            z2 = false;
                                            hd7Var = hd7Var2;
                                            if (wc7.a(wc7VarC, str, hd7Var, 2, jn1.b(0, iW2, 0, 0, 13), 972).b.f > 1) {
                                                z = true;
                                                break;
                                            }
                                        } else {
                                            hd7Var = hd7Var2;
                                            z2 = false;
                                        }
                                        z3 = z2;
                                        list2 = list;
                                        hd7Var2 = hd7Var;
                                    }
                                } else {
                                    list = list2;
                                    z = z3;
                                }
                                objValueOf = Boolean.valueOf(z);
                                ra3Var3.k0(objValueOf);
                            } else {
                                list = list2;
                                objValueOf = objO3;
                            }
                            float fF1 = ((Boolean) objValueOf).booleanValue() ? 0.0f : dc2Var2.F0(iIntValue / 2.0f);
                            h5a.b(ra3Var3, nt6.e(iu4Var2, i4 == 0 ? 10.0f : 8.0f));
                            lu4 lu4VarM = ze9.m(nt6.e(nt6.c(iu4Var2, 1.0f), 90.0f), 0.0f, 0.0f, 0.0f, 0.0f, 7);
                            int i6 = iW2;
                            f96 f96VarA = e96.a(new ls(8.0f, true, new ev2(2)), ro3.e0, ra3Var3, 6);
                            dc2 dc2Var3 = dc2Var2;
                            float f2 = fF1;
                            int iHashCode3 = Long.hashCode(ra3Var3.T);
                            qk5 qk5VarL3 = ra3Var3.l();
                            lu4 lu4VarD3 = x29.d(ra3Var3, lu4VarM);
                            qk1.h.getClass();
                            ra3Var3.e0();
                            if (ra3Var3.S) {
                                ra3Var3.k(e04Var);
                            } else {
                                ra3Var3.n0();
                            }
                            t58.e(xj1Var4, ra3Var3, f96VarA);
                            t58.e(xj1Var3, ra3Var3, qk5VarL3);
                            t58.e(xj1Var2, ra3Var3, Integer.valueOf(iHashCode3));
                            t58.d(ra3Var3);
                            t58.e(xj1Var, ra3Var3, lu4VarD3);
                            ra3Var3.a0(-418641413);
                            int i7 = 0;
                            for (Object obj5 : list) {
                                int i8 = i7 + 1;
                                if (i7 < 0) {
                                    qz8.q();
                                    throw null;
                                }
                                oq3 oq3Var2 = (oq3) obj5;
                                boolean z5 = i4 == 0 && i7 == 0;
                                ra3Var3.Y(-610892005, oq3Var2.b);
                                qz6 qz6Var = qz6VarB2;
                                long jB = z5 ? ((ef1) qz6Var.getValue()).a : ef1.b(0.18f, ((ef1) qz6Var.getValue()).a);
                                long j2 = z5 ? ((ef1) qz6VarB3.getValue()).a : ((ef1) qz6VarB.getValue()).a;
                                iu4 iu4Var3 = iu4Var2;
                                lu4 lu4VarB = g96.b(iu4Var3, 1.0f);
                                qx0 qx0Var2 = qx0Var;
                                boolean zH = ra3Var3.h(qx0Var2) | ra3Var3.h(oq3Var2);
                                long j3 = j2;
                                Object objO4 = ra3Var3.O();
                                if (zH || objO4 == lo8Var2) {
                                    objO4 = new p3(11, qx0Var2, oq3Var2);
                                    ra3Var3.k0(objO4);
                                }
                                List list3 = list;
                                ra3 ra3Var4 = ra3Var3;
                                or.e(oq3Var2, iW, z5, jB, j3, f2, lu4VarB, (x83) objO4, ra3Var4, 8);
                                ra3Var3 = ra3Var4;
                                ra3Var3.p(false);
                                vqVar = this;
                                list = list3;
                                iu4Var2 = iu4Var3;
                                i7 = i8;
                                xj1Var = xj1Var;
                                xj1Var2 = xj1Var2;
                                dc2Var3 = dc2Var3;
                                lo8Var2 = lo8Var2;
                                e04Var = e04Var;
                            }
                            xj1 xj1Var5 = xj1Var;
                            xj1 xj1Var6 = xj1Var2;
                            dc2 dc2Var4 = dc2Var3;
                            e04 e04Var2 = e04Var;
                            iu4 iu4Var4 = iu4Var2;
                            ra3Var3.p(false);
                            ra3Var3.a0(-418612856);
                            int size = 3 - list.size();
                            for (int i9 = 0; i9 < size; i9++) {
                                h5a.b(ra3Var3, g96.b(iu4Var4, 1.0f));
                            }
                            ra3Var3.p(false);
                            ra3Var3.p(true);
                            vqVar = this;
                            z3 = false;
                            iu4Var2 = iu4Var4;
                            i4 = i5;
                            iW2 = i6;
                            xj1Var = xj1Var5;
                            xj1Var2 = xj1Var6;
                            dc2Var2 = dc2Var4;
                            e04Var = e04Var2;
                        }
                        ra3Var3.p(z3);
                        ra3Var3.p(true);
                    } else {
                        ra3Var3.U();
                    }
                    return mm7.a;
                }
            }, ra3Var), ra3Var, 3078, 6);
            ra3Var2 = ra3Var;
            ra3Var2.p(true);
        } else {
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new br(qx0Var, lu4Var, r43Var, j, i);
        }
    }

    public static final void e(oq3 oq3Var, int i, boolean z, long j, long j2, float f2, lu4 lu4Var, x83 x83Var, ra3 ra3Var, int i2) {
        ra3 ra3Var2 = ra3Var;
        String str = oq3Var.a;
        ra3Var2.c0(-1160219600);
        int i3 = i2 | (ra3Var2.h(oq3Var) ? 4 : 2) | (ra3Var2.d(i) ? 32 : 16) | (ra3Var2.g(z) ? 256 : 128) | (ra3Var2.e(j) ? 2048 : 1024) | (ra3Var2.e(j2) ? 16384 : 8192) | (ra3Var2.c(f2) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND) | (ra3Var2.f(lu4Var) ? 1048576 : 524288) | (ra3Var2.h(x83Var) ? 8388608 : 4194304);
        if (ra3Var2.R(i3 & 1, (i3 & 4793491) != 4793490)) {
            qz6 qz6VarA = wj.a(f2, u2a.f(200, 0, null, 6), "tileOffset", ra3Var2, ((i3 >> 15) & 14) | 432, 8);
            qz6 qz6VarB = wj.b(z ? 1.0f : 0.96f, u2a.e(0.7f, 1500.0f, null, 4), "tileScale", ra3Var, 3120, 20);
            qz6 qz6VarB2 = at6.b(j, u2a.f(200, 0, null, 6), "tileColor", ra3Var, ((i3 >> 9) & 14) | 432, 8);
            lu4 lu4VarC = lu4Var.c(nt6.c);
            boolean zF = ra3Var.f(qz6VarB);
            Object objO = ra3Var.O();
            lo8 lo8Var = wk1.a;
            if (zF || objO == lo8Var) {
                objO = new yq(qz6VarB, 0);
                ra3Var.k0(objO);
            }
            lu4 lu4VarB = u58.b(r48.d(ln8.e(j89.b(lu4VarC, (z83) objO), a), ((ef1) qz6VarB2.getValue()).a, ej9.a), false, null, null, x83Var, 15);
            Object objO2 = ra3Var.O();
            if (objO2 == lo8Var) {
                objO2 = new zl(7);
                ra3Var.k0(objO2);
            }
            lu4 lu4VarM = ze9.m(pk6.b(lu4VarB, false, (z83) objO2), 0.0f, c + ((ch2) qz6VarA.getValue()).U, 0.0f, d, 5);
            hh1 hh1VarA = gh1.a(i18.c, ro3.i0, ra3Var, 54);
            int iHashCode = Long.hashCode(ra3Var.T);
            qk5 qk5VarL = ra3Var.l();
            lu4 lu4VarD = x29.d(ra3Var, lu4VarM);
            qk1.h.getClass();
            ra3Var.e0();
            boolean z2 = ra3Var.S;
            e04 e04Var = u64.M0;
            if (z2) {
                ra3Var.k(e04Var);
            } else {
                ra3Var.n0();
            }
            xj1 xj1Var = m7a.a0;
            t58.e(xj1Var, ra3Var, hh1VarA);
            xj1 xj1Var2 = m7a.Z;
            t58.e(xj1Var2, ra3Var, qk5VarL);
            Integer numValueOf = Integer.valueOf(iHashCode);
            xj1 xj1Var3 = m7a.b0;
            t58.e(xj1Var3, ra3Var, numValueOf);
            t58.d(ra3Var);
            xj1 xj1Var4 = m7a.Y;
            t58.e(xj1Var4, ra3Var, lu4VarD);
            iu4 iu4Var = iu4.b;
            a(oq3Var, i, ln8.e(nt6.i(iu4Var, 40.0f), t86.a), ra3Var, 8 | (i3 & 14) | (i3 & 112));
            lu4 lu4VarC2 = hi0.c(1.0f, nt6.c(iu4Var, 1.0f), true);
            float f3 = f;
            lu4 lu4VarM2 = ze9.m(lu4VarC2, f3, e, f3, 0.0f, 8);
            sn4 sn4VarD = o70.d(ro3.W, false);
            int iHashCode2 = Long.hashCode(ra3Var.T);
            qk5 qk5VarL2 = ra3Var.l();
            lu4 lu4VarD2 = x29.d(ra3Var, lu4VarM2);
            ra3Var.e0();
            if (ra3Var.S) {
                ra3Var.k(e04Var);
            } else {
                ra3Var.n0();
            }
            t58.e(xj1Var, ra3Var, sn4VarD);
            t58.e(xj1Var2, ra3Var, qk5VarL2);
            hi0.r(iHashCode2, ra3Var, xj1Var3, ra3Var);
            t58.e(xj1Var4, ra3Var, lu4VarD2);
            boolean zF2 = ra3Var.f(str);
            Object objO3 = ra3Var.O();
            if (zF2 || objO3 == lo8Var) {
                objO3 = Boolean.valueOf(!r27.x(r27.Z(str).toString(), ' '));
                ra3Var.k0(objO3);
            }
            boolean zBooleanValue = ((Boolean) objO3).booleanValue();
            nc7.b(str, null, j2, null, 0L, z ? n63.c0 : n63.b0, null, 0L, new z87(3), 0L, 2, false, zBooleanValue ? 1 : 2, 0, hd7.a(((hn4) ra3Var.j(jn4.a)).b.n, 0L, 0L, null, null, 0L, g, null, null, 0, 16646143), ra3Var, (i3 >> 6) & 896, 384, 109498);
            ra3Var2 = ra3Var;
            ra3Var2.p(true);
            ra3Var2.p(true);
        } else {
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new vn5(oq3Var, i, z, j, j2, f2, lu4Var, x83Var, i2);
        }
    }

    public static final void f(final qx0 qx0Var, final r43 r43Var, final lu4 lu4Var, final long j, final long j2, final long j3, long j4, final s86 s86Var, ra3 ra3Var, final int i) {
        long j5;
        ra3Var.c0(-1135105189);
        int i2 = i | (ra3Var.h(qx0Var) ? 4 : 2);
        if ((i & 48) == 0) {
            i2 |= ra3Var.f(r43Var) ? 32 : 16;
        }
        int i3 = i2 | (ra3Var.f(lu4Var) ? 256 : 128) | (ra3Var.e(j) ? 2048 : 1024) | (ra3Var.e(j2) ? 16384 : 8192) | (ra3Var.e(j3) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND) | (ra3Var.e(j4) ? 1048576 : 524288);
        if ((i & 12582912) == 0) {
            i3 |= ra3Var.f(s86Var) ? 8388608 : 4194304;
        }
        int i4 = i3;
        if (ra3Var.R(i4 & 1, (4793491 & i3) != 4793490)) {
            Object obj = (bx6) ra3Var.j(ol1.q);
            oy4 oy4VarC = a5a.c(qx0Var.V0, ra3Var);
            oy4 oy4VarC2 = a5a.c(qx0Var.Y0, ra3Var);
            Object objO = ra3Var.O();
            Object obj2 = wk1.a;
            Object obj3 = objO;
            if (objO == obj2) {
                String str = (String) oy4VarC.getValue();
                int length = ((String) oy4VarC.getValue()).length();
                Object objK = a5a.k(new ac7(str, faa.a(length, length), 4));
                ra3Var.k0(objK);
                obj3 = objK;
            }
            oy4 oy4Var = (oy4) obj3;
            Object value = oy4VarC.getValue();
            boolean zF = ra3Var.f(oy4VarC);
            Object objO2 = ra3Var.O();
            boolean z = false;
            Object obj4 = objO2;
            if (zF || objO2 == obj2) {
                Object nrVar = new nr(oy4VarC, oy4Var, z ? 1 : 0, 0);
                ra3Var.k0(nrVar);
                obj4 = nrVar;
            }
            f79.c((n93) obj4, ra3Var, value);
            Object objR = y27.r(p6a.c(R.string.gesture_action_app_search, ra3Var), "\n", " ");
            boolean zF2 = ra3Var.f((String) oy4VarC.getValue()) | ra3Var.f((List) oy4VarC2.getValue()) | ra3Var.f(objR);
            Object objO3 = ra3Var.O();
            if (zF2 || objO3 == obj2) {
                String str2 = (String) oy4VarC.getValue();
                if (!r27.G(str2)) {
                    oq3 oq3Var = (oq3) df1.H((List) oy4VarC2.getValue());
                    String str3 = oq3Var != null ? oq3Var.a : null;
                    objR = "";
                    if (str3 == null) {
                        str3 = "";
                    }
                    if (y27.t(str3, str2, true) && str3.length() > str2.length()) {
                        objR = r27.y(str3, str2.length());
                    }
                }
                ra3Var.k0(objR);
                objO3 = objR;
            }
            String str4 = (String) objO3;
            lu4 lu4VarD = r48.d(x79.d(a89.d(lu4Var, r43Var)), j, s86Var);
            ac7 ac7Var = (ac7) oy4Var.getValue();
            hd7 hd7VarA = hd7.a(((hn4) ra3Var.j(jn4.a)).b.j, j2, 0L, null, null, 0L, 0L, null, null, 0, 16777214);
            j44 j44Var = new j44(0, 7, 119);
            int i5 = i4 & 14;
            boolean zF3 = (i5 == 4 || ra3Var.h(qx0Var)) | ra3Var.f(obj);
            Object objO4 = ra3Var.O();
            Object obj5 = objO4;
            if (zF3 || objO4 == obj2) {
                Object nVar = new n(9, obj, qx0Var);
                ra3Var.k0(nVar);
                obj5 = nVar;
            }
            h44 h44Var = new h44(62, (z83) obj5);
            j5 = j4;
            ex6 ex6Var = new ex6(j5);
            boolean z2 = i5 == 4 || ra3Var.h(qx0Var);
            Object objO5 = ra3Var.O();
            Object obj6 = objO5;
            if (z2 || objO5 == obj2) {
                Object nVar2 = new n(10, qx0Var, oy4Var);
                ra3Var.k0(nVar2);
                obj6 = nVar2;
            }
            e20.a(ac7Var, (z83) obj6, lu4VarD, false, hd7VarA, j44Var, h44Var, true, 0, 0, null, null, ex6Var, i29.c(-450726466, new h75(1, j3, str4, oy4VarC), ra3Var), ra3Var, 102236160, 196608, 15896);
        } else {
            j5 = j4;
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            final long j6 = j5;
            m16VarT.d = new n93() { // from class: cr
                @Override // defpackage.n93
                public final Object k(Object obj7, Object obj8) {
                    ((Integer) obj8).getClass();
                    int iJ = hv9.j(i | 1);
                    or.f(qx0Var, r43Var, lu4Var, j, j2, j3, j6, s86Var, (ra3) obj7, iJ);
                    return mm7.a;
                }
            };
        }
    }
}
