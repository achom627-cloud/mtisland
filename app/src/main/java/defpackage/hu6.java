package defpackage;

import com.pryshedko.mtisland.utils.shizuku.ShadeBlockUserService;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class hu6 {
    public static final hu6 a = new hu6();
    public static final zf b = bg.a();

    public static xt6 f(ra3 ra3Var) {
        return j(((hn4) ra3Var.j(jn4.a)).a);
    }

    public static xt6 g(long j, long j2, long j3, long j4, ra3 ra3Var, int i) {
        long j5 = (i & 2) != 0 ? ef1.j : j2;
        long j6 = (i & 4) != 0 ? ef1.j : j3;
        long j7 = (i & 8) != 0 ? ef1.j : j4;
        long j8 = ef1.j;
        xt6 xt6VarJ = j(((hn4) ra3Var.j(jn4.a)).a);
        long j9 = j != 16 ? j : xt6VarJ.a;
        if (j5 == 16) {
            j5 = xt6VarJ.b;
        }
        long j10 = j5;
        if (j6 == 16) {
            j6 = xt6VarJ.c;
        }
        long j11 = j6;
        if (j7 == 16) {
            j7 = xt6VarJ.d;
        }
        long j12 = j7;
        long j13 = j8 != 16 ? j8 : xt6VarJ.e;
        long j14 = j8 != 16 ? j8 : xt6VarJ.f;
        long j15 = j8 != 16 ? j8 : xt6VarJ.g;
        long j16 = j8 != 16 ? j8 : xt6VarJ.h;
        long j17 = j8 != 16 ? j8 : xt6VarJ.i;
        if (j8 == 16) {
            j8 = xt6VarJ.j;
        }
        return new xt6(j9, j10, j11, j12, j13, j14, j15, j16, j17, j8);
    }

    public static void h(lj2 lj2Var, long j, long j2) {
        lj2.x(lj2Var, j2, lj2Var.C(4.0f) / 2.0f, j, null, 0, 120);
    }

    public static void i(lj2 lj2Var, vd5 vd5Var, long j, long j2, long j3, float f, float f2) {
        p86 p86VarB;
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f)) << 32) | (((long) Float.floatToRawIntBits(f)) & 4294967295L);
        long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(f2)) << 32) | (((long) Float.floatToRawIntBits(f2)) & 4294967295L);
        if (vd5Var == vd5.U) {
            float fIntBitsToFloat = Float.intBitsToFloat((int) (j2 >> 32));
            p86VarB = py9.b(nv9.c(j, (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j2 & 4294967295L)))) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32)), jFloatToRawIntBits, jFloatToRawIntBits, jFloatToRawIntBits2, jFloatToRawIntBits2);
        } else {
            float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j2 >> 32));
            p86VarB = py9.b(nv9.c(j, (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j2 & 4294967295L)))) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat2) << 32)), jFloatToRawIntBits, jFloatToRawIntBits2, jFloatToRawIntBits2, jFloatToRawIntBits);
        }
        zf zfVar = b;
        zf.c(zfVar, p86VarB);
        lj2.G0(lj2Var, zfVar, j3, 0.0f, null, 60);
        zfVar.l();
    }

    public static xt6 j(fg1 fg1Var) {
        xt6 xt6Var = fg1Var.e0;
        if (xt6Var != null) {
            return xt6Var;
        }
        xt6 xt6Var2 = new xt6(hg1.d(fg1Var, 25), hg1.d(fg1Var, 25), hg1.d(fg1Var, 31), hg1.d(fg1Var, 31), hg1.d(fg1Var, 25), hw4.f(ef1.b(0.38f, hg1.d(fg1Var, 17)), fg1Var.p), ef1.b(0.38f, hg1.d(fg1Var, 17)), ef1.b(0.12f, hg1.d(fg1Var, 17)), ef1.b(0.12f, hg1.d(fg1Var, 17)), ef1.b(0.38f, hg1.d(fg1Var, 17)));
        fg1Var.e0 = xt6Var2;
        return xt6Var2;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0059  */
    /* JADX WARN: Code duplicated, block: B:32:0x005b  */
    /* JADX WARN: Code duplicated, block: B:35:0x0064  */
    /* JADX WARN: Code duplicated, block: B:44:0x0080 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:46:0x0083  */
    /* JADX WARN: Code duplicated, block: B:49:0x008a  */
    /* JADX WARN: Code duplicated, block: B:52:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:55:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:57:? A[RETURN, SYNTHETIC] */
    public final void a(final nx4 nx4Var, lu4 lu4Var, final xt6 xt6Var, boolean z, long j, ra3 ra3Var, final int i, final int i2) {
        int i3;
        int i4;
        long jA;
        int i5;
        boolean z2;
        final lu4 lu4Var2;
        final long j2;
        final boolean z3;
        m16 m16VarT;
        int i6;
        lu4 lu4Var3;
        boolean z4;
        ra3Var.c0(-290277409);
        if ((i & 6) == 0) {
            i3 = i | (ra3Var.f(nx4Var) ? 4 : 2);
        } else {
            i3 = i;
        }
        int i7 = i3 | 48 | (ra3Var.f(xt6Var) ? 256 : 128);
        int i8 = i2 & 8;
        if (i8 != 0) {
            i4 = i7 | 3072;
        } else {
            i4 = i7 | (ra3Var.g(z) ? 2048 : 1024);
        }
        if ((i2 & 16) == 0) {
            jA = j;
            int i9 = ra3Var.e(jA) ? 16384 : 8192;
            i5 = i4 | i9;
            if ((74899 & i5) != 74898) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (ra3Var.R(i5 & 1, z2)) {
                ra3Var.W();
                if ((i & 1) != 0 || ra3Var.A()) {
                    boolean z5 = i8 == 0 ? z : true;
                    i6 = i2 & 16;
                    iu4 iu4Var = iu4.b;
                    if (i6 != 0) {
                        at7 at7Var = ru6.a;
                        jA = ee9.a(4.0f, 44.0f);
                        i5 &= -57345;
                    }
                    lu4Var3 = iu4Var;
                    z4 = z5;
                } else {
                    ra3Var.U();
                    if ((i2 & 16) != 0) {
                        i5 &= -57345;
                    }
                    lu4Var3 = lu4Var;
                    z4 = z;
                }
                ra3Var.q();
                int i10 = i5 & 14;
                int i11 = i5 << 3;
                b(nx4Var, lu4Var3, xt6Var, z4, jA, ra3Var, 1572864 | (i11 & 458752) | i10 | 432 | (i11 & 7168) | (57344 & i11));
                j2 = jA;
                z3 = z4;
                lu4Var2 = lu4Var3;
            } else {
                ra3Var.U();
                lu4Var2 = lu4Var;
                j2 = jA;
                z3 = z;
            }
            m16VarT = ra3Var.t();
            if (m16VarT != null) {
                m16VarT.d = new n93() { // from class: du6
                    @Override // defpackage.n93
                    public final Object k(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        this.U.a(nx4Var, lu4Var2, xt6Var, z3, j2, (ra3) obj, hv9.j(i | 1), i2);
                        return mm7.a;
                    }
                };
            }
        }
        jA = j;
        i5 = i4 | i9;
        if ((74899 & i5) != 74898) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (ra3Var.R(i5 & 1, z2)) {
            ra3Var.W();
            if ((i & 1) != 0) {
                if (i8 == 0) {
                }
                i6 = i2 & 16;
                iu4 iu4Var2 = iu4.b;
                if (i6 != 0) {
                    at7 at7Var2 = ru6.a;
                    jA = ee9.a(4.0f, 44.0f);
                    i5 &= -57345;
                }
                lu4Var3 = iu4Var2;
                z4 = z5;
            } else {
                if (i8 == 0) {
                }
                i6 = i2 & 16;
                iu4 iu4Var3 = iu4.b;
                if (i6 != 0) {
                    at7 at7Var3 = ru6.a;
                    jA = ee9.a(4.0f, 44.0f);
                    i5 &= -57345;
                }
                lu4Var3 = iu4Var3;
                z4 = z5;
            }
            ra3Var.q();
            int i12 = i5 & 14;
            int i13 = i5 << 3;
            b(nx4Var, lu4Var3, xt6Var, z4, jA, ra3Var, 1572864 | (i13 & 458752) | i12 | 432 | (i13 & 7168) | (57344 & i13));
            j2 = jA;
            z3 = z4;
            lu4Var2 = lu4Var3;
        } else {
            ra3Var.U();
            lu4Var2 = lu4Var;
            j2 = jA;
            z3 = z;
        }
        m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new n93() { // from class: du6
                @Override // defpackage.n93
                public final Object k(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    this.U.a(nx4Var, lu4Var2, xt6Var, z3, j2, (ra3) obj, hv9.j(i | 1), i2);
                    return mm7.a;
                }
            };
        }
    }

    public final void b(final nx4 nx4Var, final lu4 lu4Var, final xt6 xt6Var, final boolean z, final long j, ra3 ra3Var, final int i) {
        int i2;
        ra3Var.c0(-949601789);
        if ((i & 6) == 0) {
            i2 = (ra3Var.f(nx4Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ra3Var.g(false) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= ra3Var.f(lu4Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= ra3Var.f(xt6Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= ra3Var.g(z) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= ra3Var.e(j) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND;
        }
        if ((1572864 & i) == 0) {
            i2 |= ra3Var.f(this) ? 1048576 : 524288;
        }
        if (ra3Var.R(i2 & 1, (599187 & i2) != 599186)) {
            ra3Var.W();
            if ((i & 1) != 0 && !ra3Var.A()) {
                ra3Var.U();
            }
            ra3Var.q();
            int i3 = i2 >> 3;
            ru6.e(nx4Var, lu4Var, xt6Var, z, j, ra3Var, (i2 & 14) | (i3 & 112) | (i3 & 896) | (i3 & 7168) | (i3 & 57344) | ((i2 << 12) & 458752));
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new n93() { // from class: eu6
                @Override // defpackage.n93
                public final Object k(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    this.U.b(nx4Var, lu4Var, xt6Var, z, j, (ra3) obj, hv9.j(i | 1));
                    return mm7.a;
                }
            };
        }
    }

    public final void c(final bv6 bv6Var, lu4 lu4Var, final boolean z, final xt6 xt6Var, n93 n93Var, o93 o93Var, float f, float f2, ra3 ra3Var, final int i) {
        int i2;
        hu6 hu6Var;
        final lu4 lu4Var2;
        final n93 n93Var2;
        final o93 o93Var2;
        final float f3;
        final float f4;
        int i3;
        ra3Var.c0(49984771);
        if ((i & 6) == 0) {
            i2 = (ra3Var.h(bv6Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        int i4 = i2 | 48;
        if ((i & 384) == 0) {
            i4 |= ra3Var.g(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i4 |= ra3Var.f(xt6Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i4 |= 8192;
        }
        int i5 = 196608 | i4;
        if ((1572864 & i) == 0) {
            i5 = 720896 | i4;
        }
        if ((12582912 & i) == 0) {
            i5 |= 4194304;
        }
        if ((100663296 & i) == 0) {
            hu6Var = this;
            i5 |= ra3Var.f(hu6Var) ? 67108864 : 33554432;
        } else {
            hu6Var = this;
        }
        if (ra3Var.R(i5 & 1, (38347923 & i5) != 38347922)) {
            ra3Var.W();
            if ((i & 1) == 0 || ra3Var.A()) {
                boolean z2 = ((((i5 & 7168) ^ 3072) > 2048 && ra3Var.f(xt6Var)) || (i5 & 3072) == 2048) | ((i5 & 896) == 256);
                Object objO = ra3Var.O();
                lo8 lo8Var = wk1.a;
                if (z2 || objO == lo8Var) {
                    objO = new au6(xt6Var, z, 0);
                    ra3Var.k0(objO);
                }
                n93 n93Var3 = (n93) objO;
                Object objO2 = ra3Var.O();
                if (objO2 == lo8Var) {
                    objO2 = oe0.Y;
                    ra3Var.k0(objO2);
                }
                o93 o93Var3 = (o93) objO2;
                at7 at7Var = ru6.a;
                i3 = i5 & (-33087489);
                f3 = 6.0f;
                f4 = 2.0f;
                n93Var2 = n93Var3;
                lu4Var2 = iu4.b;
                o93Var2 = o93Var3;
            } else {
                ra3Var.U();
                i3 = i5 & (-33087489);
                lu4Var2 = lu4Var;
                n93Var2 = n93Var;
                o93Var2 = o93Var;
                f3 = f;
                f4 = f2;
            }
            ra3Var.q();
            int i6 = i3 << 3;
            hu6Var.e(bv6Var, Float.NaN, lu4Var2, z, xt6Var, n93Var2, o93Var2, f3, f4, false, ra3Var, (i6 & 3670016) | 805306416 | (i3 & 14) | (i6 & 896) | (i6 & 7168) | (57344 & i6), ((i3 >> 21) & 112) | 6);
        } else {
            ra3Var.U();
            lu4Var2 = lu4Var;
            n93Var2 = n93Var;
            o93Var2 = o93Var;
            f3 = f;
            f4 = f2;
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new n93() { // from class: bu6
                @Override // defpackage.n93
                public final Object k(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    this.U.c(bv6Var, lu4Var2, z, xt6Var, n93Var2, o93Var2, f3, f4, (ra3) obj, hv9.j(i | 1));
                    return mm7.a;
                }
            };
        }
    }

    public final void d(final bv6 bv6Var, final float f, final lu4 lu4Var, final xt6 xt6Var, final n93 n93Var, o93 o93Var, final float f2, ra3 ra3Var, final int i) {
        int i2;
        float f3;
        lu4 lu4Var2;
        n93 n93Var2;
        final o93 o93Var2;
        o93 o93Var3;
        ra3Var.c0(1691224881);
        if ((i & 6) == 0) {
            i2 = (ra3Var.h(bv6Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            f3 = f;
            i2 |= ra3Var.c(f3) ? 32 : 16;
        } else {
            f3 = f;
        }
        if ((i & 384) == 0) {
            lu4Var2 = lu4Var;
            i2 |= ra3Var.f(lu4Var2) ? 256 : 128;
        } else {
            lu4Var2 = lu4Var;
        }
        if ((i & 3072) == 0) {
            i2 |= ra3Var.g(true) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= ra3Var.f(xt6Var) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            n93Var2 = n93Var;
            i2 |= ra3Var.h(n93Var2) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND;
        } else {
            n93Var2 = n93Var;
        }
        int i3 = i2 | 1572864;
        if ((12582912 & i) == 0) {
            i3 |= ra3Var.c(f2) ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            i3 |= ra3Var.c(2.0f) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i3 |= ra3Var.f(this) ? 536870912 : 268435456;
        }
        if (ra3Var.R(i3 & 1, (306783379 & i3) != 306783378)) {
            ra3Var.W();
            if ((i & 1) == 0 || ra3Var.A()) {
                Object objO = ra3Var.O();
                if (objO == wk1.a) {
                    objO = oe0.Z;
                    ra3Var.k0(objO);
                }
                o93Var3 = (o93) objO;
            } else {
                ra3Var.U();
                o93Var3 = o93Var;
            }
            ra3Var.q();
            o93Var2 = o93Var3;
            e(bv6Var, f3, lu4Var2, true, xt6Var, n93Var2, o93Var2, f2, 2.0f, true, ra3Var, 805306368 | (i3 & 14) | (i3 & 112) | (i3 & 896) | (i3 & 7168) | (57344 & i3) | (458752 & i3) | (3670016 & i3) | (29360128 & i3) | (234881024 & i3), ((i3 >> 24) & 112) | 6);
        } else {
            ra3Var.U();
            o93Var2 = o93Var;
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new n93() { // from class: cu6
                @Override // defpackage.n93
                public final Object k(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    this.U.d(bv6Var, f, lu4Var, xt6Var, n93Var, o93Var2, f2, (ra3) obj, hv9.j(i | 1));
                    return mm7.a;
                }
            };
        }
    }

    public final void e(final bv6 bv6Var, final float f, final lu4 lu4Var, final boolean z, final xt6 xt6Var, final n93 n93Var, final o93 o93Var, final float f2, final float f3, final boolean z2, ra3 ra3Var, final int i, final int i2) {
        int i3;
        float f4;
        int i4;
        lu4 lu4VarE;
        ra3 ra3Var2 = ra3Var;
        ra3Var2.c0(133396521);
        if ((i & 6) == 0) {
            i3 = (ra3Var2.h(bv6Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= ra3Var2.c(f) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= ra3Var2.f(lu4Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= ra3Var2.g(z) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= ra3Var2.f(xt6Var) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i3 |= ra3Var2.h(n93Var) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND;
        }
        if ((1572864 & i) == 0) {
            i3 |= ra3Var2.h(o93Var) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            f4 = f2;
            i3 |= ra3Var2.c(f4) ? 8388608 : 4194304;
        } else {
            f4 = f2;
        }
        if ((i & 100663296) == 0) {
            i3 |= ra3Var2.c(f3) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i3 |= ra3Var2.g(z2) ? 536870912 : 268435456;
        }
        if ((i2 & 6) == 0) {
            i4 = i2 | (ra3Var2.g(false) ? 4 : 2);
        } else {
            i4 = i2;
        }
        if (ra3Var2.R(i3 & 1, ((i3 & 306783379) == 306783378 && (i4 & 3) == 2) ? false : true)) {
            int i5 = i3;
            final long jA = xt6Var.a(z, false);
            final long jA2 = xt6Var.a(z, true);
            long j = z ? xt6Var.e : xt6Var.j;
            long j2 = z ? xt6Var.c : xt6Var.h;
            ((x76) ra3Var2.j(k76.a)).getClass();
            if (bv6Var.e()) {
                at7 at7Var = ru6.a;
                lu4VarE = nt6.b(nt6.n(lu4Var, 16.0f), 1.0f);
            } else {
                lu4 lu4VarC = nt6.c(lu4Var, 1.0f);
                at7 at7Var2 = ru6.a;
                lu4VarE = nt6.e(lu4VarC, 16.0f);
            }
            int i6 = i5 & 112;
            boolean zH = (i6 == 32) | ra3Var2.h(bv6Var);
            Object objO = ra3Var2.O();
            lo8 lo8Var = wk1.a;
            if (zH || objO == lo8Var) {
                objO = new zi(f, bv6Var);
                ra3Var2.k0(objO);
            }
            lu4 lu4VarC2 = lu4VarE.c(ia9.d(iu4.b, (o93) objO));
            boolean zH2 = (i6 == 32) | ra3Var2.h(bv6Var) | ((i4 & 14) == 4) | ra3Var2.e(jA) | ra3Var2.e(jA2) | ra3Var2.e(j) | ra3Var2.e(j2) | ((i5 & 29360128) == 8388608) | ra3Var2.c(0.0f) | ((i5 & 234881024) == 67108864) | ((i5 & 458752) == 131072) | ((i5 & 3670016) == 1048576) | ((i5 & 1879048192) == 536870912);
            Object objO2 = ra3Var2.O();
            if (zH2 || objO2 == lo8Var) {
                final long j3 = j;
                final long j4 = j2;
                final float f5 = f4;
                z83 z83Var = new z83() { // from class: fu6
                    /* JADX WARN: Code duplicated, block: B:117:0x026e  */
                    /* JADX WARN: Code duplicated, block: B:137:0x02a7  */
                    /* JADX WARN: Code duplicated, block: B:144:0x02dd  */
                    /* JADX WARN: Code duplicated, block: B:146:0x02fc  */
                    /* JADX WARN: Code duplicated, block: B:148:0x0301  */
                    /* JADX WARN: Code duplicated, block: B:150:0x031c  */
                    /* JADX WARN: Code duplicated, block: B:154:0x034c  */
                    /* JADX WARN: Code duplicated, block: B:158:0x0357  */
                    /* JADX WARN: Code duplicated, block: B:159:0x035c  */
                    /* JADX WARN: Code duplicated, block: B:161:0x0364  */
                    /* JADX WARN: Code duplicated, block: B:165:0x036b  */
                    /* JADX WARN: Code duplicated, block: B:167:0x0389 A[DONT_INVERT] */
                    /* JADX WARN: Code duplicated, block: B:168:0x038b  */
                    /* JADX WARN: Code duplicated, block: B:169:0x03b2  */
                    /* JADX WARN: Code duplicated, block: B:172:0x03d8  */
                    /* JADX WARN: Code duplicated, block: B:175:0x03df  */
                    /* JADX WARN: Code duplicated, block: B:66:0x0126  */
                    @Override // defpackage.z83
                    public final Object n(Object obj) {
                        float fC;
                        float fC2;
                        float fC3;
                        float f6;
                        long j5;
                        char c;
                        float[] fArr;
                        float f7;
                        boolean z3;
                        vd5 vd5Var;
                        n93 n93Var2;
                        float[] fArr2;
                        float f8;
                        float f9;
                        float f10;
                        float f11;
                        int length;
                        int i7;
                        int i8;
                        float f12;
                        float fE;
                        long jFloatToRawIntBits;
                        long j6;
                        long jFloatToRawIntBits2;
                        int iFloatToRawIntBits;
                        lj2 lj2Var;
                        long jFloatToRawIntBits3;
                        int iFloatToRawIntBits2;
                        long jFloatToRawIntBits4;
                        long jFloatToRawIntBits5;
                        int iFloatToRawIntBits3;
                        long jFloatToRawIntBits6;
                        int iFloatToRawIntBits4;
                        long jFloatToRawIntBits7;
                        long jFloatToRawIntBits8;
                        int iFloatToRawIntBits5;
                        long jFloatToRawIntBits9;
                        lj2 lj2Var2 = (lj2) obj;
                        float f13 = f;
                        boolean zB = ch2.b(f13, Float.NaN);
                        bv6 bv6Var2 = bv6Var;
                        if (zB) {
                            fC = (bv6Var2.e() ? Float.intBitsToFloat((int) (lj2Var2.d() >> 32)) : Float.intBitsToFloat((int) (lj2Var2.d() & 4294967295L))) / 2.0f;
                        } else {
                            fC = lj2Var2.C(f13);
                        }
                        bv6Var2.c();
                        gi5 gi5Var = bv6Var2.h0;
                        gi5 gi5Var2 = bv6Var2.g0;
                        bv6Var2.c();
                        float fA0 = lj2Var2.A0(gi5Var2.a());
                        float fA1 = lj2Var2.A0(gi5Var.a());
                        hu6 hu6Var = hu6.a;
                        float[] fArr3 = bv6Var2.b0;
                        float fC4 = bv6Var2.c();
                        float f14 = f5 + 0.0f;
                        float fF0 = lj2Var2.F0(fC);
                        vd5 vd5Var2 = bv6Var2.i0;
                        boolean z4 = vd5Var2 == vd5.U;
                        boolean z5 = lj2Var2.getLayoutDirection() == d64.V;
                        boolean z6 = z5 && !z4;
                        float fC5 = lj2Var2.C(fF0);
                        long jD = lj2Var2.d();
                        float fIntBitsToFloat = Float.intBitsToFloat((int) (z4 ? jD & 4294967295L : jD >> 32));
                        fArr3.getClass();
                        if (oz3.c(0.0f, fArr3.length == 0 ? null : Float.valueOf(fArr3[0])) || oz3.c(0.0f, bt.E(fArr3))) {
                        }
                        float fB = (fArr3.length == 0 || (oz3.c(fC4, fArr3.length != 0 ? Float.valueOf(fArr3[0]) : null) || oz3.c(fC4, bt.E(fArr3)))) ? uq1.b(fIntBitsToFloat, 0.0f, fC4, 0.0f) : (((fIntBitsToFloat - 0.0f) - (fC5 * 2.0f)) * fC4) + 0.0f + fC5;
                        int length2 = fArr3.length;
                        float fC6 = lj2Var2.C(f3);
                        if (z4) {
                            if (ch2.a(0.0f, 0.0f) > 0) {
                                lj2Var2.C(0.0f);
                                lj2Var2.C(0.0f);
                            }
                            if (ch2.a(f14, 0.0f) > 0) {
                                fC2 = lj2Var2.C(fA1) / 2.0f;
                                fC3 = lj2Var2.C(f14);
                                f6 = fC3 + fC2;
                            } else {
                                f6 = 0.0f;
                            }
                        } else {
                            if (ch2.a(0.0f, 0.0f) > 0) {
                                lj2Var2.C(0.0f);
                                lj2Var2.C(0.0f);
                            }
                            if (ch2.a(f14, 0.0f) > 0) {
                                fC2 = lj2Var2.C(fA0) / 2.0f;
                                fC3 = lj2Var2.C(f14);
                                f6 = fC3 + fC2;
                            } else {
                                f6 = 0.0f;
                            }
                        }
                        long jD0 = lj2Var2.d0();
                        Float.intBitsToFloat((int) (z4 ? jD0 & 4294967295L : jD0 >> 32));
                        boolean z7 = z2;
                        if (z7) {
                            int length3 = fArr3.length;
                        }
                        float f15 = fIntBitsToFloat - f6;
                        if (!z7 || fArr3.length != 0) {
                            f15 -= fC5;
                        }
                        n93 n93Var3 = n93Var;
                        if (fB < f15) {
                            float f16 = z6 ? fC5 : fC6;
                            float f17 = z6 ? fC6 : fC5;
                            float f18 = fB + f6;
                            float f19 = fIntBitsToFloat - f18;
                            if (z4) {
                                j5 = 4294967295L;
                                jFloatToRawIntBits5 = Float.floatToRawIntBits(0.0f);
                                iFloatToRawIntBits3 = Float.floatToRawIntBits(f18);
                                c = ' ';
                                fArr = fArr3;
                            } else {
                                j5 = 4294967295L;
                                c = ' ';
                                fArr = fArr3;
                                if (z5) {
                                    jFloatToRawIntBits5 = Float.floatToRawIntBits(0.0f);
                                    iFloatToRawIntBits3 = Float.floatToRawIntBits(0.0f);
                                } else {
                                    jFloatToRawIntBits5 = Float.floatToRawIntBits(f18);
                                    iFloatToRawIntBits3 = Float.floatToRawIntBits(0.0f);
                                }
                            }
                            long j7 = (jFloatToRawIntBits5 << c) | (((long) iFloatToRawIntBits3) & j5);
                            if (z4) {
                                jFloatToRawIntBits7 = (((long) Float.floatToRawIntBits(f19)) & j5) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (lj2Var2.d() >> c)))) << c);
                            } else {
                                if (z5) {
                                    float fIntBitsToFloat2 = Float.intBitsToFloat((int) (lj2Var2.d() >> c)) - f18;
                                    float fIntBitsToFloat3 = Float.intBitsToFloat((int) (lj2Var2.d() & j5));
                                    jFloatToRawIntBits6 = Float.floatToRawIntBits(fIntBitsToFloat2);
                                    iFloatToRawIntBits4 = Float.floatToRawIntBits(fIntBitsToFloat3);
                                } else {
                                    float fIntBitsToFloat4 = Float.intBitsToFloat((int) (lj2Var2.d() & j5));
                                    jFloatToRawIntBits6 = Float.floatToRawIntBits(f19);
                                    iFloatToRawIntBits4 = Float.floatToRawIntBits(fIntBitsToFloat4);
                                }
                                jFloatToRawIntBits7 = (jFloatToRawIntBits6 << c) | (((long) iFloatToRawIntBits4) & j5);
                            }
                            f7 = fIntBitsToFloat;
                            vd5Var = vd5Var2;
                            n93Var2 = n93Var3;
                            z3 = z7;
                            hu6.i(lj2Var2, vd5Var, j7, jFloatToRawIntBits7, jA, f16, f17);
                            if (z4) {
                                jFloatToRawIntBits8 = Float.floatToRawIntBits(Float.intBitsToFloat((int) (lj2Var2.d0() >> c)));
                                iFloatToRawIntBits5 = Float.floatToRawIntBits(f7 - fC5);
                            } else {
                                if (z5) {
                                    jFloatToRawIntBits9 = (((long) Float.floatToRawIntBits(fC5)) << c) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (lj2Var2.d0() & j5)))) & j5);
                                } else {
                                    float fIntBitsToFloat5 = Float.intBitsToFloat((int) (lj2Var2.d0() & j5));
                                    jFloatToRawIntBits8 = Float.floatToRawIntBits(f7 - fC5);
                                    iFloatToRawIntBits5 = Float.floatToRawIntBits(fIntBitsToFloat5);
                                }
                                if (n93Var2 != null) {
                                    n93Var2.k(lj2Var2, new p95(jFloatToRawIntBits9));
                                }
                            }
                            jFloatToRawIntBits9 = (((long) iFloatToRawIntBits5) & j5) | (jFloatToRawIntBits8 << c);
                            if (n93Var2 != null) {
                                n93Var2.k(lj2Var2, new p95(jFloatToRawIntBits9));
                            }
                        } else {
                            j5 = 4294967295L;
                            c = ' ';
                            fArr = fArr3;
                            f7 = fIntBitsToFloat;
                            z3 = z7;
                            vd5Var = vd5Var2;
                            n93Var2 = n93Var3;
                        }
                        float f20 = fB - f6;
                        float f21 = !z6 ? fC5 : fC6;
                        float f22 = z6 ? fC5 : fC6;
                        float f23 = z6 ? f20 : f20 - 0.0f;
                        if (z3) {
                            fArr2 = fArr;
                            if (fArr2.length == 0) {
                                f8 = 0.0f;
                            }
                            if (f23 > f8) {
                                if (z4 && z5) {
                                    jFloatToRawIntBits2 = Float.floatToRawIntBits(Float.intBitsToFloat((int) (lj2Var2.d() >> c)) - f20);
                                    iFloatToRawIntBits = Float.floatToRawIntBits(0.0f);
                                } else {
                                    jFloatToRawIntBits2 = Float.floatToRawIntBits(0.0f);
                                    iFloatToRawIntBits = Float.floatToRawIntBits(0.0f);
                                }
                                long j8 = (jFloatToRawIntBits2 << c) | (((long) iFloatToRawIntBits) & j5);
                                if (z4) {
                                    lj2Var = lj2Var2;
                                    jFloatToRawIntBits4 = (((long) Float.floatToRawIntBits(f23)) & j5) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (lj2Var2.d() >> c)))) << c);
                                } else {
                                    lj2Var = lj2Var2;
                                    if (z5) {
                                        float fIntBitsToFloat6 = Float.intBitsToFloat((int) (lj2Var.d() & j5));
                                        jFloatToRawIntBits3 = Float.floatToRawIntBits(f20);
                                        iFloatToRawIntBits2 = Float.floatToRawIntBits(fIntBitsToFloat6);
                                    } else {
                                        float fIntBitsToFloat7 = Float.intBitsToFloat((int) (lj2Var.d() & j5));
                                        jFloatToRawIntBits3 = Float.floatToRawIntBits(f23);
                                        iFloatToRawIntBits2 = Float.floatToRawIntBits(fIntBitsToFloat7);
                                    }
                                    jFloatToRawIntBits4 = (jFloatToRawIntBits3 << c) | (((long) iFloatToRawIntBits2) & j5);
                                }
                                long j9 = jFloatToRawIntBits4;
                                lj2Var2 = lj2Var;
                                hu6.i(lj2Var2, vd5Var, j8, j9, jA2, f21, f22);
                            }
                            f9 = 0.0f + fC5;
                            f10 = f7 - fC5;
                            f11 = fB - f6;
                            float f24 = fB + f6;
                            length = fArr2.length;
                            i7 = 0;
                            i8 = 0;
                            while (i7 < length) {
                                f12 = fArr2[i7];
                                int i9 = i8 + 1;
                                if (n93Var2 == null && i8 == fArr2.length - 1) {
                                    f9 = f9;
                                    f10 = f10;
                                } else {
                                    fE = q58.e(f9, f10, f12);
                                    if (fE >= f11 || fE > f24) {
                                        if (z4) {
                                            jFloatToRawIntBits = (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (lj2Var2.d0() >> c)))) << c) | (((long) Float.floatToRawIntBits(fE)) & j5);
                                        } else {
                                            if (z5) {
                                                jFloatToRawIntBits = (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (lj2Var2.d0() & j5)))) & j5) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (lj2Var2.d() >> c)) - fE)) << c);
                                            } else {
                                                jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fE)) << c) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (lj2Var2.d0() & j5)))) & j5);
                                            }
                                            p95 p95Var = new p95(jFloatToRawIntBits);
                                            if (fE >= 0.0f || fE > f20) {
                                                j6 = j3;
                                            } else {
                                                j6 = j4;
                                            }
                                            o93Var.h(lj2Var2, p95Var, new ef1(j6));
                                        }
                                        p95 p95Var2 = new p95(jFloatToRawIntBits);
                                        if (fE >= 0.0f) {
                                            j6 = j3;
                                        } else {
                                            j6 = j3;
                                        }
                                        o93Var.h(lj2Var2, p95Var2, new ef1(j6));
                                    } else {
                                        f9 = f9;
                                        f10 = f10;
                                    }
                                }
                                i7++;
                                f9 = f9;
                                i8 = i9;
                                f10 = f10;
                            }
                            return mm7.a;
                        }
                        fArr2 = fArr;
                        f8 = f21;
                        if (f23 > f8) {
                            if (z4) {
                                jFloatToRawIntBits2 = Float.floatToRawIntBits(0.0f);
                                iFloatToRawIntBits = Float.floatToRawIntBits(0.0f);
                            } else {
                                jFloatToRawIntBits2 = Float.floatToRawIntBits(Float.intBitsToFloat((int) (lj2Var2.d() >> c)) - f20);
                                iFloatToRawIntBits = Float.floatToRawIntBits(0.0f);
                            }
                            long j10 = (jFloatToRawIntBits2 << c) | (((long) iFloatToRawIntBits) & j5);
                            if (z4) {
                                lj2Var = lj2Var2;
                                jFloatToRawIntBits4 = (((long) Float.floatToRawIntBits(f23)) & j5) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (lj2Var2.d() >> c)))) << c);
                            } else {
                                lj2Var = lj2Var2;
                                if (z5) {
                                    float fIntBitsToFloat8 = Float.intBitsToFloat((int) (lj2Var.d() & j5));
                                    jFloatToRawIntBits3 = Float.floatToRawIntBits(f20);
                                    iFloatToRawIntBits2 = Float.floatToRawIntBits(fIntBitsToFloat8);
                                } else {
                                    float fIntBitsToFloat9 = Float.intBitsToFloat((int) (lj2Var.d() & j5));
                                    jFloatToRawIntBits3 = Float.floatToRawIntBits(f23);
                                    iFloatToRawIntBits2 = Float.floatToRawIntBits(fIntBitsToFloat9);
                                }
                                jFloatToRawIntBits4 = (jFloatToRawIntBits3 << c) | (((long) iFloatToRawIntBits2) & j5);
                            }
                            long j11 = jFloatToRawIntBits4;
                            lj2Var2 = lj2Var;
                            hu6.i(lj2Var2, vd5Var, j10, j11, jA2, f21, f22);
                        }
                        f9 = 0.0f + fC5;
                        f10 = f7 - fC5;
                        f11 = fB - f6;
                        float f25 = fB + f6;
                        length = fArr2.length;
                        i7 = 0;
                        i8 = 0;
                        while (i7 < length) {
                            f12 = fArr2[i7];
                            int i10 = i8 + 1;
                            if (n93Var2 == null) {
                                fE = q58.e(f9, f10, f12);
                                if (fE >= f11) {
                                }
                                if (z4) {
                                    jFloatToRawIntBits = (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (lj2Var2.d0() >> c)))) << c) | (((long) Float.floatToRawIntBits(fE)) & j5);
                                } else {
                                    if (z5) {
                                        jFloatToRawIntBits = (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (lj2Var2.d0() & j5)))) & j5) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (lj2Var2.d() >> c)) - fE)) << c);
                                    } else {
                                        jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fE)) << c) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (lj2Var2.d0() & j5)))) & j5);
                                    }
                                    p95 p95Var3 = new p95(jFloatToRawIntBits);
                                    if (fE >= 0.0f) {
                                        j6 = j3;
                                    } else {
                                        j6 = j3;
                                    }
                                    o93Var.h(lj2Var2, p95Var3, new ef1(j6));
                                }
                                p95 p95Var4 = new p95(jFloatToRawIntBits);
                                if (fE >= 0.0f) {
                                    j6 = j3;
                                } else {
                                    j6 = j3;
                                }
                                o93Var.h(lj2Var2, p95Var4, new ef1(j6));
                            } else {
                                fE = q58.e(f9, f10, f12);
                                if (fE >= f11) {
                                }
                                if (z4) {
                                    jFloatToRawIntBits = (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (lj2Var2.d0() >> c)))) << c) | (((long) Float.floatToRawIntBits(fE)) & j5);
                                } else {
                                    if (z5) {
                                        jFloatToRawIntBits = (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (lj2Var2.d0() & j5)))) & j5) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (lj2Var2.d() >> c)) - fE)) << c);
                                    } else {
                                        jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fE)) << c) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (lj2Var2.d0() & j5)))) & j5);
                                    }
                                    p95 p95Var5 = new p95(jFloatToRawIntBits);
                                    if (fE >= 0.0f) {
                                        j6 = j3;
                                    } else {
                                        j6 = j3;
                                    }
                                    o93Var.h(lj2Var2, p95Var5, new ef1(j6));
                                }
                                p95 p95Var6 = new p95(jFloatToRawIntBits);
                                if (fE >= 0.0f) {
                                    j6 = j3;
                                } else {
                                    j6 = j3;
                                }
                                o93Var.h(lj2Var2, p95Var6, new ef1(j6));
                            }
                            i7++;
                            f9 = f9;
                            i8 = i10;
                            f10 = f10;
                        }
                        return mm7.a;
                    }
                };
                ra3Var2 = ra3Var;
                ra3Var2.k0(z83Var);
                objO2 = z83Var;
            }
            naa.a(lu4VarC2, (z83) objO2, ra3Var2, 0);
        } else {
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new n93() { // from class: gu6
                @Override // defpackage.n93
                public final Object k(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iJ = hv9.j(i | 1);
                    int iJ2 = hv9.j(i2);
                    this.U.e(bv6Var, f, lu4Var, z, xt6Var, n93Var, o93Var, f2, f3, z2, (ra3) obj, iJ, iJ2);
                    return mm7.a;
                }
            };
        }
    }
}
