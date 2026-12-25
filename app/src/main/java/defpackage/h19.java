package defpackage;

import android.graphics.PorterDuff;
import com.pryshedko.mtisland.utils.shizuku.ShadeBlockUserService;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class h19 {
    public static final ij1 a = new ij1(1328085, false, new mj1(23));
    public static final /* synthetic */ int b = 0;

    /* JADX WARN: Code duplicated, block: B:196:0x0464  */
    /* JADX WARN: Code duplicated, block: B:198:0x0469  */
    /* JADX WARN: Code duplicated, block: B:204:0x047d  */
    /* JADX WARN: Code duplicated, block: B:208:0x0494  */
    /* JADX WARN: Code duplicated, block: B:212:0x049e  */
    /* JADX WARN: Code duplicated, block: B:91:0x019e  */
    /* JADX WARN: Code duplicated, block: B:96:0x01aa  */
    public static final void a(lu4 lu4Var, final gp5 gp5Var, final boolean z, final long j, final long j2, final long j3, final float f, final long j4, final long j5, final z83 z83Var, final z83 z83Var2, ra3 ra3Var, final int i) {
        lu4 lu4Var2;
        ra3 ra3Var2;
        float fB;
        float f2;
        int i2;
        boolean z2;
        boolean zE;
        Object objO;
        final z83 z83Var3;
        ra3 ra3Var3;
        boolean z3;
        Object objO2;
        ra3 ra3Var4;
        qz6 qz6Var;
        final z83 z83Var4;
        be1 be1Var;
        final z83 z83Var5;
        be1 be1Var2;
        final z83 z83Var6;
        lo8 lo8Var;
        lo8 lo8Var2;
        int i3;
        Object objO3;
        lu4Var.getClass();
        gp5Var.getClass();
        z83Var.getClass();
        z83Var2.getClass();
        ra3Var.c0(-1556027007);
        int i4 = i | (ra3Var.f(lu4Var) ? 4 : 2) | (ra3Var.d(gp5Var.ordinal()) ? 32 : 16) | (ra3Var.g(z) ? 256 : 128) | (ra3Var.e(j) ? 2048 : 1024) | (ra3Var.e(j2) ? 16384 : 8192) | (ra3Var.e(j3) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND) | (ra3Var.e(j4) ? 8388608 : 4194304) | (ra3Var.e(j5) ? 67108864 : 33554432);
        char c = ra3Var.h(z83Var2) ? (char) 4 : (char) 2;
        if (ra3Var.R(i4 & 1, ((i4 & 306783379) == 306783378 && (c & 3) == 2) ? false : true)) {
            Object objO4 = ra3Var.O();
            lo8 lo8Var3 = wk1.a;
            if (objO4 == lo8Var3) {
                objO4 = a5a.k(null);
                ra3Var.k0(objO4);
            }
            final oy4 oy4Var = (oy4) objO4;
            bv6 bv6Var = (bv6) oy4Var.getValue();
            boolean zD = bv6Var != null ? bv6Var.d() : false;
            long j6 = j5 < 0 ? 0L : j5;
            final long j7 = j6;
            float fD = xu9.d(j4, 0L, j6);
            float f3 = j7;
            if (f3 < 1.0f) {
                f3 = 1.0f;
            }
            qz6 qz6VarB = wj.b(fD, u2a.e(1.0f, zD ? 10000.0f : 1500.0f, null, 4), null, ra3Var, 0, 28);
            final qz6 qz6VarA = wj.a((zD && gp5Var == gp5.V) ? 14.0f : 6.0f, null, null, ra3Var, 0, 14);
            ra3 ra3Var5 = ra3Var;
            switch (gp5Var.ordinal()) {
                case 0:
                case 2:
                case 3:
                    lu4Var2 = lu4Var;
                    float f4 = f3;
                    ra3Var5.a0(-17252160);
                    long jA = ee9.a(zD ? 2.0f : 4.0f, (f * 2.0f) + ((ch2) qz6VarA.getValue()).U);
                    final qz6 qz6VarA2 = wj.a((gp5Var == gp5.Y || zD) ? 3.0f : 6.0f, null, null, ra3Var5, 0, 14);
                    qz6 qz6VarA3 = wj.a(zD ? 8.0f : 12.0f, null, null, ra3Var, 0, 14);
                    int iOrdinal = gp5Var.ordinal();
                    if (iOrdinal != 2) {
                        if (iOrdinal != 3) {
                            fB = fh2.b(jA);
                        } else {
                            f2 = 0.0f;
                        }
                        lu4 lu4VarK = ze9.k(lu4Var2, 8.0f, 0.0f, 2);
                        float fFloatValue = ((Number) qz6VarB.getValue()).floatValue();
                        be1 be1Var3 = new be1(0.0f, f4);
                        i2 = c & 14;
                        if (i2 == 4) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        zE = ra3Var.e(j7) | z2;
                        objO = ra3Var.O();
                        if (!zE || objO == lo8Var3) {
                            final int i5 = 0;
                            z83Var3 = z83Var2;
                            ra3Var3 = ra3Var;
                            z83 z83Var7 = new z83() { // from class: dx4
                                @Override // defpackage.z83
                                public final Object n(Object obj) {
                                    int i6 = i5;
                                    mm7 mm7Var = mm7.a;
                                    z83 z83Var8 = z83Var;
                                    z83 z83Var9 = z83Var3;
                                    float fFloatValue2 = ((Float) obj).floatValue();
                                    switch (i6) {
                                        case 0:
                                            z83Var9.n(Boolean.TRUE);
                                            z83Var8.n(Long.valueOf(xu9.d((long) fFloatValue2, 0L, j7)));
                                            break;
                                        case 1:
                                            z83Var9.n(Boolean.TRUE);
                                            z83Var8.n(Long.valueOf(xu9.d((long) fFloatValue2, 0L, j7)));
                                            break;
                                        case 2:
                                            z83Var9.n(Boolean.TRUE);
                                            z83Var8.n(Long.valueOf(xu9.d((long) fFloatValue2, 0L, j7)));
                                            break;
                                        case 3:
                                            z83Var9.n(Boolean.TRUE);
                                            z83Var8.n(Long.valueOf(xu9.d((long) fFloatValue2, 0L, j7)));
                                            break;
                                        default:
                                            z83Var9.n(Boolean.TRUE);
                                            z83Var8.n(Long.valueOf(xu9.d((long) fFloatValue2, 0L, j7)));
                                            break;
                                    }
                                    return mm7Var;
                                }
                            };
                            ra3Var3.k0(z83Var7);
                            objO = z83Var7;
                        } else {
                            z83Var3 = z83Var2;
                            ra3Var3 = ra3Var;
                        }
                        z83 z83Var8 = (z83) objO;
                        z3 = i2 == 4;
                        objO2 = ra3Var3.O();
                        if (z3 || objO2 == lo8Var3) {
                            objO2 = new wd2(26, z83Var3);
                            ra3Var3.k0(objO2);
                        }
                        final float f5 = f2;
                        ra3 ra3Var6 = ra3Var3;
                        ru6.b(fFloatValue, z83Var8, lu4VarK, false, (x83) objO2, null, null, be1Var3, 0, i29.c(1694608438, new yy2(gp5Var, jA, j, qz6VarA3), ra3Var3), i29.c(-1507385416, new o93() { // from class: fx4
                            @Override // defpackage.o93
                            public final Object h(Object obj, Object obj2, Object obj3) {
                                bv6 bv6Var2 = (bv6) obj;
                                ra3 ra3Var7 = (ra3) obj2;
                                int iIntValue = ((Integer) obj3).intValue();
                                bv6Var2.getClass();
                                if ((iIntValue & 6) == 0) {
                                    iIntValue |= (iIntValue & 8) == 0 ? ra3Var7.f(bv6Var2) : ra3Var7.h(bv6Var2) ? 4 : 2;
                                }
                                if (ra3Var7.R(iIntValue & 1, (iIntValue & 19) != 18)) {
                                    oy4Var.setValue(bv6Var2);
                                    hu6 hu6Var = hu6.a;
                                    lu4 lu4VarE = nt6.e(iu4.b, ((ch2) qz6VarA.getValue()).U);
                                    long j8 = j;
                                    long j9 = j2;
                                    xt6 xt6VarG = hu6.g(j8, j8, j9, j9, ra3Var7, 1008);
                                    float f6 = ((ch2) qz6VarA2.getValue()).U + f5;
                                    Object objO5 = ra3Var7.O();
                                    if (objO5 == wk1.a) {
                                        objO5 = new xj1(29, (byte) 0);
                                        ra3Var7.k0(objO5);
                                    }
                                    hu6Var.d(bv6Var2, 4.0f, lu4VarE, xt6VarG, (n93) objO5, null, f6, ra3Var7, 906169400 | (iIntValue & 14));
                                } else {
                                    ra3Var7.U();
                                }
                                return mm7.a;
                            }
                        }, ra3Var3), ra3Var6, 805306368, 360);
                        ra3Var2 = ra3Var6;
                        ra3Var2.p(false);
                    } else {
                        fB = ((ch2) qz6VarA3.getValue()).U;
                    }
                    f2 = fB / 2.0f;
                    lu4 lu4VarK2 = ze9.k(lu4Var2, 8.0f, 0.0f, 2);
                    float fFloatValue2 = ((Number) qz6VarB.getValue()).floatValue();
                    be1 be1Var4 = new be1(0.0f, f4);
                    i2 = c & 14;
                    if (i2 == 4) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    zE = ra3Var.e(j7) | z2;
                    objO = ra3Var.O();
                    if (zE) {
                        final int i6 = 0;
                        z83Var3 = z83Var2;
                        ra3Var3 = ra3Var;
                        z83 z83Var9 = new z83() { // from class: dx4
                            @Override // defpackage.z83
                            public final Object n(Object obj) {
                                int i7 = i6;
                                mm7 mm7Var = mm7.a;
                                z83 z83Var10 = z83Var;
                                z83 z83Var11 = z83Var3;
                                float fFloatValue3 = ((Float) obj).floatValue();
                                switch (i7) {
                                    case 0:
                                        z83Var11.n(Boolean.TRUE);
                                        z83Var10.n(Long.valueOf(xu9.d((long) fFloatValue3, 0L, j7)));
                                        break;
                                    case 1:
                                        z83Var11.n(Boolean.TRUE);
                                        z83Var10.n(Long.valueOf(xu9.d((long) fFloatValue3, 0L, j7)));
                                        break;
                                    case 2:
                                        z83Var11.n(Boolean.TRUE);
                                        z83Var10.n(Long.valueOf(xu9.d((long) fFloatValue3, 0L, j7)));
                                        break;
                                    case 3:
                                        z83Var11.n(Boolean.TRUE);
                                        z83Var10.n(Long.valueOf(xu9.d((long) fFloatValue3, 0L, j7)));
                                        break;
                                    default:
                                        z83Var11.n(Boolean.TRUE);
                                        z83Var10.n(Long.valueOf(xu9.d((long) fFloatValue3, 0L, j7)));
                                        break;
                                }
                                return mm7Var;
                            }
                        };
                        ra3Var3.k0(z83Var9);
                        objO = z83Var9;
                    } else {
                        final int i7 = 0;
                        z83Var3 = z83Var2;
                        ra3Var3 = ra3Var;
                        z83 z83Var10 = new z83() { // from class: dx4
                            @Override // defpackage.z83
                            public final Object n(Object obj) {
                                int i8 = i7;
                                mm7 mm7Var = mm7.a;
                                z83 z83Var11 = z83Var;
                                z83 z83Var12 = z83Var3;
                                float fFloatValue3 = ((Float) obj).floatValue();
                                switch (i8) {
                                    case 0:
                                        z83Var12.n(Boolean.TRUE);
                                        z83Var11.n(Long.valueOf(xu9.d((long) fFloatValue3, 0L, j7)));
                                        break;
                                    case 1:
                                        z83Var12.n(Boolean.TRUE);
                                        z83Var11.n(Long.valueOf(xu9.d((long) fFloatValue3, 0L, j7)));
                                        break;
                                    case 2:
                                        z83Var12.n(Boolean.TRUE);
                                        z83Var11.n(Long.valueOf(xu9.d((long) fFloatValue3, 0L, j7)));
                                        break;
                                    case 3:
                                        z83Var12.n(Boolean.TRUE);
                                        z83Var11.n(Long.valueOf(xu9.d((long) fFloatValue3, 0L, j7)));
                                        break;
                                    default:
                                        z83Var12.n(Boolean.TRUE);
                                        z83Var11.n(Long.valueOf(xu9.d((long) fFloatValue3, 0L, j7)));
                                        break;
                                }
                                return mm7Var;
                            }
                        };
                        ra3Var3.k0(z83Var10);
                        objO = z83Var10;
                    }
                    z83 z83Var11 = (z83) objO;
                    if (i2 == 4) {
                    }
                    objO2 = ra3Var3.O();
                    if (z3) {
                        objO2 = new wd2(26, z83Var3);
                        ra3Var3.k0(objO2);
                    } else {
                        objO2 = new wd2(26, z83Var3);
                        ra3Var3.k0(objO2);
                    }
                    final float f6 = f2;
                    ra3 ra3Var7 = ra3Var3;
                    ru6.b(fFloatValue2, z83Var11, lu4VarK2, false, (x83) objO2, null, null, be1Var4, 0, i29.c(1694608438, new yy2(gp5Var, jA, j, qz6VarA3), ra3Var3), i29.c(-1507385416, new o93() { // from class: fx4
                        @Override // defpackage.o93
                        public final Object h(Object obj, Object obj2, Object obj3) {
                            bv6 bv6Var2 = (bv6) obj;
                            ra3 ra3Var8 = (ra3) obj2;
                            int iIntValue = ((Integer) obj3).intValue();
                            bv6Var2.getClass();
                            if ((iIntValue & 6) == 0) {
                                iIntValue |= (iIntValue & 8) == 0 ? ra3Var8.f(bv6Var2) : ra3Var8.h(bv6Var2) ? 4 : 2;
                            }
                            if (ra3Var8.R(iIntValue & 1, (iIntValue & 19) != 18)) {
                                oy4Var.setValue(bv6Var2);
                                hu6 hu6Var = hu6.a;
                                lu4 lu4VarE = nt6.e(iu4.b, ((ch2) qz6VarA.getValue()).U);
                                long j8 = j;
                                long j9 = j2;
                                xt6 xt6VarG = hu6.g(j8, j8, j9, j9, ra3Var8, 1008);
                                float f7 = ((ch2) qz6VarA2.getValue()).U + f6;
                                Object objO5 = ra3Var8.O();
                                if (objO5 == wk1.a) {
                                    objO5 = new xj1(29, (byte) 0);
                                    ra3Var8.k0(objO5);
                                }
                                hu6Var.d(bv6Var2, 4.0f, lu4VarE, xt6VarG, (n93) objO5, null, f7, ra3Var8, 906169400 | (iIntValue & 14));
                            } else {
                                ra3Var8.U();
                            }
                            return mm7.a;
                        }
                    }, ra3Var3), ra3Var7, 805306368, 360);
                    ra3Var2 = ra3Var7;
                    ra3Var2.p(false);
                    break;
                case 1:
                    lu4Var2 = lu4Var;
                    ra3Var5.a0(-12059102);
                    float f7 = f3;
                    qz6 qz6VarA4 = wj.a((!z || zD) ? 0.0f : 8.0f, null, null, ra3Var5, 0, 14);
                    qz6 qz6VarA5 = wj.a(zD ? 14.0f : 10.0f, null, null, ra3Var, 0, 14);
                    lu4 lu4VarK3 = ze9.k(lu4Var2, 8.0f, 0.0f, 2);
                    float fFloatValue3 = ((Number) qz6VarB.getValue()).floatValue();
                    be1 be1Var5 = new be1(0.0f, f7);
                    int i8 = c & 14;
                    boolean zE2 = ra3Var.e(j7) | (i8 == 4);
                    Object objO5 = ra3Var.O();
                    if (zE2 || objO5 == lo8Var3) {
                        final int i9 = 3;
                        ra3Var4 = ra3Var;
                        qz6Var = qz6VarA5;
                        z83Var4 = z83Var2;
                        z83 z83Var12 = new z83() { // from class: dx4
                            @Override // defpackage.z83
                            public final Object n(Object obj) {
                                int i10 = i9;
                                mm7 mm7Var = mm7.a;
                                z83 z83Var13 = z83Var;
                                z83 z83Var14 = z83Var4;
                                float fFloatValue4 = ((Float) obj).floatValue();
                                switch (i10) {
                                    case 0:
                                        z83Var14.n(Boolean.TRUE);
                                        z83Var13.n(Long.valueOf(xu9.d((long) fFloatValue4, 0L, j7)));
                                        break;
                                    case 1:
                                        z83Var14.n(Boolean.TRUE);
                                        z83Var13.n(Long.valueOf(xu9.d((long) fFloatValue4, 0L, j7)));
                                        break;
                                    case 2:
                                        z83Var14.n(Boolean.TRUE);
                                        z83Var13.n(Long.valueOf(xu9.d((long) fFloatValue4, 0L, j7)));
                                        break;
                                    case 3:
                                        z83Var14.n(Boolean.TRUE);
                                        z83Var13.n(Long.valueOf(xu9.d((long) fFloatValue4, 0L, j7)));
                                        break;
                                    default:
                                        z83Var14.n(Boolean.TRUE);
                                        z83Var13.n(Long.valueOf(xu9.d((long) fFloatValue4, 0L, j7)));
                                        break;
                                }
                                return mm7Var;
                            }
                        };
                        ra3Var4.k0(z83Var12);
                        objO5 = z83Var12;
                    } else {
                        qz6Var = qz6VarA5;
                        ra3Var4 = ra3Var;
                        z83Var4 = z83Var2;
                    }
                    z83 z83Var13 = (z83) objO5;
                    z3 = i8 == 4;
                    Object objO6 = ra3Var4.O();
                    if (z3 || objO6 == lo8Var3) {
                        objO6 = new wd2(25, z83Var4);
                        ra3Var4.k0(objO6);
                    }
                    ra3 ra3Var8 = ra3Var4;
                    xw7.b(fFloatValue3, z83Var13, lu4VarK3, false, be1Var5, (x83) objO6, null, null, 0.0f, 0.0f, null, 0.0f, 0.0f, null, i29.c(1767289584, new xm5(2, j, qz6Var), ra3Var4), i29.c(-1055399119, new te3(oy4Var, j, j2, qz6Var, qz6VarA4, 1), ra3Var4), ra3Var8, 0);
                    ra3Var2 = ra3Var8;
                    ra3Var2.p(false);
                    break;
                case 4:
                case 5:
                    ra3Var5.a0(-13875299);
                    float fFloatValue4 = ((Number) qz6VarB.getValue()).floatValue();
                    be1 be1Var6 = new be1(0.0f, f3);
                    int i10 = c & 14;
                    boolean zE3 = (i10 == 4) | ra3Var5.e(j7);
                    Object objO7 = ra3Var5.O();
                    if (zE3 || objO7 == lo8Var3) {
                        final int i11 = 4;
                        be1Var = be1Var6;
                        z83Var5 = z83Var2;
                        z83 z83Var14 = new z83() { // from class: dx4
                            @Override // defpackage.z83
                            public final Object n(Object obj) {
                                int i12 = i11;
                                mm7 mm7Var = mm7.a;
                                z83 z83Var15 = z83Var;
                                z83 z83Var16 = z83Var5;
                                float fFloatValue5 = ((Float) obj).floatValue();
                                switch (i12) {
                                    case 0:
                                        z83Var16.n(Boolean.TRUE);
                                        z83Var15.n(Long.valueOf(xu9.d((long) fFloatValue5, 0L, j7)));
                                        break;
                                    case 1:
                                        z83Var16.n(Boolean.TRUE);
                                        z83Var15.n(Long.valueOf(xu9.d((long) fFloatValue5, 0L, j7)));
                                        break;
                                    case 2:
                                        z83Var16.n(Boolean.TRUE);
                                        z83Var15.n(Long.valueOf(xu9.d((long) fFloatValue5, 0L, j7)));
                                        break;
                                    case 3:
                                        z83Var16.n(Boolean.TRUE);
                                        z83Var15.n(Long.valueOf(xu9.d((long) fFloatValue5, 0L, j7)));
                                        break;
                                    default:
                                        z83Var16.n(Boolean.TRUE);
                                        z83Var15.n(Long.valueOf(xu9.d((long) fFloatValue5, 0L, j7)));
                                        break;
                                }
                                return mm7Var;
                            }
                        };
                        ra3Var5.k0(z83Var14);
                        objO7 = z83Var14;
                    } else {
                        z83Var5 = z83Var2;
                        be1Var = be1Var6;
                    }
                    z83 z83Var15 = (z83) objO7;
                    boolean z4 = i10 == 4;
                    Object objO8 = ra3Var5.O();
                    if (z4 || objO8 == lo8Var3) {
                        objO8 = new wd2(22, z83Var5);
                        ra3Var5.k0(objO8);
                    }
                    int i12 = i4 >> 3;
                    dv.a(lu4Var, z, j, j2, j3, fFloatValue4, be1Var, z83Var15, (x83) objO8, gp5Var == gp5.a0, ra3Var5, (i4 & 14) | (i12 & 112) | (i12 & 896) | (i12 & 7168) | (i12 & 57344));
                    ra3Var2 = ra3Var5;
                    lu4Var2 = lu4Var;
                    ra3Var2.p(false);
                    break;
                case 6:
                    ra3Var5.a0(-13206412);
                    float fFloatValue5 = ((Number) qz6VarB.getValue()).floatValue();
                    be1 be1Var7 = new be1(0.0f, f3);
                    int i13 = c & 14;
                    boolean zE4 = (i13 == 4) | ra3Var5.e(j7);
                    Object objO9 = ra3Var5.O();
                    if (zE4 || objO9 == lo8Var3) {
                        final int i14 = 1;
                        be1Var2 = be1Var7;
                        z83Var6 = z83Var2;
                        z83 z83Var16 = new z83() { // from class: dx4
                            @Override // defpackage.z83
                            public final Object n(Object obj) {
                                int i15 = i14;
                                mm7 mm7Var = mm7.a;
                                z83 z83Var17 = z83Var;
                                z83 z83Var18 = z83Var6;
                                float fFloatValue6 = ((Float) obj).floatValue();
                                switch (i15) {
                                    case 0:
                                        z83Var18.n(Boolean.TRUE);
                                        z83Var17.n(Long.valueOf(xu9.d((long) fFloatValue6, 0L, j7)));
                                        break;
                                    case 1:
                                        z83Var18.n(Boolean.TRUE);
                                        z83Var17.n(Long.valueOf(xu9.d((long) fFloatValue6, 0L, j7)));
                                        break;
                                    case 2:
                                        z83Var18.n(Boolean.TRUE);
                                        z83Var17.n(Long.valueOf(xu9.d((long) fFloatValue6, 0L, j7)));
                                        break;
                                    case 3:
                                        z83Var18.n(Boolean.TRUE);
                                        z83Var17.n(Long.valueOf(xu9.d((long) fFloatValue6, 0L, j7)));
                                        break;
                                    default:
                                        z83Var18.n(Boolean.TRUE);
                                        z83Var17.n(Long.valueOf(xu9.d((long) fFloatValue6, 0L, j7)));
                                        break;
                                }
                                return mm7Var;
                            }
                        };
                        ra3Var5.k0(z83Var16);
                        objO9 = z83Var16;
                    } else {
                        z83Var6 = z83Var2;
                        be1Var2 = be1Var7;
                    }
                    z83 z83Var17 = (z83) objO9;
                    z3 = i13 == 4;
                    Object objO10 = ra3Var5.O();
                    if (z3 || objO10 == lo8Var3) {
                        objO10 = new wd2(23, z83Var6);
                        ra3Var5.k0(objO10);
                    }
                    int i15 = i4 >> 6;
                    ud9.a(lu4Var, j, j2, fFloatValue5, be1Var2, z83Var17, (x83) objO10, ra3Var5, (i4 & 14) | (i15 & 112) | (i15 & 896));
                    ra3Var5 = ra3Var5;
                    ra3Var5.p(false);
                    lu4Var2 = lu4Var;
                    ra3Var2 = ra3Var5;
                    break;
                case 7:
                    ra3Var5.a0(-12681427);
                    float fFloatValue6 = ((Number) qz6VarB.getValue()).floatValue();
                    be1 be1Var8 = new be1(0.0f, f3);
                    int i16 = c & 14;
                    boolean zE5 = (i16 == 4) | ra3Var5.e(j7);
                    Object objO11 = ra3Var5.O();
                    if (!zE5) {
                        lo8Var = lo8Var3;
                        if (objO11 != lo8Var) {
                            i3 = i16;
                            lo8Var2 = lo8Var;
                        }
                        z83 z83Var18 = (z83) objO11;
                        z3 = i3 == 4;
                        objO3 = ra3Var5.O();
                        if (z3 || objO3 == lo8Var2) {
                            objO3 = new wd2(24, z83Var2);
                            ra3Var5.k0(objO3);
                        }
                        int i17 = i4 >> 3;
                        we3.a(lu4Var, z, j, j2, fFloatValue6, be1Var8, z83Var18, (x83) objO3, ra3Var5, (i4 & 14) | (i17 & 112) | (i17 & 896) | (i17 & 7168));
                        ra3Var5.p(false);
                        lu4Var2 = lu4Var;
                        ra3Var2 = ra3Var5;
                    } else {
                        lo8Var = lo8Var3;
                    }
                    final int i18 = 2;
                    lo8Var2 = lo8Var;
                    i3 = i16;
                    z83 z83Var19 = new z83() { // from class: dx4
                        @Override // defpackage.z83
                        public final Object n(Object obj) {
                            int i19 = i18;
                            mm7 mm7Var = mm7.a;
                            z83 z83Var110 = z83Var;
                            z83 z83Var111 = z83Var2;
                            float fFloatValue7 = ((Float) obj).floatValue();
                            switch (i19) {
                                case 0:
                                    z83Var111.n(Boolean.TRUE);
                                    z83Var110.n(Long.valueOf(xu9.d((long) fFloatValue7, 0L, j7)));
                                    break;
                                case 1:
                                    z83Var111.n(Boolean.TRUE);
                                    z83Var110.n(Long.valueOf(xu9.d((long) fFloatValue7, 0L, j7)));
                                    break;
                                case 2:
                                    z83Var111.n(Boolean.TRUE);
                                    z83Var110.n(Long.valueOf(xu9.d((long) fFloatValue7, 0L, j7)));
                                    break;
                                case 3:
                                    z83Var111.n(Boolean.TRUE);
                                    z83Var110.n(Long.valueOf(xu9.d((long) fFloatValue7, 0L, j7)));
                                    break;
                                default:
                                    z83Var111.n(Boolean.TRUE);
                                    z83Var110.n(Long.valueOf(xu9.d((long) fFloatValue7, 0L, j7)));
                                    break;
                            }
                            return mm7Var;
                        }
                    };
                    ra3Var5.k0(z83Var19);
                    objO11 = z83Var19;
                    z83 z83Var110 = (z83) objO11;
                    if (i3 == 4) {
                    }
                    objO3 = ra3Var5.O();
                    if (z3) {
                        objO3 = new wd2(24, z83Var2);
                        ra3Var5.k0(objO3);
                    } else {
                        objO3 = new wd2(24, z83Var2);
                        ra3Var5.k0(objO3);
                    }
                    int i19 = i4 >> 3;
                    we3.a(lu4Var, z, j, j2, fFloatValue6, be1Var8, z83Var110, (x83) objO3, ra3Var5, (i4 & 14) | (i19 & 112) | (i19 & 896) | (i19 & 7168));
                    ra3Var5.p(false);
                    lu4Var2 = lu4Var;
                    ra3Var2 = ra3Var5;
                    break;
                default:
                    throw j33.c(-693292283, ra3Var5, false);
            }
        } else {
            lu4Var2 = lu4Var;
            ra3Var2 = ra3Var;
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            final lu4 lu4Var3 = lu4Var2;
            m16VarT.d = new n93(gp5Var, z, j, j2, j3, f, j4, j5, z83Var, z83Var2, i) { // from class: ex4
                public final /* synthetic */ gp5 V;
                public final /* synthetic */ boolean W;
                public final /* synthetic */ long X;
                public final /* synthetic */ long Y;
                public final /* synthetic */ long Z;
                public final /* synthetic */ float a0;
                public final /* synthetic */ long b0;
                public final /* synthetic */ long c0;
                public final /* synthetic */ z83 d0;
                public final /* synthetic */ z83 e0;

                @Override // defpackage.n93
                public final Object k(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iJ = hv9.j(806879233);
                    h19.a(this.U, this.V, this.W, this.X, this.Y, this.Z, this.a0, this.b0, this.c0, this.d0, this.e0, (ra3) obj, iJ);
                    return mm7.a;
                }
            };
        }
    }

    public static PorterDuff.Mode b(int i) {
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        if (i == 3) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (i != 5) {
            if (i == 9) {
                return PorterDuff.Mode.SRC_ATOP;
            }
            switch (i) {
                case 14:
                    return PorterDuff.Mode.MULTIPLY;
                case 15:
                    return PorterDuff.Mode.SCREEN;
                case 16:
                    return PorterDuff.Mode.ADD;
            }
        }
        return mode;
    }
}
