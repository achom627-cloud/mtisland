package defpackage;

import com.pryshedko.mtisland.utils.shizuku.ShadeBlockUserService;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class e20 {
    public static final /* synthetic */ int a = 0;

    static {
        ee9.a(40.0f, 40.0f);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x016a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:102:0x016c  */
    /* JADX WARN: Code duplicated, block: B:104:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:107:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:109:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:0x0084  */
    /* JADX WARN: Code duplicated, block: B:42:0x008c  */
    /* JADX WARN: Code duplicated, block: B:44:0x0090  */
    /* JADX WARN: Code duplicated, block: B:46:0x0098  */
    /* JADX WARN: Code duplicated, block: B:47:0x009b  */
    /* JADX WARN: Code duplicated, block: B:51:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:52:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:55:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:59:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:62:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:64:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:69:0x00fa A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:70:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:71:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:73:0x0102  */
    /* JADX WARN: Code duplicated, block: B:75:0x0106  */
    /* JADX WARN: Code duplicated, block: B:76:0x0109  */
    /* JADX WARN: Code duplicated, block: B:79:0x0112  */
    /* JADX WARN: Code duplicated, block: B:81:0x0118  */
    /* JADX WARN: Code duplicated, block: B:83:0x0125  */
    /* JADX WARN: Code duplicated, block: B:87:0x013e  */
    /* JADX WARN: Code duplicated, block: B:88:0x0141  */
    /* JADX WARN: Code duplicated, block: B:90:0x0145  */
    /* JADX WARN: Code duplicated, block: B:91:0x0148  */
    /* JADX WARN: Code duplicated, block: B:94:0x0153  */
    /* JADX WARN: Code duplicated, block: B:95:0x0156  */
    /* JADX WARN: Code duplicated, block: B:98:0x0160  */
    public static final void a(final ac7 ac7Var, final z83 z83Var, final lu4 lu4Var, boolean z, final hd7 hd7Var, final j44 j44Var, h44 h44Var, boolean z2, int i, int i2, b66 b66Var, z83 z83Var2, final ex6 ex6Var, final ij1 ij1Var, ra3 ra3Var, final int i3, final int i4, final int i5) {
        h44 h44Var2;
        int i6;
        boolean z3;
        int i7;
        int i8;
        int i9;
        z83 z83Var3;
        int i10;
        int i11;
        int i12;
        boolean z4;
        final boolean z5;
        final int i13;
        final b66 b66Var2;
        final h44 h44Var3;
        final boolean z6;
        final z83 z83Var4;
        final int i14;
        m16 m16VarT;
        int i15;
        lo8 lo8Var;
        h44 h44Var4;
        int i16;
        z83 z83Var5;
        z83 z83Var6;
        int i17;
        boolean z7;
        int i18;
        int i19;
        b66 b66Var3;
        Object objO;
        boolean z8;
        int i20;
        int i21;
        boolean z9;
        boolean z10;
        Object objO2;
        ra3Var.c0(-971111025);
        int i22 = i3 | (ra3Var.f(ac7Var) ? 4 : 2) | (ra3Var.h(z83Var) ? 32 : 16) | (ra3Var.f(lu4Var) ? 256 : 128) | 27648 | (ra3Var.f(hd7Var) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND);
        int i23 = i5 & 128;
        if (i23 != 0) {
            i6 = i22 | 12582912;
            h44Var2 = h44Var;
        } else {
            h44Var2 = h44Var;
            i6 = i22 | (ra3Var.f(h44Var2) ? 8388608 : 4194304);
        }
        int i24 = i5 & 256;
        if (i24 == 0) {
            if ((i3 & 100663296) == 0) {
                z3 = z2;
                i6 |= ra3Var.g(z3) ? 67108864 : 33554432;
            }
            i7 = i6 | 268435456;
            i8 = i4 | 54;
            i9 = i5 & 4096;
            if (i9 != 0) {
                if ((i4 & 384) == 0) {
                    z83Var3 = z83Var2;
                    if (ra3Var.h(z83Var3)) {
                        i10 = 256;
                    } else {
                        i10 = 128;
                    }
                    i8 |= i10;
                }
                int i25 = i8 | 3072;
                if (ra3Var.f(ex6Var)) {
                    i11 = 16384;
                } else {
                    i11 = 8192;
                }
                i12 = i25 | i11;
                if ((i7 & 306783379) == 306783378 || (74899 & i12) != 74898) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (ra3Var.R(i7 & 1, z4)) {
                    ra3Var.W();
                    i15 = i3 & 1;
                    lo8Var = wk1.a;
                    if (i15 != 0 || ra3Var.A()) {
                        if (i23 != 0) {
                            h44Var4 = h44.b;
                        } else {
                            h44Var4 = h44Var2;
                        }
                        if (i24 != 0) {
                            z3 = false;
                        }
                        if (z3) {
                            i16 = 1;
                        } else {
                            i16 = Integer.MAX_VALUE;
                        }
                        int i26 = i7 & (-1879048193);
                        b66 b66Var4 = k6a.e0;
                        if (i9 != 0) {
                            objO = ra3Var.O();
                            if (objO == lo8Var) {
                                objO = new zl(14);
                                ra3Var.k0(objO);
                            }
                            z83Var5 = (z83) objO;
                        } else {
                            z83Var5 = z83Var3;
                        }
                        z83Var6 = z83Var5;
                        i17 = i16;
                        z7 = true;
                        i18 = 1;
                        i19 = i26;
                        b66Var3 = b66Var4;
                        h44Var2 = h44Var4;
                    } else {
                        ra3Var.U();
                        int i27 = i7 & (-1879048193);
                        z7 = z;
                        i17 = i;
                        i18 = i2;
                        b66Var3 = b66Var;
                        i19 = i27;
                        z83Var6 = z83Var3;
                    }
                    z8 = z3;
                    ra3Var.q();
                    qt3 qt3VarA = j44Var.a(z8);
                    boolean z11 = !z8;
                    if (z8) {
                        i20 = 1;
                    } else {
                        i20 = i18;
                    }
                    if (z8) {
                        i21 = 1;
                    } else {
                        i21 = i17;
                    }
                    b66 b66Var5 = b66Var3;
                    if ((i19 & 14) == 4) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    z10 = z9 | ((i19 & 112) == 32);
                    objO2 = ra3Var.O();
                    if (z10 || objO2 == lo8Var) {
                        objO2 = new n(13, ac7Var, z83Var);
                        ra3Var.k0(objO2);
                    }
                    int i28 = i12 << 9;
                    u59.a(ac7Var, (z83) objO2, lu4Var, hd7Var, b66Var5, z83Var6, null, ex6Var, z11, i21, i20, qt3VarA, h44Var2, z7, ij1Var, ra3Var, (i19 & 910) | ((i19 >> 6) & 7168) | 24576 | (458752 & i28) | 1572864 | (i28 & 29360128), ((i19 >> 15) & 896) | 224256);
                    b66Var2 = b66Var5;
                    h44Var3 = h44Var2;
                    z5 = z7;
                    z6 = z8;
                    i13 = i17;
                    i14 = i18;
                    z83Var4 = z83Var6;
                } else {
                    ra3Var.U();
                    z5 = z;
                    i13 = i;
                    b66Var2 = b66Var;
                    h44Var3 = h44Var2;
                    z6 = z3;
                    z83Var4 = z83Var3;
                    i14 = i2;
                }
                m16VarT = ra3Var.t();
                if (m16VarT != null) {
                    m16VarT.d = new n93() { // from class: c20
                        @Override // defpackage.n93
                        public final Object k(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iJ = hv9.j(i3 | 1);
                            int iJ2 = hv9.j(i4);
                            e20.a(ac7Var, z83Var, lu4Var, z5, hd7Var, j44Var, h44Var3, z6, i13, i14, b66Var2, z83Var4, ex6Var, ij1Var, (ra3) obj, iJ, iJ2, i5);
                            return mm7.a;
                        }
                    };
                }
            }
            i8 = 197046;
            z83Var3 = z83Var2;
            int i29 = i8 | 3072;
            if (ra3Var.f(ex6Var)) {
                i11 = 16384;
            } else {
                i11 = 8192;
            }
            i12 = i29 | i11;
            if ((i7 & 306783379) == 306783378) {
                z4 = true;
            } else {
                z4 = true;
            }
            if (ra3Var.R(i7 & 1, z4)) {
                ra3Var.W();
                i15 = i3 & 1;
                lo8Var = wk1.a;
                if (i15 != 0) {
                    if (i23 != 0) {
                        h44Var4 = h44.b;
                    } else {
                        h44Var4 = h44Var2;
                    }
                    if (i24 != 0) {
                        z3 = false;
                    }
                    if (z3) {
                        i16 = 1;
                    } else {
                        i16 = Integer.MAX_VALUE;
                    }
                    int i210 = i7 & (-1879048193);
                    b66 b66Var6 = k6a.e0;
                    if (i9 != 0) {
                        objO = ra3Var.O();
                        if (objO == lo8Var) {
                            objO = new zl(14);
                            ra3Var.k0(objO);
                        }
                        z83Var5 = (z83) objO;
                    } else {
                        z83Var5 = z83Var3;
                    }
                    z83Var6 = z83Var5;
                    i17 = i16;
                    z7 = true;
                    i18 = 1;
                    i19 = i210;
                    b66Var3 = b66Var6;
                    h44Var2 = h44Var4;
                } else {
                    if (i23 != 0) {
                        h44Var4 = h44.b;
                    } else {
                        h44Var4 = h44Var2;
                    }
                    if (i24 != 0) {
                        z3 = false;
                    }
                    if (z3) {
                        i16 = 1;
                    } else {
                        i16 = Integer.MAX_VALUE;
                    }
                    int i211 = i7 & (-1879048193);
                    b66 b66Var7 = k6a.e0;
                    if (i9 != 0) {
                        objO = ra3Var.O();
                        if (objO == lo8Var) {
                            objO = new zl(14);
                            ra3Var.k0(objO);
                        }
                        z83Var5 = (z83) objO;
                    } else {
                        z83Var5 = z83Var3;
                    }
                    z83Var6 = z83Var5;
                    i17 = i16;
                    z7 = true;
                    i18 = 1;
                    i19 = i211;
                    b66Var3 = b66Var7;
                    h44Var2 = h44Var4;
                }
                z8 = z3;
                ra3Var.q();
                qt3 qt3VarA2 = j44Var.a(z8);
                boolean z12 = !z8;
                if (z8) {
                    i20 = 1;
                } else {
                    i20 = i18;
                }
                if (z8) {
                    i21 = 1;
                } else {
                    i21 = i17;
                }
                b66 b66Var8 = b66Var3;
                if ((i19 & 14) == 4) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                z10 = z9 | ((i19 & 112) == 32);
                objO2 = ra3Var.O();
                if (z10) {
                    objO2 = new n(13, ac7Var, z83Var);
                    ra3Var.k0(objO2);
                } else {
                    objO2 = new n(13, ac7Var, z83Var);
                    ra3Var.k0(objO2);
                }
                int i212 = i12 << 9;
                u59.a(ac7Var, (z83) objO2, lu4Var, hd7Var, b66Var8, z83Var6, null, ex6Var, z12, i21, i20, qt3VarA2, h44Var2, z7, ij1Var, ra3Var, (i19 & 910) | ((i19 >> 6) & 7168) | 24576 | (458752 & i212) | 1572864 | (i212 & 29360128), ((i19 >> 15) & 896) | 224256);
                b66Var2 = b66Var8;
                h44Var3 = h44Var2;
                z5 = z7;
                z6 = z8;
                i13 = i17;
                i14 = i18;
                z83Var4 = z83Var6;
            } else {
                ra3Var.U();
                z5 = z;
                i13 = i;
                b66Var2 = b66Var;
                h44Var3 = h44Var2;
                z6 = z3;
                z83Var4 = z83Var3;
                i14 = i2;
            }
            m16VarT = ra3Var.t();
            if (m16VarT != null) {
                m16VarT.d = new n93() { // from class: c20
                    @Override // defpackage.n93
                    public final Object k(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iJ = hv9.j(i3 | 1);
                        int iJ2 = hv9.j(i4);
                        e20.a(ac7Var, z83Var, lu4Var, z5, hd7Var, j44Var, h44Var3, z6, i13, i14, b66Var2, z83Var4, ex6Var, ij1Var, (ra3) obj, iJ, iJ2, i5);
                        return mm7.a;
                    }
                };
            }
        }
        i6 |= 100663296;
        z3 = z2;
        i7 = i6 | 268435456;
        i8 = i4 | 54;
        i9 = i5 & 4096;
        if (i9 != 0) {
            if ((i4 & 384) == 0) {
                z83Var3 = z83Var2;
                if (ra3Var.h(z83Var3)) {
                    i10 = 256;
                } else {
                    i10 = 128;
                }
                i8 |= i10;
            }
            int i213 = i8 | 3072;
            if (ra3Var.f(ex6Var)) {
                i11 = 16384;
            } else {
                i11 = 8192;
            }
            i12 = i213 | i11;
            if ((i7 & 306783379) == 306783378) {
                z4 = true;
            } else {
                z4 = true;
            }
            if (ra3Var.R(i7 & 1, z4)) {
                ra3Var.W();
                i15 = i3 & 1;
                lo8Var = wk1.a;
                if (i15 != 0) {
                    if (i23 != 0) {
                        h44Var4 = h44.b;
                    } else {
                        h44Var4 = h44Var2;
                    }
                    if (i24 != 0) {
                        z3 = false;
                    }
                    if (z3) {
                        i16 = 1;
                    } else {
                        i16 = Integer.MAX_VALUE;
                    }
                    int i214 = i7 & (-1879048193);
                    b66 b66Var9 = k6a.e0;
                    if (i9 != 0) {
                        objO = ra3Var.O();
                        if (objO == lo8Var) {
                            objO = new zl(14);
                            ra3Var.k0(objO);
                        }
                        z83Var5 = (z83) objO;
                    } else {
                        z83Var5 = z83Var3;
                    }
                    z83Var6 = z83Var5;
                    i17 = i16;
                    z7 = true;
                    i18 = 1;
                    i19 = i214;
                    b66Var3 = b66Var9;
                    h44Var2 = h44Var4;
                } else {
                    if (i23 != 0) {
                        h44Var4 = h44.b;
                    } else {
                        h44Var4 = h44Var2;
                    }
                    if (i24 != 0) {
                        z3 = false;
                    }
                    if (z3) {
                        i16 = 1;
                    } else {
                        i16 = Integer.MAX_VALUE;
                    }
                    int i215 = i7 & (-1879048193);
                    b66 b66Var10 = k6a.e0;
                    if (i9 != 0) {
                        objO = ra3Var.O();
                        if (objO == lo8Var) {
                            objO = new zl(14);
                            ra3Var.k0(objO);
                        }
                        z83Var5 = (z83) objO;
                    } else {
                        z83Var5 = z83Var3;
                    }
                    z83Var6 = z83Var5;
                    i17 = i16;
                    z7 = true;
                    i18 = 1;
                    i19 = i215;
                    b66Var3 = b66Var10;
                    h44Var2 = h44Var4;
                }
                z8 = z3;
                ra3Var.q();
                qt3 qt3VarA3 = j44Var.a(z8);
                boolean z13 = !z8;
                if (z8) {
                    i20 = 1;
                } else {
                    i20 = i18;
                }
                if (z8) {
                    i21 = 1;
                } else {
                    i21 = i17;
                }
                b66 b66Var11 = b66Var3;
                if ((i19 & 14) == 4) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                z10 = z9 | ((i19 & 112) == 32);
                objO2 = ra3Var.O();
                if (z10) {
                    objO2 = new n(13, ac7Var, z83Var);
                    ra3Var.k0(objO2);
                } else {
                    objO2 = new n(13, ac7Var, z83Var);
                    ra3Var.k0(objO2);
                }
                int i216 = i12 << 9;
                u59.a(ac7Var, (z83) objO2, lu4Var, hd7Var, b66Var11, z83Var6, null, ex6Var, z13, i21, i20, qt3VarA3, h44Var2, z7, ij1Var, ra3Var, (i19 & 910) | ((i19 >> 6) & 7168) | 24576 | (458752 & i216) | 1572864 | (i216 & 29360128), ((i19 >> 15) & 896) | 224256);
                b66Var2 = b66Var11;
                h44Var3 = h44Var2;
                z5 = z7;
                z6 = z8;
                i13 = i17;
                i14 = i18;
                z83Var4 = z83Var6;
            } else {
                ra3Var.U();
                z5 = z;
                i13 = i;
                b66Var2 = b66Var;
                h44Var3 = h44Var2;
                z6 = z3;
                z83Var4 = z83Var3;
                i14 = i2;
            }
            m16VarT = ra3Var.t();
            if (m16VarT != null) {
                m16VarT.d = new n93() { // from class: c20
                    @Override // defpackage.n93
                    public final Object k(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iJ = hv9.j(i3 | 1);
                        int iJ2 = hv9.j(i4);
                        e20.a(ac7Var, z83Var, lu4Var, z5, hd7Var, j44Var, h44Var3, z6, i13, i14, b66Var2, z83Var4, ex6Var, ij1Var, (ra3) obj, iJ, iJ2, i5);
                        return mm7.a;
                    }
                };
            }
        }
        i8 = 197046;
        z83Var3 = z83Var2;
        int i217 = i8 | 3072;
        if (ra3Var.f(ex6Var)) {
            i11 = 16384;
        } else {
            i11 = 8192;
        }
        i12 = i217 | i11;
        if ((i7 & 306783379) == 306783378) {
            z4 = true;
        } else {
            z4 = true;
        }
        if (ra3Var.R(i7 & 1, z4)) {
            ra3Var.W();
            i15 = i3 & 1;
            lo8Var = wk1.a;
            if (i15 != 0) {
                if (i23 != 0) {
                    h44Var4 = h44.b;
                } else {
                    h44Var4 = h44Var2;
                }
                if (i24 != 0) {
                    z3 = false;
                }
                if (z3) {
                    i16 = 1;
                } else {
                    i16 = Integer.MAX_VALUE;
                }
                int i218 = i7 & (-1879048193);
                b66 b66Var12 = k6a.e0;
                if (i9 != 0) {
                    objO = ra3Var.O();
                    if (objO == lo8Var) {
                        objO = new zl(14);
                        ra3Var.k0(objO);
                    }
                    z83Var5 = (z83) objO;
                } else {
                    z83Var5 = z83Var3;
                }
                z83Var6 = z83Var5;
                i17 = i16;
                z7 = true;
                i18 = 1;
                i19 = i218;
                b66Var3 = b66Var12;
                h44Var2 = h44Var4;
            } else {
                if (i23 != 0) {
                    h44Var4 = h44.b;
                } else {
                    h44Var4 = h44Var2;
                }
                if (i24 != 0) {
                    z3 = false;
                }
                if (z3) {
                    i16 = 1;
                } else {
                    i16 = Integer.MAX_VALUE;
                }
                int i219 = i7 & (-1879048193);
                b66 b66Var13 = k6a.e0;
                if (i9 != 0) {
                    objO = ra3Var.O();
                    if (objO == lo8Var) {
                        objO = new zl(14);
                        ra3Var.k0(objO);
                    }
                    z83Var5 = (z83) objO;
                } else {
                    z83Var5 = z83Var3;
                }
                z83Var6 = z83Var5;
                i17 = i16;
                z7 = true;
                i18 = 1;
                i19 = i219;
                b66Var3 = b66Var13;
                h44Var2 = h44Var4;
            }
            z8 = z3;
            ra3Var.q();
            qt3 qt3VarA4 = j44Var.a(z8);
            boolean z14 = !z8;
            if (z8) {
                i20 = 1;
            } else {
                i20 = i18;
            }
            if (z8) {
                i21 = 1;
            } else {
                i21 = i17;
            }
            b66 b66Var14 = b66Var3;
            if ((i19 & 14) == 4) {
                z9 = true;
            } else {
                z9 = false;
            }
            z10 = z9 | ((i19 & 112) == 32);
            objO2 = ra3Var.O();
            if (z10) {
                objO2 = new n(13, ac7Var, z83Var);
                ra3Var.k0(objO2);
            } else {
                objO2 = new n(13, ac7Var, z83Var);
                ra3Var.k0(objO2);
            }
            int i2110 = i12 << 9;
            u59.a(ac7Var, (z83) objO2, lu4Var, hd7Var, b66Var14, z83Var6, null, ex6Var, z14, i21, i20, qt3VarA4, h44Var2, z7, ij1Var, ra3Var, (i19 & 910) | ((i19 >> 6) & 7168) | 24576 | (458752 & i2110) | 1572864 | (i2110 & 29360128), ((i19 >> 15) & 896) | 224256);
            b66Var2 = b66Var14;
            h44Var3 = h44Var2;
            z5 = z7;
            z6 = z8;
            i13 = i17;
            i14 = i18;
            z83Var4 = z83Var6;
        } else {
            ra3Var.U();
            z5 = z;
            i13 = i;
            b66Var2 = b66Var;
            h44Var3 = h44Var2;
            z6 = z3;
            z83Var4 = z83Var3;
            i14 = i2;
        }
        m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new n93() { // from class: c20
                @Override // defpackage.n93
                public final Object k(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iJ = hv9.j(i3 | 1);
                    int iJ2 = hv9.j(i4);
                    e20.a(ac7Var, z83Var, lu4Var, z5, hd7Var, j44Var, h44Var3, z6, i13, i14, b66Var2, z83Var4, ex6Var, ij1Var, (ra3) obj, iJ, iJ2, i5);
                    return mm7.a;
                }
            };
        }
    }

    /* JADX WARN: Failed to calculate best type for var: r17v11 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r17v11 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r1v14 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v14 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r25v2 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r25v2 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r26v8 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r26v8 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r46v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r46v0 ??, new type: ra3
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r47v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r47v0 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r48v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r48v0 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r4v15 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v15 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r4v2 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v2 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r6v22 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r6v22 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r9v12 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v12 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r9v13 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v13 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r9v6 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v6 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r9v8 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v8 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to set immutable type for var: r46v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r46v0 ??, new type: ra3
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:73)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setImmutableType(TypeInferenceVisitor.java:111)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:102)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:102)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 6 more
     */
    /* JADX WARN: Failed to set immutable type for var: r47v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r47v0 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:73)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setImmutableType(TypeInferenceVisitor.java:111)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:102)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:102)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 6 more
     */
    /* JADX WARN: Failed to set immutable type for var: r48v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r48v0 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:73)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setImmutableType(TypeInferenceVisitor.java:111)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:102)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:102)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 6 more
     */
    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r6v1 ??, new type: int
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
        	... 5 more
        */
    public static final void b(java.lang.String r31, defpackage.z83 r32, defpackage.lu4 r33, boolean r34, defpackage.hd7 r35, defpackage.j44 r36, defpackage.h44 r37, boolean r38, int r39, int r40, defpackage.b66 r41, defpackage.z83 r42, defpackage.nx4 r43, defpackage.ex6 r44, defpackage.ij1 r45, defpackage.ra3 r46, int r47, int r48, int r49) {
        /*
            Method dump skipped, instruction units count: 822
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e20.b(java.lang.String, z83, lu4, boolean, hd7, j44, h44, boolean, int, int, b66, z83, nx4, ex6, ij1, ra3, int, int, int):void");
    }
}
