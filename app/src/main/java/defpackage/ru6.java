package defpackage;

import com.pryshedko.mtisland.utils.shizuku.ShadeBlockUserService;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ru6 {
    public static final at7 a = new at7(mu6.b0);

    /* JADX WARN: Code duplicated, block: B:46:0x007b  */
    /* JADX WARN: Code duplicated, block: B:49:0x008c  */
    /* JADX WARN: Code duplicated, block: B:50:0x008e  */
    /* JADX WARN: Code duplicated, block: B:53:0x0097  */
    /* JADX WARN: Code duplicated, block: B:59:0x00b4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:61:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:64:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:67:0x011f  */
    /* JADX WARN: Code duplicated, block: B:70:0x012f  */
    /* JADX WARN: Code duplicated, block: B:72:? A[RETURN, SYNTHETIC] */
    public static final void a(final float f, final z83 z83Var, final lu4 lu4Var, boolean z, final be1 be1Var, int i, xt6 xt6Var, nx4 nx4Var, ra3 ra3Var, final int i2, final int i3) {
        int i4;
        z83 z83Var2;
        lu4 lu4Var2;
        int i5;
        int i6;
        int i7;
        boolean z2;
        final xt6 xt6Var2;
        final nx4 nx4Var2;
        final int i8;
        final boolean z3;
        m16 m16VarT;
        int i9;
        int i10;
        Object objO;
        xt6 xt6Var3;
        nx4 nx4Var3;
        boolean z4;
        ra3Var.c0(-202044027);
        if ((i2 & 6) == 0) {
            i4 = (ra3Var.c(f) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            z83Var2 = z83Var;
            i4 |= ra3Var.h(z83Var2) ? 32 : 16;
        } else {
            z83Var2 = z83Var;
        }
        if ((i2 & 384) == 0) {
            lu4Var2 = lu4Var;
            i4 |= ra3Var.f(lu4Var2) ? 256 : 128;
        } else {
            lu4Var2 = lu4Var;
        }
        int i11 = i4 | 3072;
        if ((i2 & 24576) == 0) {
            i11 |= ra3Var.f(be1Var) ? 16384 : 8192;
        }
        int i12 = i3 & 32;
        if (i12 == 0) {
            if ((196608 & i2) == 0) {
                i5 = i;
                i11 |= ra3Var.d(i5) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND;
            }
            i6 = 1572864 | i11;
            if ((12582912 & i2) == 0) {
                i6 = 5767168 | i11;
            }
            i7 = 100663296 | i6;
            if ((38347923 & i7) != 38347922) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (ra3Var.R(i7 & 1, z2)) {
                ra3Var.W();
                if ((i2 & 1) != 0 || ra3Var.A()) {
                    i9 = i12 == 0 ? i5 : 0;
                    hu6 hu6Var = hu6.a;
                    xt6 xt6VarF = hu6.f(ra3Var);
                    i10 = i7 & (-29360129);
                    objO = ra3Var.O();
                    if (objO == wk1.a) {
                        objO = hi0.e(ra3Var);
                    }
                    xt6Var3 = xt6VarF;
                    nx4Var3 = (nx4) objO;
                    z4 = true;
                } else {
                    ra3Var.U();
                    i10 = i7 & (-29360129);
                    z4 = z;
                    xt6Var3 = xt6Var;
                    nx4Var3 = nx4Var;
                    i9 = i5;
                }
                ra3Var.q();
                int i13 = (i10 & 14) | 805306368 | (i10 & 112) | (i10 & 896) | (i10 & 7168);
                int i14 = i10 >> 6;
                int i15 = i10 << 9;
                b(f, z83Var2, lu4Var2, z4, null, xt6Var3, nx4Var3, be1Var, i9, i29.c(-1843234110, new kr0(nx4Var3, xt6Var3, z4, 5), ra3Var), i29.c(845575748, new a6(z4, xt6Var3, 6), ra3Var), ra3Var, i13 | (57344 & i14) | (i14 & 3670016) | (29360128 & i15) | (i15 & 234881024), 0);
                int i16 = i9;
                nx4Var2 = nx4Var3;
                i8 = i16;
                z3 = z4;
                xt6Var2 = xt6Var3;
            } else {
                ra3Var.U();
                xt6Var2 = xt6Var;
                nx4Var2 = nx4Var;
                i8 = i5;
                z3 = z;
            }
            m16VarT = ra3Var.t();
            if (m16VarT != null) {
                m16VarT.d = new n93() { // from class: lu6
                    @Override // defpackage.n93
                    public final Object k(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        ru6.a(f, z83Var, lu4Var, z3, be1Var, i8, xt6Var2, nx4Var2, (ra3) obj, hv9.j(i2 | 1), i3);
                        return mm7.a;
                    }
                };
            }
        }
        i11 |= 196608;
        i5 = i;
        i6 = 1572864 | i11;
        if ((12582912 & i2) == 0) {
            i6 = 5767168 | i11;
        }
        i7 = 100663296 | i6;
        if ((38347923 & i7) != 38347922) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (ra3Var.R(i7 & 1, z2)) {
            ra3Var.W();
            if ((i2 & 1) != 0) {
                if (i12 == 0) {
                }
                hu6 hu6Var2 = hu6.a;
                xt6 xt6VarF2 = hu6.f(ra3Var);
                i10 = i7 & (-29360129);
                objO = ra3Var.O();
                if (objO == wk1.a) {
                    objO = hi0.e(ra3Var);
                }
                xt6Var3 = xt6VarF2;
                nx4Var3 = (nx4) objO;
                z4 = true;
            } else {
                if (i12 == 0) {
                }
                hu6 hu6Var3 = hu6.a;
                xt6 xt6VarF3 = hu6.f(ra3Var);
                i10 = i7 & (-29360129);
                objO = ra3Var.O();
                if (objO == wk1.a) {
                    objO = hi0.e(ra3Var);
                }
                xt6Var3 = xt6VarF3;
                nx4Var3 = (nx4) objO;
                z4 = true;
            }
            ra3Var.q();
            int i17 = (i10 & 14) | 805306368 | (i10 & 112) | (i10 & 896) | (i10 & 7168);
            int i18 = i10 >> 6;
            int i19 = i10 << 9;
            b(f, z83Var2, lu4Var2, z4, null, xt6Var3, nx4Var3, be1Var, i9, i29.c(-1843234110, new kr0(nx4Var3, xt6Var3, z4, 5), ra3Var), i29.c(845575748, new a6(z4, xt6Var3, 6), ra3Var), ra3Var, i17 | (57344 & i18) | (i18 & 3670016) | (29360128 & i19) | (i19 & 234881024), 0);
            int i110 = i9;
            nx4Var2 = nx4Var3;
            i8 = i110;
            z3 = z4;
            xt6Var2 = xt6Var3;
        } else {
            ra3Var.U();
            xt6Var2 = xt6Var;
            nx4Var2 = nx4Var;
            i8 = i5;
            z3 = z;
        }
        m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new n93() { // from class: lu6
                @Override // defpackage.n93
                public final Object k(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    ru6.a(f, z83Var, lu4Var, z3, be1Var, i8, xt6Var2, nx4Var2, (ra3) obj, hv9.j(i2 | 1), i3);
                    return mm7.a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:104:0x0130 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:105:0x0132  */
    /* JADX WARN: Code duplicated, block: B:108:0x0138  */
    /* JADX WARN: Code duplicated, block: B:109:0x0141  */
    /* JADX WARN: Code duplicated, block: B:111:0x0144  */
    /* JADX WARN: Code duplicated, block: B:113:0x014a  */
    /* JADX WARN: Code duplicated, block: B:115:0x0151  */
    /* JADX WARN: Code duplicated, block: B:117:0x0154  */
    /* JADX WARN: Code duplicated, block: B:121:0x0165  */
    /* JADX WARN: Code duplicated, block: B:122:0x0168  */
    /* JADX WARN: Code duplicated, block: B:125:0x0173  */
    /* JADX WARN: Code duplicated, block: B:127:0x0179  */
    /* JADX WARN: Code duplicated, block: B:132:0x0187 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:133:0x0189  */
    /* JADX WARN: Code duplicated, block: B:135:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:138:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:140:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x0065  */
    /* JADX WARN: Code duplicated, block: B:39:0x006b  */
    /* JADX WARN: Code duplicated, block: B:40:0x006e  */
    /* JADX WARN: Code duplicated, block: B:44:0x0076  */
    /* JADX WARN: Code duplicated, block: B:46:0x007a  */
    /* JADX WARN: Code duplicated, block: B:48:0x0082  */
    /* JADX WARN: Code duplicated, block: B:49:0x0085  */
    /* JADX WARN: Code duplicated, block: B:52:0x008b  */
    /* JADX WARN: Code duplicated, block: B:55:0x0093  */
    /* JADX WARN: Code duplicated, block: B:57:0x0097  */
    /* JADX WARN: Code duplicated, block: B:59:0x009b  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:66:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:68:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:69:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:73:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:74:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:76:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:78:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:79:0x00da  */
    /* JADX WARN: Code duplicated, block: B:83:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:85:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:86:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:90:0x0101  */
    /* JADX WARN: Code duplicated, block: B:91:0x0104  */
    /* JADX WARN: Code duplicated, block: B:94:0x010e  */
    /* JADX WARN: Code duplicated, block: B:96:0x011a  */
    public static final void b(float f, z83 z83Var, lu4 lu4Var, boolean z, x83 x83Var, xt6 xt6Var, nx4 nx4Var, be1 be1Var, int i, ij1 ij1Var, ij1 ij1Var2, ra3 ra3Var, int i2, int i3) {
        int i4;
        boolean z2;
        xt6 xt6Var2;
        int i5;
        nx4 nx4Var2;
        int i6;
        int i7;
        int i8;
        int i9;
        boolean z3;
        boolean z4;
        xt6 xt6Var3;
        int i10;
        nx4 nx4Var3;
        m16 m16VarT;
        int i11;
        lo8 lo8Var;
        xt6 xt6VarF;
        nx4 nx4Var4;
        int i12;
        int i13;
        nx4 nx4Var5;
        Object objO;
        boolean z5;
        boolean z6;
        Object objO2;
        int i14;
        int i15;
        int i16;
        int i17;
        ra3Var.c0(-149497527);
        if ((i2 & 6) == 0) {
            i4 = (ra3Var.c(f) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= ra3Var.h(z83Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= ra3Var.f(lu4Var) ? 256 : 128;
        }
        int i18 = i3 & 8;
        if (i18 == 0) {
            if ((i2 & 3072) == 0) {
                z2 = z;
                i4 |= ra3Var.g(z2) ? 2048 : 1024;
            }
            if ((i2 & 24576) == 0) {
                if (ra3Var.h(x83Var)) {
                    i17 = 16384;
                } else {
                    i17 = 8192;
                }
                i4 |= i17;
            }
            if ((196608 & i2) == 0) {
                if ((i3 & 32) == 0) {
                    xt6Var2 = xt6Var;
                    if (ra3Var.f(xt6Var2)) {
                        i16 = 131072;
                    }
                    i4 |= i16;
                } else {
                    xt6Var2 = xt6Var;
                }
                i16 = ShadeBlockUserService.DISABLE_EXPAND;
                i4 |= i16;
            } else {
                xt6Var2 = xt6Var;
            }
            i5 = i3 & 64;
            if (i5 != 0) {
                if ((i2 & 1572864) == 0) {
                    nx4Var2 = nx4Var;
                    if (ra3Var.f(nx4Var2)) {
                        i6 = 1048576;
                    } else {
                        i6 = 524288;
                    }
                    i4 |= i6;
                }
                if ((i2 & 12582912) == 0) {
                    if (ra3Var.f(be1Var)) {
                        i15 = 8388608;
                    } else {
                        i15 = 4194304;
                    }
                    i4 |= i15;
                }
                i7 = i3 & 256;
                if (i7 != 0) {
                    i4 |= 100663296;
                    i8 = i;
                } else {
                    i8 = i;
                    if ((i2 & 100663296) == 0) {
                        if (ra3Var.d(i8)) {
                            i9 = 67108864;
                        } else {
                            i9 = 33554432;
                        }
                        i4 |= i9;
                    }
                }
                if ((i2 & 805306368) == 0) {
                    if (ra3Var.h(ij1Var)) {
                        i14 = 536870912;
                    } else {
                        i14 = 268435456;
                    }
                    i4 |= i14;
                }
                if ((i4 & 306783379) == 306783378) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                if (ra3Var.R(i4 & 1, z3)) {
                    ra3Var.W();
                    i11 = i2 & 1;
                    lo8Var = wk1.a;
                    if (i11 != 0 || ra3Var.A()) {
                        if (i18 != 0) {
                            z2 = true;
                        }
                        if ((i3 & 32) != 0) {
                            hu6 hu6Var = hu6.a;
                            xt6VarF = hu6.f(ra3Var);
                            i4 &= -458753;
                        } else {
                            xt6VarF = xt6Var2;
                        }
                        if (i5 != 0) {
                            objO = ra3Var.O();
                            if (objO == lo8Var) {
                                objO = hi0.e(ra3Var);
                            }
                            nx4Var4 = (nx4) objO;
                        } else {
                            nx4Var4 = nx4Var2;
                        }
                        if (i7 != 0) {
                            i8 = 0;
                        }
                        nx4 nx4Var6 = nx4Var4;
                        i12 = i4;
                        i13 = i8;
                        nx4Var5 = nx4Var6;
                    } else {
                        ra3Var.U();
                        if ((i3 & 32) != 0) {
                            i4 &= -458753;
                        }
                        i12 = i4;
                        xt6VarF = xt6Var2;
                        i13 = i8;
                        nx4Var5 = nx4Var2;
                    }
                    boolean z7 = z2;
                    ra3Var.q();
                    if ((234881024 & i12) == 67108864) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    z6 = z5 | ((((29360128 & i12) ^ 12582912) <= 8388608 && ra3Var.f(be1Var)) || (i12 & 12582912) == 8388608);
                    objO2 = ra3Var.O();
                    if (z6 || objO2 == lo8Var) {
                        objO2 = new bv6(f, i13, x83Var, be1Var);
                        ra3Var.k0(objO2);
                    }
                    bv6 bv6Var = (bv6) objO2;
                    bv6Var.V = x83Var;
                    bv6Var.Z = z83Var;
                    bv6Var.g(f);
                    c(bv6Var, lu4Var, z7, null, nx4Var5, ij1Var, ij1Var2, ra3Var, ((i12 >> 3) & 1008) | (57344 & (i12 >> 6)) | ((i12 >> 12) & 458752) | 1572864);
                    i10 = i13;
                    z4 = z7;
                    nx4Var3 = nx4Var5;
                    xt6Var3 = xt6VarF;
                } else {
                    ra3Var.U();
                    z4 = z2;
                    xt6Var3 = xt6Var2;
                    i10 = i8;
                    nx4Var3 = nx4Var2;
                }
                m16VarT = ra3Var.t();
                if (m16VarT != null) {
                    m16VarT.d = new cf5(f, z83Var, lu4Var, z4, x83Var, xt6Var3, nx4Var3, be1Var, i10, ij1Var, ij1Var2, i2, i3);
                }
            }
            i4 |= 1572864;
            nx4Var2 = nx4Var;
            if ((i2 & 12582912) == 0) {
                if (ra3Var.f(be1Var)) {
                    i15 = 8388608;
                } else {
                    i15 = 4194304;
                }
                i4 |= i15;
            }
            i7 = i3 & 256;
            if (i7 != 0) {
                i4 |= 100663296;
                i8 = i;
            } else {
                i8 = i;
                if ((i2 & 100663296) == 0) {
                    if (ra3Var.d(i8)) {
                        i9 = 67108864;
                    } else {
                        i9 = 33554432;
                    }
                    i4 |= i9;
                }
            }
            if ((i2 & 805306368) == 0) {
                if (ra3Var.h(ij1Var)) {
                    i14 = 536870912;
                } else {
                    i14 = 268435456;
                }
                i4 |= i14;
            }
            if ((i4 & 306783379) == 306783378) {
                z3 = false;
            } else {
                z3 = true;
            }
            if (ra3Var.R(i4 & 1, z3)) {
                ra3Var.W();
                i11 = i2 & 1;
                lo8Var = wk1.a;
                if (i11 != 0) {
                    if (i18 != 0) {
                        z2 = true;
                    }
                    if ((i3 & 32) != 0) {
                        hu6 hu6Var2 = hu6.a;
                        xt6VarF = hu6.f(ra3Var);
                        i4 &= -458753;
                    } else {
                        xt6VarF = xt6Var2;
                    }
                    if (i5 != 0) {
                        objO = ra3Var.O();
                        if (objO == lo8Var) {
                            objO = hi0.e(ra3Var);
                        }
                        nx4Var4 = (nx4) objO;
                    } else {
                        nx4Var4 = nx4Var2;
                    }
                    if (i7 != 0) {
                        i8 = 0;
                    }
                    nx4 nx4Var7 = nx4Var4;
                    i12 = i4;
                    i13 = i8;
                    nx4Var5 = nx4Var7;
                } else {
                    if (i18 != 0) {
                        z2 = true;
                    }
                    if ((i3 & 32) != 0) {
                        hu6 hu6Var3 = hu6.a;
                        xt6VarF = hu6.f(ra3Var);
                        i4 &= -458753;
                    } else {
                        xt6VarF = xt6Var2;
                    }
                    if (i5 != 0) {
                        objO = ra3Var.O();
                        if (objO == lo8Var) {
                            objO = hi0.e(ra3Var);
                        }
                        nx4Var4 = (nx4) objO;
                    } else {
                        nx4Var4 = nx4Var2;
                    }
                    if (i7 != 0) {
                        i8 = 0;
                    }
                    nx4 nx4Var8 = nx4Var4;
                    i12 = i4;
                    i13 = i8;
                    nx4Var5 = nx4Var8;
                }
                boolean z8 = z2;
                ra3Var.q();
                if ((234881024 & i12) == 67108864) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                z6 = z5 | ((((29360128 & i12) ^ 12582912) <= 8388608 && ra3Var.f(be1Var)) || (i12 & 12582912) == 8388608);
                objO2 = ra3Var.O();
                if (z6) {
                    objO2 = new bv6(f, i13, x83Var, be1Var);
                    ra3Var.k0(objO2);
                } else {
                    objO2 = new bv6(f, i13, x83Var, be1Var);
                    ra3Var.k0(objO2);
                }
                bv6 bv6Var2 = (bv6) objO2;
                bv6Var2.V = x83Var;
                bv6Var2.Z = z83Var;
                bv6Var2.g(f);
                c(bv6Var2, lu4Var, z8, null, nx4Var5, ij1Var, ij1Var2, ra3Var, ((i12 >> 3) & 1008) | (57344 & (i12 >> 6)) | ((i12 >> 12) & 458752) | 1572864);
                i10 = i13;
                z4 = z8;
                nx4Var3 = nx4Var5;
                xt6Var3 = xt6VarF;
            } else {
                ra3Var.U();
                z4 = z2;
                xt6Var3 = xt6Var2;
                i10 = i8;
                nx4Var3 = nx4Var2;
            }
            m16VarT = ra3Var.t();
            if (m16VarT != null) {
                m16VarT.d = new cf5(f, z83Var, lu4Var, z4, x83Var, xt6Var3, nx4Var3, be1Var, i10, ij1Var, ij1Var2, i2, i3);
            }
        }
        i4 |= 3072;
        z2 = z;
        if ((i2 & 24576) == 0) {
            if (ra3Var.h(x83Var)) {
                i17 = 16384;
            } else {
                i17 = 8192;
            }
            i4 |= i17;
        }
        if ((196608 & i2) == 0) {
            if ((i3 & 32) == 0) {
                xt6Var2 = xt6Var;
                if (ra3Var.f(xt6Var2)) {
                    i16 = 131072;
                }
                i4 |= i16;
            } else {
                xt6Var2 = xt6Var;
            }
            i16 = ShadeBlockUserService.DISABLE_EXPAND;
            i4 |= i16;
        } else {
            xt6Var2 = xt6Var;
        }
        i5 = i3 & 64;
        if (i5 != 0) {
            if ((i2 & 1572864) == 0) {
                nx4Var2 = nx4Var;
                if (ra3Var.f(nx4Var2)) {
                    i6 = 1048576;
                } else {
                    i6 = 524288;
                }
                i4 |= i6;
            }
            if ((i2 & 12582912) == 0) {
                if (ra3Var.f(be1Var)) {
                    i15 = 8388608;
                } else {
                    i15 = 4194304;
                }
                i4 |= i15;
            }
            i7 = i3 & 256;
            if (i7 != 0) {
                i4 |= 100663296;
                i8 = i;
            } else {
                i8 = i;
                if ((i2 & 100663296) == 0) {
                    if (ra3Var.d(i8)) {
                        i9 = 67108864;
                    } else {
                        i9 = 33554432;
                    }
                    i4 |= i9;
                }
            }
            if ((i2 & 805306368) == 0) {
                if (ra3Var.h(ij1Var)) {
                    i14 = 536870912;
                } else {
                    i14 = 268435456;
                }
                i4 |= i14;
            }
            if ((i4 & 306783379) == 306783378) {
                z3 = false;
            } else {
                z3 = true;
            }
            if (ra3Var.R(i4 & 1, z3)) {
                ra3Var.W();
                i11 = i2 & 1;
                lo8Var = wk1.a;
                if (i11 != 0) {
                    if (i18 != 0) {
                        z2 = true;
                    }
                    if ((i3 & 32) != 0) {
                        hu6 hu6Var4 = hu6.a;
                        xt6VarF = hu6.f(ra3Var);
                        i4 &= -458753;
                    } else {
                        xt6VarF = xt6Var2;
                    }
                    if (i5 != 0) {
                        objO = ra3Var.O();
                        if (objO == lo8Var) {
                            objO = hi0.e(ra3Var);
                        }
                        nx4Var4 = (nx4) objO;
                    } else {
                        nx4Var4 = nx4Var2;
                    }
                    if (i7 != 0) {
                        i8 = 0;
                    }
                    nx4 nx4Var9 = nx4Var4;
                    i12 = i4;
                    i13 = i8;
                    nx4Var5 = nx4Var9;
                } else {
                    if (i18 != 0) {
                        z2 = true;
                    }
                    if ((i3 & 32) != 0) {
                        hu6 hu6Var5 = hu6.a;
                        xt6VarF = hu6.f(ra3Var);
                        i4 &= -458753;
                    } else {
                        xt6VarF = xt6Var2;
                    }
                    if (i5 != 0) {
                        objO = ra3Var.O();
                        if (objO == lo8Var) {
                            objO = hi0.e(ra3Var);
                        }
                        nx4Var4 = (nx4) objO;
                    } else {
                        nx4Var4 = nx4Var2;
                    }
                    if (i7 != 0) {
                        i8 = 0;
                    }
                    nx4 nx4Var10 = nx4Var4;
                    i12 = i4;
                    i13 = i8;
                    nx4Var5 = nx4Var10;
                }
                boolean z9 = z2;
                ra3Var.q();
                if ((234881024 & i12) == 67108864) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                z6 = z5 | ((((29360128 & i12) ^ 12582912) <= 8388608 && ra3Var.f(be1Var)) || (i12 & 12582912) == 8388608);
                objO2 = ra3Var.O();
                if (z6) {
                    objO2 = new bv6(f, i13, x83Var, be1Var);
                    ra3Var.k0(objO2);
                } else {
                    objO2 = new bv6(f, i13, x83Var, be1Var);
                    ra3Var.k0(objO2);
                }
                bv6 bv6Var3 = (bv6) objO2;
                bv6Var3.V = x83Var;
                bv6Var3.Z = z83Var;
                bv6Var3.g(f);
                c(bv6Var3, lu4Var, z9, null, nx4Var5, ij1Var, ij1Var2, ra3Var, ((i12 >> 3) & 1008) | (57344 & (i12 >> 6)) | ((i12 >> 12) & 458752) | 1572864);
                i10 = i13;
                z4 = z9;
                nx4Var3 = nx4Var5;
                xt6Var3 = xt6VarF;
            } else {
                ra3Var.U();
                z4 = z2;
                xt6Var3 = xt6Var2;
                i10 = i8;
                nx4Var3 = nx4Var2;
            }
            m16VarT = ra3Var.t();
            if (m16VarT != null) {
                m16VarT.d = new cf5(f, z83Var, lu4Var, z4, x83Var, xt6Var3, nx4Var3, be1Var, i10, ij1Var, ij1Var2, i2, i3);
            }
        }
        i4 |= 1572864;
        nx4Var2 = nx4Var;
        if ((i2 & 12582912) == 0) {
            if (ra3Var.f(be1Var)) {
                i15 = 8388608;
            } else {
                i15 = 4194304;
            }
            i4 |= i15;
        }
        i7 = i3 & 256;
        if (i7 != 0) {
            i4 |= 100663296;
            i8 = i;
        } else {
            i8 = i;
            if ((i2 & 100663296) == 0) {
                if (ra3Var.d(i8)) {
                    i9 = 67108864;
                } else {
                    i9 = 33554432;
                }
                i4 |= i9;
            }
        }
        if ((i2 & 805306368) == 0) {
            if (ra3Var.h(ij1Var)) {
                i14 = 536870912;
            } else {
                i14 = 268435456;
            }
            i4 |= i14;
        }
        if ((i4 & 306783379) == 306783378) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (ra3Var.R(i4 & 1, z3)) {
            ra3Var.W();
            i11 = i2 & 1;
            lo8Var = wk1.a;
            if (i11 != 0) {
                if (i18 != 0) {
                    z2 = true;
                }
                if ((i3 & 32) != 0) {
                    hu6 hu6Var6 = hu6.a;
                    xt6VarF = hu6.f(ra3Var);
                    i4 &= -458753;
                } else {
                    xt6VarF = xt6Var2;
                }
                if (i5 != 0) {
                    objO = ra3Var.O();
                    if (objO == lo8Var) {
                        objO = hi0.e(ra3Var);
                    }
                    nx4Var4 = (nx4) objO;
                } else {
                    nx4Var4 = nx4Var2;
                }
                if (i7 != 0) {
                    i8 = 0;
                }
                nx4 nx4Var11 = nx4Var4;
                i12 = i4;
                i13 = i8;
                nx4Var5 = nx4Var11;
            } else {
                if (i18 != 0) {
                    z2 = true;
                }
                if ((i3 & 32) != 0) {
                    hu6 hu6Var7 = hu6.a;
                    xt6VarF = hu6.f(ra3Var);
                    i4 &= -458753;
                } else {
                    xt6VarF = xt6Var2;
                }
                if (i5 != 0) {
                    objO = ra3Var.O();
                    if (objO == lo8Var) {
                        objO = hi0.e(ra3Var);
                    }
                    nx4Var4 = (nx4) objO;
                } else {
                    nx4Var4 = nx4Var2;
                }
                if (i7 != 0) {
                    i8 = 0;
                }
                nx4 nx4Var12 = nx4Var4;
                i12 = i4;
                i13 = i8;
                nx4Var5 = nx4Var12;
            }
            boolean z10 = z2;
            ra3Var.q();
            if ((234881024 & i12) == 67108864) {
                z5 = true;
            } else {
                z5 = false;
            }
            z6 = z5 | ((((29360128 & i12) ^ 12582912) <= 8388608 && ra3Var.f(be1Var)) || (i12 & 12582912) == 8388608);
            objO2 = ra3Var.O();
            if (z6) {
                objO2 = new bv6(f, i13, x83Var, be1Var);
                ra3Var.k0(objO2);
            } else {
                objO2 = new bv6(f, i13, x83Var, be1Var);
                ra3Var.k0(objO2);
            }
            bv6 bv6Var4 = (bv6) objO2;
            bv6Var4.V = x83Var;
            bv6Var4.Z = z83Var;
            bv6Var4.g(f);
            c(bv6Var4, lu4Var, z10, null, nx4Var5, ij1Var, ij1Var2, ra3Var, ((i12 >> 3) & 1008) | (57344 & (i12 >> 6)) | ((i12 >> 12) & 458752) | 1572864);
            i10 = i13;
            z4 = z10;
            nx4Var3 = nx4Var5;
            xt6Var3 = xt6VarF;
        } else {
            ra3Var.U();
            z4 = z2;
            xt6Var3 = xt6Var2;
            i10 = i8;
            nx4Var3 = nx4Var2;
        }
        m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new cf5(f, z83Var, lu4Var, z4, x83Var, xt6Var3, nx4Var3, be1Var, i10, ij1Var, ij1Var2, i2, i3);
        }
    }

    public static final void c(bv6 bv6Var, lu4 lu4Var, boolean z, xt6 xt6Var, nx4 nx4Var, ij1 ij1Var, ij1 ij1Var2, ra3 ra3Var, int i) {
        int i2;
        xt6 xt6Var2;
        int i3;
        xt6 xt6VarF;
        ra3Var.c0(409861960);
        if ((i & 6) == 0) {
            i2 = (ra3Var.h(bv6Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ra3Var.f(lu4Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= ra3Var.g(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= ra3Var.f(nx4Var) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= ra3Var.h(ij1Var) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND;
        }
        if ((1572864 & i) == 0) {
            i2 |= ra3Var.h(ij1Var2) ? 1048576 : 524288;
        }
        if (ra3Var.R(i2 & 1, (599187 & i2) != 599186)) {
            ra3Var.W();
            if ((i & 1) == 0 || ra3Var.A()) {
                hu6 hu6Var = hu6.a;
                i3 = i2 & (-7169);
                xt6VarF = hu6.f(ra3Var);
            } else {
                ra3Var.U();
                i3 = i2 & (-7169);
                xt6VarF = xt6Var;
            }
            ra3Var.q();
            if (bv6Var.U < 0) {
                ev2.o("steps should be >= 0");
                return;
            } else {
                int i4 = i3 >> 3;
                d((i3 & 896) | (i4 & 14) | ((i3 << 3) & 112) | (i4 & 7168) | (57344 & i4) | (i4 & 458752), ij1Var, ij1Var2, ra3Var, lu4Var, nx4Var, bv6Var, z);
                xt6Var2 = xt6VarF;
            }
        } else {
            ra3Var.U();
            xt6Var2 = xt6Var;
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new ka1(bv6Var, lu4Var, z, xt6Var2, nx4Var, ij1Var, ij1Var2, i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void d(int i, ij1 ij1Var, ij1 ij1Var2, ra3 ra3Var, lu4 lu4Var, nx4 nx4Var, bv6 bv6Var, boolean z) {
        int i2;
        ij1 ij1Var3;
        bv6 bv6Var2;
        boolean z2;
        oy4 oy4Var;
        lu4 f67Var;
        int i3;
        ij1 ij1Var4 = ij1Var2;
        fi5 fi5Var = bv6Var.X;
        be1 be1Var = bv6Var.W;
        ra3Var.c0(898172835);
        int i4 = 4;
        if ((i & 6) == 0) {
            i2 = (ra3Var.f(lu4Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ra3Var.h(bv6Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= ra3Var.g(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= ra3Var.f(nx4Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= ra3Var.h(ij1Var) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= ra3Var.h(ij1Var4) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND;
        }
        if (ra3Var.R(i2 & 1, (74899 & i2) != 74898)) {
            bv6Var.e0 = ra3Var.j(ol1.n) == d64.V;
            int i5 = i2 >> 9;
            oy4 oy4VarA = j0a.a(nx4Var, ra3Var, i5 & 14);
            Boolean bool = (Boolean) oy4VarA.getValue();
            bool.getClass();
            bv6Var.f0.setValue(bool);
            if (bv6Var.i0 == vd5.V && bv6Var.e0) {
                z2 = true;
            } else {
                bv6Var.e();
                z2 = false;
            }
            iu4 iu4Var = iu4.b;
            if (z) {
                aa0 aa0Var = new aa0(i4, nx4Var, bv6Var);
                dq5 dq5Var = h67.a;
                oy4Var = oy4VarA;
                f67Var = new f67(bv6Var, nx4Var, null, aa0Var, 4);
            } else {
                oy4Var = oy4VarA;
                f67Var = iu4Var;
            }
            vd5 vd5Var = bv6Var.i0;
            boolean zD = bv6Var.d();
            bv6 bv6Var3 = bv6Var.Y;
            boolean zH = ra3Var.h(bv6Var);
            Object objO = ra3Var.O();
            Object obj = wk1.a;
            if (zH || objO == obj) {
                i3 = 0;
                objO = new ou6(bv6Var, null, i3);
                ra3Var.k0(objO);
            } else {
                i3 = 0;
            }
            boolean z3 = i3;
            bv6Var2 = bv6Var;
            lu4 lu4Var2 = f67Var;
            int i6 = i2;
            boolean z4 = z2;
            lu4 lu4VarA = dj2.a(iu4Var, bv6Var3, vd5Var, z, nx4Var, zD, (o93) objO, z4);
            boolean zE = bv6Var2.e();
            zt6 zt6Var = zt6.U;
            lu4 lu4VarP = zE ? nt6.p(z99.c(iu4Var, zt6Var), 3) : nt6.r(z99.c(iu4Var, zt6Var));
            ((x76) ra3Var.j(k76.a)).getClass();
            ra3Var.a0(-177314817);
            ra3Var.p(z3);
            dc2 dc2Var = (dc2) ra3Var.j(ol1.h);
            dl3 dl3Var = ty3.a;
            lu4 lu4VarC = lu4Var.c(ct4.b);
            float f = 16.0f;
            if (!bv6Var2.e()) {
                f = 4.0f;
            }
            lu4 lu4VarC2 = c89.c(pk6.b(pk6.b(nt6.h(lu4VarC, f, bv6Var2.e() ? 4.0f : 16.0f, 0.0f, 0.0f, 12), false, new ku6(z, bv6Var2, 0)).c(bv6Var2.e() ? l2.b : l2.a), true, new nw5(fi5Var.i(), new be1(be1Var.a, be1Var.b), bv6Var2.U)), z, nx4Var);
            int i7 = bv6Var2.U;
            float fI = fi5Var.i();
            boolean zH2 = ra3Var.h(bv6Var2);
            Object objO2 = ra3Var.O();
            if (zH2 || objO2 == obj) {
                objO2 = new iu6(bv6Var2, 1);
                ra3Var.k0(objO2);
            }
            z83 z83Var = (z83) objO2;
            x83 x83Var = bv6Var2.V;
            boolean zE2 = bv6Var2.e();
            if (i7 < 0) {
                ev2.o("steps should be >= 0");
                return;
            }
            lu4 lu4Var3 = lu4VarP;
            lu4 lu4VarC3 = r99.c(lu4VarC2, new pu6(z, be1Var, i7, z4, z83Var, zE2, fI, x83Var)).c(lu4Var2).c(lu4VarA);
            oy4 oy4Var2 = oy4Var;
            boolean zG = ra3Var.g(false) | ra3Var.f(oy4Var2) | ra3Var.h(bv6Var2);
            Object objO3 = ra3Var.O();
            if (zG || objO3 == obj) {
                objO3 = new nu6(bv6Var2, oy4Var2);
                ra3Var.k0(objO3);
            }
            sn4 sn4Var = (sn4) objO3;
            int iHashCode = Long.hashCode(ra3Var.T);
            qk5 qk5VarL = ra3Var.l();
            lu4 lu4VarD = x29.d(ra3Var, lu4VarC3);
            qk1.h.getClass();
            ra3Var.e0();
            boolean z5 = ra3Var.S;
            x83 x83Var2 = u64.M0;
            if (z5) {
                ra3Var.k(x83Var2);
            } else {
                ra3Var.n0();
            }
            xj1 xj1Var = m7a.a0;
            t58.e(xj1Var, ra3Var, sn4Var);
            xj1 xj1Var2 = m7a.Z;
            t58.e(xj1Var2, ra3Var, qk5VarL);
            Integer numValueOf = Integer.valueOf(iHashCode);
            xj1 xj1Var3 = m7a.b0;
            t58.e(xj1Var3, ra3Var, numValueOf);
            t58.d(ra3Var);
            xj1 xj1Var4 = m7a.Y;
            t58.e(xj1Var4, ra3Var, lu4VarD);
            lu4 lu4VarC4 = lu4Var3.c(iu4Var);
            boolean zF = ra3Var.f(oy4Var2) | ra3Var.g(false) | ra3Var.f(dc2Var) | ra3Var.h(bv6Var2);
            Object objO4 = ra3Var.O();
            if (zF || objO4 == obj) {
                objO4 = new iu6(dc2Var, bv6Var2, oy4Var2);
                ra3Var.k0(objO4);
            }
            lu4 lu4VarC5 = ld9.c(lu4VarC4, (z83) objO4);
            b30 b30Var = ro3.V;
            sn4 sn4VarD = o70.d(b30Var, false);
            int iHashCode2 = Long.hashCode(ra3Var.T);
            qk5 qk5VarL2 = ra3Var.l();
            lu4 lu4VarD2 = x29.d(ra3Var, lu4VarC5);
            ra3Var.e0();
            if (ra3Var.S) {
                ra3Var.k(x83Var2);
            } else {
                ra3Var.n0();
            }
            t58.e(xj1Var, ra3Var, sn4VarD);
            t58.e(xj1Var2, ra3Var, qk5VarL2);
            hi0.r(iHashCode2, ra3Var, xj1Var3, ra3Var);
            t58.e(xj1Var4, ra3Var, lu4VarD2);
            int i8 = (i6 >> 3) & 14;
            ij1Var3 = ij1Var;
            ij1Var3.h(bv6Var2, ra3Var, Integer.valueOf((i5 & 112) | i8));
            ra3Var.p(true);
            lu4 lu4VarC6 = z99.c(iu4Var, zt6.V);
            sn4 sn4VarD2 = o70.d(b30Var, false);
            int iHashCode3 = Long.hashCode(ra3Var.T);
            qk5 qk5VarL3 = ra3Var.l();
            lu4 lu4VarD3 = x29.d(ra3Var, lu4VarC6);
            ra3Var.e0();
            if (ra3Var.S) {
                ra3Var.k(x83Var2);
            } else {
                ra3Var.n0();
            }
            t58.e(xj1Var, ra3Var, sn4VarD2);
            t58.e(xj1Var2, ra3Var, qk5VarL3);
            hi0.r(iHashCode3, ra3Var, xj1Var3, ra3Var);
            t58.e(xj1Var4, ra3Var, lu4VarD3);
            ij1Var4 = ij1Var2;
            ij1Var4.h(bv6Var2, ra3Var, Integer.valueOf(i8 | ((i6 >> 12) & 112)));
            ra3Var.p(true);
            ra3Var.p(true);
        } else {
            ij1Var3 = ij1Var;
            bv6Var2 = bv6Var;
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new ju6(lu4Var, bv6Var2, z, nx4Var, ij1Var3, ij1Var4, i);
        }
    }

    public static final void e(nx4 nx4Var, lu4 lu4Var, xt6 xt6Var, boolean z, long j, ra3 ra3Var, int i) {
        int i2;
        long jFloatToRawIntBits;
        ra3Var.c0(-1844845435);
        if ((i & 6) == 0) {
            i2 = (ra3Var.f(nx4Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ra3Var.f(lu4Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= ra3Var.f(xt6Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= ra3Var.g(z) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= ra3Var.e(j) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= ra3Var.g(false) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND;
        }
        if (ra3Var.R(i2 & 1, (74899 & i2) != 74898)) {
            Object objO = ra3Var.O();
            lo8 lo8Var = wk1.a;
            if (objO == lo8Var) {
                objO = new tw6();
                ra3Var.k0(objO);
            }
            tw6 tw6Var = (tw6) objO;
            int i3 = 14;
            boolean z2 = (i2 & 14) == 4;
            Object objO2 = ra3Var.O();
            if (z2 || objO2 == lo8Var) {
                objO2 = new xi5(nx4Var, tw6Var, (rp1) null, i3);
                ra3Var.k0(objO2);
            }
            f79.c((n93) objO2, ra3Var, nx4Var);
            if (tw6Var.isEmpty()) {
                jFloatToRawIntBits = j;
            } else {
                float fB = fh2.b(j) / 2.0f;
                if ((2 & 1) != 0) {
                    fB = fh2.b(j);
                }
                float fA = (2 & 2) != 0 ? fh2.a(j) : 0.0f;
                jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fA)) & 4294967295L) | (((long) Float.floatToRawIntBits(fB)) << 32);
            }
            lu4 lu4VarC = nt6.j(j, lu4Var).c(new ql3(nx4Var));
            iq5.a.getClass();
            lu4 lu4VarB = eg9.b(lu4VarC, sh9.c);
            sn4 sn4VarD = o70.d(ro3.Z, false);
            int iHashCode = Long.hashCode(ra3Var.T);
            qk5 qk5VarL = ra3Var.l();
            lu4 lu4VarD = x29.d(ra3Var, lu4VarB);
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
            h5a.b(ra3Var, r48.d(nt6.j(jFloatToRawIntBits, iu4.b), z ? xt6Var.a : xt6Var.f, vp6.b(6, ra3Var)));
            ra3Var.p(true);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new dd1(nx4Var, lu4Var, xt6Var, z, j, i);
        }
    }

    public static final float f(float f, float[] fArr, float f2, float f3) {
        Float fValueOf;
        if (fArr.length == 0) {
            fValueOf = null;
        } else {
            float f4 = fArr[0];
            int i = 1;
            int length = fArr.length - 1;
            if (length == 0) {
                fValueOf = Float.valueOf(f4);
            } else {
                float fAbs = Math.abs(q58.e(f2, f3, f4) - f);
                if (1 <= length) {
                    while (true) {
                        float f5 = fArr[i];
                        float fAbs2 = Math.abs(q58.e(f2, f3, f5) - f);
                        if (Float.compare(fAbs, fAbs2) > 0) {
                            f4 = f5;
                            fAbs = fAbs2;
                        }
                        if (i == length) {
                            break;
                        }
                        i++;
                    }
                }
                fValueOf = Float.valueOf(f4);
            }
        }
        return fValueOf != null ? q58.e(f2, f3, fValueOf.floatValue()) : f;
    }
}
