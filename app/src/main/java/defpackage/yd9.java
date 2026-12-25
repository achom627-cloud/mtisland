package defpackage;

import android.graphics.Bitmap;
import com.pryshedko.mtisland.utils.shizuku.ShadeBlockUserService;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class yd9 {
    public static kt3 a;

    public static final void a(q6 q6Var, ra3 ra3Var, int i) {
        q6Var.getClass();
        ra3Var.c0(-2022248648);
        int i2 = i | (ra3Var.h(q6Var) ? 4 : 2);
        if (ra3Var.R(i2 & 1, (i2 & 3) != 2)) {
            oy4 oy4VarC = a5a.c(q6Var.p, ra3Var);
            lu4 lu4VarE = x79.e(nt6.c, 22.0f, 0.0f, 0.0f, ra3Var, 14);
            int i3 = st6.a;
            wf5 wf5VarD = ze9.d(0.0f, 0.0f, 0.0f, x79.h(ra3Var) + 98.0f, 7);
            boolean zF = ra3Var.f(oy4VarC) | ((i2 & 14) == 4 || ra3Var.h(q6Var));
            Object objO = ra3Var.O();
            if (zF || objO == wk1.a) {
                objO = new z94(18, q6Var, oy4VarC);
                ra3Var.k0(objO);
            }
            s8a.a(lu4VarE, null, wf5VarD, null, null, null, false, null, (z83) objO, ra3Var, 0, 506);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new o6(q6Var, i, 9);
        }
    }

    /* JADX WARN: Code duplicated, block: B:160:0x0300 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:163:0x0305  */
    /* JADX WARN: Code duplicated, block: B:166:0x0344  */
    /* JADX WARN: Code duplicated, block: B:167:0x0348  */
    /* JADX WARN: Code duplicated, block: B:170:0x035d  */
    /* JADX WARN: Code duplicated, block: B:172:0x0369  */
    /* JADX WARN: Code duplicated, block: B:174:0x03b7  */
    /* JADX WARN: Code duplicated, block: B:177:0x03e2  */
    /* JADX WARN: Code duplicated, block: B:179:0x03e7  */
    /* JADX WARN: Code duplicated, block: B:182:0x03f7  */
    /* JADX WARN: Code duplicated, block: B:183:0x03fc  */
    /* JADX WARN: Code duplicated, block: B:185:0x0400  */
    /* JADX WARN: Code duplicated, block: B:186:0x0405  */
    /* JADX WARN: Code duplicated, block: B:189:0x043a  */
    /* JADX WARN: Code duplicated, block: B:197:0x0496  */
    /* JADX WARN: Code duplicated, block: B:200:0x04b0  */
    /* JADX WARN: Code duplicated, block: B:201:0x04b4  */
    /* JADX WARN: Code duplicated, block: B:204:0x051e  */
    /* JADX WARN: Code duplicated, block: B:205:0x0522  */
    /* JADX WARN: Code duplicated, block: B:208:0x053f  */
    /* JADX WARN: Code duplicated, block: B:211:0x0573  */
    /* JADX WARN: Code duplicated, block: B:214:0x05a8  */
    public static final void b(final k21 k21Var, final cp5 cp5Var, tm5 tm5Var, final yp5 yp5Var, final ao5 ao5Var, final zn5 zn5Var, final boolean z, final float f, final float f2, final int i, final int i2, final z83 z83Var, ra3 ra3Var, final int i3, final int i4) {
        int i5;
        boolean z2;
        int i6;
        float f3;
        xj1 xj1Var;
        boolean z3;
        e04 e04Var;
        tm5 tm5Var2;
        boolean z4;
        boolean z5;
        Object objO;
        int i7;
        k21 k21Var2;
        yp5 yp5Var2;
        int i8;
        ra3 ra3Var2;
        qz6 qz6Var;
        qz6 qz6Var2;
        qz6 qz6Var3;
        int i9;
        int i10;
        int i11;
        int i12;
        String str;
        String str2;
        iu4 iu4Var;
        boolean z6;
        ra3 ra3Var3;
        Object objO2;
        Object objO3;
        Object objO4;
        Object objO5;
        final tm5 tm5Var3 = tm5Var;
        ra3 ra3Var4 = ra3Var;
        k21Var.getClass();
        pq3 pq3Var = k21Var.i0;
        zn5Var.getClass();
        z83Var.getClass();
        ra3Var4.c0(-1099111603);
        if ((i3 & 6) == 0) {
            i5 = ((i3 & 8) == 0 ? ra3Var4.f(k21Var) : ra3Var4.h(k21Var) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            i5 |= (i3 & 64) == 0 ? ra3Var4.f(cp5Var) : ra3Var4.h(cp5Var) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i5 |= (i3 & 512) == 0 ? ra3Var4.f(tm5Var3) : ra3Var4.h(tm5Var3) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i5 |= (i3 & 4096) == 0 ? ra3Var4.f(yp5Var) : ra3Var4.h(yp5Var) ? 2048 : 1024;
        }
        if ((i3 & 24576) == 0) {
            i5 |= (32768 & i3) == 0 ? ra3Var4.f(ao5Var) : ra3Var4.h(ao5Var) ? 16384 : 8192;
        }
        if ((196608 & i3) == 0) {
            i5 |= (262144 & i3) == 0 ? ra3Var4.f(zn5Var) : ra3Var4.h(zn5Var) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND;
        }
        if ((1572864 & i3) == 0) {
            z2 = z;
            i5 |= ra3Var4.g(z2) ? 1048576 : 524288;
        } else {
            z2 = z;
        }
        if ((i3 & 12582912) == 0) {
            i5 |= ra3Var4.c(f) ? 8388608 : 4194304;
        }
        if ((i3 & 100663296) == 0) {
            i5 |= ra3Var4.c(f2) ? 67108864 : 33554432;
        }
        if ((i3 & 805306368) == 0) {
            i5 |= ra3Var4.d(i) ? 536870912 : 268435456;
        }
        if ((i4 & 6) == 0) {
            i6 = i4 | (ra3Var4.d(i2) ? 4 : 2);
        } else {
            i6 = i4;
        }
        if ((i4 & 48) == 0) {
            i6 |= ra3Var4.h(z83Var) ? 32 : 16;
        }
        int i13 = i6;
        if (ra3Var4.R(i5 & 1, ((i5 & 306783379) == 306783378 && (i13 & 19) == 18) ? false : true)) {
            if (m69.c(k21Var)) {
                int i14 = st6.a;
                f3 = 214.0f;
            } else {
                int i15 = st6.a;
                f3 = 176.0f;
            }
            iu4 iu4Var2 = iu4.b;
            float f4 = f3;
            lu4 lu4VarC = nt6.c(iu4Var2, 1.0f);
            sn4 sn4VarD = o70.d(ro3.V, false);
            int iHashCode = Long.hashCode(ra3Var4.T);
            qk5 qk5VarL = ra3Var4.l();
            lu4 lu4VarD = x29.d(ra3Var4, lu4VarC);
            qk1.h.getClass();
            ra3Var4.e0();
            boolean z7 = ra3Var4.S;
            e04 e04Var2 = u64.M0;
            if (z7) {
                ra3Var4.k(e04Var2);
            } else {
                ra3Var4.n0();
            }
            xj1 xj1Var2 = m7a.a0;
            t58.e(xj1Var2, ra3Var4, sn4VarD);
            xj1 xj1Var3 = m7a.Z;
            t58.e(xj1Var3, ra3Var4, qk5VarL);
            Integer numValueOf = Integer.valueOf(iHashCode);
            xj1 xj1Var4 = m7a.b0;
            t58.e(xj1Var4, ra3Var4, numValueOf);
            t58.d(ra3Var4);
            xj1 xj1Var5 = m7a.Y;
            t58.e(xj1Var5, ra3Var4, lu4VarD);
            dt7 dt7Var = (dt7) ra3Var4.j(xq7.f);
            final qz6 qz6VarB = at6.b(zn5Var.a, u2a.f(i2, 0, null, 6), null, ra3Var4, 0, 12);
            final qz6 qz6VarB2 = at6.b(zn5Var.b, u2a.f(i2, 0, null, 6), null, ra3Var, 0, 12);
            final qz6 qz6VarB3 = at6.b(zn5Var.c, u2a.f(i2, 0, null, 6), null, ra3Var, 0, 12);
            lu4 lu4VarA = qq3.a(k21Var.l0, iu4Var2, 0);
            t70 t70Var = t70.a;
            lu4 lu4VarA2 = t70Var.a(t70Var.b(lu4VarA), ro3.c0);
            if (yp5Var != null) {
                z3 = yp5Var.d;
                xj1Var = xj1Var5;
            } else {
                xj1Var = xj1Var5;
                z3 = false;
            }
            long j = ((ef1) qz6VarB.getValue()).a;
            Bitmap bitmap = ao5Var != null ? ao5Var.c : null;
            g77 g77Var = k21.h1;
            int i16 = i5;
            xj1 xj1Var6 = xj1Var;
            hd9.a(lu4VarA2, z2, f, k21Var, z3, j, bitmap, i2, ra3Var, ((i13 << 21) & 29360128) | ((i5 >> 15) & 1008) | 4096 | ((i5 << 9) & 7168));
            lu4 lu4VarM = ze9.m(nt6.f(nt6.c(iu4Var2, 1.0f), f4, Float.NaN), 0.0f, f, 0.0f, 16.0f, 5);
            hh1 hh1VarA = gh1.a(i18.f, ro3.h0, ra3Var, 6);
            int iHashCode2 = Long.hashCode(ra3Var.T);
            qk5 qk5VarL2 = ra3Var.l();
            lu4 lu4VarD2 = x29.d(ra3Var, lu4VarM);
            ra3Var.e0();
            if (ra3Var.S) {
                e04Var = e04Var2;
                ra3Var.k(e04Var);
            } else {
                e04Var = e04Var2;
                ra3Var.n0();
            }
            t58.e(xj1Var2, ra3Var, hh1VarA);
            t58.e(xj1Var3, ra3Var, qk5VarL2);
            hi0.r(iHashCode2, ra3Var, xj1Var4, ra3Var);
            t58.e(xj1Var6, ra3Var, lu4VarD2);
            lu4 lu4VarP = nt6.p(iu4Var2, 3);
            Object objO6 = ra3Var.O();
            lo8 lo8Var = wk1.a;
            if (objO6 == lo8Var) {
                objO6 = hi0.e(ra3Var);
            }
            nx4 nx4Var = (nx4) objO6;
            int i17 = i16 & 14;
            boolean zH = (i17 == 4 || ((i16 & 8) != 0 && ra3Var.h(k21Var))) | ra3Var.h(dt7Var);
            if ((i16 & 896) != 256) {
                if ((i16 & 512) != 0) {
                    tm5Var2 = tm5Var;
                    if (ra3Var.h(tm5Var2)) {
                    }
                    z5 = zH | z4;
                    objO = ra3Var.O();
                    if (!z5 || objO == lo8Var) {
                        i7 = 2;
                        objO = new nn5(k21Var, dt7Var, tm5Var2, 2);
                        ra3Var.k0(objO);
                    } else {
                        i7 = 2;
                    }
                    lu4 lu4VarK = ze9.k(u58.c(lu4VarP, nx4Var, null, null, (x83) objO, 508), f2, 0.0f, i7);
                    a30 a30Var = ro3.f0;
                    is isVar = i18.a;
                    f96 f96VarA = e96.a(isVar, a30Var, ra3Var, 48);
                    int iHashCode3 = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL3 = ra3Var.l();
                    lu4 lu4VarD3 = x29.d(ra3Var, lu4VarK);
                    ra3Var.e0();
                    if (ra3Var.S) {
                        ra3Var.k(e04Var);
                    } else {
                        ra3Var.n0();
                    }
                    t58.e(xj1Var2, ra3Var, f96VarA);
                    t58.e(xj1Var3, ra3Var, qk5VarL3);
                    hi0.r(iHashCode3, ra3Var, xj1Var4, ra3Var);
                    t58.e(xj1Var6, ra3Var, lu4VarD3);
                    if (m69.c(k21Var)) {
                        ra3Var.a0(638076362);
                        objO5 = ra3Var.O();
                        if (objO5 == lo8Var) {
                            objO5 = new p75(27);
                            ra3Var.k0(objO5);
                        }
                        i8 = i17;
                        i10 = 3;
                        i11 = 3128;
                        qz6Var3 = qz6VarB2;
                        qz6Var = qz6VarB3;
                        yp5Var2 = yp5Var;
                        ra3Var2 = ra3Var;
                        qz6Var2 = qz6VarB;
                        k21Var2 = k21Var;
                        lp5.a(k21Var2, (z83) objO5, null, i29.c(-1818877535, new o93() { // from class: qn5
                            @Override // defpackage.o93
                            public final Object h(Object obj, Object obj2, Object obj3) {
                                k21 k21Var3 = (k21) obj;
                                ra3 ra3Var5 = (ra3) obj2;
                                int iIntValue = ((Integer) obj3).intValue();
                                k21Var3.getClass();
                                if ((iIntValue & 6) == 0) {
                                    iIntValue |= (iIntValue & 8) == 0 ? ra3Var5.f(k21Var3) : ra3Var5.h(k21Var3) ? 4 : 2;
                                }
                                if (ra3Var5.R(iIntValue & 1, (iIntValue & 19) != 18)) {
                                    lu4 lu4VarM2 = ze9.m(iu4.b, 0.0f, 0.0f, 16.0f, 0.0f, 11);
                                    long j2 = ((ef1) qz6VarB.getValue()).a;
                                    long j3 = ((ef1) qz6VarB2.getValue()).a;
                                    long j4 = ((ef1) qz6VarB3.getValue()).a;
                                    g77 g77Var2 = k21.h1;
                                    sg9.c(lu4VarM2, i2, z, k21Var3, yp5Var, ao5Var, j2, j3, j4, ra3Var5, ((iIntValue << 9) & 7168) | 266240);
                                } else {
                                    ra3Var5.U();
                                }
                                return mm7.a;
                            }
                        }, ra3Var), ra3Var2, 3128 | i8, 4);
                        i9 = 0;
                        ra3Var2.p(false);
                    } else {
                        k21Var2 = k21Var;
                        yp5Var2 = yp5Var;
                        i8 = i17;
                        ra3Var2 = ra3Var;
                        qz6Var = qz6VarB3;
                        qz6Var2 = qz6VarB;
                        qz6Var3 = qz6VarB2;
                        i9 = 0;
                        i10 = 3;
                        i11 = 3128;
                        ra3Var2.a0(-1693857099);
                        ra3Var2.p(false);
                    }
                    if (m69.c(k21Var2)) {
                        i12 = 5;
                    } else {
                        i12 = i10;
                    }
                    lu4 lu4VarB = g96.b(qq3.a(pq3Var, iu4Var2, i9), 1.0f);
                    int i18 = k21Var2.j0;
                    if (yp5Var2 != null) {
                        str = yp5Var2.g;
                    } else {
                        str = null;
                    }
                    if (yp5Var2 != null) {
                        str2 = yp5Var2.h;
                    } else {
                        str2 = null;
                    }
                    ze9.e(lu4VarB, i12, i18, 1, str, str2, i, ((ef1) qz6Var2.getValue()).a, ((ef1) qz6Var3.getValue()).a, ra3Var2, ((r6 >> 9) & 3670016) | 3072);
                    if (m69.c(k21Var2) || !k21Var2.r0) {
                        iu4Var = iu4Var2;
                        ra3Var2.a0(-1692478219);
                        ra3Var2.p(false);
                    } else {
                        ra3Var2.a0(638117711);
                        iu4Var = iu4Var2;
                        gt9.a(yp5Var2 != null ? yp5Var2.d : false, 5, 2.1f, 1.5f, ((ef1) qz6Var3.getValue()).a, nt6.i(qq3.a(pq3Var, ze9.m(iu4Var2, 16.0f, 0.0f, 0.0f, 0.0f, 14), 0), 24.0f), 0, false, 0.0f, 0.0f, null, ra3Var2, 224688, 0, 7936);
                        ra3Var2.p(false);
                    }
                    ra3Var2.p(true);
                    lu4 lu4VarF = nt6.f(iu4Var, 48.0f, Float.NaN);
                    if (yp5Var2 != null) {
                        z6 = yp5Var2.d;
                    } else {
                        z6 = false;
                    }
                    int i19 = r6 << 3;
                    final qz6 qz6Var4 = qz6Var2;
                    ra3Var3 = ra3Var2;
                    be9.c(lu4VarF, k21Var, cp5Var, z6, f2, ((ef1) qz6Var2.getValue()).a, ((ef1) qz6Var3.getValue()).a, ra3Var3, (i19 & 896) | (i19 & 112) | 582 | ((i16 >> 12) & 57344));
                    lu4 lu4VarC2 = nt6.c(nt6.e(iu4Var, st6.m * 1.2f), 1.0f);
                    float f5 = gn1.a;
                    lu4 lu4VarC3 = d2a.c(lu4VarC2, 2);
                    f96 f96VarA2 = e96.a(isVar, a30Var, ra3Var3, 48);
                    int iHashCode4 = Long.hashCode(ra3Var3.T);
                    qk5 qk5VarL4 = ra3Var3.l();
                    lu4 lu4VarD4 = x29.d(ra3Var3, lu4VarC3);
                    ra3Var3.e0();
                    if (ra3Var3.S) {
                        ra3Var3.k(e04Var);
                    } else {
                        ra3Var3.n0();
                    }
                    t58.e(xj1Var2, ra3Var3, f96VarA2);
                    t58.e(xj1Var3, ra3Var3, qk5VarL4);
                    hi0.r(iHashCode4, ra3Var3, xj1Var4, ra3Var3);
                    t58.e(xj1Var6, ra3Var3, lu4VarD4);
                    objO2 = ra3Var3.O();
                    if (objO2 == lo8Var) {
                        objO2 = new p75(28);
                        ra3Var3.k0(objO2);
                    }
                    tm5Var3 = tm5Var;
                    final int i20 = 0;
                    int i21 = i11 | i8;
                    lp5.a(k21Var, (z83) objO2, g96.b(iu4Var, 1.0f), i29.c(-1063490883, new o93() { // from class: rn5
                        @Override // defpackage.o93
                        public final Object h(Object obj, Object obj2, Object obj3) {
                            an5 an5Var;
                            int i22 = i20;
                            mm7 mm7Var = mm7.a;
                            iu4 iu4Var3 = iu4.b;
                            qz6 qz6Var5 = qz6Var4;
                            tm5 tm5Var4 = tm5Var3;
                            switch (i22) {
                                case 0:
                                    k21 k21Var3 = (k21) obj;
                                    ra3 ra3Var5 = (ra3) obj2;
                                    int iIntValue = ((Integer) obj3).intValue();
                                    k21Var3.getClass();
                                    if ((iIntValue & 6) == 0) {
                                        iIntValue |= (iIntValue & 8) == 0 ? ra3Var5.f(k21Var3) : ra3Var5.h(k21Var3) ? 4 : 2;
                                    }
                                    if (!ra3Var5.R(iIntValue & 1, (iIntValue & 19) != 18)) {
                                        ra3Var5.U();
                                    } else {
                                        lu4 lu4VarC4 = nt6.c(iu4Var3, 1.0f);
                                        an5Var = tm5Var4 != null ? tm5Var4.f : null;
                                        long j2 = ((ef1) qz6Var5.getValue()).a;
                                        g77 g77Var2 = k21.h1;
                                        ed9.a(lu4VarC4, k21Var3, an5Var, j2, ra3Var5, ((iIntValue << 3) & 112) | 582);
                                    }
                                    break;
                                default:
                                    k21 k21Var4 = (k21) obj;
                                    ra3 ra3Var6 = (ra3) obj2;
                                    int iIntValue2 = ((Integer) obj3).intValue();
                                    k21Var4.getClass();
                                    if ((iIntValue2 & 6) == 0) {
                                        iIntValue2 |= (iIntValue2 & 8) == 0 ? ra3Var6.f(k21Var4) : ra3Var6.h(k21Var4) ? 4 : 2;
                                    }
                                    if (!ra3Var6.R(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                                        ra3Var6.U();
                                    } else {
                                        int i23 = iIntValue2;
                                        lu4 lu4VarC5 = nt6.c(iu4Var3, 1.0f);
                                        an5Var = tm5Var4 != null ? tm5Var4.g : null;
                                        long j3 = ((ef1) qz6Var5.getValue()).a;
                                        g77 g77Var3 = k21.h1;
                                        ed9.a(lu4VarC5, k21Var4, an5Var, j3, ra3Var6, ((i23 << 3) & 112) | 582);
                                    }
                                    break;
                            }
                            return mm7Var;
                        }
                    }, ra3Var3), ra3Var3, i21, 0);
                    objO3 = ra3Var3.O();
                    if (objO3 == lo8Var) {
                        objO3 = new p75(29);
                        ra3Var3.k0(objO3);
                    }
                    ra3Var4 = ra3Var3;
                    lp5.a(k21Var, (z83) objO3, null, i29.c(-764654284, new on5(i2, yp5Var, tm5Var3, qz6Var3, qz6Var, z83Var, 1), ra3Var3), ra3Var4, i21, 4);
                    objO4 = ra3Var4.O();
                    if (objO4 == lo8Var) {
                        objO4 = new sn5(0);
                        ra3Var4.k0(objO4);
                    }
                    final int i22 = 1;
                    lp5.a(k21Var, (z83) objO4, g96.b(iu4Var, 1.0f), i29.c(-1031704075, new o93() { // from class: rn5
                        @Override // defpackage.o93
                        public final Object h(Object obj, Object obj2, Object obj3) {
                            an5 an5Var;
                            int i23 = i22;
                            mm7 mm7Var = mm7.a;
                            iu4 iu4Var3 = iu4.b;
                            qz6 qz6Var5 = qz6Var4;
                            tm5 tm5Var4 = tm5Var3;
                            switch (i23) {
                                case 0:
                                    k21 k21Var3 = (k21) obj;
                                    ra3 ra3Var5 = (ra3) obj2;
                                    int iIntValue = ((Integer) obj3).intValue();
                                    k21Var3.getClass();
                                    if ((iIntValue & 6) == 0) {
                                        iIntValue |= (iIntValue & 8) == 0 ? ra3Var5.f(k21Var3) : ra3Var5.h(k21Var3) ? 4 : 2;
                                    }
                                    if (!ra3Var5.R(iIntValue & 1, (iIntValue & 19) != 18)) {
                                        ra3Var5.U();
                                    } else {
                                        lu4 lu4VarC4 = nt6.c(iu4Var3, 1.0f);
                                        an5Var = tm5Var4 != null ? tm5Var4.f : null;
                                        long j2 = ((ef1) qz6Var5.getValue()).a;
                                        g77 g77Var2 = k21.h1;
                                        ed9.a(lu4VarC4, k21Var3, an5Var, j2, ra3Var5, ((iIntValue << 3) & 112) | 582);
                                    }
                                    break;
                                default:
                                    k21 k21Var4 = (k21) obj;
                                    ra3 ra3Var6 = (ra3) obj2;
                                    int iIntValue2 = ((Integer) obj3).intValue();
                                    k21Var4.getClass();
                                    if ((iIntValue2 & 6) == 0) {
                                        iIntValue2 |= (iIntValue2 & 8) == 0 ? ra3Var6.f(k21Var4) : ra3Var6.h(k21Var4) ? 4 : 2;
                                    }
                                    if (!ra3Var6.R(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                                        ra3Var6.U();
                                    } else {
                                        int i24 = iIntValue2;
                                        lu4 lu4VarC5 = nt6.c(iu4Var3, 1.0f);
                                        an5Var = tm5Var4 != null ? tm5Var4.g : null;
                                        long j3 = ((ef1) qz6Var5.getValue()).a;
                                        g77 g77Var3 = k21.h1;
                                        ed9.a(lu4VarC5, k21Var4, an5Var, j3, ra3Var6, ((i24 << 3) & 112) | 582);
                                    }
                                    break;
                            }
                            return mm7Var;
                        }
                    }, ra3Var4), ra3Var4, i21, 0);
                    uq1.s(ra3Var4, true, true, true);
                } else {
                    tm5Var2 = tm5Var;
                }
                z4 = false;
                z5 = zH | z4;
                objO = ra3Var.O();
                if (z5) {
                    i7 = 2;
                    objO = new nn5(k21Var, dt7Var, tm5Var2, 2);
                    ra3Var.k0(objO);
                } else {
                    i7 = 2;
                    objO = new nn5(k21Var, dt7Var, tm5Var2, 2);
                    ra3Var.k0(objO);
                }
                lu4 lu4VarK2 = ze9.k(u58.c(lu4VarP, nx4Var, null, null, (x83) objO, 508), f2, 0.0f, i7);
                a30 a30Var2 = ro3.f0;
                is isVar2 = i18.a;
                f96 f96VarA3 = e96.a(isVar2, a30Var2, ra3Var, 48);
                int iHashCode5 = Long.hashCode(ra3Var.T);
                qk5 qk5VarL5 = ra3Var.l();
                lu4 lu4VarD5 = x29.d(ra3Var, lu4VarK2);
                ra3Var.e0();
                if (ra3Var.S) {
                    ra3Var.k(e04Var);
                } else {
                    ra3Var.n0();
                }
                t58.e(xj1Var2, ra3Var, f96VarA3);
                t58.e(xj1Var3, ra3Var, qk5VarL5);
                hi0.r(iHashCode5, ra3Var, xj1Var4, ra3Var);
                t58.e(xj1Var6, ra3Var, lu4VarD5);
                if (m69.c(k21Var)) {
                    ra3Var.a0(638076362);
                    objO5 = ra3Var.O();
                    if (objO5 == lo8Var) {
                        objO5 = new p75(27);
                        ra3Var.k0(objO5);
                    }
                    i8 = i17;
                    i10 = 3;
                    i11 = 3128;
                    qz6Var3 = qz6VarB2;
                    qz6Var = qz6VarB3;
                    yp5Var2 = yp5Var;
                    ra3Var2 = ra3Var;
                    qz6Var2 = qz6VarB;
                    k21Var2 = k21Var;
                    lp5.a(k21Var2, (z83) objO5, null, i29.c(-1818877535, new o93() { // from class: qn5
                        @Override // defpackage.o93
                        public final Object h(Object obj, Object obj2, Object obj3) {
                            k21 k21Var3 = (k21) obj;
                            ra3 ra3Var5 = (ra3) obj2;
                            int iIntValue = ((Integer) obj3).intValue();
                            k21Var3.getClass();
                            if ((iIntValue & 6) == 0) {
                                iIntValue |= (iIntValue & 8) == 0 ? ra3Var5.f(k21Var3) : ra3Var5.h(k21Var3) ? 4 : 2;
                            }
                            if (ra3Var5.R(iIntValue & 1, (iIntValue & 19) != 18)) {
                                lu4 lu4VarM2 = ze9.m(iu4.b, 0.0f, 0.0f, 16.0f, 0.0f, 11);
                                long j2 = ((ef1) qz6VarB.getValue()).a;
                                long j3 = ((ef1) qz6VarB2.getValue()).a;
                                long j4 = ((ef1) qz6VarB3.getValue()).a;
                                g77 g77Var2 = k21.h1;
                                sg9.c(lu4VarM2, i2, z, k21Var3, yp5Var, ao5Var, j2, j3, j4, ra3Var5, ((iIntValue << 9) & 7168) | 266240);
                            } else {
                                ra3Var5.U();
                            }
                            return mm7.a;
                        }
                    }, ra3Var), ra3Var2, 3128 | i8, 4);
                    i9 = 0;
                    ra3Var2.p(false);
                } else {
                    k21Var2 = k21Var;
                    yp5Var2 = yp5Var;
                    i8 = i17;
                    ra3Var2 = ra3Var;
                    qz6Var = qz6VarB3;
                    qz6Var2 = qz6VarB;
                    qz6Var3 = qz6VarB2;
                    i9 = 0;
                    i10 = 3;
                    i11 = 3128;
                    ra3Var2.a0(-1693857099);
                    ra3Var2.p(false);
                }
                if (m69.c(k21Var2)) {
                    i12 = i10;
                } else {
                    i12 = 5;
                }
                lu4 lu4VarB2 = g96.b(qq3.a(pq3Var, iu4Var2, i9), 1.0f);
                int i110 = k21Var2.j0;
                if (yp5Var2 != null) {
                    str = yp5Var2.g;
                } else {
                    str = null;
                }
                if (yp5Var2 != null) {
                    str2 = yp5Var2.h;
                } else {
                    str2 = null;
                }
                ze9.e(lu4VarB2, i12, i110, 1, str, str2, i, ((ef1) qz6Var2.getValue()).a, ((ef1) qz6Var3.getValue()).a, ra3Var2, ((r6 >> 9) & 3670016) | 3072);
                if (m69.c(k21Var2)) {
                    iu4Var = iu4Var2;
                    ra3Var2.a0(-1692478219);
                    ra3Var2.p(false);
                } else {
                    iu4Var = iu4Var2;
                    ra3Var2.a0(-1692478219);
                    ra3Var2.p(false);
                }
                ra3Var2.p(true);
                lu4 lu4VarF2 = nt6.f(iu4Var, 48.0f, Float.NaN);
                if (yp5Var2 != null) {
                    z6 = yp5Var2.d;
                } else {
                    z6 = false;
                }
                int i111 = r6 << 3;
                final qz6 qz6Var5 = qz6Var2;
                ra3Var3 = ra3Var2;
                be9.c(lu4VarF2, k21Var, cp5Var, z6, f2, ((ef1) qz6Var2.getValue()).a, ((ef1) qz6Var3.getValue()).a, ra3Var3, (i111 & 896) | (i111 & 112) | 582 | ((i16 >> 12) & 57344));
                lu4 lu4VarC4 = nt6.c(nt6.e(iu4Var, st6.m * 1.2f), 1.0f);
                float f6 = gn1.a;
                lu4 lu4VarC5 = d2a.c(lu4VarC4, 2);
                f96 f96VarA4 = e96.a(isVar2, a30Var2, ra3Var3, 48);
                int iHashCode6 = Long.hashCode(ra3Var3.T);
                qk5 qk5VarL6 = ra3Var3.l();
                lu4 lu4VarD6 = x29.d(ra3Var3, lu4VarC5);
                ra3Var3.e0();
                if (ra3Var3.S) {
                    ra3Var3.k(e04Var);
                } else {
                    ra3Var3.n0();
                }
                t58.e(xj1Var2, ra3Var3, f96VarA4);
                t58.e(xj1Var3, ra3Var3, qk5VarL6);
                hi0.r(iHashCode6, ra3Var3, xj1Var4, ra3Var3);
                t58.e(xj1Var6, ra3Var3, lu4VarD6);
                objO2 = ra3Var3.O();
                if (objO2 == lo8Var) {
                    objO2 = new p75(28);
                    ra3Var3.k0(objO2);
                }
                tm5Var3 = tm5Var;
                final int i23 = 0;
                int i24 = i11 | i8;
                lp5.a(k21Var, (z83) objO2, g96.b(iu4Var, 1.0f), i29.c(-1063490883, new o93() { // from class: rn5
                    @Override // defpackage.o93
                    public final Object h(Object obj, Object obj2, Object obj3) {
                        an5 an5Var;
                        int i25 = i23;
                        mm7 mm7Var = mm7.a;
                        iu4 iu4Var3 = iu4.b;
                        qz6 qz6Var6 = qz6Var5;
                        tm5 tm5Var4 = tm5Var3;
                        switch (i25) {
                            case 0:
                                k21 k21Var3 = (k21) obj;
                                ra3 ra3Var5 = (ra3) obj2;
                                int iIntValue = ((Integer) obj3).intValue();
                                k21Var3.getClass();
                                if ((iIntValue & 6) == 0) {
                                    iIntValue |= (iIntValue & 8) == 0 ? ra3Var5.f(k21Var3) : ra3Var5.h(k21Var3) ? 4 : 2;
                                }
                                if (!ra3Var5.R(iIntValue & 1, (iIntValue & 19) != 18)) {
                                    ra3Var5.U();
                                } else {
                                    lu4 lu4VarC6 = nt6.c(iu4Var3, 1.0f);
                                    an5Var = tm5Var4 != null ? tm5Var4.f : null;
                                    long j2 = ((ef1) qz6Var6.getValue()).a;
                                    g77 g77Var2 = k21.h1;
                                    ed9.a(lu4VarC6, k21Var3, an5Var, j2, ra3Var5, ((iIntValue << 3) & 112) | 582);
                                }
                                break;
                            default:
                                k21 k21Var4 = (k21) obj;
                                ra3 ra3Var6 = (ra3) obj2;
                                int iIntValue2 = ((Integer) obj3).intValue();
                                k21Var4.getClass();
                                if ((iIntValue2 & 6) == 0) {
                                    iIntValue2 |= (iIntValue2 & 8) == 0 ? ra3Var6.f(k21Var4) : ra3Var6.h(k21Var4) ? 4 : 2;
                                }
                                if (!ra3Var6.R(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                                    ra3Var6.U();
                                } else {
                                    int i26 = iIntValue2;
                                    lu4 lu4VarC7 = nt6.c(iu4Var3, 1.0f);
                                    an5Var = tm5Var4 != null ? tm5Var4.g : null;
                                    long j3 = ((ef1) qz6Var6.getValue()).a;
                                    g77 g77Var3 = k21.h1;
                                    ed9.a(lu4VarC7, k21Var4, an5Var, j3, ra3Var6, ((i26 << 3) & 112) | 582);
                                }
                                break;
                        }
                        return mm7Var;
                    }
                }, ra3Var3), ra3Var3, i24, 0);
                objO3 = ra3Var3.O();
                if (objO3 == lo8Var) {
                    objO3 = new p75(29);
                    ra3Var3.k0(objO3);
                }
                ra3Var4 = ra3Var3;
                lp5.a(k21Var, (z83) objO3, null, i29.c(-764654284, new on5(i2, yp5Var, tm5Var3, qz6Var3, qz6Var, z83Var, 1), ra3Var3), ra3Var4, i24, 4);
                objO4 = ra3Var4.O();
                if (objO4 == lo8Var) {
                    objO4 = new sn5(0);
                    ra3Var4.k0(objO4);
                }
                final int i25 = 1;
                lp5.a(k21Var, (z83) objO4, g96.b(iu4Var, 1.0f), i29.c(-1031704075, new o93() { // from class: rn5
                    @Override // defpackage.o93
                    public final Object h(Object obj, Object obj2, Object obj3) {
                        an5 an5Var;
                        int i26 = i25;
                        mm7 mm7Var = mm7.a;
                        iu4 iu4Var3 = iu4.b;
                        qz6 qz6Var6 = qz6Var5;
                        tm5 tm5Var4 = tm5Var3;
                        switch (i26) {
                            case 0:
                                k21 k21Var3 = (k21) obj;
                                ra3 ra3Var5 = (ra3) obj2;
                                int iIntValue = ((Integer) obj3).intValue();
                                k21Var3.getClass();
                                if ((iIntValue & 6) == 0) {
                                    iIntValue |= (iIntValue & 8) == 0 ? ra3Var5.f(k21Var3) : ra3Var5.h(k21Var3) ? 4 : 2;
                                }
                                if (!ra3Var5.R(iIntValue & 1, (iIntValue & 19) != 18)) {
                                    ra3Var5.U();
                                } else {
                                    lu4 lu4VarC6 = nt6.c(iu4Var3, 1.0f);
                                    an5Var = tm5Var4 != null ? tm5Var4.f : null;
                                    long j2 = ((ef1) qz6Var6.getValue()).a;
                                    g77 g77Var2 = k21.h1;
                                    ed9.a(lu4VarC6, k21Var3, an5Var, j2, ra3Var5, ((iIntValue << 3) & 112) | 582);
                                }
                                break;
                            default:
                                k21 k21Var4 = (k21) obj;
                                ra3 ra3Var6 = (ra3) obj2;
                                int iIntValue2 = ((Integer) obj3).intValue();
                                k21Var4.getClass();
                                if ((iIntValue2 & 6) == 0) {
                                    iIntValue2 |= (iIntValue2 & 8) == 0 ? ra3Var6.f(k21Var4) : ra3Var6.h(k21Var4) ? 4 : 2;
                                }
                                if (!ra3Var6.R(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                                    ra3Var6.U();
                                } else {
                                    int i27 = iIntValue2;
                                    lu4 lu4VarC7 = nt6.c(iu4Var3, 1.0f);
                                    an5Var = tm5Var4 != null ? tm5Var4.g : null;
                                    long j3 = ((ef1) qz6Var6.getValue()).a;
                                    g77 g77Var3 = k21.h1;
                                    ed9.a(lu4VarC7, k21Var4, an5Var, j3, ra3Var6, ((i27 << 3) & 112) | 582);
                                }
                                break;
                        }
                        return mm7Var;
                    }
                }, ra3Var4), ra3Var4, i24, 0);
                uq1.s(ra3Var4, true, true, true);
            } else {
                tm5Var2 = tm5Var;
            }
            z4 = true;
            z5 = zH | z4;
            objO = ra3Var.O();
            if (z5) {
                i7 = 2;
                objO = new nn5(k21Var, dt7Var, tm5Var2, 2);
                ra3Var.k0(objO);
            } else {
                i7 = 2;
                objO = new nn5(k21Var, dt7Var, tm5Var2, 2);
                ra3Var.k0(objO);
            }
            lu4 lu4VarK3 = ze9.k(u58.c(lu4VarP, nx4Var, null, null, (x83) objO, 508), f2, 0.0f, i7);
            a30 a30Var3 = ro3.f0;
            is isVar3 = i18.a;
            f96 f96VarA5 = e96.a(isVar3, a30Var3, ra3Var, 48);
            int iHashCode7 = Long.hashCode(ra3Var.T);
            qk5 qk5VarL7 = ra3Var.l();
            lu4 lu4VarD7 = x29.d(ra3Var, lu4VarK3);
            ra3Var.e0();
            if (ra3Var.S) {
                ra3Var.k(e04Var);
            } else {
                ra3Var.n0();
            }
            t58.e(xj1Var2, ra3Var, f96VarA5);
            t58.e(xj1Var3, ra3Var, qk5VarL7);
            hi0.r(iHashCode7, ra3Var, xj1Var4, ra3Var);
            t58.e(xj1Var6, ra3Var, lu4VarD7);
            if (m69.c(k21Var)) {
                ra3Var.a0(638076362);
                objO5 = ra3Var.O();
                if (objO5 == lo8Var) {
                    objO5 = new p75(27);
                    ra3Var.k0(objO5);
                }
                i8 = i17;
                i10 = 3;
                i11 = 3128;
                qz6Var3 = qz6VarB2;
                qz6Var = qz6VarB3;
                yp5Var2 = yp5Var;
                ra3Var2 = ra3Var;
                qz6Var2 = qz6VarB;
                k21Var2 = k21Var;
                lp5.a(k21Var2, (z83) objO5, null, i29.c(-1818877535, new o93() { // from class: qn5
                    @Override // defpackage.o93
                    public final Object h(Object obj, Object obj2, Object obj3) {
                        k21 k21Var3 = (k21) obj;
                        ra3 ra3Var5 = (ra3) obj2;
                        int iIntValue = ((Integer) obj3).intValue();
                        k21Var3.getClass();
                        if ((iIntValue & 6) == 0) {
                            iIntValue |= (iIntValue & 8) == 0 ? ra3Var5.f(k21Var3) : ra3Var5.h(k21Var3) ? 4 : 2;
                        }
                        if (ra3Var5.R(iIntValue & 1, (iIntValue & 19) != 18)) {
                            lu4 lu4VarM2 = ze9.m(iu4.b, 0.0f, 0.0f, 16.0f, 0.0f, 11);
                            long j2 = ((ef1) qz6VarB.getValue()).a;
                            long j3 = ((ef1) qz6VarB2.getValue()).a;
                            long j4 = ((ef1) qz6VarB3.getValue()).a;
                            g77 g77Var2 = k21.h1;
                            sg9.c(lu4VarM2, i2, z, k21Var3, yp5Var, ao5Var, j2, j3, j4, ra3Var5, ((iIntValue << 9) & 7168) | 266240);
                        } else {
                            ra3Var5.U();
                        }
                        return mm7.a;
                    }
                }, ra3Var), ra3Var2, 3128 | i8, 4);
                i9 = 0;
                ra3Var2.p(false);
            } else {
                k21Var2 = k21Var;
                yp5Var2 = yp5Var;
                i8 = i17;
                ra3Var2 = ra3Var;
                qz6Var = qz6VarB3;
                qz6Var2 = qz6VarB;
                qz6Var3 = qz6VarB2;
                i9 = 0;
                i10 = 3;
                i11 = 3128;
                ra3Var2.a0(-1693857099);
                ra3Var2.p(false);
            }
            if (m69.c(k21Var2)) {
                i12 = i10;
            } else {
                i12 = 5;
            }
            lu4 lu4VarB3 = g96.b(qq3.a(pq3Var, iu4Var2, i9), 1.0f);
            int i112 = k21Var2.j0;
            if (yp5Var2 != null) {
                str = yp5Var2.g;
            } else {
                str = null;
            }
            if (yp5Var2 != null) {
                str2 = yp5Var2.h;
            } else {
                str2 = null;
            }
            ze9.e(lu4VarB3, i12, i112, 1, str, str2, i, ((ef1) qz6Var2.getValue()).a, ((ef1) qz6Var3.getValue()).a, ra3Var2, ((r6 >> 9) & 3670016) | 3072);
            if (m69.c(k21Var2)) {
                iu4Var = iu4Var2;
                ra3Var2.a0(-1692478219);
                ra3Var2.p(false);
            } else {
                iu4Var = iu4Var2;
                ra3Var2.a0(-1692478219);
                ra3Var2.p(false);
            }
            ra3Var2.p(true);
            lu4 lu4VarF3 = nt6.f(iu4Var, 48.0f, Float.NaN);
            if (yp5Var2 != null) {
                z6 = yp5Var2.d;
            } else {
                z6 = false;
            }
            int i113 = r6 << 3;
            final qz6 qz6Var6 = qz6Var2;
            ra3Var3 = ra3Var2;
            be9.c(lu4VarF3, k21Var, cp5Var, z6, f2, ((ef1) qz6Var2.getValue()).a, ((ef1) qz6Var3.getValue()).a, ra3Var3, (i113 & 896) | (i113 & 112) | 582 | ((i16 >> 12) & 57344));
            lu4 lu4VarC6 = nt6.c(nt6.e(iu4Var, st6.m * 1.2f), 1.0f);
            float f7 = gn1.a;
            lu4 lu4VarC7 = d2a.c(lu4VarC6, 2);
            f96 f96VarA6 = e96.a(isVar3, a30Var3, ra3Var3, 48);
            int iHashCode8 = Long.hashCode(ra3Var3.T);
            qk5 qk5VarL8 = ra3Var3.l();
            lu4 lu4VarD8 = x29.d(ra3Var3, lu4VarC7);
            ra3Var3.e0();
            if (ra3Var3.S) {
                ra3Var3.k(e04Var);
            } else {
                ra3Var3.n0();
            }
            t58.e(xj1Var2, ra3Var3, f96VarA6);
            t58.e(xj1Var3, ra3Var3, qk5VarL8);
            hi0.r(iHashCode8, ra3Var3, xj1Var4, ra3Var3);
            t58.e(xj1Var6, ra3Var3, lu4VarD8);
            objO2 = ra3Var3.O();
            if (objO2 == lo8Var) {
                objO2 = new p75(28);
                ra3Var3.k0(objO2);
            }
            tm5Var3 = tm5Var;
            final int i26 = 0;
            int i27 = i11 | i8;
            lp5.a(k21Var, (z83) objO2, g96.b(iu4Var, 1.0f), i29.c(-1063490883, new o93() { // from class: rn5
                @Override // defpackage.o93
                public final Object h(Object obj, Object obj2, Object obj3) {
                    an5 an5Var;
                    int i28 = i26;
                    mm7 mm7Var = mm7.a;
                    iu4 iu4Var3 = iu4.b;
                    qz6 qz6Var7 = qz6Var6;
                    tm5 tm5Var4 = tm5Var3;
                    switch (i28) {
                        case 0:
                            k21 k21Var3 = (k21) obj;
                            ra3 ra3Var5 = (ra3) obj2;
                            int iIntValue = ((Integer) obj3).intValue();
                            k21Var3.getClass();
                            if ((iIntValue & 6) == 0) {
                                iIntValue |= (iIntValue & 8) == 0 ? ra3Var5.f(k21Var3) : ra3Var5.h(k21Var3) ? 4 : 2;
                            }
                            if (!ra3Var5.R(iIntValue & 1, (iIntValue & 19) != 18)) {
                                ra3Var5.U();
                            } else {
                                lu4 lu4VarC8 = nt6.c(iu4Var3, 1.0f);
                                an5Var = tm5Var4 != null ? tm5Var4.f : null;
                                long j2 = ((ef1) qz6Var7.getValue()).a;
                                g77 g77Var2 = k21.h1;
                                ed9.a(lu4VarC8, k21Var3, an5Var, j2, ra3Var5, ((iIntValue << 3) & 112) | 582);
                            }
                            break;
                        default:
                            k21 k21Var4 = (k21) obj;
                            ra3 ra3Var6 = (ra3) obj2;
                            int iIntValue2 = ((Integer) obj3).intValue();
                            k21Var4.getClass();
                            if ((iIntValue2 & 6) == 0) {
                                iIntValue2 |= (iIntValue2 & 8) == 0 ? ra3Var6.f(k21Var4) : ra3Var6.h(k21Var4) ? 4 : 2;
                            }
                            if (!ra3Var6.R(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                                ra3Var6.U();
                            } else {
                                int i29 = iIntValue2;
                                lu4 lu4VarC9 = nt6.c(iu4Var3, 1.0f);
                                an5Var = tm5Var4 != null ? tm5Var4.g : null;
                                long j3 = ((ef1) qz6Var7.getValue()).a;
                                g77 g77Var3 = k21.h1;
                                ed9.a(lu4VarC9, k21Var4, an5Var, j3, ra3Var6, ((i29 << 3) & 112) | 582);
                            }
                            break;
                    }
                    return mm7Var;
                }
            }, ra3Var3), ra3Var3, i27, 0);
            objO3 = ra3Var3.O();
            if (objO3 == lo8Var) {
                objO3 = new p75(29);
                ra3Var3.k0(objO3);
            }
            ra3Var4 = ra3Var3;
            lp5.a(k21Var, (z83) objO3, null, i29.c(-764654284, new on5(i2, yp5Var, tm5Var3, qz6Var3, qz6Var, z83Var, 1), ra3Var3), ra3Var4, i27, 4);
            objO4 = ra3Var4.O();
            if (objO4 == lo8Var) {
                objO4 = new sn5(0);
                ra3Var4.k0(objO4);
            }
            final int i28 = 1;
            lp5.a(k21Var, (z83) objO4, g96.b(iu4Var, 1.0f), i29.c(-1031704075, new o93() { // from class: rn5
                @Override // defpackage.o93
                public final Object h(Object obj, Object obj2, Object obj3) {
                    an5 an5Var;
                    int i29 = i28;
                    mm7 mm7Var = mm7.a;
                    iu4 iu4Var3 = iu4.b;
                    qz6 qz6Var7 = qz6Var6;
                    tm5 tm5Var4 = tm5Var3;
                    switch (i29) {
                        case 0:
                            k21 k21Var3 = (k21) obj;
                            ra3 ra3Var5 = (ra3) obj2;
                            int iIntValue = ((Integer) obj3).intValue();
                            k21Var3.getClass();
                            if ((iIntValue & 6) == 0) {
                                iIntValue |= (iIntValue & 8) == 0 ? ra3Var5.f(k21Var3) : ra3Var5.h(k21Var3) ? 4 : 2;
                            }
                            if (!ra3Var5.R(iIntValue & 1, (iIntValue & 19) != 18)) {
                                ra3Var5.U();
                            } else {
                                lu4 lu4VarC8 = nt6.c(iu4Var3, 1.0f);
                                an5Var = tm5Var4 != null ? tm5Var4.f : null;
                                long j2 = ((ef1) qz6Var7.getValue()).a;
                                g77 g77Var2 = k21.h1;
                                ed9.a(lu4VarC8, k21Var3, an5Var, j2, ra3Var5, ((iIntValue << 3) & 112) | 582);
                            }
                            break;
                        default:
                            k21 k21Var4 = (k21) obj;
                            ra3 ra3Var6 = (ra3) obj2;
                            int iIntValue2 = ((Integer) obj3).intValue();
                            k21Var4.getClass();
                            if ((iIntValue2 & 6) == 0) {
                                iIntValue2 |= (iIntValue2 & 8) == 0 ? ra3Var6.f(k21Var4) : ra3Var6.h(k21Var4) ? 4 : 2;
                            }
                            if (!ra3Var6.R(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                                ra3Var6.U();
                            } else {
                                int i210 = iIntValue2;
                                lu4 lu4VarC9 = nt6.c(iu4Var3, 1.0f);
                                an5Var = tm5Var4 != null ? tm5Var4.g : null;
                                long j3 = ((ef1) qz6Var7.getValue()).a;
                                g77 g77Var3 = k21.h1;
                                ed9.a(lu4VarC9, k21Var4, an5Var, j3, ra3Var6, ((i210 << 3) & 112) | 582);
                            }
                            break;
                    }
                    return mm7Var;
                }
            }, ra3Var4), ra3Var4, i27, 0);
            uq1.s(ra3Var4, true, true, true);
        } else {
            ra3Var4.U();
        }
        m16 m16VarT = ra3Var4.t();
        if (m16VarT != null) {
            final tm5 tm5Var4 = tm5Var3;
            m16VarT.d = new n93() { // from class: tn5
                @Override // defpackage.n93
                public final Object k(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iJ = hv9.j(i3 | 1);
                    int iJ2 = hv9.j(i4);
                    yd9.b(k21Var, cp5Var, tm5Var4, yp5Var, ao5Var, zn5Var, z, f, f2, i, i2, z83Var, (ra3) obj, iJ, iJ2);
                    return mm7.a;
                }
            };
        }
    }

    public static final kt3 c() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.Download", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5Var = new bj5(0);
        bj5Var.j(16.59f, 9.0f);
        bj5Var.f(15.0f);
        bj5Var.n(4.0f);
        bj5Var.e(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        bj5Var.g(-4.0f);
        bj5Var.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        bj5Var.o(5.0f);
        bj5Var.f(7.41f);
        bj5Var.e(-0.89f, 0.0f, -1.34f, 1.08f, -0.71f, 1.71f);
        bj5Var.i(4.59f, 4.59f);
        bj5Var.e(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        bj5Var.i(4.59f, -4.59f);
        bj5Var.e(0.63f, -0.63f, 0.19f, -1.71f, -0.7f, -1.71f);
        bj5Var.c();
        bj5Var.j(5.0f, 19.0f);
        bj5Var.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        bj5Var.g(12.0f);
        bj5Var.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        bj5Var.m(-0.45f, -1.0f, -1.0f, -1.0f);
        bj5Var.f(6.0f);
        bj5Var.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        bj5Var.c();
        jt3.a(jt3Var, bj5Var.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }
}
