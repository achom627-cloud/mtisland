package defpackage;

import com.google.android.gms.common.api.Status;
import com.pryshedko.mtisland.utils.shizuku.ShadeBlockUserService;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class s8a {
    public static kt3 a;

    /* JADX WARN: Code duplicated, block: B:37:0x0064  */
    /* JADX WARN: Code duplicated, block: B:40:0x006c  */
    /* JADX WARN: Code duplicated, block: B:42:0x0070  */
    /* JADX WARN: Code duplicated, block: B:44:0x0073  */
    /* JADX WARN: Code duplicated, block: B:46:0x007b  */
    /* JADX WARN: Code duplicated, block: B:47:0x007e  */
    /* JADX WARN: Code duplicated, block: B:51:0x0086  */
    /* JADX WARN: Code duplicated, block: B:54:0x0091  */
    /* JADX WARN: Code duplicated, block: B:57:0x009b  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:68:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:77:0x00e6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:78:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:79:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:82:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:84:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:86:0x0103  */
    /* JADX WARN: Code duplicated, block: B:89:0x0114  */
    /* JADX WARN: Code duplicated, block: B:91:0x0118  */
    /* JADX WARN: Code duplicated, block: B:94:0x016a  */
    /* JADX WARN: Code duplicated, block: B:97:0x017f  */
    /* JADX WARN: Code duplicated, block: B:99:? A[RETURN, SYNTHETIC] */
    public static final void a(lu4 lu4Var, v94 v94Var, wf5 wf5Var, ms msVar, z20 z20Var, v03 v03Var, boolean z, ie ieVar, z83 z83Var, ra3 ra3Var, int i, int i2) {
        lu4 lu4Var2;
        int i3;
        v94 v94VarA;
        wf5 wf5Var2;
        int i4;
        int i5;
        z20 z20Var2;
        int i6;
        int i7;
        boolean z2;
        boolean z3;
        lu4 lu4Var3;
        v94 v94Var2;
        wf5 wf5Var3;
        z20 z20Var3;
        ms msVar2;
        v03 v03Var2;
        ie ieVar2;
        m16 m16VarT;
        lu4 lu4Var4;
        q82 q82VarA;
        boolean zF;
        Object objO;
        v03 v03Var3;
        wf5 wf5Var4;
        ie ieVarB;
        ms msVar3;
        z20 z20Var4;
        int i8;
        boolean z4;
        int i9;
        ra3Var.c0(53695811);
        int i10 = i2 & 1;
        if (i10 != 0) {
            i3 = i | 6;
            lu4Var2 = lu4Var;
        } else if ((i & 6) == 0) {
            lu4Var2 = lu4Var;
            i3 = (ra3Var.f(lu4Var2) ? 4 : 2) | i;
        } else {
            lu4Var2 = lu4Var;
            i3 = i;
        }
        if ((i & 48) == 0) {
            if ((i2 & 2) == 0) {
                v94VarA = v94Var;
                int i11 = ra3Var.f(v94VarA) ? 32 : 16;
                i3 |= i11;
            } else {
                v94VarA = v94Var;
            }
            i3 |= i11;
        } else {
            v94VarA = v94Var;
        }
        int i12 = i2 & 4;
        if (i12 == 0) {
            if ((i & 384) == 0) {
                wf5Var2 = wf5Var;
                i3 |= ra3Var.f(wf5Var2) ? 256 : 128;
            }
            i4 = i3 | 3072;
            if ((i & 24576) == 0) {
                i4 = i3 | 11264;
            }
            i5 = i2 & 32;
            if (i5 != 0) {
                if ((196608 & i) == 0) {
                    z20Var2 = z20Var;
                    if (ra3Var.f(z20Var2)) {
                        i6 = 131072;
                    } else {
                        i6 = ShadeBlockUserService.DISABLE_EXPAND;
                    }
                    i4 |= i6;
                }
                if ((1572864 & i) == 0) {
                    i4 |= 524288;
                }
                i7 = 12582912 | i4;
                if ((100663296 & i) == 0) {
                    i7 = 46137344 | i4;
                }
                if ((805306368 & i) == 0) {
                    if (ra3Var.h(z83Var)) {
                        i9 = 536870912;
                    } else {
                        i9 = 268435456;
                    }
                    i7 |= i9;
                }
                if ((306783379 & i7) != 306783378) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (ra3Var.R(i7 & 1, z2)) {
                    ra3Var.W();
                    if ((i & 1) != 0 || ra3Var.A()) {
                        if (i10 != 0) {
                            lu4Var4 = iu4.b;
                        } else {
                            lu4Var4 = lu4Var2;
                        }
                        if ((i2 & 2) != 0) {
                            i7 &= -113;
                            v94VarA = y94.a(0, 0, 3, ra3Var);
                        }
                        if (i12 != 0) {
                            wf5Var2 = new wf5(0.0f, 0.0f, 0.0f, 0.0f);
                        }
                        if (i5 != 0) {
                            z20Var2 = ro3.h0;
                        }
                        q82VarA = sy6.a(ra3Var);
                        zF = ra3Var.f(q82VarA);
                        objO = ra3Var.O();
                        if (zF || objO == wk1.a) {
                            objO = new g92(q82VarA);
                            ra3Var.k0(objO);
                        }
                        g92 g92Var = (g92) objO;
                        int i13 = i7 & (-238608385);
                        v03Var3 = g92Var;
                        wf5Var4 = wf5Var2;
                        ieVarB = kf5.b(ra3Var);
                        z20 z20Var5 = z20Var2;
                        msVar3 = i18.c;
                        z20Var4 = z20Var5;
                        i8 = i13;
                        z4 = true;
                    } else {
                        ra3Var.U();
                        if ((i2 & 2) != 0) {
                            i7 &= -113;
                        }
                        v03Var3 = v03Var;
                        z4 = z;
                        i8 = i7 & (-238608385);
                        lu4Var4 = lu4Var2;
                        wf5Var4 = wf5Var2;
                        z20Var4 = z20Var2;
                        msVar3 = msVar;
                        ieVarB = ieVar;
                    }
                    ra3Var.q();
                    lu4 lu4Var5 = lu4Var4;
                    v94 v94Var3 = v94VarA;
                    v03 v03Var4 = v03Var3;
                    l9a.a(lu4Var5, v94Var3, wf5Var4, true, v03Var4, z4, ieVarB, z20Var4, msVar3, null, null, z83Var, ra3Var, ((i8 << 12) & 1879048192) | (i8 & 14) | 24576 | (i8 & 112) | (i8 & 896) | (i8 & 7168) | ((i8 >> 3) & 3670016), (i8 >> 18) & 7168, 6400);
                    ie ieVar3 = ieVarB;
                    v03Var2 = v03Var4;
                    msVar2 = msVar3;
                    ieVar2 = ieVar3;
                    z20 z20Var6 = z20Var4;
                    z3 = z4;
                    z20Var3 = z20Var6;
                    wf5Var3 = wf5Var4;
                    v94Var2 = v94Var3;
                    lu4Var3 = lu4Var5;
                } else {
                    ra3Var.U();
                    z3 = z;
                    lu4Var3 = lu4Var2;
                    v94Var2 = v94VarA;
                    wf5Var3 = wf5Var2;
                    z20Var3 = z20Var2;
                    msVar2 = msVar;
                    v03Var2 = v03Var;
                    ieVar2 = ieVar;
                }
                m16VarT = ra3Var.t();
                if (m16VarT != null) {
                    m16VarT.d = new la0(lu4Var3, v94Var2, wf5Var3, msVar2, z20Var3, v03Var2, z3, ieVar2, z83Var, i, i2, 2);
                }
            }
            i4 |= 196608;
            z20Var2 = z20Var;
            if ((1572864 & i) == 0) {
                i4 |= 524288;
            }
            i7 = 12582912 | i4;
            if ((100663296 & i) == 0) {
                i7 = 46137344 | i4;
            }
            if ((805306368 & i) == 0) {
                if (ra3Var.h(z83Var)) {
                    i9 = 536870912;
                } else {
                    i9 = 268435456;
                }
                i7 |= i9;
            }
            if ((306783379 & i7) != 306783378) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (ra3Var.R(i7 & 1, z2)) {
                ra3Var.W();
                if ((i & 1) != 0) {
                    if (i10 != 0) {
                        lu4Var4 = iu4.b;
                    } else {
                        lu4Var4 = lu4Var2;
                    }
                    if ((i2 & 2) != 0) {
                        i7 &= -113;
                        v94VarA = y94.a(0, 0, 3, ra3Var);
                    }
                    if (i12 != 0) {
                        wf5Var2 = new wf5(0.0f, 0.0f, 0.0f, 0.0f);
                    }
                    if (i5 != 0) {
                        z20Var2 = ro3.h0;
                    }
                    q82VarA = sy6.a(ra3Var);
                    zF = ra3Var.f(q82VarA);
                    objO = ra3Var.O();
                    if (zF) {
                        objO = new g92(q82VarA);
                        ra3Var.k0(objO);
                    } else {
                        objO = new g92(q82VarA);
                        ra3Var.k0(objO);
                    }
                    g92 g92Var2 = (g92) objO;
                    int i14 = i7 & (-238608385);
                    v03Var3 = g92Var2;
                    wf5Var4 = wf5Var2;
                    ieVarB = kf5.b(ra3Var);
                    z20 z20Var7 = z20Var2;
                    msVar3 = i18.c;
                    z20Var4 = z20Var7;
                    i8 = i14;
                    z4 = true;
                } else {
                    if (i10 != 0) {
                        lu4Var4 = iu4.b;
                    } else {
                        lu4Var4 = lu4Var2;
                    }
                    if ((i2 & 2) != 0) {
                        i7 &= -113;
                        v94VarA = y94.a(0, 0, 3, ra3Var);
                    }
                    if (i12 != 0) {
                        wf5Var2 = new wf5(0.0f, 0.0f, 0.0f, 0.0f);
                    }
                    if (i5 != 0) {
                        z20Var2 = ro3.h0;
                    }
                    q82VarA = sy6.a(ra3Var);
                    zF = ra3Var.f(q82VarA);
                    objO = ra3Var.O();
                    if (zF) {
                        objO = new g92(q82VarA);
                        ra3Var.k0(objO);
                    } else {
                        objO = new g92(q82VarA);
                        ra3Var.k0(objO);
                    }
                    g92 g92Var3 = (g92) objO;
                    int i15 = i7 & (-238608385);
                    v03Var3 = g92Var3;
                    wf5Var4 = wf5Var2;
                    ieVarB = kf5.b(ra3Var);
                    z20 z20Var8 = z20Var2;
                    msVar3 = i18.c;
                    z20Var4 = z20Var8;
                    i8 = i15;
                    z4 = true;
                }
                ra3Var.q();
                lu4 lu4Var6 = lu4Var4;
                v94 v94Var4 = v94VarA;
                v03 v03Var5 = v03Var3;
                l9a.a(lu4Var6, v94Var4, wf5Var4, true, v03Var5, z4, ieVarB, z20Var4, msVar3, null, null, z83Var, ra3Var, ((i8 << 12) & 1879048192) | (i8 & 14) | 24576 | (i8 & 112) | (i8 & 896) | (i8 & 7168) | ((i8 >> 3) & 3670016), (i8 >> 18) & 7168, 6400);
                ie ieVar4 = ieVarB;
                v03Var2 = v03Var5;
                msVar2 = msVar3;
                ieVar2 = ieVar4;
                z20 z20Var9 = z20Var4;
                z3 = z4;
                z20Var3 = z20Var9;
                wf5Var3 = wf5Var4;
                v94Var2 = v94Var4;
                lu4Var3 = lu4Var6;
            } else {
                ra3Var.U();
                z3 = z;
                lu4Var3 = lu4Var2;
                v94Var2 = v94VarA;
                wf5Var3 = wf5Var2;
                z20Var3 = z20Var2;
                msVar2 = msVar;
                v03Var2 = v03Var;
                ieVar2 = ieVar;
            }
            m16VarT = ra3Var.t();
            if (m16VarT != null) {
                m16VarT.d = new la0(lu4Var3, v94Var2, wf5Var3, msVar2, z20Var3, v03Var2, z3, ieVar2, z83Var, i, i2, 2);
            }
        }
        i3 |= 384;
        wf5Var2 = wf5Var;
        i4 = i3 | 3072;
        if ((i & 24576) == 0) {
            i4 = i3 | 11264;
        }
        i5 = i2 & 32;
        if (i5 != 0) {
            if ((196608 & i) == 0) {
                z20Var2 = z20Var;
                if (ra3Var.f(z20Var2)) {
                    i6 = 131072;
                } else {
                    i6 = ShadeBlockUserService.DISABLE_EXPAND;
                }
                i4 |= i6;
            }
            if ((1572864 & i) == 0) {
                i4 |= 524288;
            }
            i7 = 12582912 | i4;
            if ((100663296 & i) == 0) {
                i7 = 46137344 | i4;
            }
            if ((805306368 & i) == 0) {
                if (ra3Var.h(z83Var)) {
                    i9 = 536870912;
                } else {
                    i9 = 268435456;
                }
                i7 |= i9;
            }
            if ((306783379 & i7) != 306783378) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (ra3Var.R(i7 & 1, z2)) {
                ra3Var.W();
                if ((i & 1) != 0) {
                    if (i10 != 0) {
                        lu4Var4 = iu4.b;
                    } else {
                        lu4Var4 = lu4Var2;
                    }
                    if ((i2 & 2) != 0) {
                        i7 &= -113;
                        v94VarA = y94.a(0, 0, 3, ra3Var);
                    }
                    if (i12 != 0) {
                        wf5Var2 = new wf5(0.0f, 0.0f, 0.0f, 0.0f);
                    }
                    if (i5 != 0) {
                        z20Var2 = ro3.h0;
                    }
                    q82VarA = sy6.a(ra3Var);
                    zF = ra3Var.f(q82VarA);
                    objO = ra3Var.O();
                    if (zF) {
                        objO = new g92(q82VarA);
                        ra3Var.k0(objO);
                    } else {
                        objO = new g92(q82VarA);
                        ra3Var.k0(objO);
                    }
                    g92 g92Var4 = (g92) objO;
                    int i16 = i7 & (-238608385);
                    v03Var3 = g92Var4;
                    wf5Var4 = wf5Var2;
                    ieVarB = kf5.b(ra3Var);
                    z20 z20Var10 = z20Var2;
                    msVar3 = i18.c;
                    z20Var4 = z20Var10;
                    i8 = i16;
                    z4 = true;
                } else {
                    if (i10 != 0) {
                        lu4Var4 = iu4.b;
                    } else {
                        lu4Var4 = lu4Var2;
                    }
                    if ((i2 & 2) != 0) {
                        i7 &= -113;
                        v94VarA = y94.a(0, 0, 3, ra3Var);
                    }
                    if (i12 != 0) {
                        wf5Var2 = new wf5(0.0f, 0.0f, 0.0f, 0.0f);
                    }
                    if (i5 != 0) {
                        z20Var2 = ro3.h0;
                    }
                    q82VarA = sy6.a(ra3Var);
                    zF = ra3Var.f(q82VarA);
                    objO = ra3Var.O();
                    if (zF) {
                        objO = new g92(q82VarA);
                        ra3Var.k0(objO);
                    } else {
                        objO = new g92(q82VarA);
                        ra3Var.k0(objO);
                    }
                    g92 g92Var5 = (g92) objO;
                    int i17 = i7 & (-238608385);
                    v03Var3 = g92Var5;
                    wf5Var4 = wf5Var2;
                    ieVarB = kf5.b(ra3Var);
                    z20 z20Var11 = z20Var2;
                    msVar3 = i18.c;
                    z20Var4 = z20Var11;
                    i8 = i17;
                    z4 = true;
                }
                ra3Var.q();
                lu4 lu4Var7 = lu4Var4;
                v94 v94Var5 = v94VarA;
                v03 v03Var6 = v03Var3;
                l9a.a(lu4Var7, v94Var5, wf5Var4, true, v03Var6, z4, ieVarB, z20Var4, msVar3, null, null, z83Var, ra3Var, ((i8 << 12) & 1879048192) | (i8 & 14) | 24576 | (i8 & 112) | (i8 & 896) | (i8 & 7168) | ((i8 >> 3) & 3670016), (i8 >> 18) & 7168, 6400);
                ie ieVar5 = ieVarB;
                v03Var2 = v03Var6;
                msVar2 = msVar3;
                ieVar2 = ieVar5;
                z20 z20Var12 = z20Var4;
                z3 = z4;
                z20Var3 = z20Var12;
                wf5Var3 = wf5Var4;
                v94Var2 = v94Var5;
                lu4Var3 = lu4Var7;
            } else {
                ra3Var.U();
                z3 = z;
                lu4Var3 = lu4Var2;
                v94Var2 = v94VarA;
                wf5Var3 = wf5Var2;
                z20Var3 = z20Var2;
                msVar2 = msVar;
                v03Var2 = v03Var;
                ieVar2 = ieVar;
            }
            m16VarT = ra3Var.t();
            if (m16VarT != null) {
                m16VarT.d = new la0(lu4Var3, v94Var2, wf5Var3, msVar2, z20Var3, v03Var2, z3, ieVar2, z83Var, i, i2, 2);
            }
        }
        i4 |= 196608;
        z20Var2 = z20Var;
        if ((1572864 & i) == 0) {
            i4 |= 524288;
        }
        i7 = 12582912 | i4;
        if ((100663296 & i) == 0) {
            i7 = 46137344 | i4;
        }
        if ((805306368 & i) == 0) {
            if (ra3Var.h(z83Var)) {
                i9 = 536870912;
            } else {
                i9 = 268435456;
            }
            i7 |= i9;
        }
        if ((306783379 & i7) != 306783378) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (ra3Var.R(i7 & 1, z2)) {
            ra3Var.W();
            if ((i & 1) != 0) {
                if (i10 != 0) {
                    lu4Var4 = iu4.b;
                } else {
                    lu4Var4 = lu4Var2;
                }
                if ((i2 & 2) != 0) {
                    i7 &= -113;
                    v94VarA = y94.a(0, 0, 3, ra3Var);
                }
                if (i12 != 0) {
                    wf5Var2 = new wf5(0.0f, 0.0f, 0.0f, 0.0f);
                }
                if (i5 != 0) {
                    z20Var2 = ro3.h0;
                }
                q82VarA = sy6.a(ra3Var);
                zF = ra3Var.f(q82VarA);
                objO = ra3Var.O();
                if (zF) {
                    objO = new g92(q82VarA);
                    ra3Var.k0(objO);
                } else {
                    objO = new g92(q82VarA);
                    ra3Var.k0(objO);
                }
                g92 g92Var6 = (g92) objO;
                int i18 = i7 & (-238608385);
                v03Var3 = g92Var6;
                wf5Var4 = wf5Var2;
                ieVarB = kf5.b(ra3Var);
                z20 z20Var13 = z20Var2;
                msVar3 = i18.c;
                z20Var4 = z20Var13;
                i8 = i18;
                z4 = true;
            } else {
                if (i10 != 0) {
                    lu4Var4 = iu4.b;
                } else {
                    lu4Var4 = lu4Var2;
                }
                if ((i2 & 2) != 0) {
                    i7 &= -113;
                    v94VarA = y94.a(0, 0, 3, ra3Var);
                }
                if (i12 != 0) {
                    wf5Var2 = new wf5(0.0f, 0.0f, 0.0f, 0.0f);
                }
                if (i5 != 0) {
                    z20Var2 = ro3.h0;
                }
                q82VarA = sy6.a(ra3Var);
                zF = ra3Var.f(q82VarA);
                objO = ra3Var.O();
                if (zF) {
                    objO = new g92(q82VarA);
                    ra3Var.k0(objO);
                } else {
                    objO = new g92(q82VarA);
                    ra3Var.k0(objO);
                }
                g92 g92Var7 = (g92) objO;
                int i19 = i7 & (-238608385);
                v03Var3 = g92Var7;
                wf5Var4 = wf5Var2;
                ieVarB = kf5.b(ra3Var);
                z20 z20Var14 = z20Var2;
                msVar3 = i18.c;
                z20Var4 = z20Var14;
                i8 = i19;
                z4 = true;
            }
            ra3Var.q();
            lu4 lu4Var8 = lu4Var4;
            v94 v94Var6 = v94VarA;
            v03 v03Var7 = v03Var3;
            l9a.a(lu4Var8, v94Var6, wf5Var4, true, v03Var7, z4, ieVarB, z20Var4, msVar3, null, null, z83Var, ra3Var, ((i8 << 12) & 1879048192) | (i8 & 14) | 24576 | (i8 & 112) | (i8 & 896) | (i8 & 7168) | ((i8 >> 3) & 3670016), (i8 >> 18) & 7168, 6400);
            ie ieVar6 = ieVarB;
            v03Var2 = v03Var7;
            msVar2 = msVar3;
            ieVar2 = ieVar6;
            z20 z20Var15 = z20Var4;
            z3 = z4;
            z20Var3 = z20Var15;
            wf5Var3 = wf5Var4;
            v94Var2 = v94Var6;
            lu4Var3 = lu4Var8;
        } else {
            ra3Var.U();
            z3 = z;
            lu4Var3 = lu4Var2;
            v94Var2 = v94VarA;
            wf5Var3 = wf5Var2;
            z20Var3 = z20Var2;
            msVar2 = msVar;
            v03Var2 = v03Var;
            ieVar2 = ieVar;
        }
        m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new la0(lu4Var3, v94Var2, wf5Var3, msVar2, z20Var3, v03Var2, z3, ieVar2, z83Var, i, i2, 2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0141  */
    /* JADX WARN: Code duplicated, block: B:106:0x018a  */
    /* JADX WARN: Code duplicated, block: B:109:0x019c  */
    /* JADX WARN: Code duplicated, block: B:111:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:19:0x0038  */
    /* JADX WARN: Code duplicated, block: B:21:0x003d  */
    /* JADX WARN: Code duplicated, block: B:23:0x0041  */
    /* JADX WARN: Code duplicated, block: B:25:0x0049  */
    /* JADX WARN: Code duplicated, block: B:26:0x004c  */
    /* JADX WARN: Code duplicated, block: B:30:0x0055  */
    /* JADX WARN: Code duplicated, block: B:32:0x0059  */
    /* JADX WARN: Code duplicated, block: B:34:0x0061  */
    /* JADX WARN: Code duplicated, block: B:35:0x0064  */
    /* JADX WARN: Code duplicated, block: B:38:0x006a  */
    /* JADX WARN: Code duplicated, block: B:41:0x0072  */
    /* JADX WARN: Code duplicated, block: B:43:0x0076  */
    /* JADX WARN: Code duplicated, block: B:45:0x0079  */
    /* JADX WARN: Code duplicated, block: B:47:0x0081  */
    /* JADX WARN: Code duplicated, block: B:48:0x0084  */
    /* JADX WARN: Code duplicated, block: B:52:0x008e  */
    /* JADX WARN: Code duplicated, block: B:54:0x0094  */
    /* JADX WARN: Code duplicated, block: B:56:0x0099  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:67:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:71:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:73:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:84:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:86:0x0102  */
    /* JADX WARN: Code duplicated, block: B:88:0x010c  */
    /* JADX WARN: Code duplicated, block: B:91:0x0117  */
    /* JADX WARN: Code duplicated, block: B:93:0x011e  */
    /* JADX WARN: Code duplicated, block: B:96:0x012f  */
    /* JADX WARN: Code duplicated, block: B:98:0x0133  */
    public static final void b(lu4 lu4Var, v94 v94Var, wf5 wf5Var, ks ksVar, a30 a30Var, v03 v03Var, boolean z, ie ieVar, z83 z83Var, ra3 ra3Var, int i, int i2) {
        int i3;
        v94 v94VarA;
        int i4;
        int i5;
        wf5 wf5Var2;
        int i6;
        int i7;
        ks ksVar2;
        int i8;
        a30 a30Var2;
        int i9;
        int i10;
        int i11;
        boolean z2;
        int i12;
        int i13;
        int i14;
        boolean z3;
        ie ieVar2;
        v94 v94Var2;
        ks ksVar3;
        boolean z4;
        wf5 wf5Var3;
        v03 v03Var2;
        a30 a30Var3;
        m16 m16VarT;
        q82 q82VarA;
        boolean zF;
        Object objO;
        v03 v03Var3;
        wf5 wf5Var4;
        ie ieVarB;
        int i15;
        boolean z5;
        ra3Var.c0(-1884325601);
        if ((i & 6) == 0) {
            i3 = (ra3Var.f(lu4Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i2 & 2) == 0) {
            v94VarA = v94Var;
            int i16 = ra3Var.f(v94VarA) ? 32 : 16;
            i4 = i3 | i16;
            i5 = i2 & 4;
            if (i5 != 0) {
                if ((i & 384) == 0) {
                    wf5Var2 = wf5Var;
                    if (ra3Var.f(wf5Var2)) {
                        i6 = 256;
                    } else {
                        i6 = 128;
                    }
                    i4 |= i6;
                }
                i7 = i4 | 3072;
                if ((i & 24576) == 0) {
                    if ((i2 & 16) == 0) {
                        ksVar2 = ksVar;
                        int i17 = ra3Var.f(ksVar2) ? 16384 : 8192;
                        i7 |= i17;
                    } else {
                        ksVar2 = ksVar;
                    }
                    i7 |= i17;
                } else {
                    ksVar2 = ksVar;
                }
                i8 = i2 & 32;
                if (i8 != 0) {
                    if ((196608 & i) == 0) {
                        a30Var2 = a30Var;
                        if (ra3Var.f(a30Var2)) {
                            i9 = 131072;
                        } else {
                            i9 = ShadeBlockUserService.DISABLE_EXPAND;
                        }
                        i7 |= i9;
                    }
                    i10 = 524288 | i7;
                    i11 = i2 & 128;
                    if (i11 != 0) {
                        if ((12582912 & i) == 0) {
                            z2 = z;
                            if (ra3Var.g(z2)) {
                                i12 = 8388608;
                            } else {
                                i12 = 4194304;
                            }
                            i10 |= i12;
                        }
                        int i18 = i10 | 33554432;
                        if (ra3Var.h(z83Var)) {
                            i13 = 536870912;
                        } else {
                            i13 = 268435456;
                        }
                        i14 = i18 | i13;
                        if ((306783379 & i14) != 306783378) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (ra3Var.R(i14 & 1, z3)) {
                            ra3Var.W();
                            if ((i & 1) != 0 || ra3Var.A()) {
                                if ((i2 & 2) != 0) {
                                    i14 &= -113;
                                    v94VarA = y94.a(0, 0, 3, ra3Var);
                                }
                                if (i5 != 0) {
                                    wf5Var2 = new wf5(0.0f, 0.0f, 0.0f, 0.0f);
                                }
                                if ((i2 & 16) != 0) {
                                    i14 &= -57345;
                                    ksVar2 = i18.a;
                                }
                                if (i8 != 0) {
                                    a30Var2 = ro3.e0;
                                }
                                q82VarA = sy6.a(ra3Var);
                                zF = ra3Var.f(q82VarA);
                                objO = ra3Var.O();
                                if (zF || objO == wk1.a) {
                                    objO = new g92(q82VarA);
                                    ra3Var.k0(objO);
                                }
                                v03Var3 = (g92) objO;
                                boolean z6 = i11 == 0 ? z2 : true;
                                wf5Var4 = wf5Var2;
                                ieVarB = kf5.b(ra3Var);
                                i15 = i14 & (-238551041);
                                z5 = z6;
                            } else {
                                ra3Var.U();
                                if ((i2 & 2) != 0) {
                                    i14 &= -113;
                                }
                                if ((i2 & 16) != 0) {
                                    i14 &= -57345;
                                }
                                z5 = z2;
                                wf5Var4 = wf5Var2;
                                ieVarB = ieVar;
                                i15 = i14 & (-238551041);
                                v03Var3 = v03Var;
                            }
                            ks ksVar4 = ksVar2;
                            ra3Var.q();
                            v94 v94Var3 = v94VarA;
                            v03 v03Var4 = v03Var3;
                            l9a.a(lu4Var, v94Var3, wf5Var4, false, v03Var4, z5, ieVarB, null, null, a30Var2, ksVar4, z83Var, ra3Var, (i15 & 14) | 24576 | (i15 & 112) | (i15 & 896) | 3072 | ((i15 >> 3) & 3670016), ((i15 >> 12) & 112) | ((i15 >> 6) & 896) | ((i15 >> 18) & 7168), 1792);
                            wf5Var3 = wf5Var4;
                            z4 = z5;
                            ieVar2 = ieVarB;
                            v94Var2 = v94Var3;
                            v03Var2 = v03Var4;
                            ksVar3 = ksVar4;
                        } else {
                            ra3Var.U();
                            ieVar2 = ieVar;
                            v94Var2 = v94VarA;
                            ksVar3 = ksVar2;
                            z4 = z2;
                            wf5Var3 = wf5Var2;
                            v03Var2 = v03Var;
                        }
                        a30Var3 = a30Var2;
                        m16VarT = ra3Var.t();
                        if (m16VarT != null) {
                            m16VarT.d = new la0(lu4Var, v94Var2, wf5Var3, ksVar3, a30Var3, v03Var2, z4, ieVar2, z83Var, i, i2, 1);
                        }
                    }
                    i10 = 13107200 | i7;
                    z2 = z;
                    int i19 = i10 | 33554432;
                    if (ra3Var.h(z83Var)) {
                        i13 = 536870912;
                    } else {
                        i13 = 268435456;
                    }
                    i14 = i19 | i13;
                    if ((306783379 & i14) != 306783378) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (ra3Var.R(i14 & 1, z3)) {
                        ra3Var.W();
                        if ((i & 1) != 0) {
                            if ((i2 & 2) != 0) {
                                i14 &= -113;
                                v94VarA = y94.a(0, 0, 3, ra3Var);
                            }
                            if (i5 != 0) {
                                wf5Var2 = new wf5(0.0f, 0.0f, 0.0f, 0.0f);
                            }
                            if ((i2 & 16) != 0) {
                                i14 &= -57345;
                                ksVar2 = i18.a;
                            }
                            if (i8 != 0) {
                                a30Var2 = ro3.e0;
                            }
                            q82VarA = sy6.a(ra3Var);
                            zF = ra3Var.f(q82VarA);
                            objO = ra3Var.O();
                            if (zF) {
                                objO = new g92(q82VarA);
                                ra3Var.k0(objO);
                            } else {
                                objO = new g92(q82VarA);
                                ra3Var.k0(objO);
                            }
                            v03Var3 = (g92) objO;
                            if (i11 == 0) {
                            }
                            wf5Var4 = wf5Var2;
                            ieVarB = kf5.b(ra3Var);
                            i15 = i14 & (-238551041);
                            z5 = z6;
                        } else {
                            if ((i2 & 2) != 0) {
                                i14 &= -113;
                                v94VarA = y94.a(0, 0, 3, ra3Var);
                            }
                            if (i5 != 0) {
                                wf5Var2 = new wf5(0.0f, 0.0f, 0.0f, 0.0f);
                            }
                            if ((i2 & 16) != 0) {
                                i14 &= -57345;
                                ksVar2 = i18.a;
                            }
                            if (i8 != 0) {
                                a30Var2 = ro3.e0;
                            }
                            q82VarA = sy6.a(ra3Var);
                            zF = ra3Var.f(q82VarA);
                            objO = ra3Var.O();
                            if (zF) {
                                objO = new g92(q82VarA);
                                ra3Var.k0(objO);
                            } else {
                                objO = new g92(q82VarA);
                                ra3Var.k0(objO);
                            }
                            v03Var3 = (g92) objO;
                            if (i11 == 0) {
                            }
                            wf5Var4 = wf5Var2;
                            ieVarB = kf5.b(ra3Var);
                            i15 = i14 & (-238551041);
                            z5 = z6;
                        }
                        ks ksVar5 = ksVar2;
                        ra3Var.q();
                        v94 v94Var4 = v94VarA;
                        v03 v03Var5 = v03Var3;
                        l9a.a(lu4Var, v94Var4, wf5Var4, false, v03Var5, z5, ieVarB, null, null, a30Var2, ksVar5, z83Var, ra3Var, (i15 & 14) | 24576 | (i15 & 112) | (i15 & 896) | 3072 | ((i15 >> 3) & 3670016), ((i15 >> 12) & 112) | ((i15 >> 6) & 896) | ((i15 >> 18) & 7168), 1792);
                        wf5Var3 = wf5Var4;
                        z4 = z5;
                        ieVar2 = ieVarB;
                        v94Var2 = v94Var4;
                        v03Var2 = v03Var5;
                        ksVar3 = ksVar5;
                    } else {
                        ra3Var.U();
                        ieVar2 = ieVar;
                        v94Var2 = v94VarA;
                        ksVar3 = ksVar2;
                        z4 = z2;
                        wf5Var3 = wf5Var2;
                        v03Var2 = v03Var;
                    }
                    a30Var3 = a30Var2;
                    m16VarT = ra3Var.t();
                    if (m16VarT != null) {
                        m16VarT.d = new la0(lu4Var, v94Var2, wf5Var3, ksVar3, a30Var3, v03Var2, z4, ieVar2, z83Var, i, i2, 1);
                    }
                }
                i7 |= 196608;
                a30Var2 = a30Var;
                i10 = 524288 | i7;
                i11 = i2 & 128;
                if (i11 != 0) {
                    if ((12582912 & i) == 0) {
                        z2 = z;
                        if (ra3Var.g(z2)) {
                            i12 = 8388608;
                        } else {
                            i12 = 4194304;
                        }
                        i10 |= i12;
                    }
                    int i110 = i10 | 33554432;
                    if (ra3Var.h(z83Var)) {
                        i13 = 536870912;
                    } else {
                        i13 = 268435456;
                    }
                    i14 = i110 | i13;
                    if ((306783379 & i14) != 306783378) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (ra3Var.R(i14 & 1, z3)) {
                        ra3Var.W();
                        if ((i & 1) != 0) {
                            if ((i2 & 2) != 0) {
                                i14 &= -113;
                                v94VarA = y94.a(0, 0, 3, ra3Var);
                            }
                            if (i5 != 0) {
                                wf5Var2 = new wf5(0.0f, 0.0f, 0.0f, 0.0f);
                            }
                            if ((i2 & 16) != 0) {
                                i14 &= -57345;
                                ksVar2 = i18.a;
                            }
                            if (i8 != 0) {
                                a30Var2 = ro3.e0;
                            }
                            q82VarA = sy6.a(ra3Var);
                            zF = ra3Var.f(q82VarA);
                            objO = ra3Var.O();
                            if (zF) {
                                objO = new g92(q82VarA);
                                ra3Var.k0(objO);
                            } else {
                                objO = new g92(q82VarA);
                                ra3Var.k0(objO);
                            }
                            v03Var3 = (g92) objO;
                            if (i11 == 0) {
                            }
                            wf5Var4 = wf5Var2;
                            ieVarB = kf5.b(ra3Var);
                            i15 = i14 & (-238551041);
                            z5 = z6;
                        } else {
                            if ((i2 & 2) != 0) {
                                i14 &= -113;
                                v94VarA = y94.a(0, 0, 3, ra3Var);
                            }
                            if (i5 != 0) {
                                wf5Var2 = new wf5(0.0f, 0.0f, 0.0f, 0.0f);
                            }
                            if ((i2 & 16) != 0) {
                                i14 &= -57345;
                                ksVar2 = i18.a;
                            }
                            if (i8 != 0) {
                                a30Var2 = ro3.e0;
                            }
                            q82VarA = sy6.a(ra3Var);
                            zF = ra3Var.f(q82VarA);
                            objO = ra3Var.O();
                            if (zF) {
                                objO = new g92(q82VarA);
                                ra3Var.k0(objO);
                            } else {
                                objO = new g92(q82VarA);
                                ra3Var.k0(objO);
                            }
                            v03Var3 = (g92) objO;
                            if (i11 == 0) {
                            }
                            wf5Var4 = wf5Var2;
                            ieVarB = kf5.b(ra3Var);
                            i15 = i14 & (-238551041);
                            z5 = z6;
                        }
                        ks ksVar6 = ksVar2;
                        ra3Var.q();
                        v94 v94Var5 = v94VarA;
                        v03 v03Var6 = v03Var3;
                        l9a.a(lu4Var, v94Var5, wf5Var4, false, v03Var6, z5, ieVarB, null, null, a30Var2, ksVar6, z83Var, ra3Var, (i15 & 14) | 24576 | (i15 & 112) | (i15 & 896) | 3072 | ((i15 >> 3) & 3670016), ((i15 >> 12) & 112) | ((i15 >> 6) & 896) | ((i15 >> 18) & 7168), 1792);
                        wf5Var3 = wf5Var4;
                        z4 = z5;
                        ieVar2 = ieVarB;
                        v94Var2 = v94Var5;
                        v03Var2 = v03Var6;
                        ksVar3 = ksVar6;
                    } else {
                        ra3Var.U();
                        ieVar2 = ieVar;
                        v94Var2 = v94VarA;
                        ksVar3 = ksVar2;
                        z4 = z2;
                        wf5Var3 = wf5Var2;
                        v03Var2 = v03Var;
                    }
                    a30Var3 = a30Var2;
                    m16VarT = ra3Var.t();
                    if (m16VarT != null) {
                        m16VarT.d = new la0(lu4Var, v94Var2, wf5Var3, ksVar3, a30Var3, v03Var2, z4, ieVar2, z83Var, i, i2, 1);
                    }
                }
                i10 = 13107200 | i7;
                z2 = z;
                int i111 = i10 | 33554432;
                if (ra3Var.h(z83Var)) {
                    i13 = 536870912;
                } else {
                    i13 = 268435456;
                }
                i14 = i111 | i13;
                if ((306783379 & i14) != 306783378) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (ra3Var.R(i14 & 1, z3)) {
                    ra3Var.W();
                    if ((i & 1) != 0) {
                        if ((i2 & 2) != 0) {
                            i14 &= -113;
                            v94VarA = y94.a(0, 0, 3, ra3Var);
                        }
                        if (i5 != 0) {
                            wf5Var2 = new wf5(0.0f, 0.0f, 0.0f, 0.0f);
                        }
                        if ((i2 & 16) != 0) {
                            i14 &= -57345;
                            ksVar2 = i18.a;
                        }
                        if (i8 != 0) {
                            a30Var2 = ro3.e0;
                        }
                        q82VarA = sy6.a(ra3Var);
                        zF = ra3Var.f(q82VarA);
                        objO = ra3Var.O();
                        if (zF) {
                            objO = new g92(q82VarA);
                            ra3Var.k0(objO);
                        } else {
                            objO = new g92(q82VarA);
                            ra3Var.k0(objO);
                        }
                        v03Var3 = (g92) objO;
                        if (i11 == 0) {
                        }
                        wf5Var4 = wf5Var2;
                        ieVarB = kf5.b(ra3Var);
                        i15 = i14 & (-238551041);
                        z5 = z6;
                    } else {
                        if ((i2 & 2) != 0) {
                            i14 &= -113;
                            v94VarA = y94.a(0, 0, 3, ra3Var);
                        }
                        if (i5 != 0) {
                            wf5Var2 = new wf5(0.0f, 0.0f, 0.0f, 0.0f);
                        }
                        if ((i2 & 16) != 0) {
                            i14 &= -57345;
                            ksVar2 = i18.a;
                        }
                        if (i8 != 0) {
                            a30Var2 = ro3.e0;
                        }
                        q82VarA = sy6.a(ra3Var);
                        zF = ra3Var.f(q82VarA);
                        objO = ra3Var.O();
                        if (zF) {
                            objO = new g92(q82VarA);
                            ra3Var.k0(objO);
                        } else {
                            objO = new g92(q82VarA);
                            ra3Var.k0(objO);
                        }
                        v03Var3 = (g92) objO;
                        if (i11 == 0) {
                        }
                        wf5Var4 = wf5Var2;
                        ieVarB = kf5.b(ra3Var);
                        i15 = i14 & (-238551041);
                        z5 = z6;
                    }
                    ks ksVar7 = ksVar2;
                    ra3Var.q();
                    v94 v94Var6 = v94VarA;
                    v03 v03Var7 = v03Var3;
                    l9a.a(lu4Var, v94Var6, wf5Var4, false, v03Var7, z5, ieVarB, null, null, a30Var2, ksVar7, z83Var, ra3Var, (i15 & 14) | 24576 | (i15 & 112) | (i15 & 896) | 3072 | ((i15 >> 3) & 3670016), ((i15 >> 12) & 112) | ((i15 >> 6) & 896) | ((i15 >> 18) & 7168), 1792);
                    wf5Var3 = wf5Var4;
                    z4 = z5;
                    ieVar2 = ieVarB;
                    v94Var2 = v94Var6;
                    v03Var2 = v03Var7;
                    ksVar3 = ksVar7;
                } else {
                    ra3Var.U();
                    ieVar2 = ieVar;
                    v94Var2 = v94VarA;
                    ksVar3 = ksVar2;
                    z4 = z2;
                    wf5Var3 = wf5Var2;
                    v03Var2 = v03Var;
                }
                a30Var3 = a30Var2;
                m16VarT = ra3Var.t();
                if (m16VarT != null) {
                    m16VarT.d = new la0(lu4Var, v94Var2, wf5Var3, ksVar3, a30Var3, v03Var2, z4, ieVar2, z83Var, i, i2, 1);
                }
            }
            i4 |= 384;
            wf5Var2 = wf5Var;
            i7 = i4 | 3072;
            if ((i & 24576) == 0) {
                if ((i2 & 16) == 0) {
                    ksVar2 = ksVar;
                    if (ra3Var.f(ksVar2)) {
                    }
                    i7 |= i17;
                } else {
                    ksVar2 = ksVar;
                }
                i7 |= i17;
            } else {
                ksVar2 = ksVar;
            }
            i8 = i2 & 32;
            if (i8 != 0) {
                if ((196608 & i) == 0) {
                    a30Var2 = a30Var;
                    if (ra3Var.f(a30Var2)) {
                        i9 = 131072;
                    } else {
                        i9 = ShadeBlockUserService.DISABLE_EXPAND;
                    }
                    i7 |= i9;
                }
                i10 = 524288 | i7;
                i11 = i2 & 128;
                if (i11 != 0) {
                    if ((12582912 & i) == 0) {
                        z2 = z;
                        if (ra3Var.g(z2)) {
                            i12 = 8388608;
                        } else {
                            i12 = 4194304;
                        }
                        i10 |= i12;
                    }
                    int i112 = i10 | 33554432;
                    if (ra3Var.h(z83Var)) {
                        i13 = 536870912;
                    } else {
                        i13 = 268435456;
                    }
                    i14 = i112 | i13;
                    if ((306783379 & i14) != 306783378) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (ra3Var.R(i14 & 1, z3)) {
                        ra3Var.W();
                        if ((i & 1) != 0) {
                            if ((i2 & 2) != 0) {
                                i14 &= -113;
                                v94VarA = y94.a(0, 0, 3, ra3Var);
                            }
                            if (i5 != 0) {
                                wf5Var2 = new wf5(0.0f, 0.0f, 0.0f, 0.0f);
                            }
                            if ((i2 & 16) != 0) {
                                i14 &= -57345;
                                ksVar2 = i18.a;
                            }
                            if (i8 != 0) {
                                a30Var2 = ro3.e0;
                            }
                            q82VarA = sy6.a(ra3Var);
                            zF = ra3Var.f(q82VarA);
                            objO = ra3Var.O();
                            if (zF) {
                                objO = new g92(q82VarA);
                                ra3Var.k0(objO);
                            } else {
                                objO = new g92(q82VarA);
                                ra3Var.k0(objO);
                            }
                            v03Var3 = (g92) objO;
                            if (i11 == 0) {
                            }
                            wf5Var4 = wf5Var2;
                            ieVarB = kf5.b(ra3Var);
                            i15 = i14 & (-238551041);
                            z5 = z6;
                        } else {
                            if ((i2 & 2) != 0) {
                                i14 &= -113;
                                v94VarA = y94.a(0, 0, 3, ra3Var);
                            }
                            if (i5 != 0) {
                                wf5Var2 = new wf5(0.0f, 0.0f, 0.0f, 0.0f);
                            }
                            if ((i2 & 16) != 0) {
                                i14 &= -57345;
                                ksVar2 = i18.a;
                            }
                            if (i8 != 0) {
                                a30Var2 = ro3.e0;
                            }
                            q82VarA = sy6.a(ra3Var);
                            zF = ra3Var.f(q82VarA);
                            objO = ra3Var.O();
                            if (zF) {
                                objO = new g92(q82VarA);
                                ra3Var.k0(objO);
                            } else {
                                objO = new g92(q82VarA);
                                ra3Var.k0(objO);
                            }
                            v03Var3 = (g92) objO;
                            if (i11 == 0) {
                            }
                            wf5Var4 = wf5Var2;
                            ieVarB = kf5.b(ra3Var);
                            i15 = i14 & (-238551041);
                            z5 = z6;
                        }
                        ks ksVar8 = ksVar2;
                        ra3Var.q();
                        v94 v94Var7 = v94VarA;
                        v03 v03Var8 = v03Var3;
                        l9a.a(lu4Var, v94Var7, wf5Var4, false, v03Var8, z5, ieVarB, null, null, a30Var2, ksVar8, z83Var, ra3Var, (i15 & 14) | 24576 | (i15 & 112) | (i15 & 896) | 3072 | ((i15 >> 3) & 3670016), ((i15 >> 12) & 112) | ((i15 >> 6) & 896) | ((i15 >> 18) & 7168), 1792);
                        wf5Var3 = wf5Var4;
                        z4 = z5;
                        ieVar2 = ieVarB;
                        v94Var2 = v94Var7;
                        v03Var2 = v03Var8;
                        ksVar3 = ksVar8;
                    } else {
                        ra3Var.U();
                        ieVar2 = ieVar;
                        v94Var2 = v94VarA;
                        ksVar3 = ksVar2;
                        z4 = z2;
                        wf5Var3 = wf5Var2;
                        v03Var2 = v03Var;
                    }
                    a30Var3 = a30Var2;
                    m16VarT = ra3Var.t();
                    if (m16VarT != null) {
                        m16VarT.d = new la0(lu4Var, v94Var2, wf5Var3, ksVar3, a30Var3, v03Var2, z4, ieVar2, z83Var, i, i2, 1);
                    }
                }
                i10 = 13107200 | i7;
                z2 = z;
                int i113 = i10 | 33554432;
                if (ra3Var.h(z83Var)) {
                    i13 = 536870912;
                } else {
                    i13 = 268435456;
                }
                i14 = i113 | i13;
                if ((306783379 & i14) != 306783378) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (ra3Var.R(i14 & 1, z3)) {
                    ra3Var.W();
                    if ((i & 1) != 0) {
                        if ((i2 & 2) != 0) {
                            i14 &= -113;
                            v94VarA = y94.a(0, 0, 3, ra3Var);
                        }
                        if (i5 != 0) {
                            wf5Var2 = new wf5(0.0f, 0.0f, 0.0f, 0.0f);
                        }
                        if ((i2 & 16) != 0) {
                            i14 &= -57345;
                            ksVar2 = i18.a;
                        }
                        if (i8 != 0) {
                            a30Var2 = ro3.e0;
                        }
                        q82VarA = sy6.a(ra3Var);
                        zF = ra3Var.f(q82VarA);
                        objO = ra3Var.O();
                        if (zF) {
                            objO = new g92(q82VarA);
                            ra3Var.k0(objO);
                        } else {
                            objO = new g92(q82VarA);
                            ra3Var.k0(objO);
                        }
                        v03Var3 = (g92) objO;
                        if (i11 == 0) {
                        }
                        wf5Var4 = wf5Var2;
                        ieVarB = kf5.b(ra3Var);
                        i15 = i14 & (-238551041);
                        z5 = z6;
                    } else {
                        if ((i2 & 2) != 0) {
                            i14 &= -113;
                            v94VarA = y94.a(0, 0, 3, ra3Var);
                        }
                        if (i5 != 0) {
                            wf5Var2 = new wf5(0.0f, 0.0f, 0.0f, 0.0f);
                        }
                        if ((i2 & 16) != 0) {
                            i14 &= -57345;
                            ksVar2 = i18.a;
                        }
                        if (i8 != 0) {
                            a30Var2 = ro3.e0;
                        }
                        q82VarA = sy6.a(ra3Var);
                        zF = ra3Var.f(q82VarA);
                        objO = ra3Var.O();
                        if (zF) {
                            objO = new g92(q82VarA);
                            ra3Var.k0(objO);
                        } else {
                            objO = new g92(q82VarA);
                            ra3Var.k0(objO);
                        }
                        v03Var3 = (g92) objO;
                        if (i11 == 0) {
                        }
                        wf5Var4 = wf5Var2;
                        ieVarB = kf5.b(ra3Var);
                        i15 = i14 & (-238551041);
                        z5 = z6;
                    }
                    ks ksVar9 = ksVar2;
                    ra3Var.q();
                    v94 v94Var8 = v94VarA;
                    v03 v03Var9 = v03Var3;
                    l9a.a(lu4Var, v94Var8, wf5Var4, false, v03Var9, z5, ieVarB, null, null, a30Var2, ksVar9, z83Var, ra3Var, (i15 & 14) | 24576 | (i15 & 112) | (i15 & 896) | 3072 | ((i15 >> 3) & 3670016), ((i15 >> 12) & 112) | ((i15 >> 6) & 896) | ((i15 >> 18) & 7168), 1792);
                    wf5Var3 = wf5Var4;
                    z4 = z5;
                    ieVar2 = ieVarB;
                    v94Var2 = v94Var8;
                    v03Var2 = v03Var9;
                    ksVar3 = ksVar9;
                } else {
                    ra3Var.U();
                    ieVar2 = ieVar;
                    v94Var2 = v94VarA;
                    ksVar3 = ksVar2;
                    z4 = z2;
                    wf5Var3 = wf5Var2;
                    v03Var2 = v03Var;
                }
                a30Var3 = a30Var2;
                m16VarT = ra3Var.t();
                if (m16VarT != null) {
                    m16VarT.d = new la0(lu4Var, v94Var2, wf5Var3, ksVar3, a30Var3, v03Var2, z4, ieVar2, z83Var, i, i2, 1);
                }
            }
            i7 |= 196608;
            a30Var2 = a30Var;
            i10 = 524288 | i7;
            i11 = i2 & 128;
            if (i11 != 0) {
                if ((12582912 & i) == 0) {
                    z2 = z;
                    if (ra3Var.g(z2)) {
                        i12 = 8388608;
                    } else {
                        i12 = 4194304;
                    }
                    i10 |= i12;
                }
                int i114 = i10 | 33554432;
                if (ra3Var.h(z83Var)) {
                    i13 = 536870912;
                } else {
                    i13 = 268435456;
                }
                i14 = i114 | i13;
                if ((306783379 & i14) != 306783378) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (ra3Var.R(i14 & 1, z3)) {
                    ra3Var.W();
                    if ((i & 1) != 0) {
                        if ((i2 & 2) != 0) {
                            i14 &= -113;
                            v94VarA = y94.a(0, 0, 3, ra3Var);
                        }
                        if (i5 != 0) {
                            wf5Var2 = new wf5(0.0f, 0.0f, 0.0f, 0.0f);
                        }
                        if ((i2 & 16) != 0) {
                            i14 &= -57345;
                            ksVar2 = i18.a;
                        }
                        if (i8 != 0) {
                            a30Var2 = ro3.e0;
                        }
                        q82VarA = sy6.a(ra3Var);
                        zF = ra3Var.f(q82VarA);
                        objO = ra3Var.O();
                        if (zF) {
                            objO = new g92(q82VarA);
                            ra3Var.k0(objO);
                        } else {
                            objO = new g92(q82VarA);
                            ra3Var.k0(objO);
                        }
                        v03Var3 = (g92) objO;
                        if (i11 == 0) {
                        }
                        wf5Var4 = wf5Var2;
                        ieVarB = kf5.b(ra3Var);
                        i15 = i14 & (-238551041);
                        z5 = z6;
                    } else {
                        if ((i2 & 2) != 0) {
                            i14 &= -113;
                            v94VarA = y94.a(0, 0, 3, ra3Var);
                        }
                        if (i5 != 0) {
                            wf5Var2 = new wf5(0.0f, 0.0f, 0.0f, 0.0f);
                        }
                        if ((i2 & 16) != 0) {
                            i14 &= -57345;
                            ksVar2 = i18.a;
                        }
                        if (i8 != 0) {
                            a30Var2 = ro3.e0;
                        }
                        q82VarA = sy6.a(ra3Var);
                        zF = ra3Var.f(q82VarA);
                        objO = ra3Var.O();
                        if (zF) {
                            objO = new g92(q82VarA);
                            ra3Var.k0(objO);
                        } else {
                            objO = new g92(q82VarA);
                            ra3Var.k0(objO);
                        }
                        v03Var3 = (g92) objO;
                        if (i11 == 0) {
                        }
                        wf5Var4 = wf5Var2;
                        ieVarB = kf5.b(ra3Var);
                        i15 = i14 & (-238551041);
                        z5 = z6;
                    }
                    ks ksVar10 = ksVar2;
                    ra3Var.q();
                    v94 v94Var9 = v94VarA;
                    v03 v03Var10 = v03Var3;
                    l9a.a(lu4Var, v94Var9, wf5Var4, false, v03Var10, z5, ieVarB, null, null, a30Var2, ksVar10, z83Var, ra3Var, (i15 & 14) | 24576 | (i15 & 112) | (i15 & 896) | 3072 | ((i15 >> 3) & 3670016), ((i15 >> 12) & 112) | ((i15 >> 6) & 896) | ((i15 >> 18) & 7168), 1792);
                    wf5Var3 = wf5Var4;
                    z4 = z5;
                    ieVar2 = ieVarB;
                    v94Var2 = v94Var9;
                    v03Var2 = v03Var10;
                    ksVar3 = ksVar10;
                } else {
                    ra3Var.U();
                    ieVar2 = ieVar;
                    v94Var2 = v94VarA;
                    ksVar3 = ksVar2;
                    z4 = z2;
                    wf5Var3 = wf5Var2;
                    v03Var2 = v03Var;
                }
                a30Var3 = a30Var2;
                m16VarT = ra3Var.t();
                if (m16VarT != null) {
                    m16VarT.d = new la0(lu4Var, v94Var2, wf5Var3, ksVar3, a30Var3, v03Var2, z4, ieVar2, z83Var, i, i2, 1);
                }
            }
            i10 = 13107200 | i7;
            z2 = z;
            int i115 = i10 | 33554432;
            if (ra3Var.h(z83Var)) {
                i13 = 536870912;
            } else {
                i13 = 268435456;
            }
            i14 = i115 | i13;
            if ((306783379 & i14) != 306783378) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (ra3Var.R(i14 & 1, z3)) {
                ra3Var.W();
                if ((i & 1) != 0) {
                    if ((i2 & 2) != 0) {
                        i14 &= -113;
                        v94VarA = y94.a(0, 0, 3, ra3Var);
                    }
                    if (i5 != 0) {
                        wf5Var2 = new wf5(0.0f, 0.0f, 0.0f, 0.0f);
                    }
                    if ((i2 & 16) != 0) {
                        i14 &= -57345;
                        ksVar2 = i18.a;
                    }
                    if (i8 != 0) {
                        a30Var2 = ro3.e0;
                    }
                    q82VarA = sy6.a(ra3Var);
                    zF = ra3Var.f(q82VarA);
                    objO = ra3Var.O();
                    if (zF) {
                        objO = new g92(q82VarA);
                        ra3Var.k0(objO);
                    } else {
                        objO = new g92(q82VarA);
                        ra3Var.k0(objO);
                    }
                    v03Var3 = (g92) objO;
                    if (i11 == 0) {
                    }
                    wf5Var4 = wf5Var2;
                    ieVarB = kf5.b(ra3Var);
                    i15 = i14 & (-238551041);
                    z5 = z6;
                } else {
                    if ((i2 & 2) != 0) {
                        i14 &= -113;
                        v94VarA = y94.a(0, 0, 3, ra3Var);
                    }
                    if (i5 != 0) {
                        wf5Var2 = new wf5(0.0f, 0.0f, 0.0f, 0.0f);
                    }
                    if ((i2 & 16) != 0) {
                        i14 &= -57345;
                        ksVar2 = i18.a;
                    }
                    if (i8 != 0) {
                        a30Var2 = ro3.e0;
                    }
                    q82VarA = sy6.a(ra3Var);
                    zF = ra3Var.f(q82VarA);
                    objO = ra3Var.O();
                    if (zF) {
                        objO = new g92(q82VarA);
                        ra3Var.k0(objO);
                    } else {
                        objO = new g92(q82VarA);
                        ra3Var.k0(objO);
                    }
                    v03Var3 = (g92) objO;
                    if (i11 == 0) {
                    }
                    wf5Var4 = wf5Var2;
                    ieVarB = kf5.b(ra3Var);
                    i15 = i14 & (-238551041);
                    z5 = z6;
                }
                ks ksVar11 = ksVar2;
                ra3Var.q();
                v94 v94Var10 = v94VarA;
                v03 v03Var11 = v03Var3;
                l9a.a(lu4Var, v94Var10, wf5Var4, false, v03Var11, z5, ieVarB, null, null, a30Var2, ksVar11, z83Var, ra3Var, (i15 & 14) | 24576 | (i15 & 112) | (i15 & 896) | 3072 | ((i15 >> 3) & 3670016), ((i15 >> 12) & 112) | ((i15 >> 6) & 896) | ((i15 >> 18) & 7168), 1792);
                wf5Var3 = wf5Var4;
                z4 = z5;
                ieVar2 = ieVarB;
                v94Var2 = v94Var10;
                v03Var2 = v03Var11;
                ksVar3 = ksVar11;
            } else {
                ra3Var.U();
                ieVar2 = ieVar;
                v94Var2 = v94VarA;
                ksVar3 = ksVar2;
                z4 = z2;
                wf5Var3 = wf5Var2;
                v03Var2 = v03Var;
            }
            a30Var3 = a30Var2;
            m16VarT = ra3Var.t();
            if (m16VarT != null) {
                m16VarT.d = new la0(lu4Var, v94Var2, wf5Var3, ksVar3, a30Var3, v03Var2, z4, ieVar2, z83Var, i, i2, 1);
            }
        }
        v94VarA = v94Var;
        i4 = i3 | i16;
        i5 = i2 & 4;
        if (i5 != 0) {
            if ((i & 384) == 0) {
                wf5Var2 = wf5Var;
                if (ra3Var.f(wf5Var2)) {
                    i6 = 256;
                } else {
                    i6 = 128;
                }
                i4 |= i6;
            }
            i7 = i4 | 3072;
            if ((i & 24576) == 0) {
                if ((i2 & 16) == 0) {
                    ksVar2 = ksVar;
                    if (ra3Var.f(ksVar2)) {
                    }
                    i7 |= i17;
                } else {
                    ksVar2 = ksVar;
                }
                i7 |= i17;
            } else {
                ksVar2 = ksVar;
            }
            i8 = i2 & 32;
            if (i8 != 0) {
                if ((196608 & i) == 0) {
                    a30Var2 = a30Var;
                    if (ra3Var.f(a30Var2)) {
                        i9 = 131072;
                    } else {
                        i9 = ShadeBlockUserService.DISABLE_EXPAND;
                    }
                    i7 |= i9;
                }
                i10 = 524288 | i7;
                i11 = i2 & 128;
                if (i11 != 0) {
                    if ((12582912 & i) == 0) {
                        z2 = z;
                        if (ra3Var.g(z2)) {
                            i12 = 8388608;
                        } else {
                            i12 = 4194304;
                        }
                        i10 |= i12;
                    }
                    int i116 = i10 | 33554432;
                    if (ra3Var.h(z83Var)) {
                        i13 = 536870912;
                    } else {
                        i13 = 268435456;
                    }
                    i14 = i116 | i13;
                    if ((306783379 & i14) != 306783378) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (ra3Var.R(i14 & 1, z3)) {
                        ra3Var.W();
                        if ((i & 1) != 0) {
                            if ((i2 & 2) != 0) {
                                i14 &= -113;
                                v94VarA = y94.a(0, 0, 3, ra3Var);
                            }
                            if (i5 != 0) {
                                wf5Var2 = new wf5(0.0f, 0.0f, 0.0f, 0.0f);
                            }
                            if ((i2 & 16) != 0) {
                                i14 &= -57345;
                                ksVar2 = i18.a;
                            }
                            if (i8 != 0) {
                                a30Var2 = ro3.e0;
                            }
                            q82VarA = sy6.a(ra3Var);
                            zF = ra3Var.f(q82VarA);
                            objO = ra3Var.O();
                            if (zF) {
                                objO = new g92(q82VarA);
                                ra3Var.k0(objO);
                            } else {
                                objO = new g92(q82VarA);
                                ra3Var.k0(objO);
                            }
                            v03Var3 = (g92) objO;
                            if (i11 == 0) {
                            }
                            wf5Var4 = wf5Var2;
                            ieVarB = kf5.b(ra3Var);
                            i15 = i14 & (-238551041);
                            z5 = z6;
                        } else {
                            if ((i2 & 2) != 0) {
                                i14 &= -113;
                                v94VarA = y94.a(0, 0, 3, ra3Var);
                            }
                            if (i5 != 0) {
                                wf5Var2 = new wf5(0.0f, 0.0f, 0.0f, 0.0f);
                            }
                            if ((i2 & 16) != 0) {
                                i14 &= -57345;
                                ksVar2 = i18.a;
                            }
                            if (i8 != 0) {
                                a30Var2 = ro3.e0;
                            }
                            q82VarA = sy6.a(ra3Var);
                            zF = ra3Var.f(q82VarA);
                            objO = ra3Var.O();
                            if (zF) {
                                objO = new g92(q82VarA);
                                ra3Var.k0(objO);
                            } else {
                                objO = new g92(q82VarA);
                                ra3Var.k0(objO);
                            }
                            v03Var3 = (g92) objO;
                            if (i11 == 0) {
                            }
                            wf5Var4 = wf5Var2;
                            ieVarB = kf5.b(ra3Var);
                            i15 = i14 & (-238551041);
                            z5 = z6;
                        }
                        ks ksVar12 = ksVar2;
                        ra3Var.q();
                        v94 v94Var11 = v94VarA;
                        v03 v03Var12 = v03Var3;
                        l9a.a(lu4Var, v94Var11, wf5Var4, false, v03Var12, z5, ieVarB, null, null, a30Var2, ksVar12, z83Var, ra3Var, (i15 & 14) | 24576 | (i15 & 112) | (i15 & 896) | 3072 | ((i15 >> 3) & 3670016), ((i15 >> 12) & 112) | ((i15 >> 6) & 896) | ((i15 >> 18) & 7168), 1792);
                        wf5Var3 = wf5Var4;
                        z4 = z5;
                        ieVar2 = ieVarB;
                        v94Var2 = v94Var11;
                        v03Var2 = v03Var12;
                        ksVar3 = ksVar12;
                    } else {
                        ra3Var.U();
                        ieVar2 = ieVar;
                        v94Var2 = v94VarA;
                        ksVar3 = ksVar2;
                        z4 = z2;
                        wf5Var3 = wf5Var2;
                        v03Var2 = v03Var;
                    }
                    a30Var3 = a30Var2;
                    m16VarT = ra3Var.t();
                    if (m16VarT != null) {
                        m16VarT.d = new la0(lu4Var, v94Var2, wf5Var3, ksVar3, a30Var3, v03Var2, z4, ieVar2, z83Var, i, i2, 1);
                    }
                }
                i10 = 13107200 | i7;
                z2 = z;
                int i117 = i10 | 33554432;
                if (ra3Var.h(z83Var)) {
                    i13 = 536870912;
                } else {
                    i13 = 268435456;
                }
                i14 = i117 | i13;
                if ((306783379 & i14) != 306783378) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (ra3Var.R(i14 & 1, z3)) {
                    ra3Var.W();
                    if ((i & 1) != 0) {
                        if ((i2 & 2) != 0) {
                            i14 &= -113;
                            v94VarA = y94.a(0, 0, 3, ra3Var);
                        }
                        if (i5 != 0) {
                            wf5Var2 = new wf5(0.0f, 0.0f, 0.0f, 0.0f);
                        }
                        if ((i2 & 16) != 0) {
                            i14 &= -57345;
                            ksVar2 = i18.a;
                        }
                        if (i8 != 0) {
                            a30Var2 = ro3.e0;
                        }
                        q82VarA = sy6.a(ra3Var);
                        zF = ra3Var.f(q82VarA);
                        objO = ra3Var.O();
                        if (zF) {
                            objO = new g92(q82VarA);
                            ra3Var.k0(objO);
                        } else {
                            objO = new g92(q82VarA);
                            ra3Var.k0(objO);
                        }
                        v03Var3 = (g92) objO;
                        if (i11 == 0) {
                        }
                        wf5Var4 = wf5Var2;
                        ieVarB = kf5.b(ra3Var);
                        i15 = i14 & (-238551041);
                        z5 = z6;
                    } else {
                        if ((i2 & 2) != 0) {
                            i14 &= -113;
                            v94VarA = y94.a(0, 0, 3, ra3Var);
                        }
                        if (i5 != 0) {
                            wf5Var2 = new wf5(0.0f, 0.0f, 0.0f, 0.0f);
                        }
                        if ((i2 & 16) != 0) {
                            i14 &= -57345;
                            ksVar2 = i18.a;
                        }
                        if (i8 != 0) {
                            a30Var2 = ro3.e0;
                        }
                        q82VarA = sy6.a(ra3Var);
                        zF = ra3Var.f(q82VarA);
                        objO = ra3Var.O();
                        if (zF) {
                            objO = new g92(q82VarA);
                            ra3Var.k0(objO);
                        } else {
                            objO = new g92(q82VarA);
                            ra3Var.k0(objO);
                        }
                        v03Var3 = (g92) objO;
                        if (i11 == 0) {
                        }
                        wf5Var4 = wf5Var2;
                        ieVarB = kf5.b(ra3Var);
                        i15 = i14 & (-238551041);
                        z5 = z6;
                    }
                    ks ksVar13 = ksVar2;
                    ra3Var.q();
                    v94 v94Var12 = v94VarA;
                    v03 v03Var13 = v03Var3;
                    l9a.a(lu4Var, v94Var12, wf5Var4, false, v03Var13, z5, ieVarB, null, null, a30Var2, ksVar13, z83Var, ra3Var, (i15 & 14) | 24576 | (i15 & 112) | (i15 & 896) | 3072 | ((i15 >> 3) & 3670016), ((i15 >> 12) & 112) | ((i15 >> 6) & 896) | ((i15 >> 18) & 7168), 1792);
                    wf5Var3 = wf5Var4;
                    z4 = z5;
                    ieVar2 = ieVarB;
                    v94Var2 = v94Var12;
                    v03Var2 = v03Var13;
                    ksVar3 = ksVar13;
                } else {
                    ra3Var.U();
                    ieVar2 = ieVar;
                    v94Var2 = v94VarA;
                    ksVar3 = ksVar2;
                    z4 = z2;
                    wf5Var3 = wf5Var2;
                    v03Var2 = v03Var;
                }
                a30Var3 = a30Var2;
                m16VarT = ra3Var.t();
                if (m16VarT != null) {
                    m16VarT.d = new la0(lu4Var, v94Var2, wf5Var3, ksVar3, a30Var3, v03Var2, z4, ieVar2, z83Var, i, i2, 1);
                }
            }
            i7 |= 196608;
            a30Var2 = a30Var;
            i10 = 524288 | i7;
            i11 = i2 & 128;
            if (i11 != 0) {
                if ((12582912 & i) == 0) {
                    z2 = z;
                    if (ra3Var.g(z2)) {
                        i12 = 8388608;
                    } else {
                        i12 = 4194304;
                    }
                    i10 |= i12;
                }
                int i118 = i10 | 33554432;
                if (ra3Var.h(z83Var)) {
                    i13 = 536870912;
                } else {
                    i13 = 268435456;
                }
                i14 = i118 | i13;
                if ((306783379 & i14) != 306783378) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (ra3Var.R(i14 & 1, z3)) {
                    ra3Var.W();
                    if ((i & 1) != 0) {
                        if ((i2 & 2) != 0) {
                            i14 &= -113;
                            v94VarA = y94.a(0, 0, 3, ra3Var);
                        }
                        if (i5 != 0) {
                            wf5Var2 = new wf5(0.0f, 0.0f, 0.0f, 0.0f);
                        }
                        if ((i2 & 16) != 0) {
                            i14 &= -57345;
                            ksVar2 = i18.a;
                        }
                        if (i8 != 0) {
                            a30Var2 = ro3.e0;
                        }
                        q82VarA = sy6.a(ra3Var);
                        zF = ra3Var.f(q82VarA);
                        objO = ra3Var.O();
                        if (zF) {
                            objO = new g92(q82VarA);
                            ra3Var.k0(objO);
                        } else {
                            objO = new g92(q82VarA);
                            ra3Var.k0(objO);
                        }
                        v03Var3 = (g92) objO;
                        if (i11 == 0) {
                        }
                        wf5Var4 = wf5Var2;
                        ieVarB = kf5.b(ra3Var);
                        i15 = i14 & (-238551041);
                        z5 = z6;
                    } else {
                        if ((i2 & 2) != 0) {
                            i14 &= -113;
                            v94VarA = y94.a(0, 0, 3, ra3Var);
                        }
                        if (i5 != 0) {
                            wf5Var2 = new wf5(0.0f, 0.0f, 0.0f, 0.0f);
                        }
                        if ((i2 & 16) != 0) {
                            i14 &= -57345;
                            ksVar2 = i18.a;
                        }
                        if (i8 != 0) {
                            a30Var2 = ro3.e0;
                        }
                        q82VarA = sy6.a(ra3Var);
                        zF = ra3Var.f(q82VarA);
                        objO = ra3Var.O();
                        if (zF) {
                            objO = new g92(q82VarA);
                            ra3Var.k0(objO);
                        } else {
                            objO = new g92(q82VarA);
                            ra3Var.k0(objO);
                        }
                        v03Var3 = (g92) objO;
                        if (i11 == 0) {
                        }
                        wf5Var4 = wf5Var2;
                        ieVarB = kf5.b(ra3Var);
                        i15 = i14 & (-238551041);
                        z5 = z6;
                    }
                    ks ksVar14 = ksVar2;
                    ra3Var.q();
                    v94 v94Var13 = v94VarA;
                    v03 v03Var14 = v03Var3;
                    l9a.a(lu4Var, v94Var13, wf5Var4, false, v03Var14, z5, ieVarB, null, null, a30Var2, ksVar14, z83Var, ra3Var, (i15 & 14) | 24576 | (i15 & 112) | (i15 & 896) | 3072 | ((i15 >> 3) & 3670016), ((i15 >> 12) & 112) | ((i15 >> 6) & 896) | ((i15 >> 18) & 7168), 1792);
                    wf5Var3 = wf5Var4;
                    z4 = z5;
                    ieVar2 = ieVarB;
                    v94Var2 = v94Var13;
                    v03Var2 = v03Var14;
                    ksVar3 = ksVar14;
                } else {
                    ra3Var.U();
                    ieVar2 = ieVar;
                    v94Var2 = v94VarA;
                    ksVar3 = ksVar2;
                    z4 = z2;
                    wf5Var3 = wf5Var2;
                    v03Var2 = v03Var;
                }
                a30Var3 = a30Var2;
                m16VarT = ra3Var.t();
                if (m16VarT != null) {
                    m16VarT.d = new la0(lu4Var, v94Var2, wf5Var3, ksVar3, a30Var3, v03Var2, z4, ieVar2, z83Var, i, i2, 1);
                }
            }
            i10 = 13107200 | i7;
            z2 = z;
            int i119 = i10 | 33554432;
            if (ra3Var.h(z83Var)) {
                i13 = 536870912;
            } else {
                i13 = 268435456;
            }
            i14 = i119 | i13;
            if ((306783379 & i14) != 306783378) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (ra3Var.R(i14 & 1, z3)) {
                ra3Var.W();
                if ((i & 1) != 0) {
                    if ((i2 & 2) != 0) {
                        i14 &= -113;
                        v94VarA = y94.a(0, 0, 3, ra3Var);
                    }
                    if (i5 != 0) {
                        wf5Var2 = new wf5(0.0f, 0.0f, 0.0f, 0.0f);
                    }
                    if ((i2 & 16) != 0) {
                        i14 &= -57345;
                        ksVar2 = i18.a;
                    }
                    if (i8 != 0) {
                        a30Var2 = ro3.e0;
                    }
                    q82VarA = sy6.a(ra3Var);
                    zF = ra3Var.f(q82VarA);
                    objO = ra3Var.O();
                    if (zF) {
                        objO = new g92(q82VarA);
                        ra3Var.k0(objO);
                    } else {
                        objO = new g92(q82VarA);
                        ra3Var.k0(objO);
                    }
                    v03Var3 = (g92) objO;
                    if (i11 == 0) {
                    }
                    wf5Var4 = wf5Var2;
                    ieVarB = kf5.b(ra3Var);
                    i15 = i14 & (-238551041);
                    z5 = z6;
                } else {
                    if ((i2 & 2) != 0) {
                        i14 &= -113;
                        v94VarA = y94.a(0, 0, 3, ra3Var);
                    }
                    if (i5 != 0) {
                        wf5Var2 = new wf5(0.0f, 0.0f, 0.0f, 0.0f);
                    }
                    if ((i2 & 16) != 0) {
                        i14 &= -57345;
                        ksVar2 = i18.a;
                    }
                    if (i8 != 0) {
                        a30Var2 = ro3.e0;
                    }
                    q82VarA = sy6.a(ra3Var);
                    zF = ra3Var.f(q82VarA);
                    objO = ra3Var.O();
                    if (zF) {
                        objO = new g92(q82VarA);
                        ra3Var.k0(objO);
                    } else {
                        objO = new g92(q82VarA);
                        ra3Var.k0(objO);
                    }
                    v03Var3 = (g92) objO;
                    if (i11 == 0) {
                    }
                    wf5Var4 = wf5Var2;
                    ieVarB = kf5.b(ra3Var);
                    i15 = i14 & (-238551041);
                    z5 = z6;
                }
                ks ksVar15 = ksVar2;
                ra3Var.q();
                v94 v94Var14 = v94VarA;
                v03 v03Var15 = v03Var3;
                l9a.a(lu4Var, v94Var14, wf5Var4, false, v03Var15, z5, ieVarB, null, null, a30Var2, ksVar15, z83Var, ra3Var, (i15 & 14) | 24576 | (i15 & 112) | (i15 & 896) | 3072 | ((i15 >> 3) & 3670016), ((i15 >> 12) & 112) | ((i15 >> 6) & 896) | ((i15 >> 18) & 7168), 1792);
                wf5Var3 = wf5Var4;
                z4 = z5;
                ieVar2 = ieVarB;
                v94Var2 = v94Var14;
                v03Var2 = v03Var15;
                ksVar3 = ksVar15;
            } else {
                ra3Var.U();
                ieVar2 = ieVar;
                v94Var2 = v94VarA;
                ksVar3 = ksVar2;
                z4 = z2;
                wf5Var3 = wf5Var2;
                v03Var2 = v03Var;
            }
            a30Var3 = a30Var2;
            m16VarT = ra3Var.t();
            if (m16VarT != null) {
                m16VarT.d = new la0(lu4Var, v94Var2, wf5Var3, ksVar3, a30Var3, v03Var2, z4, ieVar2, z83Var, i, i2, 1);
            }
        }
        i4 |= 384;
        wf5Var2 = wf5Var;
        i7 = i4 | 3072;
        if ((i & 24576) == 0) {
            if ((i2 & 16) == 0) {
                ksVar2 = ksVar;
                if (ra3Var.f(ksVar2)) {
                }
                i7 |= i17;
            } else {
                ksVar2 = ksVar;
            }
            i7 |= i17;
        } else {
            ksVar2 = ksVar;
        }
        i8 = i2 & 32;
        if (i8 != 0) {
            if ((196608 & i) == 0) {
                a30Var2 = a30Var;
                if (ra3Var.f(a30Var2)) {
                    i9 = 131072;
                } else {
                    i9 = ShadeBlockUserService.DISABLE_EXPAND;
                }
                i7 |= i9;
            }
            i10 = 524288 | i7;
            i11 = i2 & 128;
            if (i11 != 0) {
                if ((12582912 & i) == 0) {
                    z2 = z;
                    if (ra3Var.g(z2)) {
                        i12 = 8388608;
                    } else {
                        i12 = 4194304;
                    }
                    i10 |= i12;
                }
                int i1110 = i10 | 33554432;
                if (ra3Var.h(z83Var)) {
                    i13 = 536870912;
                } else {
                    i13 = 268435456;
                }
                i14 = i1110 | i13;
                if ((306783379 & i14) != 306783378) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (ra3Var.R(i14 & 1, z3)) {
                    ra3Var.W();
                    if ((i & 1) != 0) {
                        if ((i2 & 2) != 0) {
                            i14 &= -113;
                            v94VarA = y94.a(0, 0, 3, ra3Var);
                        }
                        if (i5 != 0) {
                            wf5Var2 = new wf5(0.0f, 0.0f, 0.0f, 0.0f);
                        }
                        if ((i2 & 16) != 0) {
                            i14 &= -57345;
                            ksVar2 = i18.a;
                        }
                        if (i8 != 0) {
                            a30Var2 = ro3.e0;
                        }
                        q82VarA = sy6.a(ra3Var);
                        zF = ra3Var.f(q82VarA);
                        objO = ra3Var.O();
                        if (zF) {
                            objO = new g92(q82VarA);
                            ra3Var.k0(objO);
                        } else {
                            objO = new g92(q82VarA);
                            ra3Var.k0(objO);
                        }
                        v03Var3 = (g92) objO;
                        if (i11 == 0) {
                        }
                        wf5Var4 = wf5Var2;
                        ieVarB = kf5.b(ra3Var);
                        i15 = i14 & (-238551041);
                        z5 = z6;
                    } else {
                        if ((i2 & 2) != 0) {
                            i14 &= -113;
                            v94VarA = y94.a(0, 0, 3, ra3Var);
                        }
                        if (i5 != 0) {
                            wf5Var2 = new wf5(0.0f, 0.0f, 0.0f, 0.0f);
                        }
                        if ((i2 & 16) != 0) {
                            i14 &= -57345;
                            ksVar2 = i18.a;
                        }
                        if (i8 != 0) {
                            a30Var2 = ro3.e0;
                        }
                        q82VarA = sy6.a(ra3Var);
                        zF = ra3Var.f(q82VarA);
                        objO = ra3Var.O();
                        if (zF) {
                            objO = new g92(q82VarA);
                            ra3Var.k0(objO);
                        } else {
                            objO = new g92(q82VarA);
                            ra3Var.k0(objO);
                        }
                        v03Var3 = (g92) objO;
                        if (i11 == 0) {
                        }
                        wf5Var4 = wf5Var2;
                        ieVarB = kf5.b(ra3Var);
                        i15 = i14 & (-238551041);
                        z5 = z6;
                    }
                    ks ksVar16 = ksVar2;
                    ra3Var.q();
                    v94 v94Var15 = v94VarA;
                    v03 v03Var16 = v03Var3;
                    l9a.a(lu4Var, v94Var15, wf5Var4, false, v03Var16, z5, ieVarB, null, null, a30Var2, ksVar16, z83Var, ra3Var, (i15 & 14) | 24576 | (i15 & 112) | (i15 & 896) | 3072 | ((i15 >> 3) & 3670016), ((i15 >> 12) & 112) | ((i15 >> 6) & 896) | ((i15 >> 18) & 7168), 1792);
                    wf5Var3 = wf5Var4;
                    z4 = z5;
                    ieVar2 = ieVarB;
                    v94Var2 = v94Var15;
                    v03Var2 = v03Var16;
                    ksVar3 = ksVar16;
                } else {
                    ra3Var.U();
                    ieVar2 = ieVar;
                    v94Var2 = v94VarA;
                    ksVar3 = ksVar2;
                    z4 = z2;
                    wf5Var3 = wf5Var2;
                    v03Var2 = v03Var;
                }
                a30Var3 = a30Var2;
                m16VarT = ra3Var.t();
                if (m16VarT != null) {
                    m16VarT.d = new la0(lu4Var, v94Var2, wf5Var3, ksVar3, a30Var3, v03Var2, z4, ieVar2, z83Var, i, i2, 1);
                }
            }
            i10 = 13107200 | i7;
            z2 = z;
            int i1111 = i10 | 33554432;
            if (ra3Var.h(z83Var)) {
                i13 = 536870912;
            } else {
                i13 = 268435456;
            }
            i14 = i1111 | i13;
            if ((306783379 & i14) != 306783378) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (ra3Var.R(i14 & 1, z3)) {
                ra3Var.W();
                if ((i & 1) != 0) {
                    if ((i2 & 2) != 0) {
                        i14 &= -113;
                        v94VarA = y94.a(0, 0, 3, ra3Var);
                    }
                    if (i5 != 0) {
                        wf5Var2 = new wf5(0.0f, 0.0f, 0.0f, 0.0f);
                    }
                    if ((i2 & 16) != 0) {
                        i14 &= -57345;
                        ksVar2 = i18.a;
                    }
                    if (i8 != 0) {
                        a30Var2 = ro3.e0;
                    }
                    q82VarA = sy6.a(ra3Var);
                    zF = ra3Var.f(q82VarA);
                    objO = ra3Var.O();
                    if (zF) {
                        objO = new g92(q82VarA);
                        ra3Var.k0(objO);
                    } else {
                        objO = new g92(q82VarA);
                        ra3Var.k0(objO);
                    }
                    v03Var3 = (g92) objO;
                    if (i11 == 0) {
                    }
                    wf5Var4 = wf5Var2;
                    ieVarB = kf5.b(ra3Var);
                    i15 = i14 & (-238551041);
                    z5 = z6;
                } else {
                    if ((i2 & 2) != 0) {
                        i14 &= -113;
                        v94VarA = y94.a(0, 0, 3, ra3Var);
                    }
                    if (i5 != 0) {
                        wf5Var2 = new wf5(0.0f, 0.0f, 0.0f, 0.0f);
                    }
                    if ((i2 & 16) != 0) {
                        i14 &= -57345;
                        ksVar2 = i18.a;
                    }
                    if (i8 != 0) {
                        a30Var2 = ro3.e0;
                    }
                    q82VarA = sy6.a(ra3Var);
                    zF = ra3Var.f(q82VarA);
                    objO = ra3Var.O();
                    if (zF) {
                        objO = new g92(q82VarA);
                        ra3Var.k0(objO);
                    } else {
                        objO = new g92(q82VarA);
                        ra3Var.k0(objO);
                    }
                    v03Var3 = (g92) objO;
                    if (i11 == 0) {
                    }
                    wf5Var4 = wf5Var2;
                    ieVarB = kf5.b(ra3Var);
                    i15 = i14 & (-238551041);
                    z5 = z6;
                }
                ks ksVar17 = ksVar2;
                ra3Var.q();
                v94 v94Var16 = v94VarA;
                v03 v03Var17 = v03Var3;
                l9a.a(lu4Var, v94Var16, wf5Var4, false, v03Var17, z5, ieVarB, null, null, a30Var2, ksVar17, z83Var, ra3Var, (i15 & 14) | 24576 | (i15 & 112) | (i15 & 896) | 3072 | ((i15 >> 3) & 3670016), ((i15 >> 12) & 112) | ((i15 >> 6) & 896) | ((i15 >> 18) & 7168), 1792);
                wf5Var3 = wf5Var4;
                z4 = z5;
                ieVar2 = ieVarB;
                v94Var2 = v94Var16;
                v03Var2 = v03Var17;
                ksVar3 = ksVar17;
            } else {
                ra3Var.U();
                ieVar2 = ieVar;
                v94Var2 = v94VarA;
                ksVar3 = ksVar2;
                z4 = z2;
                wf5Var3 = wf5Var2;
                v03Var2 = v03Var;
            }
            a30Var3 = a30Var2;
            m16VarT = ra3Var.t();
            if (m16VarT != null) {
                m16VarT.d = new la0(lu4Var, v94Var2, wf5Var3, ksVar3, a30Var3, v03Var2, z4, ieVar2, z83Var, i, i2, 1);
            }
        }
        i7 |= 196608;
        a30Var2 = a30Var;
        i10 = 524288 | i7;
        i11 = i2 & 128;
        if (i11 != 0) {
            if ((12582912 & i) == 0) {
                z2 = z;
                if (ra3Var.g(z2)) {
                    i12 = 8388608;
                } else {
                    i12 = 4194304;
                }
                i10 |= i12;
            }
            int i1112 = i10 | 33554432;
            if (ra3Var.h(z83Var)) {
                i13 = 536870912;
            } else {
                i13 = 268435456;
            }
            i14 = i1112 | i13;
            if ((306783379 & i14) != 306783378) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (ra3Var.R(i14 & 1, z3)) {
                ra3Var.W();
                if ((i & 1) != 0) {
                    if ((i2 & 2) != 0) {
                        i14 &= -113;
                        v94VarA = y94.a(0, 0, 3, ra3Var);
                    }
                    if (i5 != 0) {
                        wf5Var2 = new wf5(0.0f, 0.0f, 0.0f, 0.0f);
                    }
                    if ((i2 & 16) != 0) {
                        i14 &= -57345;
                        ksVar2 = i18.a;
                    }
                    if (i8 != 0) {
                        a30Var2 = ro3.e0;
                    }
                    q82VarA = sy6.a(ra3Var);
                    zF = ra3Var.f(q82VarA);
                    objO = ra3Var.O();
                    if (zF) {
                        objO = new g92(q82VarA);
                        ra3Var.k0(objO);
                    } else {
                        objO = new g92(q82VarA);
                        ra3Var.k0(objO);
                    }
                    v03Var3 = (g92) objO;
                    if (i11 == 0) {
                    }
                    wf5Var4 = wf5Var2;
                    ieVarB = kf5.b(ra3Var);
                    i15 = i14 & (-238551041);
                    z5 = z6;
                } else {
                    if ((i2 & 2) != 0) {
                        i14 &= -113;
                        v94VarA = y94.a(0, 0, 3, ra3Var);
                    }
                    if (i5 != 0) {
                        wf5Var2 = new wf5(0.0f, 0.0f, 0.0f, 0.0f);
                    }
                    if ((i2 & 16) != 0) {
                        i14 &= -57345;
                        ksVar2 = i18.a;
                    }
                    if (i8 != 0) {
                        a30Var2 = ro3.e0;
                    }
                    q82VarA = sy6.a(ra3Var);
                    zF = ra3Var.f(q82VarA);
                    objO = ra3Var.O();
                    if (zF) {
                        objO = new g92(q82VarA);
                        ra3Var.k0(objO);
                    } else {
                        objO = new g92(q82VarA);
                        ra3Var.k0(objO);
                    }
                    v03Var3 = (g92) objO;
                    if (i11 == 0) {
                    }
                    wf5Var4 = wf5Var2;
                    ieVarB = kf5.b(ra3Var);
                    i15 = i14 & (-238551041);
                    z5 = z6;
                }
                ks ksVar18 = ksVar2;
                ra3Var.q();
                v94 v94Var17 = v94VarA;
                v03 v03Var18 = v03Var3;
                l9a.a(lu4Var, v94Var17, wf5Var4, false, v03Var18, z5, ieVarB, null, null, a30Var2, ksVar18, z83Var, ra3Var, (i15 & 14) | 24576 | (i15 & 112) | (i15 & 896) | 3072 | ((i15 >> 3) & 3670016), ((i15 >> 12) & 112) | ((i15 >> 6) & 896) | ((i15 >> 18) & 7168), 1792);
                wf5Var3 = wf5Var4;
                z4 = z5;
                ieVar2 = ieVarB;
                v94Var2 = v94Var17;
                v03Var2 = v03Var18;
                ksVar3 = ksVar18;
            } else {
                ra3Var.U();
                ieVar2 = ieVar;
                v94Var2 = v94VarA;
                ksVar3 = ksVar2;
                z4 = z2;
                wf5Var3 = wf5Var2;
                v03Var2 = v03Var;
            }
            a30Var3 = a30Var2;
            m16VarT = ra3Var.t();
            if (m16VarT != null) {
                m16VarT.d = new la0(lu4Var, v94Var2, wf5Var3, ksVar3, a30Var3, v03Var2, z4, ieVar2, z83Var, i, i2, 1);
            }
        }
        i10 = 13107200 | i7;
        z2 = z;
        int i1113 = i10 | 33554432;
        if (ra3Var.h(z83Var)) {
            i13 = 536870912;
        } else {
            i13 = 268435456;
        }
        i14 = i1113 | i13;
        if ((306783379 & i14) != 306783378) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (ra3Var.R(i14 & 1, z3)) {
            ra3Var.W();
            if ((i & 1) != 0) {
                if ((i2 & 2) != 0) {
                    i14 &= -113;
                    v94VarA = y94.a(0, 0, 3, ra3Var);
                }
                if (i5 != 0) {
                    wf5Var2 = new wf5(0.0f, 0.0f, 0.0f, 0.0f);
                }
                if ((i2 & 16) != 0) {
                    i14 &= -57345;
                    ksVar2 = i18.a;
                }
                if (i8 != 0) {
                    a30Var2 = ro3.e0;
                }
                q82VarA = sy6.a(ra3Var);
                zF = ra3Var.f(q82VarA);
                objO = ra3Var.O();
                if (zF) {
                    objO = new g92(q82VarA);
                    ra3Var.k0(objO);
                } else {
                    objO = new g92(q82VarA);
                    ra3Var.k0(objO);
                }
                v03Var3 = (g92) objO;
                if (i11 == 0) {
                }
                wf5Var4 = wf5Var2;
                ieVarB = kf5.b(ra3Var);
                i15 = i14 & (-238551041);
                z5 = z6;
            } else {
                if ((i2 & 2) != 0) {
                    i14 &= -113;
                    v94VarA = y94.a(0, 0, 3, ra3Var);
                }
                if (i5 != 0) {
                    wf5Var2 = new wf5(0.0f, 0.0f, 0.0f, 0.0f);
                }
                if ((i2 & 16) != 0) {
                    i14 &= -57345;
                    ksVar2 = i18.a;
                }
                if (i8 != 0) {
                    a30Var2 = ro3.e0;
                }
                q82VarA = sy6.a(ra3Var);
                zF = ra3Var.f(q82VarA);
                objO = ra3Var.O();
                if (zF) {
                    objO = new g92(q82VarA);
                    ra3Var.k0(objO);
                } else {
                    objO = new g92(q82VarA);
                    ra3Var.k0(objO);
                }
                v03Var3 = (g92) objO;
                if (i11 == 0) {
                }
                wf5Var4 = wf5Var2;
                ieVarB = kf5.b(ra3Var);
                i15 = i14 & (-238551041);
                z5 = z6;
            }
            ks ksVar19 = ksVar2;
            ra3Var.q();
            v94 v94Var18 = v94VarA;
            v03 v03Var19 = v03Var3;
            l9a.a(lu4Var, v94Var18, wf5Var4, false, v03Var19, z5, ieVarB, null, null, a30Var2, ksVar19, z83Var, ra3Var, (i15 & 14) | 24576 | (i15 & 112) | (i15 & 896) | 3072 | ((i15 >> 3) & 3670016), ((i15 >> 12) & 112) | ((i15 >> 6) & 896) | ((i15 >> 18) & 7168), 1792);
            wf5Var3 = wf5Var4;
            z4 = z5;
            ieVar2 = ieVarB;
            v94Var2 = v94Var18;
            v03Var2 = v03Var19;
            ksVar3 = ksVar19;
        } else {
            ra3Var.U();
            ieVar2 = ieVar;
            v94Var2 = v94VarA;
            ksVar3 = ksVar2;
            z4 = z2;
            wf5Var3 = wf5Var2;
            v03Var2 = v03Var;
        }
        a30Var3 = a30Var2;
        m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new la0(lu4Var, v94Var2, wf5Var3, ksVar3, a30Var3, v03Var2, z4, ieVar2, z83Var, i, i2, 1);
        }
    }

    public static final kt3 c() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.CalendarToday", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5Var = new bj5(0);
        bj5Var.j(20.0f, 3.0f);
        bj5Var.g(-1.0f);
        bj5Var.h(19.0f, 2.0f);
        bj5Var.e(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        bj5Var.m(-1.0f, 0.45f, -1.0f, 1.0f);
        bj5Var.o(1.0f);
        bj5Var.h(7.0f, 3.0f);
        bj5Var.h(7.0f, 2.0f);
        bj5Var.e(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        bj5Var.m(-1.0f, 0.45f, -1.0f, 1.0f);
        bj5Var.o(1.0f);
        bj5Var.h(4.0f, 3.0f);
        bj5Var.e(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        bj5Var.o(16.0f);
        bj5Var.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        bj5Var.g(16.0f);
        bj5Var.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        bj5Var.h(22.0f, 5.0f);
        bj5Var.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        hi0.y(bj5Var, 19.0f, 21.0f, 5.0f, 21.0f);
        bj5Var.e(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        uq1.B(bj5Var, 4.0f, 8.0f, 16.0f, 12.0f);
        bj5Var.e(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
        bj5Var.c();
        jt3.a(jt3Var, bj5Var.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }

    public static void d(Status status, Object obj, p87 p87Var) {
        if (status.U <= 0) {
            p87Var.a.j(obj);
        } else {
            p87Var.a(status.W != null ? new i56(status) : new bn(status));
        }
    }
}
