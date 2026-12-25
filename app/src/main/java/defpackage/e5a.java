package defpackage;

import com.pryshedko.mtisland.R;
import com.pryshedko.mtisland.utils.shizuku.ShadeBlockUserService;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class e5a {
    public static final void a(lu4 lu4Var, k21 k21Var, z83 z83Var, ra3 ra3Var, int i) {
        ra3 ra3Var2;
        Enum r8;
        ra3 ra3Var3 = ra3Var;
        xj1 xj1Var = m7a.Y;
        xj1 xj1Var2 = m7a.b0;
        xj1 xj1Var3 = m7a.Z;
        xj1 xj1Var4 = m7a.a0;
        ra3Var3.c0(-1742385014);
        int i2 = i | (ra3Var3.h(k21Var) ? 32 : 16) | (ra3Var3.h(z83Var) ? 256 : 128);
        if (ra3Var3.R(i2 & 1, (i2 & 147) != 146)) {
            lu4 lu4VarP = nt6.p(nt6.c(lu4Var, 1.0f), 3);
            hh1 hh1VarA = gh1.a(i18.c, ro3.h0, ra3Var3, 0);
            int iHashCode = Long.hashCode(ra3Var3.T);
            qk5 qk5VarL = ra3Var3.l();
            lu4 lu4VarD = x29.d(ra3Var3, lu4VarP);
            qk1.h.getClass();
            ra3Var3.e0();
            boolean z = ra3Var3.S;
            e04 e04Var = u64.M0;
            if (z) {
                ra3Var3.k(e04Var);
            } else {
                ra3Var3.n0();
            }
            t58.e(xj1Var4, ra3Var3, hh1VarA);
            t58.e(xj1Var3, ra3Var3, qk5VarL);
            hi0.r(iHashCode, ra3Var3, xj1Var2, ra3Var3);
            t58.e(xj1Var, ra3Var3, lu4VarD);
            if (k21Var == null || (r8 = k21Var.E) == null) {
                r8 = uz.Y;
            }
            ft2 ft2Var = h00.g0;
            ft2Var.getClass();
            i0 i0Var = new i0(0, ft2Var);
            int i3 = 0;
            while (true) {
                if (!i0Var.hasNext()) {
                    i3 = -1;
                    break;
                } else if (((h00) i0Var.next()).U == r8) {
                    break;
                } else {
                    i3++;
                }
            }
            Integer numValueOf = Integer.valueOf(i3);
            if (i3 < 0) {
                numValueOf = null;
            }
            int iIntValue = numValueOf != null ? numValueOf.intValue() : 3;
            iu4 iu4Var = iu4.b;
            lu4 lu4VarM = ze9.m(iu4Var, 0.0f, 22.0f, 0.0f, 0.0f, 13);
            f96 f96VarA = e96.a(i18.a, ro3.e0, ra3Var3, 0);
            int i4 = iIntValue;
            int iHashCode2 = Long.hashCode(ra3Var3.T);
            qk5 qk5VarL2 = ra3Var3.l();
            lu4 lu4VarD2 = x29.d(ra3Var3, lu4VarM);
            qk1.h.getClass();
            ra3Var3.e0();
            if (ra3Var3.S) {
                ra3Var3.k(e04Var);
            } else {
                ra3Var3.n0();
            }
            t58.e(xj1Var4, ra3Var3, f96VarA);
            t58.e(xj1Var3, ra3Var3, qk5VarL2);
            hi0.r(iHashCode2, ra3Var3, xj1Var2, ra3Var3);
            lu4 lu4VarP2 = nt6.p(ze9.m(nt6.p(j33.e(ra3Var3, lu4VarD2, xj1Var, 1.0f, true), 3), 24.0f, 0.0f, 0.0f, 0.0f, 14), 2);
            String strC = p6a.c(R.string.add_barcode_type, ra3Var3);
            i07 i07Var = jn4.a;
            nc7.b(strC, lu4VarP2, ((hn4) ra3Var3.j(i07Var)).a.a, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((hn4) ra3Var3.j(i07Var)).b.h, ra3Var, 0, 0, 131064);
            ra3 ra3Var4 = ra3Var;
            ra3Var4.p(true);
            Object objO = ra3Var4.O();
            lo8 lo8Var = wk1.a;
            Object obj = objO;
            if (objO == lo8Var) {
                ArrayList arrayList = new ArrayList(ye1.r(ft2Var, 10));
                i0 i0Var2 = new i0(0, ft2Var);
                while (i0Var2.hasNext()) {
                    arrayList.add(new p67(null, Integer.valueOf(((h00) i0Var2.next()).V), null, r67.U, null, null, null, 501));
                }
                ra3Var4.k0(arrayList);
                obj = arrayList;
            }
            List list = (List) obj;
            lu4 lu4VarC = nt6.c(nt6.p(x79.e(ze9.m(iu4Var, 0.0f, 14.0f, 0.0f, 0.0f, 13), 0.0f, ie6.e(ra3Var4) ? 16.0f : 0.0f, ie6.e(ra3Var4) ? 16.0f : 0.0f, ra3Var4, 0), 3), 1.0f);
            wf5 wf5VarB = ze9.b(2, 16.0f);
            boolean zH = ra3Var4.h(list) | ra3Var4.d(i4) | ((i2 & 896) == 256);
            Object objO2 = ra3Var4.O();
            if (zH || objO2 == lo8Var) {
                objO2 = new i00(list, i4, z83Var, 0);
                ra3Var4.k0(objO2);
            }
            s8a.b(lu4VarC, null, wf5VarB, null, null, null, false, null, (z83) objO2, ra3Var4, 384, 506);
            ra3Var4.p(true);
            ra3Var2 = ra3Var4;
        } else {
            ra3Var3.U();
            ra3Var2 = ra3Var3;
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new e8(lu4Var, k21Var, z83Var, i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0116  */
    /* JADX WARN: Code duplicated, block: B:103:0x0133  */
    /* JADX WARN: Code duplicated, block: B:106:0x0154  */
    /* JADX WARN: Code duplicated, block: B:107:0x015a  */
    /* JADX WARN: Code duplicated, block: B:109:0x0180  */
    /* JADX WARN: Code duplicated, block: B:112:0x018d  */
    /* JADX WARN: Code duplicated, block: B:114:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:40:0x0068  */
    /* JADX WARN: Code duplicated, block: B:42:0x006d  */
    /* JADX WARN: Code duplicated, block: B:44:0x0071  */
    /* JADX WARN: Code duplicated, block: B:46:0x0079  */
    /* JADX WARN: Code duplicated, block: B:47:0x007c  */
    /* JADX WARN: Code duplicated, block: B:51:0x0085  */
    /* JADX WARN: Code duplicated, block: B:53:0x0089  */
    /* JADX WARN: Code duplicated, block: B:55:0x008c  */
    /* JADX WARN: Code duplicated, block: B:57:0x0094  */
    /* JADX WARN: Code duplicated, block: B:58:0x0097  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:64:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:66:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:68:0x00af  */
    /* JADX WARN: Code duplicated, block: B:69:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:73:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:74:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:77:0x00cd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:78:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:79:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:81:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:82:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:84:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:85:0x00df  */
    /* JADX WARN: Code duplicated, block: B:87:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:88:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:91:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:93:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:94:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:97:0x0100 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:98:0x0102  */
    public static final void b(final zg5 zg5Var, final String str, final lu4 lu4Var, o9 o9Var, zo1 zo1Var, float f, o40 o40Var, ra3 ra3Var, final int i, final int i2) {
        int i3;
        final o9 o9Var2;
        int i4;
        int i5;
        int i6;
        float f2;
        int i7;
        int i8;
        o40 o40Var2;
        int i9;
        int i10;
        boolean z;
        final zo1 zo1Var2;
        final float f3;
        final o40 o40Var3;
        m16 m16VarT;
        o9 o9Var3;
        zo1 zo1Var3;
        float f4;
        o40 o40Var4;
        lu4 lu4VarB;
        lo8 lo8Var;
        Object objO;
        boolean z2;
        Object objO2;
        ra3Var.c0(1142754848);
        if ((i & 6) == 0) {
            i3 = ((i & 8) == 0 ? ra3Var.f(zg5Var) : ra3Var.h(zg5Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= ra3Var.f(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= ra3Var.f(lu4Var) ? 256 : 128;
        }
        int i11 = i2 & 8;
        if (i11 == 0) {
            if ((i & 3072) == 0) {
                o9Var2 = o9Var;
                i3 |= ra3Var.f(o9Var2) ? 2048 : 1024;
            }
            i4 = i2 & 16;
            if (i4 != 0) {
                if ((i & 24576) == 0) {
                    if (ra3Var.f(zo1Var)) {
                        i5 = 16384;
                    } else {
                        i5 = 8192;
                    }
                    i3 |= i5;
                }
                i6 = i2 & 32;
                if (i6 != 0) {
                    if ((196608 & i) == 0) {
                        f2 = f;
                        if (ra3Var.c(f2)) {
                            i7 = 131072;
                        } else {
                            i7 = ShadeBlockUserService.DISABLE_EXPAND;
                        }
                        i3 |= i7;
                    }
                    i8 = i2 & 64;
                    if (i8 != 0) {
                        if ((1572864 & i) == 0) {
                            o40Var2 = o40Var;
                            if (ra3Var.f(o40Var2)) {
                                i9 = 1048576;
                            } else {
                                i9 = 524288;
                            }
                            i3 |= i9;
                        }
                        i10 = i3;
                        if ((599187 & i3) != 599186) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (ra3Var.R(i10 & 1, z)) {
                            if (i11 != 0) {
                                o9Var3 = ro3.Z;
                            } else {
                                o9Var3 = o9Var2;
                            }
                            if (i4 != 0) {
                                zo1Var3 = yo1.b;
                            } else {
                                zo1Var3 = zo1Var;
                            }
                            if (i6 != 0) {
                                f4 = 1.0f;
                            } else {
                                f4 = f2;
                            }
                            if (i8 != 0) {
                                o40Var4 = null;
                            } else {
                                o40Var4 = o40Var2;
                            }
                            lu4VarB = iu4.b;
                            lo8Var = wk1.a;
                            if (str != null) {
                                ra3Var.a0(1899222916);
                                if ((i10 & 112) == 32) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                objO2 = ra3Var.O();
                                if (z2 || objO2 == lo8Var) {
                                    objO2 = new m5(str, 18);
                                    ra3Var.k0(objO2);
                                }
                                lu4VarB = pk6.b(lu4VarB, false, (z83) objO2);
                                ra3Var.p(false);
                            } else {
                                ra3Var.a0(1899381698);
                                ra3Var.p(false);
                            }
                            lu4 lu4VarI = df9.i(ln8.f(lu4Var.c(lu4VarB)), zg5Var, o9Var3, zo1Var3, f4, o40Var4, 2);
                            objO = ra3Var.O();
                            if (objO == lo8Var) {
                                objO = be.g;
                                ra3Var.k0(objO);
                            }
                            sn4 sn4Var = (sn4) objO;
                            int iHashCode = Long.hashCode(ra3Var.T);
                            lu4 lu4VarD = x29.d(ra3Var, lu4VarI);
                            qk5 qk5VarL = ra3Var.l();
                            qk1.h.getClass();
                            ra3Var.e0();
                            if (ra3Var.S) {
                                ra3Var.k(u64.M0);
                            } else {
                                ra3Var.n0();
                            }
                            t58.e(m7a.a0, ra3Var, sn4Var);
                            t58.e(m7a.Z, ra3Var, qk5VarL);
                            t58.d(ra3Var);
                            t58.e(m7a.Y, ra3Var, lu4VarD);
                            t58.e(m7a.b0, ra3Var, Integer.valueOf(iHashCode));
                            ra3Var.p(true);
                            f3 = f4;
                            o40Var3 = o40Var4;
                            o9Var2 = o9Var3;
                            zo1Var2 = zo1Var3;
                        } else {
                            ra3Var.U();
                            zo1Var2 = zo1Var;
                            f3 = f2;
                            o40Var3 = o40Var2;
                        }
                        m16VarT = ra3Var.t();
                        if (m16VarT != null) {
                            m16VarT.d = new n93() { // from class: ls3
                                @Override // defpackage.n93
                                public final Object k(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    e5a.b(zg5Var, str, lu4Var, o9Var2, zo1Var2, f3, o40Var3, (ra3) obj, hv9.j(i | 1), i2);
                                    return mm7.a;
                                }
                            };
                        }
                    }
                    i3 |= 1572864;
                    o40Var2 = o40Var;
                    i10 = i3;
                    if ((599187 & i3) != 599186) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (ra3Var.R(i10 & 1, z)) {
                        if (i11 != 0) {
                            o9Var3 = ro3.Z;
                        } else {
                            o9Var3 = o9Var2;
                        }
                        if (i4 != 0) {
                            zo1Var3 = yo1.b;
                        } else {
                            zo1Var3 = zo1Var;
                        }
                        if (i6 != 0) {
                            f4 = 1.0f;
                        } else {
                            f4 = f2;
                        }
                        if (i8 != 0) {
                            o40Var4 = null;
                        } else {
                            o40Var4 = o40Var2;
                        }
                        lu4VarB = iu4.b;
                        lo8Var = wk1.a;
                        if (str != null) {
                            ra3Var.a0(1899222916);
                            if ((i10 & 112) == 32) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            objO2 = ra3Var.O();
                            if (z2) {
                                objO2 = new m5(str, 18);
                                ra3Var.k0(objO2);
                            } else {
                                objO2 = new m5(str, 18);
                                ra3Var.k0(objO2);
                            }
                            lu4VarB = pk6.b(lu4VarB, false, (z83) objO2);
                            ra3Var.p(false);
                        } else {
                            ra3Var.a0(1899381698);
                            ra3Var.p(false);
                        }
                        lu4 lu4VarI2 = df9.i(ln8.f(lu4Var.c(lu4VarB)), zg5Var, o9Var3, zo1Var3, f4, o40Var4, 2);
                        objO = ra3Var.O();
                        if (objO == lo8Var) {
                            objO = be.g;
                            ra3Var.k0(objO);
                        }
                        sn4 sn4Var2 = (sn4) objO;
                        int iHashCode2 = Long.hashCode(ra3Var.T);
                        lu4 lu4VarD2 = x29.d(ra3Var, lu4VarI2);
                        qk5 qk5VarL2 = ra3Var.l();
                        qk1.h.getClass();
                        ra3Var.e0();
                        if (ra3Var.S) {
                            ra3Var.k(u64.M0);
                        } else {
                            ra3Var.n0();
                        }
                        t58.e(m7a.a0, ra3Var, sn4Var2);
                        t58.e(m7a.Z, ra3Var, qk5VarL2);
                        t58.d(ra3Var);
                        t58.e(m7a.Y, ra3Var, lu4VarD2);
                        t58.e(m7a.b0, ra3Var, Integer.valueOf(iHashCode2));
                        ra3Var.p(true);
                        f3 = f4;
                        o40Var3 = o40Var4;
                        o9Var2 = o9Var3;
                        zo1Var2 = zo1Var3;
                    } else {
                        ra3Var.U();
                        zo1Var2 = zo1Var;
                        f3 = f2;
                        o40Var3 = o40Var2;
                    }
                    m16VarT = ra3Var.t();
                    if (m16VarT != null) {
                        m16VarT.d = new n93() { // from class: ls3
                            @Override // defpackage.n93
                            public final Object k(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                e5a.b(zg5Var, str, lu4Var, o9Var2, zo1Var2, f3, o40Var3, (ra3) obj, hv9.j(i | 1), i2);
                                return mm7.a;
                            }
                        };
                    }
                }
                i3 |= 196608;
                f2 = f;
                i8 = i2 & 64;
                if (i8 != 0) {
                    if ((1572864 & i) == 0) {
                        o40Var2 = o40Var;
                        if (ra3Var.f(o40Var2)) {
                            i9 = 1048576;
                        } else {
                            i9 = 524288;
                        }
                        i3 |= i9;
                    }
                    i10 = i3;
                    if ((599187 & i3) != 599186) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (ra3Var.R(i10 & 1, z)) {
                        if (i11 != 0) {
                            o9Var3 = ro3.Z;
                        } else {
                            o9Var3 = o9Var2;
                        }
                        if (i4 != 0) {
                            zo1Var3 = yo1.b;
                        } else {
                            zo1Var3 = zo1Var;
                        }
                        if (i6 != 0) {
                            f4 = 1.0f;
                        } else {
                            f4 = f2;
                        }
                        if (i8 != 0) {
                            o40Var4 = null;
                        } else {
                            o40Var4 = o40Var2;
                        }
                        lu4VarB = iu4.b;
                        lo8Var = wk1.a;
                        if (str != null) {
                            ra3Var.a0(1899222916);
                            if ((i10 & 112) == 32) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            objO2 = ra3Var.O();
                            if (z2) {
                                objO2 = new m5(str, 18);
                                ra3Var.k0(objO2);
                            } else {
                                objO2 = new m5(str, 18);
                                ra3Var.k0(objO2);
                            }
                            lu4VarB = pk6.b(lu4VarB, false, (z83) objO2);
                            ra3Var.p(false);
                        } else {
                            ra3Var.a0(1899381698);
                            ra3Var.p(false);
                        }
                        lu4 lu4VarI3 = df9.i(ln8.f(lu4Var.c(lu4VarB)), zg5Var, o9Var3, zo1Var3, f4, o40Var4, 2);
                        objO = ra3Var.O();
                        if (objO == lo8Var) {
                            objO = be.g;
                            ra3Var.k0(objO);
                        }
                        sn4 sn4Var3 = (sn4) objO;
                        int iHashCode3 = Long.hashCode(ra3Var.T);
                        lu4 lu4VarD3 = x29.d(ra3Var, lu4VarI3);
                        qk5 qk5VarL3 = ra3Var.l();
                        qk1.h.getClass();
                        ra3Var.e0();
                        if (ra3Var.S) {
                            ra3Var.k(u64.M0);
                        } else {
                            ra3Var.n0();
                        }
                        t58.e(m7a.a0, ra3Var, sn4Var3);
                        t58.e(m7a.Z, ra3Var, qk5VarL3);
                        t58.d(ra3Var);
                        t58.e(m7a.Y, ra3Var, lu4VarD3);
                        t58.e(m7a.b0, ra3Var, Integer.valueOf(iHashCode3));
                        ra3Var.p(true);
                        f3 = f4;
                        o40Var3 = o40Var4;
                        o9Var2 = o9Var3;
                        zo1Var2 = zo1Var3;
                    } else {
                        ra3Var.U();
                        zo1Var2 = zo1Var;
                        f3 = f2;
                        o40Var3 = o40Var2;
                    }
                    m16VarT = ra3Var.t();
                    if (m16VarT != null) {
                        m16VarT.d = new n93() { // from class: ls3
                            @Override // defpackage.n93
                            public final Object k(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                e5a.b(zg5Var, str, lu4Var, o9Var2, zo1Var2, f3, o40Var3, (ra3) obj, hv9.j(i | 1), i2);
                                return mm7.a;
                            }
                        };
                    }
                }
                i3 |= 1572864;
                o40Var2 = o40Var;
                i10 = i3;
                if ((599187 & i3) != 599186) {
                    z = true;
                } else {
                    z = false;
                }
                if (ra3Var.R(i10 & 1, z)) {
                    if (i11 != 0) {
                        o9Var3 = ro3.Z;
                    } else {
                        o9Var3 = o9Var2;
                    }
                    if (i4 != 0) {
                        zo1Var3 = yo1.b;
                    } else {
                        zo1Var3 = zo1Var;
                    }
                    if (i6 != 0) {
                        f4 = 1.0f;
                    } else {
                        f4 = f2;
                    }
                    if (i8 != 0) {
                        o40Var4 = null;
                    } else {
                        o40Var4 = o40Var2;
                    }
                    lu4VarB = iu4.b;
                    lo8Var = wk1.a;
                    if (str != null) {
                        ra3Var.a0(1899222916);
                        if ((i10 & 112) == 32) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        objO2 = ra3Var.O();
                        if (z2) {
                            objO2 = new m5(str, 18);
                            ra3Var.k0(objO2);
                        } else {
                            objO2 = new m5(str, 18);
                            ra3Var.k0(objO2);
                        }
                        lu4VarB = pk6.b(lu4VarB, false, (z83) objO2);
                        ra3Var.p(false);
                    } else {
                        ra3Var.a0(1899381698);
                        ra3Var.p(false);
                    }
                    lu4 lu4VarI4 = df9.i(ln8.f(lu4Var.c(lu4VarB)), zg5Var, o9Var3, zo1Var3, f4, o40Var4, 2);
                    objO = ra3Var.O();
                    if (objO == lo8Var) {
                        objO = be.g;
                        ra3Var.k0(objO);
                    }
                    sn4 sn4Var4 = (sn4) objO;
                    int iHashCode4 = Long.hashCode(ra3Var.T);
                    lu4 lu4VarD4 = x29.d(ra3Var, lu4VarI4);
                    qk5 qk5VarL4 = ra3Var.l();
                    qk1.h.getClass();
                    ra3Var.e0();
                    if (ra3Var.S) {
                        ra3Var.k(u64.M0);
                    } else {
                        ra3Var.n0();
                    }
                    t58.e(m7a.a0, ra3Var, sn4Var4);
                    t58.e(m7a.Z, ra3Var, qk5VarL4);
                    t58.d(ra3Var);
                    t58.e(m7a.Y, ra3Var, lu4VarD4);
                    t58.e(m7a.b0, ra3Var, Integer.valueOf(iHashCode4));
                    ra3Var.p(true);
                    f3 = f4;
                    o40Var3 = o40Var4;
                    o9Var2 = o9Var3;
                    zo1Var2 = zo1Var3;
                } else {
                    ra3Var.U();
                    zo1Var2 = zo1Var;
                    f3 = f2;
                    o40Var3 = o40Var2;
                }
                m16VarT = ra3Var.t();
                if (m16VarT != null) {
                    m16VarT.d = new n93() { // from class: ls3
                        @Override // defpackage.n93
                        public final Object k(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            e5a.b(zg5Var, str, lu4Var, o9Var2, zo1Var2, f3, o40Var3, (ra3) obj, hv9.j(i | 1), i2);
                            return mm7.a;
                        }
                    };
                }
            }
            i3 |= 24576;
            i6 = i2 & 32;
            if (i6 != 0) {
                if ((196608 & i) == 0) {
                    f2 = f;
                    if (ra3Var.c(f2)) {
                        i7 = 131072;
                    } else {
                        i7 = ShadeBlockUserService.DISABLE_EXPAND;
                    }
                    i3 |= i7;
                }
                i8 = i2 & 64;
                if (i8 != 0) {
                    if ((1572864 & i) == 0) {
                        o40Var2 = o40Var;
                        if (ra3Var.f(o40Var2)) {
                            i9 = 1048576;
                        } else {
                            i9 = 524288;
                        }
                        i3 |= i9;
                    }
                    i10 = i3;
                    if ((599187 & i3) != 599186) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (ra3Var.R(i10 & 1, z)) {
                        if (i11 != 0) {
                            o9Var3 = ro3.Z;
                        } else {
                            o9Var3 = o9Var2;
                        }
                        if (i4 != 0) {
                            zo1Var3 = yo1.b;
                        } else {
                            zo1Var3 = zo1Var;
                        }
                        if (i6 != 0) {
                            f4 = 1.0f;
                        } else {
                            f4 = f2;
                        }
                        if (i8 != 0) {
                            o40Var4 = null;
                        } else {
                            o40Var4 = o40Var2;
                        }
                        lu4VarB = iu4.b;
                        lo8Var = wk1.a;
                        if (str != null) {
                            ra3Var.a0(1899222916);
                            if ((i10 & 112) == 32) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            objO2 = ra3Var.O();
                            if (z2) {
                                objO2 = new m5(str, 18);
                                ra3Var.k0(objO2);
                            } else {
                                objO2 = new m5(str, 18);
                                ra3Var.k0(objO2);
                            }
                            lu4VarB = pk6.b(lu4VarB, false, (z83) objO2);
                            ra3Var.p(false);
                        } else {
                            ra3Var.a0(1899381698);
                            ra3Var.p(false);
                        }
                        lu4 lu4VarI5 = df9.i(ln8.f(lu4Var.c(lu4VarB)), zg5Var, o9Var3, zo1Var3, f4, o40Var4, 2);
                        objO = ra3Var.O();
                        if (objO == lo8Var) {
                            objO = be.g;
                            ra3Var.k0(objO);
                        }
                        sn4 sn4Var5 = (sn4) objO;
                        int iHashCode5 = Long.hashCode(ra3Var.T);
                        lu4 lu4VarD5 = x29.d(ra3Var, lu4VarI5);
                        qk5 qk5VarL5 = ra3Var.l();
                        qk1.h.getClass();
                        ra3Var.e0();
                        if (ra3Var.S) {
                            ra3Var.k(u64.M0);
                        } else {
                            ra3Var.n0();
                        }
                        t58.e(m7a.a0, ra3Var, sn4Var5);
                        t58.e(m7a.Z, ra3Var, qk5VarL5);
                        t58.d(ra3Var);
                        t58.e(m7a.Y, ra3Var, lu4VarD5);
                        t58.e(m7a.b0, ra3Var, Integer.valueOf(iHashCode5));
                        ra3Var.p(true);
                        f3 = f4;
                        o40Var3 = o40Var4;
                        o9Var2 = o9Var3;
                        zo1Var2 = zo1Var3;
                    } else {
                        ra3Var.U();
                        zo1Var2 = zo1Var;
                        f3 = f2;
                        o40Var3 = o40Var2;
                    }
                    m16VarT = ra3Var.t();
                    if (m16VarT != null) {
                        m16VarT.d = new n93() { // from class: ls3
                            @Override // defpackage.n93
                            public final Object k(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                e5a.b(zg5Var, str, lu4Var, o9Var2, zo1Var2, f3, o40Var3, (ra3) obj, hv9.j(i | 1), i2);
                                return mm7.a;
                            }
                        };
                    }
                }
                i3 |= 1572864;
                o40Var2 = o40Var;
                i10 = i3;
                if ((599187 & i3) != 599186) {
                    z = true;
                } else {
                    z = false;
                }
                if (ra3Var.R(i10 & 1, z)) {
                    if (i11 != 0) {
                        o9Var3 = ro3.Z;
                    } else {
                        o9Var3 = o9Var2;
                    }
                    if (i4 != 0) {
                        zo1Var3 = yo1.b;
                    } else {
                        zo1Var3 = zo1Var;
                    }
                    if (i6 != 0) {
                        f4 = 1.0f;
                    } else {
                        f4 = f2;
                    }
                    if (i8 != 0) {
                        o40Var4 = null;
                    } else {
                        o40Var4 = o40Var2;
                    }
                    lu4VarB = iu4.b;
                    lo8Var = wk1.a;
                    if (str != null) {
                        ra3Var.a0(1899222916);
                        if ((i10 & 112) == 32) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        objO2 = ra3Var.O();
                        if (z2) {
                            objO2 = new m5(str, 18);
                            ra3Var.k0(objO2);
                        } else {
                            objO2 = new m5(str, 18);
                            ra3Var.k0(objO2);
                        }
                        lu4VarB = pk6.b(lu4VarB, false, (z83) objO2);
                        ra3Var.p(false);
                    } else {
                        ra3Var.a0(1899381698);
                        ra3Var.p(false);
                    }
                    lu4 lu4VarI6 = df9.i(ln8.f(lu4Var.c(lu4VarB)), zg5Var, o9Var3, zo1Var3, f4, o40Var4, 2);
                    objO = ra3Var.O();
                    if (objO == lo8Var) {
                        objO = be.g;
                        ra3Var.k0(objO);
                    }
                    sn4 sn4Var6 = (sn4) objO;
                    int iHashCode6 = Long.hashCode(ra3Var.T);
                    lu4 lu4VarD6 = x29.d(ra3Var, lu4VarI6);
                    qk5 qk5VarL6 = ra3Var.l();
                    qk1.h.getClass();
                    ra3Var.e0();
                    if (ra3Var.S) {
                        ra3Var.k(u64.M0);
                    } else {
                        ra3Var.n0();
                    }
                    t58.e(m7a.a0, ra3Var, sn4Var6);
                    t58.e(m7a.Z, ra3Var, qk5VarL6);
                    t58.d(ra3Var);
                    t58.e(m7a.Y, ra3Var, lu4VarD6);
                    t58.e(m7a.b0, ra3Var, Integer.valueOf(iHashCode6));
                    ra3Var.p(true);
                    f3 = f4;
                    o40Var3 = o40Var4;
                    o9Var2 = o9Var3;
                    zo1Var2 = zo1Var3;
                } else {
                    ra3Var.U();
                    zo1Var2 = zo1Var;
                    f3 = f2;
                    o40Var3 = o40Var2;
                }
                m16VarT = ra3Var.t();
                if (m16VarT != null) {
                    m16VarT.d = new n93() { // from class: ls3
                        @Override // defpackage.n93
                        public final Object k(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            e5a.b(zg5Var, str, lu4Var, o9Var2, zo1Var2, f3, o40Var3, (ra3) obj, hv9.j(i | 1), i2);
                            return mm7.a;
                        }
                    };
                }
            }
            i3 |= 196608;
            f2 = f;
            i8 = i2 & 64;
            if (i8 != 0) {
                if ((1572864 & i) == 0) {
                    o40Var2 = o40Var;
                    if (ra3Var.f(o40Var2)) {
                        i9 = 1048576;
                    } else {
                        i9 = 524288;
                    }
                    i3 |= i9;
                }
                i10 = i3;
                if ((599187 & i3) != 599186) {
                    z = true;
                } else {
                    z = false;
                }
                if (ra3Var.R(i10 & 1, z)) {
                    if (i11 != 0) {
                        o9Var3 = ro3.Z;
                    } else {
                        o9Var3 = o9Var2;
                    }
                    if (i4 != 0) {
                        zo1Var3 = yo1.b;
                    } else {
                        zo1Var3 = zo1Var;
                    }
                    if (i6 != 0) {
                        f4 = 1.0f;
                    } else {
                        f4 = f2;
                    }
                    if (i8 != 0) {
                        o40Var4 = null;
                    } else {
                        o40Var4 = o40Var2;
                    }
                    lu4VarB = iu4.b;
                    lo8Var = wk1.a;
                    if (str != null) {
                        ra3Var.a0(1899222916);
                        if ((i10 & 112) == 32) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        objO2 = ra3Var.O();
                        if (z2) {
                            objO2 = new m5(str, 18);
                            ra3Var.k0(objO2);
                        } else {
                            objO2 = new m5(str, 18);
                            ra3Var.k0(objO2);
                        }
                        lu4VarB = pk6.b(lu4VarB, false, (z83) objO2);
                        ra3Var.p(false);
                    } else {
                        ra3Var.a0(1899381698);
                        ra3Var.p(false);
                    }
                    lu4 lu4VarI7 = df9.i(ln8.f(lu4Var.c(lu4VarB)), zg5Var, o9Var3, zo1Var3, f4, o40Var4, 2);
                    objO = ra3Var.O();
                    if (objO == lo8Var) {
                        objO = be.g;
                        ra3Var.k0(objO);
                    }
                    sn4 sn4Var7 = (sn4) objO;
                    int iHashCode7 = Long.hashCode(ra3Var.T);
                    lu4 lu4VarD7 = x29.d(ra3Var, lu4VarI7);
                    qk5 qk5VarL7 = ra3Var.l();
                    qk1.h.getClass();
                    ra3Var.e0();
                    if (ra3Var.S) {
                        ra3Var.k(u64.M0);
                    } else {
                        ra3Var.n0();
                    }
                    t58.e(m7a.a0, ra3Var, sn4Var7);
                    t58.e(m7a.Z, ra3Var, qk5VarL7);
                    t58.d(ra3Var);
                    t58.e(m7a.Y, ra3Var, lu4VarD7);
                    t58.e(m7a.b0, ra3Var, Integer.valueOf(iHashCode7));
                    ra3Var.p(true);
                    f3 = f4;
                    o40Var3 = o40Var4;
                    o9Var2 = o9Var3;
                    zo1Var2 = zo1Var3;
                } else {
                    ra3Var.U();
                    zo1Var2 = zo1Var;
                    f3 = f2;
                    o40Var3 = o40Var2;
                }
                m16VarT = ra3Var.t();
                if (m16VarT != null) {
                    m16VarT.d = new n93() { // from class: ls3
                        @Override // defpackage.n93
                        public final Object k(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            e5a.b(zg5Var, str, lu4Var, o9Var2, zo1Var2, f3, o40Var3, (ra3) obj, hv9.j(i | 1), i2);
                            return mm7.a;
                        }
                    };
                }
            }
            i3 |= 1572864;
            o40Var2 = o40Var;
            i10 = i3;
            if ((599187 & i3) != 599186) {
                z = true;
            } else {
                z = false;
            }
            if (ra3Var.R(i10 & 1, z)) {
                if (i11 != 0) {
                    o9Var3 = ro3.Z;
                } else {
                    o9Var3 = o9Var2;
                }
                if (i4 != 0) {
                    zo1Var3 = yo1.b;
                } else {
                    zo1Var3 = zo1Var;
                }
                if (i6 != 0) {
                    f4 = 1.0f;
                } else {
                    f4 = f2;
                }
                if (i8 != 0) {
                    o40Var4 = null;
                } else {
                    o40Var4 = o40Var2;
                }
                lu4VarB = iu4.b;
                lo8Var = wk1.a;
                if (str != null) {
                    ra3Var.a0(1899222916);
                    if ((i10 & 112) == 32) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objO2 = ra3Var.O();
                    if (z2) {
                        objO2 = new m5(str, 18);
                        ra3Var.k0(objO2);
                    } else {
                        objO2 = new m5(str, 18);
                        ra3Var.k0(objO2);
                    }
                    lu4VarB = pk6.b(lu4VarB, false, (z83) objO2);
                    ra3Var.p(false);
                } else {
                    ra3Var.a0(1899381698);
                    ra3Var.p(false);
                }
                lu4 lu4VarI8 = df9.i(ln8.f(lu4Var.c(lu4VarB)), zg5Var, o9Var3, zo1Var3, f4, o40Var4, 2);
                objO = ra3Var.O();
                if (objO == lo8Var) {
                    objO = be.g;
                    ra3Var.k0(objO);
                }
                sn4 sn4Var8 = (sn4) objO;
                int iHashCode8 = Long.hashCode(ra3Var.T);
                lu4 lu4VarD8 = x29.d(ra3Var, lu4VarI8);
                qk5 qk5VarL8 = ra3Var.l();
                qk1.h.getClass();
                ra3Var.e0();
                if (ra3Var.S) {
                    ra3Var.k(u64.M0);
                } else {
                    ra3Var.n0();
                }
                t58.e(m7a.a0, ra3Var, sn4Var8);
                t58.e(m7a.Z, ra3Var, qk5VarL8);
                t58.d(ra3Var);
                t58.e(m7a.Y, ra3Var, lu4VarD8);
                t58.e(m7a.b0, ra3Var, Integer.valueOf(iHashCode8));
                ra3Var.p(true);
                f3 = f4;
                o40Var3 = o40Var4;
                o9Var2 = o9Var3;
                zo1Var2 = zo1Var3;
            } else {
                ra3Var.U();
                zo1Var2 = zo1Var;
                f3 = f2;
                o40Var3 = o40Var2;
            }
            m16VarT = ra3Var.t();
            if (m16VarT != null) {
                m16VarT.d = new n93() { // from class: ls3
                    @Override // defpackage.n93
                    public final Object k(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        e5a.b(zg5Var, str, lu4Var, o9Var2, zo1Var2, f3, o40Var3, (ra3) obj, hv9.j(i | 1), i2);
                        return mm7.a;
                    }
                };
            }
        }
        i3 |= 3072;
        o9Var2 = o9Var;
        i4 = i2 & 16;
        if (i4 != 0) {
            if ((i & 24576) == 0) {
                if (ra3Var.f(zo1Var)) {
                    i5 = 16384;
                } else {
                    i5 = 8192;
                }
                i3 |= i5;
            }
            i6 = i2 & 32;
            if (i6 != 0) {
                if ((196608 & i) == 0) {
                    f2 = f;
                    if (ra3Var.c(f2)) {
                        i7 = 131072;
                    } else {
                        i7 = ShadeBlockUserService.DISABLE_EXPAND;
                    }
                    i3 |= i7;
                }
                i8 = i2 & 64;
                if (i8 != 0) {
                    if ((1572864 & i) == 0) {
                        o40Var2 = o40Var;
                        if (ra3Var.f(o40Var2)) {
                            i9 = 1048576;
                        } else {
                            i9 = 524288;
                        }
                        i3 |= i9;
                    }
                    i10 = i3;
                    if ((599187 & i3) != 599186) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (ra3Var.R(i10 & 1, z)) {
                        if (i11 != 0) {
                            o9Var3 = ro3.Z;
                        } else {
                            o9Var3 = o9Var2;
                        }
                        if (i4 != 0) {
                            zo1Var3 = yo1.b;
                        } else {
                            zo1Var3 = zo1Var;
                        }
                        if (i6 != 0) {
                            f4 = 1.0f;
                        } else {
                            f4 = f2;
                        }
                        if (i8 != 0) {
                            o40Var4 = null;
                        } else {
                            o40Var4 = o40Var2;
                        }
                        lu4VarB = iu4.b;
                        lo8Var = wk1.a;
                        if (str != null) {
                            ra3Var.a0(1899222916);
                            if ((i10 & 112) == 32) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            objO2 = ra3Var.O();
                            if (z2) {
                                objO2 = new m5(str, 18);
                                ra3Var.k0(objO2);
                            } else {
                                objO2 = new m5(str, 18);
                                ra3Var.k0(objO2);
                            }
                            lu4VarB = pk6.b(lu4VarB, false, (z83) objO2);
                            ra3Var.p(false);
                        } else {
                            ra3Var.a0(1899381698);
                            ra3Var.p(false);
                        }
                        lu4 lu4VarI9 = df9.i(ln8.f(lu4Var.c(lu4VarB)), zg5Var, o9Var3, zo1Var3, f4, o40Var4, 2);
                        objO = ra3Var.O();
                        if (objO == lo8Var) {
                            objO = be.g;
                            ra3Var.k0(objO);
                        }
                        sn4 sn4Var9 = (sn4) objO;
                        int iHashCode9 = Long.hashCode(ra3Var.T);
                        lu4 lu4VarD9 = x29.d(ra3Var, lu4VarI9);
                        qk5 qk5VarL9 = ra3Var.l();
                        qk1.h.getClass();
                        ra3Var.e0();
                        if (ra3Var.S) {
                            ra3Var.k(u64.M0);
                        } else {
                            ra3Var.n0();
                        }
                        t58.e(m7a.a0, ra3Var, sn4Var9);
                        t58.e(m7a.Z, ra3Var, qk5VarL9);
                        t58.d(ra3Var);
                        t58.e(m7a.Y, ra3Var, lu4VarD9);
                        t58.e(m7a.b0, ra3Var, Integer.valueOf(iHashCode9));
                        ra3Var.p(true);
                        f3 = f4;
                        o40Var3 = o40Var4;
                        o9Var2 = o9Var3;
                        zo1Var2 = zo1Var3;
                    } else {
                        ra3Var.U();
                        zo1Var2 = zo1Var;
                        f3 = f2;
                        o40Var3 = o40Var2;
                    }
                    m16VarT = ra3Var.t();
                    if (m16VarT != null) {
                        m16VarT.d = new n93() { // from class: ls3
                            @Override // defpackage.n93
                            public final Object k(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                e5a.b(zg5Var, str, lu4Var, o9Var2, zo1Var2, f3, o40Var3, (ra3) obj, hv9.j(i | 1), i2);
                                return mm7.a;
                            }
                        };
                    }
                }
                i3 |= 1572864;
                o40Var2 = o40Var;
                i10 = i3;
                if ((599187 & i3) != 599186) {
                    z = true;
                } else {
                    z = false;
                }
                if (ra3Var.R(i10 & 1, z)) {
                    if (i11 != 0) {
                        o9Var3 = ro3.Z;
                    } else {
                        o9Var3 = o9Var2;
                    }
                    if (i4 != 0) {
                        zo1Var3 = yo1.b;
                    } else {
                        zo1Var3 = zo1Var;
                    }
                    if (i6 != 0) {
                        f4 = 1.0f;
                    } else {
                        f4 = f2;
                    }
                    if (i8 != 0) {
                        o40Var4 = null;
                    } else {
                        o40Var4 = o40Var2;
                    }
                    lu4VarB = iu4.b;
                    lo8Var = wk1.a;
                    if (str != null) {
                        ra3Var.a0(1899222916);
                        if ((i10 & 112) == 32) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        objO2 = ra3Var.O();
                        if (z2) {
                            objO2 = new m5(str, 18);
                            ra3Var.k0(objO2);
                        } else {
                            objO2 = new m5(str, 18);
                            ra3Var.k0(objO2);
                        }
                        lu4VarB = pk6.b(lu4VarB, false, (z83) objO2);
                        ra3Var.p(false);
                    } else {
                        ra3Var.a0(1899381698);
                        ra3Var.p(false);
                    }
                    lu4 lu4VarI10 = df9.i(ln8.f(lu4Var.c(lu4VarB)), zg5Var, o9Var3, zo1Var3, f4, o40Var4, 2);
                    objO = ra3Var.O();
                    if (objO == lo8Var) {
                        objO = be.g;
                        ra3Var.k0(objO);
                    }
                    sn4 sn4Var10 = (sn4) objO;
                    int iHashCode10 = Long.hashCode(ra3Var.T);
                    lu4 lu4VarD10 = x29.d(ra3Var, lu4VarI10);
                    qk5 qk5VarL10 = ra3Var.l();
                    qk1.h.getClass();
                    ra3Var.e0();
                    if (ra3Var.S) {
                        ra3Var.k(u64.M0);
                    } else {
                        ra3Var.n0();
                    }
                    t58.e(m7a.a0, ra3Var, sn4Var10);
                    t58.e(m7a.Z, ra3Var, qk5VarL10);
                    t58.d(ra3Var);
                    t58.e(m7a.Y, ra3Var, lu4VarD10);
                    t58.e(m7a.b0, ra3Var, Integer.valueOf(iHashCode10));
                    ra3Var.p(true);
                    f3 = f4;
                    o40Var3 = o40Var4;
                    o9Var2 = o9Var3;
                    zo1Var2 = zo1Var3;
                } else {
                    ra3Var.U();
                    zo1Var2 = zo1Var;
                    f3 = f2;
                    o40Var3 = o40Var2;
                }
                m16VarT = ra3Var.t();
                if (m16VarT != null) {
                    m16VarT.d = new n93() { // from class: ls3
                        @Override // defpackage.n93
                        public final Object k(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            e5a.b(zg5Var, str, lu4Var, o9Var2, zo1Var2, f3, o40Var3, (ra3) obj, hv9.j(i | 1), i2);
                            return mm7.a;
                        }
                    };
                }
            }
            i3 |= 196608;
            f2 = f;
            i8 = i2 & 64;
            if (i8 != 0) {
                if ((1572864 & i) == 0) {
                    o40Var2 = o40Var;
                    if (ra3Var.f(o40Var2)) {
                        i9 = 1048576;
                    } else {
                        i9 = 524288;
                    }
                    i3 |= i9;
                }
                i10 = i3;
                if ((599187 & i3) != 599186) {
                    z = true;
                } else {
                    z = false;
                }
                if (ra3Var.R(i10 & 1, z)) {
                    if (i11 != 0) {
                        o9Var3 = ro3.Z;
                    } else {
                        o9Var3 = o9Var2;
                    }
                    if (i4 != 0) {
                        zo1Var3 = yo1.b;
                    } else {
                        zo1Var3 = zo1Var;
                    }
                    if (i6 != 0) {
                        f4 = 1.0f;
                    } else {
                        f4 = f2;
                    }
                    if (i8 != 0) {
                        o40Var4 = null;
                    } else {
                        o40Var4 = o40Var2;
                    }
                    lu4VarB = iu4.b;
                    lo8Var = wk1.a;
                    if (str != null) {
                        ra3Var.a0(1899222916);
                        if ((i10 & 112) == 32) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        objO2 = ra3Var.O();
                        if (z2) {
                            objO2 = new m5(str, 18);
                            ra3Var.k0(objO2);
                        } else {
                            objO2 = new m5(str, 18);
                            ra3Var.k0(objO2);
                        }
                        lu4VarB = pk6.b(lu4VarB, false, (z83) objO2);
                        ra3Var.p(false);
                    } else {
                        ra3Var.a0(1899381698);
                        ra3Var.p(false);
                    }
                    lu4 lu4VarI11 = df9.i(ln8.f(lu4Var.c(lu4VarB)), zg5Var, o9Var3, zo1Var3, f4, o40Var4, 2);
                    objO = ra3Var.O();
                    if (objO == lo8Var) {
                        objO = be.g;
                        ra3Var.k0(objO);
                    }
                    sn4 sn4Var11 = (sn4) objO;
                    int iHashCode11 = Long.hashCode(ra3Var.T);
                    lu4 lu4VarD11 = x29.d(ra3Var, lu4VarI11);
                    qk5 qk5VarL11 = ra3Var.l();
                    qk1.h.getClass();
                    ra3Var.e0();
                    if (ra3Var.S) {
                        ra3Var.k(u64.M0);
                    } else {
                        ra3Var.n0();
                    }
                    t58.e(m7a.a0, ra3Var, sn4Var11);
                    t58.e(m7a.Z, ra3Var, qk5VarL11);
                    t58.d(ra3Var);
                    t58.e(m7a.Y, ra3Var, lu4VarD11);
                    t58.e(m7a.b0, ra3Var, Integer.valueOf(iHashCode11));
                    ra3Var.p(true);
                    f3 = f4;
                    o40Var3 = o40Var4;
                    o9Var2 = o9Var3;
                    zo1Var2 = zo1Var3;
                } else {
                    ra3Var.U();
                    zo1Var2 = zo1Var;
                    f3 = f2;
                    o40Var3 = o40Var2;
                }
                m16VarT = ra3Var.t();
                if (m16VarT != null) {
                    m16VarT.d = new n93() { // from class: ls3
                        @Override // defpackage.n93
                        public final Object k(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            e5a.b(zg5Var, str, lu4Var, o9Var2, zo1Var2, f3, o40Var3, (ra3) obj, hv9.j(i | 1), i2);
                            return mm7.a;
                        }
                    };
                }
            }
            i3 |= 1572864;
            o40Var2 = o40Var;
            i10 = i3;
            if ((599187 & i3) != 599186) {
                z = true;
            } else {
                z = false;
            }
            if (ra3Var.R(i10 & 1, z)) {
                if (i11 != 0) {
                    o9Var3 = ro3.Z;
                } else {
                    o9Var3 = o9Var2;
                }
                if (i4 != 0) {
                    zo1Var3 = yo1.b;
                } else {
                    zo1Var3 = zo1Var;
                }
                if (i6 != 0) {
                    f4 = 1.0f;
                } else {
                    f4 = f2;
                }
                if (i8 != 0) {
                    o40Var4 = null;
                } else {
                    o40Var4 = o40Var2;
                }
                lu4VarB = iu4.b;
                lo8Var = wk1.a;
                if (str != null) {
                    ra3Var.a0(1899222916);
                    if ((i10 & 112) == 32) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objO2 = ra3Var.O();
                    if (z2) {
                        objO2 = new m5(str, 18);
                        ra3Var.k0(objO2);
                    } else {
                        objO2 = new m5(str, 18);
                        ra3Var.k0(objO2);
                    }
                    lu4VarB = pk6.b(lu4VarB, false, (z83) objO2);
                    ra3Var.p(false);
                } else {
                    ra3Var.a0(1899381698);
                    ra3Var.p(false);
                }
                lu4 lu4VarI12 = df9.i(ln8.f(lu4Var.c(lu4VarB)), zg5Var, o9Var3, zo1Var3, f4, o40Var4, 2);
                objO = ra3Var.O();
                if (objO == lo8Var) {
                    objO = be.g;
                    ra3Var.k0(objO);
                }
                sn4 sn4Var12 = (sn4) objO;
                int iHashCode12 = Long.hashCode(ra3Var.T);
                lu4 lu4VarD12 = x29.d(ra3Var, lu4VarI12);
                qk5 qk5VarL12 = ra3Var.l();
                qk1.h.getClass();
                ra3Var.e0();
                if (ra3Var.S) {
                    ra3Var.k(u64.M0);
                } else {
                    ra3Var.n0();
                }
                t58.e(m7a.a0, ra3Var, sn4Var12);
                t58.e(m7a.Z, ra3Var, qk5VarL12);
                t58.d(ra3Var);
                t58.e(m7a.Y, ra3Var, lu4VarD12);
                t58.e(m7a.b0, ra3Var, Integer.valueOf(iHashCode12));
                ra3Var.p(true);
                f3 = f4;
                o40Var3 = o40Var4;
                o9Var2 = o9Var3;
                zo1Var2 = zo1Var3;
            } else {
                ra3Var.U();
                zo1Var2 = zo1Var;
                f3 = f2;
                o40Var3 = o40Var2;
            }
            m16VarT = ra3Var.t();
            if (m16VarT != null) {
                m16VarT.d = new n93() { // from class: ls3
                    @Override // defpackage.n93
                    public final Object k(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        e5a.b(zg5Var, str, lu4Var, o9Var2, zo1Var2, f3, o40Var3, (ra3) obj, hv9.j(i | 1), i2);
                        return mm7.a;
                    }
                };
            }
        }
        i3 |= 24576;
        i6 = i2 & 32;
        if (i6 != 0) {
            if ((196608 & i) == 0) {
                f2 = f;
                if (ra3Var.c(f2)) {
                    i7 = 131072;
                } else {
                    i7 = ShadeBlockUserService.DISABLE_EXPAND;
                }
                i3 |= i7;
            }
            i8 = i2 & 64;
            if (i8 != 0) {
                if ((1572864 & i) == 0) {
                    o40Var2 = o40Var;
                    if (ra3Var.f(o40Var2)) {
                        i9 = 1048576;
                    } else {
                        i9 = 524288;
                    }
                    i3 |= i9;
                }
                i10 = i3;
                if ((599187 & i3) != 599186) {
                    z = true;
                } else {
                    z = false;
                }
                if (ra3Var.R(i10 & 1, z)) {
                    if (i11 != 0) {
                        o9Var3 = ro3.Z;
                    } else {
                        o9Var3 = o9Var2;
                    }
                    if (i4 != 0) {
                        zo1Var3 = yo1.b;
                    } else {
                        zo1Var3 = zo1Var;
                    }
                    if (i6 != 0) {
                        f4 = 1.0f;
                    } else {
                        f4 = f2;
                    }
                    if (i8 != 0) {
                        o40Var4 = null;
                    } else {
                        o40Var4 = o40Var2;
                    }
                    lu4VarB = iu4.b;
                    lo8Var = wk1.a;
                    if (str != null) {
                        ra3Var.a0(1899222916);
                        if ((i10 & 112) == 32) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        objO2 = ra3Var.O();
                        if (z2) {
                            objO2 = new m5(str, 18);
                            ra3Var.k0(objO2);
                        } else {
                            objO2 = new m5(str, 18);
                            ra3Var.k0(objO2);
                        }
                        lu4VarB = pk6.b(lu4VarB, false, (z83) objO2);
                        ra3Var.p(false);
                    } else {
                        ra3Var.a0(1899381698);
                        ra3Var.p(false);
                    }
                    lu4 lu4VarI13 = df9.i(ln8.f(lu4Var.c(lu4VarB)), zg5Var, o9Var3, zo1Var3, f4, o40Var4, 2);
                    objO = ra3Var.O();
                    if (objO == lo8Var) {
                        objO = be.g;
                        ra3Var.k0(objO);
                    }
                    sn4 sn4Var13 = (sn4) objO;
                    int iHashCode13 = Long.hashCode(ra3Var.T);
                    lu4 lu4VarD13 = x29.d(ra3Var, lu4VarI13);
                    qk5 qk5VarL13 = ra3Var.l();
                    qk1.h.getClass();
                    ra3Var.e0();
                    if (ra3Var.S) {
                        ra3Var.k(u64.M0);
                    } else {
                        ra3Var.n0();
                    }
                    t58.e(m7a.a0, ra3Var, sn4Var13);
                    t58.e(m7a.Z, ra3Var, qk5VarL13);
                    t58.d(ra3Var);
                    t58.e(m7a.Y, ra3Var, lu4VarD13);
                    t58.e(m7a.b0, ra3Var, Integer.valueOf(iHashCode13));
                    ra3Var.p(true);
                    f3 = f4;
                    o40Var3 = o40Var4;
                    o9Var2 = o9Var3;
                    zo1Var2 = zo1Var3;
                } else {
                    ra3Var.U();
                    zo1Var2 = zo1Var;
                    f3 = f2;
                    o40Var3 = o40Var2;
                }
                m16VarT = ra3Var.t();
                if (m16VarT != null) {
                    m16VarT.d = new n93() { // from class: ls3
                        @Override // defpackage.n93
                        public final Object k(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            e5a.b(zg5Var, str, lu4Var, o9Var2, zo1Var2, f3, o40Var3, (ra3) obj, hv9.j(i | 1), i2);
                            return mm7.a;
                        }
                    };
                }
            }
            i3 |= 1572864;
            o40Var2 = o40Var;
            i10 = i3;
            if ((599187 & i3) != 599186) {
                z = true;
            } else {
                z = false;
            }
            if (ra3Var.R(i10 & 1, z)) {
                if (i11 != 0) {
                    o9Var3 = ro3.Z;
                } else {
                    o9Var3 = o9Var2;
                }
                if (i4 != 0) {
                    zo1Var3 = yo1.b;
                } else {
                    zo1Var3 = zo1Var;
                }
                if (i6 != 0) {
                    f4 = 1.0f;
                } else {
                    f4 = f2;
                }
                if (i8 != 0) {
                    o40Var4 = null;
                } else {
                    o40Var4 = o40Var2;
                }
                lu4VarB = iu4.b;
                lo8Var = wk1.a;
                if (str != null) {
                    ra3Var.a0(1899222916);
                    if ((i10 & 112) == 32) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objO2 = ra3Var.O();
                    if (z2) {
                        objO2 = new m5(str, 18);
                        ra3Var.k0(objO2);
                    } else {
                        objO2 = new m5(str, 18);
                        ra3Var.k0(objO2);
                    }
                    lu4VarB = pk6.b(lu4VarB, false, (z83) objO2);
                    ra3Var.p(false);
                } else {
                    ra3Var.a0(1899381698);
                    ra3Var.p(false);
                }
                lu4 lu4VarI14 = df9.i(ln8.f(lu4Var.c(lu4VarB)), zg5Var, o9Var3, zo1Var3, f4, o40Var4, 2);
                objO = ra3Var.O();
                if (objO == lo8Var) {
                    objO = be.g;
                    ra3Var.k0(objO);
                }
                sn4 sn4Var14 = (sn4) objO;
                int iHashCode14 = Long.hashCode(ra3Var.T);
                lu4 lu4VarD14 = x29.d(ra3Var, lu4VarI14);
                qk5 qk5VarL14 = ra3Var.l();
                qk1.h.getClass();
                ra3Var.e0();
                if (ra3Var.S) {
                    ra3Var.k(u64.M0);
                } else {
                    ra3Var.n0();
                }
                t58.e(m7a.a0, ra3Var, sn4Var14);
                t58.e(m7a.Z, ra3Var, qk5VarL14);
                t58.d(ra3Var);
                t58.e(m7a.Y, ra3Var, lu4VarD14);
                t58.e(m7a.b0, ra3Var, Integer.valueOf(iHashCode14));
                ra3Var.p(true);
                f3 = f4;
                o40Var3 = o40Var4;
                o9Var2 = o9Var3;
                zo1Var2 = zo1Var3;
            } else {
                ra3Var.U();
                zo1Var2 = zo1Var;
                f3 = f2;
                o40Var3 = o40Var2;
            }
            m16VarT = ra3Var.t();
            if (m16VarT != null) {
                m16VarT.d = new n93() { // from class: ls3
                    @Override // defpackage.n93
                    public final Object k(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        e5a.b(zg5Var, str, lu4Var, o9Var2, zo1Var2, f3, o40Var3, (ra3) obj, hv9.j(i | 1), i2);
                        return mm7.a;
                    }
                };
            }
        }
        i3 |= 196608;
        f2 = f;
        i8 = i2 & 64;
        if (i8 != 0) {
            if ((1572864 & i) == 0) {
                o40Var2 = o40Var;
                if (ra3Var.f(o40Var2)) {
                    i9 = 1048576;
                } else {
                    i9 = 524288;
                }
                i3 |= i9;
            }
            i10 = i3;
            if ((599187 & i3) != 599186) {
                z = true;
            } else {
                z = false;
            }
            if (ra3Var.R(i10 & 1, z)) {
                if (i11 != 0) {
                    o9Var3 = ro3.Z;
                } else {
                    o9Var3 = o9Var2;
                }
                if (i4 != 0) {
                    zo1Var3 = yo1.b;
                } else {
                    zo1Var3 = zo1Var;
                }
                if (i6 != 0) {
                    f4 = 1.0f;
                } else {
                    f4 = f2;
                }
                if (i8 != 0) {
                    o40Var4 = null;
                } else {
                    o40Var4 = o40Var2;
                }
                lu4VarB = iu4.b;
                lo8Var = wk1.a;
                if (str != null) {
                    ra3Var.a0(1899222916);
                    if ((i10 & 112) == 32) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objO2 = ra3Var.O();
                    if (z2) {
                        objO2 = new m5(str, 18);
                        ra3Var.k0(objO2);
                    } else {
                        objO2 = new m5(str, 18);
                        ra3Var.k0(objO2);
                    }
                    lu4VarB = pk6.b(lu4VarB, false, (z83) objO2);
                    ra3Var.p(false);
                } else {
                    ra3Var.a0(1899381698);
                    ra3Var.p(false);
                }
                lu4 lu4VarI15 = df9.i(ln8.f(lu4Var.c(lu4VarB)), zg5Var, o9Var3, zo1Var3, f4, o40Var4, 2);
                objO = ra3Var.O();
                if (objO == lo8Var) {
                    objO = be.g;
                    ra3Var.k0(objO);
                }
                sn4 sn4Var15 = (sn4) objO;
                int iHashCode15 = Long.hashCode(ra3Var.T);
                lu4 lu4VarD15 = x29.d(ra3Var, lu4VarI15);
                qk5 qk5VarL15 = ra3Var.l();
                qk1.h.getClass();
                ra3Var.e0();
                if (ra3Var.S) {
                    ra3Var.k(u64.M0);
                } else {
                    ra3Var.n0();
                }
                t58.e(m7a.a0, ra3Var, sn4Var15);
                t58.e(m7a.Z, ra3Var, qk5VarL15);
                t58.d(ra3Var);
                t58.e(m7a.Y, ra3Var, lu4VarD15);
                t58.e(m7a.b0, ra3Var, Integer.valueOf(iHashCode15));
                ra3Var.p(true);
                f3 = f4;
                o40Var3 = o40Var4;
                o9Var2 = o9Var3;
                zo1Var2 = zo1Var3;
            } else {
                ra3Var.U();
                zo1Var2 = zo1Var;
                f3 = f2;
                o40Var3 = o40Var2;
            }
            m16VarT = ra3Var.t();
            if (m16VarT != null) {
                m16VarT.d = new n93() { // from class: ls3
                    @Override // defpackage.n93
                    public final Object k(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        e5a.b(zg5Var, str, lu4Var, o9Var2, zo1Var2, f3, o40Var3, (ra3) obj, hv9.j(i | 1), i2);
                        return mm7.a;
                    }
                };
            }
        }
        i3 |= 1572864;
        o40Var2 = o40Var;
        i10 = i3;
        if ((599187 & i3) != 599186) {
            z = true;
        } else {
            z = false;
        }
        if (ra3Var.R(i10 & 1, z)) {
            if (i11 != 0) {
                o9Var3 = ro3.Z;
            } else {
                o9Var3 = o9Var2;
            }
            if (i4 != 0) {
                zo1Var3 = yo1.b;
            } else {
                zo1Var3 = zo1Var;
            }
            if (i6 != 0) {
                f4 = 1.0f;
            } else {
                f4 = f2;
            }
            if (i8 != 0) {
                o40Var4 = null;
            } else {
                o40Var4 = o40Var2;
            }
            lu4VarB = iu4.b;
            lo8Var = wk1.a;
            if (str != null) {
                ra3Var.a0(1899222916);
                if ((i10 & 112) == 32) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objO2 = ra3Var.O();
                if (z2) {
                    objO2 = new m5(str, 18);
                    ra3Var.k0(objO2);
                } else {
                    objO2 = new m5(str, 18);
                    ra3Var.k0(objO2);
                }
                lu4VarB = pk6.b(lu4VarB, false, (z83) objO2);
                ra3Var.p(false);
            } else {
                ra3Var.a0(1899381698);
                ra3Var.p(false);
            }
            lu4 lu4VarI16 = df9.i(ln8.f(lu4Var.c(lu4VarB)), zg5Var, o9Var3, zo1Var3, f4, o40Var4, 2);
            objO = ra3Var.O();
            if (objO == lo8Var) {
                objO = be.g;
                ra3Var.k0(objO);
            }
            sn4 sn4Var16 = (sn4) objO;
            int iHashCode16 = Long.hashCode(ra3Var.T);
            lu4 lu4VarD16 = x29.d(ra3Var, lu4VarI16);
            qk5 qk5VarL16 = ra3Var.l();
            qk1.h.getClass();
            ra3Var.e0();
            if (ra3Var.S) {
                ra3Var.k(u64.M0);
            } else {
                ra3Var.n0();
            }
            t58.e(m7a.a0, ra3Var, sn4Var16);
            t58.e(m7a.Z, ra3Var, qk5VarL16);
            t58.d(ra3Var);
            t58.e(m7a.Y, ra3Var, lu4VarD16);
            t58.e(m7a.b0, ra3Var, Integer.valueOf(iHashCode16));
            ra3Var.p(true);
            f3 = f4;
            o40Var3 = o40Var4;
            o9Var2 = o9Var3;
            zo1Var2 = zo1Var3;
        } else {
            ra3Var.U();
            zo1Var2 = zo1Var;
            f3 = f2;
            o40Var3 = o40Var2;
        }
        m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new n93() { // from class: ls3
                @Override // defpackage.n93
                public final Object k(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    e5a.b(zg5Var, str, lu4Var, o9Var2, zo1Var2, f3, o40Var3, (ra3) obj, hv9.j(i | 1), i2);
                    return mm7.a;
                }
            };
        }
    }

    public static final void c(ye yeVar, String str, lu4 lu4Var, zo1 zo1Var, o40 o40Var, ra3 ra3Var, int i, int i2) {
        b30 b30Var = ro3.Z;
        if ((i2 & 16) != 0) {
            zo1Var = yo1.b;
        }
        zo1 zo1Var2 = zo1Var;
        if ((i2 & 64) != 0) {
            o40Var = null;
        }
        o40 o40Var2 = o40Var;
        boolean zF = ra3Var.f(yeVar);
        Object objO = ra3Var.O();
        if (zF || objO == wk1.a) {
            objO = b6a.a(yeVar, 1);
            ra3Var.k0(objO);
        }
        b((m40) objO, str, lu4Var, b30Var, zo1Var2, 1.0f, o40Var2, ra3Var, (i & 112) | 8 | (i & 896) | (i & 7168) | (57344 & i) | (458752 & i) | (3670016 & i), 0);
    }
}
