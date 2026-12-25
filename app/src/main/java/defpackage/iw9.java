package defpackage;

import com.pryshedko.mtisland.utils.shizuku.ShadeBlockUserService;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class iw9 {
    public static final nr7 a = new nr7(17);
    public static final nr7 b = new nr7(18);
    public static final nr7 c = new nr7(19);
    public static final nr7 d = new nr7(20);

    /* JADX WARN: Code duplicated, block: B:101:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:102:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:105:0x0205  */
    /* JADX WARN: Code duplicated, block: B:106:0x0209  */
    /* JADX WARN: Code duplicated, block: B:110:0x022a  */
    /* JADX WARN: Code duplicated, block: B:113:0x0292  */
    /* JADX WARN: Code duplicated, block: B:114:0x0296  */
    /* JADX WARN: Code duplicated, block: B:119:0x02af  */
    /* JADX WARN: Code duplicated, block: B:123:0x0331  */
    /* JADX WARN: Code duplicated, block: B:125:0x0358  */
    /* JADX WARN: Code duplicated, block: B:126:0x035c  */
    /* JADX WARN: Code duplicated, block: B:128:0x03b5  */
    /* JADX WARN: Code duplicated, block: B:130:0x03e9  */
    /* JADX WARN: Code duplicated, block: B:133:0x03f5  */
    /* JADX WARN: Code duplicated, block: B:135:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:73:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:75:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:76:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:79:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:86:0x0108  */
    /* JADX WARN: Code duplicated, block: B:89:0x011a  */
    /* JADX WARN: Code duplicated, block: B:95:0x013c  */
    /* JADX WARN: Code duplicated, block: B:98:0x0177  */
    public static final void a(tc1 tc1Var, long j, final String str, int i, final float f, final x83 x83Var, String str2, final ij1 ij1Var, ra3 ra3Var, final int i2, final int i3) {
        int i4;
        String str3;
        int i5;
        boolean z;
        tc1 tc1Var2;
        int i6;
        final String str4;
        m16 m16VarT;
        rp1 rp1Var;
        String str5;
        Object objO;
        int i7;
        lo8 lo8Var;
        boolean z2;
        Object objO2;
        lj ljVar;
        boolean zG;
        Object objO3;
        iu4 iu4Var;
        Object objO4;
        boolean z3;
        e04 e04Var;
        xj1 xj1Var;
        xj1 xj1Var2;
        xj1 xj1Var3;
        xj1 xj1Var4;
        boolean zH;
        Object objO5;
        int i8;
        boolean z4;
        e04 e04Var2;
        xj1 xj1Var5;
        String str6;
        boolean z5;
        int i9;
        long j2 = j;
        ra3 ra3Var2 = ra3Var;
        tc1Var.getClass();
        x83Var.getClass();
        ra3Var2.c0(-538144566);
        int i10 = 2;
        if ((i2 & 6) == 0) {
            i4 = ((i2 & 8) == 0 ? ra3Var2.f(tc1Var) : ra3Var2.h(tc1Var) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= ra3Var2.e(j2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= ra3Var2.f(str) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= ra3Var2.d(i) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i4 |= ra3Var2.c(f) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i4 |= ra3Var2.h(x83Var) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND;
        }
        int i11 = i3 & 64;
        if (i11 == 0) {
            if ((1572864 & i2) == 0) {
                str3 = str2;
                i4 |= ra3Var2.f(str3) ? 1048576 : 524288;
            }
            if ((12582912 & i2) == 0) {
                if (ra3Var2.h(ij1Var)) {
                    i9 = 8388608;
                } else {
                    i9 = 4194304;
                }
                i4 |= i9;
            }
            i5 = i4;
            if ((i5 & 4793491) != 4793490) {
                z = true;
            } else {
                z = false;
            }
            if (ra3Var2.R(i5 & 1, z)) {
                rp1Var = null;
                if (i11 != 0) {
                    str5 = null;
                } else {
                    str5 = str3;
                }
                Boolean bool = Boolean.FALSE;
                Long lValueOf = Long.valueOf(tc1Var.b);
                objO = ra3Var2.O();
                i7 = 3;
                lo8Var = wk1.a;
                if (objO == lo8Var) {
                    objO = new lx0(i10, i7, rp1Var);
                    ra3Var2.k0(objO);
                }
                oy4 oy4VarL = a5a.l(bool, lValueOf, (n93) objO, ra3Var2, 6);
                if (str5 == null || ((Boolean) oy4VarL.getValue()).booleanValue()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                z09 z09Var = en4.a;
                fn4 fn4VarG = n58.g(z09.l(), ra3Var2);
                objO2 = ra3Var2.O();
                if (objO2 == lo8Var) {
                    objO2 = pk4.a(0.0f);
                    ra3Var2.k0(objO2);
                }
                ljVar = (lj) objO2;
                Boolean boolValueOf = Boolean.valueOf(z2);
                zG = ra3Var2.g(z2) | ra3Var2.h(ljVar);
                objO3 = ra3Var2.O();
                if (zG || objO3 == lo8Var) {
                    objO3 = new ot2(z2, ljVar, rp1Var, 1);
                    ra3Var2.k0(objO3);
                }
                f79.c((n93) objO3, ra3Var2, boolValueOf);
                iu4Var = iu4.b;
                lu4 lu4VarD = r48.d(ln8.e(nt6.c(ze9.k(iu4Var, f, 0.0f, 2), 1.0f), t86.b(28.0f)), ef1.b(0.14f, j2), ej9.a);
                objO4 = ra3Var2.O();
                if (objO4 == lo8Var) {
                    objO4 = hi0.e(ra3Var2);
                }
                lu4 lu4VarL = ze9.l(u58.a(lu4VarD, (nx4) objO4, null, false, null, x83Var, 28), 10.0f, 10.0f, 16.0f, 10.0f);
                f96 f96VarA = e96.a(i18.a, ro3.f0, ra3Var2, 48);
                int iHashCode = Long.hashCode(ra3Var2.T);
                qk5 qk5VarL = ra3Var2.l();
                lu4 lu4VarD2 = x29.d(ra3Var2, lu4VarL);
                qk1.h.getClass();
                ra3Var2.e0();
                z3 = ra3Var2.S;
                e04Var = u64.M0;
                if (z3) {
                    ra3Var2.k(e04Var);
                } else {
                    ra3Var2.n0();
                }
                xj1Var = m7a.a0;
                t58.e(xj1Var, ra3Var2, f96VarA);
                xj1Var2 = m7a.Z;
                t58.e(xj1Var2, ra3Var2, qk5VarL);
                Integer numValueOf = Integer.valueOf(iHashCode);
                xj1Var3 = m7a.b0;
                t58.e(xj1Var3, ra3Var2, numValueOf);
                t58.d(ra3Var2);
                xj1Var4 = m7a.Y;
                t58.e(xj1Var4, ra3Var2, lu4VarD2);
                lu4 lu4VarI = nt6.i(iu4Var, 52.0f);
                sn4 sn4VarD = o70.d(ro3.Z, false);
                int iHashCode2 = Long.hashCode(ra3Var2.T);
                qk5 qk5VarL2 = ra3Var2.l();
                lu4 lu4VarD3 = x29.d(ra3Var2, lu4VarI);
                ra3Var2.e0();
                if (ra3Var2.S) {
                    ra3Var2.k(e04Var);
                } else {
                    ra3Var2.n0();
                }
                t58.e(xj1Var, ra3Var2, sn4VarD);
                t58.e(xj1Var2, ra3Var2, qk5VarL2);
                hi0.r(iHashCode2, ra3Var2, xj1Var3, ra3Var2);
                t58.e(xj1Var4, ra3Var2, lu4VarD3);
                lu4 lu4VarI2 = nt6.i(iu4Var, 52.0f);
                zH = ra3Var2.h(ljVar);
                objO5 = ra3Var2.O();
                if (zH || objO5 == lo8Var) {
                    objO5 = new wq(ljVar, 2);
                    ra3Var2.k0(objO5);
                }
                o70.a(r48.d(j89.b(lu4VarI2, (z83) objO5), ef1.b(0.26f, j), fn4VarG), ra3Var2, 0);
                i8 = i5 >> 18;
                ij1Var.h(nt6.i(iu4Var, 32.0f), ra3Var2, Integer.valueOf(i8 & 112));
                ra3Var2.p(true);
                h5a.b(ra3Var2, nt6.n(iu4Var, 12.0f));
                k74 k74Var = new k74(1.0f, true);
                hh1 hh1VarA = gh1.a(i18.c, ro3.h0, ra3Var2, 0);
                int iHashCode3 = Long.hashCode(ra3Var2.T);
                qk5 qk5VarL3 = ra3Var2.l();
                lu4 lu4VarD4 = x29.d(ra3Var2, k74Var);
                ra3Var2.e0();
                if (ra3Var2.S) {
                    ra3Var2.k(e04Var);
                } else {
                    ra3Var2.n0();
                }
                t58.e(xj1Var, ra3Var2, hh1VarA);
                t58.e(xj1Var2, ra3Var2, qk5VarL3);
                hi0.r(iHashCode3, ra3Var2, xj1Var3, ra3Var2);
                t58.e(xj1Var4, ra3Var2, lu4VarD4);
                if (str != null || str.length() == 0) {
                    z4 = false;
                    e04Var2 = e04Var;
                    xj1Var5 = xj1Var4;
                    ra3Var2.a0(1683917042);
                    ra3Var2.p(false);
                } else {
                    ra3Var2.a0(1683627347);
                    e04Var2 = e04Var;
                    xj1Var5 = xj1Var4;
                    z4 = false;
                    nc7.b(str, null, ef1.b(0.75f, j), null, 0L, null, null, 0L, null, 0L, 2, false, 1, 0, ze9.n(((hn4) ra3Var2.j(jn4.a)).b.m, i), ra3Var, (i5 >> 6) & 14, 24960, 110586);
                    ra3Var2 = ra3Var;
                    ra3Var2.p(false);
                }
                if (str5 != null) {
                    ra3Var2.a0(1683964472);
                    lu4 lu4VarE = nt6.e(iu4Var, 48.0f);
                    sn4 sn4VarD2 = o70.d(ro3.Y, z4);
                    int iHashCode4 = Long.hashCode(ra3Var2.T);
                    qk5 qk5VarL4 = ra3Var2.l();
                    lu4 lu4VarD5 = x29.d(ra3Var2, lu4VarE);
                    ra3Var2.e0();
                    if (ra3Var2.S) {
                        ra3Var2.k(e04Var2);
                    } else {
                        ra3Var2.n0();
                    }
                    t58.e(xj1Var, ra3Var2, sn4VarD2);
                    t58.e(xj1Var2, ra3Var2, qk5VarL4);
                    hi0.r(iHashCode4, ra3Var2, xj1Var3, ra3Var2);
                    t58.e(xj1Var5, ra3Var2, lu4VarD5);
                    i6 = i;
                    str6 = str5;
                    j2 = j;
                    nc7.b(str6, null, j2, null, 0L, null, null, 0L, null, 0L, 2, false, 1, 0, ze9.n(((hn4) ra3Var2.j(jn4.a)).b.e, i6), ra3Var, (i8 & 14) | ((i5 << 3) & 896), 24960, 110586);
                    ra3Var2 = ra3Var;
                    z5 = true;
                    ra3Var2.p(true);
                    ra3Var2.p(z4);
                    tc1Var2 = tc1Var;
                } else {
                    i6 = i;
                    str6 = str5;
                    z5 = true;
                    j2 = j;
                    ra3Var2.a0(1684495099);
                    tc1Var2 = tc1Var;
                    e39.a(ol1.n.a(d64.U), i29.c(1967265589, new uc1(tc1Var2, j2), ra3Var2), ra3Var2, 56);
                    ra3Var2.p(z4);
                }
                ra3Var2.p(z5);
                ra3Var2.p(z5);
                str4 = str6;
            } else {
                tc1Var2 = tc1Var;
                i6 = i;
                ra3Var2.U();
                str4 = str3;
            }
            m16VarT = ra3Var2.t();
            if (m16VarT != null) {
                final long j3 = j2;
                final int i12 = i6;
                final tc1 tc1Var3 = tc1Var2;
                m16VarT.d = new n93() { // from class: hx2
                    @Override // defpackage.n93
                    public final Object k(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        iw9.a(tc1Var3, j3, str, i12, f, x83Var, str4, ij1Var, (ra3) obj, hv9.j(i2 | 1), i3);
                        return mm7.a;
                    }
                };
            }
        }
        i4 |= 1572864;
        str3 = str2;
        if ((12582912 & i2) == 0) {
            if (ra3Var2.h(ij1Var)) {
                i9 = 8388608;
            } else {
                i9 = 4194304;
            }
            i4 |= i9;
        }
        i5 = i4;
        if ((i5 & 4793491) != 4793490) {
            z = true;
        } else {
            z = false;
        }
        if (ra3Var2.R(i5 & 1, z)) {
            rp1Var = null;
            if (i11 != 0) {
                str5 = null;
            } else {
                str5 = str3;
            }
            Boolean bool2 = Boolean.FALSE;
            Long lValueOf2 = Long.valueOf(tc1Var.b);
            objO = ra3Var2.O();
            i7 = 3;
            lo8Var = wk1.a;
            if (objO == lo8Var) {
                objO = new lx0(i10, i7, rp1Var);
                ra3Var2.k0(objO);
            }
            oy4 oy4VarL2 = a5a.l(bool2, lValueOf2, (n93) objO, ra3Var2, 6);
            if (str5 == null) {
                z2 = true;
            } else {
                z2 = true;
            }
            z09 z09Var2 = en4.a;
            fn4 fn4VarG2 = n58.g(z09.l(), ra3Var2);
            objO2 = ra3Var2.O();
            if (objO2 == lo8Var) {
                objO2 = pk4.a(0.0f);
                ra3Var2.k0(objO2);
            }
            ljVar = (lj) objO2;
            Boolean boolValueOf2 = Boolean.valueOf(z2);
            zG = ra3Var2.g(z2) | ra3Var2.h(ljVar);
            objO3 = ra3Var2.O();
            if (zG) {
                objO3 = new ot2(z2, ljVar, rp1Var, 1);
                ra3Var2.k0(objO3);
            } else {
                objO3 = new ot2(z2, ljVar, rp1Var, 1);
                ra3Var2.k0(objO3);
            }
            f79.c((n93) objO3, ra3Var2, boolValueOf2);
            iu4Var = iu4.b;
            lu4 lu4VarD6 = r48.d(ln8.e(nt6.c(ze9.k(iu4Var, f, 0.0f, 2), 1.0f), t86.b(28.0f)), ef1.b(0.14f, j2), ej9.a);
            objO4 = ra3Var2.O();
            if (objO4 == lo8Var) {
                objO4 = hi0.e(ra3Var2);
            }
            lu4 lu4VarL2 = ze9.l(u58.a(lu4VarD6, (nx4) objO4, null, false, null, x83Var, 28), 10.0f, 10.0f, 16.0f, 10.0f);
            f96 f96VarA2 = e96.a(i18.a, ro3.f0, ra3Var2, 48);
            int iHashCode5 = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL5 = ra3Var2.l();
            lu4 lu4VarD7 = x29.d(ra3Var2, lu4VarL2);
            qk1.h.getClass();
            ra3Var2.e0();
            z3 = ra3Var2.S;
            e04Var = u64.M0;
            if (z3) {
                ra3Var2.k(e04Var);
            } else {
                ra3Var2.n0();
            }
            xj1Var = m7a.a0;
            t58.e(xj1Var, ra3Var2, f96VarA2);
            xj1Var2 = m7a.Z;
            t58.e(xj1Var2, ra3Var2, qk5VarL5);
            Integer numValueOf2 = Integer.valueOf(iHashCode5);
            xj1Var3 = m7a.b0;
            t58.e(xj1Var3, ra3Var2, numValueOf2);
            t58.d(ra3Var2);
            xj1Var4 = m7a.Y;
            t58.e(xj1Var4, ra3Var2, lu4VarD7);
            lu4 lu4VarI3 = nt6.i(iu4Var, 52.0f);
            sn4 sn4VarD3 = o70.d(ro3.Z, false);
            int iHashCode6 = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL6 = ra3Var2.l();
            lu4 lu4VarD8 = x29.d(ra3Var2, lu4VarI3);
            ra3Var2.e0();
            if (ra3Var2.S) {
                ra3Var2.k(e04Var);
            } else {
                ra3Var2.n0();
            }
            t58.e(xj1Var, ra3Var2, sn4VarD3);
            t58.e(xj1Var2, ra3Var2, qk5VarL6);
            hi0.r(iHashCode6, ra3Var2, xj1Var3, ra3Var2);
            t58.e(xj1Var4, ra3Var2, lu4VarD8);
            lu4 lu4VarI4 = nt6.i(iu4Var, 52.0f);
            zH = ra3Var2.h(ljVar);
            objO5 = ra3Var2.O();
            if (zH) {
                objO5 = new wq(ljVar, 2);
                ra3Var2.k0(objO5);
            } else {
                objO5 = new wq(ljVar, 2);
                ra3Var2.k0(objO5);
            }
            o70.a(r48.d(j89.b(lu4VarI4, (z83) objO5), ef1.b(0.26f, j), fn4VarG2), ra3Var2, 0);
            i8 = i5 >> 18;
            ij1Var.h(nt6.i(iu4Var, 32.0f), ra3Var2, Integer.valueOf(i8 & 112));
            ra3Var2.p(true);
            h5a.b(ra3Var2, nt6.n(iu4Var, 12.0f));
            k74 k74Var2 = new k74(1.0f, true);
            hh1 hh1VarA2 = gh1.a(i18.c, ro3.h0, ra3Var2, 0);
            int iHashCode7 = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL7 = ra3Var2.l();
            lu4 lu4VarD9 = x29.d(ra3Var2, k74Var2);
            ra3Var2.e0();
            if (ra3Var2.S) {
                ra3Var2.k(e04Var);
            } else {
                ra3Var2.n0();
            }
            t58.e(xj1Var, ra3Var2, hh1VarA2);
            t58.e(xj1Var2, ra3Var2, qk5VarL7);
            hi0.r(iHashCode7, ra3Var2, xj1Var3, ra3Var2);
            t58.e(xj1Var4, ra3Var2, lu4VarD9);
            if (str != null) {
                z4 = false;
                e04Var2 = e04Var;
                xj1Var5 = xj1Var4;
                ra3Var2.a0(1683917042);
                ra3Var2.p(false);
            } else {
                z4 = false;
                e04Var2 = e04Var;
                xj1Var5 = xj1Var4;
                ra3Var2.a0(1683917042);
                ra3Var2.p(false);
            }
            if (str5 != null) {
                ra3Var2.a0(1683964472);
                lu4 lu4VarE2 = nt6.e(iu4Var, 48.0f);
                sn4 sn4VarD4 = o70.d(ro3.Y, z4);
                int iHashCode8 = Long.hashCode(ra3Var2.T);
                qk5 qk5VarL8 = ra3Var2.l();
                lu4 lu4VarD10 = x29.d(ra3Var2, lu4VarE2);
                ra3Var2.e0();
                if (ra3Var2.S) {
                    ra3Var2.k(e04Var2);
                } else {
                    ra3Var2.n0();
                }
                t58.e(xj1Var, ra3Var2, sn4VarD4);
                t58.e(xj1Var2, ra3Var2, qk5VarL8);
                hi0.r(iHashCode8, ra3Var2, xj1Var3, ra3Var2);
                t58.e(xj1Var5, ra3Var2, lu4VarD10);
                i6 = i;
                str6 = str5;
                j2 = j;
                nc7.b(str6, null, j2, null, 0L, null, null, 0L, null, 0L, 2, false, 1, 0, ze9.n(((hn4) ra3Var2.j(jn4.a)).b.e, i6), ra3Var, (i8 & 14) | ((i5 << 3) & 896), 24960, 110586);
                ra3Var2 = ra3Var;
                z5 = true;
                ra3Var2.p(true);
                ra3Var2.p(z4);
                tc1Var2 = tc1Var;
            } else {
                i6 = i;
                str6 = str5;
                z5 = true;
                j2 = j;
                ra3Var2.a0(1684495099);
                tc1Var2 = tc1Var;
                e39.a(ol1.n.a(d64.U), i29.c(1967265589, new uc1(tc1Var2, j2), ra3Var2), ra3Var2, 56);
                ra3Var2.p(z4);
            }
            ra3Var2.p(z5);
            ra3Var2.p(z5);
            str4 = str6;
        } else {
            tc1Var2 = tc1Var;
            i6 = i;
            ra3Var2.U();
            str4 = str3;
        }
        m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            final long j4 = j2;
            final int i13 = i6;
            final tc1 tc1Var4 = tc1Var2;
            m16VarT.d = new n93() { // from class: hx2
                @Override // defpackage.n93
                public final Object k(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    iw9.a(tc1Var4, j4, str, i13, f, x83Var, str4, ij1Var, (ra3) obj, hv9.j(i2 | 1), i3);
                    return mm7.a;
                }
            };
        }
    }

    public static final String b(Object obj) {
        return obj + " cannot be saved using the current SaveableStateRegistry. The default implementation only supports types which can be stored inside the Bundle. Please consider implementing a custom Saver for this class and pass it to rememberSaveable().";
    }

    public static final Object c(Object[] objArr, x83 x83Var, ra3 ra3Var, int i) {
        return e(Arrays.copyOf(objArr, objArr.length), rj9.a, x83Var, ra3Var, ((i << 6) & 7168) | 384, 0);
    }

    public static final Object d(Object[] objArr, db6 db6Var, x83 x83Var, ra3 ra3Var, int i) {
        return e(Arrays.copyOf(objArr, objArr.length), db6Var, x83Var, ra3Var, 384 | ((i << 3) & 7168), 0);
    }

    public static final Object e(Object[] objArr, db6 db6Var, x83 x83Var, ra3 ra3Var, int i, int i2) {
        Object[] objArr2;
        db6 db6Var2;
        Object obj;
        Object objF;
        long j = ra3Var.T;
        n58.b(36);
        String string = Long.toString(j, 36);
        string.getClass();
        db6Var.getClass();
        ka6 ka6Var = (ka6) ra3Var.j(ma6.a);
        Object objO = ra3Var.O();
        Object obj2 = wk1.a;
        if (objO == obj2) {
            Object objC = (ka6Var == null || (objF = ka6Var.f(string)) == null) ? null : db6Var.c(objF);
            if (objC == null) {
                objC = x83Var.c();
            }
            objArr2 = objArr;
            db6Var2 = db6Var;
            Object ga6Var = new ga6(db6Var2, ka6Var, string, objC, objArr2);
            ra3Var.k0(ga6Var);
            objO = ga6Var;
        } else {
            objArr2 = objArr;
            db6Var2 = db6Var;
        }
        ga6 ga6Var2 = (ga6) objO;
        Object objC2 = Arrays.equals(objArr2, ga6Var2.Y) ? ga6Var2.X : null;
        if (objC2 == null) {
            objC2 = x83Var.c();
        }
        boolean zH = ra3Var.h(ga6Var2) | ((((i & 112) ^ 48) > 32 && ra3Var.h(db6Var2)) || (i & 48) == 32) | ra3Var.h(ka6Var) | ra3Var.f(string) | ra3Var.h(objC2) | ra3Var.h(objArr2);
        Object objO2 = ra3Var.O();
        if (zH || objO2 == obj2) {
            Object[] objArr3 = objArr2;
            obj = objC2;
            Object in0Var = new in0(ga6Var2, db6Var2, ka6Var, string, obj, objArr3, 2);
            ra3Var.k0(in0Var);
            objO2 = in0Var;
        } else {
            obj = objC2;
        }
        f79.g((x83) objO2, ra3Var);
        return obj;
    }

    public static final lu4 f(lu4 lu4Var, z83 z83Var) {
        return lu4Var.c(new k77(z83Var));
    }
}
