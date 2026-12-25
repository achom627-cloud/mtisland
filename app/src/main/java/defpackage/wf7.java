package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class wf7 {
    public static final ys2 a;
    public static final zw2 b;

    static {
        ys2 ys2VarE = ts2.e(new lj7(220, 60, nm2.b), 2);
        ns1 ns1Var = nm2.a;
        a = ys2VarE.a(ts2.h(u2a.f(300, 0, ns1Var, 2), 0.8f, 4)).a(ts2.b(u2a.f(300, 0, ns1Var, 2), 12));
        b = ts2.g(u2a.f(150, 0, nm2.c, 2), 2).a(ts2.i(u2a.f(250, 0, ns1Var, 2), 0.8f, 4)).a(ts2.j(u2a.f(250, 0, ns1Var, 2), 12));
    }

    /* JADX WARN: Code duplicated, block: B:100:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:103:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:0x0072  */
    /* JADX WARN: Code duplicated, block: B:45:0x0077  */
    /* JADX WARN: Code duplicated, block: B:47:0x007b  */
    /* JADX WARN: Code duplicated, block: B:49:0x0083  */
    /* JADX WARN: Code duplicated, block: B:50:0x0086  */
    /* JADX WARN: Code duplicated, block: B:54:0x0090  */
    /* JADX WARN: Code duplicated, block: B:55:0x0092  */
    /* JADX WARN: Code duplicated, block: B:58:0x009b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:59:0x009d  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:64:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:65:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:68:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:69:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:72:0x0136  */
    /* JADX WARN: Code duplicated, block: B:73:0x013a  */
    /* JADX WARN: Code duplicated, block: B:76:0x0178  */
    /* JADX WARN: Code duplicated, block: B:77:0x017c  */
    /* JADX WARN: Code duplicated, block: B:81:0x0195  */
    /* JADX WARN: Code duplicated, block: B:84:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:86:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:89:0x020f  */
    /* JADX WARN: Code duplicated, block: B:91:0x0263  */
    /* JADX WARN: Code duplicated, block: B:95:0x0289 A[LOOP:0: B:93:0x0283->B:95:0x0289, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:97:0x02b7  */
    public static final void a(lu4 lu4Var, int i, List list, Integer num, String str, ra3 ra3Var, int i2, int i3) {
        Integer num2;
        int i4;
        String str2;
        int i5;
        boolean z;
        List list2;
        Integer num3;
        String str3;
        m16 m16VarT;
        String str4;
        boolean z2;
        e04 e04Var;
        iu4 iu4Var;
        Integer num4;
        float f;
        i07 i07Var;
        int i6;
        String str5;
        List list3 = list;
        ra3 ra3Var2 = ra3Var;
        lu4Var.getClass();
        ra3Var2.c0(-2017154915);
        int i7 = (i2 & 6) == 0 ? (ra3Var2.f(lu4Var) ? 4 : 2) | i2 : i2;
        if ((i2 & 48) == 0) {
            i7 |= ra3Var2.d(i) ? 32 : 16;
        }
        int i8 = i3 & 4;
        if (i8 != 0) {
            i7 |= 384;
        } else if ((i2 & 384) == 0) {
            i7 |= (i2 & 512) == 0 ? ra3Var2.f(list3) : ra3Var2.h(list3) ? 256 : 128;
        }
        int i9 = i3 & 8;
        if (i9 == 0) {
            if ((i2 & 3072) == 0) {
                num2 = num;
                i7 |= ra3Var2.f(num2) ? 2048 : 1024;
            }
            i4 = i3 & 16;
            if (i4 != 0) {
                if ((i2 & 24576) == 0) {
                    str2 = str;
                    if (ra3Var2.f(str2)) {
                        i5 = 16384;
                    } else {
                        i5 = 8192;
                    }
                    i7 |= i5;
                }
                if ((i7 & 9363) != 9362) {
                    z = true;
                } else {
                    z = false;
                }
                if (ra3Var2.R(i7 & 1, z)) {
                    if (i8 != 0) {
                        list3 = kr2.U;
                    }
                    if (i9 != 0) {
                        num2 = null;
                    }
                    if (i4 != 0) {
                        str4 = null;
                    } else {
                        str4 = str2;
                    }
                    lu4 lu4VarP = nt6.p(nt6.c(lu4Var, 1.0f), 3);
                    hh1 hh1VarA = gh1.a(i18.c, ro3.h0, ra3Var2, 0);
                    int iHashCode = Long.hashCode(ra3Var2.T);
                    qk5 qk5VarL = ra3Var2.l();
                    lu4 lu4VarD = x29.d(ra3Var2, lu4VarP);
                    qk1.h.getClass();
                    ra3Var2.e0();
                    z2 = ra3Var2.S;
                    e04Var = u64.M0;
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
                    iu4Var = iu4.b;
                    lu4 lu4VarM = ze9.m(iu4Var, 0.0f, 0.0f, 16.0f, 0.0f, 11);
                    num4 = num2;
                    a30 a30Var = ro3.f0;
                    is isVar = i18.a;
                    List<vf7> list4 = list3;
                    f96 f96VarA = e96.a(isVar, a30Var, ra3Var2, 48);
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
                    lu4 lu4VarM2 = ze9.m(g96.b(iu4Var, 1.0f), 24.0f, 0.0f, 0.0f, 0.0f, 14);
                    f96 f96VarA2 = e96.a(isVar, a30Var, ra3Var2, 48);
                    int iHashCode3 = Long.hashCode(ra3Var2.T);
                    qk5 qk5VarL3 = ra3Var2.l();
                    lu4 lu4VarD3 = x29.d(ra3Var2, lu4VarM2);
                    ra3Var2.e0();
                    if (ra3Var2.S) {
                        ra3Var2.k(e04Var);
                    } else {
                        ra3Var2.n0();
                    }
                    t58.e(xj1Var, ra3Var2, f96VarA2);
                    t58.e(xj1Var2, ra3Var2, qk5VarL3);
                    hi0.r(iHashCode3, ra3Var2, xj1Var3, ra3Var2);
                    t58.e(xj1Var4, ra3Var2, lu4VarD3);
                    if (1.0f <= 0.0d) {
                        tv3.a("invalid weight; must be greater than zero");
                    }
                    if (1.0f > Float.MAX_VALUE) {
                        f = Float.MAX_VALUE;
                    } else {
                        f = 1.0f;
                    }
                    lu4 lu4VarP2 = nt6.p(new k74(f, false), 2);
                    String strC = p6a.c(i, ra3Var2);
                    i07Var = jn4.a;
                    i6 = i7;
                    nc7.b(strC, lu4VarP2, ((hn4) ra3Var2.j(i07Var)).a.a, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((hn4) ra3Var2.j(i07Var)).b.h, ra3Var, 0, 0, 131064);
                    ra3Var2 = ra3Var;
                    if (str4 != null) {
                        ra3Var2.a0(1520948480);
                        String str6 = str4;
                        nc7.b(str6, ze9.m(iu4Var, 8.0f, 0.0f, 0.0f, 0.0f, 14), ((hn4) ra3Var2.j(i07Var)).a.A, null, 0L, null, null, 0L, null, 0L, 0, false, 1, 0, ((hn4) ra3Var2.j(i07Var)).b.h, ra3Var, (i6 >> 12) & 14, 24576, 114680);
                        str5 = str6;
                        ra3Var2 = ra3Var;
                        ra3Var2.p(false);
                    } else {
                        str5 = str4;
                        ra3Var2.a0(-89474251);
                        b(num4, ra3Var2, (i6 >> 9) & 14);
                        ra3Var2.p(false);
                    }
                    ra3Var2.p(true);
                    ra3Var2.a0(1821970768);
                    for (vf7 vf7Var : list4) {
                        do4.e(vf7Var.a, null, a, b, null, i29.c(-1708779710, new lq6(6, vf7Var), ra3Var2), ra3Var2, 1600518, 18);
                    }
                    uq1.s(ra3Var2, false, true, true);
                    str3 = str5;
                    num3 = num4;
                    list2 = list4;
                } else {
                    ra3Var2.U();
                    list2 = list3;
                    num3 = num2;
                    str3 = str2;
                }
                m16VarT = ra3Var2.t();
                if (m16VarT != null) {
                    m16VarT.d = new d30(lu4Var, i, list2, num3, str3, i2, i3);
                }
            }
            i7 |= 24576;
            str2 = str;
            if ((i7 & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if (ra3Var2.R(i7 & 1, z)) {
                if (i8 != 0) {
                    list3 = kr2.U;
                }
                if (i9 != 0) {
                    num2 = null;
                }
                if (i4 != 0) {
                    str4 = null;
                } else {
                    str4 = str2;
                }
                lu4 lu4VarP3 = nt6.p(nt6.c(lu4Var, 1.0f), 3);
                hh1 hh1VarA2 = gh1.a(i18.c, ro3.h0, ra3Var2, 0);
                int iHashCode4 = Long.hashCode(ra3Var2.T);
                qk5 qk5VarL4 = ra3Var2.l();
                lu4 lu4VarD4 = x29.d(ra3Var2, lu4VarP3);
                qk1.h.getClass();
                ra3Var2.e0();
                z2 = ra3Var2.S;
                e04Var = u64.M0;
                if (z2) {
                    ra3Var2.k(e04Var);
                } else {
                    ra3Var2.n0();
                }
                xj1 xj1Var5 = m7a.a0;
                t58.e(xj1Var5, ra3Var2, hh1VarA2);
                xj1 xj1Var6 = m7a.Z;
                t58.e(xj1Var6, ra3Var2, qk5VarL4);
                Integer numValueOf2 = Integer.valueOf(iHashCode4);
                xj1 xj1Var7 = m7a.b0;
                t58.e(xj1Var7, ra3Var2, numValueOf2);
                t58.d(ra3Var2);
                xj1 xj1Var8 = m7a.Y;
                t58.e(xj1Var8, ra3Var2, lu4VarD4);
                iu4Var = iu4.b;
                lu4 lu4VarM3 = ze9.m(iu4Var, 0.0f, 0.0f, 16.0f, 0.0f, 11);
                num4 = num2;
                a30 a30Var2 = ro3.f0;
                is isVar2 = i18.a;
                List<vf7> list5 = list3;
                f96 f96VarA3 = e96.a(isVar2, a30Var2, ra3Var2, 48);
                int iHashCode5 = Long.hashCode(ra3Var2.T);
                qk5 qk5VarL5 = ra3Var2.l();
                lu4 lu4VarD5 = x29.d(ra3Var2, lu4VarM3);
                ra3Var2.e0();
                if (ra3Var2.S) {
                    ra3Var2.k(e04Var);
                } else {
                    ra3Var2.n0();
                }
                t58.e(xj1Var5, ra3Var2, f96VarA3);
                t58.e(xj1Var6, ra3Var2, qk5VarL5);
                hi0.r(iHashCode5, ra3Var2, xj1Var7, ra3Var2);
                t58.e(xj1Var8, ra3Var2, lu4VarD5);
                lu4 lu4VarM4 = ze9.m(g96.b(iu4Var, 1.0f), 24.0f, 0.0f, 0.0f, 0.0f, 14);
                f96 f96VarA4 = e96.a(isVar2, a30Var2, ra3Var2, 48);
                int iHashCode6 = Long.hashCode(ra3Var2.T);
                qk5 qk5VarL6 = ra3Var2.l();
                lu4 lu4VarD6 = x29.d(ra3Var2, lu4VarM4);
                ra3Var2.e0();
                if (ra3Var2.S) {
                    ra3Var2.k(e04Var);
                } else {
                    ra3Var2.n0();
                }
                t58.e(xj1Var5, ra3Var2, f96VarA4);
                t58.e(xj1Var6, ra3Var2, qk5VarL6);
                hi0.r(iHashCode6, ra3Var2, xj1Var7, ra3Var2);
                t58.e(xj1Var8, ra3Var2, lu4VarD6);
                if (1.0f <= 0.0d) {
                    tv3.a("invalid weight; must be greater than zero");
                }
                if (1.0f > Float.MAX_VALUE) {
                    f = Float.MAX_VALUE;
                } else {
                    f = 1.0f;
                }
                lu4 lu4VarP4 = nt6.p(new k74(f, false), 2);
                String strC2 = p6a.c(i, ra3Var2);
                i07Var = jn4.a;
                i6 = i7;
                nc7.b(strC2, lu4VarP4, ((hn4) ra3Var2.j(i07Var)).a.a, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((hn4) ra3Var2.j(i07Var)).b.h, ra3Var, 0, 0, 131064);
                ra3Var2 = ra3Var;
                if (str4 != null) {
                    ra3Var2.a0(1520948480);
                    String str7 = str4;
                    nc7.b(str7, ze9.m(iu4Var, 8.0f, 0.0f, 0.0f, 0.0f, 14), ((hn4) ra3Var2.j(i07Var)).a.A, null, 0L, null, null, 0L, null, 0L, 0, false, 1, 0, ((hn4) ra3Var2.j(i07Var)).b.h, ra3Var, (i6 >> 12) & 14, 24576, 114680);
                    str5 = str7;
                    ra3Var2 = ra3Var;
                    ra3Var2.p(false);
                } else {
                    str5 = str4;
                    ra3Var2.a0(-89474251);
                    b(num4, ra3Var2, (i6 >> 9) & 14);
                    ra3Var2.p(false);
                }
                ra3Var2.p(true);
                ra3Var2.a0(1821970768);
                while (r12.hasNext()) {
                    do4.e(vf7Var.a, null, a, b, null, i29.c(-1708779710, new lq6(6, vf7Var), ra3Var2), ra3Var2, 1600518, 18);
                }
                uq1.s(ra3Var2, false, true, true);
                str3 = str5;
                num3 = num4;
                list2 = list5;
            } else {
                ra3Var2.U();
                list2 = list3;
                num3 = num2;
                str3 = str2;
            }
            m16VarT = ra3Var2.t();
            if (m16VarT != null) {
                m16VarT.d = new d30(lu4Var, i, list2, num3, str3, i2, i3);
            }
        }
        i7 |= 3072;
        num2 = num;
        i4 = i3 & 16;
        if (i4 != 0) {
            if ((i2 & 24576) == 0) {
                str2 = str;
                if (ra3Var2.f(str2)) {
                    i5 = 16384;
                } else {
                    i5 = 8192;
                }
                i7 |= i5;
            }
            if ((i7 & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if (ra3Var2.R(i7 & 1, z)) {
                if (i8 != 0) {
                    list3 = kr2.U;
                }
                if (i9 != 0) {
                    num2 = null;
                }
                if (i4 != 0) {
                    str4 = null;
                } else {
                    str4 = str2;
                }
                lu4 lu4VarP5 = nt6.p(nt6.c(lu4Var, 1.0f), 3);
                hh1 hh1VarA3 = gh1.a(i18.c, ro3.h0, ra3Var2, 0);
                int iHashCode7 = Long.hashCode(ra3Var2.T);
                qk5 qk5VarL7 = ra3Var2.l();
                lu4 lu4VarD7 = x29.d(ra3Var2, lu4VarP5);
                qk1.h.getClass();
                ra3Var2.e0();
                z2 = ra3Var2.S;
                e04Var = u64.M0;
                if (z2) {
                    ra3Var2.k(e04Var);
                } else {
                    ra3Var2.n0();
                }
                xj1 xj1Var9 = m7a.a0;
                t58.e(xj1Var9, ra3Var2, hh1VarA3);
                xj1 xj1Var10 = m7a.Z;
                t58.e(xj1Var10, ra3Var2, qk5VarL7);
                Integer numValueOf3 = Integer.valueOf(iHashCode7);
                xj1 xj1Var11 = m7a.b0;
                t58.e(xj1Var11, ra3Var2, numValueOf3);
                t58.d(ra3Var2);
                xj1 xj1Var12 = m7a.Y;
                t58.e(xj1Var12, ra3Var2, lu4VarD7);
                iu4Var = iu4.b;
                lu4 lu4VarM5 = ze9.m(iu4Var, 0.0f, 0.0f, 16.0f, 0.0f, 11);
                num4 = num2;
                a30 a30Var3 = ro3.f0;
                is isVar3 = i18.a;
                List<vf7> list6 = list3;
                f96 f96VarA5 = e96.a(isVar3, a30Var3, ra3Var2, 48);
                int iHashCode8 = Long.hashCode(ra3Var2.T);
                qk5 qk5VarL8 = ra3Var2.l();
                lu4 lu4VarD8 = x29.d(ra3Var2, lu4VarM5);
                ra3Var2.e0();
                if (ra3Var2.S) {
                    ra3Var2.k(e04Var);
                } else {
                    ra3Var2.n0();
                }
                t58.e(xj1Var9, ra3Var2, f96VarA5);
                t58.e(xj1Var10, ra3Var2, qk5VarL8);
                hi0.r(iHashCode8, ra3Var2, xj1Var11, ra3Var2);
                t58.e(xj1Var12, ra3Var2, lu4VarD8);
                lu4 lu4VarM6 = ze9.m(g96.b(iu4Var, 1.0f), 24.0f, 0.0f, 0.0f, 0.0f, 14);
                f96 f96VarA6 = e96.a(isVar3, a30Var3, ra3Var2, 48);
                int iHashCode9 = Long.hashCode(ra3Var2.T);
                qk5 qk5VarL9 = ra3Var2.l();
                lu4 lu4VarD9 = x29.d(ra3Var2, lu4VarM6);
                ra3Var2.e0();
                if (ra3Var2.S) {
                    ra3Var2.k(e04Var);
                } else {
                    ra3Var2.n0();
                }
                t58.e(xj1Var9, ra3Var2, f96VarA6);
                t58.e(xj1Var10, ra3Var2, qk5VarL9);
                hi0.r(iHashCode9, ra3Var2, xj1Var11, ra3Var2);
                t58.e(xj1Var12, ra3Var2, lu4VarD9);
                if (1.0f <= 0.0d) {
                    tv3.a("invalid weight; must be greater than zero");
                }
                if (1.0f > Float.MAX_VALUE) {
                    f = Float.MAX_VALUE;
                } else {
                    f = 1.0f;
                }
                lu4 lu4VarP6 = nt6.p(new k74(f, false), 2);
                String strC3 = p6a.c(i, ra3Var2);
                i07Var = jn4.a;
                i6 = i7;
                nc7.b(strC3, lu4VarP6, ((hn4) ra3Var2.j(i07Var)).a.a, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((hn4) ra3Var2.j(i07Var)).b.h, ra3Var, 0, 0, 131064);
                ra3Var2 = ra3Var;
                if (str4 != null) {
                    ra3Var2.a0(1520948480);
                    String str8 = str4;
                    nc7.b(str8, ze9.m(iu4Var, 8.0f, 0.0f, 0.0f, 0.0f, 14), ((hn4) ra3Var2.j(i07Var)).a.A, null, 0L, null, null, 0L, null, 0L, 0, false, 1, 0, ((hn4) ra3Var2.j(i07Var)).b.h, ra3Var, (i6 >> 12) & 14, 24576, 114680);
                    str5 = str8;
                    ra3Var2 = ra3Var;
                    ra3Var2.p(false);
                } else {
                    str5 = str4;
                    ra3Var2.a0(-89474251);
                    b(num4, ra3Var2, (i6 >> 9) & 14);
                    ra3Var2.p(false);
                }
                ra3Var2.p(true);
                ra3Var2.a0(1821970768);
                while (r12.hasNext()) {
                    do4.e(vf7Var.a, null, a, b, null, i29.c(-1708779710, new lq6(6, vf7Var), ra3Var2), ra3Var2, 1600518, 18);
                }
                uq1.s(ra3Var2, false, true, true);
                str3 = str5;
                num3 = num4;
                list2 = list6;
            } else {
                ra3Var2.U();
                list2 = list3;
                num3 = num2;
                str3 = str2;
            }
            m16VarT = ra3Var2.t();
            if (m16VarT != null) {
                m16VarT.d = new d30(lu4Var, i, list2, num3, str3, i2, i3);
            }
        }
        i7 |= 24576;
        str2 = str;
        if ((i7 & 9363) != 9362) {
            z = true;
        } else {
            z = false;
        }
        if (ra3Var2.R(i7 & 1, z)) {
            if (i8 != 0) {
                list3 = kr2.U;
            }
            if (i9 != 0) {
                num2 = null;
            }
            if (i4 != 0) {
                str4 = null;
            } else {
                str4 = str2;
            }
            lu4 lu4VarP7 = nt6.p(nt6.c(lu4Var, 1.0f), 3);
            hh1 hh1VarA4 = gh1.a(i18.c, ro3.h0, ra3Var2, 0);
            int iHashCode10 = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL10 = ra3Var2.l();
            lu4 lu4VarD10 = x29.d(ra3Var2, lu4VarP7);
            qk1.h.getClass();
            ra3Var2.e0();
            z2 = ra3Var2.S;
            e04Var = u64.M0;
            if (z2) {
                ra3Var2.k(e04Var);
            } else {
                ra3Var2.n0();
            }
            xj1 xj1Var13 = m7a.a0;
            t58.e(xj1Var13, ra3Var2, hh1VarA4);
            xj1 xj1Var14 = m7a.Z;
            t58.e(xj1Var14, ra3Var2, qk5VarL10);
            Integer numValueOf4 = Integer.valueOf(iHashCode10);
            xj1 xj1Var15 = m7a.b0;
            t58.e(xj1Var15, ra3Var2, numValueOf4);
            t58.d(ra3Var2);
            xj1 xj1Var16 = m7a.Y;
            t58.e(xj1Var16, ra3Var2, lu4VarD10);
            iu4Var = iu4.b;
            lu4 lu4VarM7 = ze9.m(iu4Var, 0.0f, 0.0f, 16.0f, 0.0f, 11);
            num4 = num2;
            a30 a30Var4 = ro3.f0;
            is isVar4 = i18.a;
            List<vf7> list7 = list3;
            f96 f96VarA7 = e96.a(isVar4, a30Var4, ra3Var2, 48);
            int iHashCode11 = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL11 = ra3Var2.l();
            lu4 lu4VarD11 = x29.d(ra3Var2, lu4VarM7);
            ra3Var2.e0();
            if (ra3Var2.S) {
                ra3Var2.k(e04Var);
            } else {
                ra3Var2.n0();
            }
            t58.e(xj1Var13, ra3Var2, f96VarA7);
            t58.e(xj1Var14, ra3Var2, qk5VarL11);
            hi0.r(iHashCode11, ra3Var2, xj1Var15, ra3Var2);
            t58.e(xj1Var16, ra3Var2, lu4VarD11);
            lu4 lu4VarM8 = ze9.m(g96.b(iu4Var, 1.0f), 24.0f, 0.0f, 0.0f, 0.0f, 14);
            f96 f96VarA8 = e96.a(isVar4, a30Var4, ra3Var2, 48);
            int iHashCode12 = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL12 = ra3Var2.l();
            lu4 lu4VarD12 = x29.d(ra3Var2, lu4VarM8);
            ra3Var2.e0();
            if (ra3Var2.S) {
                ra3Var2.k(e04Var);
            } else {
                ra3Var2.n0();
            }
            t58.e(xj1Var13, ra3Var2, f96VarA8);
            t58.e(xj1Var14, ra3Var2, qk5VarL12);
            hi0.r(iHashCode12, ra3Var2, xj1Var15, ra3Var2);
            t58.e(xj1Var16, ra3Var2, lu4VarD12);
            if (1.0f <= 0.0d) {
                tv3.a("invalid weight; must be greater than zero");
            }
            if (1.0f > Float.MAX_VALUE) {
                f = Float.MAX_VALUE;
            } else {
                f = 1.0f;
            }
            lu4 lu4VarP8 = nt6.p(new k74(f, false), 2);
            String strC4 = p6a.c(i, ra3Var2);
            i07Var = jn4.a;
            i6 = i7;
            nc7.b(strC4, lu4VarP8, ((hn4) ra3Var2.j(i07Var)).a.a, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((hn4) ra3Var2.j(i07Var)).b.h, ra3Var, 0, 0, 131064);
            ra3Var2 = ra3Var;
            if (str4 != null) {
                ra3Var2.a0(1520948480);
                String str9 = str4;
                nc7.b(str9, ze9.m(iu4Var, 8.0f, 0.0f, 0.0f, 0.0f, 14), ((hn4) ra3Var2.j(i07Var)).a.A, null, 0L, null, null, 0L, null, 0L, 0, false, 1, 0, ((hn4) ra3Var2.j(i07Var)).b.h, ra3Var, (i6 >> 12) & 14, 24576, 114680);
                str5 = str9;
                ra3Var2 = ra3Var;
                ra3Var2.p(false);
            } else {
                str5 = str4;
                ra3Var2.a0(-89474251);
                b(num4, ra3Var2, (i6 >> 9) & 14);
                ra3Var2.p(false);
            }
            ra3Var2.p(true);
            ra3Var2.a0(1821970768);
            while (r12.hasNext()) {
                do4.e(vf7Var.a, null, a, b, null, i29.c(-1708779710, new lq6(6, vf7Var), ra3Var2), ra3Var2, 1600518, 18);
            }
            uq1.s(ra3Var2, false, true, true);
            str3 = str5;
            num3 = num4;
            list2 = list7;
        } else {
            ra3Var2.U();
            list2 = list3;
            num3 = num2;
            str3 = str2;
        }
        m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new d30(lu4Var, i, list2, num3, str3, i2, i3);
        }
    }

    public static final void b(Integer num, ra3 ra3Var, int i) {
        int i2;
        Integer num2;
        ra3 ra3Var2;
        ra3Var.c0(655783811);
        int i3 = 2;
        if ((i & 6) == 0) {
            i2 = (ra3Var.f(num) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (ra3Var.R(i2 & 1, (i2 & 3) != 2)) {
            Object objO = ra3Var.O();
            if (objO == wk1.a) {
                objO = new wa7(3);
                ra3Var.k0(objO);
            }
            num2 = num;
            ra3Var2 = ra3Var;
            ln4.b(num2, null, (z83) objO, null, "titleLabel", null, q59.a, ra3Var2, (i2 & 14) | 1597824, 42);
        } else {
            num2 = num;
            ra3Var2 = ra3Var;
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new c30(num2, i, i3);
        }
    }
}
