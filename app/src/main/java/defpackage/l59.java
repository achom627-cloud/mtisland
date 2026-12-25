package defpackage;

import com.pryshedko.mtisland.R;
import com.pryshedko.mtisland.utils.shizuku.ShadeBlockUserService;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class l59 {
    public static final ij1 a = new ij1(1089237719, false, new wj1(3));
    public static final ij1 b = new ij1(856858929, false, new wj1(4));
    public static final ij1 c = new ij1(1016606617, false, new wj1(5));

    public static final void a(u65 u65Var, int i, float f, lu4 lu4Var, ra3 ra3Var, int i2) {
        int i3;
        ra3Var.c0(-1338718314);
        if ((i2 & 6) == 0) {
            i3 = (ra3Var.f(u65Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= ra3Var.d(i) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= ra3Var.c(f) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= ra3Var.f(lu4Var) ? 2048 : 1024;
        }
        if (ra3Var.R(i3 & 1, (i3 & 1171) != 1170)) {
            iu4 iu4Var = iu4.b;
            lu4 lu4VarC = r48.d(ln8.e(nt6.i(iu4Var, 36.0f), t86.a), ef1.b(0.1f, u65Var.b), ej9.a).c(lu4Var);
            sn4 sn4VarD = o70.d(ro3.Z, false);
            int iHashCode = Long.hashCode(ra3Var.T);
            qk5 qk5VarL = ra3Var.l();
            lu4 lu4VarD = x29.d(ra3Var, lu4VarC);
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
            uq3.b(r89.b(i, ra3Var, (i3 >> 3) & 14), null, nt6.i(iu4Var, f), u65Var.b, ra3Var, 56, 0);
            ra3Var.p(true);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new gt4(u65Var, i, f, lu4Var, i2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0167  */
    /* JADX WARN: Code duplicated, block: B:105:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:106:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:109:0x01da  */
    /* JADX WARN: Code duplicated, block: B:112:0x0221  */
    /* JADX WARN: Code duplicated, block: B:114:0x023a  */
    /* JADX WARN: Code duplicated, block: B:116:0x0240  */
    /* JADX WARN: Code duplicated, block: B:122:0x024e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:123:0x0250  */
    /* JADX WARN: Code duplicated, block: B:126:0x0269 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:127:0x026b  */
    /* JADX WARN: Code duplicated, block: B:129:0x0299  */
    /* JADX WARN: Code duplicated, block: B:131:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:133:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:135:0x02d0  */
    /* JADX WARN: Code duplicated, block: B:137:0x02e4  */
    /* JADX WARN: Code duplicated, block: B:140:0x02f3  */
    /* JADX WARN: Code duplicated, block: B:142:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:0x007f  */
    /* JADX WARN: Code duplicated, block: B:46:0x0083  */
    /* JADX WARN: Code duplicated, block: B:48:0x0086  */
    /* JADX WARN: Code duplicated, block: B:50:0x008e  */
    /* JADX WARN: Code duplicated, block: B:51:0x0090  */
    /* JADX WARN: Code duplicated, block: B:55:0x0098  */
    /* JADX WARN: Code duplicated, block: B:57:0x009c  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:66:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:67:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:72:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:79:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:81:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:84:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:87:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:89:0x010c  */
    /* JADX WARN: Code duplicated, block: B:92:0x0131 A[ADDED_TO_REGION] */
    /* JADX WARN: Instruction removed from duplicated block: B:79:0x00ef, please report this as an issue */
    public static final void b(final u65 u65Var, final int i, final String str, final String str2, lu4 lu4Var, x83 x83Var, x83 x83Var2, wf5 wf5Var, ra3 ra3Var, final int i2, final int i3) {
        int i4;
        x83 x83Var3;
        int i5;
        int i6;
        wf5 wf5Var2;
        boolean z;
        final lu4 lu4Var2;
        final x83 x83Var4;
        final x83 x83Var5;
        final wf5 wf5Var3;
        m16 m16VarT;
        int i7;
        iu4 iu4Var;
        int i8;
        wf5 wf5VarD;
        x83 x83Var6;
        x83 x83Var7;
        lu4 lu4Var3;
        lo8 lo8Var;
        lu4 lu4VarB;
        x83 x83Var8;
        Object objO;
        lu4 lu4Var4;
        boolean z2;
        x83 x83Var9;
        Object objO2;
        String strC;
        boolean z3;
        Object objO3;
        boolean zF;
        Object objO4;
        ra3 ra3Var2 = ra3Var;
        str.getClass();
        ra3Var2.c0(1728403795);
        if ((i2 & 6) == 0) {
            i4 = (ra3Var2.f(u65Var) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= ra3Var2.d(i) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= ra3Var2.f(str) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= ra3Var2.f(str2) ? 2048 : 1024;
        }
        int i9 = i4 | 24576;
        int i10 = i3 & 32;
        if (i10 == 0) {
            if ((196608 & i2) == 0) {
                x83Var3 = x83Var;
                i9 |= ra3Var2.h(x83Var3) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND;
            }
            i5 = i3 & 64;
            if (i5 != 0) {
                if ((1572864 & i2) == 0) {
                    if (ra3Var2.h(x83Var2)) {
                        i6 = 1048576;
                    } else {
                        i6 = 524288;
                    }
                    i9 |= i6;
                }
                if ((12582912 & i2) == 0) {
                    if ((i3 & 128) == 0) {
                        wf5Var2 = wf5Var;
                        int i11 = ra3Var2.f(wf5Var2) ? 8388608 : 4194304;
                        i9 |= i11;
                    } else {
                        wf5Var2 = wf5Var;
                    }
                    i9 |= i11;
                } else {
                    wf5Var2 = wf5Var;
                }
                if ((i9 & 4793491) != 4793490) {
                    z = true;
                } else {
                    z = false;
                }
                if (ra3Var2.R(i9 & 1, z)) {
                    ra3Var2.W();
                    i7 = i2 & 1;
                    iu4Var = iu4.b;
                    if (i7 != 0 || ra3Var2.A()) {
                        if (i10 != 0) {
                            x83Var3 = null;
                        }
                        x83 x83Var10 = i5 == 0 ? x83Var2 : null;
                        if ((i3 & 128) != 0) {
                            wf5VarD = ze9.d(16.0f, 22.0f, 16.0f, 0.0f, 8);
                            i8 = i9 & (-29360129);
                        } else {
                            i8 = i9;
                            wf5VarD = wf5Var2;
                        }
                        x83Var6 = x83Var10;
                        x83Var7 = x83Var3;
                        lu4Var3 = iu4Var;
                    } else {
                        ra3Var2.U();
                        if ((i3 & 128) != 0) {
                            i9 &= -29360129;
                        }
                        x83Var7 = x83Var3;
                        i8 = i9;
                        wf5VarD = wf5Var2;
                        lu4Var3 = lu4Var;
                        x83Var6 = x83Var2;
                    }
                    ra3Var2.q();
                    lu4 lu4VarD = r48.d(ln8.e(nt6.c(ze9.h(lu4Var3, wf5VarD), 1.0f), sq1.Y.U), u65Var.a, ej9.a);
                    lo8Var = wk1.a;
                    if (x83Var7 == null || x83Var6 == null) {
                        ra3Var2.a0(-1156271589);
                        ra3Var2.p(false);
                        lu4VarB = iu4Var;
                    } else {
                        ra3Var2.a0(-1156272502);
                        boolean z4 = (i8 & 3670016) == 1048576;
                        Object objO5 = ra3Var2.O();
                        if (z4 || objO5 == lo8Var) {
                            objO5 = new f55(2, x83Var6);
                            ra3Var2.k0(objO5);
                        }
                        lu4VarB = u58.b(iu4Var, false, null, null, (x83) objO5, 15);
                        ra3Var2.p(false);
                    }
                    lu4 lu4VarL = ze9.l(lu4VarD.c(lu4VarB), 16.0f, 12.0f, 16.0f, 12.0f);
                    f96 f96VarA = e96.a(i18.a, ro3.f0, ra3Var2, 48);
                    int iHashCode = Long.hashCode(ra3Var2.T);
                    qk5 qk5VarL = ra3Var2.l();
                    lu4 lu4VarD2 = x29.d(ra3Var2, lu4VarL);
                    qk1.h.getClass();
                    ra3Var2.e0();
                    if (ra3Var2.S) {
                        ra3Var2.k(u64.M0);
                    } else {
                        ra3Var2.n0();
                    }
                    t58.e(m7a.a0, ra3Var2, f96VarA);
                    t58.e(m7a.Z, ra3Var2, qk5VarL);
                    t58.e(m7a.b0, ra3Var2, Integer.valueOf(iHashCode));
                    t58.d(ra3Var2);
                    t58.e(m7a.Y, ra3Var2, lu4VarD2);
                    x83Var8 = x83Var6;
                    v65 v65Var = new v65(i, str, str2);
                    k74 k74Var = new k74(1.0f, true);
                    objO = ra3Var2.O();
                    if (objO == lo8Var) {
                        objO = new i35(22);
                        ra3Var2.k0(objO);
                    }
                    wf5 wf5Var4 = wf5VarD;
                    ln4.b(v65Var, k74Var, (z83) objO, ro3.Y, "noticeContent", null, i29.c(1637080659, new xf(8, u65Var), ra3Var2), ra3Var2, 1600896, 32);
                    if (x83Var7 != null) {
                        ra3Var2.a0(340635830);
                        int i12 = ((i8 >> 12) & 112) | 6;
                        strC = p6a.c(R.string.settings_support_development_remove, ra3Var2);
                        z3 = (((i12 & 112) ^ 48) <= 32 && ra3Var2.f(x83Var7)) || (i12 & 48) == 32;
                        objO3 = ra3Var2.O();
                        if (z3 || objO3 == lo8Var) {
                            objO3 = new f55(3, x83Var7);
                            ra3Var2.k0(objO3);
                        }
                        lu4 lu4VarC = w2a.c(iu4Var, (x83) objO3, ra3Var2);
                        zF = ra3Var2.f(strC);
                        objO4 = ra3Var2.O();
                        if (zF || objO4 == lo8Var) {
                            objO4 = new m5(strC, 27);
                            ra3Var2.k0(objO4);
                        }
                        lu4Var4 = lu4Var3;
                        ra3Var2 = ra3Var2;
                        x83Var9 = x83Var7;
                        z2 = true;
                        a(u65Var, R.drawable.ic_close_2, 18.0f, pk6.b(lu4VarC, false, (z83) objO4), ra3Var2, (i8 & 14) | 384);
                        ra3Var2.p(false);
                    } else {
                        lu4Var4 = lu4Var3;
                        ra3Var2 = ra3Var2;
                        z2 = true;
                        x83Var9 = x83Var7;
                        if (x83Var8 != null) {
                            ra3Var2.a0(340781313);
                            objO2 = ra3Var2.O();
                            if (objO2 == lo8Var) {
                                objO2 = new i35(23);
                                ra3Var2.k0(objO2);
                            }
                            a(u65Var, R.drawable.ic_chevron_right_centered, 20.0f, pk6.a(iu4Var, (z83) objO2), ra3Var2, (i8 & 14) | 384);
                            ra3Var2.p(false);
                        } else {
                            ra3Var2.a0(340975435);
                            ra3Var2.p(false);
                        }
                    }
                    ra3Var2.p(z2);
                    x83Var5 = x83Var9;
                    lu4Var2 = lu4Var4;
                    wf5Var3 = wf5Var4;
                    x83Var4 = x83Var8;
                } else {
                    ra3Var2.U();
                    lu4Var2 = lu4Var;
                    x83Var4 = x83Var2;
                    x83Var5 = x83Var3;
                    wf5Var3 = wf5Var2;
                }
                m16VarT = ra3Var2.t();
                if (m16VarT != null) {
                    m16VarT.d = new n93() { // from class: t65
                        @Override // defpackage.n93
                        public final Object k(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            l59.b(u65Var, i, str, str2, lu4Var2, x83Var5, x83Var4, wf5Var3, (ra3) obj, hv9.j(i2 | 1), i3);
                            return mm7.a;
                        }
                    };
                }
            }
            i9 |= 1572864;
            if ((12582912 & i2) == 0) {
                if ((i3 & 128) == 0) {
                    wf5Var2 = wf5Var;
                    if (ra3Var2.f(wf5Var2)) {
                    }
                    i9 |= i11;
                } else {
                    wf5Var2 = wf5Var;
                }
                i9 |= i11;
            } else {
                wf5Var2 = wf5Var;
            }
            if ((i9 & 4793491) != 4793490) {
                z = true;
            } else {
                z = false;
            }
            if (ra3Var2.R(i9 & 1, z)) {
                ra3Var2.W();
                i7 = i2 & 1;
                iu4Var = iu4.b;
                if (i7 != 0) {
                    if (i10 != 0) {
                        x83Var3 = null;
                    }
                    if (i5 == 0) {
                    }
                    if ((i3 & 128) != 0) {
                        wf5VarD = ze9.d(16.0f, 22.0f, 16.0f, 0.0f, 8);
                        i8 = i9 & (-29360129);
                    } else {
                        i8 = i9;
                        wf5VarD = wf5Var2;
                    }
                    x83Var6 = x83Var10;
                    x83Var7 = x83Var3;
                    lu4Var3 = iu4Var;
                } else {
                    if (i10 != 0) {
                        x83Var3 = null;
                    }
                    if (i5 == 0) {
                    }
                    if ((i3 & 128) != 0) {
                        wf5VarD = ze9.d(16.0f, 22.0f, 16.0f, 0.0f, 8);
                        i8 = i9 & (-29360129);
                    } else {
                        i8 = i9;
                        wf5VarD = wf5Var2;
                    }
                    x83Var6 = x83Var10;
                    x83Var7 = x83Var3;
                    lu4Var3 = iu4Var;
                }
                ra3Var2.q();
                lu4 lu4VarD3 = r48.d(ln8.e(nt6.c(ze9.h(lu4Var3, wf5VarD), 1.0f), sq1.Y.U), u65Var.a, ej9.a);
                lo8Var = wk1.a;
                if (x83Var7 == null) {
                    ra3Var2.a0(-1156271589);
                    ra3Var2.p(false);
                    lu4VarB = iu4Var;
                } else {
                    ra3Var2.a0(-1156271589);
                    ra3Var2.p(false);
                    lu4VarB = iu4Var;
                }
                lu4 lu4VarL2 = ze9.l(lu4VarD3.c(lu4VarB), 16.0f, 12.0f, 16.0f, 12.0f);
                f96 f96VarA2 = e96.a(i18.a, ro3.f0, ra3Var2, 48);
                int iHashCode2 = Long.hashCode(ra3Var2.T);
                qk5 qk5VarL2 = ra3Var2.l();
                lu4 lu4VarD4 = x29.d(ra3Var2, lu4VarL2);
                qk1.h.getClass();
                ra3Var2.e0();
                if (ra3Var2.S) {
                    ra3Var2.k(u64.M0);
                } else {
                    ra3Var2.n0();
                }
                t58.e(m7a.a0, ra3Var2, f96VarA2);
                t58.e(m7a.Z, ra3Var2, qk5VarL2);
                t58.e(m7a.b0, ra3Var2, Integer.valueOf(iHashCode2));
                t58.d(ra3Var2);
                t58.e(m7a.Y, ra3Var2, lu4VarD4);
                x83Var8 = x83Var6;
                v65 v65Var2 = new v65(i, str, str2);
                k74 k74Var2 = new k74(1.0f, true);
                objO = ra3Var2.O();
                if (objO == lo8Var) {
                    objO = new i35(22);
                    ra3Var2.k0(objO);
                }
                wf5 wf5Var5 = wf5VarD;
                ln4.b(v65Var2, k74Var2, (z83) objO, ro3.Y, "noticeContent", null, i29.c(1637080659, new xf(8, u65Var), ra3Var2), ra3Var2, 1600896, 32);
                if (x83Var7 != null) {
                    ra3Var2.a0(340635830);
                    int i13 = ((i8 >> 12) & 112) | 6;
                    strC = p6a.c(R.string.settings_support_development_remove, ra3Var2);
                    if (((i13 & 112) ^ 48) <= 32) {
                    }
                    objO3 = ra3Var2.O();
                    if (z3) {
                        objO3 = new f55(3, x83Var7);
                        ra3Var2.k0(objO3);
                    } else {
                        objO3 = new f55(3, x83Var7);
                        ra3Var2.k0(objO3);
                    }
                    lu4 lu4VarC2 = w2a.c(iu4Var, (x83) objO3, ra3Var2);
                    zF = ra3Var2.f(strC);
                    objO4 = ra3Var2.O();
                    if (zF) {
                        objO4 = new m5(strC, 27);
                        ra3Var2.k0(objO4);
                    } else {
                        objO4 = new m5(strC, 27);
                        ra3Var2.k0(objO4);
                    }
                    lu4Var4 = lu4Var3;
                    ra3Var2 = ra3Var2;
                    x83Var9 = x83Var7;
                    z2 = true;
                    a(u65Var, R.drawable.ic_close_2, 18.0f, pk6.b(lu4VarC2, false, (z83) objO4), ra3Var2, (i8 & 14) | 384);
                    ra3Var2.p(false);
                } else {
                    lu4Var4 = lu4Var3;
                    ra3Var2 = ra3Var2;
                    z2 = true;
                    x83Var9 = x83Var7;
                    if (x83Var8 != null) {
                        ra3Var2.a0(340781313);
                        objO2 = ra3Var2.O();
                        if (objO2 == lo8Var) {
                            objO2 = new i35(23);
                            ra3Var2.k0(objO2);
                        }
                        a(u65Var, R.drawable.ic_chevron_right_centered, 20.0f, pk6.a(iu4Var, (z83) objO2), ra3Var2, (i8 & 14) | 384);
                        ra3Var2.p(false);
                    } else {
                        ra3Var2.a0(340975435);
                        ra3Var2.p(false);
                    }
                }
                ra3Var2.p(z2);
                x83Var5 = x83Var9;
                lu4Var2 = lu4Var4;
                wf5Var3 = wf5Var5;
                x83Var4 = x83Var8;
            } else {
                ra3Var2.U();
                lu4Var2 = lu4Var;
                x83Var4 = x83Var2;
                x83Var5 = x83Var3;
                wf5Var3 = wf5Var2;
            }
            m16VarT = ra3Var2.t();
            if (m16VarT != null) {
                m16VarT.d = new n93() { // from class: t65
                    @Override // defpackage.n93
                    public final Object k(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        l59.b(u65Var, i, str, str2, lu4Var2, x83Var5, x83Var4, wf5Var3, (ra3) obj, hv9.j(i2 | 1), i3);
                        return mm7.a;
                    }
                };
            }
        }
        i9 = 221184 | i4;
        x83Var3 = x83Var;
        i5 = i3 & 64;
        if (i5 != 0) {
            if ((1572864 & i2) == 0) {
                if (ra3Var2.h(x83Var2)) {
                    i6 = 1048576;
                } else {
                    i6 = 524288;
                }
                i9 |= i6;
            }
            if ((12582912 & i2) == 0) {
                if ((i3 & 128) == 0) {
                    wf5Var2 = wf5Var;
                    if (ra3Var2.f(wf5Var2)) {
                    }
                    i9 |= i11;
                } else {
                    wf5Var2 = wf5Var;
                }
                i9 |= i11;
            } else {
                wf5Var2 = wf5Var;
            }
            if ((i9 & 4793491) != 4793490) {
                z = true;
            } else {
                z = false;
            }
            if (ra3Var2.R(i9 & 1, z)) {
                ra3Var2.W();
                i7 = i2 & 1;
                iu4Var = iu4.b;
                if (i7 != 0) {
                    if (i10 != 0) {
                        x83Var3 = null;
                    }
                    if (i5 == 0) {
                    }
                    if ((i3 & 128) != 0) {
                        wf5VarD = ze9.d(16.0f, 22.0f, 16.0f, 0.0f, 8);
                        i8 = i9 & (-29360129);
                    } else {
                        i8 = i9;
                        wf5VarD = wf5Var2;
                    }
                    x83Var6 = x83Var10;
                    x83Var7 = x83Var3;
                    lu4Var3 = iu4Var;
                } else {
                    if (i10 != 0) {
                        x83Var3 = null;
                    }
                    if (i5 == 0) {
                    }
                    if ((i3 & 128) != 0) {
                        wf5VarD = ze9.d(16.0f, 22.0f, 16.0f, 0.0f, 8);
                        i8 = i9 & (-29360129);
                    } else {
                        i8 = i9;
                        wf5VarD = wf5Var2;
                    }
                    x83Var6 = x83Var10;
                    x83Var7 = x83Var3;
                    lu4Var3 = iu4Var;
                }
                ra3Var2.q();
                lu4 lu4VarD5 = r48.d(ln8.e(nt6.c(ze9.h(lu4Var3, wf5VarD), 1.0f), sq1.Y.U), u65Var.a, ej9.a);
                lo8Var = wk1.a;
                if (x83Var7 == null) {
                    ra3Var2.a0(-1156271589);
                    ra3Var2.p(false);
                    lu4VarB = iu4Var;
                } else {
                    ra3Var2.a0(-1156271589);
                    ra3Var2.p(false);
                    lu4VarB = iu4Var;
                }
                lu4 lu4VarL3 = ze9.l(lu4VarD5.c(lu4VarB), 16.0f, 12.0f, 16.0f, 12.0f);
                f96 f96VarA3 = e96.a(i18.a, ro3.f0, ra3Var2, 48);
                int iHashCode3 = Long.hashCode(ra3Var2.T);
                qk5 qk5VarL3 = ra3Var2.l();
                lu4 lu4VarD6 = x29.d(ra3Var2, lu4VarL3);
                qk1.h.getClass();
                ra3Var2.e0();
                if (ra3Var2.S) {
                    ra3Var2.k(u64.M0);
                } else {
                    ra3Var2.n0();
                }
                t58.e(m7a.a0, ra3Var2, f96VarA3);
                t58.e(m7a.Z, ra3Var2, qk5VarL3);
                t58.e(m7a.b0, ra3Var2, Integer.valueOf(iHashCode3));
                t58.d(ra3Var2);
                t58.e(m7a.Y, ra3Var2, lu4VarD6);
                x83Var8 = x83Var6;
                v65 v65Var3 = new v65(i, str, str2);
                k74 k74Var3 = new k74(1.0f, true);
                objO = ra3Var2.O();
                if (objO == lo8Var) {
                    objO = new i35(22);
                    ra3Var2.k0(objO);
                }
                wf5 wf5Var6 = wf5VarD;
                ln4.b(v65Var3, k74Var3, (z83) objO, ro3.Y, "noticeContent", null, i29.c(1637080659, new xf(8, u65Var), ra3Var2), ra3Var2, 1600896, 32);
                if (x83Var7 != null) {
                    ra3Var2.a0(340635830);
                    int i14 = ((i8 >> 12) & 112) | 6;
                    strC = p6a.c(R.string.settings_support_development_remove, ra3Var2);
                    if (((i14 & 112) ^ 48) <= 32) {
                    }
                    objO3 = ra3Var2.O();
                    if (z3) {
                        objO3 = new f55(3, x83Var7);
                        ra3Var2.k0(objO3);
                    } else {
                        objO3 = new f55(3, x83Var7);
                        ra3Var2.k0(objO3);
                    }
                    lu4 lu4VarC3 = w2a.c(iu4Var, (x83) objO3, ra3Var2);
                    zF = ra3Var2.f(strC);
                    objO4 = ra3Var2.O();
                    if (zF) {
                        objO4 = new m5(strC, 27);
                        ra3Var2.k0(objO4);
                    } else {
                        objO4 = new m5(strC, 27);
                        ra3Var2.k0(objO4);
                    }
                    lu4Var4 = lu4Var3;
                    ra3Var2 = ra3Var2;
                    x83Var9 = x83Var7;
                    z2 = true;
                    a(u65Var, R.drawable.ic_close_2, 18.0f, pk6.b(lu4VarC3, false, (z83) objO4), ra3Var2, (i8 & 14) | 384);
                    ra3Var2.p(false);
                } else {
                    lu4Var4 = lu4Var3;
                    ra3Var2 = ra3Var2;
                    z2 = true;
                    x83Var9 = x83Var7;
                    if (x83Var8 != null) {
                        ra3Var2.a0(340781313);
                        objO2 = ra3Var2.O();
                        if (objO2 == lo8Var) {
                            objO2 = new i35(23);
                            ra3Var2.k0(objO2);
                        }
                        a(u65Var, R.drawable.ic_chevron_right_centered, 20.0f, pk6.a(iu4Var, (z83) objO2), ra3Var2, (i8 & 14) | 384);
                        ra3Var2.p(false);
                    } else {
                        ra3Var2.a0(340975435);
                        ra3Var2.p(false);
                    }
                }
                ra3Var2.p(z2);
                x83Var5 = x83Var9;
                lu4Var2 = lu4Var4;
                wf5Var3 = wf5Var6;
                x83Var4 = x83Var8;
            } else {
                ra3Var2.U();
                lu4Var2 = lu4Var;
                x83Var4 = x83Var2;
                x83Var5 = x83Var3;
                wf5Var3 = wf5Var2;
            }
            m16VarT = ra3Var2.t();
            if (m16VarT != null) {
                m16VarT.d = new n93() { // from class: t65
                    @Override // defpackage.n93
                    public final Object k(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        l59.b(u65Var, i, str, str2, lu4Var2, x83Var5, x83Var4, wf5Var3, (ra3) obj, hv9.j(i2 | 1), i3);
                        return mm7.a;
                    }
                };
            }
        }
        i9 |= 1572864;
        if ((12582912 & i2) == 0) {
            if ((i3 & 128) == 0) {
                wf5Var2 = wf5Var;
                if (ra3Var2.f(wf5Var2)) {
                }
                i9 |= i11;
            } else {
                wf5Var2 = wf5Var;
            }
            i9 |= i11;
        } else {
            wf5Var2 = wf5Var;
        }
        if ((i9 & 4793491) != 4793490) {
            z = true;
        } else {
            z = false;
        }
        if (ra3Var2.R(i9 & 1, z)) {
            ra3Var2.W();
            i7 = i2 & 1;
            iu4Var = iu4.b;
            if (i7 != 0) {
                if (i10 != 0) {
                    x83Var3 = null;
                }
                if (i5 == 0) {
                }
                if ((i3 & 128) != 0) {
                    wf5VarD = ze9.d(16.0f, 22.0f, 16.0f, 0.0f, 8);
                    i8 = i9 & (-29360129);
                } else {
                    i8 = i9;
                    wf5VarD = wf5Var2;
                }
                x83Var6 = x83Var10;
                x83Var7 = x83Var3;
                lu4Var3 = iu4Var;
            } else {
                if (i10 != 0) {
                    x83Var3 = null;
                }
                if (i5 == 0) {
                }
                if ((i3 & 128) != 0) {
                    wf5VarD = ze9.d(16.0f, 22.0f, 16.0f, 0.0f, 8);
                    i8 = i9 & (-29360129);
                } else {
                    i8 = i9;
                    wf5VarD = wf5Var2;
                }
                x83Var6 = x83Var10;
                x83Var7 = x83Var3;
                lu4Var3 = iu4Var;
            }
            ra3Var2.q();
            lu4 lu4VarD7 = r48.d(ln8.e(nt6.c(ze9.h(lu4Var3, wf5VarD), 1.0f), sq1.Y.U), u65Var.a, ej9.a);
            lo8Var = wk1.a;
            if (x83Var7 == null) {
                ra3Var2.a0(-1156271589);
                ra3Var2.p(false);
                lu4VarB = iu4Var;
            } else {
                ra3Var2.a0(-1156271589);
                ra3Var2.p(false);
                lu4VarB = iu4Var;
            }
            lu4 lu4VarL4 = ze9.l(lu4VarD7.c(lu4VarB), 16.0f, 12.0f, 16.0f, 12.0f);
            f96 f96VarA4 = e96.a(i18.a, ro3.f0, ra3Var2, 48);
            int iHashCode4 = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL4 = ra3Var2.l();
            lu4 lu4VarD8 = x29.d(ra3Var2, lu4VarL4);
            qk1.h.getClass();
            ra3Var2.e0();
            if (ra3Var2.S) {
                ra3Var2.k(u64.M0);
            } else {
                ra3Var2.n0();
            }
            t58.e(m7a.a0, ra3Var2, f96VarA4);
            t58.e(m7a.Z, ra3Var2, qk5VarL4);
            t58.e(m7a.b0, ra3Var2, Integer.valueOf(iHashCode4));
            t58.d(ra3Var2);
            t58.e(m7a.Y, ra3Var2, lu4VarD8);
            x83Var8 = x83Var6;
            v65 v65Var4 = new v65(i, str, str2);
            k74 k74Var4 = new k74(1.0f, true);
            objO = ra3Var2.O();
            if (objO == lo8Var) {
                objO = new i35(22);
                ra3Var2.k0(objO);
            }
            wf5 wf5Var7 = wf5VarD;
            ln4.b(v65Var4, k74Var4, (z83) objO, ro3.Y, "noticeContent", null, i29.c(1637080659, new xf(8, u65Var), ra3Var2), ra3Var2, 1600896, 32);
            if (x83Var7 != null) {
                ra3Var2.a0(340635830);
                int i15 = ((i8 >> 12) & 112) | 6;
                strC = p6a.c(R.string.settings_support_development_remove, ra3Var2);
                if (((i15 & 112) ^ 48) <= 32) {
                }
                objO3 = ra3Var2.O();
                if (z3) {
                    objO3 = new f55(3, x83Var7);
                    ra3Var2.k0(objO3);
                } else {
                    objO3 = new f55(3, x83Var7);
                    ra3Var2.k0(objO3);
                }
                lu4 lu4VarC4 = w2a.c(iu4Var, (x83) objO3, ra3Var2);
                zF = ra3Var2.f(strC);
                objO4 = ra3Var2.O();
                if (zF) {
                    objO4 = new m5(strC, 27);
                    ra3Var2.k0(objO4);
                } else {
                    objO4 = new m5(strC, 27);
                    ra3Var2.k0(objO4);
                }
                lu4Var4 = lu4Var3;
                ra3Var2 = ra3Var2;
                x83Var9 = x83Var7;
                z2 = true;
                a(u65Var, R.drawable.ic_close_2, 18.0f, pk6.b(lu4VarC4, false, (z83) objO4), ra3Var2, (i8 & 14) | 384);
                ra3Var2.p(false);
            } else {
                lu4Var4 = lu4Var3;
                ra3Var2 = ra3Var2;
                z2 = true;
                x83Var9 = x83Var7;
                if (x83Var8 != null) {
                    ra3Var2.a0(340781313);
                    objO2 = ra3Var2.O();
                    if (objO2 == lo8Var) {
                        objO2 = new i35(23);
                        ra3Var2.k0(objO2);
                    }
                    a(u65Var, R.drawable.ic_chevron_right_centered, 20.0f, pk6.a(iu4Var, (z83) objO2), ra3Var2, (i8 & 14) | 384);
                    ra3Var2.p(false);
                } else {
                    ra3Var2.a0(340975435);
                    ra3Var2.p(false);
                }
            }
            ra3Var2.p(z2);
            x83Var5 = x83Var9;
            lu4Var2 = lu4Var4;
            wf5Var3 = wf5Var7;
            x83Var4 = x83Var8;
        } else {
            ra3Var2.U();
            lu4Var2 = lu4Var;
            x83Var4 = x83Var2;
            x83Var5 = x83Var3;
            wf5Var3 = wf5Var2;
        }
        m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new n93() { // from class: t65
                @Override // defpackage.n93
                public final Object k(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    l59.b(u65Var, i, str, str2, lu4Var2, x83Var5, x83Var4, wf5Var3, (ra3) obj, hv9.j(i2 | 1), i3);
                    return mm7.a;
                }
            };
        }
    }

    public static final pb1 c(rl6 rl6Var) {
        rl6Var.getClass();
        if (rl6Var instanceof kp1) {
            return ((kp1) rl6Var).b;
        }
        if (rl6Var instanceof sl6) {
            return c(((sl6) rl6Var).a);
        }
        return null;
    }

    public static boolean d(int i) {
        int type = Character.getType(i);
        return type == 23 || type == 20 || type == 22 || type == 30 || type == 29 || type == 24 || type == 21;
    }
}
