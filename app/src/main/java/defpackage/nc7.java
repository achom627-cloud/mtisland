package defpackage;

import com.pryshedko.mtisland.utils.shizuku.ShadeBlockUserService;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class nc7 {
    public static final ql1 a = new ql1(new cm6(13));

    public static final void a(hd7 hd7Var, ij1 ij1Var, ra3 ra3Var, int i) {
        ra3Var.c0(15327438);
        int i2 = (ra3Var.f(hd7Var) ? 4 : 2) | i | (ra3Var.h(ij1Var) ? 32 : 16);
        if (ra3Var.R(i2 & 1, (i2 & 19) != 18)) {
            ql1 ql1Var = a;
            e39.a(ql1Var.a(((hd7) ra3Var.j(ql1Var)).d(hd7Var)), ij1Var, ra3Var, (i2 & 112) | 8);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new ds6(i, hd7Var, ij1Var, 6);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0130  */
    /* JADX WARN: Code duplicated, block: B:104:0x0137  */
    /* JADX WARN: Code duplicated, block: B:105:0x013e  */
    /* JADX WARN: Code duplicated, block: B:107:0x0142  */
    /* JADX WARN: Code duplicated, block: B:109:0x014c  */
    /* JADX WARN: Code duplicated, block: B:110:0x014f  */
    /* JADX WARN: Code duplicated, block: B:112:0x0154  */
    /* JADX WARN: Code duplicated, block: B:115:0x015e  */
    /* JADX WARN: Code duplicated, block: B:117:0x0167  */
    /* JADX WARN: Code duplicated, block: B:119:0x016d  */
    /* JADX WARN: Code duplicated, block: B:121:0x0173  */
    /* JADX WARN: Code duplicated, block: B:122:0x0176  */
    /* JADX WARN: Code duplicated, block: B:126:0x017f  */
    /* JADX WARN: Code duplicated, block: B:128:0x0184  */
    /* JADX WARN: Code duplicated, block: B:130:0x0188  */
    /* JADX WARN: Code duplicated, block: B:132:0x0190  */
    /* JADX WARN: Code duplicated, block: B:133:0x0193  */
    /* JADX WARN: Code duplicated, block: B:137:0x019d  */
    /* JADX WARN: Code duplicated, block: B:138:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:140:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:142:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:144:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:147:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:149:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:151:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:153:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:157:0x01df  */
    /* JADX WARN: Code duplicated, block: B:158:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:160:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:162:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:163:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:167:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:168:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:170:0x0204  */
    /* JADX WARN: Code duplicated, block: B:172:0x020a  */
    /* JADX WARN: Code duplicated, block: B:176:0x0212  */
    /* JADX WARN: Code duplicated, block: B:178:0x0218  */
    /* JADX WARN: Code duplicated, block: B:182:0x0223  */
    /* JADX WARN: Code duplicated, block: B:185:0x0232  */
    /* JADX WARN: Code duplicated, block: B:189:0x023f  */
    /* JADX WARN: Code duplicated, block: B:192:0x0249  */
    /* JADX WARN: Code duplicated, block: B:194:0x0253  */
    /* JADX WARN: Code duplicated, block: B:201:0x0278 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:202:0x027a  */
    /* JADX WARN: Code duplicated, block: B:204:0x027f  */
    /* JADX WARN: Code duplicated, block: B:205:0x0282  */
    /* JADX WARN: Code duplicated, block: B:207:0x0286  */
    /* JADX WARN: Code duplicated, block: B:209:0x0289  */
    /* JADX WARN: Code duplicated, block: B:210:0x028c  */
    /* JADX WARN: Code duplicated, block: B:212:0x028f  */
    /* JADX WARN: Code duplicated, block: B:214:0x0292  */
    /* JADX WARN: Code duplicated, block: B:215:0x0294  */
    /* JADX WARN: Code duplicated, block: B:217:0x0298  */
    /* JADX WARN: Code duplicated, block: B:218:0x029b  */
    /* JADX WARN: Code duplicated, block: B:220:0x029f  */
    /* JADX WARN: Code duplicated, block: B:221:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:223:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:224:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:226:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:228:0x02b1  */
    /* JADX WARN: Code duplicated, block: B:229:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:231:0x02b8  */
    /* JADX WARN: Code duplicated, block: B:232:0x02bc  */
    /* JADX WARN: Code duplicated, block: B:235:0x02c1  */
    /* JADX WARN: Code duplicated, block: B:238:0x02c7  */
    /* JADX WARN: Code duplicated, block: B:23:0x0041  */
    /* JADX WARN: Code duplicated, block: B:240:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:243:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:244:0x02ed  */
    /* JADX WARN: Code duplicated, block: B:246:0x02fb  */
    /* JADX WARN: Code duplicated, block: B:247:0x0300  */
    /* JADX WARN: Code duplicated, block: B:24:0x0046  */
    /* JADX WARN: Code duplicated, block: B:251:0x0318  */
    /* JADX WARN: Code duplicated, block: B:253:0x038a  */
    /* JADX WARN: Code duplicated, block: B:256:0x03aa  */
    /* JADX WARN: Code duplicated, block: B:258:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x004c  */
    /* JADX WARN: Code duplicated, block: B:28:0x0052  */
    /* JADX WARN: Code duplicated, block: B:29:0x0055  */
    /* JADX WARN: Code duplicated, block: B:33:0x0061  */
    /* JADX WARN: Code duplicated, block: B:35:0x0066  */
    /* JADX WARN: Code duplicated, block: B:37:0x006a  */
    /* JADX WARN: Code duplicated, block: B:39:0x0072  */
    /* JADX WARN: Code duplicated, block: B:40:0x0075  */
    /* JADX WARN: Code duplicated, block: B:44:0x0081  */
    /* JADX WARN: Code duplicated, block: B:45:0x0086  */
    /* JADX WARN: Code duplicated, block: B:47:0x008c  */
    /* JADX WARN: Code duplicated, block: B:49:0x0092  */
    /* JADX WARN: Code duplicated, block: B:50:0x0095  */
    /* JADX WARN: Code duplicated, block: B:54:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:55:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:57:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:59:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:60:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:64:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:65:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:67:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:69:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:70:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:74:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:75:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:77:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:79:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:80:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:84:0x0102  */
    /* JADX WARN: Code duplicated, block: B:85:0x0107  */
    /* JADX WARN: Code duplicated, block: B:87:0x010d  */
    /* JADX WARN: Code duplicated, block: B:89:0x0113  */
    /* JADX WARN: Code duplicated, block: B:90:0x0116  */
    /* JADX WARN: Code duplicated, block: B:94:0x011f  */
    /* JADX WARN: Code duplicated, block: B:95:0x0122  */
    /* JADX WARN: Code duplicated, block: B:97:0x0126  */
    /* JADX WARN: Code duplicated, block: B:99:0x012d  */
    public static final void b(final String str, lu4 lu4Var, long j, vv vvVar, long j2, n63 n63Var, n53 n53Var, long j3, z87 z87Var, long j4, int i, boolean z, int i2, int i3, hd7 hd7Var, ra3 ra3Var, final int i4, final int i5, final int i6) {
        int i7;
        lu4 lu4Var2;
        int i8;
        int i9;
        int i10;
        vv vvVar2;
        int i11;
        int i12;
        long j5;
        int i13;
        int i14;
        int i15;
        n63 n63Var2;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        int i30;
        int i31;
        int i32;
        int i33;
        int i34;
        int i35;
        int i36;
        int i37;
        int i38;
        boolean z2;
        final long j6;
        final z87 z87Var2;
        final boolean z3;
        final int i39;
        final int i40;
        final hd7 hd7Var2;
        final lu4 lu4Var3;
        final long j7;
        final n63 n63Var3;
        final long j8;
        final long j9;
        final int i41;
        final vv vvVar3;
        final n53 n53Var2;
        m16 m16VarT;
        long j10;
        long j11;
        n53 n53Var3;
        long j12;
        z87 z87Var3;
        long j13;
        boolean z4;
        int i42;
        int i43;
        hd7 hd7Var3;
        z87 z87Var4;
        long jB;
        ra3Var.c0(1809465675);
        if ((i4 & 6) == 0) {
            i7 = (ra3Var.f(str) ? 4 : 2) | i4;
        } else {
            i7 = i4;
        }
        int i44 = i6 & 2;
        if (i44 == 0) {
            if ((i4 & 48) == 0) {
                lu4Var2 = lu4Var;
                i7 |= ra3Var.f(lu4Var2) ? 32 : 16;
            }
            i8 = i6 & 4;
            if (i8 != 0) {
                i7 |= 384;
            } else if ((i4 & 384) == 0) {
                if (ra3Var.e(j)) {
                    i9 = 256;
                } else {
                    i9 = 128;
                }
                i7 |= i9;
            }
            i10 = i6 & 8;
            if (i10 != 0) {
                if ((i4 & 3072) == 0) {
                    vvVar2 = vvVar;
                    if (ra3Var.h(vvVar2)) {
                        i11 = 2048;
                    } else {
                        i11 = 1024;
                    }
                    i7 |= i11;
                }
                i12 = i6 & 16;
                if (i12 != 0) {
                    i7 |= 24576;
                    j5 = j2;
                } else {
                    j5 = j2;
                    if ((i4 & 24576) == 0) {
                        if (ra3Var.e(j5)) {
                            i13 = 16384;
                        } else {
                            i13 = 8192;
                        }
                        i7 |= i13;
                    }
                }
                if ((i6 & 32) != 0) {
                    i7 |= 196608;
                } else if ((i4 & 196608) == 0) {
                    if (ra3Var.f(null)) {
                        i14 = 131072;
                    } else {
                        i14 = 65536;
                    }
                    i7 |= i14;
                }
                i15 = i6 & 64;
                if (i15 != 0) {
                    i7 |= 1572864;
                    n63Var2 = n63Var;
                } else {
                    n63Var2 = n63Var;
                    if ((i4 & 1572864) == 0) {
                        if (ra3Var.f(n63Var2)) {
                            i16 = 1048576;
                        } else {
                            i16 = 524288;
                        }
                        i7 |= i16;
                    }
                }
                i17 = i6 & 128;
                i18 = 4194304;
                if (i17 != 0) {
                    i7 |= 12582912;
                } else if ((i4 & 12582912) == 0) {
                    if (ra3Var.f(n53Var)) {
                        i19 = 8388608;
                    } else {
                        i19 = 4194304;
                    }
                    i7 |= i19;
                }
                i20 = i6 & 256;
                if (i20 != 0) {
                    i7 |= 100663296;
                } else if ((i4 & 100663296) == 0) {
                    if (ra3Var.e(j3)) {
                        i21 = 67108864;
                    } else {
                        i21 = 33554432;
                    }
                    i7 |= i21;
                }
                if ((i6 & 512) != 0) {
                    i7 |= 805306368;
                } else if ((i4 & 805306368) == 0) {
                    if (ra3Var.f(null)) {
                        i22 = 536870912;
                    } else {
                        i22 = 268435456;
                    }
                    i7 |= i22;
                }
                i23 = i6 & 1024;
                if (i23 != 0) {
                    i24 = i5 | 6;
                } else if ((i5 & 6) == 0) {
                    if (ra3Var.f(z87Var)) {
                        i25 = 4;
                    } else {
                        i25 = 2;
                    }
                    i24 = i5 | i25;
                } else {
                    i24 = i5;
                }
                i26 = i6 & 2048;
                if (i26 != 0) {
                    i24 |= 48;
                } else if ((i5 & 48) == 0) {
                    if (ra3Var.e(j4)) {
                        i27 = 32;
                    } else {
                        i27 = 16;
                    }
                    i24 |= i27;
                }
                i28 = i24;
                i29 = i6 & 4096;
                if (i29 != 0) {
                    if ((i5 & 384) == 0) {
                        i30 = i;
                        if (ra3Var.d(i30)) {
                            i31 = 256;
                        } else {
                            i31 = 128;
                        }
                        i28 |= i31;
                    }
                    i32 = i6 & 8192;
                    if (i32 != 0) {
                        i34 = i28 | 3072;
                    } else {
                        i33 = i28;
                        if ((i5 & 3072) == 0) {
                            i34 = i33 | (ra3Var.g(z) ? 2048 : 1024);
                        } else {
                            i34 = i33;
                        }
                    }
                    i35 = i6 & 16384;
                    if (i35 != 0) {
                        i36 = i34;
                        if ((i5 & 24576) == 0) {
                            i36 |= ra3Var.d(i2) ? 16384 : 8192;
                        }
                        i37 = i6 & 32768;
                        if (i37 != 0) {
                            i36 |= 196608;
                        } else if ((i5 & 196608) == 0) {
                            if (ra3Var.d(i3)) {
                                i38 = 131072;
                            } else {
                                i38 = 65536;
                            }
                            i36 |= i38;
                        }
                        if ((i6 & ShadeBlockUserService.DISABLE_EXPAND) != 0) {
                            i36 |= 1572864;
                        } else if ((i5 & 1572864) == 0) {
                            i36 |= ra3Var.h(null) ? 1048576 : 524288;
                        }
                        if ((i5 & 12582912) != 0) {
                            if ((i6 & 131072) == 0 && ra3Var.f(hd7Var)) {
                                i18 = 8388608;
                            }
                            i36 |= i18;
                        }
                        if ((i7 & 306783379) == 306783378 || (i36 & 4793491) != 4793490) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (ra3Var.R(i7 & 1, z2)) {
                            ra3Var.W();
                            if ((i4 & 1) != 0 || ra3Var.A()) {
                                if (i44 != 0) {
                                    lu4Var2 = iu4.b;
                                }
                                if (i8 != 0) {
                                    j10 = ef1.j;
                                } else {
                                    j10 = j;
                                }
                                if (i10 != 0) {
                                    vvVar2 = null;
                                }
                                if (i12 != 0) {
                                    j11 = kd7.c;
                                } else {
                                    j11 = j5;
                                }
                                if (i15 != 0) {
                                    n63Var2 = null;
                                }
                                if (i17 != 0) {
                                    n53Var3 = null;
                                } else {
                                    n53Var3 = n53Var;
                                }
                                if (i20 != 0) {
                                    j12 = kd7.c;
                                } else {
                                    j12 = j3;
                                }
                                if (i23 != 0) {
                                    z87Var3 = null;
                                } else {
                                    z87Var3 = z87Var;
                                }
                                if (i26 != 0) {
                                    j13 = kd7.c;
                                } else {
                                    j13 = j4;
                                }
                                if (i29 != 0) {
                                    i30 = 1;
                                }
                                if (i32 != 0) {
                                    z4 = true;
                                } else {
                                    z4 = z;
                                }
                                if (i35 != 0) {
                                    i42 = Integer.MAX_VALUE;
                                } else {
                                    i42 = i2;
                                }
                                i43 = i37 == 0 ? i3 : 1;
                                if ((i6 & 131072) != 0) {
                                    hd7Var3 = (hd7) ra3Var.j(a);
                                    i36 &= -29360129;
                                } else {
                                    hd7Var3 = hd7Var;
                                }
                                z87Var4 = z87Var3;
                            } else {
                                ra3Var.U();
                                if ((i6 & 131072) != 0) {
                                    i36 &= -29360129;
                                }
                                j10 = j;
                                n53Var3 = n53Var;
                                j12 = j3;
                                z87Var4 = z87Var;
                                j13 = j4;
                                z4 = z;
                                i42 = i2;
                                i43 = i3;
                                hd7Var3 = hd7Var;
                                j11 = j5;
                            }
                            ra3Var.q();
                            ra3Var.a0(-565217490);
                            if (j10 != 16) {
                                i42 = i42;
                                i30 = i30;
                                jB = j10;
                            } else {
                                ra3Var.a0(-565216717);
                                jB = hd7Var3.b();
                                if (jB != 16) {
                                    jB = ((ef1) ra3Var.j(ao1.a)).a;
                                }
                                ra3Var.p(false);
                            }
                            ra3Var.p(false);
                            n53 n53Var4 = n53Var3;
                            int i45 = i36 << 6;
                            int i46 = i30;
                            int i47 = i42;
                            i5a.a(str, lu4Var2, hd7.e(hd7Var3, jB, j11, n63Var2, n53Var4, j12, z87Var4 != null ? z87Var4.a : 0, j13, 16609104), i46, z4, i47, i43, vvVar2, ra3Var, (i7 & 126) | ((i36 >> 9) & 7168) | (57344 & i45) | (458752 & i45) | (3670016 & i45) | (i45 & 29360128) | ((i7 << 18) & 1879048192), 256);
                            i39 = i47;
                            z3 = z4;
                            hd7Var2 = hd7Var3;
                            j7 = j11;
                            n63Var3 = n63Var2;
                            j9 = j13;
                            i40 = i43;
                            z87Var2 = z87Var4;
                            i41 = i46;
                            vvVar3 = vvVar2;
                            lu4Var3 = lu4Var2;
                            j8 = j12;
                            n53Var2 = n53Var4;
                            j6 = j10;
                        } else {
                            ra3Var.U();
                            j6 = j;
                            z87Var2 = z87Var;
                            z3 = z;
                            i39 = i2;
                            i40 = i3;
                            hd7Var2 = hd7Var;
                            lu4Var3 = lu4Var2;
                            j7 = j5;
                            n63Var3 = n63Var2;
                            j8 = j3;
                            j9 = j4;
                            i41 = i30;
                            vvVar3 = vvVar2;
                            n53Var2 = n53Var;
                        }
                        m16VarT = ra3Var.t();
                        if (m16VarT != null) {
                            m16VarT.d = new n93() { // from class: mc7
                                @Override // defpackage.n93
                                public final Object k(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    int iJ = hv9.j(i4 | 1);
                                    int iJ2 = hv9.j(i5);
                                    nc7.b(str, lu4Var3, j6, vvVar3, j7, n63Var3, n53Var2, j8, z87Var2, j9, i41, z3, i39, i40, hd7Var2, (ra3) obj, iJ, iJ2, i6);
                                    return mm7.a;
                                }
                            };
                        }
                    }
                    i36 = i34 | 24576;
                    i37 = i6 & 32768;
                    if (i37 != 0) {
                        i36 |= 196608;
                    } else if ((i5 & 196608) == 0) {
                        if (ra3Var.d(i3)) {
                            i38 = 131072;
                        } else {
                            i38 = 65536;
                        }
                        i36 |= i38;
                    }
                    if ((i6 & ShadeBlockUserService.DISABLE_EXPAND) != 0) {
                        i36 |= 1572864;
                    } else if ((i5 & 1572864) == 0) {
                        i36 |= ra3Var.h(null) ? 1048576 : 524288;
                    }
                    if ((i5 & 12582912) != 0) {
                        if ((i6 & 131072) == 0) {
                            i18 = 8388608;
                        }
                        i36 |= i18;
                    }
                    if ((i7 & 306783379) == 306783378) {
                        z2 = true;
                    } else {
                        z2 = true;
                    }
                    if (ra3Var.R(i7 & 1, z2)) {
                        ra3Var.W();
                        if ((i4 & 1) != 0) {
                            if (i44 != 0) {
                                lu4Var2 = iu4.b;
                            }
                            if (i8 != 0) {
                                j10 = ef1.j;
                            } else {
                                j10 = j;
                            }
                            if (i10 != 0) {
                                vvVar2 = null;
                            }
                            if (i12 != 0) {
                                j11 = kd7.c;
                            } else {
                                j11 = j5;
                            }
                            if (i15 != 0) {
                                n63Var2 = null;
                            }
                            if (i17 != 0) {
                                n53Var3 = null;
                            } else {
                                n53Var3 = n53Var;
                            }
                            if (i20 != 0) {
                                j12 = kd7.c;
                            } else {
                                j12 = j3;
                            }
                            if (i23 != 0) {
                                z87Var3 = null;
                            } else {
                                z87Var3 = z87Var;
                            }
                            if (i26 != 0) {
                                j13 = kd7.c;
                            } else {
                                j13 = j4;
                            }
                            if (i29 != 0) {
                                i30 = 1;
                            }
                            if (i32 != 0) {
                                z4 = true;
                            } else {
                                z4 = z;
                            }
                            if (i35 != 0) {
                                i42 = Integer.MAX_VALUE;
                            } else {
                                i42 = i2;
                            }
                            if (i37 == 0) {
                            }
                            if ((i6 & 131072) != 0) {
                                hd7Var3 = (hd7) ra3Var.j(a);
                                i36 &= -29360129;
                            } else {
                                hd7Var3 = hd7Var;
                            }
                            z87Var4 = z87Var3;
                        } else {
                            if (i44 != 0) {
                                lu4Var2 = iu4.b;
                            }
                            if (i8 != 0) {
                                j10 = ef1.j;
                            } else {
                                j10 = j;
                            }
                            if (i10 != 0) {
                                vvVar2 = null;
                            }
                            if (i12 != 0) {
                                j11 = kd7.c;
                            } else {
                                j11 = j5;
                            }
                            if (i15 != 0) {
                                n63Var2 = null;
                            }
                            if (i17 != 0) {
                                n53Var3 = null;
                            } else {
                                n53Var3 = n53Var;
                            }
                            if (i20 != 0) {
                                j12 = kd7.c;
                            } else {
                                j12 = j3;
                            }
                            if (i23 != 0) {
                                z87Var3 = null;
                            } else {
                                z87Var3 = z87Var;
                            }
                            if (i26 != 0) {
                                j13 = kd7.c;
                            } else {
                                j13 = j4;
                            }
                            if (i29 != 0) {
                                i30 = 1;
                            }
                            if (i32 != 0) {
                                z4 = true;
                            } else {
                                z4 = z;
                            }
                            if (i35 != 0) {
                                i42 = Integer.MAX_VALUE;
                            } else {
                                i42 = i2;
                            }
                            if (i37 == 0) {
                            }
                            if ((i6 & 131072) != 0) {
                                hd7Var3 = (hd7) ra3Var.j(a);
                                i36 &= -29360129;
                            } else {
                                hd7Var3 = hd7Var;
                            }
                            z87Var4 = z87Var3;
                        }
                        ra3Var.q();
                        ra3Var.a0(-565217490);
                        if (j10 != 16) {
                            i42 = i42;
                            i30 = i30;
                            jB = j10;
                        } else {
                            ra3Var.a0(-565216717);
                            jB = hd7Var3.b();
                            if (jB != 16) {
                                jB = ((ef1) ra3Var.j(ao1.a)).a;
                            }
                            ra3Var.p(false);
                        }
                        ra3Var.p(false);
                        n53 n53Var5 = n53Var3;
                        int i48 = i36 << 6;
                        int i49 = i30;
                        int i410 = i42;
                        i5a.a(str, lu4Var2, hd7.e(hd7Var3, jB, j11, n63Var2, n53Var5, j12, z87Var4 != null ? z87Var4.a : 0, j13, 16609104), i49, z4, i410, i43, vvVar2, ra3Var, (i7 & 126) | ((i36 >> 9) & 7168) | (57344 & i48) | (458752 & i48) | (3670016 & i48) | (i48 & 29360128) | ((i7 << 18) & 1879048192), 256);
                        i39 = i410;
                        z3 = z4;
                        hd7Var2 = hd7Var3;
                        j7 = j11;
                        n63Var3 = n63Var2;
                        j9 = j13;
                        i40 = i43;
                        z87Var2 = z87Var4;
                        i41 = i49;
                        vvVar3 = vvVar2;
                        lu4Var3 = lu4Var2;
                        j8 = j12;
                        n53Var2 = n53Var5;
                        j6 = j10;
                    } else {
                        ra3Var.U();
                        j6 = j;
                        z87Var2 = z87Var;
                        z3 = z;
                        i39 = i2;
                        i40 = i3;
                        hd7Var2 = hd7Var;
                        lu4Var3 = lu4Var2;
                        j7 = j5;
                        n63Var3 = n63Var2;
                        j8 = j3;
                        j9 = j4;
                        i41 = i30;
                        vvVar3 = vvVar2;
                        n53Var2 = n53Var;
                    }
                    m16VarT = ra3Var.t();
                    if (m16VarT != null) {
                        m16VarT.d = new n93() { // from class: mc7
                            @Override // defpackage.n93
                            public final Object k(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iJ = hv9.j(i4 | 1);
                                int iJ2 = hv9.j(i5);
                                nc7.b(str, lu4Var3, j6, vvVar3, j7, n63Var3, n53Var2, j8, z87Var2, j9, i41, z3, i39, i40, hd7Var2, (ra3) obj, iJ, iJ2, i6);
                                return mm7.a;
                            }
                        };
                    }
                }
                i28 |= 384;
                i30 = i;
                i32 = i6 & 8192;
                if (i32 != 0) {
                    i34 = i28 | 3072;
                } else {
                    i33 = i28;
                    if ((i5 & 3072) == 0) {
                        i34 = i33 | (ra3Var.g(z) ? 2048 : 1024);
                    } else {
                        i34 = i33;
                    }
                }
                i35 = i6 & 16384;
                if (i35 != 0) {
                    i36 = i34;
                    if ((i5 & 24576) == 0) {
                        i36 |= ra3Var.d(i2) ? 16384 : 8192;
                    }
                    i37 = i6 & 32768;
                    if (i37 != 0) {
                        i36 |= 196608;
                    } else if ((i5 & 196608) == 0) {
                        if (ra3Var.d(i3)) {
                            i38 = 131072;
                        } else {
                            i38 = 65536;
                        }
                        i36 |= i38;
                    }
                    if ((i6 & ShadeBlockUserService.DISABLE_EXPAND) != 0) {
                        i36 |= 1572864;
                    } else if ((i5 & 1572864) == 0) {
                        i36 |= ra3Var.h(null) ? 1048576 : 524288;
                    }
                    if ((i5 & 12582912) != 0) {
                        if ((i6 & 131072) == 0) {
                            i18 = 8388608;
                        }
                        i36 |= i18;
                    }
                    if ((i7 & 306783379) == 306783378) {
                        z2 = true;
                    } else {
                        z2 = true;
                    }
                    if (ra3Var.R(i7 & 1, z2)) {
                        ra3Var.W();
                        if ((i4 & 1) != 0) {
                            if (i44 != 0) {
                                lu4Var2 = iu4.b;
                            }
                            if (i8 != 0) {
                                j10 = ef1.j;
                            } else {
                                j10 = j;
                            }
                            if (i10 != 0) {
                                vvVar2 = null;
                            }
                            if (i12 != 0) {
                                j11 = kd7.c;
                            } else {
                                j11 = j5;
                            }
                            if (i15 != 0) {
                                n63Var2 = null;
                            }
                            if (i17 != 0) {
                                n53Var3 = null;
                            } else {
                                n53Var3 = n53Var;
                            }
                            if (i20 != 0) {
                                j12 = kd7.c;
                            } else {
                                j12 = j3;
                            }
                            if (i23 != 0) {
                                z87Var3 = null;
                            } else {
                                z87Var3 = z87Var;
                            }
                            if (i26 != 0) {
                                j13 = kd7.c;
                            } else {
                                j13 = j4;
                            }
                            if (i29 != 0) {
                                i30 = 1;
                            }
                            if (i32 != 0) {
                                z4 = true;
                            } else {
                                z4 = z;
                            }
                            if (i35 != 0) {
                                i42 = Integer.MAX_VALUE;
                            } else {
                                i42 = i2;
                            }
                            if (i37 == 0) {
                            }
                            if ((i6 & 131072) != 0) {
                                hd7Var3 = (hd7) ra3Var.j(a);
                                i36 &= -29360129;
                            } else {
                                hd7Var3 = hd7Var;
                            }
                            z87Var4 = z87Var3;
                        } else {
                            if (i44 != 0) {
                                lu4Var2 = iu4.b;
                            }
                            if (i8 != 0) {
                                j10 = ef1.j;
                            } else {
                                j10 = j;
                            }
                            if (i10 != 0) {
                                vvVar2 = null;
                            }
                            if (i12 != 0) {
                                j11 = kd7.c;
                            } else {
                                j11 = j5;
                            }
                            if (i15 != 0) {
                                n63Var2 = null;
                            }
                            if (i17 != 0) {
                                n53Var3 = null;
                            } else {
                                n53Var3 = n53Var;
                            }
                            if (i20 != 0) {
                                j12 = kd7.c;
                            } else {
                                j12 = j3;
                            }
                            if (i23 != 0) {
                                z87Var3 = null;
                            } else {
                                z87Var3 = z87Var;
                            }
                            if (i26 != 0) {
                                j13 = kd7.c;
                            } else {
                                j13 = j4;
                            }
                            if (i29 != 0) {
                                i30 = 1;
                            }
                            if (i32 != 0) {
                                z4 = true;
                            } else {
                                z4 = z;
                            }
                            if (i35 != 0) {
                                i42 = Integer.MAX_VALUE;
                            } else {
                                i42 = i2;
                            }
                            if (i37 == 0) {
                            }
                            if ((i6 & 131072) != 0) {
                                hd7Var3 = (hd7) ra3Var.j(a);
                                i36 &= -29360129;
                            } else {
                                hd7Var3 = hd7Var;
                            }
                            z87Var4 = z87Var3;
                        }
                        ra3Var.q();
                        ra3Var.a0(-565217490);
                        if (j10 != 16) {
                            i42 = i42;
                            i30 = i30;
                            jB = j10;
                        } else {
                            ra3Var.a0(-565216717);
                            jB = hd7Var3.b();
                            if (jB != 16) {
                                jB = ((ef1) ra3Var.j(ao1.a)).a;
                            }
                            ra3Var.p(false);
                        }
                        ra3Var.p(false);
                        n53 n53Var6 = n53Var3;
                        int i411 = i36 << 6;
                        int i412 = i30;
                        int i413 = i42;
                        i5a.a(str, lu4Var2, hd7.e(hd7Var3, jB, j11, n63Var2, n53Var6, j12, z87Var4 != null ? z87Var4.a : 0, j13, 16609104), i412, z4, i413, i43, vvVar2, ra3Var, (i7 & 126) | ((i36 >> 9) & 7168) | (57344 & i411) | (458752 & i411) | (3670016 & i411) | (i411 & 29360128) | ((i7 << 18) & 1879048192), 256);
                        i39 = i413;
                        z3 = z4;
                        hd7Var2 = hd7Var3;
                        j7 = j11;
                        n63Var3 = n63Var2;
                        j9 = j13;
                        i40 = i43;
                        z87Var2 = z87Var4;
                        i41 = i412;
                        vvVar3 = vvVar2;
                        lu4Var3 = lu4Var2;
                        j8 = j12;
                        n53Var2 = n53Var6;
                        j6 = j10;
                    } else {
                        ra3Var.U();
                        j6 = j;
                        z87Var2 = z87Var;
                        z3 = z;
                        i39 = i2;
                        i40 = i3;
                        hd7Var2 = hd7Var;
                        lu4Var3 = lu4Var2;
                        j7 = j5;
                        n63Var3 = n63Var2;
                        j8 = j3;
                        j9 = j4;
                        i41 = i30;
                        vvVar3 = vvVar2;
                        n53Var2 = n53Var;
                    }
                    m16VarT = ra3Var.t();
                    if (m16VarT != null) {
                        m16VarT.d = new n93() { // from class: mc7
                            @Override // defpackage.n93
                            public final Object k(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iJ = hv9.j(i4 | 1);
                                int iJ2 = hv9.j(i5);
                                nc7.b(str, lu4Var3, j6, vvVar3, j7, n63Var3, n53Var2, j8, z87Var2, j9, i41, z3, i39, i40, hd7Var2, (ra3) obj, iJ, iJ2, i6);
                                return mm7.a;
                            }
                        };
                    }
                }
                i36 = i34 | 24576;
                i37 = i6 & 32768;
                if (i37 != 0) {
                    i36 |= 196608;
                } else if ((i5 & 196608) == 0) {
                    if (ra3Var.d(i3)) {
                        i38 = 131072;
                    } else {
                        i38 = 65536;
                    }
                    i36 |= i38;
                }
                if ((i6 & ShadeBlockUserService.DISABLE_EXPAND) != 0) {
                    i36 |= 1572864;
                } else if ((i5 & 1572864) == 0) {
                    i36 |= ra3Var.h(null) ? 1048576 : 524288;
                }
                if ((i5 & 12582912) != 0) {
                    if ((i6 & 131072) == 0) {
                        i18 = 8388608;
                    }
                    i36 |= i18;
                }
                if ((i7 & 306783379) == 306783378) {
                    z2 = true;
                } else {
                    z2 = true;
                }
                if (ra3Var.R(i7 & 1, z2)) {
                    ra3Var.W();
                    if ((i4 & 1) != 0) {
                        if (i44 != 0) {
                            lu4Var2 = iu4.b;
                        }
                        if (i8 != 0) {
                            j10 = ef1.j;
                        } else {
                            j10 = j;
                        }
                        if (i10 != 0) {
                            vvVar2 = null;
                        }
                        if (i12 != 0) {
                            j11 = kd7.c;
                        } else {
                            j11 = j5;
                        }
                        if (i15 != 0) {
                            n63Var2 = null;
                        }
                        if (i17 != 0) {
                            n53Var3 = null;
                        } else {
                            n53Var3 = n53Var;
                        }
                        if (i20 != 0) {
                            j12 = kd7.c;
                        } else {
                            j12 = j3;
                        }
                        if (i23 != 0) {
                            z87Var3 = null;
                        } else {
                            z87Var3 = z87Var;
                        }
                        if (i26 != 0) {
                            j13 = kd7.c;
                        } else {
                            j13 = j4;
                        }
                        if (i29 != 0) {
                            i30 = 1;
                        }
                        if (i32 != 0) {
                            z4 = true;
                        } else {
                            z4 = z;
                        }
                        if (i35 != 0) {
                            i42 = Integer.MAX_VALUE;
                        } else {
                            i42 = i2;
                        }
                        if (i37 == 0) {
                        }
                        if ((i6 & 131072) != 0) {
                            hd7Var3 = (hd7) ra3Var.j(a);
                            i36 &= -29360129;
                        } else {
                            hd7Var3 = hd7Var;
                        }
                        z87Var4 = z87Var3;
                    } else {
                        if (i44 != 0) {
                            lu4Var2 = iu4.b;
                        }
                        if (i8 != 0) {
                            j10 = ef1.j;
                        } else {
                            j10 = j;
                        }
                        if (i10 != 0) {
                            vvVar2 = null;
                        }
                        if (i12 != 0) {
                            j11 = kd7.c;
                        } else {
                            j11 = j5;
                        }
                        if (i15 != 0) {
                            n63Var2 = null;
                        }
                        if (i17 != 0) {
                            n53Var3 = null;
                        } else {
                            n53Var3 = n53Var;
                        }
                        if (i20 != 0) {
                            j12 = kd7.c;
                        } else {
                            j12 = j3;
                        }
                        if (i23 != 0) {
                            z87Var3 = null;
                        } else {
                            z87Var3 = z87Var;
                        }
                        if (i26 != 0) {
                            j13 = kd7.c;
                        } else {
                            j13 = j4;
                        }
                        if (i29 != 0) {
                            i30 = 1;
                        }
                        if (i32 != 0) {
                            z4 = true;
                        } else {
                            z4 = z;
                        }
                        if (i35 != 0) {
                            i42 = Integer.MAX_VALUE;
                        } else {
                            i42 = i2;
                        }
                        if (i37 == 0) {
                        }
                        if ((i6 & 131072) != 0) {
                            hd7Var3 = (hd7) ra3Var.j(a);
                            i36 &= -29360129;
                        } else {
                            hd7Var3 = hd7Var;
                        }
                        z87Var4 = z87Var3;
                    }
                    ra3Var.q();
                    ra3Var.a0(-565217490);
                    if (j10 != 16) {
                        i42 = i42;
                        i30 = i30;
                        jB = j10;
                    } else {
                        ra3Var.a0(-565216717);
                        jB = hd7Var3.b();
                        if (jB != 16) {
                            jB = ((ef1) ra3Var.j(ao1.a)).a;
                        }
                        ra3Var.p(false);
                    }
                    ra3Var.p(false);
                    n53 n53Var7 = n53Var3;
                    int i414 = i36 << 6;
                    int i415 = i30;
                    int i416 = i42;
                    i5a.a(str, lu4Var2, hd7.e(hd7Var3, jB, j11, n63Var2, n53Var7, j12, z87Var4 != null ? z87Var4.a : 0, j13, 16609104), i415, z4, i416, i43, vvVar2, ra3Var, (i7 & 126) | ((i36 >> 9) & 7168) | (57344 & i414) | (458752 & i414) | (3670016 & i414) | (i414 & 29360128) | ((i7 << 18) & 1879048192), 256);
                    i39 = i416;
                    z3 = z4;
                    hd7Var2 = hd7Var3;
                    j7 = j11;
                    n63Var3 = n63Var2;
                    j9 = j13;
                    i40 = i43;
                    z87Var2 = z87Var4;
                    i41 = i415;
                    vvVar3 = vvVar2;
                    lu4Var3 = lu4Var2;
                    j8 = j12;
                    n53Var2 = n53Var7;
                    j6 = j10;
                } else {
                    ra3Var.U();
                    j6 = j;
                    z87Var2 = z87Var;
                    z3 = z;
                    i39 = i2;
                    i40 = i3;
                    hd7Var2 = hd7Var;
                    lu4Var3 = lu4Var2;
                    j7 = j5;
                    n63Var3 = n63Var2;
                    j8 = j3;
                    j9 = j4;
                    i41 = i30;
                    vvVar3 = vvVar2;
                    n53Var2 = n53Var;
                }
                m16VarT = ra3Var.t();
                if (m16VarT != null) {
                    m16VarT.d = new n93() { // from class: mc7
                        @Override // defpackage.n93
                        public final Object k(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iJ = hv9.j(i4 | 1);
                            int iJ2 = hv9.j(i5);
                            nc7.b(str, lu4Var3, j6, vvVar3, j7, n63Var3, n53Var2, j8, z87Var2, j9, i41, z3, i39, i40, hd7Var2, (ra3) obj, iJ, iJ2, i6);
                            return mm7.a;
                        }
                    };
                }
            }
            i7 |= 3072;
            vvVar2 = vvVar;
            i12 = i6 & 16;
            if (i12 != 0) {
                i7 |= 24576;
                j5 = j2;
            } else {
                j5 = j2;
                if ((i4 & 24576) == 0) {
                    if (ra3Var.e(j5)) {
                        i13 = 16384;
                    } else {
                        i13 = 8192;
                    }
                    i7 |= i13;
                }
            }
            if ((i6 & 32) != 0) {
                i7 |= 196608;
            } else if ((i4 & 196608) == 0) {
                if (ra3Var.f(null)) {
                    i14 = 131072;
                } else {
                    i14 = 65536;
                }
                i7 |= i14;
            }
            i15 = i6 & 64;
            if (i15 != 0) {
                i7 |= 1572864;
                n63Var2 = n63Var;
            } else {
                n63Var2 = n63Var;
                if ((i4 & 1572864) == 0) {
                    if (ra3Var.f(n63Var2)) {
                        i16 = 1048576;
                    } else {
                        i16 = 524288;
                    }
                    i7 |= i16;
                }
            }
            i17 = i6 & 128;
            i18 = 4194304;
            if (i17 != 0) {
                i7 |= 12582912;
            } else if ((i4 & 12582912) == 0) {
                if (ra3Var.f(n53Var)) {
                    i19 = 8388608;
                } else {
                    i19 = 4194304;
                }
                i7 |= i19;
            }
            i20 = i6 & 256;
            if (i20 != 0) {
                i7 |= 100663296;
            } else if ((i4 & 100663296) == 0) {
                if (ra3Var.e(j3)) {
                    i21 = 67108864;
                } else {
                    i21 = 33554432;
                }
                i7 |= i21;
            }
            if ((i6 & 512) != 0) {
                i7 |= 805306368;
            } else if ((i4 & 805306368) == 0) {
                if (ra3Var.f(null)) {
                    i22 = 536870912;
                } else {
                    i22 = 268435456;
                }
                i7 |= i22;
            }
            i23 = i6 & 1024;
            if (i23 != 0) {
                i24 = i5 | 6;
            } else if ((i5 & 6) == 0) {
                if (ra3Var.f(z87Var)) {
                    i25 = 4;
                } else {
                    i25 = 2;
                }
                i24 = i5 | i25;
            } else {
                i24 = i5;
            }
            i26 = i6 & 2048;
            if (i26 != 0) {
                i24 |= 48;
            } else if ((i5 & 48) == 0) {
                if (ra3Var.e(j4)) {
                    i27 = 32;
                } else {
                    i27 = 16;
                }
                i24 |= i27;
            }
            i28 = i24;
            i29 = i6 & 4096;
            if (i29 != 0) {
                if ((i5 & 384) == 0) {
                    i30 = i;
                    if (ra3Var.d(i30)) {
                        i31 = 256;
                    } else {
                        i31 = 128;
                    }
                    i28 |= i31;
                }
                i32 = i6 & 8192;
                if (i32 != 0) {
                    i34 = i28 | 3072;
                } else {
                    i33 = i28;
                    if ((i5 & 3072) == 0) {
                        i34 = i33 | (ra3Var.g(z) ? 2048 : 1024);
                    } else {
                        i34 = i33;
                    }
                }
                i35 = i6 & 16384;
                if (i35 != 0) {
                    i36 = i34;
                    if ((i5 & 24576) == 0) {
                        i36 |= ra3Var.d(i2) ? 16384 : 8192;
                    }
                    i37 = i6 & 32768;
                    if (i37 != 0) {
                        i36 |= 196608;
                    } else if ((i5 & 196608) == 0) {
                        if (ra3Var.d(i3)) {
                            i38 = 131072;
                        } else {
                            i38 = 65536;
                        }
                        i36 |= i38;
                    }
                    if ((i6 & ShadeBlockUserService.DISABLE_EXPAND) != 0) {
                        i36 |= 1572864;
                    } else if ((i5 & 1572864) == 0) {
                        i36 |= ra3Var.h(null) ? 1048576 : 524288;
                    }
                    if ((i5 & 12582912) != 0) {
                        if ((i6 & 131072) == 0) {
                            i18 = 8388608;
                        }
                        i36 |= i18;
                    }
                    if ((i7 & 306783379) == 306783378) {
                        z2 = true;
                    } else {
                        z2 = true;
                    }
                    if (ra3Var.R(i7 & 1, z2)) {
                        ra3Var.W();
                        if ((i4 & 1) != 0) {
                            if (i44 != 0) {
                                lu4Var2 = iu4.b;
                            }
                            if (i8 != 0) {
                                j10 = ef1.j;
                            } else {
                                j10 = j;
                            }
                            if (i10 != 0) {
                                vvVar2 = null;
                            }
                            if (i12 != 0) {
                                j11 = kd7.c;
                            } else {
                                j11 = j5;
                            }
                            if (i15 != 0) {
                                n63Var2 = null;
                            }
                            if (i17 != 0) {
                                n53Var3 = null;
                            } else {
                                n53Var3 = n53Var;
                            }
                            if (i20 != 0) {
                                j12 = kd7.c;
                            } else {
                                j12 = j3;
                            }
                            if (i23 != 0) {
                                z87Var3 = null;
                            } else {
                                z87Var3 = z87Var;
                            }
                            if (i26 != 0) {
                                j13 = kd7.c;
                            } else {
                                j13 = j4;
                            }
                            if (i29 != 0) {
                                i30 = 1;
                            }
                            if (i32 != 0) {
                                z4 = true;
                            } else {
                                z4 = z;
                            }
                            if (i35 != 0) {
                                i42 = Integer.MAX_VALUE;
                            } else {
                                i42 = i2;
                            }
                            if (i37 == 0) {
                            }
                            if ((i6 & 131072) != 0) {
                                hd7Var3 = (hd7) ra3Var.j(a);
                                i36 &= -29360129;
                            } else {
                                hd7Var3 = hd7Var;
                            }
                            z87Var4 = z87Var3;
                        } else {
                            if (i44 != 0) {
                                lu4Var2 = iu4.b;
                            }
                            if (i8 != 0) {
                                j10 = ef1.j;
                            } else {
                                j10 = j;
                            }
                            if (i10 != 0) {
                                vvVar2 = null;
                            }
                            if (i12 != 0) {
                                j11 = kd7.c;
                            } else {
                                j11 = j5;
                            }
                            if (i15 != 0) {
                                n63Var2 = null;
                            }
                            if (i17 != 0) {
                                n53Var3 = null;
                            } else {
                                n53Var3 = n53Var;
                            }
                            if (i20 != 0) {
                                j12 = kd7.c;
                            } else {
                                j12 = j3;
                            }
                            if (i23 != 0) {
                                z87Var3 = null;
                            } else {
                                z87Var3 = z87Var;
                            }
                            if (i26 != 0) {
                                j13 = kd7.c;
                            } else {
                                j13 = j4;
                            }
                            if (i29 != 0) {
                                i30 = 1;
                            }
                            if (i32 != 0) {
                                z4 = true;
                            } else {
                                z4 = z;
                            }
                            if (i35 != 0) {
                                i42 = Integer.MAX_VALUE;
                            } else {
                                i42 = i2;
                            }
                            if (i37 == 0) {
                            }
                            if ((i6 & 131072) != 0) {
                                hd7Var3 = (hd7) ra3Var.j(a);
                                i36 &= -29360129;
                            } else {
                                hd7Var3 = hd7Var;
                            }
                            z87Var4 = z87Var3;
                        }
                        ra3Var.q();
                        ra3Var.a0(-565217490);
                        if (j10 != 16) {
                            i42 = i42;
                            i30 = i30;
                            jB = j10;
                        } else {
                            ra3Var.a0(-565216717);
                            jB = hd7Var3.b();
                            if (jB != 16) {
                                jB = ((ef1) ra3Var.j(ao1.a)).a;
                            }
                            ra3Var.p(false);
                        }
                        ra3Var.p(false);
                        n53 n53Var8 = n53Var3;
                        int i417 = i36 << 6;
                        int i418 = i30;
                        int i419 = i42;
                        i5a.a(str, lu4Var2, hd7.e(hd7Var3, jB, j11, n63Var2, n53Var8, j12, z87Var4 != null ? z87Var4.a : 0, j13, 16609104), i418, z4, i419, i43, vvVar2, ra3Var, (i7 & 126) | ((i36 >> 9) & 7168) | (57344 & i417) | (458752 & i417) | (3670016 & i417) | (i417 & 29360128) | ((i7 << 18) & 1879048192), 256);
                        i39 = i419;
                        z3 = z4;
                        hd7Var2 = hd7Var3;
                        j7 = j11;
                        n63Var3 = n63Var2;
                        j9 = j13;
                        i40 = i43;
                        z87Var2 = z87Var4;
                        i41 = i418;
                        vvVar3 = vvVar2;
                        lu4Var3 = lu4Var2;
                        j8 = j12;
                        n53Var2 = n53Var8;
                        j6 = j10;
                    } else {
                        ra3Var.U();
                        j6 = j;
                        z87Var2 = z87Var;
                        z3 = z;
                        i39 = i2;
                        i40 = i3;
                        hd7Var2 = hd7Var;
                        lu4Var3 = lu4Var2;
                        j7 = j5;
                        n63Var3 = n63Var2;
                        j8 = j3;
                        j9 = j4;
                        i41 = i30;
                        vvVar3 = vvVar2;
                        n53Var2 = n53Var;
                    }
                    m16VarT = ra3Var.t();
                    if (m16VarT != null) {
                        m16VarT.d = new n93() { // from class: mc7
                            @Override // defpackage.n93
                            public final Object k(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iJ = hv9.j(i4 | 1);
                                int iJ2 = hv9.j(i5);
                                nc7.b(str, lu4Var3, j6, vvVar3, j7, n63Var3, n53Var2, j8, z87Var2, j9, i41, z3, i39, i40, hd7Var2, (ra3) obj, iJ, iJ2, i6);
                                return mm7.a;
                            }
                        };
                    }
                }
                i36 = i34 | 24576;
                i37 = i6 & 32768;
                if (i37 != 0) {
                    i36 |= 196608;
                } else if ((i5 & 196608) == 0) {
                    if (ra3Var.d(i3)) {
                        i38 = 131072;
                    } else {
                        i38 = 65536;
                    }
                    i36 |= i38;
                }
                if ((i6 & ShadeBlockUserService.DISABLE_EXPAND) != 0) {
                    i36 |= 1572864;
                } else if ((i5 & 1572864) == 0) {
                    i36 |= ra3Var.h(null) ? 1048576 : 524288;
                }
                if ((i5 & 12582912) != 0) {
                    if ((i6 & 131072) == 0) {
                        i18 = 8388608;
                    }
                    i36 |= i18;
                }
                if ((i7 & 306783379) == 306783378) {
                    z2 = true;
                } else {
                    z2 = true;
                }
                if (ra3Var.R(i7 & 1, z2)) {
                    ra3Var.W();
                    if ((i4 & 1) != 0) {
                        if (i44 != 0) {
                            lu4Var2 = iu4.b;
                        }
                        if (i8 != 0) {
                            j10 = ef1.j;
                        } else {
                            j10 = j;
                        }
                        if (i10 != 0) {
                            vvVar2 = null;
                        }
                        if (i12 != 0) {
                            j11 = kd7.c;
                        } else {
                            j11 = j5;
                        }
                        if (i15 != 0) {
                            n63Var2 = null;
                        }
                        if (i17 != 0) {
                            n53Var3 = null;
                        } else {
                            n53Var3 = n53Var;
                        }
                        if (i20 != 0) {
                            j12 = kd7.c;
                        } else {
                            j12 = j3;
                        }
                        if (i23 != 0) {
                            z87Var3 = null;
                        } else {
                            z87Var3 = z87Var;
                        }
                        if (i26 != 0) {
                            j13 = kd7.c;
                        } else {
                            j13 = j4;
                        }
                        if (i29 != 0) {
                            i30 = 1;
                        }
                        if (i32 != 0) {
                            z4 = true;
                        } else {
                            z4 = z;
                        }
                        if (i35 != 0) {
                            i42 = Integer.MAX_VALUE;
                        } else {
                            i42 = i2;
                        }
                        if (i37 == 0) {
                        }
                        if ((i6 & 131072) != 0) {
                            hd7Var3 = (hd7) ra3Var.j(a);
                            i36 &= -29360129;
                        } else {
                            hd7Var3 = hd7Var;
                        }
                        z87Var4 = z87Var3;
                    } else {
                        if (i44 != 0) {
                            lu4Var2 = iu4.b;
                        }
                        if (i8 != 0) {
                            j10 = ef1.j;
                        } else {
                            j10 = j;
                        }
                        if (i10 != 0) {
                            vvVar2 = null;
                        }
                        if (i12 != 0) {
                            j11 = kd7.c;
                        } else {
                            j11 = j5;
                        }
                        if (i15 != 0) {
                            n63Var2 = null;
                        }
                        if (i17 != 0) {
                            n53Var3 = null;
                        } else {
                            n53Var3 = n53Var;
                        }
                        if (i20 != 0) {
                            j12 = kd7.c;
                        } else {
                            j12 = j3;
                        }
                        if (i23 != 0) {
                            z87Var3 = null;
                        } else {
                            z87Var3 = z87Var;
                        }
                        if (i26 != 0) {
                            j13 = kd7.c;
                        } else {
                            j13 = j4;
                        }
                        if (i29 != 0) {
                            i30 = 1;
                        }
                        if (i32 != 0) {
                            z4 = true;
                        } else {
                            z4 = z;
                        }
                        if (i35 != 0) {
                            i42 = Integer.MAX_VALUE;
                        } else {
                            i42 = i2;
                        }
                        if (i37 == 0) {
                        }
                        if ((i6 & 131072) != 0) {
                            hd7Var3 = (hd7) ra3Var.j(a);
                            i36 &= -29360129;
                        } else {
                            hd7Var3 = hd7Var;
                        }
                        z87Var4 = z87Var3;
                    }
                    ra3Var.q();
                    ra3Var.a0(-565217490);
                    if (j10 != 16) {
                        i42 = i42;
                        i30 = i30;
                        jB = j10;
                    } else {
                        ra3Var.a0(-565216717);
                        jB = hd7Var3.b();
                        if (jB != 16) {
                            jB = ((ef1) ra3Var.j(ao1.a)).a;
                        }
                        ra3Var.p(false);
                    }
                    ra3Var.p(false);
                    n53 n53Var9 = n53Var3;
                    int i4110 = i36 << 6;
                    int i4111 = i30;
                    int i4112 = i42;
                    i5a.a(str, lu4Var2, hd7.e(hd7Var3, jB, j11, n63Var2, n53Var9, j12, z87Var4 != null ? z87Var4.a : 0, j13, 16609104), i4111, z4, i4112, i43, vvVar2, ra3Var, (i7 & 126) | ((i36 >> 9) & 7168) | (57344 & i4110) | (458752 & i4110) | (3670016 & i4110) | (i4110 & 29360128) | ((i7 << 18) & 1879048192), 256);
                    i39 = i4112;
                    z3 = z4;
                    hd7Var2 = hd7Var3;
                    j7 = j11;
                    n63Var3 = n63Var2;
                    j9 = j13;
                    i40 = i43;
                    z87Var2 = z87Var4;
                    i41 = i4111;
                    vvVar3 = vvVar2;
                    lu4Var3 = lu4Var2;
                    j8 = j12;
                    n53Var2 = n53Var9;
                    j6 = j10;
                } else {
                    ra3Var.U();
                    j6 = j;
                    z87Var2 = z87Var;
                    z3 = z;
                    i39 = i2;
                    i40 = i3;
                    hd7Var2 = hd7Var;
                    lu4Var3 = lu4Var2;
                    j7 = j5;
                    n63Var3 = n63Var2;
                    j8 = j3;
                    j9 = j4;
                    i41 = i30;
                    vvVar3 = vvVar2;
                    n53Var2 = n53Var;
                }
                m16VarT = ra3Var.t();
                if (m16VarT != null) {
                    m16VarT.d = new n93() { // from class: mc7
                        @Override // defpackage.n93
                        public final Object k(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iJ = hv9.j(i4 | 1);
                            int iJ2 = hv9.j(i5);
                            nc7.b(str, lu4Var3, j6, vvVar3, j7, n63Var3, n53Var2, j8, z87Var2, j9, i41, z3, i39, i40, hd7Var2, (ra3) obj, iJ, iJ2, i6);
                            return mm7.a;
                        }
                    };
                }
            }
            i28 |= 384;
            i30 = i;
            i32 = i6 & 8192;
            if (i32 != 0) {
                i34 = i28 | 3072;
            } else {
                i33 = i28;
                if ((i5 & 3072) == 0) {
                    i34 = i33 | (ra3Var.g(z) ? 2048 : 1024);
                } else {
                    i34 = i33;
                }
            }
            i35 = i6 & 16384;
            if (i35 != 0) {
                i36 = i34;
                if ((i5 & 24576) == 0) {
                    i36 |= ra3Var.d(i2) ? 16384 : 8192;
                }
                i37 = i6 & 32768;
                if (i37 != 0) {
                    i36 |= 196608;
                } else if ((i5 & 196608) == 0) {
                    if (ra3Var.d(i3)) {
                        i38 = 131072;
                    } else {
                        i38 = 65536;
                    }
                    i36 |= i38;
                }
                if ((i6 & ShadeBlockUserService.DISABLE_EXPAND) != 0) {
                    i36 |= 1572864;
                } else if ((i5 & 1572864) == 0) {
                    i36 |= ra3Var.h(null) ? 1048576 : 524288;
                }
                if ((i5 & 12582912) != 0) {
                    if ((i6 & 131072) == 0) {
                        i18 = 8388608;
                    }
                    i36 |= i18;
                }
                if ((i7 & 306783379) == 306783378) {
                    z2 = true;
                } else {
                    z2 = true;
                }
                if (ra3Var.R(i7 & 1, z2)) {
                    ra3Var.W();
                    if ((i4 & 1) != 0) {
                        if (i44 != 0) {
                            lu4Var2 = iu4.b;
                        }
                        if (i8 != 0) {
                            j10 = ef1.j;
                        } else {
                            j10 = j;
                        }
                        if (i10 != 0) {
                            vvVar2 = null;
                        }
                        if (i12 != 0) {
                            j11 = kd7.c;
                        } else {
                            j11 = j5;
                        }
                        if (i15 != 0) {
                            n63Var2 = null;
                        }
                        if (i17 != 0) {
                            n53Var3 = null;
                        } else {
                            n53Var3 = n53Var;
                        }
                        if (i20 != 0) {
                            j12 = kd7.c;
                        } else {
                            j12 = j3;
                        }
                        if (i23 != 0) {
                            z87Var3 = null;
                        } else {
                            z87Var3 = z87Var;
                        }
                        if (i26 != 0) {
                            j13 = kd7.c;
                        } else {
                            j13 = j4;
                        }
                        if (i29 != 0) {
                            i30 = 1;
                        }
                        if (i32 != 0) {
                            z4 = true;
                        } else {
                            z4 = z;
                        }
                        if (i35 != 0) {
                            i42 = Integer.MAX_VALUE;
                        } else {
                            i42 = i2;
                        }
                        if (i37 == 0) {
                        }
                        if ((i6 & 131072) != 0) {
                            hd7Var3 = (hd7) ra3Var.j(a);
                            i36 &= -29360129;
                        } else {
                            hd7Var3 = hd7Var;
                        }
                        z87Var4 = z87Var3;
                    } else {
                        if (i44 != 0) {
                            lu4Var2 = iu4.b;
                        }
                        if (i8 != 0) {
                            j10 = ef1.j;
                        } else {
                            j10 = j;
                        }
                        if (i10 != 0) {
                            vvVar2 = null;
                        }
                        if (i12 != 0) {
                            j11 = kd7.c;
                        } else {
                            j11 = j5;
                        }
                        if (i15 != 0) {
                            n63Var2 = null;
                        }
                        if (i17 != 0) {
                            n53Var3 = null;
                        } else {
                            n53Var3 = n53Var;
                        }
                        if (i20 != 0) {
                            j12 = kd7.c;
                        } else {
                            j12 = j3;
                        }
                        if (i23 != 0) {
                            z87Var3 = null;
                        } else {
                            z87Var3 = z87Var;
                        }
                        if (i26 != 0) {
                            j13 = kd7.c;
                        } else {
                            j13 = j4;
                        }
                        if (i29 != 0) {
                            i30 = 1;
                        }
                        if (i32 != 0) {
                            z4 = true;
                        } else {
                            z4 = z;
                        }
                        if (i35 != 0) {
                            i42 = Integer.MAX_VALUE;
                        } else {
                            i42 = i2;
                        }
                        if (i37 == 0) {
                        }
                        if ((i6 & 131072) != 0) {
                            hd7Var3 = (hd7) ra3Var.j(a);
                            i36 &= -29360129;
                        } else {
                            hd7Var3 = hd7Var;
                        }
                        z87Var4 = z87Var3;
                    }
                    ra3Var.q();
                    ra3Var.a0(-565217490);
                    if (j10 != 16) {
                        i42 = i42;
                        i30 = i30;
                        jB = j10;
                    } else {
                        ra3Var.a0(-565216717);
                        jB = hd7Var3.b();
                        if (jB != 16) {
                            jB = ((ef1) ra3Var.j(ao1.a)).a;
                        }
                        ra3Var.p(false);
                    }
                    ra3Var.p(false);
                    n53 n53Var10 = n53Var3;
                    int i4113 = i36 << 6;
                    int i4114 = i30;
                    int i4115 = i42;
                    i5a.a(str, lu4Var2, hd7.e(hd7Var3, jB, j11, n63Var2, n53Var10, j12, z87Var4 != null ? z87Var4.a : 0, j13, 16609104), i4114, z4, i4115, i43, vvVar2, ra3Var, (i7 & 126) | ((i36 >> 9) & 7168) | (57344 & i4113) | (458752 & i4113) | (3670016 & i4113) | (i4113 & 29360128) | ((i7 << 18) & 1879048192), 256);
                    i39 = i4115;
                    z3 = z4;
                    hd7Var2 = hd7Var3;
                    j7 = j11;
                    n63Var3 = n63Var2;
                    j9 = j13;
                    i40 = i43;
                    z87Var2 = z87Var4;
                    i41 = i4114;
                    vvVar3 = vvVar2;
                    lu4Var3 = lu4Var2;
                    j8 = j12;
                    n53Var2 = n53Var10;
                    j6 = j10;
                } else {
                    ra3Var.U();
                    j6 = j;
                    z87Var2 = z87Var;
                    z3 = z;
                    i39 = i2;
                    i40 = i3;
                    hd7Var2 = hd7Var;
                    lu4Var3 = lu4Var2;
                    j7 = j5;
                    n63Var3 = n63Var2;
                    j8 = j3;
                    j9 = j4;
                    i41 = i30;
                    vvVar3 = vvVar2;
                    n53Var2 = n53Var;
                }
                m16VarT = ra3Var.t();
                if (m16VarT != null) {
                    m16VarT.d = new n93() { // from class: mc7
                        @Override // defpackage.n93
                        public final Object k(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iJ = hv9.j(i4 | 1);
                            int iJ2 = hv9.j(i5);
                            nc7.b(str, lu4Var3, j6, vvVar3, j7, n63Var3, n53Var2, j8, z87Var2, j9, i41, z3, i39, i40, hd7Var2, (ra3) obj, iJ, iJ2, i6);
                            return mm7.a;
                        }
                    };
                }
            }
            i36 = i34 | 24576;
            i37 = i6 & 32768;
            if (i37 != 0) {
                i36 |= 196608;
            } else if ((i5 & 196608) == 0) {
                if (ra3Var.d(i3)) {
                    i38 = 131072;
                } else {
                    i38 = 65536;
                }
                i36 |= i38;
            }
            if ((i6 & ShadeBlockUserService.DISABLE_EXPAND) != 0) {
                i36 |= 1572864;
            } else if ((i5 & 1572864) == 0) {
                i36 |= ra3Var.h(null) ? 1048576 : 524288;
            }
            if ((i5 & 12582912) != 0) {
                if ((i6 & 131072) == 0) {
                    i18 = 8388608;
                }
                i36 |= i18;
            }
            if ((i7 & 306783379) == 306783378) {
                z2 = true;
            } else {
                z2 = true;
            }
            if (ra3Var.R(i7 & 1, z2)) {
                ra3Var.W();
                if ((i4 & 1) != 0) {
                    if (i44 != 0) {
                        lu4Var2 = iu4.b;
                    }
                    if (i8 != 0) {
                        j10 = ef1.j;
                    } else {
                        j10 = j;
                    }
                    if (i10 != 0) {
                        vvVar2 = null;
                    }
                    if (i12 != 0) {
                        j11 = kd7.c;
                    } else {
                        j11 = j5;
                    }
                    if (i15 != 0) {
                        n63Var2 = null;
                    }
                    if (i17 != 0) {
                        n53Var3 = null;
                    } else {
                        n53Var3 = n53Var;
                    }
                    if (i20 != 0) {
                        j12 = kd7.c;
                    } else {
                        j12 = j3;
                    }
                    if (i23 != 0) {
                        z87Var3 = null;
                    } else {
                        z87Var3 = z87Var;
                    }
                    if (i26 != 0) {
                        j13 = kd7.c;
                    } else {
                        j13 = j4;
                    }
                    if (i29 != 0) {
                        i30 = 1;
                    }
                    if (i32 != 0) {
                        z4 = true;
                    } else {
                        z4 = z;
                    }
                    if (i35 != 0) {
                        i42 = Integer.MAX_VALUE;
                    } else {
                        i42 = i2;
                    }
                    if (i37 == 0) {
                    }
                    if ((i6 & 131072) != 0) {
                        hd7Var3 = (hd7) ra3Var.j(a);
                        i36 &= -29360129;
                    } else {
                        hd7Var3 = hd7Var;
                    }
                    z87Var4 = z87Var3;
                } else {
                    if (i44 != 0) {
                        lu4Var2 = iu4.b;
                    }
                    if (i8 != 0) {
                        j10 = ef1.j;
                    } else {
                        j10 = j;
                    }
                    if (i10 != 0) {
                        vvVar2 = null;
                    }
                    if (i12 != 0) {
                        j11 = kd7.c;
                    } else {
                        j11 = j5;
                    }
                    if (i15 != 0) {
                        n63Var2 = null;
                    }
                    if (i17 != 0) {
                        n53Var3 = null;
                    } else {
                        n53Var3 = n53Var;
                    }
                    if (i20 != 0) {
                        j12 = kd7.c;
                    } else {
                        j12 = j3;
                    }
                    if (i23 != 0) {
                        z87Var3 = null;
                    } else {
                        z87Var3 = z87Var;
                    }
                    if (i26 != 0) {
                        j13 = kd7.c;
                    } else {
                        j13 = j4;
                    }
                    if (i29 != 0) {
                        i30 = 1;
                    }
                    if (i32 != 0) {
                        z4 = true;
                    } else {
                        z4 = z;
                    }
                    if (i35 != 0) {
                        i42 = Integer.MAX_VALUE;
                    } else {
                        i42 = i2;
                    }
                    if (i37 == 0) {
                    }
                    if ((i6 & 131072) != 0) {
                        hd7Var3 = (hd7) ra3Var.j(a);
                        i36 &= -29360129;
                    } else {
                        hd7Var3 = hd7Var;
                    }
                    z87Var4 = z87Var3;
                }
                ra3Var.q();
                ra3Var.a0(-565217490);
                if (j10 != 16) {
                    i42 = i42;
                    i30 = i30;
                    jB = j10;
                } else {
                    ra3Var.a0(-565216717);
                    jB = hd7Var3.b();
                    if (jB != 16) {
                        jB = ((ef1) ra3Var.j(ao1.a)).a;
                    }
                    ra3Var.p(false);
                }
                ra3Var.p(false);
                n53 n53Var11 = n53Var3;
                int i4116 = i36 << 6;
                int i4117 = i30;
                int i4118 = i42;
                i5a.a(str, lu4Var2, hd7.e(hd7Var3, jB, j11, n63Var2, n53Var11, j12, z87Var4 != null ? z87Var4.a : 0, j13, 16609104), i4117, z4, i4118, i43, vvVar2, ra3Var, (i7 & 126) | ((i36 >> 9) & 7168) | (57344 & i4116) | (458752 & i4116) | (3670016 & i4116) | (i4116 & 29360128) | ((i7 << 18) & 1879048192), 256);
                i39 = i4118;
                z3 = z4;
                hd7Var2 = hd7Var3;
                j7 = j11;
                n63Var3 = n63Var2;
                j9 = j13;
                i40 = i43;
                z87Var2 = z87Var4;
                i41 = i4117;
                vvVar3 = vvVar2;
                lu4Var3 = lu4Var2;
                j8 = j12;
                n53Var2 = n53Var11;
                j6 = j10;
            } else {
                ra3Var.U();
                j6 = j;
                z87Var2 = z87Var;
                z3 = z;
                i39 = i2;
                i40 = i3;
                hd7Var2 = hd7Var;
                lu4Var3 = lu4Var2;
                j7 = j5;
                n63Var3 = n63Var2;
                j8 = j3;
                j9 = j4;
                i41 = i30;
                vvVar3 = vvVar2;
                n53Var2 = n53Var;
            }
            m16VarT = ra3Var.t();
            if (m16VarT != null) {
                m16VarT.d = new n93() { // from class: mc7
                    @Override // defpackage.n93
                    public final Object k(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iJ = hv9.j(i4 | 1);
                        int iJ2 = hv9.j(i5);
                        nc7.b(str, lu4Var3, j6, vvVar3, j7, n63Var3, n53Var2, j8, z87Var2, j9, i41, z3, i39, i40, hd7Var2, (ra3) obj, iJ, iJ2, i6);
                        return mm7.a;
                    }
                };
            }
        }
        i7 |= 48;
        lu4Var2 = lu4Var;
        i8 = i6 & 4;
        if (i8 != 0) {
            i7 |= 384;
        } else if ((i4 & 384) == 0) {
            if (ra3Var.e(j)) {
                i9 = 256;
            } else {
                i9 = 128;
            }
            i7 |= i9;
        }
        i10 = i6 & 8;
        if (i10 != 0) {
            if ((i4 & 3072) == 0) {
                vvVar2 = vvVar;
                if (ra3Var.h(vvVar2)) {
                    i11 = 2048;
                } else {
                    i11 = 1024;
                }
                i7 |= i11;
            }
            i12 = i6 & 16;
            if (i12 != 0) {
                i7 |= 24576;
                j5 = j2;
            } else {
                j5 = j2;
                if ((i4 & 24576) == 0) {
                    if (ra3Var.e(j5)) {
                        i13 = 16384;
                    } else {
                        i13 = 8192;
                    }
                    i7 |= i13;
                }
            }
            if ((i6 & 32) != 0) {
                i7 |= 196608;
            } else if ((i4 & 196608) == 0) {
                if (ra3Var.f(null)) {
                    i14 = 131072;
                } else {
                    i14 = 65536;
                }
                i7 |= i14;
            }
            i15 = i6 & 64;
            if (i15 != 0) {
                i7 |= 1572864;
                n63Var2 = n63Var;
            } else {
                n63Var2 = n63Var;
                if ((i4 & 1572864) == 0) {
                    if (ra3Var.f(n63Var2)) {
                        i16 = 1048576;
                    } else {
                        i16 = 524288;
                    }
                    i7 |= i16;
                }
            }
            i17 = i6 & 128;
            i18 = 4194304;
            if (i17 != 0) {
                i7 |= 12582912;
            } else if ((i4 & 12582912) == 0) {
                if (ra3Var.f(n53Var)) {
                    i19 = 8388608;
                } else {
                    i19 = 4194304;
                }
                i7 |= i19;
            }
            i20 = i6 & 256;
            if (i20 != 0) {
                i7 |= 100663296;
            } else if ((i4 & 100663296) == 0) {
                if (ra3Var.e(j3)) {
                    i21 = 67108864;
                } else {
                    i21 = 33554432;
                }
                i7 |= i21;
            }
            if ((i6 & 512) != 0) {
                i7 |= 805306368;
            } else if ((i4 & 805306368) == 0) {
                if (ra3Var.f(null)) {
                    i22 = 536870912;
                } else {
                    i22 = 268435456;
                }
                i7 |= i22;
            }
            i23 = i6 & 1024;
            if (i23 != 0) {
                i24 = i5 | 6;
            } else if ((i5 & 6) == 0) {
                if (ra3Var.f(z87Var)) {
                    i25 = 4;
                } else {
                    i25 = 2;
                }
                i24 = i5 | i25;
            } else {
                i24 = i5;
            }
            i26 = i6 & 2048;
            if (i26 != 0) {
                i24 |= 48;
            } else if ((i5 & 48) == 0) {
                if (ra3Var.e(j4)) {
                    i27 = 32;
                } else {
                    i27 = 16;
                }
                i24 |= i27;
            }
            i28 = i24;
            i29 = i6 & 4096;
            if (i29 != 0) {
                if ((i5 & 384) == 0) {
                    i30 = i;
                    if (ra3Var.d(i30)) {
                        i31 = 256;
                    } else {
                        i31 = 128;
                    }
                    i28 |= i31;
                }
                i32 = i6 & 8192;
                if (i32 != 0) {
                    i34 = i28 | 3072;
                } else {
                    i33 = i28;
                    if ((i5 & 3072) == 0) {
                        i34 = i33 | (ra3Var.g(z) ? 2048 : 1024);
                    } else {
                        i34 = i33;
                    }
                }
                i35 = i6 & 16384;
                if (i35 != 0) {
                    i36 = i34;
                    if ((i5 & 24576) == 0) {
                        i36 |= ra3Var.d(i2) ? 16384 : 8192;
                    }
                    i37 = i6 & 32768;
                    if (i37 != 0) {
                        i36 |= 196608;
                    } else if ((i5 & 196608) == 0) {
                        if (ra3Var.d(i3)) {
                            i38 = 131072;
                        } else {
                            i38 = 65536;
                        }
                        i36 |= i38;
                    }
                    if ((i6 & ShadeBlockUserService.DISABLE_EXPAND) != 0) {
                        i36 |= 1572864;
                    } else if ((i5 & 1572864) == 0) {
                        i36 |= ra3Var.h(null) ? 1048576 : 524288;
                    }
                    if ((i5 & 12582912) != 0) {
                        if ((i6 & 131072) == 0) {
                            i18 = 8388608;
                        }
                        i36 |= i18;
                    }
                    if ((i7 & 306783379) == 306783378) {
                        z2 = true;
                    } else {
                        z2 = true;
                    }
                    if (ra3Var.R(i7 & 1, z2)) {
                        ra3Var.W();
                        if ((i4 & 1) != 0) {
                            if (i44 != 0) {
                                lu4Var2 = iu4.b;
                            }
                            if (i8 != 0) {
                                j10 = ef1.j;
                            } else {
                                j10 = j;
                            }
                            if (i10 != 0) {
                                vvVar2 = null;
                            }
                            if (i12 != 0) {
                                j11 = kd7.c;
                            } else {
                                j11 = j5;
                            }
                            if (i15 != 0) {
                                n63Var2 = null;
                            }
                            if (i17 != 0) {
                                n53Var3 = null;
                            } else {
                                n53Var3 = n53Var;
                            }
                            if (i20 != 0) {
                                j12 = kd7.c;
                            } else {
                                j12 = j3;
                            }
                            if (i23 != 0) {
                                z87Var3 = null;
                            } else {
                                z87Var3 = z87Var;
                            }
                            if (i26 != 0) {
                                j13 = kd7.c;
                            } else {
                                j13 = j4;
                            }
                            if (i29 != 0) {
                                i30 = 1;
                            }
                            if (i32 != 0) {
                                z4 = true;
                            } else {
                                z4 = z;
                            }
                            if (i35 != 0) {
                                i42 = Integer.MAX_VALUE;
                            } else {
                                i42 = i2;
                            }
                            if (i37 == 0) {
                            }
                            if ((i6 & 131072) != 0) {
                                hd7Var3 = (hd7) ra3Var.j(a);
                                i36 &= -29360129;
                            } else {
                                hd7Var3 = hd7Var;
                            }
                            z87Var4 = z87Var3;
                        } else {
                            if (i44 != 0) {
                                lu4Var2 = iu4.b;
                            }
                            if (i8 != 0) {
                                j10 = ef1.j;
                            } else {
                                j10 = j;
                            }
                            if (i10 != 0) {
                                vvVar2 = null;
                            }
                            if (i12 != 0) {
                                j11 = kd7.c;
                            } else {
                                j11 = j5;
                            }
                            if (i15 != 0) {
                                n63Var2 = null;
                            }
                            if (i17 != 0) {
                                n53Var3 = null;
                            } else {
                                n53Var3 = n53Var;
                            }
                            if (i20 != 0) {
                                j12 = kd7.c;
                            } else {
                                j12 = j3;
                            }
                            if (i23 != 0) {
                                z87Var3 = null;
                            } else {
                                z87Var3 = z87Var;
                            }
                            if (i26 != 0) {
                                j13 = kd7.c;
                            } else {
                                j13 = j4;
                            }
                            if (i29 != 0) {
                                i30 = 1;
                            }
                            if (i32 != 0) {
                                z4 = true;
                            } else {
                                z4 = z;
                            }
                            if (i35 != 0) {
                                i42 = Integer.MAX_VALUE;
                            } else {
                                i42 = i2;
                            }
                            if (i37 == 0) {
                            }
                            if ((i6 & 131072) != 0) {
                                hd7Var3 = (hd7) ra3Var.j(a);
                                i36 &= -29360129;
                            } else {
                                hd7Var3 = hd7Var;
                            }
                            z87Var4 = z87Var3;
                        }
                        ra3Var.q();
                        ra3Var.a0(-565217490);
                        if (j10 != 16) {
                            i42 = i42;
                            i30 = i30;
                            jB = j10;
                        } else {
                            ra3Var.a0(-565216717);
                            jB = hd7Var3.b();
                            if (jB != 16) {
                                jB = ((ef1) ra3Var.j(ao1.a)).a;
                            }
                            ra3Var.p(false);
                        }
                        ra3Var.p(false);
                        n53 n53Var12 = n53Var3;
                        int i4119 = i36 << 6;
                        int i41110 = i30;
                        int i41111 = i42;
                        i5a.a(str, lu4Var2, hd7.e(hd7Var3, jB, j11, n63Var2, n53Var12, j12, z87Var4 != null ? z87Var4.a : 0, j13, 16609104), i41110, z4, i41111, i43, vvVar2, ra3Var, (i7 & 126) | ((i36 >> 9) & 7168) | (57344 & i4119) | (458752 & i4119) | (3670016 & i4119) | (i4119 & 29360128) | ((i7 << 18) & 1879048192), 256);
                        i39 = i41111;
                        z3 = z4;
                        hd7Var2 = hd7Var3;
                        j7 = j11;
                        n63Var3 = n63Var2;
                        j9 = j13;
                        i40 = i43;
                        z87Var2 = z87Var4;
                        i41 = i41110;
                        vvVar3 = vvVar2;
                        lu4Var3 = lu4Var2;
                        j8 = j12;
                        n53Var2 = n53Var12;
                        j6 = j10;
                    } else {
                        ra3Var.U();
                        j6 = j;
                        z87Var2 = z87Var;
                        z3 = z;
                        i39 = i2;
                        i40 = i3;
                        hd7Var2 = hd7Var;
                        lu4Var3 = lu4Var2;
                        j7 = j5;
                        n63Var3 = n63Var2;
                        j8 = j3;
                        j9 = j4;
                        i41 = i30;
                        vvVar3 = vvVar2;
                        n53Var2 = n53Var;
                    }
                    m16VarT = ra3Var.t();
                    if (m16VarT != null) {
                        m16VarT.d = new n93() { // from class: mc7
                            @Override // defpackage.n93
                            public final Object k(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iJ = hv9.j(i4 | 1);
                                int iJ2 = hv9.j(i5);
                                nc7.b(str, lu4Var3, j6, vvVar3, j7, n63Var3, n53Var2, j8, z87Var2, j9, i41, z3, i39, i40, hd7Var2, (ra3) obj, iJ, iJ2, i6);
                                return mm7.a;
                            }
                        };
                    }
                }
                i36 = i34 | 24576;
                i37 = i6 & 32768;
                if (i37 != 0) {
                    i36 |= 196608;
                } else if ((i5 & 196608) == 0) {
                    if (ra3Var.d(i3)) {
                        i38 = 131072;
                    } else {
                        i38 = 65536;
                    }
                    i36 |= i38;
                }
                if ((i6 & ShadeBlockUserService.DISABLE_EXPAND) != 0) {
                    i36 |= 1572864;
                } else if ((i5 & 1572864) == 0) {
                    i36 |= ra3Var.h(null) ? 1048576 : 524288;
                }
                if ((i5 & 12582912) != 0) {
                    if ((i6 & 131072) == 0) {
                        i18 = 8388608;
                    }
                    i36 |= i18;
                }
                if ((i7 & 306783379) == 306783378) {
                    z2 = true;
                } else {
                    z2 = true;
                }
                if (ra3Var.R(i7 & 1, z2)) {
                    ra3Var.W();
                    if ((i4 & 1) != 0) {
                        if (i44 != 0) {
                            lu4Var2 = iu4.b;
                        }
                        if (i8 != 0) {
                            j10 = ef1.j;
                        } else {
                            j10 = j;
                        }
                        if (i10 != 0) {
                            vvVar2 = null;
                        }
                        if (i12 != 0) {
                            j11 = kd7.c;
                        } else {
                            j11 = j5;
                        }
                        if (i15 != 0) {
                            n63Var2 = null;
                        }
                        if (i17 != 0) {
                            n53Var3 = null;
                        } else {
                            n53Var3 = n53Var;
                        }
                        if (i20 != 0) {
                            j12 = kd7.c;
                        } else {
                            j12 = j3;
                        }
                        if (i23 != 0) {
                            z87Var3 = null;
                        } else {
                            z87Var3 = z87Var;
                        }
                        if (i26 != 0) {
                            j13 = kd7.c;
                        } else {
                            j13 = j4;
                        }
                        if (i29 != 0) {
                            i30 = 1;
                        }
                        if (i32 != 0) {
                            z4 = true;
                        } else {
                            z4 = z;
                        }
                        if (i35 != 0) {
                            i42 = Integer.MAX_VALUE;
                        } else {
                            i42 = i2;
                        }
                        if (i37 == 0) {
                        }
                        if ((i6 & 131072) != 0) {
                            hd7Var3 = (hd7) ra3Var.j(a);
                            i36 &= -29360129;
                        } else {
                            hd7Var3 = hd7Var;
                        }
                        z87Var4 = z87Var3;
                    } else {
                        if (i44 != 0) {
                            lu4Var2 = iu4.b;
                        }
                        if (i8 != 0) {
                            j10 = ef1.j;
                        } else {
                            j10 = j;
                        }
                        if (i10 != 0) {
                            vvVar2 = null;
                        }
                        if (i12 != 0) {
                            j11 = kd7.c;
                        } else {
                            j11 = j5;
                        }
                        if (i15 != 0) {
                            n63Var2 = null;
                        }
                        if (i17 != 0) {
                            n53Var3 = null;
                        } else {
                            n53Var3 = n53Var;
                        }
                        if (i20 != 0) {
                            j12 = kd7.c;
                        } else {
                            j12 = j3;
                        }
                        if (i23 != 0) {
                            z87Var3 = null;
                        } else {
                            z87Var3 = z87Var;
                        }
                        if (i26 != 0) {
                            j13 = kd7.c;
                        } else {
                            j13 = j4;
                        }
                        if (i29 != 0) {
                            i30 = 1;
                        }
                        if (i32 != 0) {
                            z4 = true;
                        } else {
                            z4 = z;
                        }
                        if (i35 != 0) {
                            i42 = Integer.MAX_VALUE;
                        } else {
                            i42 = i2;
                        }
                        if (i37 == 0) {
                        }
                        if ((i6 & 131072) != 0) {
                            hd7Var3 = (hd7) ra3Var.j(a);
                            i36 &= -29360129;
                        } else {
                            hd7Var3 = hd7Var;
                        }
                        z87Var4 = z87Var3;
                    }
                    ra3Var.q();
                    ra3Var.a0(-565217490);
                    if (j10 != 16) {
                        i42 = i42;
                        i30 = i30;
                        jB = j10;
                    } else {
                        ra3Var.a0(-565216717);
                        jB = hd7Var3.b();
                        if (jB != 16) {
                            jB = ((ef1) ra3Var.j(ao1.a)).a;
                        }
                        ra3Var.p(false);
                    }
                    ra3Var.p(false);
                    n53 n53Var13 = n53Var3;
                    int i41112 = i36 << 6;
                    int i41113 = i30;
                    int i41114 = i42;
                    i5a.a(str, lu4Var2, hd7.e(hd7Var3, jB, j11, n63Var2, n53Var13, j12, z87Var4 != null ? z87Var4.a : 0, j13, 16609104), i41113, z4, i41114, i43, vvVar2, ra3Var, (i7 & 126) | ((i36 >> 9) & 7168) | (57344 & i41112) | (458752 & i41112) | (3670016 & i41112) | (i41112 & 29360128) | ((i7 << 18) & 1879048192), 256);
                    i39 = i41114;
                    z3 = z4;
                    hd7Var2 = hd7Var3;
                    j7 = j11;
                    n63Var3 = n63Var2;
                    j9 = j13;
                    i40 = i43;
                    z87Var2 = z87Var4;
                    i41 = i41113;
                    vvVar3 = vvVar2;
                    lu4Var3 = lu4Var2;
                    j8 = j12;
                    n53Var2 = n53Var13;
                    j6 = j10;
                } else {
                    ra3Var.U();
                    j6 = j;
                    z87Var2 = z87Var;
                    z3 = z;
                    i39 = i2;
                    i40 = i3;
                    hd7Var2 = hd7Var;
                    lu4Var3 = lu4Var2;
                    j7 = j5;
                    n63Var3 = n63Var2;
                    j8 = j3;
                    j9 = j4;
                    i41 = i30;
                    vvVar3 = vvVar2;
                    n53Var2 = n53Var;
                }
                m16VarT = ra3Var.t();
                if (m16VarT != null) {
                    m16VarT.d = new n93() { // from class: mc7
                        @Override // defpackage.n93
                        public final Object k(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iJ = hv9.j(i4 | 1);
                            int iJ2 = hv9.j(i5);
                            nc7.b(str, lu4Var3, j6, vvVar3, j7, n63Var3, n53Var2, j8, z87Var2, j9, i41, z3, i39, i40, hd7Var2, (ra3) obj, iJ, iJ2, i6);
                            return mm7.a;
                        }
                    };
                }
            }
            i28 |= 384;
            i30 = i;
            i32 = i6 & 8192;
            if (i32 != 0) {
                i34 = i28 | 3072;
            } else {
                i33 = i28;
                if ((i5 & 3072) == 0) {
                    i34 = i33 | (ra3Var.g(z) ? 2048 : 1024);
                } else {
                    i34 = i33;
                }
            }
            i35 = i6 & 16384;
            if (i35 != 0) {
                i36 = i34;
                if ((i5 & 24576) == 0) {
                    i36 |= ra3Var.d(i2) ? 16384 : 8192;
                }
                i37 = i6 & 32768;
                if (i37 != 0) {
                    i36 |= 196608;
                } else if ((i5 & 196608) == 0) {
                    if (ra3Var.d(i3)) {
                        i38 = 131072;
                    } else {
                        i38 = 65536;
                    }
                    i36 |= i38;
                }
                if ((i6 & ShadeBlockUserService.DISABLE_EXPAND) != 0) {
                    i36 |= 1572864;
                } else if ((i5 & 1572864) == 0) {
                    i36 |= ra3Var.h(null) ? 1048576 : 524288;
                }
                if ((i5 & 12582912) != 0) {
                    if ((i6 & 131072) == 0) {
                        i18 = 8388608;
                    }
                    i36 |= i18;
                }
                if ((i7 & 306783379) == 306783378) {
                    z2 = true;
                } else {
                    z2 = true;
                }
                if (ra3Var.R(i7 & 1, z2)) {
                    ra3Var.W();
                    if ((i4 & 1) != 0) {
                        if (i44 != 0) {
                            lu4Var2 = iu4.b;
                        }
                        if (i8 != 0) {
                            j10 = ef1.j;
                        } else {
                            j10 = j;
                        }
                        if (i10 != 0) {
                            vvVar2 = null;
                        }
                        if (i12 != 0) {
                            j11 = kd7.c;
                        } else {
                            j11 = j5;
                        }
                        if (i15 != 0) {
                            n63Var2 = null;
                        }
                        if (i17 != 0) {
                            n53Var3 = null;
                        } else {
                            n53Var3 = n53Var;
                        }
                        if (i20 != 0) {
                            j12 = kd7.c;
                        } else {
                            j12 = j3;
                        }
                        if (i23 != 0) {
                            z87Var3 = null;
                        } else {
                            z87Var3 = z87Var;
                        }
                        if (i26 != 0) {
                            j13 = kd7.c;
                        } else {
                            j13 = j4;
                        }
                        if (i29 != 0) {
                            i30 = 1;
                        }
                        if (i32 != 0) {
                            z4 = true;
                        } else {
                            z4 = z;
                        }
                        if (i35 != 0) {
                            i42 = Integer.MAX_VALUE;
                        } else {
                            i42 = i2;
                        }
                        if (i37 == 0) {
                        }
                        if ((i6 & 131072) != 0) {
                            hd7Var3 = (hd7) ra3Var.j(a);
                            i36 &= -29360129;
                        } else {
                            hd7Var3 = hd7Var;
                        }
                        z87Var4 = z87Var3;
                    } else {
                        if (i44 != 0) {
                            lu4Var2 = iu4.b;
                        }
                        if (i8 != 0) {
                            j10 = ef1.j;
                        } else {
                            j10 = j;
                        }
                        if (i10 != 0) {
                            vvVar2 = null;
                        }
                        if (i12 != 0) {
                            j11 = kd7.c;
                        } else {
                            j11 = j5;
                        }
                        if (i15 != 0) {
                            n63Var2 = null;
                        }
                        if (i17 != 0) {
                            n53Var3 = null;
                        } else {
                            n53Var3 = n53Var;
                        }
                        if (i20 != 0) {
                            j12 = kd7.c;
                        } else {
                            j12 = j3;
                        }
                        if (i23 != 0) {
                            z87Var3 = null;
                        } else {
                            z87Var3 = z87Var;
                        }
                        if (i26 != 0) {
                            j13 = kd7.c;
                        } else {
                            j13 = j4;
                        }
                        if (i29 != 0) {
                            i30 = 1;
                        }
                        if (i32 != 0) {
                            z4 = true;
                        } else {
                            z4 = z;
                        }
                        if (i35 != 0) {
                            i42 = Integer.MAX_VALUE;
                        } else {
                            i42 = i2;
                        }
                        if (i37 == 0) {
                        }
                        if ((i6 & 131072) != 0) {
                            hd7Var3 = (hd7) ra3Var.j(a);
                            i36 &= -29360129;
                        } else {
                            hd7Var3 = hd7Var;
                        }
                        z87Var4 = z87Var3;
                    }
                    ra3Var.q();
                    ra3Var.a0(-565217490);
                    if (j10 != 16) {
                        i42 = i42;
                        i30 = i30;
                        jB = j10;
                    } else {
                        ra3Var.a0(-565216717);
                        jB = hd7Var3.b();
                        if (jB != 16) {
                            jB = ((ef1) ra3Var.j(ao1.a)).a;
                        }
                        ra3Var.p(false);
                    }
                    ra3Var.p(false);
                    n53 n53Var14 = n53Var3;
                    int i41115 = i36 << 6;
                    int i41116 = i30;
                    int i41117 = i42;
                    i5a.a(str, lu4Var2, hd7.e(hd7Var3, jB, j11, n63Var2, n53Var14, j12, z87Var4 != null ? z87Var4.a : 0, j13, 16609104), i41116, z4, i41117, i43, vvVar2, ra3Var, (i7 & 126) | ((i36 >> 9) & 7168) | (57344 & i41115) | (458752 & i41115) | (3670016 & i41115) | (i41115 & 29360128) | ((i7 << 18) & 1879048192), 256);
                    i39 = i41117;
                    z3 = z4;
                    hd7Var2 = hd7Var3;
                    j7 = j11;
                    n63Var3 = n63Var2;
                    j9 = j13;
                    i40 = i43;
                    z87Var2 = z87Var4;
                    i41 = i41116;
                    vvVar3 = vvVar2;
                    lu4Var3 = lu4Var2;
                    j8 = j12;
                    n53Var2 = n53Var14;
                    j6 = j10;
                } else {
                    ra3Var.U();
                    j6 = j;
                    z87Var2 = z87Var;
                    z3 = z;
                    i39 = i2;
                    i40 = i3;
                    hd7Var2 = hd7Var;
                    lu4Var3 = lu4Var2;
                    j7 = j5;
                    n63Var3 = n63Var2;
                    j8 = j3;
                    j9 = j4;
                    i41 = i30;
                    vvVar3 = vvVar2;
                    n53Var2 = n53Var;
                }
                m16VarT = ra3Var.t();
                if (m16VarT != null) {
                    m16VarT.d = new n93() { // from class: mc7
                        @Override // defpackage.n93
                        public final Object k(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iJ = hv9.j(i4 | 1);
                            int iJ2 = hv9.j(i5);
                            nc7.b(str, lu4Var3, j6, vvVar3, j7, n63Var3, n53Var2, j8, z87Var2, j9, i41, z3, i39, i40, hd7Var2, (ra3) obj, iJ, iJ2, i6);
                            return mm7.a;
                        }
                    };
                }
            }
            i36 = i34 | 24576;
            i37 = i6 & 32768;
            if (i37 != 0) {
                i36 |= 196608;
            } else if ((i5 & 196608) == 0) {
                if (ra3Var.d(i3)) {
                    i38 = 131072;
                } else {
                    i38 = 65536;
                }
                i36 |= i38;
            }
            if ((i6 & ShadeBlockUserService.DISABLE_EXPAND) != 0) {
                i36 |= 1572864;
            } else if ((i5 & 1572864) == 0) {
                i36 |= ra3Var.h(null) ? 1048576 : 524288;
            }
            if ((i5 & 12582912) != 0) {
                if ((i6 & 131072) == 0) {
                    i18 = 8388608;
                }
                i36 |= i18;
            }
            if ((i7 & 306783379) == 306783378) {
                z2 = true;
            } else {
                z2 = true;
            }
            if (ra3Var.R(i7 & 1, z2)) {
                ra3Var.W();
                if ((i4 & 1) != 0) {
                    if (i44 != 0) {
                        lu4Var2 = iu4.b;
                    }
                    if (i8 != 0) {
                        j10 = ef1.j;
                    } else {
                        j10 = j;
                    }
                    if (i10 != 0) {
                        vvVar2 = null;
                    }
                    if (i12 != 0) {
                        j11 = kd7.c;
                    } else {
                        j11 = j5;
                    }
                    if (i15 != 0) {
                        n63Var2 = null;
                    }
                    if (i17 != 0) {
                        n53Var3 = null;
                    } else {
                        n53Var3 = n53Var;
                    }
                    if (i20 != 0) {
                        j12 = kd7.c;
                    } else {
                        j12 = j3;
                    }
                    if (i23 != 0) {
                        z87Var3 = null;
                    } else {
                        z87Var3 = z87Var;
                    }
                    if (i26 != 0) {
                        j13 = kd7.c;
                    } else {
                        j13 = j4;
                    }
                    if (i29 != 0) {
                        i30 = 1;
                    }
                    if (i32 != 0) {
                        z4 = true;
                    } else {
                        z4 = z;
                    }
                    if (i35 != 0) {
                        i42 = Integer.MAX_VALUE;
                    } else {
                        i42 = i2;
                    }
                    if (i37 == 0) {
                    }
                    if ((i6 & 131072) != 0) {
                        hd7Var3 = (hd7) ra3Var.j(a);
                        i36 &= -29360129;
                    } else {
                        hd7Var3 = hd7Var;
                    }
                    z87Var4 = z87Var3;
                } else {
                    if (i44 != 0) {
                        lu4Var2 = iu4.b;
                    }
                    if (i8 != 0) {
                        j10 = ef1.j;
                    } else {
                        j10 = j;
                    }
                    if (i10 != 0) {
                        vvVar2 = null;
                    }
                    if (i12 != 0) {
                        j11 = kd7.c;
                    } else {
                        j11 = j5;
                    }
                    if (i15 != 0) {
                        n63Var2 = null;
                    }
                    if (i17 != 0) {
                        n53Var3 = null;
                    } else {
                        n53Var3 = n53Var;
                    }
                    if (i20 != 0) {
                        j12 = kd7.c;
                    } else {
                        j12 = j3;
                    }
                    if (i23 != 0) {
                        z87Var3 = null;
                    } else {
                        z87Var3 = z87Var;
                    }
                    if (i26 != 0) {
                        j13 = kd7.c;
                    } else {
                        j13 = j4;
                    }
                    if (i29 != 0) {
                        i30 = 1;
                    }
                    if (i32 != 0) {
                        z4 = true;
                    } else {
                        z4 = z;
                    }
                    if (i35 != 0) {
                        i42 = Integer.MAX_VALUE;
                    } else {
                        i42 = i2;
                    }
                    if (i37 == 0) {
                    }
                    if ((i6 & 131072) != 0) {
                        hd7Var3 = (hd7) ra3Var.j(a);
                        i36 &= -29360129;
                    } else {
                        hd7Var3 = hd7Var;
                    }
                    z87Var4 = z87Var3;
                }
                ra3Var.q();
                ra3Var.a0(-565217490);
                if (j10 != 16) {
                    i42 = i42;
                    i30 = i30;
                    jB = j10;
                } else {
                    ra3Var.a0(-565216717);
                    jB = hd7Var3.b();
                    if (jB != 16) {
                        jB = ((ef1) ra3Var.j(ao1.a)).a;
                    }
                    ra3Var.p(false);
                }
                ra3Var.p(false);
                n53 n53Var15 = n53Var3;
                int i41118 = i36 << 6;
                int i41119 = i30;
                int i411110 = i42;
                i5a.a(str, lu4Var2, hd7.e(hd7Var3, jB, j11, n63Var2, n53Var15, j12, z87Var4 != null ? z87Var4.a : 0, j13, 16609104), i41119, z4, i411110, i43, vvVar2, ra3Var, (i7 & 126) | ((i36 >> 9) & 7168) | (57344 & i41118) | (458752 & i41118) | (3670016 & i41118) | (i41118 & 29360128) | ((i7 << 18) & 1879048192), 256);
                i39 = i411110;
                z3 = z4;
                hd7Var2 = hd7Var3;
                j7 = j11;
                n63Var3 = n63Var2;
                j9 = j13;
                i40 = i43;
                z87Var2 = z87Var4;
                i41 = i41119;
                vvVar3 = vvVar2;
                lu4Var3 = lu4Var2;
                j8 = j12;
                n53Var2 = n53Var15;
                j6 = j10;
            } else {
                ra3Var.U();
                j6 = j;
                z87Var2 = z87Var;
                z3 = z;
                i39 = i2;
                i40 = i3;
                hd7Var2 = hd7Var;
                lu4Var3 = lu4Var2;
                j7 = j5;
                n63Var3 = n63Var2;
                j8 = j3;
                j9 = j4;
                i41 = i30;
                vvVar3 = vvVar2;
                n53Var2 = n53Var;
            }
            m16VarT = ra3Var.t();
            if (m16VarT != null) {
                m16VarT.d = new n93() { // from class: mc7
                    @Override // defpackage.n93
                    public final Object k(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iJ = hv9.j(i4 | 1);
                        int iJ2 = hv9.j(i5);
                        nc7.b(str, lu4Var3, j6, vvVar3, j7, n63Var3, n53Var2, j8, z87Var2, j9, i41, z3, i39, i40, hd7Var2, (ra3) obj, iJ, iJ2, i6);
                        return mm7.a;
                    }
                };
            }
        }
        i7 |= 3072;
        vvVar2 = vvVar;
        i12 = i6 & 16;
        if (i12 != 0) {
            i7 |= 24576;
            j5 = j2;
        } else {
            j5 = j2;
            if ((i4 & 24576) == 0) {
                if (ra3Var.e(j5)) {
                    i13 = 16384;
                } else {
                    i13 = 8192;
                }
                i7 |= i13;
            }
        }
        if ((i6 & 32) != 0) {
            i7 |= 196608;
        } else if ((i4 & 196608) == 0) {
            if (ra3Var.f(null)) {
                i14 = 131072;
            } else {
                i14 = 65536;
            }
            i7 |= i14;
        }
        i15 = i6 & 64;
        if (i15 != 0) {
            i7 |= 1572864;
            n63Var2 = n63Var;
        } else {
            n63Var2 = n63Var;
            if ((i4 & 1572864) == 0) {
                if (ra3Var.f(n63Var2)) {
                    i16 = 1048576;
                } else {
                    i16 = 524288;
                }
                i7 |= i16;
            }
        }
        i17 = i6 & 128;
        i18 = 4194304;
        if (i17 != 0) {
            i7 |= 12582912;
        } else if ((i4 & 12582912) == 0) {
            if (ra3Var.f(n53Var)) {
                i19 = 8388608;
            } else {
                i19 = 4194304;
            }
            i7 |= i19;
        }
        i20 = i6 & 256;
        if (i20 != 0) {
            i7 |= 100663296;
        } else if ((i4 & 100663296) == 0) {
            if (ra3Var.e(j3)) {
                i21 = 67108864;
            } else {
                i21 = 33554432;
            }
            i7 |= i21;
        }
        if ((i6 & 512) != 0) {
            i7 |= 805306368;
        } else if ((i4 & 805306368) == 0) {
            if (ra3Var.f(null)) {
                i22 = 536870912;
            } else {
                i22 = 268435456;
            }
            i7 |= i22;
        }
        i23 = i6 & 1024;
        if (i23 != 0) {
            i24 = i5 | 6;
        } else if ((i5 & 6) == 0) {
            if (ra3Var.f(z87Var)) {
                i25 = 4;
            } else {
                i25 = 2;
            }
            i24 = i5 | i25;
        } else {
            i24 = i5;
        }
        i26 = i6 & 2048;
        if (i26 != 0) {
            i24 |= 48;
        } else if ((i5 & 48) == 0) {
            if (ra3Var.e(j4)) {
                i27 = 32;
            } else {
                i27 = 16;
            }
            i24 |= i27;
        }
        i28 = i24;
        i29 = i6 & 4096;
        if (i29 != 0) {
            if ((i5 & 384) == 0) {
                i30 = i;
                if (ra3Var.d(i30)) {
                    i31 = 256;
                } else {
                    i31 = 128;
                }
                i28 |= i31;
            }
            i32 = i6 & 8192;
            if (i32 != 0) {
                i34 = i28 | 3072;
            } else {
                i33 = i28;
                if ((i5 & 3072) == 0) {
                    i34 = i33 | (ra3Var.g(z) ? 2048 : 1024);
                } else {
                    i34 = i33;
                }
            }
            i35 = i6 & 16384;
            if (i35 != 0) {
                i36 = i34;
                if ((i5 & 24576) == 0) {
                    i36 |= ra3Var.d(i2) ? 16384 : 8192;
                }
                i37 = i6 & 32768;
                if (i37 != 0) {
                    i36 |= 196608;
                } else if ((i5 & 196608) == 0) {
                    if (ra3Var.d(i3)) {
                        i38 = 131072;
                    } else {
                        i38 = 65536;
                    }
                    i36 |= i38;
                }
                if ((i6 & ShadeBlockUserService.DISABLE_EXPAND) != 0) {
                    i36 |= 1572864;
                } else if ((i5 & 1572864) == 0) {
                    i36 |= ra3Var.h(null) ? 1048576 : 524288;
                }
                if ((i5 & 12582912) != 0) {
                    if ((i6 & 131072) == 0) {
                        i18 = 8388608;
                    }
                    i36 |= i18;
                }
                if ((i7 & 306783379) == 306783378) {
                    z2 = true;
                } else {
                    z2 = true;
                }
                if (ra3Var.R(i7 & 1, z2)) {
                    ra3Var.W();
                    if ((i4 & 1) != 0) {
                        if (i44 != 0) {
                            lu4Var2 = iu4.b;
                        }
                        if (i8 != 0) {
                            j10 = ef1.j;
                        } else {
                            j10 = j;
                        }
                        if (i10 != 0) {
                            vvVar2 = null;
                        }
                        if (i12 != 0) {
                            j11 = kd7.c;
                        } else {
                            j11 = j5;
                        }
                        if (i15 != 0) {
                            n63Var2 = null;
                        }
                        if (i17 != 0) {
                            n53Var3 = null;
                        } else {
                            n53Var3 = n53Var;
                        }
                        if (i20 != 0) {
                            j12 = kd7.c;
                        } else {
                            j12 = j3;
                        }
                        if (i23 != 0) {
                            z87Var3 = null;
                        } else {
                            z87Var3 = z87Var;
                        }
                        if (i26 != 0) {
                            j13 = kd7.c;
                        } else {
                            j13 = j4;
                        }
                        if (i29 != 0) {
                            i30 = 1;
                        }
                        if (i32 != 0) {
                            z4 = true;
                        } else {
                            z4 = z;
                        }
                        if (i35 != 0) {
                            i42 = Integer.MAX_VALUE;
                        } else {
                            i42 = i2;
                        }
                        if (i37 == 0) {
                        }
                        if ((i6 & 131072) != 0) {
                            hd7Var3 = (hd7) ra3Var.j(a);
                            i36 &= -29360129;
                        } else {
                            hd7Var3 = hd7Var;
                        }
                        z87Var4 = z87Var3;
                    } else {
                        if (i44 != 0) {
                            lu4Var2 = iu4.b;
                        }
                        if (i8 != 0) {
                            j10 = ef1.j;
                        } else {
                            j10 = j;
                        }
                        if (i10 != 0) {
                            vvVar2 = null;
                        }
                        if (i12 != 0) {
                            j11 = kd7.c;
                        } else {
                            j11 = j5;
                        }
                        if (i15 != 0) {
                            n63Var2 = null;
                        }
                        if (i17 != 0) {
                            n53Var3 = null;
                        } else {
                            n53Var3 = n53Var;
                        }
                        if (i20 != 0) {
                            j12 = kd7.c;
                        } else {
                            j12 = j3;
                        }
                        if (i23 != 0) {
                            z87Var3 = null;
                        } else {
                            z87Var3 = z87Var;
                        }
                        if (i26 != 0) {
                            j13 = kd7.c;
                        } else {
                            j13 = j4;
                        }
                        if (i29 != 0) {
                            i30 = 1;
                        }
                        if (i32 != 0) {
                            z4 = true;
                        } else {
                            z4 = z;
                        }
                        if (i35 != 0) {
                            i42 = Integer.MAX_VALUE;
                        } else {
                            i42 = i2;
                        }
                        if (i37 == 0) {
                        }
                        if ((i6 & 131072) != 0) {
                            hd7Var3 = (hd7) ra3Var.j(a);
                            i36 &= -29360129;
                        } else {
                            hd7Var3 = hd7Var;
                        }
                        z87Var4 = z87Var3;
                    }
                    ra3Var.q();
                    ra3Var.a0(-565217490);
                    if (j10 != 16) {
                        i42 = i42;
                        i30 = i30;
                        jB = j10;
                    } else {
                        ra3Var.a0(-565216717);
                        jB = hd7Var3.b();
                        if (jB != 16) {
                            jB = ((ef1) ra3Var.j(ao1.a)).a;
                        }
                        ra3Var.p(false);
                    }
                    ra3Var.p(false);
                    n53 n53Var16 = n53Var3;
                    int i411111 = i36 << 6;
                    int i411112 = i30;
                    int i411113 = i42;
                    i5a.a(str, lu4Var2, hd7.e(hd7Var3, jB, j11, n63Var2, n53Var16, j12, z87Var4 != null ? z87Var4.a : 0, j13, 16609104), i411112, z4, i411113, i43, vvVar2, ra3Var, (i7 & 126) | ((i36 >> 9) & 7168) | (57344 & i411111) | (458752 & i411111) | (3670016 & i411111) | (i411111 & 29360128) | ((i7 << 18) & 1879048192), 256);
                    i39 = i411113;
                    z3 = z4;
                    hd7Var2 = hd7Var3;
                    j7 = j11;
                    n63Var3 = n63Var2;
                    j9 = j13;
                    i40 = i43;
                    z87Var2 = z87Var4;
                    i41 = i411112;
                    vvVar3 = vvVar2;
                    lu4Var3 = lu4Var2;
                    j8 = j12;
                    n53Var2 = n53Var16;
                    j6 = j10;
                } else {
                    ra3Var.U();
                    j6 = j;
                    z87Var2 = z87Var;
                    z3 = z;
                    i39 = i2;
                    i40 = i3;
                    hd7Var2 = hd7Var;
                    lu4Var3 = lu4Var2;
                    j7 = j5;
                    n63Var3 = n63Var2;
                    j8 = j3;
                    j9 = j4;
                    i41 = i30;
                    vvVar3 = vvVar2;
                    n53Var2 = n53Var;
                }
                m16VarT = ra3Var.t();
                if (m16VarT != null) {
                    m16VarT.d = new n93() { // from class: mc7
                        @Override // defpackage.n93
                        public final Object k(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iJ = hv9.j(i4 | 1);
                            int iJ2 = hv9.j(i5);
                            nc7.b(str, lu4Var3, j6, vvVar3, j7, n63Var3, n53Var2, j8, z87Var2, j9, i41, z3, i39, i40, hd7Var2, (ra3) obj, iJ, iJ2, i6);
                            return mm7.a;
                        }
                    };
                }
            }
            i36 = i34 | 24576;
            i37 = i6 & 32768;
            if (i37 != 0) {
                i36 |= 196608;
            } else if ((i5 & 196608) == 0) {
                if (ra3Var.d(i3)) {
                    i38 = 131072;
                } else {
                    i38 = 65536;
                }
                i36 |= i38;
            }
            if ((i6 & ShadeBlockUserService.DISABLE_EXPAND) != 0) {
                i36 |= 1572864;
            } else if ((i5 & 1572864) == 0) {
                i36 |= ra3Var.h(null) ? 1048576 : 524288;
            }
            if ((i5 & 12582912) != 0) {
                if ((i6 & 131072) == 0) {
                    i18 = 8388608;
                }
                i36 |= i18;
            }
            if ((i7 & 306783379) == 306783378) {
                z2 = true;
            } else {
                z2 = true;
            }
            if (ra3Var.R(i7 & 1, z2)) {
                ra3Var.W();
                if ((i4 & 1) != 0) {
                    if (i44 != 0) {
                        lu4Var2 = iu4.b;
                    }
                    if (i8 != 0) {
                        j10 = ef1.j;
                    } else {
                        j10 = j;
                    }
                    if (i10 != 0) {
                        vvVar2 = null;
                    }
                    if (i12 != 0) {
                        j11 = kd7.c;
                    } else {
                        j11 = j5;
                    }
                    if (i15 != 0) {
                        n63Var2 = null;
                    }
                    if (i17 != 0) {
                        n53Var3 = null;
                    } else {
                        n53Var3 = n53Var;
                    }
                    if (i20 != 0) {
                        j12 = kd7.c;
                    } else {
                        j12 = j3;
                    }
                    if (i23 != 0) {
                        z87Var3 = null;
                    } else {
                        z87Var3 = z87Var;
                    }
                    if (i26 != 0) {
                        j13 = kd7.c;
                    } else {
                        j13 = j4;
                    }
                    if (i29 != 0) {
                        i30 = 1;
                    }
                    if (i32 != 0) {
                        z4 = true;
                    } else {
                        z4 = z;
                    }
                    if (i35 != 0) {
                        i42 = Integer.MAX_VALUE;
                    } else {
                        i42 = i2;
                    }
                    if (i37 == 0) {
                    }
                    if ((i6 & 131072) != 0) {
                        hd7Var3 = (hd7) ra3Var.j(a);
                        i36 &= -29360129;
                    } else {
                        hd7Var3 = hd7Var;
                    }
                    z87Var4 = z87Var3;
                } else {
                    if (i44 != 0) {
                        lu4Var2 = iu4.b;
                    }
                    if (i8 != 0) {
                        j10 = ef1.j;
                    } else {
                        j10 = j;
                    }
                    if (i10 != 0) {
                        vvVar2 = null;
                    }
                    if (i12 != 0) {
                        j11 = kd7.c;
                    } else {
                        j11 = j5;
                    }
                    if (i15 != 0) {
                        n63Var2 = null;
                    }
                    if (i17 != 0) {
                        n53Var3 = null;
                    } else {
                        n53Var3 = n53Var;
                    }
                    if (i20 != 0) {
                        j12 = kd7.c;
                    } else {
                        j12 = j3;
                    }
                    if (i23 != 0) {
                        z87Var3 = null;
                    } else {
                        z87Var3 = z87Var;
                    }
                    if (i26 != 0) {
                        j13 = kd7.c;
                    } else {
                        j13 = j4;
                    }
                    if (i29 != 0) {
                        i30 = 1;
                    }
                    if (i32 != 0) {
                        z4 = true;
                    } else {
                        z4 = z;
                    }
                    if (i35 != 0) {
                        i42 = Integer.MAX_VALUE;
                    } else {
                        i42 = i2;
                    }
                    if (i37 == 0) {
                    }
                    if ((i6 & 131072) != 0) {
                        hd7Var3 = (hd7) ra3Var.j(a);
                        i36 &= -29360129;
                    } else {
                        hd7Var3 = hd7Var;
                    }
                    z87Var4 = z87Var3;
                }
                ra3Var.q();
                ra3Var.a0(-565217490);
                if (j10 != 16) {
                    i42 = i42;
                    i30 = i30;
                    jB = j10;
                } else {
                    ra3Var.a0(-565216717);
                    jB = hd7Var3.b();
                    if (jB != 16) {
                        jB = ((ef1) ra3Var.j(ao1.a)).a;
                    }
                    ra3Var.p(false);
                }
                ra3Var.p(false);
                n53 n53Var17 = n53Var3;
                int i411114 = i36 << 6;
                int i411115 = i30;
                int i411116 = i42;
                i5a.a(str, lu4Var2, hd7.e(hd7Var3, jB, j11, n63Var2, n53Var17, j12, z87Var4 != null ? z87Var4.a : 0, j13, 16609104), i411115, z4, i411116, i43, vvVar2, ra3Var, (i7 & 126) | ((i36 >> 9) & 7168) | (57344 & i411114) | (458752 & i411114) | (3670016 & i411114) | (i411114 & 29360128) | ((i7 << 18) & 1879048192), 256);
                i39 = i411116;
                z3 = z4;
                hd7Var2 = hd7Var3;
                j7 = j11;
                n63Var3 = n63Var2;
                j9 = j13;
                i40 = i43;
                z87Var2 = z87Var4;
                i41 = i411115;
                vvVar3 = vvVar2;
                lu4Var3 = lu4Var2;
                j8 = j12;
                n53Var2 = n53Var17;
                j6 = j10;
            } else {
                ra3Var.U();
                j6 = j;
                z87Var2 = z87Var;
                z3 = z;
                i39 = i2;
                i40 = i3;
                hd7Var2 = hd7Var;
                lu4Var3 = lu4Var2;
                j7 = j5;
                n63Var3 = n63Var2;
                j8 = j3;
                j9 = j4;
                i41 = i30;
                vvVar3 = vvVar2;
                n53Var2 = n53Var;
            }
            m16VarT = ra3Var.t();
            if (m16VarT != null) {
                m16VarT.d = new n93() { // from class: mc7
                    @Override // defpackage.n93
                    public final Object k(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iJ = hv9.j(i4 | 1);
                        int iJ2 = hv9.j(i5);
                        nc7.b(str, lu4Var3, j6, vvVar3, j7, n63Var3, n53Var2, j8, z87Var2, j9, i41, z3, i39, i40, hd7Var2, (ra3) obj, iJ, iJ2, i6);
                        return mm7.a;
                    }
                };
            }
        }
        i28 |= 384;
        i30 = i;
        i32 = i6 & 8192;
        if (i32 != 0) {
            i34 = i28 | 3072;
        } else {
            i33 = i28;
            if ((i5 & 3072) == 0) {
                i34 = i33 | (ra3Var.g(z) ? 2048 : 1024);
            } else {
                i34 = i33;
            }
        }
        i35 = i6 & 16384;
        if (i35 != 0) {
            i36 = i34;
            if ((i5 & 24576) == 0) {
                i36 |= ra3Var.d(i2) ? 16384 : 8192;
            }
            i37 = i6 & 32768;
            if (i37 != 0) {
                i36 |= 196608;
            } else if ((i5 & 196608) == 0) {
                if (ra3Var.d(i3)) {
                    i38 = 131072;
                } else {
                    i38 = 65536;
                }
                i36 |= i38;
            }
            if ((i6 & ShadeBlockUserService.DISABLE_EXPAND) != 0) {
                i36 |= 1572864;
            } else if ((i5 & 1572864) == 0) {
                i36 |= ra3Var.h(null) ? 1048576 : 524288;
            }
            if ((i5 & 12582912) != 0) {
                if ((i6 & 131072) == 0) {
                    i18 = 8388608;
                }
                i36 |= i18;
            }
            if ((i7 & 306783379) == 306783378) {
                z2 = true;
            } else {
                z2 = true;
            }
            if (ra3Var.R(i7 & 1, z2)) {
                ra3Var.W();
                if ((i4 & 1) != 0) {
                    if (i44 != 0) {
                        lu4Var2 = iu4.b;
                    }
                    if (i8 != 0) {
                        j10 = ef1.j;
                    } else {
                        j10 = j;
                    }
                    if (i10 != 0) {
                        vvVar2 = null;
                    }
                    if (i12 != 0) {
                        j11 = kd7.c;
                    } else {
                        j11 = j5;
                    }
                    if (i15 != 0) {
                        n63Var2 = null;
                    }
                    if (i17 != 0) {
                        n53Var3 = null;
                    } else {
                        n53Var3 = n53Var;
                    }
                    if (i20 != 0) {
                        j12 = kd7.c;
                    } else {
                        j12 = j3;
                    }
                    if (i23 != 0) {
                        z87Var3 = null;
                    } else {
                        z87Var3 = z87Var;
                    }
                    if (i26 != 0) {
                        j13 = kd7.c;
                    } else {
                        j13 = j4;
                    }
                    if (i29 != 0) {
                        i30 = 1;
                    }
                    if (i32 != 0) {
                        z4 = true;
                    } else {
                        z4 = z;
                    }
                    if (i35 != 0) {
                        i42 = Integer.MAX_VALUE;
                    } else {
                        i42 = i2;
                    }
                    if (i37 == 0) {
                    }
                    if ((i6 & 131072) != 0) {
                        hd7Var3 = (hd7) ra3Var.j(a);
                        i36 &= -29360129;
                    } else {
                        hd7Var3 = hd7Var;
                    }
                    z87Var4 = z87Var3;
                } else {
                    if (i44 != 0) {
                        lu4Var2 = iu4.b;
                    }
                    if (i8 != 0) {
                        j10 = ef1.j;
                    } else {
                        j10 = j;
                    }
                    if (i10 != 0) {
                        vvVar2 = null;
                    }
                    if (i12 != 0) {
                        j11 = kd7.c;
                    } else {
                        j11 = j5;
                    }
                    if (i15 != 0) {
                        n63Var2 = null;
                    }
                    if (i17 != 0) {
                        n53Var3 = null;
                    } else {
                        n53Var3 = n53Var;
                    }
                    if (i20 != 0) {
                        j12 = kd7.c;
                    } else {
                        j12 = j3;
                    }
                    if (i23 != 0) {
                        z87Var3 = null;
                    } else {
                        z87Var3 = z87Var;
                    }
                    if (i26 != 0) {
                        j13 = kd7.c;
                    } else {
                        j13 = j4;
                    }
                    if (i29 != 0) {
                        i30 = 1;
                    }
                    if (i32 != 0) {
                        z4 = true;
                    } else {
                        z4 = z;
                    }
                    if (i35 != 0) {
                        i42 = Integer.MAX_VALUE;
                    } else {
                        i42 = i2;
                    }
                    if (i37 == 0) {
                    }
                    if ((i6 & 131072) != 0) {
                        hd7Var3 = (hd7) ra3Var.j(a);
                        i36 &= -29360129;
                    } else {
                        hd7Var3 = hd7Var;
                    }
                    z87Var4 = z87Var3;
                }
                ra3Var.q();
                ra3Var.a0(-565217490);
                if (j10 != 16) {
                    i42 = i42;
                    i30 = i30;
                    jB = j10;
                } else {
                    ra3Var.a0(-565216717);
                    jB = hd7Var3.b();
                    if (jB != 16) {
                        jB = ((ef1) ra3Var.j(ao1.a)).a;
                    }
                    ra3Var.p(false);
                }
                ra3Var.p(false);
                n53 n53Var18 = n53Var3;
                int i411117 = i36 << 6;
                int i411118 = i30;
                int i411119 = i42;
                i5a.a(str, lu4Var2, hd7.e(hd7Var3, jB, j11, n63Var2, n53Var18, j12, z87Var4 != null ? z87Var4.a : 0, j13, 16609104), i411118, z4, i411119, i43, vvVar2, ra3Var, (i7 & 126) | ((i36 >> 9) & 7168) | (57344 & i411117) | (458752 & i411117) | (3670016 & i411117) | (i411117 & 29360128) | ((i7 << 18) & 1879048192), 256);
                i39 = i411119;
                z3 = z4;
                hd7Var2 = hd7Var3;
                j7 = j11;
                n63Var3 = n63Var2;
                j9 = j13;
                i40 = i43;
                z87Var2 = z87Var4;
                i41 = i411118;
                vvVar3 = vvVar2;
                lu4Var3 = lu4Var2;
                j8 = j12;
                n53Var2 = n53Var18;
                j6 = j10;
            } else {
                ra3Var.U();
                j6 = j;
                z87Var2 = z87Var;
                z3 = z;
                i39 = i2;
                i40 = i3;
                hd7Var2 = hd7Var;
                lu4Var3 = lu4Var2;
                j7 = j5;
                n63Var3 = n63Var2;
                j8 = j3;
                j9 = j4;
                i41 = i30;
                vvVar3 = vvVar2;
                n53Var2 = n53Var;
            }
            m16VarT = ra3Var.t();
            if (m16VarT != null) {
                m16VarT.d = new n93() { // from class: mc7
                    @Override // defpackage.n93
                    public final Object k(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iJ = hv9.j(i4 | 1);
                        int iJ2 = hv9.j(i5);
                        nc7.b(str, lu4Var3, j6, vvVar3, j7, n63Var3, n53Var2, j8, z87Var2, j9, i41, z3, i39, i40, hd7Var2, (ra3) obj, iJ, iJ2, i6);
                        return mm7.a;
                    }
                };
            }
        }
        i36 = i34 | 24576;
        i37 = i6 & 32768;
        if (i37 != 0) {
            i36 |= 196608;
        } else if ((i5 & 196608) == 0) {
            if (ra3Var.d(i3)) {
                i38 = 131072;
            } else {
                i38 = 65536;
            }
            i36 |= i38;
        }
        if ((i6 & ShadeBlockUserService.DISABLE_EXPAND) != 0) {
            i36 |= 1572864;
        } else if ((i5 & 1572864) == 0) {
            i36 |= ra3Var.h(null) ? 1048576 : 524288;
        }
        if ((i5 & 12582912) != 0) {
            if ((i6 & 131072) == 0) {
                i18 = 8388608;
            }
            i36 |= i18;
        }
        if ((i7 & 306783379) == 306783378) {
            z2 = true;
        } else {
            z2 = true;
        }
        if (ra3Var.R(i7 & 1, z2)) {
            ra3Var.W();
            if ((i4 & 1) != 0) {
                if (i44 != 0) {
                    lu4Var2 = iu4.b;
                }
                if (i8 != 0) {
                    j10 = ef1.j;
                } else {
                    j10 = j;
                }
                if (i10 != 0) {
                    vvVar2 = null;
                }
                if (i12 != 0) {
                    j11 = kd7.c;
                } else {
                    j11 = j5;
                }
                if (i15 != 0) {
                    n63Var2 = null;
                }
                if (i17 != 0) {
                    n53Var3 = null;
                } else {
                    n53Var3 = n53Var;
                }
                if (i20 != 0) {
                    j12 = kd7.c;
                } else {
                    j12 = j3;
                }
                if (i23 != 0) {
                    z87Var3 = null;
                } else {
                    z87Var3 = z87Var;
                }
                if (i26 != 0) {
                    j13 = kd7.c;
                } else {
                    j13 = j4;
                }
                if (i29 != 0) {
                    i30 = 1;
                }
                if (i32 != 0) {
                    z4 = true;
                } else {
                    z4 = z;
                }
                if (i35 != 0) {
                    i42 = Integer.MAX_VALUE;
                } else {
                    i42 = i2;
                }
                if (i37 == 0) {
                }
                if ((i6 & 131072) != 0) {
                    hd7Var3 = (hd7) ra3Var.j(a);
                    i36 &= -29360129;
                } else {
                    hd7Var3 = hd7Var;
                }
                z87Var4 = z87Var3;
            } else {
                if (i44 != 0) {
                    lu4Var2 = iu4.b;
                }
                if (i8 != 0) {
                    j10 = ef1.j;
                } else {
                    j10 = j;
                }
                if (i10 != 0) {
                    vvVar2 = null;
                }
                if (i12 != 0) {
                    j11 = kd7.c;
                } else {
                    j11 = j5;
                }
                if (i15 != 0) {
                    n63Var2 = null;
                }
                if (i17 != 0) {
                    n53Var3 = null;
                } else {
                    n53Var3 = n53Var;
                }
                if (i20 != 0) {
                    j12 = kd7.c;
                } else {
                    j12 = j3;
                }
                if (i23 != 0) {
                    z87Var3 = null;
                } else {
                    z87Var3 = z87Var;
                }
                if (i26 != 0) {
                    j13 = kd7.c;
                } else {
                    j13 = j4;
                }
                if (i29 != 0) {
                    i30 = 1;
                }
                if (i32 != 0) {
                    z4 = true;
                } else {
                    z4 = z;
                }
                if (i35 != 0) {
                    i42 = Integer.MAX_VALUE;
                } else {
                    i42 = i2;
                }
                if (i37 == 0) {
                }
                if ((i6 & 131072) != 0) {
                    hd7Var3 = (hd7) ra3Var.j(a);
                    i36 &= -29360129;
                } else {
                    hd7Var3 = hd7Var;
                }
                z87Var4 = z87Var3;
            }
            ra3Var.q();
            ra3Var.a0(-565217490);
            if (j10 != 16) {
                i42 = i42;
                i30 = i30;
                jB = j10;
            } else {
                ra3Var.a0(-565216717);
                jB = hd7Var3.b();
                if (jB != 16) {
                    jB = ((ef1) ra3Var.j(ao1.a)).a;
                }
                ra3Var.p(false);
            }
            ra3Var.p(false);
            n53 n53Var19 = n53Var3;
            int i4111110 = i36 << 6;
            int i4111111 = i30;
            int i4111112 = i42;
            i5a.a(str, lu4Var2, hd7.e(hd7Var3, jB, j11, n63Var2, n53Var19, j12, z87Var4 != null ? z87Var4.a : 0, j13, 16609104), i4111111, z4, i4111112, i43, vvVar2, ra3Var, (i7 & 126) | ((i36 >> 9) & 7168) | (57344 & i4111110) | (458752 & i4111110) | (3670016 & i4111110) | (i4111110 & 29360128) | ((i7 << 18) & 1879048192), 256);
            i39 = i4111112;
            z3 = z4;
            hd7Var2 = hd7Var3;
            j7 = j11;
            n63Var3 = n63Var2;
            j9 = j13;
            i40 = i43;
            z87Var2 = z87Var4;
            i41 = i4111111;
            vvVar3 = vvVar2;
            lu4Var3 = lu4Var2;
            j8 = j12;
            n53Var2 = n53Var19;
            j6 = j10;
        } else {
            ra3Var.U();
            j6 = j;
            z87Var2 = z87Var;
            z3 = z;
            i39 = i2;
            i40 = i3;
            hd7Var2 = hd7Var;
            lu4Var3 = lu4Var2;
            j7 = j5;
            n63Var3 = n63Var2;
            j8 = j3;
            j9 = j4;
            i41 = i30;
            vvVar3 = vvVar2;
            n53Var2 = n53Var;
        }
        m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new n93() { // from class: mc7
                @Override // defpackage.n93
                public final Object k(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iJ = hv9.j(i4 | 1);
                    int iJ2 = hv9.j(i5);
                    nc7.b(str, lu4Var3, j6, vvVar3, j7, n63Var3, n53Var2, j8, z87Var2, j9, i41, z3, i39, i40, hd7Var2, (ra3) obj, iJ, iJ2, i6);
                    return mm7.a;
                }
            };
        }
    }
}
