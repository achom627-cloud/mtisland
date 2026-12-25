package defpackage;

import android.content.res.Resources;
import com.pryshedko.mtisland.utils.shizuku.ShadeBlockUserService;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class f9a {
    public static final void a(final zg5 zg5Var, final boolean z, final String str, final hd7 hd7Var, final long j, final float f, final boolean z2, final o9 o9Var, ra3 ra3Var, final int i) {
        int i2;
        ra3 ra3Var2;
        int i3;
        ks ksVar;
        ra3Var.c0(-741693571);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? ra3Var.f(zg5Var) : ra3Var.h(zg5Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ra3Var.g(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= ra3Var.f(str) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= ra3Var.f(hd7Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= ra3Var.e(j) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= ra3Var.c(f) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND;
        }
        if ((1572864 & i) == 0) {
            i2 |= ra3Var.g(z2) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i2 |= ra3Var.f(o9Var) ? 8388608 : 4194304;
        }
        if (ra3Var.R(i2 & 1, (4793491 & i2) != 4793490)) {
            dc2 dc2Var = (dc2) ra3Var.j(ol1.h);
            wc7 wc7VarC = caa.c(ra3Var);
            float fP = dc2Var.P(hd7Var.a.b) * 1.25f;
            boolean zF = ((i2 & 7168) == 2048) | ra3Var.f(wc7VarC) | ra3Var.f(dc2Var);
            Object objO = ra3Var.O();
            if (zF || objO == wk1.a) {
                i3 = i2;
                objO = new ch2(dc2Var.A0((int) (wc7.a(wc7VarC, "\u2003\u2002 ", hd7Var, 1, 0L, 996).c >> 32)));
                ra3Var.k0(objO);
            } else {
                i3 = i2;
            }
            ch2 ch2Var = new ch2((((ch2) objO).U - fP) - (0.083333336f * fP));
            ch2 ch2Var2 = new ch2(2.0f);
            if (ch2Var.compareTo(ch2Var2) < 0) {
                ch2Var = ch2Var2;
            }
            iu4 iu4Var = iu4.b;
            lu4 lu4VarB = nt6.b(z2 ? nt6.c(iu4Var, 1.0f) : iu4Var, 1.0f);
            float f2 = ch2Var.U;
            ch2 ch2Var3 = new ch2(f - f2);
            ch2 ch2Var4 = new ch2(0.0f);
            if (ch2Var3.compareTo(ch2Var4) < 0) {
                ch2Var3 = ch2Var4;
            }
            lu4 lu4VarM = ze9.m(lu4VarB, f, 0.0f, ch2Var3.U, 0.0f, 10);
            a30 a30Var = ro3.f0;
            if (oz3.d(o9Var, ro3.Y)) {
                ksVar = i18.a;
            } else {
                ksVar = oz3.d(o9Var, ro3.a0) ? i18.b : i18.d;
            }
            f96 f96VarA = e96.a(ksVar, a30Var, ra3Var, 48);
            int iHashCode = Long.hashCode(ra3Var.T);
            qk5 qk5VarL = ra3Var.l();
            lu4 lu4VarD = x29.d(ra3Var, lu4VarM);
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
            t58.e(xj1Var, ra3Var, f96VarA);
            xj1 xj1Var2 = m7a.Z;
            t58.e(xj1Var2, ra3Var, qk5VarL);
            Integer numValueOf = Integer.valueOf(iHashCode);
            xj1 xj1Var3 = m7a.b0;
            t58.e(xj1Var3, ra3Var, numValueOf);
            t58.d(ra3Var);
            xj1 xj1Var4 = m7a.Y;
            t58.e(xj1Var4, ra3Var, lu4VarD);
            ra3Var2 = ra3Var;
            uq3.b(zg5Var, null, nt6.i(iu4Var, fP), z ? j : ef1.j, ra3Var2, (i3 & 14) | 56, 0);
            k74 k74Var = new k74(1.0f, false);
            sn4 sn4VarD = o70.d(ro3.V, false);
            int iHashCode2 = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL2 = ra3Var2.l();
            lu4 lu4VarD2 = x29.d(ra3Var2, k74Var);
            ra3Var2.e0();
            if (ra3Var2.S) {
                ra3Var2.k(e04Var);
            } else {
                ra3Var2.n0();
            }
            t58.e(xj1Var, ra3Var2, sn4VarD);
            t58.e(xj1Var2, ra3Var2, qk5VarL2);
            hi0.r(iHashCode2, ra3Var2, xj1Var3, ra3Var2);
            t58.e(xj1Var4, ra3Var2, lu4VarD2);
            int i4 = i3 >> 6;
            b(str, hd7Var, j, f2, false, 0, false, false, ra3Var2, (i4 & 14) | 24576 | (i4 & 112) | (i4 & 896), 224);
            ra3Var2.p(true);
            ra3Var2.p(true);
        } else {
            ra3Var2 = ra3Var;
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new n93() { // from class: k97
                @Override // defpackage.n93
                public final Object k(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    f9a.a(zg5Var, z, str, hd7Var, j, f, z2, o9Var, (ra3) obj, hv9.j(i | 1));
                    return mm7.a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x012e  */
    /* JADX WARN: Code duplicated, block: B:107:0x0141  */
    /* JADX WARN: Code duplicated, block: B:110:0x0175  */
    /* JADX WARN: Code duplicated, block: B:113:0x017c  */
    /* JADX WARN: Code duplicated, block: B:116:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:119:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:121:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:67:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:68:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:72:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:76:0x00db  */
    /* JADX WARN: Code duplicated, block: B:86:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:88:0x0102  */
    /* JADX WARN: Code duplicated, block: B:89:0x0106  */
    /* JADX WARN: Code duplicated, block: B:91:0x010b  */
    /* JADX WARN: Code duplicated, block: B:93:0x010f  */
    /* JADX WARN: Code duplicated, block: B:95:0x0114  */
    /* JADX WARN: Code duplicated, block: B:98:0x0123  */
    /* JADX WARN: Code duplicated, block: B:99:0x0126  */
    public static final void b(final String str, final hd7 hd7Var, final long j, final float f, final boolean z, int i, boolean z2, boolean z3, ra3 ra3Var, final int i2, final int i3) {
        int i4;
        int i5;
        final boolean z4;
        int i6;
        final boolean z5;
        int i7;
        int i8;
        boolean z6;
        final int i9;
        final boolean z7;
        final boolean z8;
        m16 m16VarT;
        int i10;
        int i11;
        final int i12;
        wc7 wc7VarC;
        boolean z9;
        boolean zF;
        Object objO;
        ch2 ch2Var;
        ch2 ch2Var2;
        lu4 lu4VarC;
        int i13;
        str.getClass();
        ra3Var.c0(-523191633);
        if ((i2 & 6) == 0) {
            i4 = (ra3Var.f(str) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= ra3Var.f(hd7Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= ra3Var.e(j) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= ra3Var.c(f) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i4 |= ra3Var.g(z) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            if ((i3 & 32) == 0) {
                i5 = i;
                if (ra3Var.d(i5)) {
                    i13 = 131072;
                }
                i4 |= i13;
            } else {
                i5 = i;
            }
            i13 = ShadeBlockUserService.DISABLE_EXPAND;
            i4 |= i13;
        } else {
            i5 = i;
        }
        int i14 = i3 & 64;
        if (i14 == 0) {
            if ((1572864 & i2) == 0) {
                z4 = z2;
                i4 |= ra3Var.g(z4) ? 1048576 : 524288;
            }
            i6 = i3 & 128;
            if (i6 != 0) {
                i4 |= 12582912;
                z5 = z3;
            } else {
                z5 = z3;
                if ((i2 & 12582912) == 0) {
                    if (ra3Var.g(z5)) {
                        i7 = 8388608;
                    } else {
                        i7 = 4194304;
                    }
                    i4 |= i7;
                }
            }
            i8 = i4;
            if ((i4 & 4793491) != 4793490) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (ra3Var.R(i8 & 1, z6)) {
                ra3Var.W();
                if ((i2 & 1) != 0 || ra3Var.A()) {
                    if ((i3 & 32) != 0) {
                        i11 = i8 & (-458753);
                        i10 = 3;
                    } else {
                        i10 = i5;
                        i11 = i8;
                    }
                    if (i14 != 0) {
                        z4 = true;
                    }
                    if (i6 != 0) {
                        z5 = true;
                    } else {
                        z5 = z5;
                    }
                    i12 = i10;
                } else {
                    ra3Var.U();
                    i11 = (i3 & 32) != 0 ? i8 & (-458753) : i8;
                    i12 = i5;
                }
                ra3Var.q();
                wc7VarC = caa.c(ra3Var);
                if ((i11 & 14) == 4) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                zF = z9 | ((i11 & 112) == 32) | ra3Var.f(wc7VarC);
                objO = ra3Var.O();
                if (zF || objO == wk1.a) {
                    objO = Integer.valueOf((int) (wc7.a(wc7VarC, str, hd7Var, 1, 0L, 996).c >> 32));
                    ra3Var.k0(objO);
                }
                final int iIntValue = ((Number) objO).intValue();
                ch2Var = new ch2(f);
                ch2Var2 = new ch2(4.0f);
                if (ch2Var.compareTo(ch2Var2) < 0) {
                    ch2Var = ch2Var2;
                }
                lu4VarC = iu4.b;
                if (z) {
                    lu4VarC = nt6.c(lu4VarC, 1.0f);
                }
                lu4 lu4VarB = nt6.b(lu4VarC, 1.0f);
                b30 b30Var = ro3.Z;
                final float f2 = ch2Var.U;
                o93 o93Var = new o93() { // from class: i97
                    /* JADX WARN: Code duplicated, block: B:42:0x0184  */
                    /* JADX WARN: Code duplicated, block: B:44:0x0193  */
                    @Override // defpackage.o93
                    public final Object h(Object obj, Object obj2, Object obj3) {
                        u70 u70Var = (u70) obj;
                        ra3 ra3Var2 = (ra3) obj2;
                        int iIntValue2 = ((Integer) obj3).intValue();
                        u70Var.getClass();
                        if ((iIntValue2 & 6) == 0) {
                            iIntValue2 |= ra3Var2.f(u70Var) ? 4 : 2;
                        }
                        int i15 = 1;
                        if (ra3Var2.R(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                            dc2 dc2Var = (dc2) ra3Var2.j(ol1.h);
                            float f3 = f;
                            float fC = dc2Var.C(f3);
                            long j2 = u70Var.b;
                            boolean zD = in1.d(j2);
                            lu4 lu4VarC2 = iu4.b;
                            String str2 = str;
                            long j3 = j;
                            hd7 hd7Var2 = hd7Var;
                            if (zD) {
                                if ((fC * 2.0f) + iIntValue > in1.h(j2) + 1.5f) {
                                    ra3Var2.a0(1795413830);
                                    xz2 xz2Var = nt6.c;
                                    xz2Var.getClass();
                                    lu4 lu4VarB2 = j89.b(xz2Var, new ri6(23));
                                    final float f4 = f2;
                                    final boolean z10 = z4;
                                    final boolean z11 = z5;
                                    lu4 lu4VarD = d79.d(lu4VarB2, new z83() { // from class: h97
                                        /* JADX WARN: Code duplicated, block: B:16:0x014a  */
                                        /* JADX WARN: Code duplicated, block: B:18:0x0198  */
                                        /* JADX WARN: Code duplicated, block: B:20:0x019c  */
                                        @Override // defpackage.z83
                                        public final Object n(Object obj4) {
                                            float f5;
                                            Float f6;
                                            float f7;
                                            Float f8;
                                            ch5[] ch5VarArr;
                                            long j4;
                                            long j5;
                                            float f9;
                                            float f10;
                                            float f11;
                                            long j6;
                                            Float f12;
                                            w64 w64Var = (w64) obj4;
                                            Float fValueOf = Float.valueOf(1.0f);
                                            w64Var.getClass();
                                            w64Var.a();
                                            cm0 cm0Var = w64Var.U;
                                            float fIntBitsToFloat = Float.intBitsToFloat((int) (cm0Var.d() >> 32));
                                            float fIntBitsToFloat2 = Float.intBitsToFloat((int) (cm0Var.d() & 4294967295L));
                                            Float fValueOf2 = Float.valueOf(0.0f);
                                            mm7 mm7Var = mm7.a;
                                            if (fIntBitsToFloat > 0.0f && fIntBitsToFloat2 > 0.0f) {
                                                float fMin = Math.min(fIntBitsToFloat2, fIntBitsToFloat) / 2.0f;
                                                float f13 = f4;
                                                float fB = 1.0f - xu9.b(w64Var.C(f13) / fMin, 0.0f, 1.0f);
                                                long j7 = ef1.b;
                                                ch5 ch5Var = new ch5(fValueOf2, new ef1(j7));
                                                ch5 ch5Var2 = new ch5(Float.valueOf(fB), new ef1(j7));
                                                long j8 = ef1.i;
                                                ch5[] ch5VarArr2 = {ch5Var, ch5Var2, new ch5(fValueOf, new ef1(j8))};
                                                float fB2 = xu9.b(w64Var.C(f13), 0.0f, fIntBitsToFloat / 2.0f);
                                                if (z10) {
                                                    f5 = fIntBitsToFloat2;
                                                    f7 = fMin;
                                                    ch5VarArr = ch5VarArr2;
                                                    f6 = fValueOf2;
                                                    f8 = fValueOf;
                                                    j4 = j7;
                                                    j5 = j8;
                                                    f9 = fIntBitsToFloat;
                                                    f10 = 0.0f;
                                                    lj2.h0(w64Var, k6a.v((ch5[]) Arrays.copyOf(ch5VarArr2, 3), (((long) Float.floatToRawIntBits(fMin)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2 / 2.0f)) & 4294967295L), fMin), 0L, (((long) Float.floatToRawIntBits(fMin)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L), 0.0f, null, 6, 56);
                                                } else {
                                                    f5 = fIntBitsToFloat2;
                                                    f6 = fValueOf2;
                                                    f7 = fMin;
                                                    f8 = fValueOf;
                                                    ch5VarArr = ch5VarArr2;
                                                    j4 = j7;
                                                    j5 = j8;
                                                    f9 = fIntBitsToFloat;
                                                    f10 = 0.0f;
                                                    if (fB2 > 0.0f) {
                                                        ed4 ed4VarR = k6a.r(new ch5[]{new ch5(f6, new ef1(j5)), new ch5(f8, new ef1(j4))}, 0.0f, fB2, 8);
                                                        f11 = 0.0f;
                                                        j6 = j4;
                                                        f12 = f8;
                                                        lj2.h0(w64Var, ed4VarR, 0L, (((long) Float.floatToRawIntBits(fB2)) << 32) | (((long) Float.floatToRawIntBits(f5)) & 4294967295L), 0.0f, null, 6, 56);
                                                    }
                                                    if (z11) {
                                                        float f14 = f9 - f7;
                                                        float f15 = f7;
                                                        lj2.h0(w64Var, k6a.v((ch5[]) Arrays.copyOf(ch5VarArr, 3), (((long) Float.floatToRawIntBits(f5 / 2.0f)) & 4294967295L) | (Float.floatToRawIntBits(f14) << 32), f15), (((long) Float.floatToRawIntBits(f14)) << 32) | (((long) Float.floatToRawIntBits(f11)) & 4294967295L), (((long) Float.floatToRawIntBits(f15)) << 32) | (((long) Float.floatToRawIntBits(f5)) & 4294967295L), 0.0f, null, 6, 56);
                                                        return mm7Var;
                                                    }
                                                    if (fB2 > f11) {
                                                        ch5[] ch5VarArr3 = {new ch5(f6, new ef1(j6)), new ch5(f12, new ef1(j5))};
                                                        float f16 = f9 - fB2;
                                                        lj2.h0(w64Var, k6a.r(ch5VarArr3, f16, f9, 8), (((long) Float.floatToRawIntBits(f16)) << 32) | (((long) Float.floatToRawIntBits(f11)) & 4294967295L), (((long) Float.floatToRawIntBits(fB2)) << 32) | (((long) Float.floatToRawIntBits(f5)) & 4294967295L), 0.0f, null, 6, 56);
                                                    }
                                                }
                                                long j9 = j4;
                                                f11 = f10;
                                                f12 = f8;
                                                j6 = j9;
                                                if (z11) {
                                                    float f17 = f9 - f7;
                                                    float f18 = f7;
                                                    lj2.h0(w64Var, k6a.v((ch5[]) Arrays.copyOf(ch5VarArr, 3), (((long) Float.floatToRawIntBits(f5 / 2.0f)) & 4294967295L) | (Float.floatToRawIntBits(f17) << 32), f18), (((long) Float.floatToRawIntBits(f17)) << 32) | (((long) Float.floatToRawIntBits(f11)) & 4294967295L), (((long) Float.floatToRawIntBits(f18)) << 32) | (((long) Float.floatToRawIntBits(f5)) & 4294967295L), 0.0f, null, 6, 56);
                                                    return mm7Var;
                                                }
                                                if (fB2 > f11) {
                                                    ch5[] ch5VarArr4 = {new ch5(f6, new ef1(j6)), new ch5(f12, new ef1(j5))};
                                                    float f19 = f9 - fB2;
                                                    lj2.h0(w64Var, k6a.r(ch5VarArr4, f19, f9, 8), (((long) Float.floatToRawIntBits(f19)) << 32) | (((long) Float.floatToRawIntBits(f11)) & 4294967295L), (((long) Float.floatToRawIntBits(fB2)) << 32) | (((long) Float.floatToRawIntBits(f5)) & 4294967295L), 0.0f, null, 6, 56);
                                                }
                                            }
                                            return mm7Var;
                                        }
                                    });
                                    sn4 sn4VarD = o70.d(ro3.Z, false);
                                    int iHashCode = Long.hashCode(ra3Var2.T);
                                    qk5 qk5VarL = ra3Var2.l();
                                    lu4 lu4VarD2 = x29.d(ra3Var2, lu4VarD);
                                    qk1.h.getClass();
                                    ra3Var2.e0();
                                    if (ra3Var2.S) {
                                        ra3Var2.k(u64.M0);
                                    } else {
                                        ra3Var2.n0();
                                    }
                                    t58.e(m7a.a0, ra3Var2, sn4VarD);
                                    t58.e(m7a.Z, ra3Var2, qk5VarL);
                                    t58.e(m7a.b0, ra3Var2, Integer.valueOf(iHashCode));
                                    t58.d(ra3Var2);
                                    t58.e(m7a.Y, ra3Var2, lu4VarD2);
                                    lu4 lu4VarC3 = nt6.c(lu4VarC2, 1.0f);
                                    Object objO2 = ra3Var2.O();
                                    lo8 lo8Var = wk1.a;
                                    if (objO2 == lo8Var) {
                                        objO2 = j33.g(0.0f, ra3Var2);
                                    }
                                    fi5 fi5Var = (fi5) objO2;
                                    Object objO3 = ra3Var2.O();
                                    if (objO3 == lo8Var) {
                                        objO3 = new int[1];
                                        ra3Var2.k0(objO3);
                                    }
                                    int[] iArr = (int[]) objO3;
                                    Boolean bool = (Boolean) ra3Var2.j(qq3.b);
                                    boolean zBooleanValue = bool.booleanValue();
                                    boolean zG = ra3Var2.g(zBooleanValue);
                                    Object objO4 = ra3Var2.O();
                                    if (zG || objO4 == lo8Var) {
                                        objO4 = new qi(zBooleanValue, fi5Var, null);
                                        ra3Var2.k0(objO4);
                                    }
                                    f79.c((n93) objO4, ra3Var2, bool);
                                    lu4 lu4VarF = ln8.f(lu4VarC3);
                                    boolean zH = ra3Var2.h(iArr);
                                    Object objO5 = ra3Var2.O();
                                    if (zH || objO5 == lo8Var) {
                                        objO5 = new qp5(18, iArr, fi5Var);
                                        ra3Var2.k0(objO5);
                                    }
                                    lu4 lu4VarD3 = d79.d(lu4VarF, (z83) objO5);
                                    boolean zH2 = ra3Var2.h(iArr);
                                    Object objO6 = ra3Var2.O();
                                    if (zH2 || objO6 == lo8Var) {
                                        objO6 = new lq6(i15, iArr);
                                        ra3Var2.k0(objO6);
                                    }
                                    nc7.b(str2, ze9.k(ia9.d(lu4VarD3, (o93) objO6), f4, 0.0f, 2), j3, null, 0L, null, null, 0L, null, 0L, 0, false, 1, 0, hd7Var2, ra3Var2, 0, 27648, 106488);
                                    ra3Var2.p(true);
                                    ra3Var2.p(false);
                                } else {
                                    ra3Var2.a0(-176067216);
                                    if (z) {
                                        lu4VarC2 = nt6.c(lu4VarC2, 1.0f);
                                    }
                                    nc7.b(str2, ze9.k(lu4VarC2, f3, 0.0f, 2), j3, null, 0L, null, null, 0L, new z87(i12), 0L, 1, false, 1, 0, hd7Var2, ra3Var2, 0, 28032, 101368);
                                    ra3Var2.p(false);
                                }
                            } else {
                                ra3Var2.a0(-176067216);
                                if (z) {
                                    lu4VarC2 = nt6.c(lu4VarC2, 1.0f);
                                }
                                nc7.b(str2, ze9.k(lu4VarC2, f3, 0.0f, 2), j3, null, 0L, null, null, 0L, new z87(i12), 0L, 1, false, 1, 0, hd7Var2, ra3Var2, 0, 28032, 101368);
                                ra3Var2.p(false);
                            }
                        } else {
                            ra3Var2.U();
                        }
                        return mm7.a;
                    }
                };
                int i15 = i12;
                z4 = z4;
                b7a.a(lu4VarB, b30Var, i29.c(-735561083, o93Var, ra3Var), ra3Var, 3120, 4);
                i9 = i15;
                z7 = z5;
            } else {
                ra3Var.U();
                i9 = i5;
                z7 = z5;
            }
            z8 = z4;
            m16VarT = ra3Var.t();
            if (m16VarT != null) {
                m16VarT.d = new n93() { // from class: j97
                    @Override // defpackage.n93
                    public final Object k(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        f9a.b(str, hd7Var, j, f, z, i9, z8, z7, (ra3) obj, hv9.j(i2 | 1), i3);
                        return mm7.a;
                    }
                };
            }
        }
        i4 |= 1572864;
        z4 = z2;
        i6 = i3 & 128;
        if (i6 != 0) {
            i4 |= 12582912;
            z5 = z3;
        } else {
            z5 = z3;
            if ((i2 & 12582912) == 0) {
                if (ra3Var.g(z5)) {
                    i7 = 8388608;
                } else {
                    i7 = 4194304;
                }
                i4 |= i7;
            }
        }
        i8 = i4;
        if ((i4 & 4793491) != 4793490) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (ra3Var.R(i8 & 1, z6)) {
            ra3Var.W();
            if ((i2 & 1) != 0) {
                if ((i3 & 32) != 0) {
                    i11 = i8 & (-458753);
                    i10 = 3;
                } else {
                    i10 = i5;
                    i11 = i8;
                }
                if (i14 != 0) {
                    z4 = true;
                }
                if (i6 != 0) {
                    z5 = true;
                } else {
                    z5 = z5;
                }
                i12 = i10;
            } else {
                if ((i3 & 32) != 0) {
                    i11 = i8 & (-458753);
                    i10 = 3;
                } else {
                    i10 = i5;
                    i11 = i8;
                }
                if (i14 != 0) {
                    z4 = true;
                }
                if (i6 != 0) {
                    z5 = true;
                } else {
                    z5 = z5;
                }
                i12 = i10;
            }
            ra3Var.q();
            wc7VarC = caa.c(ra3Var);
            if ((i11 & 14) == 4) {
                z9 = true;
            } else {
                z9 = false;
            }
            zF = z9 | ((i11 & 112) == 32) | ra3Var.f(wc7VarC);
            objO = ra3Var.O();
            if (zF) {
                objO = Integer.valueOf((int) (wc7.a(wc7VarC, str, hd7Var, 1, 0L, 996).c >> 32));
                ra3Var.k0(objO);
            } else {
                objO = Integer.valueOf((int) (wc7.a(wc7VarC, str, hd7Var, 1, 0L, 996).c >> 32));
                ra3Var.k0(objO);
            }
            final int iIntValue2 = ((Number) objO).intValue();
            ch2Var = new ch2(f);
            ch2Var2 = new ch2(4.0f);
            if (ch2Var.compareTo(ch2Var2) < 0) {
                ch2Var = ch2Var2;
            }
            lu4VarC = iu4.b;
            if (z) {
                lu4VarC = nt6.c(lu4VarC, 1.0f);
            }
            lu4 lu4VarB2 = nt6.b(lu4VarC, 1.0f);
            b30 b30Var2 = ro3.Z;
            final float f3 = ch2Var.U;
            o93 o93Var2 = new o93() { // from class: i97
                /* JADX WARN: Code duplicated, block: B:42:0x0184  */
                /* JADX WARN: Code duplicated, block: B:44:0x0193  */
                @Override // defpackage.o93
                public final Object h(Object obj, Object obj2, Object obj3) {
                    u70 u70Var = (u70) obj;
                    ra3 ra3Var2 = (ra3) obj2;
                    int iIntValue3 = ((Integer) obj3).intValue();
                    u70Var.getClass();
                    if ((iIntValue3 & 6) == 0) {
                        iIntValue3 |= ra3Var2.f(u70Var) ? 4 : 2;
                    }
                    int i16 = 1;
                    if (ra3Var2.R(iIntValue3 & 1, (iIntValue3 & 19) != 18)) {
                        dc2 dc2Var = (dc2) ra3Var2.j(ol1.h);
                        float f4 = f;
                        float fC = dc2Var.C(f4);
                        long j2 = u70Var.b;
                        boolean zD = in1.d(j2);
                        lu4 lu4VarC2 = iu4.b;
                        String str2 = str;
                        long j3 = j;
                        hd7 hd7Var2 = hd7Var;
                        if (zD) {
                            if ((fC * 2.0f) + iIntValue2 > in1.h(j2) + 1.5f) {
                                ra3Var2.a0(1795413830);
                                xz2 xz2Var = nt6.c;
                                xz2Var.getClass();
                                lu4 lu4VarB3 = j89.b(xz2Var, new ri6(23));
                                final float f5 = f3;
                                final boolean z10 = z4;
                                final boolean z11 = z5;
                                lu4 lu4VarD = d79.d(lu4VarB3, new z83() { // from class: h97
                                    /* JADX WARN: Code duplicated, block: B:16:0x014a  */
                                    /* JADX WARN: Code duplicated, block: B:18:0x0198  */
                                    /* JADX WARN: Code duplicated, block: B:20:0x019c  */
                                    @Override // defpackage.z83
                                    public final Object n(Object obj4) {
                                        float f6;
                                        Float f7;
                                        float f8;
                                        Float f9;
                                        ch5[] ch5VarArr;
                                        long j4;
                                        long j5;
                                        float f10;
                                        float f11;
                                        float f12;
                                        long j6;
                                        Float f13;
                                        w64 w64Var = (w64) obj4;
                                        Float fValueOf = Float.valueOf(1.0f);
                                        w64Var.getClass();
                                        w64Var.a();
                                        cm0 cm0Var = w64Var.U;
                                        float fIntBitsToFloat = Float.intBitsToFloat((int) (cm0Var.d() >> 32));
                                        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (cm0Var.d() & 4294967295L));
                                        Float fValueOf2 = Float.valueOf(0.0f);
                                        mm7 mm7Var = mm7.a;
                                        if (fIntBitsToFloat > 0.0f && fIntBitsToFloat2 > 0.0f) {
                                            float fMin = Math.min(fIntBitsToFloat2, fIntBitsToFloat) / 2.0f;
                                            float f14 = f5;
                                            float fB = 1.0f - xu9.b(w64Var.C(f14) / fMin, 0.0f, 1.0f);
                                            long j7 = ef1.b;
                                            ch5 ch5Var = new ch5(fValueOf2, new ef1(j7));
                                            ch5 ch5Var2 = new ch5(Float.valueOf(fB), new ef1(j7));
                                            long j8 = ef1.i;
                                            ch5[] ch5VarArr2 = {ch5Var, ch5Var2, new ch5(fValueOf, new ef1(j8))};
                                            float fB2 = xu9.b(w64Var.C(f14), 0.0f, fIntBitsToFloat / 2.0f);
                                            if (z10) {
                                                f6 = fIntBitsToFloat2;
                                                f8 = fMin;
                                                ch5VarArr = ch5VarArr2;
                                                f7 = fValueOf2;
                                                f9 = fValueOf;
                                                j4 = j7;
                                                j5 = j8;
                                                f10 = fIntBitsToFloat;
                                                f11 = 0.0f;
                                                lj2.h0(w64Var, k6a.v((ch5[]) Arrays.copyOf(ch5VarArr2, 3), (((long) Float.floatToRawIntBits(fMin)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2 / 2.0f)) & 4294967295L), fMin), 0L, (((long) Float.floatToRawIntBits(fMin)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L), 0.0f, null, 6, 56);
                                            } else {
                                                f6 = fIntBitsToFloat2;
                                                f7 = fValueOf2;
                                                f8 = fMin;
                                                f9 = fValueOf;
                                                ch5VarArr = ch5VarArr2;
                                                j4 = j7;
                                                j5 = j8;
                                                f10 = fIntBitsToFloat;
                                                f11 = 0.0f;
                                                if (fB2 > 0.0f) {
                                                    ed4 ed4VarR = k6a.r(new ch5[]{new ch5(f7, new ef1(j5)), new ch5(f9, new ef1(j4))}, 0.0f, fB2, 8);
                                                    f12 = 0.0f;
                                                    j6 = j4;
                                                    f13 = f9;
                                                    lj2.h0(w64Var, ed4VarR, 0L, (((long) Float.floatToRawIntBits(fB2)) << 32) | (((long) Float.floatToRawIntBits(f6)) & 4294967295L), 0.0f, null, 6, 56);
                                                }
                                                if (z11) {
                                                    float f17 = f10 - f8;
                                                    float f18 = f8;
                                                    lj2.h0(w64Var, k6a.v((ch5[]) Arrays.copyOf(ch5VarArr, 3), (((long) Float.floatToRawIntBits(f6 / 2.0f)) & 4294967295L) | (Float.floatToRawIntBits(f17) << 32), f18), (((long) Float.floatToRawIntBits(f17)) << 32) | (((long) Float.floatToRawIntBits(f12)) & 4294967295L), (((long) Float.floatToRawIntBits(f18)) << 32) | (((long) Float.floatToRawIntBits(f6)) & 4294967295L), 0.0f, null, 6, 56);
                                                    return mm7Var;
                                                }
                                                if (fB2 > f12) {
                                                    ch5[] ch5VarArr4 = {new ch5(f7, new ef1(j6)), new ch5(f13, new ef1(j5))};
                                                    float f19 = f10 - fB2;
                                                    lj2.h0(w64Var, k6a.r(ch5VarArr4, f19, f10, 8), (((long) Float.floatToRawIntBits(f19)) << 32) | (((long) Float.floatToRawIntBits(f12)) & 4294967295L), (((long) Float.floatToRawIntBits(fB2)) << 32) | (((long) Float.floatToRawIntBits(f6)) & 4294967295L), 0.0f, null, 6, 56);
                                                }
                                            }
                                            long j9 = j4;
                                            f12 = f11;
                                            f13 = f9;
                                            j6 = j9;
                                            if (z11) {
                                                float f110 = f10 - f8;
                                                float f111 = f8;
                                                lj2.h0(w64Var, k6a.v((ch5[]) Arrays.copyOf(ch5VarArr, 3), (((long) Float.floatToRawIntBits(f6 / 2.0f)) & 4294967295L) | (Float.floatToRawIntBits(f110) << 32), f111), (((long) Float.floatToRawIntBits(f110)) << 32) | (((long) Float.floatToRawIntBits(f12)) & 4294967295L), (((long) Float.floatToRawIntBits(f111)) << 32) | (((long) Float.floatToRawIntBits(f6)) & 4294967295L), 0.0f, null, 6, 56);
                                                return mm7Var;
                                            }
                                            if (fB2 > f12) {
                                                ch5[] ch5VarArr5 = {new ch5(f7, new ef1(j6)), new ch5(f13, new ef1(j5))};
                                                float f112 = f10 - fB2;
                                                lj2.h0(w64Var, k6a.r(ch5VarArr5, f112, f10, 8), (((long) Float.floatToRawIntBits(f112)) << 32) | (((long) Float.floatToRawIntBits(f12)) & 4294967295L), (((long) Float.floatToRawIntBits(fB2)) << 32) | (((long) Float.floatToRawIntBits(f6)) & 4294967295L), 0.0f, null, 6, 56);
                                            }
                                        }
                                        return mm7Var;
                                    }
                                });
                                sn4 sn4VarD = o70.d(ro3.Z, false);
                                int iHashCode = Long.hashCode(ra3Var2.T);
                                qk5 qk5VarL = ra3Var2.l();
                                lu4 lu4VarD2 = x29.d(ra3Var2, lu4VarD);
                                qk1.h.getClass();
                                ra3Var2.e0();
                                if (ra3Var2.S) {
                                    ra3Var2.k(u64.M0);
                                } else {
                                    ra3Var2.n0();
                                }
                                t58.e(m7a.a0, ra3Var2, sn4VarD);
                                t58.e(m7a.Z, ra3Var2, qk5VarL);
                                t58.e(m7a.b0, ra3Var2, Integer.valueOf(iHashCode));
                                t58.d(ra3Var2);
                                t58.e(m7a.Y, ra3Var2, lu4VarD2);
                                lu4 lu4VarC3 = nt6.c(lu4VarC2, 1.0f);
                                Object objO2 = ra3Var2.O();
                                lo8 lo8Var = wk1.a;
                                if (objO2 == lo8Var) {
                                    objO2 = j33.g(0.0f, ra3Var2);
                                }
                                fi5 fi5Var = (fi5) objO2;
                                Object objO3 = ra3Var2.O();
                                if (objO3 == lo8Var) {
                                    objO3 = new int[1];
                                    ra3Var2.k0(objO3);
                                }
                                int[] iArr = (int[]) objO3;
                                Boolean bool = (Boolean) ra3Var2.j(qq3.b);
                                boolean zBooleanValue = bool.booleanValue();
                                boolean zG = ra3Var2.g(zBooleanValue);
                                Object objO4 = ra3Var2.O();
                                if (zG || objO4 == lo8Var) {
                                    objO4 = new qi(zBooleanValue, fi5Var, null);
                                    ra3Var2.k0(objO4);
                                }
                                f79.c((n93) objO4, ra3Var2, bool);
                                lu4 lu4VarF = ln8.f(lu4VarC3);
                                boolean zH = ra3Var2.h(iArr);
                                Object objO5 = ra3Var2.O();
                                if (zH || objO5 == lo8Var) {
                                    objO5 = new qp5(18, iArr, fi5Var);
                                    ra3Var2.k0(objO5);
                                }
                                lu4 lu4VarD3 = d79.d(lu4VarF, (z83) objO5);
                                boolean zH2 = ra3Var2.h(iArr);
                                Object objO6 = ra3Var2.O();
                                if (zH2 || objO6 == lo8Var) {
                                    objO6 = new lq6(i16, iArr);
                                    ra3Var2.k0(objO6);
                                }
                                nc7.b(str2, ze9.k(ia9.d(lu4VarD3, (o93) objO6), f5, 0.0f, 2), j3, null, 0L, null, null, 0L, null, 0L, 0, false, 1, 0, hd7Var2, ra3Var2, 0, 27648, 106488);
                                ra3Var2.p(true);
                                ra3Var2.p(false);
                            } else {
                                ra3Var2.a0(-176067216);
                                if (z) {
                                    lu4VarC2 = nt6.c(lu4VarC2, 1.0f);
                                }
                                nc7.b(str2, ze9.k(lu4VarC2, f4, 0.0f, 2), j3, null, 0L, null, null, 0L, new z87(i12), 0L, 1, false, 1, 0, hd7Var2, ra3Var2, 0, 28032, 101368);
                                ra3Var2.p(false);
                            }
                        } else {
                            ra3Var2.a0(-176067216);
                            if (z) {
                                lu4VarC2 = nt6.c(lu4VarC2, 1.0f);
                            }
                            nc7.b(str2, ze9.k(lu4VarC2, f4, 0.0f, 2), j3, null, 0L, null, null, 0L, new z87(i12), 0L, 1, false, 1, 0, hd7Var2, ra3Var2, 0, 28032, 101368);
                            ra3Var2.p(false);
                        }
                    } else {
                        ra3Var2.U();
                    }
                    return mm7.a;
                }
            };
            int i16 = i12;
            z4 = z4;
            b7a.a(lu4VarB2, b30Var2, i29.c(-735561083, o93Var2, ra3Var), ra3Var, 3120, 4);
            i9 = i16;
            z7 = z5;
        } else {
            ra3Var.U();
            i9 = i5;
            z7 = z5;
        }
        z8 = z4;
        m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new n93() { // from class: j97
                @Override // defpackage.n93
                public final Object k(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    f9a.b(str, hd7Var, j, f, z, i9, z8, z7, (ra3) obj, hv9.j(i2 | 1), i3);
                    return mm7.a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0158  */
    /* JADX WARN: Code duplicated, block: B:105:0x0167  */
    /* JADX WARN: Code duplicated, block: B:107:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:59:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c2 A[PHI: r15
      0x00c2: PHI (r15v15 int) = (r15v0 int), (r15v6 int), (r15v7 int) binds: [B:67:0x00c0, B:77:0x00da, B:76:0x00d7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:69:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:71:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:73:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:74:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:76:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:77:0x00da  */
    /* JADX WARN: Code duplicated, block: B:80:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:81:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:84:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:86:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:87:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:89:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:91:0x0101  */
    /* JADX WARN: Code duplicated, block: B:92:0x0103  */
    /* JADX WARN: Code duplicated, block: B:94:0x0107  */
    /* JADX WARN: Code duplicated, block: B:95:0x010a  */
    /* JADX WARN: Code duplicated, block: B:98:0x0113  */
    /* JADX WARN: Code duplicated, block: B:99:0x0116  */
    public static final void c(ht0 ht0Var, boolean z, a01 a01Var, String str, String str2, ef1 ef1Var, hs4 hs4Var, zg5 zg5Var, boolean z2, ra3 ra3Var, int i, int i2) {
        int i3;
        ef1 ef1Var2;
        int i4;
        hs4 hs4Var2;
        int i5;
        int i6;
        int i7;
        boolean zH;
        int i8;
        boolean z3;
        zg5 zg5Var2;
        ef1 ef1Var3;
        boolean z4;
        hs4 hs4Var3;
        m16 m16VarT;
        ef1 ef1Var4;
        zg5 zg5Var3;
        lu4 lu4Var;
        o9 o9Var;
        ht0Var.getClass();
        a01Var.getClass();
        str.getClass();
        str2.getClass();
        ra3Var.c0(-959205813);
        if ((i & 6) == 0) {
            i3 = ((i & 8) == 0 ? ra3Var.f(ht0Var) : ra3Var.h(ht0Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= ra3Var.g(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= (i & 512) == 0 ? ra3Var.f(a01Var) : ra3Var.h(a01Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= ra3Var.f(str) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= ra3Var.f(str2) ? 16384 : 8192;
        }
        int i9 = i2 & 32;
        if (i9 == 0) {
            if ((196608 & i) == 0) {
                ef1Var2 = ef1Var;
                i3 |= ra3Var.f(ef1Var2) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND;
            }
            i4 = i2 & 64;
            if (i4 != 0) {
                if ((1572864 & i) == 0) {
                    hs4Var2 = hs4Var;
                    if (ra3Var.f(hs4Var2)) {
                        i5 = 1048576;
                    } else {
                        i5 = 524288;
                    }
                    i3 |= i5;
                }
                i6 = i2 & 128;
                i7 = 12582912;
                if (i6 == 0) {
                    i3 |= i7;
                } else if ((12582912 & i) == 0) {
                    if ((16777216 & i) == 0) {
                        zH = ra3Var.f(zg5Var);
                    } else {
                        zH = ra3Var.h(zg5Var);
                    }
                    if (zH) {
                        i7 = 8388608;
                    } else {
                        i7 = 4194304;
                    }
                    i3 |= i7;
                }
                i8 = i3 | 100663296;
                if ((38347923 & i8) != 38347922) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (ra3Var.R(i8 & 1, z3)) {
                    if (i9 != 0) {
                        ef1Var4 = null;
                    } else {
                        ef1Var4 = ef1Var2;
                    }
                    if (i4 != 0) {
                        hs4Var2 = null;
                    }
                    if (i6 != 0) {
                        zg5Var3 = null;
                    } else {
                        zg5Var3 = zg5Var;
                    }
                    if (z) {
                        lu4Var = ht0Var.g;
                    } else {
                        lu4Var = ht0Var.h;
                    }
                    long j = ht0Var.i;
                    float f = ht0Var.j;
                    if (z) {
                        o9Var = ht0Var.c;
                    } else {
                        o9Var = ht0Var.d;
                    }
                    int i10 = i8 << 12;
                    int i11 = i8 >> 21;
                    lu4 lu4Var2 = lu4Var;
                    e(lu4Var2, a01Var, j, f, o9Var, ht0Var.k, ef1Var4, str, str2, hs4Var2, zg5Var3, true, ra3Var, ((i8 >> 3) & 112) | ((i8 << 3) & 3670016) | (i10 & 29360128) | (i10 & 234881024) | ((i8 << 9) & 1879048192), 8 | (i11 & 14) | (i11 & 112), 0);
                    ef1Var3 = ef1Var4;
                    zg5Var2 = zg5Var3;
                    z4 = true;
                } else {
                    ra3Var.U();
                    zg5Var2 = zg5Var;
                    ef1Var3 = ef1Var2;
                    z4 = z2;
                }
                hs4Var3 = hs4Var2;
                m16VarT = ra3Var.t();
                if (m16VarT != null) {
                    m16VarT.d = new ln0(ht0Var, z, a01Var, str, str2, ef1Var3, hs4Var3, zg5Var2, z4, i, i2);
                }
            }
            i3 |= 1572864;
            hs4Var2 = hs4Var;
            i6 = i2 & 128;
            i7 = 12582912;
            if (i6 == 0) {
                i3 |= i7;
            } else if ((12582912 & i) == 0) {
                if ((16777216 & i) == 0) {
                    zH = ra3Var.f(zg5Var);
                } else {
                    zH = ra3Var.h(zg5Var);
                }
                if (zH) {
                    i7 = 8388608;
                } else {
                    i7 = 4194304;
                }
                i3 |= i7;
            }
            i8 = i3 | 100663296;
            if ((38347923 & i8) != 38347922) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (ra3Var.R(i8 & 1, z3)) {
                if (i9 != 0) {
                    ef1Var4 = null;
                } else {
                    ef1Var4 = ef1Var2;
                }
                if (i4 != 0) {
                    hs4Var2 = null;
                }
                if (i6 != 0) {
                    zg5Var3 = null;
                } else {
                    zg5Var3 = zg5Var;
                }
                if (z) {
                    lu4Var = ht0Var.g;
                } else {
                    lu4Var = ht0Var.h;
                }
                long j2 = ht0Var.i;
                float f2 = ht0Var.j;
                if (z) {
                    o9Var = ht0Var.c;
                } else {
                    o9Var = ht0Var.d;
                }
                int i12 = i8 << 12;
                int i13 = i8 >> 21;
                lu4 lu4Var3 = lu4Var;
                e(lu4Var3, a01Var, j2, f2, o9Var, ht0Var.k, ef1Var4, str, str2, hs4Var2, zg5Var3, true, ra3Var, ((i8 >> 3) & 112) | ((i8 << 3) & 3670016) | (i12 & 29360128) | (i12 & 234881024) | ((i8 << 9) & 1879048192), 8 | (i13 & 14) | (i13 & 112), 0);
                ef1Var3 = ef1Var4;
                zg5Var2 = zg5Var3;
                z4 = true;
            } else {
                ra3Var.U();
                zg5Var2 = zg5Var;
                ef1Var3 = ef1Var2;
                z4 = z2;
            }
            hs4Var3 = hs4Var2;
            m16VarT = ra3Var.t();
            if (m16VarT != null) {
                m16VarT.d = new ln0(ht0Var, z, a01Var, str, str2, ef1Var3, hs4Var3, zg5Var2, z4, i, i2);
            }
        }
        i3 |= 196608;
        ef1Var2 = ef1Var;
        i4 = i2 & 64;
        if (i4 != 0) {
            if ((1572864 & i) == 0) {
                hs4Var2 = hs4Var;
                if (ra3Var.f(hs4Var2)) {
                    i5 = 1048576;
                } else {
                    i5 = 524288;
                }
                i3 |= i5;
            }
            i6 = i2 & 128;
            i7 = 12582912;
            if (i6 == 0) {
                i3 |= i7;
            } else if ((12582912 & i) == 0) {
                if ((16777216 & i) == 0) {
                    zH = ra3Var.f(zg5Var);
                } else {
                    zH = ra3Var.h(zg5Var);
                }
                if (zH) {
                    i7 = 8388608;
                } else {
                    i7 = 4194304;
                }
                i3 |= i7;
            }
            i8 = i3 | 100663296;
            if ((38347923 & i8) != 38347922) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (ra3Var.R(i8 & 1, z3)) {
                if (i9 != 0) {
                    ef1Var4 = null;
                } else {
                    ef1Var4 = ef1Var2;
                }
                if (i4 != 0) {
                    hs4Var2 = null;
                }
                if (i6 != 0) {
                    zg5Var3 = null;
                } else {
                    zg5Var3 = zg5Var;
                }
                if (z) {
                    lu4Var = ht0Var.g;
                } else {
                    lu4Var = ht0Var.h;
                }
                long j3 = ht0Var.i;
                float f3 = ht0Var.j;
                if (z) {
                    o9Var = ht0Var.c;
                } else {
                    o9Var = ht0Var.d;
                }
                int i14 = i8 << 12;
                int i15 = i8 >> 21;
                lu4 lu4Var4 = lu4Var;
                e(lu4Var4, a01Var, j3, f3, o9Var, ht0Var.k, ef1Var4, str, str2, hs4Var2, zg5Var3, true, ra3Var, ((i8 >> 3) & 112) | ((i8 << 3) & 3670016) | (i14 & 29360128) | (i14 & 234881024) | ((i8 << 9) & 1879048192), 8 | (i15 & 14) | (i15 & 112), 0);
                ef1Var3 = ef1Var4;
                zg5Var2 = zg5Var3;
                z4 = true;
            } else {
                ra3Var.U();
                zg5Var2 = zg5Var;
                ef1Var3 = ef1Var2;
                z4 = z2;
            }
            hs4Var3 = hs4Var2;
            m16VarT = ra3Var.t();
            if (m16VarT != null) {
                m16VarT.d = new ln0(ht0Var, z, a01Var, str, str2, ef1Var3, hs4Var3, zg5Var2, z4, i, i2);
            }
        }
        i3 |= 1572864;
        hs4Var2 = hs4Var;
        i6 = i2 & 128;
        i7 = 12582912;
        if (i6 == 0) {
            i3 |= i7;
        } else if ((12582912 & i) == 0) {
            if ((16777216 & i) == 0) {
                zH = ra3Var.f(zg5Var);
            } else {
                zH = ra3Var.h(zg5Var);
            }
            if (zH) {
                i7 = 8388608;
            } else {
                i7 = 4194304;
            }
            i3 |= i7;
        }
        i8 = i3 | 100663296;
        if ((38347923 & i8) != 38347922) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (ra3Var.R(i8 & 1, z3)) {
            if (i9 != 0) {
                ef1Var4 = null;
            } else {
                ef1Var4 = ef1Var2;
            }
            if (i4 != 0) {
                hs4Var2 = null;
            }
            if (i6 != 0) {
                zg5Var3 = null;
            } else {
                zg5Var3 = zg5Var;
            }
            if (z) {
                lu4Var = ht0Var.g;
            } else {
                lu4Var = ht0Var.h;
            }
            long j4 = ht0Var.i;
            float f4 = ht0Var.j;
            if (z) {
                o9Var = ht0Var.c;
            } else {
                o9Var = ht0Var.d;
            }
            int i16 = i8 << 12;
            int i17 = i8 >> 21;
            lu4 lu4Var5 = lu4Var;
            e(lu4Var5, a01Var, j4, f4, o9Var, ht0Var.k, ef1Var4, str, str2, hs4Var2, zg5Var3, true, ra3Var, ((i8 >> 3) & 112) | ((i8 << 3) & 3670016) | (i16 & 29360128) | (i16 & 234881024) | ((i8 << 9) & 1879048192), 8 | (i17 & 14) | (i17 & 112), 0);
            ef1Var3 = ef1Var4;
            zg5Var2 = zg5Var3;
            z4 = true;
        } else {
            ra3Var.U();
            zg5Var2 = zg5Var;
            ef1Var3 = ef1Var2;
            z4 = z2;
        }
        hs4Var3 = hs4Var2;
        m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new ln0(ht0Var, z, a01Var, str, str2, ef1Var3, hs4Var3, zg5Var2, z4, i, i2);
        }
    }

    public static final void d(k84 k84Var, Object obj, int i, Object obj2, ra3 ra3Var, int i2) {
        ra3Var.c0(1439843069);
        int i3 = (ra3Var.f(k84Var) ? 4 : 2) | i2 | (ra3Var.f(obj) ? 32 : 16) | (ra3Var.d(i) ? 256 : 128) | (ra3Var.f(obj2) ? 2048 : 1024);
        if (ra3Var.R(i3 & 1, (i3 & 1171) != 1170)) {
            ((ha6) obj).b(obj2, i29.c(980966366, new xq(i, k84Var, obj2), ra3Var), ra3Var, 48);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new yd(k84Var, obj, i, obj2, i2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x014a  */
    /* JADX WARN: Code duplicated, block: B:104:0x0151  */
    /* JADX WARN: Code duplicated, block: B:106:0x0155  */
    /* JADX WARN: Code duplicated, block: B:108:0x015f  */
    /* JADX WARN: Code duplicated, block: B:112:0x0172  */
    /* JADX WARN: Code duplicated, block: B:116:0x017b  */
    /* JADX WARN: Code duplicated, block: B:119:0x0184 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:120:0x0186  */
    /* JADX WARN: Code duplicated, block: B:121:0x0188  */
    /* JADX WARN: Code duplicated, block: B:123:0x018c  */
    /* JADX WARN: Code duplicated, block: B:124:0x018f  */
    /* JADX WARN: Code duplicated, block: B:126:0x0193  */
    /* JADX WARN: Code duplicated, block: B:127:0x0196  */
    /* JADX WARN: Code duplicated, block: B:129:0x019a  */
    /* JADX WARN: Code duplicated, block: B:130:0x019c  */
    /* JADX WARN: Code duplicated, block: B:132:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:133:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:135:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:137:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:138:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:140:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:142:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:145:0x01fe A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:147:0x0215  */
    /* JADX WARN: Code duplicated, block: B:150:0x0228  */
    /* JADX WARN: Code duplicated, block: B:152:0x027e  */
    /* JADX WARN: Code duplicated, block: B:155:0x0295  */
    /* JADX WARN: Code duplicated, block: B:156:0x0297  */
    /* JADX WARN: Code duplicated, block: B:159:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:163:0x02be A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:164:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:165:0x02c6  */
    /* JADX WARN: Code duplicated, block: B:169:0x0310  */
    /* JADX WARN: Code duplicated, block: B:170:0x0314  */
    /* JADX WARN: Code duplicated, block: B:173:0x036d  */
    /* JADX WARN: Code duplicated, block: B:174:0x0371  */
    /* JADX WARN: Code duplicated, block: B:177:0x0382  */
    /* JADX WARN: Code duplicated, block: B:179:0x03b0  */
    /* JADX WARN: Code duplicated, block: B:181:0x03c8  */
    /* JADX WARN: Code duplicated, block: B:185:0x03d0  */
    /* JADX WARN: Code duplicated, block: B:188:0x03d8  */
    /* JADX WARN: Code duplicated, block: B:192:0x03e0  */
    /* JADX WARN: Code duplicated, block: B:196:0x040b  */
    /* JADX WARN: Code duplicated, block: B:198:0x0430  */
    /* JADX WARN: Code duplicated, block: B:200:0x0472  */
    /* JADX WARN: Code duplicated, block: B:201:0x0476  */
    /* JADX WARN: Code duplicated, block: B:204:0x0487  */
    /* JADX WARN: Code duplicated, block: B:205:0x04bb  */
    /* JADX WARN: Code duplicated, block: B:207:0x04d0  */
    /* JADX WARN: Code duplicated, block: B:209:0x04d3  */
    /* JADX WARN: Code duplicated, block: B:211:0x04db  */
    /* JADX WARN: Code duplicated, block: B:212:0x04dd  */
    /* JADX WARN: Code duplicated, block: B:215:0x0507  */
    /* JADX WARN: Code duplicated, block: B:218:0x051c  */
    /* JADX WARN: Code duplicated, block: B:220:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:221:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:72:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:74:0x0102  */
    /* JADX WARN: Code duplicated, block: B:76:0x0108  */
    /* JADX WARN: Code duplicated, block: B:77:0x010b  */
    /* JADX WARN: Code duplicated, block: B:81:0x0115  */
    /* JADX WARN: Code duplicated, block: B:83:0x011b  */
    /* JADX WARN: Code duplicated, block: B:84:0x011e  */
    /* JADX WARN: Code duplicated, block: B:88:0x0128  */
    /* JADX WARN: Code duplicated, block: B:89:0x012b  */
    /* JADX WARN: Code duplicated, block: B:91:0x012f  */
    /* JADX WARN: Code duplicated, block: B:93:0x0133  */
    /* JADX WARN: Code duplicated, block: B:94:0x0138  */
    /* JADX WARN: Code duplicated, block: B:97:0x013f  */
    /* JADX WARN: Code duplicated, block: B:99:0x0144  */
    public static final void e(final lu4 lu4Var, final a01 a01Var, final long j, final float f, final o9 o9Var, final float f2, ef1 ef1Var, String str, String str2, final hs4 hs4Var, zg5 zg5Var, boolean z, ra3 ra3Var, final int i, final int i2, final int i3) {
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        boolean zH;
        int i10;
        int i11;
        boolean z2;
        boolean z3;
        o9 o9Var2;
        final ef1 ef1Var2;
        final String str3;
        final String str4;
        final zg5 zg5Var2;
        final boolean z4;
        m16 m16VarT;
        final ef1 ef1Var3;
        String str5;
        String str6;
        zg5 zg5Var3;
        boolean z5;
        String strC;
        hd7 hd7VarI;
        long jC;
        bm bmVarF;
        er3 er3Var;
        String str7;
        x83 x83Var;
        boolean z6;
        int i12;
        hd7 hd7VarA;
        ch2 ch2Var;
        ch2 ch2Var2;
        boolean z7;
        wc7 wc7VarC;
        dc2 dc2Var;
        boolean z8;
        float f3;
        boolean zC;
        Object objO;
        hd7 hd7Var;
        float fA0;
        final String str8;
        boolean z9;
        zg5 zg5Var4;
        er3 er3VarB;
        er3 er3Var2;
        boolean z10;
        er3 er3VarB2;
        boolean z11;
        boolean z12;
        m16 m16VarT2;
        Integer num;
        int i13;
        xj1 xj1Var = m7a.Y;
        xj1 xj1Var2 = m7a.b0;
        xj1 xj1Var3 = m7a.Z;
        xj1 xj1Var4 = m7a.a0;
        b30 b30Var = ro3.Z;
        lu4Var.getClass();
        a01Var.getClass();
        er3 er3Var3 = a01Var.c;
        ra3Var.c0(1704176775);
        if ((i & 6) == 0) {
            i4 = i | (ra3Var.f(lu4Var) ? 4 : 2);
        } else {
            i4 = i;
        }
        if ((i & 48) == 0) {
            i4 |= (i & 64) == 0 ? ra3Var.f(a01Var) : ra3Var.h(a01Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i4 |= ra3Var.e(j) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i4 |= ra3Var.c(f) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i4 |= ra3Var.f(o9Var) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i4 |= ra3Var.c(f2) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND;
        }
        int i14 = i3 & 64;
        if (i14 != 0) {
            i4 |= 1572864;
        } else if ((i & 1572864) == 0) {
            i4 |= ra3Var.f(ef1Var) ? 1048576 : 524288;
        }
        int i15 = i3 & 128;
        if (i15 == 0) {
            if ((i & 12582912) == 0) {
                i4 |= ra3Var.f(str) ? 8388608 : 4194304;
            }
            i5 = i3 & 256;
            if (i5 != 0) {
                i4 |= 100663296;
            } else if ((i & 100663296) == 0) {
                if (ra3Var.f(str2)) {
                    i6 = 67108864;
                } else {
                    i6 = 33554432;
                }
                i4 |= i6;
            }
            if ((i & 805306368) == 0) {
                if (ra3Var.f(hs4Var)) {
                    i13 = 536870912;
                } else {
                    i13 = 268435456;
                }
                i4 |= i13;
            }
            i7 = i4;
            i8 = i3 & 1024;
            if (i8 != 0) {
                i9 = i2 | 6;
            } else if ((i2 & 6) == 0) {
                if ((i2 & 8) == 0) {
                    zH = ra3Var.f(zg5Var);
                } else {
                    zH = ra3Var.h(zg5Var);
                }
                i9 = i2 | (zH ? 4 : 2);
            } else {
                i9 = i2;
            }
            i10 = i3 & 2048;
            if (i10 != 0) {
                if ((i2 & 48) == 0) {
                    i9 |= ra3Var.g(z) ? 32 : 16;
                }
                i11 = i7 & 306783379;
                z2 = false;
                if (i11 == 306783378 || (i9 & 19) != 18) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (ra3Var.R(i7 & 1, z3)) {
                    if (i14 != 0) {
                        ef1Var3 = null;
                    } else {
                        ef1Var3 = ef1Var;
                    }
                    if (i15 != 0) {
                        str5 = null;
                    } else {
                        str5 = str;
                    }
                    if (i5 != 0) {
                        str6 = null;
                    } else {
                        str6 = str2;
                    }
                    if (i8 != 0) {
                        zg5Var3 = null;
                    } else {
                        zg5Var3 = zg5Var;
                    }
                    if (i10 != 0) {
                        z5 = true;
                    } else {
                        z5 = z;
                    }
                    if (str5 == null) {
                        ra3Var.a0(1331377200);
                        num = a01Var.i;
                        if (num == null) {
                            ra3Var.a0(-1677006016);
                            ra3Var.p(false);
                            strC = null;
                        } else {
                            ra3Var.a0(-1677006015);
                            strC = p6a.c(num.intValue(), ra3Var);
                            z2 = false;
                            ra3Var.p(false);
                        }
                        if (strC == null) {
                            strC = "";
                        }
                        ra3Var.p(z2);
                    } else {
                        ra3Var.a0(1331375185);
                        ra3Var.p(false);
                        strC = str5;
                    }
                    hd7VarI = i(((hn4) ra3Var.j(jn4.a)).b.h, j);
                    jC = a01Var.c(ef1Var3);
                    if (a01Var.e() || hs4Var == null) {
                        ra3Var.a0(-1676603946);
                        ra3Var.p(false);
                        bmVarF = null;
                    } else {
                        ra3Var.a0(-1676676330);
                        bmVarF = l79.f(hs4Var, strC, a01Var.j, ra3Var, (i7 >> 27) & 14);
                        ra3Var.p(false);
                    }
                    er3Var = er3.U;
                    str7 = strC;
                    x83Var = u64.M0;
                    if (er3Var3 != er3Var) {
                        ra3Var.a0(-1676189661);
                        jaa.a(j);
                        long j2 = j & 1095216660480L;
                        long jG = jaa.g(kd7.c(j) * 0.81f, j2);
                        jaa.a(j);
                        hd7VarA = hd7.a(hd7VarI, 0L, jG, null, null, 0L, jaa.g(kd7.c(j) * 0.81f, j2), null, null, 0, 16646141);
                        ch2Var = new ch2(f - f2);
                        z7 = z5;
                        ch2Var2 = new ch2(0.0f);
                        if (ch2Var.compareTo(ch2Var2) < 0) {
                            ch2Var = ch2Var2;
                        }
                        wc7VarC = caa.c(ra3Var);
                        dc2Var = (dc2) ra3Var.j(ol1.h);
                        if ((i7 & 234881024) == 67108864) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        boolean zF = z8 | ra3Var.f(hd7VarA) | ra3Var.f(wc7VarC) | ra3Var.f(dc2Var);
                        f3 = ch2Var.U;
                        zC = zF | ra3Var.c(f3);
                        objO = ra3Var.O();
                        if (!zC || objO == wk1.a) {
                            if (str6 == null) {
                                hd7Var = hd7VarA;
                                fA0 = 0.0f;
                            } else {
                                hd7Var = hd7VarA;
                                fA0 = (2.0f * f3) + dc2Var.A0((int) (wc7.a(wc7VarC, str6, hd7Var, 1, 0L, 996).c >> 32));
                            }
                            objO = new ch2(fA0);
                            ra3Var.k0(objO);
                        } else {
                            hd7Var = hd7VarA;
                            str6 = str6;
                        }
                        float f4 = ((ch2) objO).U;
                        sn4 sn4VarD = o70.d(o9Var, false);
                        str8 = str6;
                        int iHashCode = Long.hashCode(ra3Var.T);
                        qk5 qk5VarL = ra3Var.l();
                        lu4 lu4VarD = x29.d(ra3Var, lu4Var);
                        qk1.h.getClass();
                        ra3Var.e0();
                        if (ra3Var.S) {
                            ra3Var.k(x83Var);
                        } else {
                            ra3Var.n0();
                        }
                        t58.e(xj1Var4, ra3Var, sn4VarD);
                        t58.e(xj1Var3, ra3Var, qk5VarL);
                        hi0.r(iHashCode, ra3Var, xj1Var2, ra3Var);
                        t58.e(xj1Var, ra3Var, lu4VarD);
                        lu4 lu4VarC = r48.d(nt6.o(ze9.i(nt6.b(iu4.b, 1.0f), f2), f4, 0.0f, 2), a01Var.b(ef1Var3), ns4.a(er3Var3)).c(f(bmVarF, jC, a01Var, f3));
                        sn4 sn4VarD2 = o70.d(b30Var, false);
                        int iHashCode2 = Long.hashCode(ra3Var.T);
                        qk5 qk5VarL2 = ra3Var.l();
                        lu4 lu4VarD2 = x29.d(ra3Var, lu4VarC);
                        ra3Var.e0();
                        if (ra3Var.S) {
                            ra3Var.k(x83Var);
                        } else {
                            ra3Var.n0();
                        }
                        t58.e(xj1Var4, ra3Var, sn4VarD2);
                        t58.e(xj1Var3, ra3Var, qk5VarL2);
                        hi0.r(iHashCode2, ra3Var, xj1Var2, ra3Var);
                        t58.e(xj1Var, ra3Var, lu4VarD2);
                        if (zg5Var3 != 0) {
                            ra3Var.a0(1698416882);
                            zg5 zg5Var5 = zg5Var3;
                            a(zg5Var5, z7, str7, hd7Var, jC, f3, false, b30Var, ra3Var, (i9 & 14) | 14155784 | (i9 & 112));
                            zg5Var4 = zg5Var5;
                            z9 = z7;
                            ra3Var.p(false);
                            z12 = false;
                        } else {
                            z9 = z7;
                            zg5Var4 = zg5Var3;
                            ra3Var.a0(1698422895);
                            er3VarB = ns4.b(er3Var3);
                            er3Var2 = er3.W;
                            if (er3VarB != er3Var2 || er3VarB == er3.M0) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            er3VarB2 = ns4.b(er3Var3);
                            if (er3VarB2 != er3Var2 || er3VarB2 == er3.K0) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            b(str7, hd7Var, jC, f3, false, 3, z10, z11, ra3Var, 24576, 0);
                            z12 = false;
                            ra3Var.p(false);
                        }
                        ra3Var.p(true);
                        ra3Var.p(true);
                        ra3Var.p(z12);
                        m16VarT2 = ra3Var.t();
                        if (m16VarT2 != null) {
                            final zg5 zg5Var6 = zg5Var4;
                            final int i16 = 0;
                            final boolean z13 = z9;
                            final String str9 = str5;
                            m16VarT2.d = new n93() { // from class: g97
                                @Override // defpackage.n93
                                public final Object k(Object obj, Object obj2) {
                                    int i17 = i16;
                                    mm7 mm7Var = mm7.a;
                                    int i18 = i2;
                                    int i19 = i;
                                    switch (i17) {
                                        case 0:
                                            ((Integer) obj2).getClass();
                                            int iJ = hv9.j(i19 | 1);
                                            int iJ2 = hv9.j(i18);
                                            f9a.e(lu4Var, a01Var, j, f, o9Var, f2, ef1Var3, str9, str8, hs4Var, zg5Var6, z13, (ra3) obj, iJ, iJ2, i3);
                                            break;
                                        default:
                                            ((Integer) obj2).getClass();
                                            int iJ3 = hv9.j(i19 | 1);
                                            int iJ4 = hv9.j(i18);
                                            f9a.e(lu4Var, a01Var, j, f, o9Var, f2, ef1Var3, str9, str8, hs4Var, zg5Var6, z13, (ra3) obj, iJ3, iJ4, i3);
                                            break;
                                    }
                                    return mm7Var;
                                }
                            };
                            return;
                        }
                        return;
                    }
                    z6 = z5;
                    String str10 = str5;
                    ef1 ef1Var4 = ef1Var3;
                    ra3Var.a0(-1674382981);
                    ra3Var.p(false);
                    lu4 lu4VarC2 = lu4Var.c(f(bmVarF, jC, a01Var, f));
                    sn4 sn4VarD3 = o70.d(b30Var, false);
                    int iHashCode3 = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL3 = ra3Var.l();
                    lu4 lu4VarD3 = x29.d(ra3Var, lu4VarC2);
                    qk1.h.getClass();
                    ra3Var.e0();
                    if (ra3Var.S) {
                        ra3Var.k(x83Var);
                    } else {
                        ra3Var.n0();
                    }
                    t58.e(xj1Var4, ra3Var, sn4VarD3);
                    t58.e(xj1Var3, ra3Var, qk5VarL3);
                    hi0.r(iHashCode3, ra3Var, xj1Var2, ra3Var);
                    t58.e(xj1Var, ra3Var, lu4VarD3);
                    if (zg5Var3 != 0) {
                        ra3Var.a0(1280716609);
                        a(zg5Var3, z6, str7, hd7VarI, jC, f, true, o9Var, ra3Var, (i9 & 14) | 1572872 | (i9 & 112) | ((i7 << 6) & 458752) | ((i7 << 9) & 29360128));
                        o9Var2 = o9Var;
                        ra3Var.p(false);
                    } else {
                        o9Var2 = o9Var;
                        ra3Var.a0(1280720339);
                        if (oz3.d(o9Var2, ro3.a0)) {
                            i12 = 6;
                        } else if (oz3.d(o9Var2, ro3.Y)) {
                            i12 = 5;
                        } else {
                            i12 = 3;
                        }
                        b(str7, hd7VarI, jC, f, true, i12, false, false, ra3Var, (i7 & 7168) | 24576, 192);
                        ra3Var.p(false);
                    }
                    ra3Var.p(true);
                    ef1Var2 = ef1Var4;
                    str3 = str10;
                    zg5Var2 = zg5Var3;
                    z4 = z6;
                    str4 = str6;
                } else {
                    o9Var2 = o9Var;
                    ra3Var.U();
                    ef1Var2 = ef1Var;
                    str3 = str;
                    str4 = str2;
                    zg5Var2 = zg5Var;
                    z4 = z;
                }
                m16VarT = ra3Var.t();
                if (m16VarT != null) {
                    final int i17 = 1;
                    final o9 o9Var3 = o9Var2;
                    m16VarT.d = new n93() { // from class: g97
                        @Override // defpackage.n93
                        public final Object k(Object obj, Object obj2) {
                            int i18 = i17;
                            mm7 mm7Var = mm7.a;
                            int i19 = i2;
                            int i110 = i;
                            switch (i18) {
                                case 0:
                                    ((Integer) obj2).getClass();
                                    int iJ = hv9.j(i110 | 1);
                                    int iJ2 = hv9.j(i19);
                                    f9a.e(lu4Var, a01Var, j, f, o9Var3, f2, ef1Var2, str3, str4, hs4Var, zg5Var2, z4, (ra3) obj, iJ, iJ2, i3);
                                    break;
                                default:
                                    ((Integer) obj2).getClass();
                                    int iJ3 = hv9.j(i110 | 1);
                                    int iJ4 = hv9.j(i19);
                                    f9a.e(lu4Var, a01Var, j, f, o9Var3, f2, ef1Var2, str3, str4, hs4Var, zg5Var2, z4, (ra3) obj, iJ3, iJ4, i3);
                                    break;
                            }
                            return mm7Var;
                        }
                    };
                }
            }
            i9 |= 48;
            i11 = i7 & 306783379;
            z2 = false;
            if (i11 == 306783378) {
                z3 = true;
            } else {
                z3 = true;
            }
            if (ra3Var.R(i7 & 1, z3)) {
                if (i14 != 0) {
                    ef1Var3 = null;
                } else {
                    ef1Var3 = ef1Var;
                }
                if (i15 != 0) {
                    str5 = null;
                } else {
                    str5 = str;
                }
                if (i5 != 0) {
                    str6 = null;
                } else {
                    str6 = str2;
                }
                if (i8 != 0) {
                    zg5Var3 = null;
                } else {
                    zg5Var3 = zg5Var;
                }
                if (i10 != 0) {
                    z5 = true;
                } else {
                    z5 = z;
                }
                if (str5 == null) {
                    ra3Var.a0(1331377200);
                    num = a01Var.i;
                    if (num == null) {
                        ra3Var.a0(-1677006016);
                        ra3Var.p(false);
                        strC = null;
                    } else {
                        ra3Var.a0(-1677006015);
                        strC = p6a.c(num.intValue(), ra3Var);
                        z2 = false;
                        ra3Var.p(false);
                    }
                    if (strC == null) {
                        strC = "";
                    }
                    ra3Var.p(z2);
                } else {
                    ra3Var.a0(1331375185);
                    ra3Var.p(false);
                    strC = str5;
                }
                hd7VarI = i(((hn4) ra3Var.j(jn4.a)).b.h, j);
                jC = a01Var.c(ef1Var3);
                if (a01Var.e()) {
                    ra3Var.a0(-1676603946);
                    ra3Var.p(false);
                    bmVarF = null;
                } else {
                    ra3Var.a0(-1676603946);
                    ra3Var.p(false);
                    bmVarF = null;
                }
                er3Var = er3.U;
                str7 = strC;
                x83Var = u64.M0;
                if (er3Var3 != er3Var) {
                    ra3Var.a0(-1676189661);
                    jaa.a(j);
                    long j3 = j & 1095216660480L;
                    long jG2 = jaa.g(kd7.c(j) * 0.81f, j3);
                    jaa.a(j);
                    hd7VarA = hd7.a(hd7VarI, 0L, jG2, null, null, 0L, jaa.g(kd7.c(j) * 0.81f, j3), null, null, 0, 16646141);
                    ch2Var = new ch2(f - f2);
                    z7 = z5;
                    ch2Var2 = new ch2(0.0f);
                    if (ch2Var.compareTo(ch2Var2) < 0) {
                        ch2Var = ch2Var2;
                    }
                    wc7VarC = caa.c(ra3Var);
                    dc2Var = (dc2) ra3Var.j(ol1.h);
                    if ((i7 & 234881024) == 67108864) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    boolean zF2 = z8 | ra3Var.f(hd7VarA) | ra3Var.f(wc7VarC) | ra3Var.f(dc2Var);
                    f3 = ch2Var.U;
                    zC = zF2 | ra3Var.c(f3);
                    objO = ra3Var.O();
                    if (zC) {
                        if (str6 == null) {
                            hd7Var = hd7VarA;
                            fA0 = 0.0f;
                        } else {
                            hd7Var = hd7VarA;
                            fA0 = (2.0f * f3) + dc2Var.A0((int) (wc7.a(wc7VarC, str6, hd7Var, 1, 0L, 996).c >> 32));
                        }
                        objO = new ch2(fA0);
                        ra3Var.k0(objO);
                    } else {
                        if (str6 == null) {
                            hd7Var = hd7VarA;
                            fA0 = 0.0f;
                        } else {
                            hd7Var = hd7VarA;
                            fA0 = (2.0f * f3) + dc2Var.A0((int) (wc7.a(wc7VarC, str6, hd7Var, 1, 0L, 996).c >> 32));
                        }
                        objO = new ch2(fA0);
                        ra3Var.k0(objO);
                    }
                    float f5 = ((ch2) objO).U;
                    sn4 sn4VarD4 = o70.d(o9Var, false);
                    str8 = str6;
                    int iHashCode4 = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL4 = ra3Var.l();
                    lu4 lu4VarD4 = x29.d(ra3Var, lu4Var);
                    qk1.h.getClass();
                    ra3Var.e0();
                    if (ra3Var.S) {
                        ra3Var.k(x83Var);
                    } else {
                        ra3Var.n0();
                    }
                    t58.e(xj1Var4, ra3Var, sn4VarD4);
                    t58.e(xj1Var3, ra3Var, qk5VarL4);
                    hi0.r(iHashCode4, ra3Var, xj1Var2, ra3Var);
                    t58.e(xj1Var, ra3Var, lu4VarD4);
                    lu4 lu4VarC3 = r48.d(nt6.o(ze9.i(nt6.b(iu4.b, 1.0f), f2), f5, 0.0f, 2), a01Var.b(ef1Var3), ns4.a(er3Var3)).c(f(bmVarF, jC, a01Var, f3));
                    sn4 sn4VarD5 = o70.d(b30Var, false);
                    int iHashCode5 = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL5 = ra3Var.l();
                    lu4 lu4VarD5 = x29.d(ra3Var, lu4VarC3);
                    ra3Var.e0();
                    if (ra3Var.S) {
                        ra3Var.k(x83Var);
                    } else {
                        ra3Var.n0();
                    }
                    t58.e(xj1Var4, ra3Var, sn4VarD5);
                    t58.e(xj1Var3, ra3Var, qk5VarL5);
                    hi0.r(iHashCode5, ra3Var, xj1Var2, ra3Var);
                    t58.e(xj1Var, ra3Var, lu4VarD5);
                    if (zg5Var3 != 0) {
                        ra3Var.a0(1698416882);
                        zg5 zg5Var7 = zg5Var3;
                        a(zg5Var7, z7, str7, hd7Var, jC, f3, false, b30Var, ra3Var, (i9 & 14) | 14155784 | (i9 & 112));
                        zg5Var4 = zg5Var7;
                        z9 = z7;
                        ra3Var.p(false);
                        z12 = false;
                    } else {
                        z9 = z7;
                        zg5Var4 = zg5Var3;
                        ra3Var.a0(1698422895);
                        er3VarB = ns4.b(er3Var3);
                        er3Var2 = er3.W;
                        if (er3VarB != er3Var2) {
                            z10 = true;
                        } else {
                            z10 = true;
                        }
                        er3VarB2 = ns4.b(er3Var3);
                        if (er3VarB2 != er3Var2) {
                            z11 = true;
                        } else {
                            z11 = true;
                        }
                        b(str7, hd7Var, jC, f3, false, 3, z10, z11, ra3Var, 24576, 0);
                        z12 = false;
                        ra3Var.p(false);
                    }
                    ra3Var.p(true);
                    ra3Var.p(true);
                    ra3Var.p(z12);
                    m16VarT2 = ra3Var.t();
                    if (m16VarT2 != null) {
                        final zg5 zg5Var8 = zg5Var4;
                        final int i18 = 0;
                        final boolean z14 = z9;
                        final String str11 = str5;
                        m16VarT2.d = new n93() { // from class: g97
                            @Override // defpackage.n93
                            public final Object k(Object obj, Object obj2) {
                                int i19 = i18;
                                mm7 mm7Var = mm7.a;
                                int i110 = i2;
                                int i111 = i;
                                switch (i19) {
                                    case 0:
                                        ((Integer) obj2).getClass();
                                        int iJ = hv9.j(i111 | 1);
                                        int iJ2 = hv9.j(i110);
                                        f9a.e(lu4Var, a01Var, j, f, o9Var, f2, ef1Var3, str11, str8, hs4Var, zg5Var8, z14, (ra3) obj, iJ, iJ2, i3);
                                        break;
                                    default:
                                        ((Integer) obj2).getClass();
                                        int iJ3 = hv9.j(i111 | 1);
                                        int iJ4 = hv9.j(i110);
                                        f9a.e(lu4Var, a01Var, j, f, o9Var, f2, ef1Var3, str11, str8, hs4Var, zg5Var8, z14, (ra3) obj, iJ3, iJ4, i3);
                                        break;
                                }
                                return mm7Var;
                            }
                        };
                        return;
                    }
                    return;
                }
                z6 = z5;
                String str12 = str5;
                ef1 ef1Var5 = ef1Var3;
                ra3Var.a0(-1674382981);
                ra3Var.p(false);
                lu4 lu4VarC4 = lu4Var.c(f(bmVarF, jC, a01Var, f));
                sn4 sn4VarD6 = o70.d(b30Var, false);
                int iHashCode6 = Long.hashCode(ra3Var.T);
                qk5 qk5VarL6 = ra3Var.l();
                lu4 lu4VarD6 = x29.d(ra3Var, lu4VarC4);
                qk1.h.getClass();
                ra3Var.e0();
                if (ra3Var.S) {
                    ra3Var.k(x83Var);
                } else {
                    ra3Var.n0();
                }
                t58.e(xj1Var4, ra3Var, sn4VarD6);
                t58.e(xj1Var3, ra3Var, qk5VarL6);
                hi0.r(iHashCode6, ra3Var, xj1Var2, ra3Var);
                t58.e(xj1Var, ra3Var, lu4VarD6);
                if (zg5Var3 != 0) {
                    ra3Var.a0(1280716609);
                    a(zg5Var3, z6, str7, hd7VarI, jC, f, true, o9Var, ra3Var, (i9 & 14) | 1572872 | (i9 & 112) | ((i7 << 6) & 458752) | ((i7 << 9) & 29360128));
                    o9Var2 = o9Var;
                    ra3Var.p(false);
                } else {
                    o9Var2 = o9Var;
                    ra3Var.a0(1280720339);
                    if (oz3.d(o9Var2, ro3.a0)) {
                        i12 = 6;
                    } else if (oz3.d(o9Var2, ro3.Y)) {
                        i12 = 5;
                    } else {
                        i12 = 3;
                    }
                    b(str7, hd7VarI, jC, f, true, i12, false, false, ra3Var, (i7 & 7168) | 24576, 192);
                    ra3Var.p(false);
                }
                ra3Var.p(true);
                ef1Var2 = ef1Var5;
                str3 = str12;
                zg5Var2 = zg5Var3;
                z4 = z6;
                str4 = str6;
            } else {
                o9Var2 = o9Var;
                ra3Var.U();
                ef1Var2 = ef1Var;
                str3 = str;
                str4 = str2;
                zg5Var2 = zg5Var;
                z4 = z;
            }
            m16VarT = ra3Var.t();
            if (m16VarT != null) {
                final int i19 = 1;
                final o9 o9Var4 = o9Var2;
                m16VarT.d = new n93() { // from class: g97
                    @Override // defpackage.n93
                    public final Object k(Object obj, Object obj2) {
                        int i110 = i19;
                        mm7 mm7Var = mm7.a;
                        int i111 = i2;
                        int i112 = i;
                        switch (i110) {
                            case 0:
                                ((Integer) obj2).getClass();
                                int iJ = hv9.j(i112 | 1);
                                int iJ2 = hv9.j(i111);
                                f9a.e(lu4Var, a01Var, j, f, o9Var4, f2, ef1Var2, str3, str4, hs4Var, zg5Var2, z4, (ra3) obj, iJ, iJ2, i3);
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                int iJ3 = hv9.j(i112 | 1);
                                int iJ4 = hv9.j(i111);
                                f9a.e(lu4Var, a01Var, j, f, o9Var4, f2, ef1Var2, str3, str4, hs4Var, zg5Var2, z4, (ra3) obj, iJ3, iJ4, i3);
                                break;
                        }
                        return mm7Var;
                    }
                };
            }
        }
        i4 |= 12582912;
        i5 = i3 & 256;
        if (i5 != 0) {
            i4 |= 100663296;
        } else if ((i & 100663296) == 0) {
            if (ra3Var.f(str2)) {
                i6 = 67108864;
            } else {
                i6 = 33554432;
            }
            i4 |= i6;
        }
        if ((i & 805306368) == 0) {
            if (ra3Var.f(hs4Var)) {
                i13 = 536870912;
            } else {
                i13 = 268435456;
            }
            i4 |= i13;
        }
        i7 = i4;
        i8 = i3 & 1024;
        if (i8 != 0) {
            i9 = i2 | 6;
        } else if ((i2 & 6) == 0) {
            if ((i2 & 8) == 0) {
                zH = ra3Var.f(zg5Var);
            } else {
                zH = ra3Var.h(zg5Var);
            }
            i9 = i2 | (zH ? 4 : 2);
        } else {
            i9 = i2;
        }
        i10 = i3 & 2048;
        if (i10 != 0) {
            if ((i2 & 48) == 0) {
                i9 |= ra3Var.g(z) ? 32 : 16;
            }
            i11 = i7 & 306783379;
            z2 = false;
            if (i11 == 306783378) {
                z3 = true;
            } else {
                z3 = true;
            }
            if (ra3Var.R(i7 & 1, z3)) {
                if (i14 != 0) {
                    ef1Var3 = null;
                } else {
                    ef1Var3 = ef1Var;
                }
                if (i15 != 0) {
                    str5 = null;
                } else {
                    str5 = str;
                }
                if (i5 != 0) {
                    str6 = null;
                } else {
                    str6 = str2;
                }
                if (i8 != 0) {
                    zg5Var3 = null;
                } else {
                    zg5Var3 = zg5Var;
                }
                if (i10 != 0) {
                    z5 = true;
                } else {
                    z5 = z;
                }
                if (str5 == null) {
                    ra3Var.a0(1331377200);
                    num = a01Var.i;
                    if (num == null) {
                        ra3Var.a0(-1677006016);
                        ra3Var.p(false);
                        strC = null;
                    } else {
                        ra3Var.a0(-1677006015);
                        strC = p6a.c(num.intValue(), ra3Var);
                        z2 = false;
                        ra3Var.p(false);
                    }
                    if (strC == null) {
                        strC = "";
                    }
                    ra3Var.p(z2);
                } else {
                    ra3Var.a0(1331375185);
                    ra3Var.p(false);
                    strC = str5;
                }
                hd7VarI = i(((hn4) ra3Var.j(jn4.a)).b.h, j);
                jC = a01Var.c(ef1Var3);
                if (a01Var.e()) {
                    ra3Var.a0(-1676603946);
                    ra3Var.p(false);
                    bmVarF = null;
                } else {
                    ra3Var.a0(-1676603946);
                    ra3Var.p(false);
                    bmVarF = null;
                }
                er3Var = er3.U;
                str7 = strC;
                x83Var = u64.M0;
                if (er3Var3 != er3Var) {
                    ra3Var.a0(-1676189661);
                    jaa.a(j);
                    long j4 = j & 1095216660480L;
                    long jG3 = jaa.g(kd7.c(j) * 0.81f, j4);
                    jaa.a(j);
                    hd7VarA = hd7.a(hd7VarI, 0L, jG3, null, null, 0L, jaa.g(kd7.c(j) * 0.81f, j4), null, null, 0, 16646141);
                    ch2Var = new ch2(f - f2);
                    z7 = z5;
                    ch2Var2 = new ch2(0.0f);
                    if (ch2Var.compareTo(ch2Var2) < 0) {
                        ch2Var = ch2Var2;
                    }
                    wc7VarC = caa.c(ra3Var);
                    dc2Var = (dc2) ra3Var.j(ol1.h);
                    if ((i7 & 234881024) == 67108864) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    boolean zF3 = z8 | ra3Var.f(hd7VarA) | ra3Var.f(wc7VarC) | ra3Var.f(dc2Var);
                    f3 = ch2Var.U;
                    zC = zF3 | ra3Var.c(f3);
                    objO = ra3Var.O();
                    if (zC) {
                        if (str6 == null) {
                            hd7Var = hd7VarA;
                            fA0 = 0.0f;
                        } else {
                            hd7Var = hd7VarA;
                            fA0 = (2.0f * f3) + dc2Var.A0((int) (wc7.a(wc7VarC, str6, hd7Var, 1, 0L, 996).c >> 32));
                        }
                        objO = new ch2(fA0);
                        ra3Var.k0(objO);
                    } else {
                        if (str6 == null) {
                            hd7Var = hd7VarA;
                            fA0 = 0.0f;
                        } else {
                            hd7Var = hd7VarA;
                            fA0 = (2.0f * f3) + dc2Var.A0((int) (wc7.a(wc7VarC, str6, hd7Var, 1, 0L, 996).c >> 32));
                        }
                        objO = new ch2(fA0);
                        ra3Var.k0(objO);
                    }
                    float f6 = ((ch2) objO).U;
                    sn4 sn4VarD7 = o70.d(o9Var, false);
                    str8 = str6;
                    int iHashCode7 = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL7 = ra3Var.l();
                    lu4 lu4VarD7 = x29.d(ra3Var, lu4Var);
                    qk1.h.getClass();
                    ra3Var.e0();
                    if (ra3Var.S) {
                        ra3Var.k(x83Var);
                    } else {
                        ra3Var.n0();
                    }
                    t58.e(xj1Var4, ra3Var, sn4VarD7);
                    t58.e(xj1Var3, ra3Var, qk5VarL7);
                    hi0.r(iHashCode7, ra3Var, xj1Var2, ra3Var);
                    t58.e(xj1Var, ra3Var, lu4VarD7);
                    lu4 lu4VarC5 = r48.d(nt6.o(ze9.i(nt6.b(iu4.b, 1.0f), f2), f6, 0.0f, 2), a01Var.b(ef1Var3), ns4.a(er3Var3)).c(f(bmVarF, jC, a01Var, f3));
                    sn4 sn4VarD8 = o70.d(b30Var, false);
                    int iHashCode8 = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL8 = ra3Var.l();
                    lu4 lu4VarD8 = x29.d(ra3Var, lu4VarC5);
                    ra3Var.e0();
                    if (ra3Var.S) {
                        ra3Var.k(x83Var);
                    } else {
                        ra3Var.n0();
                    }
                    t58.e(xj1Var4, ra3Var, sn4VarD8);
                    t58.e(xj1Var3, ra3Var, qk5VarL8);
                    hi0.r(iHashCode8, ra3Var, xj1Var2, ra3Var);
                    t58.e(xj1Var, ra3Var, lu4VarD8);
                    if (zg5Var3 != 0) {
                        ra3Var.a0(1698416882);
                        zg5 zg5Var9 = zg5Var3;
                        a(zg5Var9, z7, str7, hd7Var, jC, f3, false, b30Var, ra3Var, (i9 & 14) | 14155784 | (i9 & 112));
                        zg5Var4 = zg5Var9;
                        z9 = z7;
                        ra3Var.p(false);
                        z12 = false;
                    } else {
                        z9 = z7;
                        zg5Var4 = zg5Var3;
                        ra3Var.a0(1698422895);
                        er3VarB = ns4.b(er3Var3);
                        er3Var2 = er3.W;
                        if (er3VarB != er3Var2) {
                            z10 = true;
                        } else {
                            z10 = true;
                        }
                        er3VarB2 = ns4.b(er3Var3);
                        if (er3VarB2 != er3Var2) {
                            z11 = true;
                        } else {
                            z11 = true;
                        }
                        b(str7, hd7Var, jC, f3, false, 3, z10, z11, ra3Var, 24576, 0);
                        z12 = false;
                        ra3Var.p(false);
                    }
                    ra3Var.p(true);
                    ra3Var.p(true);
                    ra3Var.p(z12);
                    m16VarT2 = ra3Var.t();
                    if (m16VarT2 != null) {
                        final zg5 zg5Var10 = zg5Var4;
                        final int i110 = 0;
                        final boolean z15 = z9;
                        final String str13 = str5;
                        m16VarT2.d = new n93() { // from class: g97
                            @Override // defpackage.n93
                            public final Object k(Object obj, Object obj2) {
                                int i111 = i110;
                                mm7 mm7Var = mm7.a;
                                int i112 = i2;
                                int i113 = i;
                                switch (i111) {
                                    case 0:
                                        ((Integer) obj2).getClass();
                                        int iJ = hv9.j(i113 | 1);
                                        int iJ2 = hv9.j(i112);
                                        f9a.e(lu4Var, a01Var, j, f, o9Var, f2, ef1Var3, str13, str8, hs4Var, zg5Var10, z15, (ra3) obj, iJ, iJ2, i3);
                                        break;
                                    default:
                                        ((Integer) obj2).getClass();
                                        int iJ3 = hv9.j(i113 | 1);
                                        int iJ4 = hv9.j(i112);
                                        f9a.e(lu4Var, a01Var, j, f, o9Var, f2, ef1Var3, str13, str8, hs4Var, zg5Var10, z15, (ra3) obj, iJ3, iJ4, i3);
                                        break;
                                }
                                return mm7Var;
                            }
                        };
                        return;
                    }
                    return;
                }
                z6 = z5;
                String str14 = str5;
                ef1 ef1Var6 = ef1Var3;
                ra3Var.a0(-1674382981);
                ra3Var.p(false);
                lu4 lu4VarC6 = lu4Var.c(f(bmVarF, jC, a01Var, f));
                sn4 sn4VarD9 = o70.d(b30Var, false);
                int iHashCode9 = Long.hashCode(ra3Var.T);
                qk5 qk5VarL9 = ra3Var.l();
                lu4 lu4VarD9 = x29.d(ra3Var, lu4VarC6);
                qk1.h.getClass();
                ra3Var.e0();
                if (ra3Var.S) {
                    ra3Var.k(x83Var);
                } else {
                    ra3Var.n0();
                }
                t58.e(xj1Var4, ra3Var, sn4VarD9);
                t58.e(xj1Var3, ra3Var, qk5VarL9);
                hi0.r(iHashCode9, ra3Var, xj1Var2, ra3Var);
                t58.e(xj1Var, ra3Var, lu4VarD9);
                if (zg5Var3 != 0) {
                    ra3Var.a0(1280716609);
                    a(zg5Var3, z6, str7, hd7VarI, jC, f, true, o9Var, ra3Var, (i9 & 14) | 1572872 | (i9 & 112) | ((i7 << 6) & 458752) | ((i7 << 9) & 29360128));
                    o9Var2 = o9Var;
                    ra3Var.p(false);
                } else {
                    o9Var2 = o9Var;
                    ra3Var.a0(1280720339);
                    if (oz3.d(o9Var2, ro3.a0)) {
                        i12 = 6;
                    } else if (oz3.d(o9Var2, ro3.Y)) {
                        i12 = 5;
                    } else {
                        i12 = 3;
                    }
                    b(str7, hd7VarI, jC, f, true, i12, false, false, ra3Var, (i7 & 7168) | 24576, 192);
                    ra3Var.p(false);
                }
                ra3Var.p(true);
                ef1Var2 = ef1Var6;
                str3 = str14;
                zg5Var2 = zg5Var3;
                z4 = z6;
                str4 = str6;
            } else {
                o9Var2 = o9Var;
                ra3Var.U();
                ef1Var2 = ef1Var;
                str3 = str;
                str4 = str2;
                zg5Var2 = zg5Var;
                z4 = z;
            }
            m16VarT = ra3Var.t();
            if (m16VarT != null) {
                final int i111 = 1;
                final o9 o9Var5 = o9Var2;
                m16VarT.d = new n93() { // from class: g97
                    @Override // defpackage.n93
                    public final Object k(Object obj, Object obj2) {
                        int i112 = i111;
                        mm7 mm7Var = mm7.a;
                        int i113 = i2;
                        int i114 = i;
                        switch (i112) {
                            case 0:
                                ((Integer) obj2).getClass();
                                int iJ = hv9.j(i114 | 1);
                                int iJ2 = hv9.j(i113);
                                f9a.e(lu4Var, a01Var, j, f, o9Var5, f2, ef1Var2, str3, str4, hs4Var, zg5Var2, z4, (ra3) obj, iJ, iJ2, i3);
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                int iJ3 = hv9.j(i114 | 1);
                                int iJ4 = hv9.j(i113);
                                f9a.e(lu4Var, a01Var, j, f, o9Var5, f2, ef1Var2, str3, str4, hs4Var, zg5Var2, z4, (ra3) obj, iJ3, iJ4, i3);
                                break;
                        }
                        return mm7Var;
                    }
                };
            }
        }
        i9 |= 48;
        i11 = i7 & 306783379;
        z2 = false;
        if (i11 == 306783378) {
            z3 = true;
        } else {
            z3 = true;
        }
        if (ra3Var.R(i7 & 1, z3)) {
            if (i14 != 0) {
                ef1Var3 = null;
            } else {
                ef1Var3 = ef1Var;
            }
            if (i15 != 0) {
                str5 = null;
            } else {
                str5 = str;
            }
            if (i5 != 0) {
                str6 = null;
            } else {
                str6 = str2;
            }
            if (i8 != 0) {
                zg5Var3 = null;
            } else {
                zg5Var3 = zg5Var;
            }
            if (i10 != 0) {
                z5 = true;
            } else {
                z5 = z;
            }
            if (str5 == null) {
                ra3Var.a0(1331377200);
                num = a01Var.i;
                if (num == null) {
                    ra3Var.a0(-1677006016);
                    ra3Var.p(false);
                    strC = null;
                } else {
                    ra3Var.a0(-1677006015);
                    strC = p6a.c(num.intValue(), ra3Var);
                    z2 = false;
                    ra3Var.p(false);
                }
                if (strC == null) {
                    strC = "";
                }
                ra3Var.p(z2);
            } else {
                ra3Var.a0(1331375185);
                ra3Var.p(false);
                strC = str5;
            }
            hd7VarI = i(((hn4) ra3Var.j(jn4.a)).b.h, j);
            jC = a01Var.c(ef1Var3);
            if (a01Var.e()) {
                ra3Var.a0(-1676603946);
                ra3Var.p(false);
                bmVarF = null;
            } else {
                ra3Var.a0(-1676603946);
                ra3Var.p(false);
                bmVarF = null;
            }
            er3Var = er3.U;
            str7 = strC;
            x83Var = u64.M0;
            if (er3Var3 != er3Var) {
                ra3Var.a0(-1676189661);
                jaa.a(j);
                long j5 = j & 1095216660480L;
                long jG4 = jaa.g(kd7.c(j) * 0.81f, j5);
                jaa.a(j);
                hd7VarA = hd7.a(hd7VarI, 0L, jG4, null, null, 0L, jaa.g(kd7.c(j) * 0.81f, j5), null, null, 0, 16646141);
                ch2Var = new ch2(f - f2);
                z7 = z5;
                ch2Var2 = new ch2(0.0f);
                if (ch2Var.compareTo(ch2Var2) < 0) {
                    ch2Var = ch2Var2;
                }
                wc7VarC = caa.c(ra3Var);
                dc2Var = (dc2) ra3Var.j(ol1.h);
                if ((i7 & 234881024) == 67108864) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                boolean zF4 = z8 | ra3Var.f(hd7VarA) | ra3Var.f(wc7VarC) | ra3Var.f(dc2Var);
                f3 = ch2Var.U;
                zC = zF4 | ra3Var.c(f3);
                objO = ra3Var.O();
                if (zC) {
                    if (str6 == null) {
                        hd7Var = hd7VarA;
                        fA0 = 0.0f;
                    } else {
                        hd7Var = hd7VarA;
                        fA0 = (2.0f * f3) + dc2Var.A0((int) (wc7.a(wc7VarC, str6, hd7Var, 1, 0L, 996).c >> 32));
                    }
                    objO = new ch2(fA0);
                    ra3Var.k0(objO);
                } else {
                    if (str6 == null) {
                        hd7Var = hd7VarA;
                        fA0 = 0.0f;
                    } else {
                        hd7Var = hd7VarA;
                        fA0 = (2.0f * f3) + dc2Var.A0((int) (wc7.a(wc7VarC, str6, hd7Var, 1, 0L, 996).c >> 32));
                    }
                    objO = new ch2(fA0);
                    ra3Var.k0(objO);
                }
                float f7 = ((ch2) objO).U;
                sn4 sn4VarD10 = o70.d(o9Var, false);
                str8 = str6;
                int iHashCode10 = Long.hashCode(ra3Var.T);
                qk5 qk5VarL10 = ra3Var.l();
                lu4 lu4VarD10 = x29.d(ra3Var, lu4Var);
                qk1.h.getClass();
                ra3Var.e0();
                if (ra3Var.S) {
                    ra3Var.k(x83Var);
                } else {
                    ra3Var.n0();
                }
                t58.e(xj1Var4, ra3Var, sn4VarD10);
                t58.e(xj1Var3, ra3Var, qk5VarL10);
                hi0.r(iHashCode10, ra3Var, xj1Var2, ra3Var);
                t58.e(xj1Var, ra3Var, lu4VarD10);
                lu4 lu4VarC7 = r48.d(nt6.o(ze9.i(nt6.b(iu4.b, 1.0f), f2), f7, 0.0f, 2), a01Var.b(ef1Var3), ns4.a(er3Var3)).c(f(bmVarF, jC, a01Var, f3));
                sn4 sn4VarD11 = o70.d(b30Var, false);
                int iHashCode11 = Long.hashCode(ra3Var.T);
                qk5 qk5VarL11 = ra3Var.l();
                lu4 lu4VarD11 = x29.d(ra3Var, lu4VarC7);
                ra3Var.e0();
                if (ra3Var.S) {
                    ra3Var.k(x83Var);
                } else {
                    ra3Var.n0();
                }
                t58.e(xj1Var4, ra3Var, sn4VarD11);
                t58.e(xj1Var3, ra3Var, qk5VarL11);
                hi0.r(iHashCode11, ra3Var, xj1Var2, ra3Var);
                t58.e(xj1Var, ra3Var, lu4VarD11);
                if (zg5Var3 != 0) {
                    ra3Var.a0(1698416882);
                    zg5 zg5Var11 = zg5Var3;
                    a(zg5Var11, z7, str7, hd7Var, jC, f3, false, b30Var, ra3Var, (i9 & 14) | 14155784 | (i9 & 112));
                    zg5Var4 = zg5Var11;
                    z9 = z7;
                    ra3Var.p(false);
                    z12 = false;
                } else {
                    z9 = z7;
                    zg5Var4 = zg5Var3;
                    ra3Var.a0(1698422895);
                    er3VarB = ns4.b(er3Var3);
                    er3Var2 = er3.W;
                    if (er3VarB != er3Var2) {
                        z10 = true;
                    } else {
                        z10 = true;
                    }
                    er3VarB2 = ns4.b(er3Var3);
                    if (er3VarB2 != er3Var2) {
                        z11 = true;
                    } else {
                        z11 = true;
                    }
                    b(str7, hd7Var, jC, f3, false, 3, z10, z11, ra3Var, 24576, 0);
                    z12 = false;
                    ra3Var.p(false);
                }
                ra3Var.p(true);
                ra3Var.p(true);
                ra3Var.p(z12);
                m16VarT2 = ra3Var.t();
                if (m16VarT2 != null) {
                    final zg5 zg5Var12 = zg5Var4;
                    final int i112 = 0;
                    final boolean z16 = z9;
                    final String str15 = str5;
                    m16VarT2.d = new n93() { // from class: g97
                        @Override // defpackage.n93
                        public final Object k(Object obj, Object obj2) {
                            int i113 = i112;
                            mm7 mm7Var = mm7.a;
                            int i114 = i2;
                            int i115 = i;
                            switch (i113) {
                                case 0:
                                    ((Integer) obj2).getClass();
                                    int iJ = hv9.j(i115 | 1);
                                    int iJ2 = hv9.j(i114);
                                    f9a.e(lu4Var, a01Var, j, f, o9Var, f2, ef1Var3, str15, str8, hs4Var, zg5Var12, z16, (ra3) obj, iJ, iJ2, i3);
                                    break;
                                default:
                                    ((Integer) obj2).getClass();
                                    int iJ3 = hv9.j(i115 | 1);
                                    int iJ4 = hv9.j(i114);
                                    f9a.e(lu4Var, a01Var, j, f, o9Var, f2, ef1Var3, str15, str8, hs4Var, zg5Var12, z16, (ra3) obj, iJ3, iJ4, i3);
                                    break;
                            }
                            return mm7Var;
                        }
                    };
                    return;
                }
                return;
            }
            z6 = z5;
            String str16 = str5;
            ef1 ef1Var7 = ef1Var3;
            ra3Var.a0(-1674382981);
            ra3Var.p(false);
            lu4 lu4VarC8 = lu4Var.c(f(bmVarF, jC, a01Var, f));
            sn4 sn4VarD12 = o70.d(b30Var, false);
            int iHashCode12 = Long.hashCode(ra3Var.T);
            qk5 qk5VarL12 = ra3Var.l();
            lu4 lu4VarD12 = x29.d(ra3Var, lu4VarC8);
            qk1.h.getClass();
            ra3Var.e0();
            if (ra3Var.S) {
                ra3Var.k(x83Var);
            } else {
                ra3Var.n0();
            }
            t58.e(xj1Var4, ra3Var, sn4VarD12);
            t58.e(xj1Var3, ra3Var, qk5VarL12);
            hi0.r(iHashCode12, ra3Var, xj1Var2, ra3Var);
            t58.e(xj1Var, ra3Var, lu4VarD12);
            if (zg5Var3 != 0) {
                ra3Var.a0(1280716609);
                a(zg5Var3, z6, str7, hd7VarI, jC, f, true, o9Var, ra3Var, (i9 & 14) | 1572872 | (i9 & 112) | ((i7 << 6) & 458752) | ((i7 << 9) & 29360128));
                o9Var2 = o9Var;
                ra3Var.p(false);
            } else {
                o9Var2 = o9Var;
                ra3Var.a0(1280720339);
                if (oz3.d(o9Var2, ro3.a0)) {
                    i12 = 6;
                } else if (oz3.d(o9Var2, ro3.Y)) {
                    i12 = 5;
                } else {
                    i12 = 3;
                }
                b(str7, hd7VarI, jC, f, true, i12, false, false, ra3Var, (i7 & 7168) | 24576, 192);
                ra3Var.p(false);
            }
            ra3Var.p(true);
            ef1Var2 = ef1Var7;
            str3 = str16;
            zg5Var2 = zg5Var3;
            z4 = z6;
            str4 = str6;
        } else {
            o9Var2 = o9Var;
            ra3Var.U();
            ef1Var2 = ef1Var;
            str3 = str;
            str4 = str2;
            zg5Var2 = zg5Var;
            z4 = z;
        }
        m16VarT = ra3Var.t();
        if (m16VarT != null) {
            final int i113 = 1;
            final o9 o9Var6 = o9Var2;
            m16VarT.d = new n93() { // from class: g97
                @Override // defpackage.n93
                public final Object k(Object obj, Object obj2) {
                    int i114 = i113;
                    mm7 mm7Var = mm7.a;
                    int i115 = i2;
                    int i116 = i;
                    switch (i114) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int iJ = hv9.j(i116 | 1);
                            int iJ2 = hv9.j(i115);
                            f9a.e(lu4Var, a01Var, j, f, o9Var6, f2, ef1Var2, str3, str4, hs4Var, zg5Var2, z4, (ra3) obj, iJ, iJ2, i3);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int iJ3 = hv9.j(i116 | 1);
                            int iJ4 = hv9.j(i115);
                            f9a.e(lu4Var, a01Var, j, f, o9Var6, f2, ef1Var2, str3, str4, hs4Var, zg5Var2, z4, (ra3) obj, iJ3, iJ4, i3);
                            break;
                    }
                    return mm7Var;
                }
            };
        }
    }

    public static final lu4 f(bm bmVar, long j, a01 a01Var, float f) {
        lu4 lu4VarD;
        iu4 iu4Var = iu4.b;
        return (bmVar == null || (lu4VarD = l79.d(iu4Var, new gs6(bmVar, 2), j, a01Var.l, a01Var.m, f, 48)) == null) ? iu4Var : lu4VarD;
    }

    public static final k35 g(w56 w56Var) {
        s90 s90VarK0;
        int i = w56Var.X;
        long j = w56Var.f0;
        long j2 = w56Var.g0;
        gj3 gj3Var = w56Var.Z;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = gj3Var.iterator();
        while (true) {
            i0 i0Var = (i0) it;
            if (!i0Var.hasNext()) {
                break;
            }
            ch5 ch5Var = (ch5) i0Var.next();
            String str = (String) ch5Var.U;
            String str2 = (String) ch5Var.V;
            String lowerCase = str.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            Object arrayList = linkedHashMap.get(lowerCase);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(lowerCase, arrayList);
            }
            ((List) arrayList).add(str2);
        }
        h35 h35Var = new h35(xl4.j(linkedHashMap));
        z56 z56Var = w56Var.a0;
        return new k35(i, j, j2, h35Var, (z56Var == null || (s90VarK0 = z56Var.k0()) == null) ? null : new ox6(s90VarK0), w56Var);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0072  */
    /* JADX WARN: Code duplicated, block: B:26:0x008e A[LOOP:1: B:24:0x0088->B:26:0x008e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final l46 h(j35 j35Var, sp1 sp1Var) {
        qd0 qd0Var;
        kf1 kf1Var;
        String str;
        kf1 kf1Var2;
        j35 j35Var2;
        n46 n46Var;
        ArrayList arrayList;
        String str2;
        if (sp1Var instanceof qd0) {
            qd0Var = (qd0) sp1Var;
            int i = qd0Var.Y;
            if ((i & Integer.MIN_VALUE) != 0) {
                qd0Var.Y = i - Integer.MIN_VALUE;
            } else {
                qd0Var = new qd0(sp1Var);
            }
        } else {
            qd0Var = new qd0(sp1Var);
        }
        Object obj = qd0Var.X;
        int i2 = qd0Var.Y;
        kf1 kf1Var3 = null;
        if (i2 != 0) {
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fy9.e(obj);
            ic0 ic0Var = (ic0) obj;
            if (ic0Var != null) {
                int i3 = p46.a;
                n46Var = new n46(ic0Var);
                j35Var2 = null;
                kf1Var2 = null;
                str = null;
            } else {
                j35Var = null;
                kf1Var = null;
                kf1Var2 = null;
                str = null;
            }
            kf1Var3.H(str, n46Var);
            h35 h35Var = j35Var2.c;
            arrayList = new ArrayList(20);
            for (Map.Entry entry : h35Var.a.entrySet()) {
                str2 = (String) entry.getKey();
                for (String str3 : (List) entry.getValue()) {
                    str2.getClass();
                    str3.getClass();
                    a69.f(str2);
                    arrayList.add(str2);
                    arrayList.add(r27.Z(str3).toString());
                }
            }
            gj3 gj3Var = new gj3((String[]) arrayList.toArray(new String[0]));
            kf1Var2.getClass();
            kf1Var2.X = gj3Var.e();
            return new l46(kf1Var2);
        }
        fy9.e(obj);
        kf1Var = new kf1(12);
        kf1Var.O(j35Var.a);
        str = j35Var.b;
        kf1Var2 = kf1Var;
        kf1 kf1Var4 = kf1Var;
        j35Var2 = j35Var;
        n46Var = null;
        kf1Var3 = kf1Var4;
        kf1Var3.H(str, n46Var);
        h35 h35Var2 = j35Var2.c;
        arrayList = new ArrayList(20);
        while (r5.hasNext()) {
            str2 = (String) entry.getKey();
            while (r1.hasNext()) {
                str2.getClass();
                str3.getClass();
                a69.f(str2);
                arrayList.add(str2);
                arrayList.add(r27.Z(str3).toString());
            }
        }
        gj3 gj3Var2 = new gj3((String[]) arrayList.toArray(new String[0]));
        kf1Var2.getClass();
        kf1Var2.X = gj3Var2.e();
        return new l46(kf1Var2);
    }

    public static final hd7 i(hd7 hd7Var, long j) {
        hd7Var.getClass();
        return hd7.a(hd7Var, 0L, j, n63.c0, null, jaa.f(0), j, new om5(), new bd4(yc4.b, 17, 0), 0, 15073081);
    }

    public static final z83 j(ra3 ra3Var) {
        Object objC = caa.c(ra3Var);
        hd7 hd7Var = ((hn4) ra3Var.j(jn4.a)).b.h;
        dc2 dc2Var = (dc2) ra3Var.j(ol1.h);
        Object obj = (Resources) ra3Var.j(id.c);
        boolean zF = ra3Var.f(objC) | ra3Var.f(hd7Var) | ra3Var.f(dc2Var) | ra3Var.f(obj);
        Object objO = ra3Var.O();
        if (zF || objO == wk1.a) {
            objO = new u45(13, obj, objC, i(hd7Var, dc2Var.s0(100.0f)));
            ra3Var.k0(objO);
        }
        return (z83) objO;
    }

    public static final float k(Resources resources, wc7 wc7Var, hd7 hd7Var, er0 er0Var, boolean z) {
        float f = 0.0f;
        if (er0Var == null) {
            return 0.0f;
        }
        if (er0Var.d(z)) {
            return gn1.c;
        }
        String strF = z ? er0Var.f(resources) : er0Var.g(resources);
        if (strF != null && strF.length() != 0) {
            f = ((int) (wc7.a(wc7Var, strF, hd7Var, 1, 0L, 996).c >> 32)) / 100.0f;
        }
        return f * (er0Var.e(z) ? 0.81f : 1.0f);
    }
}
