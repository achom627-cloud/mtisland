package defpackage;

import android.content.res.Resources;
import com.pryshedko.mtisland.R;
import com.pryshedko.mtisland.utils.shizuku.ShadeBlockUserService;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class n39 {
    public static final ij1 a = new ij1(-1927605125, false, new lj1(27));
    public static kt3 b;

    public static final void a(lu4 lu4Var, boolean z, k21 k21Var, l25 l25Var, ra3 ra3Var, int i) {
        int i2;
        Long l;
        Long l2;
        lu4Var.getClass();
        k21Var.getClass();
        long j = k21Var.V;
        long j2 = k21Var.U;
        ra3Var.c0(-982352524);
        if ((i & 6) == 0) {
            i2 = (ra3Var.f(lu4Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ra3Var.g(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= (i & 512) == 0 ? ra3Var.f(k21Var) : ra3Var.h(k21Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= (i & 4096) == 0 ? ra3Var.f(l25Var) : ra3Var.h(l25Var) ? 2048 : 1024;
        }
        if (ra3Var.R(i2 & 1, (i2 & 1171) != 1170)) {
            pg1 pg1Var = (pg1) ra3Var.j(xq7.a);
            int i3 = i2 & 112;
            boolean zE = (i3 == 32) | ra3Var.e(j2);
            Object objO = ra3Var.O();
            lo8 lo8Var = wk1.a;
            if (zE || objO == lo8Var) {
                objO = j33.b(pg1Var.f(Long.valueOf(j2)).b(z), ra3Var);
            }
            long j3 = ((ef1) objO).a;
            boolean zE2 = (i3 == 32) | ra3Var.e(j);
            Object objO2 = ra3Var.O();
            if (zE2 || objO2 == lo8Var) {
                objO2 = j33.b(pg1Var.f(Long.valueOf(j)).b(z), ra3Var);
            }
            long j4 = ((ef1) objO2).a;
            boolean z2 = (i2 & 7168) == 2048 || ((i2 & 4096) != 0 && ra3Var.f(l25Var));
            Object objO3 = ra3Var.O();
            if (z2 || objO3 == lo8Var) {
                objO3 = Long.valueOf(Math.max(125000L, Math.max((l25Var == null || (l2 = (Long) df1.R(l25Var.c)) == null) ? 0L : l2.longValue(), (l25Var == null || (l = (Long) df1.R(l25Var.d)) == null) ? 0L : l.longValue())));
                ra3Var.k0(objO3);
            }
            long jLongValue = ((Number) objO3).longValue();
            sn4 sn4VarD = o70.d(ro3.Z, false);
            int iHashCode = Long.hashCode(ra3Var.T);
            qk5 qk5VarL = ra3Var.l();
            lu4 lu4VarD = x29.d(ra3Var, lu4Var);
            qk1.h.getClass();
            ra3Var.e0();
            boolean z3 = ra3Var.S;
            e04 e04Var = u64.M0;
            if (z3) {
                ra3Var.k(e04Var);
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
            lu4 lu4VarC = nt6.c(iu4Var, 1.0f);
            int i4 = st6.a;
            lu4 lu4VarE = nt6.e(lu4VarC, 48.0f);
            int i5 = i2;
            f96 f96VarA = e96.a(new ls(4.0f, true, new ev2(2)), ro3.e0, ra3Var, 6);
            int iHashCode2 = Long.hashCode(ra3Var.T);
            qk5 qk5VarL2 = ra3Var.l();
            lu4 lu4VarD2 = x29.d(ra3Var, lu4VarE);
            ra3Var.e0();
            if (ra3Var.S) {
                ra3Var.k(e04Var);
            } else {
                ra3Var.n0();
            }
            t58.e(xj1Var, ra3Var, f96VarA);
            t58.e(xj1Var2, ra3Var, qk5VarL2);
            hi0.r(iHashCode2, ra3Var, xj1Var3, ra3Var);
            t58.e(xj1Var4, ra3Var, lu4VarD2);
            long j5 = l25Var != null ? l25Var.a : 0L;
            List list = l25Var != null ? l25Var.c : null;
            kr2 kr2Var = kr2.U;
            List list2 = list == null ? kr2Var : list;
            s86 s86VarI = i(true, ra3Var);
            lu4 lu4VarB = g96.b(iu4Var, 1.0f);
            g77 g77Var = k21.h1;
            int i6 = 2097200 | ((i5 << 12) & 3670016);
            c(R.string.net_speed_download, 0.0f, j5, list2, jLongValue, j3, k21Var, s86VarI, lu4VarB, ra3Var, i6);
            long j6 = l25Var != null ? l25Var.b : 0L;
            List list3 = l25Var != null ? l25Var.d : null;
            c(R.string.net_speed_upload, 180.0f, j6, list3 == null ? kr2Var : list3, jLongValue, j4, k21Var, i(false, ra3Var), g96.b(iu4Var, 1.0f), ra3Var, i6);
            ra3Var.p(true);
            ra3Var.p(true);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new xz(lu4Var, z, k21Var, l25Var, i);
        }
    }

    public static final void b(k21 k21Var, lu4 lu4Var, ra3 ra3Var, int i) {
        k21 k21Var2;
        ra3 ra3Var2;
        k21Var.getClass();
        lu4Var.getClass();
        ra3Var.c0(1301456331);
        int i2 = (ra3Var.h(k21Var) ? 4 : 2) | i | (ra3Var.f(lu4Var) ? 32 : 16);
        int i3 = 1;
        if (ra3Var.R(i2 & 1, (i2 & 19) != 18)) {
            oy4 oy4VarC = a5a.c(((qx0) ra3Var.j(xq7.b)).i0, ra3Var);
            lu4 lu4VarK = ze9.k(lu4Var, ((ed0) ra3Var.j(xq7.c)).s, 0.0f, 2);
            boolean zD = j89.d(ra3Var);
            l25 l25Var = (l25) oy4VarC.getValue();
            g77 g77Var = k21.h1;
            k21Var2 = k21Var;
            ra3Var2 = ra3Var;
            a(lu4VarK, zD, k21Var2, l25Var, ra3Var2, 512 | ((i2 << 6) & 896));
        } else {
            k21Var2 = k21Var;
            ra3Var2 = ra3Var;
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new t91(k21Var2, lu4Var, i, i3);
        }
    }

    public static final void c(final int i, final float f, final long j, final List list, final long j2, final long j3, final k21 k21Var, final s86 s86Var, final lu4 lu4Var, ra3 ra3Var, final int i2) {
        int i3;
        final long j4;
        ra3 ra3Var2;
        Object obj;
        int i4;
        ra3Var.c0(13667928);
        if ((i2 & 6) == 0) {
            i3 = (ra3Var.d(i) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= ra3Var.c(f) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= ra3Var.e(j) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= (i2 & 4096) == 0 ? ra3Var.f(list) : ra3Var.h(list) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= ra3Var.e(j2) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            j4 = j3;
            i3 |= ra3Var.e(j4) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND;
        } else {
            j4 = j3;
        }
        if ((i2 & 1572864) == 0) {
            i3 |= (i2 & 2097152) == 0 ? ra3Var.f(k21Var) : ra3Var.h(k21Var) ? 1048576 : 524288;
        }
        if ((i2 & 12582912) == 0) {
            i3 |= ra3Var.f(s86Var) ? 8388608 : 4194304;
        }
        if ((i2 & 100663296) == 0) {
            i3 |= ra3Var.f(lu4Var) ? 67108864 : 33554432;
        }
        if (ra3Var.R(i3 & 1, (i3 & 38347923) != 38347922)) {
            Resources resources = (Resources) ra3Var.j(id.c);
            x25 x25Var = k21Var.g1;
            int i5 = k21Var.j0;
            w25 w25VarJ = q39.j(j, x25Var, true);
            final boolean z = ra3Var.j(ol1.n) == d64.V;
            lu4 lu4VarD = r48.d(ln8.e(nt6.b(lu4Var, 1.0f), s86Var), ef1.b(0.14f, j4), ej9.a);
            boolean zG = ((i3 & 7168) == 2048 || ((i3 & 4096) != 0 && ra3Var.h(list))) | ((57344 & i3) == 16384) | ((458752 & i3) == 131072) | ra3Var.g(z);
            Object objO = ra3Var.O();
            if (zG || objO == wk1.a) {
                i4 = 2;
                obj = new z83() { // from class: m25
                    @Override // defpackage.z83
                    public final Object n(Object obj2) {
                        boolean z2;
                        char c;
                        long j5;
                        lj2 lj2Var = (lj2) obj2;
                        lj2Var.getClass();
                        List list2 = list;
                        if (list2.size() >= 2) {
                            long j6 = j2;
                            if (j6 > 0) {
                                char c2 = ' ';
                                float fIntBitsToFloat = Float.intBitsToFloat((int) (lj2Var.d() >> 32)) / 39.0f;
                                int size = 40 - list2.size();
                                long j7 = 4294967295L;
                                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (lj2Var.d() & 4294967295L)) * 0.6f;
                                zf zfVarA = bg.a();
                                Iterator it = qz8.h(list2).iterator();
                                while (true) {
                                    boolean z3 = ((nx3) it).X;
                                    z2 = z;
                                    if (!z3) {
                                        break;
                                    }
                                    int iNextInt = ((m91) it).nextInt();
                                    long jE = n39.e(size, fIntBitsToFloat, lj2Var, fIntBitsToFloat2, list2, j6, z2, iNextInt);
                                    if (iNextInt == 0) {
                                        c = c2;
                                        j5 = j7;
                                        zfVarA.i(Float.intBitsToFloat((int) (jE >> c2)), Float.intBitsToFloat((int) (jE & j5)));
                                    } else {
                                        c = c2;
                                        j5 = j7;
                                        zfVarA.h(Float.intBitsToFloat((int) (jE >> c)), Float.intBitsToFloat((int) (jE & j5)));
                                    }
                                    c2 = c;
                                    j7 = j5;
                                }
                                char c3 = c2;
                                long j8 = j7;
                                zf zfVarA2 = bg.a();
                                zf.a(zfVarA2, zfVarA);
                                zfVarA2.h(Float.intBitsToFloat((int) (n39.e(size, fIntBitsToFloat, lj2Var, fIntBitsToFloat2, list2, j6, z2, list2.size() - 1) >> c3)), Float.intBitsToFloat((int) (lj2Var.d() & j8)));
                                zfVarA2.h(Float.intBitsToFloat((int) (n39.e(size, fIntBitsToFloat, lj2Var, fIntBitsToFloat2, list2, j6, z2, 0) >> c3)), Float.intBitsToFloat((int) (lj2Var.d() & j8)));
                                zfVarA2.e();
                                long j9 = j4;
                                lj2.G0(lj2Var, zfVarA2, ef1.b(0.22f, j9), 0.0f, null, 60);
                                lj2.G0(lj2Var, zfVarA, ef1.b(0.55f, j9), 0.0f, new a37(lj2Var.C(1.5f), 0.0f, 0, 0, 30), 52);
                            }
                        }
                        return mm7.a;
                    }
                };
                ra3Var.k0(obj);
            } else {
                obj = objO;
                i4 = 2;
            }
            lu4 lu4VarK = ze9.k(d79.b(lu4VarD, (z83) obj), 12.0f, 0.0f, i4);
            sn4 sn4VarD = o70.d(ro3.Y, false);
            int iHashCode = Long.hashCode(ra3Var.T);
            qk5 qk5VarL = ra3Var.l();
            lu4 lu4VarD2 = x29.d(ra3Var, lu4VarK);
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
            t58.e(xj1Var, ra3Var, sn4VarD);
            xj1 xj1Var2 = m7a.Z;
            t58.e(xj1Var2, ra3Var, qk5VarL);
            Integer numValueOf = Integer.valueOf(iHashCode);
            xj1 xj1Var3 = m7a.b0;
            t58.e(xj1Var3, ra3Var, numValueOf);
            t58.d(ra3Var);
            xj1 xj1Var4 = m7a.Y;
            t58.e(xj1Var4, ra3Var, lu4VarD2);
            f96 f96VarA = e96.a(i18.a, ro3.f0, ra3Var, 48);
            int iHashCode2 = Long.hashCode(ra3Var.T);
            qk5 qk5VarL2 = ra3Var.l();
            iu4 iu4Var = iu4.b;
            lu4 lu4VarD3 = x29.d(ra3Var, iu4Var);
            ra3Var.e0();
            if (ra3Var.S) {
                ra3Var.k(e04Var);
            } else {
                ra3Var.n0();
            }
            t58.e(xj1Var, ra3Var, f96VarA);
            t58.e(xj1Var2, ra3Var, qk5VarL2);
            hi0.r(iHashCode2, ra3Var, xj1Var3, ra3Var);
            t58.e(xj1Var4, ra3Var, lu4VarD3);
            uq3.a(no8.e(R.drawable.ic_net_arrow_down, ra3Var, 6), p6a.c(i, ra3Var), ny9.d(nt6.i(iu4Var, 20.0f), f), j3, ra3Var, (i3 >> 6) & 7168, 0);
            h5a.b(ra3Var, nt6.n(iu4Var, 8.0f));
            hh1 hh1VarA = gh1.a(i18.c, ro3.h0, ra3Var, 0);
            int iHashCode3 = Long.hashCode(ra3Var.T);
            qk5 qk5VarL3 = ra3Var.l();
            lu4 lu4VarD4 = x29.d(ra3Var, iu4Var);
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
            i07 i07Var = jn4.a;
            hd7 hd7VarN = ze9.n(((hn4) ra3Var.j(i07Var)).b.g, i5);
            px6 px6Var = hd7VarN.a;
            String str = w25VarJ.a;
            hd7 hd7VarA = hd7.a(hd7VarN, 0L, 0L, null, null, 0L, 0L, null, null, 0, 16777151);
            n63 n63Var = n63.d0;
            long j5 = px6Var.b;
            jaa.a(j5);
            nc7.b(str, null, j3, new vv(jaa.g(kd7.c(j5) * 0.7f, 1095216660480L & j5), px6Var.b, jaa.e(0.5d)), 0L, n63Var, null, 0L, null, 0L, 0, false, 1, 0, hd7VarA, ra3Var, ((i3 >> 9) & 896) | 1572864, 27648, 106418);
            String string = resources.getString(w25VarJ.b);
            string.getClass();
            nc7.b(string, null, ef1.b(0.8f, j3), null, 0L, null, null, 0L, null, 0L, 0, false, 1, 0, ze9.n(((hn4) ra3Var.j(i07Var)).b.n, i5), ra3Var, 0, 24576, 114682);
            ra3Var2 = ra3Var;
            uq1.s(ra3Var2, true, true, true);
        } else {
            ra3Var2 = ra3Var;
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new n93() { // from class: n25
                @Override // defpackage.n93
                public final Object k(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int iJ = hv9.j(i2 | 1);
                    n39.c(i, f, j, list, j2, j3, k21Var, s86Var, lu4Var, (ra3) obj2, iJ);
                    return mm7.a;
                }
            };
        }
    }

    public static final long d(int i, double d, double d2) {
        double d3 = i;
        long jSin = (long) (((Math.sin(d3 * 1.3d) * d2 * 0.5d) + (Math.sin(0.45d * d3) * d2) + d) * 125000.0d);
        if (jSin < 0) {
            return 0L;
        }
        return jSin;
    }

    public static final long e(int i, float f, lj2 lj2Var, float f2, List list, long j, boolean z, int i2) {
        float fIntBitsToFloat = (i + i2) * f;
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (lj2Var.d() & 4294967295L)) - (xu9.b(((Number) list.get(i2)).longValue() / j, 0.0f, 1.0f) * f2);
        if (z) {
            fIntBitsToFloat = Float.intBitsToFloat((int) (lj2Var.d() >> 32)) - fIntBitsToFloat;
        }
        return (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32);
    }

    public static final dm1 f(long j, List list) {
        Object next;
        long jL = q39.l(j, list);
        Iterator it = list.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((dm1) next).a != jL);
        dm1 dm1Var = (dm1) next;
        return dm1Var == null ? new dm1(jL, R.drawable.ic_android_mini_24, iu0.U, R.drawable.ic_android_mini_24, 0, null, null, 4080) : dm1Var;
    }

    public static final int g(long j, List list) {
        Object next;
        long jL = q39.l(j, list);
        Iterator it = list.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((dm1) next).a != jL);
        dm1 dm1Var = (dm1) next;
        return dm1Var != null ? dm1Var.b : R.drawable.ic_android_mini_24;
    }

    public static final kt3 h() {
        kt3 kt3Var = b;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.WbIncandescent", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarW = j33.w(3.55f, 19.09f, 1.41f, 1.41f);
        j33.t(bj5VarW, 1.79f, -1.8f, -1.41f, -1.41f);
        hi0.B(bj5VarW, 11.0f, 20.0f, 2.0f, 3.0f);
        bj5VarW.g(-2.0f);
        bj5VarW.c();
        bj5VarW.j(1.0f, 11.0f);
        bj5VarW.g(3.0f);
        bj5VarW.o(2.0f);
        bj5VarW.h(1.0f, 13.0f);
        bj5VarW.c();
        bj5VarW.j(13.0f, 4.05f);
        bj5VarW.o(3.96f);
        bj5VarW.i(1.0f, 0.58f);
        bj5VarW.e(1.24f, 0.72f, 2.0f, 2.04f, 2.0f, 3.46f);
        bj5VarW.e(0.0f, 2.21f, -1.79f, 4.0f, -4.0f, 4.0f);
        bj5VarW.m(-4.0f, -1.79f, -4.0f, -4.0f);
        bj5VarW.e(0.0f, -1.42f, 0.77f, -2.74f, 2.0f, -3.46f);
        bj5VarW.i(1.0f, -0.58f);
        bj5VarW.h(11.0f, 4.05f);
        bj5VarW.g(2.0f);
        bj5VarW.k(2.0f, -2.0f);
        bj5VarW.h(9.0f, 2.05f);
        bj5VarW.o(4.81f);
        bj5VarW.d(7.21f, 7.9f, 6.0f, 9.83f, 6.0f, 12.05f);
        bj5VarW.e(0.0f, 3.31f, 2.69f, 6.0f, 6.0f, 6.0f);
        bj5VarW.m(6.0f, -2.69f, 6.0f, -6.0f);
        bj5VarW.e(0.0f, -2.22f, -1.21f, -4.15f, -3.0f, -5.19f);
        hi0.z(bj5VarW, 15.0f, 2.05f, 20.0f, 11.0f);
        bj5VarW.g(3.0f);
        bj5VarW.o(2.0f);
        bj5VarW.g(-3.0f);
        bj5VarW.c();
        bj5VarW.j(17.24f, 18.71f);
        bj5VarW.i(1.79f, 1.8f);
        j33.t(bj5VarW, 1.41f, -1.41f, -1.8f, -1.79f);
        jt3.a(jt3Var, bj5VarW.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        b = kt3VarB;
        return kt3VarB;
    }

    public static final s86 i(boolean z, ra3 ra3Var) {
        return z != (ra3Var.j(ol1.n) == d64.V) ? t86.c(24.0f, 8.0f, 8.0f, 24.0f) : t86.c(8.0f, 24.0f, 24.0f, 8.0f);
    }
}
