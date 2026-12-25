package defpackage;

import android.graphics.Bitmap;
import android.os.Looper;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class dv9 {
    public static final void a(ed0 ed0Var, qx0 qx0Var, ra3 ra3Var, int i) {
        m16 m16VarT;
        m81 m81Var;
        int iJ;
        ra3Var.c0(889950783);
        int i2 = 2;
        int i3 = (ra3Var.h(ed0Var) ? 4 : 2) | i | (ra3Var.h(qx0Var) ? 32 : 16);
        if (ra3Var.R(i3 & 1, (i3 & 19) != 18)) {
            oy4 oy4VarC = a5a.c(qx0Var.I, ra3Var);
            final vd6 vd6Var = (vd6) a5a.c(qx0Var.o, ra3Var).getValue();
            if (vd6Var == null) {
                m16VarT = ra3Var.t();
                if (m16VarT == null) {
                    return;
                } else {
                    m81Var = new m81(ed0Var, qx0Var, i, i2);
                }
            } else {
                qz6 qz6VarB = wj.b(oz3.d(oy4VarC.getValue(), wz0.a) ? 1.0f : 0.0f, u2a.f(350, 0, null, 6), null, ra3Var, 48, 28);
                dx5 dx5Var = ol1.h;
                dc2 dc2Var = (dc2) ra3Var.j(dx5Var);
                float f = gn1.a;
                final float fC = dc2Var.C(14.0f);
                float fA0 = ((dc2) ra3Var.j(dx5Var)).A0(vd6Var.h);
                float fA1 = ((dc2) ra3Var.j(dx5Var)).A0(vd6Var.i);
                Object objO = ra3Var.O();
                Object obj = wk1.a;
                if (objO == obj) {
                    objO = 2;
                    ra3Var.k0(objO);
                }
                final int iIntValue = ((Number) objO).intValue();
                oy4 oy4VarC2 = a5a.c(qx0Var.M0, ra3Var);
                boolean zG = ra3Var.g(((Boolean) oy4VarC2.getValue()).booleanValue());
                Object objO2 = ra3Var.O();
                if (zG || objO2 == obj) {
                    if (((Boolean) oy4VarC2.getValue()).booleanValue()) {
                        ed0Var.t().getClass();
                        iJ = (int) ((ed0Var.N + 1.0f) * 560.0f);
                    } else {
                        iJ = ed0Var.j();
                    }
                    objO2 = Integer.valueOf(ln4.i(iJ * 0.8f));
                    ra3Var.k0(objO2);
                }
                int iIntValue2 = ((Number) objO2).intValue();
                boolean zG2 = ra3Var.g(((Boolean) oy4VarC2.getValue()).booleanValue());
                Object objO3 = ra3Var.O();
                if (zG2 || objO3 == obj) {
                    objO3 = ((Boolean) oy4VarC2.getValue()).booleanValue() ? ed0Var.t().n : ed0Var.t().m;
                    ra3Var.k0(objO3);
                }
                qz6 qz6VarB2 = wj.b(((Boolean) oy4VarC2.getValue()).booleanValue() ? 1.06f : 1.0f, new lj7(iIntValue2, 0, (km2) objO3), "scaleAnim", ra3Var, 3072, 20);
                iu4 iu4Var = iu4.b;
                lu4 lu4VarE = nt6.e(nt6.n(iu4Var, fA0 + 28.0f), fA1 + 28.0f);
                sn4 sn4VarD = o70.d(ro3.V, false);
                int iHashCode = Long.hashCode(ra3Var.T);
                qk5 qk5VarL = ra3Var.l();
                lu4 lu4VarD = x29.d(ra3Var, lu4VarE);
                qk1.h.getClass();
                ra3Var.e0();
                if (ra3Var.S) {
                    ra3Var.k(u64.M0);
                } else {
                    ra3Var.n0();
                }
                t58.e(m7a.a0, ra3Var, sn4VarD);
                t58.e(m7a.Z, ra3Var, qk5VarL);
                t58.e(m7a.b0, ra3Var, Integer.valueOf(iHashCode));
                t58.d(ra3Var);
                t58.e(m7a.Y, ra3Var, lu4VarD);
                Object objO4 = ra3Var.O();
                if (objO4 == obj) {
                    objO4 = j33.b(ef1.b, ra3Var);
                }
                final long j = ((ef1) objO4).a;
                lu4 lu4VarA = s1a.a(iu4Var, ((Number) qz6VarB.getValue()).floatValue());
                float fFloatValue = ((Number) qz6VarB2.getValue()).floatValue();
                lu4 lu4VarC = g0a.b(lu4VarA, fFloatValue, fFloatValue).c(nt6.c);
                boolean zH = ra3Var.h(vd6Var) | ra3Var.c(fC);
                Object objO5 = ra3Var.O();
                if (zH || objO5 == obj) {
                    Object obj2 = new z83() { // from class: jk7
                        @Override // defpackage.z83
                        public final Object n(Object obj3) {
                            lj2 lj2Var = (lj2) obj3;
                            lj2Var.getClass();
                            vd6 vd6Var2 = vd6Var;
                            te1 te1Var = vd6Var2.u;
                            te1 te1Var2 = te1.X;
                            long j2 = j;
                            float f2 = fC;
                            mm7 mm7Var = mm7.a;
                            if (te1Var == te1Var2) {
                                lj2.x(lj2Var, j2, lj2Var.C(4.0f) / 2.0f, (((long) Float.floatToRawIntBits((vd6Var2.i / 2.0f) + f2)) & 4294967295L) | (((long) Float.floatToRawIntBits((vd6Var2.h / 2.0f) + f2)) << 32), null, 0, 120);
                                return mm7Var;
                            }
                            float f3 = vd6Var2.h;
                            int i4 = iIntValue;
                            float f4 = i4 * 2;
                            long jFloatToRawIntBits = (((long) Float.floatToRawIntBits((vd6Var2.i - f4) + 2.0f)) & 4294967295L) | (((long) Float.floatToRawIntBits((f3 - f4) + 2.0f)) << 32);
                            float f5 = i4;
                            float fA = (vd6Var2.a() - f5) + 2.0f;
                            long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(fA)) & 4294967295L) | (((long) Float.floatToRawIntBits(fA)) << 32);
                            float f6 = te1Var == te1.W ? vd6Var2.k : 0.0f;
                            float f7 = (f2 + f5) - 1.0f;
                            lj2.K(lj2Var, j2, (((long) Float.floatToRawIntBits(f7)) & 4294967295L) | (((long) Float.floatToRawIntBits(f7)) << 32), jFloatToRawIntBits, jFloatToRawIntBits2, f6 == 0.0f ? vz2.a : new a37(lj2Var.C(f6), 0.0f, 0, 0, 30), 0.0f, 224);
                            return mm7Var;
                        }
                    };
                    ra3Var.k0(obj2);
                    objO5 = obj2;
                }
                naa.a(lu4VarC, (z83) objO5, ra3Var, 0);
                ra3Var.p(true);
            }
            m16VarT.d = m81Var;
        }
        ra3Var.U();
        m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m81Var = new m81(ed0Var, qx0Var, i, 3);
            m16VarT.d = m81Var;
        }
    }

    public static final CancellationException b(String str, Throwable th) {
        CancellationException cancellationException = new CancellationException(str);
        cancellationException.initCause(th);
        return cancellationException;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:103:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:105:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:27:0x0051  */
    /* JADX WARN: Code duplicated, block: B:29:0x0056  */
    /* JADX WARN: Code duplicated, block: B:31:0x005a  */
    /* JADX WARN: Code duplicated, block: B:33:0x0062  */
    /* JADX WARN: Code duplicated, block: B:34:0x0065  */
    /* JADX WARN: Code duplicated, block: B:38:0x006c  */
    /* JADX WARN: Code duplicated, block: B:40:0x0071  */
    /* JADX WARN: Code duplicated, block: B:42:0x0075  */
    /* JADX WARN: Code duplicated, block: B:44:0x007d  */
    /* JADX WARN: Code duplicated, block: B:45:0x0080  */
    /* JADX WARN: Code duplicated, block: B:49:0x008c  */
    /* JADX WARN: Code duplicated, block: B:50:0x008f  */
    /* JADX WARN: Code duplicated, block: B:53:0x0098 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x009a  */
    /* JADX WARN: Code duplicated, block: B:55:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:62:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:68:0x00be  */
    /* JADX WARN: Code duplicated, block: B:71:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:74:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:77:0x012a  */
    /* JADX WARN: Code duplicated, block: B:80:0x0158  */
    /* JADX WARN: Code duplicated, block: B:82:0x015c  */
    /* JADX WARN: Code duplicated, block: B:85:0x016d  */
    /* JADX WARN: Code duplicated, block: B:87:0x0171  */
    /* JADX WARN: Code duplicated, block: B:90:0x0185  */
    /* JADX WARN: Code duplicated, block: B:91:0x0188  */
    /* JADX WARN: Code duplicated, block: B:94:0x0199  */
    /* JADX WARN: Code duplicated, block: B:95:0x019c  */
    /* JADX WARN: Code duplicated, block: B:98:0x01af  */
    public static final void c(lu4 lu4Var, final vd6 vd6Var, boolean z, boolean z2, boolean z3, ra3 ra3Var, final int i, final int i2) {
        lu4 lu4Var2;
        int i3;
        boolean z4;
        int i4;
        boolean z5;
        int i5;
        int i6;
        int i7;
        boolean z6;
        final boolean z7;
        final lu4 lu4Var3;
        final boolean z8;
        final boolean z9;
        m16 m16VarT;
        int i8;
        final lu4 lu4Var4;
        final boolean z10;
        final boolean z11;
        boolean z12;
        Object objO;
        lo8 lo8Var;
        Object objO2;
        Object objO3;
        Object objO4;
        oy4 oy4Var;
        lj7 lj7Var;
        lj7 lj7Var2;
        lj7 lj7Var3;
        lj7 lj7Var4;
        lj7 lj7Var5;
        Object objO5;
        vd6Var.getClass();
        ra3Var.c0(-742340877);
        int i9 = i2 & 1;
        if (i9 != 0) {
            i3 = i | 6;
            lu4Var2 = lu4Var;
        } else {
            lu4Var2 = lu4Var;
            i3 = (ra3Var.f(lu4Var2) ? 4 : 2) | i;
        }
        int i10 = i3 | (ra3Var.h(vd6Var) ? 32 : 16);
        int i11 = i2 & 4;
        if (i11 == 0) {
            if ((i & 384) == 0) {
                z4 = z;
                i10 |= ra3Var.g(z4) ? 256 : 128;
            }
            i4 = i2 & 8;
            if (i4 != 0) {
                if ((i & 3072) == 0) {
                    z5 = z2;
                    if (ra3Var.g(z5)) {
                        i5 = 2048;
                    } else {
                        i5 = 1024;
                    }
                    i10 |= i5;
                }
                i6 = i2 & 16;
                if (i6 != 0) {
                    if ((i & 24576) == 0) {
                        if (ra3Var.g(z3)) {
                            i7 = 16384;
                        } else {
                            i7 = 8192;
                        }
                        i10 |= i7;
                    }
                    if ((i10 & 9363) != 9362) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (ra3Var.R(i10 & 1, z6)) {
                        if (i9 != 0) {
                            lu4Var4 = iu4.b;
                            i8 = 2;
                        } else {
                            i8 = 2;
                            lu4Var4 = lu4Var2;
                        }
                        if (i11 != 0) {
                            z10 = false;
                        } else {
                            z10 = z4;
                        }
                        if (i4 != 0) {
                            z11 = false;
                        } else {
                            z11 = z5;
                        }
                        z12 = i6 == 0 ? z3 : true;
                        objO = ra3Var.O();
                        lo8Var = wk1.a;
                        if (objO == lo8Var) {
                            float f = gn1.a;
                            objO = new ch2(14.0f);
                            ra3Var.k0(objO);
                        }
                        float f2 = ((ch2) objO).U;
                        objO2 = ra3Var.O();
                        if (objO2 == lo8Var) {
                            objO2 = Integer.valueOf(i8);
                            ra3Var.k0(objO2);
                        }
                        final int iIntValue = ((Number) objO2).intValue();
                        i07 i07Var = ol1.h;
                        dc2 dc2Var = (dc2) ra3Var.j(i07Var);
                        float f3 = gn1.a;
                        final float fC = dc2Var.C(14.0f);
                        objO3 = ra3Var.O();
                        if (objO3 == lo8Var) {
                            objO3 = Float.valueOf(4.0f);
                            ra3Var.k0(objO3);
                        }
                        final float fFloatValue = ((Number) objO3).floatValue();
                        final float fC2 = ((dc2) ra3Var.j(i07Var)).C(f2);
                        float fA0 = ((dc2) ra3Var.j(i07Var)).A0(vd6Var.h);
                        float fA1 = ((dc2) ra3Var.j(i07Var)).A0(vd6Var.i);
                        objO4 = ra3Var.O();
                        if (objO4 == lo8Var) {
                            objO4 = a5a.k(Float.valueOf(0.0f));
                            ra3Var.k0(objO4);
                        }
                        oy4Var = (oy4) objO4;
                        float fFloatValue2 = ((Number) oy4Var.getValue()).floatValue();
                        lj7Var = mn1.e;
                        final qz6 qz6VarB = wj.b(fFloatValue2, lj7Var, null, ra3Var, 0, 28);
                        if (z12) {
                            lj7Var2 = mn1.f;
                        } else {
                            lj7Var2 = mn1.h;
                        }
                        final qz6 qz6VarA = wj.a(fA0, lj7Var2, null, ra3Var, 0, 12);
                        if (z12) {
                            lj7Var3 = mn1.f;
                        } else {
                            lj7Var3 = mn1.h;
                        }
                        final qz6 qz6VarA2 = wj.a(fA1, lj7Var3, null, ra3Var, 0, 12);
                        float f4 = vd6Var.h;
                        if (z12) {
                            lj7Var4 = lj7Var;
                        } else {
                            lj7Var4 = mn1.g;
                        }
                        final qz6 qz6VarB2 = wj.b(f4, lj7Var4, null, ra3Var, 0, 28);
                        float f5 = vd6Var.i;
                        if (z12) {
                            lj7Var5 = lj7Var;
                        } else {
                            lj7Var5 = mn1.g;
                        }
                        final qz6 qz6VarB3 = wj.b(f5, lj7Var5, null, ra3Var, 0, 28);
                        objO5 = ra3Var.O();
                        if (objO5 == lo8Var) {
                            objO5 = new ar3(oy4Var, null, 7);
                            ra3Var.k0(objO5);
                        }
                        f79.c((n93) objO5, ra3Var, mm7.a);
                        qd7.a(0, 0, null, false, false, i29.c(-1392050902, new n93() { // from class: kk7
                            @Override // defpackage.n93
                            public final Object k(Object obj, Object obj2) {
                                ra3 ra3Var2 = (ra3) obj;
                                int iIntValue2 = ((Integer) obj2).intValue();
                                if (ra3Var2.R(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                                    lu4 lu4VarA = s1a.a(nt6.e(nt6.n(lu4Var4, ((ch2) qz6VarA.getValue()).U + 28.0f), ((ch2) qz6VarA2.getValue()).U + 28.0f), ((Number) qz6VarB.getValue()).floatValue());
                                    sn4 sn4VarD = o70.d(ro3.V, false);
                                    int iHashCode = Long.hashCode(ra3Var2.T);
                                    qk5 qk5VarL = ra3Var2.l();
                                    lu4 lu4VarD = x29.d(ra3Var2, lu4VarA);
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
                                    t58.e(m7a.Y, ra3Var2, lu4VarD);
                                    Object objO6 = ra3Var2.O();
                                    lo8 lo8Var2 = wk1.a;
                                    if (objO6 == lo8Var2) {
                                        objO6 = j33.b(hw4.c(4294929773L), ra3Var2);
                                    }
                                    final long j = ((ef1) objO6).a;
                                    Object objO7 = ra3Var2.O();
                                    if (objO7 == lo8Var2) {
                                        objO7 = j33.b(ef1.e, ra3Var2);
                                    }
                                    final long j2 = ((ef1) objO7).a;
                                    final long j3 = ((hn4) ra3Var2.j(jn4.a)).a.A;
                                    Object objO8 = ra3Var2.O();
                                    if (objO8 == lo8Var2) {
                                        objO8 = j33.b(ef1.b, ra3Var2);
                                    }
                                    final long j4 = ((ef1) objO8).a;
                                    vd6 vd6Var2 = vd6Var;
                                    boolean zD = ra3Var2.d(vd6Var2.h) | ra3Var2.d(vd6Var2.i);
                                    Object objO9 = ra3Var2.O();
                                    if (zD || objO9 == lo8Var2) {
                                        objO9 = Float.valueOf(Integer.min(vd6Var2.h, vd6Var2.i) / 2.0f);
                                        ra3Var2.k0(objO9);
                                    }
                                    final float fFloatValue3 = ((Number) objO9).floatValue();
                                    xz2 xz2Var = nt6.c;
                                    final qz6 qz6Var = qz6VarB2;
                                    boolean zF = ra3Var2.f(qz6Var);
                                    final float f6 = fC;
                                    boolean zC = zF | ra3Var2.c(f6);
                                    final qz6 qz6Var2 = qz6VarB3;
                                    boolean zF2 = zC | ra3Var2.f(qz6Var2) | ra3Var2.c(fFloatValue3);
                                    final float f7 = fC2;
                                    boolean zC2 = zF2 | ra3Var2.c(f7) | ra3Var2.e(j3);
                                    final boolean z13 = z10;
                                    boolean zG = zC2 | ra3Var2.g(z13);
                                    final boolean z14 = z11;
                                    boolean zG2 = zG | ra3Var2.g(z14);
                                    Object objO10 = ra3Var2.O();
                                    if (zG2 || objO10 == lo8Var2) {
                                        final float f8 = fFloatValue;
                                        final int i12 = iIntValue;
                                        z83 z83Var = new z83() { // from class: mk7
                                            @Override // defpackage.z83
                                            public final Object n(Object obj3) {
                                                lj2 lj2Var = (lj2) obj3;
                                                lj2Var.getClass();
                                                qz6 qz6Var3 = qz6Var;
                                                float fFloatValue4 = ((Number) qz6Var3.getValue()).floatValue();
                                                float f9 = f6;
                                                float f10 = f9 * 2.0f;
                                                qz6 qz6Var4 = qz6Var2;
                                                long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fFloatValue4 + f10)) << 32) | (((long) Float.floatToRawIntBits(((Number) qz6Var4.getValue()).floatValue() + f10)) & 4294967295L);
                                                float f11 = fFloatValue3;
                                                float f12 = f7 + f11;
                                                lj2.K(lj2Var, j3, 0L, jFloatToRawIntBits, (((long) Float.floatToRawIntBits(f12)) << 32) | (((long) Float.floatToRawIntBits(f12)) & 4294967295L), null, 0.0f, 242);
                                                float f13 = f8;
                                                int i13 = i12;
                                                float f14 = i13;
                                                float f15 = (f9 - f13) + f14;
                                                float f16 = (f13 - f14) * 2.0f;
                                                float f17 = (f11 + f13) - f14;
                                                lj2.K(lj2Var, j2, (((long) Float.floatToRawIntBits(f15)) << 32) | (((long) Float.floatToRawIntBits(f15)) & 4294967295L), (((long) Float.floatToRawIntBits(((Number) qz6Var4.getValue()).floatValue() + f16)) & 4294967295L) | (((long) Float.floatToRawIntBits(((Number) qz6Var3.getValue()).floatValue() + f16)) << 32), (((long) Float.floatToRawIntBits(f17)) & 4294967295L) | (((long) Float.floatToRawIntBits(f17)) << 32), null, 0.0f, 240);
                                                float f18 = i13 * 2;
                                                long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(((Number) qz6Var3.getValue()).floatValue() - f18)) << 32) | (((long) Float.floatToRawIntBits(((Number) qz6Var4.getValue()).floatValue() - f18)) & 4294967295L);
                                                float f19 = f11 - f14;
                                                long jFloatToRawIntBits3 = (((long) Float.floatToRawIntBits(f19)) & 4294967295L) | (((long) Float.floatToRawIntBits(f19)) << 32);
                                                float f20 = f9 + f14;
                                                lj2.K(lj2Var, j, (((long) Float.floatToRawIntBits(f20)) << 32) | (((long) Float.floatToRawIntBits(f20)) & 4294967295L), jFloatToRawIntBits2, jFloatToRawIntBits3, null, 0.0f, 240);
                                                if (z13) {
                                                    boolean z15 = z14;
                                                    float f21 = z15 ? f20 : 0.0f;
                                                    if (!z15) {
                                                        f20 = 0.0f;
                                                    }
                                                    lj2.K(lj2Var, j4, (((long) Float.floatToRawIntBits(f21)) << 32) | (((long) Float.floatToRawIntBits(f20)) & 4294967295L), jFloatToRawIntBits2, jFloatToRawIntBits3, null, 0.0f, 240);
                                                }
                                                return mm7.a;
                                            }
                                        };
                                        ra3Var2.k0(z83Var);
                                        objO10 = z83Var;
                                    }
                                    naa.a(xz2Var, (z83) objO10, ra3Var2, 6);
                                    ra3Var2.p(true);
                                } else {
                                    ra3Var2.U();
                                }
                                return mm7.a;
                            }
                        }, ra3Var), ra3Var, 196608, 31);
                        lu4Var3 = lu4Var4;
                        z8 = z10;
                        z9 = z11;
                        z7 = z12;
                    } else {
                        ra3Var.U();
                        z7 = z3;
                        lu4Var3 = lu4Var2;
                        z8 = z4;
                        z9 = z5;
                    }
                    m16VarT = ra3Var.t();
                    if (m16VarT != null) {
                        m16VarT.d = new n93() { // from class: lk7
                            @Override // defpackage.n93
                            public final Object k(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                dv9.c(lu4Var3, vd6Var, z8, z9, z7, (ra3) obj, hv9.j(i | 1), i2);
                                return mm7.a;
                            }
                        };
                    }
                }
                i10 |= 24576;
                if ((i10 & 9363) != 9362) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (ra3Var.R(i10 & 1, z6)) {
                    if (i9 != 0) {
                        lu4Var4 = iu4.b;
                        i8 = 2;
                    } else {
                        i8 = 2;
                        lu4Var4 = lu4Var2;
                    }
                    if (i11 != 0) {
                        z10 = false;
                    } else {
                        z10 = z4;
                    }
                    if (i4 != 0) {
                        z11 = false;
                    } else {
                        z11 = z5;
                    }
                    if (i6 == 0) {
                    }
                    objO = ra3Var.O();
                    lo8Var = wk1.a;
                    if (objO == lo8Var) {
                        float f6 = gn1.a;
                        objO = new ch2(14.0f);
                        ra3Var.k0(objO);
                    }
                    float f7 = ((ch2) objO).U;
                    objO2 = ra3Var.O();
                    if (objO2 == lo8Var) {
                        objO2 = Integer.valueOf(i8);
                        ra3Var.k0(objO2);
                    }
                    final int iIntValue2 = ((Number) objO2).intValue();
                    i07 i07Var2 = ol1.h;
                    dc2 dc2Var2 = (dc2) ra3Var.j(i07Var2);
                    float f8 = gn1.a;
                    final float fC3 = dc2Var2.C(14.0f);
                    objO3 = ra3Var.O();
                    if (objO3 == lo8Var) {
                        objO3 = Float.valueOf(4.0f);
                        ra3Var.k0(objO3);
                    }
                    final float fFloatValue3 = ((Number) objO3).floatValue();
                    final float fC4 = ((dc2) ra3Var.j(i07Var2)).C(f7);
                    float fA2 = ((dc2) ra3Var.j(i07Var2)).A0(vd6Var.h);
                    float fA3 = ((dc2) ra3Var.j(i07Var2)).A0(vd6Var.i);
                    objO4 = ra3Var.O();
                    if (objO4 == lo8Var) {
                        objO4 = a5a.k(Float.valueOf(0.0f));
                        ra3Var.k0(objO4);
                    }
                    oy4Var = (oy4) objO4;
                    float fFloatValue4 = ((Number) oy4Var.getValue()).floatValue();
                    lj7Var = mn1.e;
                    final qz6 qz6VarB4 = wj.b(fFloatValue4, lj7Var, null, ra3Var, 0, 28);
                    if (z12) {
                        lj7Var2 = mn1.f;
                    } else {
                        lj7Var2 = mn1.h;
                    }
                    final qz6 qz6VarA3 = wj.a(fA2, lj7Var2, null, ra3Var, 0, 12);
                    if (z12) {
                        lj7Var3 = mn1.f;
                    } else {
                        lj7Var3 = mn1.h;
                    }
                    final qz6 qz6VarA4 = wj.a(fA3, lj7Var3, null, ra3Var, 0, 12);
                    float f9 = vd6Var.h;
                    if (z12) {
                        lj7Var4 = lj7Var;
                    } else {
                        lj7Var4 = mn1.g;
                    }
                    final qz6 qz6VarB5 = wj.b(f9, lj7Var4, null, ra3Var, 0, 28);
                    float f10 = vd6Var.i;
                    if (z12) {
                        lj7Var5 = lj7Var;
                    } else {
                        lj7Var5 = mn1.g;
                    }
                    final qz6 qz6VarB6 = wj.b(f10, lj7Var5, null, ra3Var, 0, 28);
                    objO5 = ra3Var.O();
                    if (objO5 == lo8Var) {
                        objO5 = new ar3(oy4Var, null, 7);
                        ra3Var.k0(objO5);
                    }
                    f79.c((n93) objO5, ra3Var, mm7.a);
                    qd7.a(0, 0, null, false, false, i29.c(-1392050902, new n93() { // from class: kk7
                        @Override // defpackage.n93
                        public final Object k(Object obj, Object obj2) {
                            ra3 ra3Var2 = (ra3) obj;
                            int iIntValue3 = ((Integer) obj2).intValue();
                            if (ra3Var2.R(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                                lu4 lu4VarA = s1a.a(nt6.e(nt6.n(lu4Var4, ((ch2) qz6VarA3.getValue()).U + 28.0f), ((ch2) qz6VarA4.getValue()).U + 28.0f), ((Number) qz6VarB4.getValue()).floatValue());
                                sn4 sn4VarD = o70.d(ro3.V, false);
                                int iHashCode = Long.hashCode(ra3Var2.T);
                                qk5 qk5VarL = ra3Var2.l();
                                lu4 lu4VarD = x29.d(ra3Var2, lu4VarA);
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
                                t58.e(m7a.Y, ra3Var2, lu4VarD);
                                Object objO6 = ra3Var2.O();
                                lo8 lo8Var2 = wk1.a;
                                if (objO6 == lo8Var2) {
                                    objO6 = j33.b(hw4.c(4294929773L), ra3Var2);
                                }
                                final long j = ((ef1) objO6).a;
                                Object objO7 = ra3Var2.O();
                                if (objO7 == lo8Var2) {
                                    objO7 = j33.b(ef1.e, ra3Var2);
                                }
                                final long j2 = ((ef1) objO7).a;
                                final long j3 = ((hn4) ra3Var2.j(jn4.a)).a.A;
                                Object objO8 = ra3Var2.O();
                                if (objO8 == lo8Var2) {
                                    objO8 = j33.b(ef1.b, ra3Var2);
                                }
                                final long j4 = ((ef1) objO8).a;
                                vd6 vd6Var2 = vd6Var;
                                boolean zD = ra3Var2.d(vd6Var2.h) | ra3Var2.d(vd6Var2.i);
                                Object objO9 = ra3Var2.O();
                                if (zD || objO9 == lo8Var2) {
                                    objO9 = Float.valueOf(Integer.min(vd6Var2.h, vd6Var2.i) / 2.0f);
                                    ra3Var2.k0(objO9);
                                }
                                final float fFloatValue5 = ((Number) objO9).floatValue();
                                xz2 xz2Var = nt6.c;
                                final qz6 qz6Var = qz6VarB5;
                                boolean zF = ra3Var2.f(qz6Var);
                                final float f11 = fC3;
                                boolean zC = zF | ra3Var2.c(f11);
                                final qz6 qz6Var2 = qz6VarB6;
                                boolean zF2 = zC | ra3Var2.f(qz6Var2) | ra3Var2.c(fFloatValue5);
                                final float f12 = fC4;
                                boolean zC2 = zF2 | ra3Var2.c(f12) | ra3Var2.e(j3);
                                final boolean z13 = z10;
                                boolean zG = zC2 | ra3Var2.g(z13);
                                final boolean z14 = z11;
                                boolean zG2 = zG | ra3Var2.g(z14);
                                Object objO10 = ra3Var2.O();
                                if (zG2 || objO10 == lo8Var2) {
                                    final float f13 = fFloatValue3;
                                    final int i12 = iIntValue2;
                                    z83 z83Var = new z83() { // from class: mk7
                                        @Override // defpackage.z83
                                        public final Object n(Object obj3) {
                                            lj2 lj2Var = (lj2) obj3;
                                            lj2Var.getClass();
                                            qz6 qz6Var3 = qz6Var;
                                            float fFloatValue6 = ((Number) qz6Var3.getValue()).floatValue();
                                            float f14 = f11;
                                            float f15 = f14 * 2.0f;
                                            qz6 qz6Var4 = qz6Var2;
                                            long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fFloatValue6 + f15)) << 32) | (((long) Float.floatToRawIntBits(((Number) qz6Var4.getValue()).floatValue() + f15)) & 4294967295L);
                                            float f16 = fFloatValue5;
                                            float f17 = f12 + f16;
                                            lj2.K(lj2Var, j3, 0L, jFloatToRawIntBits, (((long) Float.floatToRawIntBits(f17)) << 32) | (((long) Float.floatToRawIntBits(f17)) & 4294967295L), null, 0.0f, 242);
                                            float f18 = f13;
                                            int i13 = i12;
                                            float f19 = i13;
                                            float f110 = (f14 - f18) + f19;
                                            float f111 = (f18 - f19) * 2.0f;
                                            float f112 = (f16 + f18) - f19;
                                            lj2.K(lj2Var, j2, (((long) Float.floatToRawIntBits(f110)) << 32) | (((long) Float.floatToRawIntBits(f110)) & 4294967295L), (((long) Float.floatToRawIntBits(((Number) qz6Var4.getValue()).floatValue() + f111)) & 4294967295L) | (((long) Float.floatToRawIntBits(((Number) qz6Var3.getValue()).floatValue() + f111)) << 32), (((long) Float.floatToRawIntBits(f112)) & 4294967295L) | (((long) Float.floatToRawIntBits(f112)) << 32), null, 0.0f, 240);
                                            float f113 = i13 * 2;
                                            long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(((Number) qz6Var3.getValue()).floatValue() - f113)) << 32) | (((long) Float.floatToRawIntBits(((Number) qz6Var4.getValue()).floatValue() - f113)) & 4294967295L);
                                            float f114 = f16 - f19;
                                            long jFloatToRawIntBits3 = (((long) Float.floatToRawIntBits(f114)) & 4294967295L) | (((long) Float.floatToRawIntBits(f114)) << 32);
                                            float f20 = f14 + f19;
                                            lj2.K(lj2Var, j, (((long) Float.floatToRawIntBits(f20)) << 32) | (((long) Float.floatToRawIntBits(f20)) & 4294967295L), jFloatToRawIntBits2, jFloatToRawIntBits3, null, 0.0f, 240);
                                            if (z13) {
                                                boolean z15 = z14;
                                                float f21 = z15 ? f20 : 0.0f;
                                                if (!z15) {
                                                    f20 = 0.0f;
                                                }
                                                lj2.K(lj2Var, j4, (((long) Float.floatToRawIntBits(f21)) << 32) | (((long) Float.floatToRawIntBits(f20)) & 4294967295L), jFloatToRawIntBits2, jFloatToRawIntBits3, null, 0.0f, 240);
                                            }
                                            return mm7.a;
                                        }
                                    };
                                    ra3Var2.k0(z83Var);
                                    objO10 = z83Var;
                                }
                                naa.a(xz2Var, (z83) objO10, ra3Var2, 6);
                                ra3Var2.p(true);
                            } else {
                                ra3Var2.U();
                            }
                            return mm7.a;
                        }
                    }, ra3Var), ra3Var, 196608, 31);
                    lu4Var3 = lu4Var4;
                    z8 = z10;
                    z9 = z11;
                    z7 = z12;
                } else {
                    ra3Var.U();
                    z7 = z3;
                    lu4Var3 = lu4Var2;
                    z8 = z4;
                    z9 = z5;
                }
                m16VarT = ra3Var.t();
                if (m16VarT != null) {
                    m16VarT.d = new n93() { // from class: lk7
                        @Override // defpackage.n93
                        public final Object k(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            dv9.c(lu4Var3, vd6Var, z8, z9, z7, (ra3) obj, hv9.j(i | 1), i2);
                            return mm7.a;
                        }
                    };
                }
            }
            i10 |= 3072;
            z5 = z2;
            i6 = i2 & 16;
            if (i6 != 0) {
                if ((i & 24576) == 0) {
                    if (ra3Var.g(z3)) {
                        i7 = 16384;
                    } else {
                        i7 = 8192;
                    }
                    i10 |= i7;
                }
                if ((i10 & 9363) != 9362) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (ra3Var.R(i10 & 1, z6)) {
                    if (i9 != 0) {
                        lu4Var4 = iu4.b;
                        i8 = 2;
                    } else {
                        i8 = 2;
                        lu4Var4 = lu4Var2;
                    }
                    if (i11 != 0) {
                        z10 = false;
                    } else {
                        z10 = z4;
                    }
                    if (i4 != 0) {
                        z11 = false;
                    } else {
                        z11 = z5;
                    }
                    if (i6 == 0) {
                    }
                    objO = ra3Var.O();
                    lo8Var = wk1.a;
                    if (objO == lo8Var) {
                        float f11 = gn1.a;
                        objO = new ch2(14.0f);
                        ra3Var.k0(objO);
                    }
                    float f12 = ((ch2) objO).U;
                    objO2 = ra3Var.O();
                    if (objO2 == lo8Var) {
                        objO2 = Integer.valueOf(i8);
                        ra3Var.k0(objO2);
                    }
                    final int iIntValue3 = ((Number) objO2).intValue();
                    i07 i07Var3 = ol1.h;
                    dc2 dc2Var3 = (dc2) ra3Var.j(i07Var3);
                    float f13 = gn1.a;
                    final float fC5 = dc2Var3.C(14.0f);
                    objO3 = ra3Var.O();
                    if (objO3 == lo8Var) {
                        objO3 = Float.valueOf(4.0f);
                        ra3Var.k0(objO3);
                    }
                    final float fFloatValue5 = ((Number) objO3).floatValue();
                    final float fC6 = ((dc2) ra3Var.j(i07Var3)).C(f12);
                    float fA4 = ((dc2) ra3Var.j(i07Var3)).A0(vd6Var.h);
                    float fA5 = ((dc2) ra3Var.j(i07Var3)).A0(vd6Var.i);
                    objO4 = ra3Var.O();
                    if (objO4 == lo8Var) {
                        objO4 = a5a.k(Float.valueOf(0.0f));
                        ra3Var.k0(objO4);
                    }
                    oy4Var = (oy4) objO4;
                    float fFloatValue6 = ((Number) oy4Var.getValue()).floatValue();
                    lj7Var = mn1.e;
                    final qz6 qz6VarB7 = wj.b(fFloatValue6, lj7Var, null, ra3Var, 0, 28);
                    if (z12) {
                        lj7Var2 = mn1.f;
                    } else {
                        lj7Var2 = mn1.h;
                    }
                    final qz6 qz6VarA5 = wj.a(fA4, lj7Var2, null, ra3Var, 0, 12);
                    if (z12) {
                        lj7Var3 = mn1.f;
                    } else {
                        lj7Var3 = mn1.h;
                    }
                    final qz6 qz6VarA6 = wj.a(fA5, lj7Var3, null, ra3Var, 0, 12);
                    float f14 = vd6Var.h;
                    if (z12) {
                        lj7Var4 = lj7Var;
                    } else {
                        lj7Var4 = mn1.g;
                    }
                    final qz6 qz6VarB8 = wj.b(f14, lj7Var4, null, ra3Var, 0, 28);
                    float f15 = vd6Var.i;
                    if (z12) {
                        lj7Var5 = lj7Var;
                    } else {
                        lj7Var5 = mn1.g;
                    }
                    final qz6 qz6VarB9 = wj.b(f15, lj7Var5, null, ra3Var, 0, 28);
                    objO5 = ra3Var.O();
                    if (objO5 == lo8Var) {
                        objO5 = new ar3(oy4Var, null, 7);
                        ra3Var.k0(objO5);
                    }
                    f79.c((n93) objO5, ra3Var, mm7.a);
                    qd7.a(0, 0, null, false, false, i29.c(-1392050902, new n93() { // from class: kk7
                        @Override // defpackage.n93
                        public final Object k(Object obj, Object obj2) {
                            ra3 ra3Var2 = (ra3) obj;
                            int iIntValue4 = ((Integer) obj2).intValue();
                            if (ra3Var2.R(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                                lu4 lu4VarA = s1a.a(nt6.e(nt6.n(lu4Var4, ((ch2) qz6VarA5.getValue()).U + 28.0f), ((ch2) qz6VarA6.getValue()).U + 28.0f), ((Number) qz6VarB7.getValue()).floatValue());
                                sn4 sn4VarD = o70.d(ro3.V, false);
                                int iHashCode = Long.hashCode(ra3Var2.T);
                                qk5 qk5VarL = ra3Var2.l();
                                lu4 lu4VarD = x29.d(ra3Var2, lu4VarA);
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
                                t58.e(m7a.Y, ra3Var2, lu4VarD);
                                Object objO6 = ra3Var2.O();
                                lo8 lo8Var2 = wk1.a;
                                if (objO6 == lo8Var2) {
                                    objO6 = j33.b(hw4.c(4294929773L), ra3Var2);
                                }
                                final long j = ((ef1) objO6).a;
                                Object objO7 = ra3Var2.O();
                                if (objO7 == lo8Var2) {
                                    objO7 = j33.b(ef1.e, ra3Var2);
                                }
                                final long j2 = ((ef1) objO7).a;
                                final long j3 = ((hn4) ra3Var2.j(jn4.a)).a.A;
                                Object objO8 = ra3Var2.O();
                                if (objO8 == lo8Var2) {
                                    objO8 = j33.b(ef1.b, ra3Var2);
                                }
                                final long j4 = ((ef1) objO8).a;
                                vd6 vd6Var2 = vd6Var;
                                boolean zD = ra3Var2.d(vd6Var2.h) | ra3Var2.d(vd6Var2.i);
                                Object objO9 = ra3Var2.O();
                                if (zD || objO9 == lo8Var2) {
                                    objO9 = Float.valueOf(Integer.min(vd6Var2.h, vd6Var2.i) / 2.0f);
                                    ra3Var2.k0(objO9);
                                }
                                final float fFloatValue7 = ((Number) objO9).floatValue();
                                xz2 xz2Var = nt6.c;
                                final qz6 qz6Var = qz6VarB8;
                                boolean zF = ra3Var2.f(qz6Var);
                                final float f16 = fC5;
                                boolean zC = zF | ra3Var2.c(f16);
                                final qz6 qz6Var2 = qz6VarB9;
                                boolean zF2 = zC | ra3Var2.f(qz6Var2) | ra3Var2.c(fFloatValue7);
                                final float f17 = fC6;
                                boolean zC2 = zF2 | ra3Var2.c(f17) | ra3Var2.e(j3);
                                final boolean z13 = z10;
                                boolean zG = zC2 | ra3Var2.g(z13);
                                final boolean z14 = z11;
                                boolean zG2 = zG | ra3Var2.g(z14);
                                Object objO10 = ra3Var2.O();
                                if (zG2 || objO10 == lo8Var2) {
                                    final float f18 = fFloatValue5;
                                    final int i12 = iIntValue3;
                                    z83 z83Var = new z83() { // from class: mk7
                                        @Override // defpackage.z83
                                        public final Object n(Object obj3) {
                                            lj2 lj2Var = (lj2) obj3;
                                            lj2Var.getClass();
                                            qz6 qz6Var3 = qz6Var;
                                            float fFloatValue8 = ((Number) qz6Var3.getValue()).floatValue();
                                            float f19 = f16;
                                            float f110 = f19 * 2.0f;
                                            qz6 qz6Var4 = qz6Var2;
                                            long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fFloatValue8 + f110)) << 32) | (((long) Float.floatToRawIntBits(((Number) qz6Var4.getValue()).floatValue() + f110)) & 4294967295L);
                                            float f111 = fFloatValue7;
                                            float f112 = f17 + f111;
                                            lj2.K(lj2Var, j3, 0L, jFloatToRawIntBits, (((long) Float.floatToRawIntBits(f112)) << 32) | (((long) Float.floatToRawIntBits(f112)) & 4294967295L), null, 0.0f, 242);
                                            float f113 = f18;
                                            int i13 = i12;
                                            float f114 = i13;
                                            float f115 = (f19 - f113) + f114;
                                            float f116 = (f113 - f114) * 2.0f;
                                            float f117 = (f111 + f113) - f114;
                                            lj2.K(lj2Var, j2, (((long) Float.floatToRawIntBits(f115)) << 32) | (((long) Float.floatToRawIntBits(f115)) & 4294967295L), (((long) Float.floatToRawIntBits(((Number) qz6Var4.getValue()).floatValue() + f116)) & 4294967295L) | (((long) Float.floatToRawIntBits(((Number) qz6Var3.getValue()).floatValue() + f116)) << 32), (((long) Float.floatToRawIntBits(f117)) & 4294967295L) | (((long) Float.floatToRawIntBits(f117)) << 32), null, 0.0f, 240);
                                            float f118 = i13 * 2;
                                            long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(((Number) qz6Var3.getValue()).floatValue() - f118)) << 32) | (((long) Float.floatToRawIntBits(((Number) qz6Var4.getValue()).floatValue() - f118)) & 4294967295L);
                                            float f119 = f111 - f114;
                                            long jFloatToRawIntBits3 = (((long) Float.floatToRawIntBits(f119)) & 4294967295L) | (((long) Float.floatToRawIntBits(f119)) << 32);
                                            float f20 = f19 + f114;
                                            lj2.K(lj2Var, j, (((long) Float.floatToRawIntBits(f20)) << 32) | (((long) Float.floatToRawIntBits(f20)) & 4294967295L), jFloatToRawIntBits2, jFloatToRawIntBits3, null, 0.0f, 240);
                                            if (z13) {
                                                boolean z15 = z14;
                                                float f21 = z15 ? f20 : 0.0f;
                                                if (!z15) {
                                                    f20 = 0.0f;
                                                }
                                                lj2.K(lj2Var, j4, (((long) Float.floatToRawIntBits(f21)) << 32) | (((long) Float.floatToRawIntBits(f20)) & 4294967295L), jFloatToRawIntBits2, jFloatToRawIntBits3, null, 0.0f, 240);
                                            }
                                            return mm7.a;
                                        }
                                    };
                                    ra3Var2.k0(z83Var);
                                    objO10 = z83Var;
                                }
                                naa.a(xz2Var, (z83) objO10, ra3Var2, 6);
                                ra3Var2.p(true);
                            } else {
                                ra3Var2.U();
                            }
                            return mm7.a;
                        }
                    }, ra3Var), ra3Var, 196608, 31);
                    lu4Var3 = lu4Var4;
                    z8 = z10;
                    z9 = z11;
                    z7 = z12;
                } else {
                    ra3Var.U();
                    z7 = z3;
                    lu4Var3 = lu4Var2;
                    z8 = z4;
                    z9 = z5;
                }
                m16VarT = ra3Var.t();
                if (m16VarT != null) {
                    m16VarT.d = new n93() { // from class: lk7
                        @Override // defpackage.n93
                        public final Object k(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            dv9.c(lu4Var3, vd6Var, z8, z9, z7, (ra3) obj, hv9.j(i | 1), i2);
                            return mm7.a;
                        }
                    };
                }
            }
            i10 |= 24576;
            if ((i10 & 9363) != 9362) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (ra3Var.R(i10 & 1, z6)) {
                if (i9 != 0) {
                    lu4Var4 = iu4.b;
                    i8 = 2;
                } else {
                    i8 = 2;
                    lu4Var4 = lu4Var2;
                }
                if (i11 != 0) {
                    z10 = false;
                } else {
                    z10 = z4;
                }
                if (i4 != 0) {
                    z11 = false;
                } else {
                    z11 = z5;
                }
                if (i6 == 0) {
                }
                objO = ra3Var.O();
                lo8Var = wk1.a;
                if (objO == lo8Var) {
                    float f16 = gn1.a;
                    objO = new ch2(14.0f);
                    ra3Var.k0(objO);
                }
                float f17 = ((ch2) objO).U;
                objO2 = ra3Var.O();
                if (objO2 == lo8Var) {
                    objO2 = Integer.valueOf(i8);
                    ra3Var.k0(objO2);
                }
                final int iIntValue4 = ((Number) objO2).intValue();
                i07 i07Var4 = ol1.h;
                dc2 dc2Var4 = (dc2) ra3Var.j(i07Var4);
                float f18 = gn1.a;
                final float fC7 = dc2Var4.C(14.0f);
                objO3 = ra3Var.O();
                if (objO3 == lo8Var) {
                    objO3 = Float.valueOf(4.0f);
                    ra3Var.k0(objO3);
                }
                final float fFloatValue7 = ((Number) objO3).floatValue();
                final float fC8 = ((dc2) ra3Var.j(i07Var4)).C(f17);
                float fA6 = ((dc2) ra3Var.j(i07Var4)).A0(vd6Var.h);
                float fA7 = ((dc2) ra3Var.j(i07Var4)).A0(vd6Var.i);
                objO4 = ra3Var.O();
                if (objO4 == lo8Var) {
                    objO4 = a5a.k(Float.valueOf(0.0f));
                    ra3Var.k0(objO4);
                }
                oy4Var = (oy4) objO4;
                float fFloatValue8 = ((Number) oy4Var.getValue()).floatValue();
                lj7Var = mn1.e;
                final qz6 qz6VarB10 = wj.b(fFloatValue8, lj7Var, null, ra3Var, 0, 28);
                if (z12) {
                    lj7Var2 = mn1.f;
                } else {
                    lj7Var2 = mn1.h;
                }
                final qz6 qz6VarA7 = wj.a(fA6, lj7Var2, null, ra3Var, 0, 12);
                if (z12) {
                    lj7Var3 = mn1.f;
                } else {
                    lj7Var3 = mn1.h;
                }
                final qz6 qz6VarA8 = wj.a(fA7, lj7Var3, null, ra3Var, 0, 12);
                float f19 = vd6Var.h;
                if (z12) {
                    lj7Var4 = lj7Var;
                } else {
                    lj7Var4 = mn1.g;
                }
                final qz6 qz6VarB11 = wj.b(f19, lj7Var4, null, ra3Var, 0, 28);
                float f110 = vd6Var.i;
                if (z12) {
                    lj7Var5 = lj7Var;
                } else {
                    lj7Var5 = mn1.g;
                }
                final qz6 qz6VarB12 = wj.b(f110, lj7Var5, null, ra3Var, 0, 28);
                objO5 = ra3Var.O();
                if (objO5 == lo8Var) {
                    objO5 = new ar3(oy4Var, null, 7);
                    ra3Var.k0(objO5);
                }
                f79.c((n93) objO5, ra3Var, mm7.a);
                qd7.a(0, 0, null, false, false, i29.c(-1392050902, new n93() { // from class: kk7
                    @Override // defpackage.n93
                    public final Object k(Object obj, Object obj2) {
                        ra3 ra3Var2 = (ra3) obj;
                        int iIntValue5 = ((Integer) obj2).intValue();
                        if (ra3Var2.R(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                            lu4 lu4VarA = s1a.a(nt6.e(nt6.n(lu4Var4, ((ch2) qz6VarA7.getValue()).U + 28.0f), ((ch2) qz6VarA8.getValue()).U + 28.0f), ((Number) qz6VarB10.getValue()).floatValue());
                            sn4 sn4VarD = o70.d(ro3.V, false);
                            int iHashCode = Long.hashCode(ra3Var2.T);
                            qk5 qk5VarL = ra3Var2.l();
                            lu4 lu4VarD = x29.d(ra3Var2, lu4VarA);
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
                            t58.e(m7a.Y, ra3Var2, lu4VarD);
                            Object objO6 = ra3Var2.O();
                            lo8 lo8Var2 = wk1.a;
                            if (objO6 == lo8Var2) {
                                objO6 = j33.b(hw4.c(4294929773L), ra3Var2);
                            }
                            final long j = ((ef1) objO6).a;
                            Object objO7 = ra3Var2.O();
                            if (objO7 == lo8Var2) {
                                objO7 = j33.b(ef1.e, ra3Var2);
                            }
                            final long j2 = ((ef1) objO7).a;
                            final long j3 = ((hn4) ra3Var2.j(jn4.a)).a.A;
                            Object objO8 = ra3Var2.O();
                            if (objO8 == lo8Var2) {
                                objO8 = j33.b(ef1.b, ra3Var2);
                            }
                            final long j4 = ((ef1) objO8).a;
                            vd6 vd6Var2 = vd6Var;
                            boolean zD = ra3Var2.d(vd6Var2.h) | ra3Var2.d(vd6Var2.i);
                            Object objO9 = ra3Var2.O();
                            if (zD || objO9 == lo8Var2) {
                                objO9 = Float.valueOf(Integer.min(vd6Var2.h, vd6Var2.i) / 2.0f);
                                ra3Var2.k0(objO9);
                            }
                            final float fFloatValue9 = ((Number) objO9).floatValue();
                            xz2 xz2Var = nt6.c;
                            final qz6 qz6Var = qz6VarB11;
                            boolean zF = ra3Var2.f(qz6Var);
                            final float f111 = fC7;
                            boolean zC = zF | ra3Var2.c(f111);
                            final qz6 qz6Var2 = qz6VarB12;
                            boolean zF2 = zC | ra3Var2.f(qz6Var2) | ra3Var2.c(fFloatValue9);
                            final float f112 = fC8;
                            boolean zC2 = zF2 | ra3Var2.c(f112) | ra3Var2.e(j3);
                            final boolean z13 = z10;
                            boolean zG = zC2 | ra3Var2.g(z13);
                            final boolean z14 = z11;
                            boolean zG2 = zG | ra3Var2.g(z14);
                            Object objO10 = ra3Var2.O();
                            if (zG2 || objO10 == lo8Var2) {
                                final float f113 = fFloatValue7;
                                final int i12 = iIntValue4;
                                z83 z83Var = new z83() { // from class: mk7
                                    @Override // defpackage.z83
                                    public final Object n(Object obj3) {
                                        lj2 lj2Var = (lj2) obj3;
                                        lj2Var.getClass();
                                        qz6 qz6Var3 = qz6Var;
                                        float fFloatValue10 = ((Number) qz6Var3.getValue()).floatValue();
                                        float f114 = f111;
                                        float f115 = f114 * 2.0f;
                                        qz6 qz6Var4 = qz6Var2;
                                        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fFloatValue10 + f115)) << 32) | (((long) Float.floatToRawIntBits(((Number) qz6Var4.getValue()).floatValue() + f115)) & 4294967295L);
                                        float f116 = fFloatValue9;
                                        float f117 = f112 + f116;
                                        lj2.K(lj2Var, j3, 0L, jFloatToRawIntBits, (((long) Float.floatToRawIntBits(f117)) << 32) | (((long) Float.floatToRawIntBits(f117)) & 4294967295L), null, 0.0f, 242);
                                        float f118 = f113;
                                        int i13 = i12;
                                        float f119 = i13;
                                        float f1110 = (f114 - f118) + f119;
                                        float f1111 = (f118 - f119) * 2.0f;
                                        float f1112 = (f116 + f118) - f119;
                                        lj2.K(lj2Var, j2, (((long) Float.floatToRawIntBits(f1110)) << 32) | (((long) Float.floatToRawIntBits(f1110)) & 4294967295L), (((long) Float.floatToRawIntBits(((Number) qz6Var4.getValue()).floatValue() + f1111)) & 4294967295L) | (((long) Float.floatToRawIntBits(((Number) qz6Var3.getValue()).floatValue() + f1111)) << 32), (((long) Float.floatToRawIntBits(f1112)) & 4294967295L) | (((long) Float.floatToRawIntBits(f1112)) << 32), null, 0.0f, 240);
                                        float f1113 = i13 * 2;
                                        long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(((Number) qz6Var3.getValue()).floatValue() - f1113)) << 32) | (((long) Float.floatToRawIntBits(((Number) qz6Var4.getValue()).floatValue() - f1113)) & 4294967295L);
                                        float f1114 = f116 - f119;
                                        long jFloatToRawIntBits3 = (((long) Float.floatToRawIntBits(f1114)) & 4294967295L) | (((long) Float.floatToRawIntBits(f1114)) << 32);
                                        float f20 = f114 + f119;
                                        lj2.K(lj2Var, j, (((long) Float.floatToRawIntBits(f20)) << 32) | (((long) Float.floatToRawIntBits(f20)) & 4294967295L), jFloatToRawIntBits2, jFloatToRawIntBits3, null, 0.0f, 240);
                                        if (z13) {
                                            boolean z15 = z14;
                                            float f21 = z15 ? f20 : 0.0f;
                                            if (!z15) {
                                                f20 = 0.0f;
                                            }
                                            lj2.K(lj2Var, j4, (((long) Float.floatToRawIntBits(f21)) << 32) | (((long) Float.floatToRawIntBits(f20)) & 4294967295L), jFloatToRawIntBits2, jFloatToRawIntBits3, null, 0.0f, 240);
                                        }
                                        return mm7.a;
                                    }
                                };
                                ra3Var2.k0(z83Var);
                                objO10 = z83Var;
                            }
                            naa.a(xz2Var, (z83) objO10, ra3Var2, 6);
                            ra3Var2.p(true);
                        } else {
                            ra3Var2.U();
                        }
                        return mm7.a;
                    }
                }, ra3Var), ra3Var, 196608, 31);
                lu4Var3 = lu4Var4;
                z8 = z10;
                z9 = z11;
                z7 = z12;
            } else {
                ra3Var.U();
                z7 = z3;
                lu4Var3 = lu4Var2;
                z8 = z4;
                z9 = z5;
            }
            m16VarT = ra3Var.t();
            if (m16VarT != null) {
                m16VarT.d = new n93() { // from class: lk7
                    @Override // defpackage.n93
                    public final Object k(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        dv9.c(lu4Var3, vd6Var, z8, z9, z7, (ra3) obj, hv9.j(i | 1), i2);
                        return mm7.a;
                    }
                };
            }
        }
        i10 |= 384;
        z4 = z;
        i4 = i2 & 8;
        if (i4 != 0) {
            if ((i & 3072) == 0) {
                z5 = z2;
                if (ra3Var.g(z5)) {
                    i5 = 2048;
                } else {
                    i5 = 1024;
                }
                i10 |= i5;
            }
            i6 = i2 & 16;
            if (i6 != 0) {
                if ((i & 24576) == 0) {
                    if (ra3Var.g(z3)) {
                        i7 = 16384;
                    } else {
                        i7 = 8192;
                    }
                    i10 |= i7;
                }
                if ((i10 & 9363) != 9362) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (ra3Var.R(i10 & 1, z6)) {
                    if (i9 != 0) {
                        lu4Var4 = iu4.b;
                        i8 = 2;
                    } else {
                        i8 = 2;
                        lu4Var4 = lu4Var2;
                    }
                    if (i11 != 0) {
                        z10 = false;
                    } else {
                        z10 = z4;
                    }
                    if (i4 != 0) {
                        z11 = false;
                    } else {
                        z11 = z5;
                    }
                    if (i6 == 0) {
                    }
                    objO = ra3Var.O();
                    lo8Var = wk1.a;
                    if (objO == lo8Var) {
                        float f111 = gn1.a;
                        objO = new ch2(14.0f);
                        ra3Var.k0(objO);
                    }
                    float f112 = ((ch2) objO).U;
                    objO2 = ra3Var.O();
                    if (objO2 == lo8Var) {
                        objO2 = Integer.valueOf(i8);
                        ra3Var.k0(objO2);
                    }
                    final int iIntValue5 = ((Number) objO2).intValue();
                    i07 i07Var5 = ol1.h;
                    dc2 dc2Var5 = (dc2) ra3Var.j(i07Var5);
                    float f113 = gn1.a;
                    final float fC9 = dc2Var5.C(14.0f);
                    objO3 = ra3Var.O();
                    if (objO3 == lo8Var) {
                        objO3 = Float.valueOf(4.0f);
                        ra3Var.k0(objO3);
                    }
                    final float fFloatValue9 = ((Number) objO3).floatValue();
                    final float fC10 = ((dc2) ra3Var.j(i07Var5)).C(f112);
                    float fA8 = ((dc2) ra3Var.j(i07Var5)).A0(vd6Var.h);
                    float fA9 = ((dc2) ra3Var.j(i07Var5)).A0(vd6Var.i);
                    objO4 = ra3Var.O();
                    if (objO4 == lo8Var) {
                        objO4 = a5a.k(Float.valueOf(0.0f));
                        ra3Var.k0(objO4);
                    }
                    oy4Var = (oy4) objO4;
                    float fFloatValue10 = ((Number) oy4Var.getValue()).floatValue();
                    lj7Var = mn1.e;
                    final qz6 qz6VarB13 = wj.b(fFloatValue10, lj7Var, null, ra3Var, 0, 28);
                    if (z12) {
                        lj7Var2 = mn1.f;
                    } else {
                        lj7Var2 = mn1.h;
                    }
                    final qz6 qz6VarA9 = wj.a(fA8, lj7Var2, null, ra3Var, 0, 12);
                    if (z12) {
                        lj7Var3 = mn1.f;
                    } else {
                        lj7Var3 = mn1.h;
                    }
                    final qz6 qz6VarA10 = wj.a(fA9, lj7Var3, null, ra3Var, 0, 12);
                    float f114 = vd6Var.h;
                    if (z12) {
                        lj7Var4 = lj7Var;
                    } else {
                        lj7Var4 = mn1.g;
                    }
                    final qz6 qz6VarB14 = wj.b(f114, lj7Var4, null, ra3Var, 0, 28);
                    float f115 = vd6Var.i;
                    if (z12) {
                        lj7Var5 = lj7Var;
                    } else {
                        lj7Var5 = mn1.g;
                    }
                    final qz6 qz6VarB15 = wj.b(f115, lj7Var5, null, ra3Var, 0, 28);
                    objO5 = ra3Var.O();
                    if (objO5 == lo8Var) {
                        objO5 = new ar3(oy4Var, null, 7);
                        ra3Var.k0(objO5);
                    }
                    f79.c((n93) objO5, ra3Var, mm7.a);
                    qd7.a(0, 0, null, false, false, i29.c(-1392050902, new n93() { // from class: kk7
                        @Override // defpackage.n93
                        public final Object k(Object obj, Object obj2) {
                            ra3 ra3Var2 = (ra3) obj;
                            int iIntValue6 = ((Integer) obj2).intValue();
                            if (ra3Var2.R(iIntValue6 & 1, (iIntValue6 & 3) != 2)) {
                                lu4 lu4VarA = s1a.a(nt6.e(nt6.n(lu4Var4, ((ch2) qz6VarA9.getValue()).U + 28.0f), ((ch2) qz6VarA10.getValue()).U + 28.0f), ((Number) qz6VarB13.getValue()).floatValue());
                                sn4 sn4VarD = o70.d(ro3.V, false);
                                int iHashCode = Long.hashCode(ra3Var2.T);
                                qk5 qk5VarL = ra3Var2.l();
                                lu4 lu4VarD = x29.d(ra3Var2, lu4VarA);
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
                                t58.e(m7a.Y, ra3Var2, lu4VarD);
                                Object objO6 = ra3Var2.O();
                                lo8 lo8Var2 = wk1.a;
                                if (objO6 == lo8Var2) {
                                    objO6 = j33.b(hw4.c(4294929773L), ra3Var2);
                                }
                                final long j = ((ef1) objO6).a;
                                Object objO7 = ra3Var2.O();
                                if (objO7 == lo8Var2) {
                                    objO7 = j33.b(ef1.e, ra3Var2);
                                }
                                final long j2 = ((ef1) objO7).a;
                                final long j3 = ((hn4) ra3Var2.j(jn4.a)).a.A;
                                Object objO8 = ra3Var2.O();
                                if (objO8 == lo8Var2) {
                                    objO8 = j33.b(ef1.b, ra3Var2);
                                }
                                final long j4 = ((ef1) objO8).a;
                                vd6 vd6Var2 = vd6Var;
                                boolean zD = ra3Var2.d(vd6Var2.h) | ra3Var2.d(vd6Var2.i);
                                Object objO9 = ra3Var2.O();
                                if (zD || objO9 == lo8Var2) {
                                    objO9 = Float.valueOf(Integer.min(vd6Var2.h, vd6Var2.i) / 2.0f);
                                    ra3Var2.k0(objO9);
                                }
                                final float fFloatValue11 = ((Number) objO9).floatValue();
                                xz2 xz2Var = nt6.c;
                                final qz6 qz6Var = qz6VarB14;
                                boolean zF = ra3Var2.f(qz6Var);
                                final float f116 = fC9;
                                boolean zC = zF | ra3Var2.c(f116);
                                final qz6 qz6Var2 = qz6VarB15;
                                boolean zF2 = zC | ra3Var2.f(qz6Var2) | ra3Var2.c(fFloatValue11);
                                final float f117 = fC10;
                                boolean zC2 = zF2 | ra3Var2.c(f117) | ra3Var2.e(j3);
                                final boolean z13 = z10;
                                boolean zG = zC2 | ra3Var2.g(z13);
                                final boolean z14 = z11;
                                boolean zG2 = zG | ra3Var2.g(z14);
                                Object objO10 = ra3Var2.O();
                                if (zG2 || objO10 == lo8Var2) {
                                    final float f118 = fFloatValue9;
                                    final int i12 = iIntValue5;
                                    z83 z83Var = new z83() { // from class: mk7
                                        @Override // defpackage.z83
                                        public final Object n(Object obj3) {
                                            lj2 lj2Var = (lj2) obj3;
                                            lj2Var.getClass();
                                            qz6 qz6Var3 = qz6Var;
                                            float fFloatValue12 = ((Number) qz6Var3.getValue()).floatValue();
                                            float f119 = f116;
                                            float f1110 = f119 * 2.0f;
                                            qz6 qz6Var4 = qz6Var2;
                                            long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fFloatValue12 + f1110)) << 32) | (((long) Float.floatToRawIntBits(((Number) qz6Var4.getValue()).floatValue() + f1110)) & 4294967295L);
                                            float f1111 = fFloatValue11;
                                            float f1112 = f117 + f1111;
                                            lj2.K(lj2Var, j3, 0L, jFloatToRawIntBits, (((long) Float.floatToRawIntBits(f1112)) << 32) | (((long) Float.floatToRawIntBits(f1112)) & 4294967295L), null, 0.0f, 242);
                                            float f1113 = f118;
                                            int i13 = i12;
                                            float f1114 = i13;
                                            float f1115 = (f119 - f1113) + f1114;
                                            float f1116 = (f1113 - f1114) * 2.0f;
                                            float f1117 = (f1111 + f1113) - f1114;
                                            lj2.K(lj2Var, j2, (((long) Float.floatToRawIntBits(f1115)) << 32) | (((long) Float.floatToRawIntBits(f1115)) & 4294967295L), (((long) Float.floatToRawIntBits(((Number) qz6Var4.getValue()).floatValue() + f1116)) & 4294967295L) | (((long) Float.floatToRawIntBits(((Number) qz6Var3.getValue()).floatValue() + f1116)) << 32), (((long) Float.floatToRawIntBits(f1117)) & 4294967295L) | (((long) Float.floatToRawIntBits(f1117)) << 32), null, 0.0f, 240);
                                            float f1118 = i13 * 2;
                                            long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(((Number) qz6Var3.getValue()).floatValue() - f1118)) << 32) | (((long) Float.floatToRawIntBits(((Number) qz6Var4.getValue()).floatValue() - f1118)) & 4294967295L);
                                            float f1119 = f1111 - f1114;
                                            long jFloatToRawIntBits3 = (((long) Float.floatToRawIntBits(f1119)) & 4294967295L) | (((long) Float.floatToRawIntBits(f1119)) << 32);
                                            float f20 = f119 + f1114;
                                            lj2.K(lj2Var, j, (((long) Float.floatToRawIntBits(f20)) << 32) | (((long) Float.floatToRawIntBits(f20)) & 4294967295L), jFloatToRawIntBits2, jFloatToRawIntBits3, null, 0.0f, 240);
                                            if (z13) {
                                                boolean z15 = z14;
                                                float f21 = z15 ? f20 : 0.0f;
                                                if (!z15) {
                                                    f20 = 0.0f;
                                                }
                                                lj2.K(lj2Var, j4, (((long) Float.floatToRawIntBits(f21)) << 32) | (((long) Float.floatToRawIntBits(f20)) & 4294967295L), jFloatToRawIntBits2, jFloatToRawIntBits3, null, 0.0f, 240);
                                            }
                                            return mm7.a;
                                        }
                                    };
                                    ra3Var2.k0(z83Var);
                                    objO10 = z83Var;
                                }
                                naa.a(xz2Var, (z83) objO10, ra3Var2, 6);
                                ra3Var2.p(true);
                            } else {
                                ra3Var2.U();
                            }
                            return mm7.a;
                        }
                    }, ra3Var), ra3Var, 196608, 31);
                    lu4Var3 = lu4Var4;
                    z8 = z10;
                    z9 = z11;
                    z7 = z12;
                } else {
                    ra3Var.U();
                    z7 = z3;
                    lu4Var3 = lu4Var2;
                    z8 = z4;
                    z9 = z5;
                }
                m16VarT = ra3Var.t();
                if (m16VarT != null) {
                    m16VarT.d = new n93() { // from class: lk7
                        @Override // defpackage.n93
                        public final Object k(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            dv9.c(lu4Var3, vd6Var, z8, z9, z7, (ra3) obj, hv9.j(i | 1), i2);
                            return mm7.a;
                        }
                    };
                }
            }
            i10 |= 24576;
            if ((i10 & 9363) != 9362) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (ra3Var.R(i10 & 1, z6)) {
                if (i9 != 0) {
                    lu4Var4 = iu4.b;
                    i8 = 2;
                } else {
                    i8 = 2;
                    lu4Var4 = lu4Var2;
                }
                if (i11 != 0) {
                    z10 = false;
                } else {
                    z10 = z4;
                }
                if (i4 != 0) {
                    z11 = false;
                } else {
                    z11 = z5;
                }
                if (i6 == 0) {
                }
                objO = ra3Var.O();
                lo8Var = wk1.a;
                if (objO == lo8Var) {
                    float f116 = gn1.a;
                    objO = new ch2(14.0f);
                    ra3Var.k0(objO);
                }
                float f117 = ((ch2) objO).U;
                objO2 = ra3Var.O();
                if (objO2 == lo8Var) {
                    objO2 = Integer.valueOf(i8);
                    ra3Var.k0(objO2);
                }
                final int iIntValue6 = ((Number) objO2).intValue();
                i07 i07Var6 = ol1.h;
                dc2 dc2Var6 = (dc2) ra3Var.j(i07Var6);
                float f118 = gn1.a;
                final float fC11 = dc2Var6.C(14.0f);
                objO3 = ra3Var.O();
                if (objO3 == lo8Var) {
                    objO3 = Float.valueOf(4.0f);
                    ra3Var.k0(objO3);
                }
                final float fFloatValue11 = ((Number) objO3).floatValue();
                final float fC12 = ((dc2) ra3Var.j(i07Var6)).C(f117);
                float fA10 = ((dc2) ra3Var.j(i07Var6)).A0(vd6Var.h);
                float fA11 = ((dc2) ra3Var.j(i07Var6)).A0(vd6Var.i);
                objO4 = ra3Var.O();
                if (objO4 == lo8Var) {
                    objO4 = a5a.k(Float.valueOf(0.0f));
                    ra3Var.k0(objO4);
                }
                oy4Var = (oy4) objO4;
                float fFloatValue12 = ((Number) oy4Var.getValue()).floatValue();
                lj7Var = mn1.e;
                final qz6 qz6VarB16 = wj.b(fFloatValue12, lj7Var, null, ra3Var, 0, 28);
                if (z12) {
                    lj7Var2 = mn1.f;
                } else {
                    lj7Var2 = mn1.h;
                }
                final qz6 qz6VarA11 = wj.a(fA10, lj7Var2, null, ra3Var, 0, 12);
                if (z12) {
                    lj7Var3 = mn1.f;
                } else {
                    lj7Var3 = mn1.h;
                }
                final qz6 qz6VarA12 = wj.a(fA11, lj7Var3, null, ra3Var, 0, 12);
                float f119 = vd6Var.h;
                if (z12) {
                    lj7Var4 = lj7Var;
                } else {
                    lj7Var4 = mn1.g;
                }
                final qz6 qz6VarB17 = wj.b(f119, lj7Var4, null, ra3Var, 0, 28);
                float f1110 = vd6Var.i;
                if (z12) {
                    lj7Var5 = lj7Var;
                } else {
                    lj7Var5 = mn1.g;
                }
                final qz6 qz6VarB18 = wj.b(f1110, lj7Var5, null, ra3Var, 0, 28);
                objO5 = ra3Var.O();
                if (objO5 == lo8Var) {
                    objO5 = new ar3(oy4Var, null, 7);
                    ra3Var.k0(objO5);
                }
                f79.c((n93) objO5, ra3Var, mm7.a);
                qd7.a(0, 0, null, false, false, i29.c(-1392050902, new n93() { // from class: kk7
                    @Override // defpackage.n93
                    public final Object k(Object obj, Object obj2) {
                        ra3 ra3Var2 = (ra3) obj;
                        int iIntValue7 = ((Integer) obj2).intValue();
                        if (ra3Var2.R(iIntValue7 & 1, (iIntValue7 & 3) != 2)) {
                            lu4 lu4VarA = s1a.a(nt6.e(nt6.n(lu4Var4, ((ch2) qz6VarA11.getValue()).U + 28.0f), ((ch2) qz6VarA12.getValue()).U + 28.0f), ((Number) qz6VarB16.getValue()).floatValue());
                            sn4 sn4VarD = o70.d(ro3.V, false);
                            int iHashCode = Long.hashCode(ra3Var2.T);
                            qk5 qk5VarL = ra3Var2.l();
                            lu4 lu4VarD = x29.d(ra3Var2, lu4VarA);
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
                            t58.e(m7a.Y, ra3Var2, lu4VarD);
                            Object objO6 = ra3Var2.O();
                            lo8 lo8Var2 = wk1.a;
                            if (objO6 == lo8Var2) {
                                objO6 = j33.b(hw4.c(4294929773L), ra3Var2);
                            }
                            final long j = ((ef1) objO6).a;
                            Object objO7 = ra3Var2.O();
                            if (objO7 == lo8Var2) {
                                objO7 = j33.b(ef1.e, ra3Var2);
                            }
                            final long j2 = ((ef1) objO7).a;
                            final long j3 = ((hn4) ra3Var2.j(jn4.a)).a.A;
                            Object objO8 = ra3Var2.O();
                            if (objO8 == lo8Var2) {
                                objO8 = j33.b(ef1.b, ra3Var2);
                            }
                            final long j4 = ((ef1) objO8).a;
                            vd6 vd6Var2 = vd6Var;
                            boolean zD = ra3Var2.d(vd6Var2.h) | ra3Var2.d(vd6Var2.i);
                            Object objO9 = ra3Var2.O();
                            if (zD || objO9 == lo8Var2) {
                                objO9 = Float.valueOf(Integer.min(vd6Var2.h, vd6Var2.i) / 2.0f);
                                ra3Var2.k0(objO9);
                            }
                            final float fFloatValue13 = ((Number) objO9).floatValue();
                            xz2 xz2Var = nt6.c;
                            final qz6 qz6Var = qz6VarB17;
                            boolean zF = ra3Var2.f(qz6Var);
                            final float f1111 = fC11;
                            boolean zC = zF | ra3Var2.c(f1111);
                            final qz6 qz6Var2 = qz6VarB18;
                            boolean zF2 = zC | ra3Var2.f(qz6Var2) | ra3Var2.c(fFloatValue13);
                            final float f1112 = fC12;
                            boolean zC2 = zF2 | ra3Var2.c(f1112) | ra3Var2.e(j3);
                            final boolean z13 = z10;
                            boolean zG = zC2 | ra3Var2.g(z13);
                            final boolean z14 = z11;
                            boolean zG2 = zG | ra3Var2.g(z14);
                            Object objO10 = ra3Var2.O();
                            if (zG2 || objO10 == lo8Var2) {
                                final float f1113 = fFloatValue11;
                                final int i12 = iIntValue6;
                                z83 z83Var = new z83() { // from class: mk7
                                    @Override // defpackage.z83
                                    public final Object n(Object obj3) {
                                        lj2 lj2Var = (lj2) obj3;
                                        lj2Var.getClass();
                                        qz6 qz6Var3 = qz6Var;
                                        float fFloatValue14 = ((Number) qz6Var3.getValue()).floatValue();
                                        float f1114 = f1111;
                                        float f1115 = f1114 * 2.0f;
                                        qz6 qz6Var4 = qz6Var2;
                                        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fFloatValue14 + f1115)) << 32) | (((long) Float.floatToRawIntBits(((Number) qz6Var4.getValue()).floatValue() + f1115)) & 4294967295L);
                                        float f1116 = fFloatValue13;
                                        float f1117 = f1112 + f1116;
                                        lj2.K(lj2Var, j3, 0L, jFloatToRawIntBits, (((long) Float.floatToRawIntBits(f1117)) << 32) | (((long) Float.floatToRawIntBits(f1117)) & 4294967295L), null, 0.0f, 242);
                                        float f1118 = f1113;
                                        int i13 = i12;
                                        float f1119 = i13;
                                        float f11110 = (f1114 - f1118) + f1119;
                                        float f11111 = (f1118 - f1119) * 2.0f;
                                        float f11112 = (f1116 + f1118) - f1119;
                                        lj2.K(lj2Var, j2, (((long) Float.floatToRawIntBits(f11110)) << 32) | (((long) Float.floatToRawIntBits(f11110)) & 4294967295L), (((long) Float.floatToRawIntBits(((Number) qz6Var4.getValue()).floatValue() + f11111)) & 4294967295L) | (((long) Float.floatToRawIntBits(((Number) qz6Var3.getValue()).floatValue() + f11111)) << 32), (((long) Float.floatToRawIntBits(f11112)) & 4294967295L) | (((long) Float.floatToRawIntBits(f11112)) << 32), null, 0.0f, 240);
                                        float f11113 = i13 * 2;
                                        long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(((Number) qz6Var3.getValue()).floatValue() - f11113)) << 32) | (((long) Float.floatToRawIntBits(((Number) qz6Var4.getValue()).floatValue() - f11113)) & 4294967295L);
                                        float f11114 = f1116 - f1119;
                                        long jFloatToRawIntBits3 = (((long) Float.floatToRawIntBits(f11114)) & 4294967295L) | (((long) Float.floatToRawIntBits(f11114)) << 32);
                                        float f20 = f1114 + f1119;
                                        lj2.K(lj2Var, j, (((long) Float.floatToRawIntBits(f20)) << 32) | (((long) Float.floatToRawIntBits(f20)) & 4294967295L), jFloatToRawIntBits2, jFloatToRawIntBits3, null, 0.0f, 240);
                                        if (z13) {
                                            boolean z15 = z14;
                                            float f21 = z15 ? f20 : 0.0f;
                                            if (!z15) {
                                                f20 = 0.0f;
                                            }
                                            lj2.K(lj2Var, j4, (((long) Float.floatToRawIntBits(f21)) << 32) | (((long) Float.floatToRawIntBits(f20)) & 4294967295L), jFloatToRawIntBits2, jFloatToRawIntBits3, null, 0.0f, 240);
                                        }
                                        return mm7.a;
                                    }
                                };
                                ra3Var2.k0(z83Var);
                                objO10 = z83Var;
                            }
                            naa.a(xz2Var, (z83) objO10, ra3Var2, 6);
                            ra3Var2.p(true);
                        } else {
                            ra3Var2.U();
                        }
                        return mm7.a;
                    }
                }, ra3Var), ra3Var, 196608, 31);
                lu4Var3 = lu4Var4;
                z8 = z10;
                z9 = z11;
                z7 = z12;
            } else {
                ra3Var.U();
                z7 = z3;
                lu4Var3 = lu4Var2;
                z8 = z4;
                z9 = z5;
            }
            m16VarT = ra3Var.t();
            if (m16VarT != null) {
                m16VarT.d = new n93() { // from class: lk7
                    @Override // defpackage.n93
                    public final Object k(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        dv9.c(lu4Var3, vd6Var, z8, z9, z7, (ra3) obj, hv9.j(i | 1), i2);
                        return mm7.a;
                    }
                };
            }
        }
        i10 |= 3072;
        z5 = z2;
        i6 = i2 & 16;
        if (i6 != 0) {
            if ((i & 24576) == 0) {
                if (ra3Var.g(z3)) {
                    i7 = 16384;
                } else {
                    i7 = 8192;
                }
                i10 |= i7;
            }
            if ((i10 & 9363) != 9362) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (ra3Var.R(i10 & 1, z6)) {
                if (i9 != 0) {
                    lu4Var4 = iu4.b;
                    i8 = 2;
                } else {
                    i8 = 2;
                    lu4Var4 = lu4Var2;
                }
                if (i11 != 0) {
                    z10 = false;
                } else {
                    z10 = z4;
                }
                if (i4 != 0) {
                    z11 = false;
                } else {
                    z11 = z5;
                }
                if (i6 == 0) {
                }
                objO = ra3Var.O();
                lo8Var = wk1.a;
                if (objO == lo8Var) {
                    float f1111 = gn1.a;
                    objO = new ch2(14.0f);
                    ra3Var.k0(objO);
                }
                float f1112 = ((ch2) objO).U;
                objO2 = ra3Var.O();
                if (objO2 == lo8Var) {
                    objO2 = Integer.valueOf(i8);
                    ra3Var.k0(objO2);
                }
                final int iIntValue7 = ((Number) objO2).intValue();
                i07 i07Var7 = ol1.h;
                dc2 dc2Var7 = (dc2) ra3Var.j(i07Var7);
                float f1113 = gn1.a;
                final float fC13 = dc2Var7.C(14.0f);
                objO3 = ra3Var.O();
                if (objO3 == lo8Var) {
                    objO3 = Float.valueOf(4.0f);
                    ra3Var.k0(objO3);
                }
                final float fFloatValue13 = ((Number) objO3).floatValue();
                final float fC14 = ((dc2) ra3Var.j(i07Var7)).C(f1112);
                float fA12 = ((dc2) ra3Var.j(i07Var7)).A0(vd6Var.h);
                float fA13 = ((dc2) ra3Var.j(i07Var7)).A0(vd6Var.i);
                objO4 = ra3Var.O();
                if (objO4 == lo8Var) {
                    objO4 = a5a.k(Float.valueOf(0.0f));
                    ra3Var.k0(objO4);
                }
                oy4Var = (oy4) objO4;
                float fFloatValue14 = ((Number) oy4Var.getValue()).floatValue();
                lj7Var = mn1.e;
                final qz6 qz6VarB19 = wj.b(fFloatValue14, lj7Var, null, ra3Var, 0, 28);
                if (z12) {
                    lj7Var2 = mn1.f;
                } else {
                    lj7Var2 = mn1.h;
                }
                final qz6 qz6VarA13 = wj.a(fA12, lj7Var2, null, ra3Var, 0, 12);
                if (z12) {
                    lj7Var3 = mn1.f;
                } else {
                    lj7Var3 = mn1.h;
                }
                final qz6 qz6VarA14 = wj.a(fA13, lj7Var3, null, ra3Var, 0, 12);
                float f1114 = vd6Var.h;
                if (z12) {
                    lj7Var4 = lj7Var;
                } else {
                    lj7Var4 = mn1.g;
                }
                final qz6 qz6VarB110 = wj.b(f1114, lj7Var4, null, ra3Var, 0, 28);
                float f1115 = vd6Var.i;
                if (z12) {
                    lj7Var5 = lj7Var;
                } else {
                    lj7Var5 = mn1.g;
                }
                final qz6 qz6VarB111 = wj.b(f1115, lj7Var5, null, ra3Var, 0, 28);
                objO5 = ra3Var.O();
                if (objO5 == lo8Var) {
                    objO5 = new ar3(oy4Var, null, 7);
                    ra3Var.k0(objO5);
                }
                f79.c((n93) objO5, ra3Var, mm7.a);
                qd7.a(0, 0, null, false, false, i29.c(-1392050902, new n93() { // from class: kk7
                    @Override // defpackage.n93
                    public final Object k(Object obj, Object obj2) {
                        ra3 ra3Var2 = (ra3) obj;
                        int iIntValue8 = ((Integer) obj2).intValue();
                        if (ra3Var2.R(iIntValue8 & 1, (iIntValue8 & 3) != 2)) {
                            lu4 lu4VarA = s1a.a(nt6.e(nt6.n(lu4Var4, ((ch2) qz6VarA13.getValue()).U + 28.0f), ((ch2) qz6VarA14.getValue()).U + 28.0f), ((Number) qz6VarB19.getValue()).floatValue());
                            sn4 sn4VarD = o70.d(ro3.V, false);
                            int iHashCode = Long.hashCode(ra3Var2.T);
                            qk5 qk5VarL = ra3Var2.l();
                            lu4 lu4VarD = x29.d(ra3Var2, lu4VarA);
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
                            t58.e(m7a.Y, ra3Var2, lu4VarD);
                            Object objO6 = ra3Var2.O();
                            lo8 lo8Var2 = wk1.a;
                            if (objO6 == lo8Var2) {
                                objO6 = j33.b(hw4.c(4294929773L), ra3Var2);
                            }
                            final long j = ((ef1) objO6).a;
                            Object objO7 = ra3Var2.O();
                            if (objO7 == lo8Var2) {
                                objO7 = j33.b(ef1.e, ra3Var2);
                            }
                            final long j2 = ((ef1) objO7).a;
                            final long j3 = ((hn4) ra3Var2.j(jn4.a)).a.A;
                            Object objO8 = ra3Var2.O();
                            if (objO8 == lo8Var2) {
                                objO8 = j33.b(ef1.b, ra3Var2);
                            }
                            final long j4 = ((ef1) objO8).a;
                            vd6 vd6Var2 = vd6Var;
                            boolean zD = ra3Var2.d(vd6Var2.h) | ra3Var2.d(vd6Var2.i);
                            Object objO9 = ra3Var2.O();
                            if (zD || objO9 == lo8Var2) {
                                objO9 = Float.valueOf(Integer.min(vd6Var2.h, vd6Var2.i) / 2.0f);
                                ra3Var2.k0(objO9);
                            }
                            final float fFloatValue15 = ((Number) objO9).floatValue();
                            xz2 xz2Var = nt6.c;
                            final qz6 qz6Var = qz6VarB110;
                            boolean zF = ra3Var2.f(qz6Var);
                            final float f1116 = fC13;
                            boolean zC = zF | ra3Var2.c(f1116);
                            final qz6 qz6Var2 = qz6VarB111;
                            boolean zF2 = zC | ra3Var2.f(qz6Var2) | ra3Var2.c(fFloatValue15);
                            final float f1117 = fC14;
                            boolean zC2 = zF2 | ra3Var2.c(f1117) | ra3Var2.e(j3);
                            final boolean z13 = z10;
                            boolean zG = zC2 | ra3Var2.g(z13);
                            final boolean z14 = z11;
                            boolean zG2 = zG | ra3Var2.g(z14);
                            Object objO10 = ra3Var2.O();
                            if (zG2 || objO10 == lo8Var2) {
                                final float f1118 = fFloatValue13;
                                final int i12 = iIntValue7;
                                z83 z83Var = new z83() { // from class: mk7
                                    @Override // defpackage.z83
                                    public final Object n(Object obj3) {
                                        lj2 lj2Var = (lj2) obj3;
                                        lj2Var.getClass();
                                        qz6 qz6Var3 = qz6Var;
                                        float fFloatValue16 = ((Number) qz6Var3.getValue()).floatValue();
                                        float f1119 = f1116;
                                        float f11110 = f1119 * 2.0f;
                                        qz6 qz6Var4 = qz6Var2;
                                        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fFloatValue16 + f11110)) << 32) | (((long) Float.floatToRawIntBits(((Number) qz6Var4.getValue()).floatValue() + f11110)) & 4294967295L);
                                        float f11111 = fFloatValue15;
                                        float f11112 = f1117 + f11111;
                                        lj2.K(lj2Var, j3, 0L, jFloatToRawIntBits, (((long) Float.floatToRawIntBits(f11112)) << 32) | (((long) Float.floatToRawIntBits(f11112)) & 4294967295L), null, 0.0f, 242);
                                        float f11113 = f1118;
                                        int i13 = i12;
                                        float f11114 = i13;
                                        float f11115 = (f1119 - f11113) + f11114;
                                        float f11116 = (f11113 - f11114) * 2.0f;
                                        float f11117 = (f11111 + f11113) - f11114;
                                        lj2.K(lj2Var, j2, (((long) Float.floatToRawIntBits(f11115)) << 32) | (((long) Float.floatToRawIntBits(f11115)) & 4294967295L), (((long) Float.floatToRawIntBits(((Number) qz6Var4.getValue()).floatValue() + f11116)) & 4294967295L) | (((long) Float.floatToRawIntBits(((Number) qz6Var3.getValue()).floatValue() + f11116)) << 32), (((long) Float.floatToRawIntBits(f11117)) & 4294967295L) | (((long) Float.floatToRawIntBits(f11117)) << 32), null, 0.0f, 240);
                                        float f11118 = i13 * 2;
                                        long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(((Number) qz6Var3.getValue()).floatValue() - f11118)) << 32) | (((long) Float.floatToRawIntBits(((Number) qz6Var4.getValue()).floatValue() - f11118)) & 4294967295L);
                                        float f11119 = f11111 - f11114;
                                        long jFloatToRawIntBits3 = (((long) Float.floatToRawIntBits(f11119)) & 4294967295L) | (((long) Float.floatToRawIntBits(f11119)) << 32);
                                        float f20 = f1119 + f11114;
                                        lj2.K(lj2Var, j, (((long) Float.floatToRawIntBits(f20)) << 32) | (((long) Float.floatToRawIntBits(f20)) & 4294967295L), jFloatToRawIntBits2, jFloatToRawIntBits3, null, 0.0f, 240);
                                        if (z13) {
                                            boolean z15 = z14;
                                            float f21 = z15 ? f20 : 0.0f;
                                            if (!z15) {
                                                f20 = 0.0f;
                                            }
                                            lj2.K(lj2Var, j4, (((long) Float.floatToRawIntBits(f21)) << 32) | (((long) Float.floatToRawIntBits(f20)) & 4294967295L), jFloatToRawIntBits2, jFloatToRawIntBits3, null, 0.0f, 240);
                                        }
                                        return mm7.a;
                                    }
                                };
                                ra3Var2.k0(z83Var);
                                objO10 = z83Var;
                            }
                            naa.a(xz2Var, (z83) objO10, ra3Var2, 6);
                            ra3Var2.p(true);
                        } else {
                            ra3Var2.U();
                        }
                        return mm7.a;
                    }
                }, ra3Var), ra3Var, 196608, 31);
                lu4Var3 = lu4Var4;
                z8 = z10;
                z9 = z11;
                z7 = z12;
            } else {
                ra3Var.U();
                z7 = z3;
                lu4Var3 = lu4Var2;
                z8 = z4;
                z9 = z5;
            }
            m16VarT = ra3Var.t();
            if (m16VarT != null) {
                m16VarT.d = new n93() { // from class: lk7
                    @Override // defpackage.n93
                    public final Object k(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        dv9.c(lu4Var3, vd6Var, z8, z9, z7, (ra3) obj, hv9.j(i | 1), i2);
                        return mm7.a;
                    }
                };
            }
        }
        i10 |= 24576;
        if ((i10 & 9363) != 9362) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (ra3Var.R(i10 & 1, z6)) {
            if (i9 != 0) {
                lu4Var4 = iu4.b;
                i8 = 2;
            } else {
                i8 = 2;
                lu4Var4 = lu4Var2;
            }
            if (i11 != 0) {
                z10 = false;
            } else {
                z10 = z4;
            }
            if (i4 != 0) {
                z11 = false;
            } else {
                z11 = z5;
            }
            if (i6 == 0) {
            }
            objO = ra3Var.O();
            lo8Var = wk1.a;
            if (objO == lo8Var) {
                float f1116 = gn1.a;
                objO = new ch2(14.0f);
                ra3Var.k0(objO);
            }
            float f1117 = ((ch2) objO).U;
            objO2 = ra3Var.O();
            if (objO2 == lo8Var) {
                objO2 = Integer.valueOf(i8);
                ra3Var.k0(objO2);
            }
            final int iIntValue8 = ((Number) objO2).intValue();
            i07 i07Var8 = ol1.h;
            dc2 dc2Var8 = (dc2) ra3Var.j(i07Var8);
            float f1118 = gn1.a;
            final float fC15 = dc2Var8.C(14.0f);
            objO3 = ra3Var.O();
            if (objO3 == lo8Var) {
                objO3 = Float.valueOf(4.0f);
                ra3Var.k0(objO3);
            }
            final float fFloatValue15 = ((Number) objO3).floatValue();
            final float fC16 = ((dc2) ra3Var.j(i07Var8)).C(f1117);
            float fA14 = ((dc2) ra3Var.j(i07Var8)).A0(vd6Var.h);
            float fA15 = ((dc2) ra3Var.j(i07Var8)).A0(vd6Var.i);
            objO4 = ra3Var.O();
            if (objO4 == lo8Var) {
                objO4 = a5a.k(Float.valueOf(0.0f));
                ra3Var.k0(objO4);
            }
            oy4Var = (oy4) objO4;
            float fFloatValue16 = ((Number) oy4Var.getValue()).floatValue();
            lj7Var = mn1.e;
            final qz6 qz6VarB112 = wj.b(fFloatValue16, lj7Var, null, ra3Var, 0, 28);
            if (z12) {
                lj7Var2 = mn1.f;
            } else {
                lj7Var2 = mn1.h;
            }
            final qz6 qz6VarA15 = wj.a(fA14, lj7Var2, null, ra3Var, 0, 12);
            if (z12) {
                lj7Var3 = mn1.f;
            } else {
                lj7Var3 = mn1.h;
            }
            final qz6 qz6VarA16 = wj.a(fA15, lj7Var3, null, ra3Var, 0, 12);
            float f1119 = vd6Var.h;
            if (z12) {
                lj7Var4 = lj7Var;
            } else {
                lj7Var4 = mn1.g;
            }
            final qz6 qz6VarB113 = wj.b(f1119, lj7Var4, null, ra3Var, 0, 28);
            float f11110 = vd6Var.i;
            if (z12) {
                lj7Var5 = lj7Var;
            } else {
                lj7Var5 = mn1.g;
            }
            final qz6 qz6VarB114 = wj.b(f11110, lj7Var5, null, ra3Var, 0, 28);
            objO5 = ra3Var.O();
            if (objO5 == lo8Var) {
                objO5 = new ar3(oy4Var, null, 7);
                ra3Var.k0(objO5);
            }
            f79.c((n93) objO5, ra3Var, mm7.a);
            qd7.a(0, 0, null, false, false, i29.c(-1392050902, new n93() { // from class: kk7
                @Override // defpackage.n93
                public final Object k(Object obj, Object obj2) {
                    ra3 ra3Var2 = (ra3) obj;
                    int iIntValue9 = ((Integer) obj2).intValue();
                    if (ra3Var2.R(iIntValue9 & 1, (iIntValue9 & 3) != 2)) {
                        lu4 lu4VarA = s1a.a(nt6.e(nt6.n(lu4Var4, ((ch2) qz6VarA15.getValue()).U + 28.0f), ((ch2) qz6VarA16.getValue()).U + 28.0f), ((Number) qz6VarB112.getValue()).floatValue());
                        sn4 sn4VarD = o70.d(ro3.V, false);
                        int iHashCode = Long.hashCode(ra3Var2.T);
                        qk5 qk5VarL = ra3Var2.l();
                        lu4 lu4VarD = x29.d(ra3Var2, lu4VarA);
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
                        t58.e(m7a.Y, ra3Var2, lu4VarD);
                        Object objO6 = ra3Var2.O();
                        lo8 lo8Var2 = wk1.a;
                        if (objO6 == lo8Var2) {
                            objO6 = j33.b(hw4.c(4294929773L), ra3Var2);
                        }
                        final long j = ((ef1) objO6).a;
                        Object objO7 = ra3Var2.O();
                        if (objO7 == lo8Var2) {
                            objO7 = j33.b(ef1.e, ra3Var2);
                        }
                        final long j2 = ((ef1) objO7).a;
                        final long j3 = ((hn4) ra3Var2.j(jn4.a)).a.A;
                        Object objO8 = ra3Var2.O();
                        if (objO8 == lo8Var2) {
                            objO8 = j33.b(ef1.b, ra3Var2);
                        }
                        final long j4 = ((ef1) objO8).a;
                        vd6 vd6Var2 = vd6Var;
                        boolean zD = ra3Var2.d(vd6Var2.h) | ra3Var2.d(vd6Var2.i);
                        Object objO9 = ra3Var2.O();
                        if (zD || objO9 == lo8Var2) {
                            objO9 = Float.valueOf(Integer.min(vd6Var2.h, vd6Var2.i) / 2.0f);
                            ra3Var2.k0(objO9);
                        }
                        final float fFloatValue17 = ((Number) objO9).floatValue();
                        xz2 xz2Var = nt6.c;
                        final qz6 qz6Var = qz6VarB113;
                        boolean zF = ra3Var2.f(qz6Var);
                        final float f11111 = fC15;
                        boolean zC = zF | ra3Var2.c(f11111);
                        final qz6 qz6Var2 = qz6VarB114;
                        boolean zF2 = zC | ra3Var2.f(qz6Var2) | ra3Var2.c(fFloatValue17);
                        final float f11112 = fC16;
                        boolean zC2 = zF2 | ra3Var2.c(f11112) | ra3Var2.e(j3);
                        final boolean z13 = z10;
                        boolean zG = zC2 | ra3Var2.g(z13);
                        final boolean z14 = z11;
                        boolean zG2 = zG | ra3Var2.g(z14);
                        Object objO10 = ra3Var2.O();
                        if (zG2 || objO10 == lo8Var2) {
                            final float f11113 = fFloatValue15;
                            final int i12 = iIntValue8;
                            z83 z83Var = new z83() { // from class: mk7
                                @Override // defpackage.z83
                                public final Object n(Object obj3) {
                                    lj2 lj2Var = (lj2) obj3;
                                    lj2Var.getClass();
                                    qz6 qz6Var3 = qz6Var;
                                    float fFloatValue18 = ((Number) qz6Var3.getValue()).floatValue();
                                    float f11114 = f11111;
                                    float f11115 = f11114 * 2.0f;
                                    qz6 qz6Var4 = qz6Var2;
                                    long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fFloatValue18 + f11115)) << 32) | (((long) Float.floatToRawIntBits(((Number) qz6Var4.getValue()).floatValue() + f11115)) & 4294967295L);
                                    float f11116 = fFloatValue17;
                                    float f11117 = f11112 + f11116;
                                    lj2.K(lj2Var, j3, 0L, jFloatToRawIntBits, (((long) Float.floatToRawIntBits(f11117)) << 32) | (((long) Float.floatToRawIntBits(f11117)) & 4294967295L), null, 0.0f, 242);
                                    float f11118 = f11113;
                                    int i13 = i12;
                                    float f11119 = i13;
                                    float f111110 = (f11114 - f11118) + f11119;
                                    float f111111 = (f11118 - f11119) * 2.0f;
                                    float f111112 = (f11116 + f11118) - f11119;
                                    lj2.K(lj2Var, j2, (((long) Float.floatToRawIntBits(f111110)) << 32) | (((long) Float.floatToRawIntBits(f111110)) & 4294967295L), (((long) Float.floatToRawIntBits(((Number) qz6Var4.getValue()).floatValue() + f111111)) & 4294967295L) | (((long) Float.floatToRawIntBits(((Number) qz6Var3.getValue()).floatValue() + f111111)) << 32), (((long) Float.floatToRawIntBits(f111112)) & 4294967295L) | (((long) Float.floatToRawIntBits(f111112)) << 32), null, 0.0f, 240);
                                    float f111113 = i13 * 2;
                                    long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(((Number) qz6Var3.getValue()).floatValue() - f111113)) << 32) | (((long) Float.floatToRawIntBits(((Number) qz6Var4.getValue()).floatValue() - f111113)) & 4294967295L);
                                    float f111114 = f11116 - f11119;
                                    long jFloatToRawIntBits3 = (((long) Float.floatToRawIntBits(f111114)) & 4294967295L) | (((long) Float.floatToRawIntBits(f111114)) << 32);
                                    float f20 = f11114 + f11119;
                                    lj2.K(lj2Var, j, (((long) Float.floatToRawIntBits(f20)) << 32) | (((long) Float.floatToRawIntBits(f20)) & 4294967295L), jFloatToRawIntBits2, jFloatToRawIntBits3, null, 0.0f, 240);
                                    if (z13) {
                                        boolean z15 = z14;
                                        float f21 = z15 ? f20 : 0.0f;
                                        if (!z15) {
                                            f20 = 0.0f;
                                        }
                                        lj2.K(lj2Var, j4, (((long) Float.floatToRawIntBits(f21)) << 32) | (((long) Float.floatToRawIntBits(f20)) & 4294967295L), jFloatToRawIntBits2, jFloatToRawIntBits3, null, 0.0f, 240);
                                    }
                                    return mm7.a;
                                }
                            };
                            ra3Var2.k0(z83Var);
                            objO10 = z83Var;
                        }
                        naa.a(xz2Var, (z83) objO10, ra3Var2, 6);
                        ra3Var2.p(true);
                    } else {
                        ra3Var2.U();
                    }
                    return mm7.a;
                }
            }, ra3Var), ra3Var, 196608, 31);
            lu4Var3 = lu4Var4;
            z8 = z10;
            z9 = z11;
            z7 = z12;
        } else {
            ra3Var.U();
            z7 = z3;
            lu4Var3 = lu4Var2;
            z8 = z4;
            z9 = z5;
        }
        m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new n93() { // from class: lk7
                @Override // defpackage.n93
                public final Object k(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    dv9.c(lu4Var3, vd6Var, z8, z9, z7, (ra3) obj, hv9.j(i | 1), i2);
                    return mm7.a;
                }
            };
        }
    }

    public static final hf2 d(ct3 ct3Var, fb2 fb2Var) {
        j87 j87Var = ct3Var.c;
        if (!(j87Var instanceof pb3)) {
            return new o83(fb2Var);
        }
        tu7 tu7VarI = p09.i(((pb3) j87Var).getView());
        synchronized (tu7VarI) {
            ru7 ru7Var = tu7VarI.U;
            if (ru7Var != null) {
                Bitmap.Config[] configArr = ar7.a;
                if (oz3.d(Looper.myLooper(), Looper.getMainLooper()) && tu7VarI.X) {
                    tu7VarI.X = false;
                    ru7Var.U = fb2Var;
                    return ru7Var;
                }
            }
            dz6 dz6Var = tu7VarI.V;
            if (dz6Var != null) {
                dz6Var.m(null);
            }
            tu7VarI.V = null;
            ru7 ru7Var2 = new ru7();
            ru7Var2.U = fb2Var;
            tu7VarI.U = ru7Var2;
            return ru7Var2;
        }
    }
}
