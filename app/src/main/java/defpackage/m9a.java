package defpackage;

import com.pryshedko.mtisland.utils.shizuku.ShadeBlockUserService;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class m9a {
    /* JADX WARN: Code duplicated, block: B:243:0x03cb  */
    /* JADX WARN: Code duplicated, block: B:260:0x0411  */
    public static final void a(final CharSequence charSequence, final n93 n93Var, final ab7 ab7Var, final o93 o93Var, final n93 n93Var2, final n93 n93Var3, final boolean z, final boolean z2, final nx4 nx4Var, final wf5 wf5Var, ma7 ma7Var, n93 n93Var4, ra3 ra3Var, final int i, final int i2) {
        CharSequence charSequence2;
        int i3;
        int i4;
        ra3 ra3Var2;
        ma7 ma7Var2;
        final n93 n93Var5;
        kw3 kw3Var;
        p00 p00Var;
        ra3 ra3Var3;
        fi7 fi7Var;
        di7 di7VarL;
        boolean z3;
        di7 di7VarL2;
        Object objU;
        float f;
        boolean z4;
        ra3 ra3Var4;
        di7 di7Var;
        di7 di7Var2;
        boolean z5;
        di7 di7Var3;
        hd7 hd7Var;
        ij1 ij1Var;
        long j;
        ij1 ij1Var2;
        long j2;
        boolean z6;
        ij1 ij1Var3;
        Object objU2;
        float f2;
        float f3;
        Object objU3;
        float f4;
        float f5;
        z09 z09Var = z09.b0;
        ra3Var.c0(-1478429597);
        if ((i & 6) == 0) {
            charSequence2 = charSequence;
            i3 = (ra3Var.h(charSequence2) ? 4 : 2) | i;
        } else {
            charSequence2 = charSequence;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= ra3Var.h(n93Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= ra3Var.f(ab7Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= ra3Var.h(o93Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= ra3Var.h(n93Var2) ? 16384 : 8192;
        }
        int i5 = i & 196608;
        int i6 = ShadeBlockUserService.DISABLE_EXPAND;
        if (i5 == 0) {
            i3 |= ra3Var.h(null) ? 131072 : 65536;
        }
        if ((i & 1572864) == 0) {
            i3 |= ra3Var.h(null) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i3 |= ra3Var.h(n93Var3) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i3 |= ra3Var.h(null) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i3 |= ra3Var.h(null) ? 536870912 : 268435456;
        }
        int i7 = i3;
        if ((i2 & 6) == 0) {
            i4 = (ra3Var.g(z) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= ra3Var.g(z2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= ra3Var.g(false) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= ra3Var.f(nx4Var) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i4 |= ra3Var.f(wf5Var) ? 16384 : 8192;
        }
        if ((i2 & 196608) == 0) {
            if (ra3Var.f(ma7Var)) {
                i6 = 131072;
            }
            i4 |= i6;
        }
        if ((i2 & 1572864) == 0) {
            i4 |= ra3Var.h(n93Var4) ? 1048576 : 524288;
        }
        int i8 = i4;
        if (ra3Var.R(i7 & 1, ((i7 & 306783379) == 306783378 && (i8 & 599187) == 599186) ? false : true)) {
            boolean zBooleanValue = ((Boolean) j0a.a(nx4Var, ra3Var, (i8 >> 9) & 14).getValue()).booleanValue();
            kw3 kw3Var2 = kw3.W;
            kw3 kw3Var3 = kw3.V;
            kw3 kw3Var4 = kw3.U;
            if (zBooleanValue) {
                kw3Var = kw3Var4;
            } else {
                kw3Var = charSequence2.length() == 0 ? kw3Var3 : kw3Var2;
            }
            ck7 ck7Var = ((hn4) ra3Var.j(jn4.a)).b;
            hd7 hd7Var2 = ck7Var.j;
            hd7 hd7Var3 = ck7Var.l;
            long jB = hd7Var2.b();
            long j3 = ef1.j;
            boolean z7 = (ef1.d(jB, j3) && !ef1.d(hd7Var3.b(), j3)) || (!ef1.d(hd7Var2.b(), j3) && ef1.d(hd7Var3.b(), j3));
            fi7 fi7VarN = lu9.n(kw3Var, "TextFieldInputState", ra3Var, 48, 0);
            p00 p00Var2 = fi7VarN.a;
            boolean z8 = o93Var != null;
            oj7 oj7Var = hv9.a;
            float f6 = 1.0f;
            lo8 lo8Var = wk1.a;
            if (o93Var != null) {
                p00Var = p00Var2;
                ra3Var.a0(994993276);
                d03 d03VarD = ox8.d(1, ra3Var);
                if (fi7VarN.h()) {
                    z8 = z8;
                    z7 = z7;
                    hd7Var2 = hd7Var2;
                    ra3Var.a0(1666827533);
                    ra3Var.p(false);
                    objU3 = p00Var.u();
                } else {
                    ra3Var.a0(1666573488);
                    boolean zF = ra3Var.f(fi7VarN);
                    objU3 = ra3Var.O();
                    if (zF || objU3 == lo8Var) {
                        dw6 dw6VarD = x4a.d();
                        z83 z83VarE = dw6VarD != null ? dw6VarD.e() : null;
                        dw6 dw6VarE = x4a.e(dw6VarD);
                        try {
                            Object objU4 = p00Var.u();
                            x4a.g(dw6VarD, dw6VarE, z83VarE);
                            ra3Var.k0(objU4);
                            objU3 = objU4;
                        } catch (Throwable th) {
                            x4a.g(dw6VarD, dw6VarE, z83VarE);
                            throw th;
                        }
                    } else {
                        z8 = z8;
                    }
                    ra3Var.p(false);
                }
                ra3Var.a0(1071902915);
                int iOrdinal = ((kw3) objU3).ordinal();
                if (iOrdinal == 0) {
                    f4 = 1.0f;
                } else {
                    if (iOrdinal != 1) {
                        if (iOrdinal != 2) {
                            ev2.m();
                            return;
                        }
                    } else if (z8) {
                        f4 = 0.0f;
                    }
                    f4 = 1.0f;
                }
                ra3Var.p(false);
                Float fValueOf = Float.valueOf(f4);
                boolean zF2 = ra3Var.f(fi7VarN);
                Object objO = ra3Var.O();
                if (zF2 || objO == lo8Var) {
                    objO = a5a.e(new ma1(fi7VarN, 16));
                    ra3Var.k0(objO);
                }
                kw3 kw3Var5 = (kw3) ((qz6) objO).getValue();
                ra3Var.a0(1071902915);
                int iOrdinal2 = kw3Var5.ordinal();
                if (iOrdinal2 == 0) {
                    f5 = 1.0f;
                } else {
                    if (iOrdinal2 != 1) {
                        if (iOrdinal2 != 2) {
                            ev2.m();
                            return;
                        }
                    } else if (z8) {
                        f5 = 0.0f;
                    }
                    f5 = 1.0f;
                }
                ra3Var.p(false);
                Float fValueOf2 = Float.valueOf(f5);
                boolean zF3 = ra3Var.f(fi7VarN);
                Object objO2 = ra3Var.O();
                if (zF3 || objO2 == lo8Var) {
                    objO2 = a5a.e(new ma1(fi7VarN, 17));
                    ra3Var.k0(objO2);
                }
                ra3Var.a0(1806589607);
                ra3Var.p(false);
                fi7Var = fi7VarN;
                di7VarL = lu9.l(fi7Var, fValueOf, fValueOf2, d03VarD, oj7Var, ra3Var, 196608);
                ra3Var3 = ra3Var;
                ra3Var3.p(false);
            } else {
                p00Var = p00Var2;
                z8 = z8;
                z7 = z7;
                hd7Var2 = hd7Var2;
                ra3Var3 = ra3Var;
                fi7Var = fi7VarN;
                ra3Var3.a0(995064483);
                ra3Var3.p(false);
                di7VarL = null;
            }
            if (n93Var2 != null) {
                ra3Var3.a0(995155127);
                d03 d03VarD2 = ox8.d(4, ra3Var3);
                d03 d03VarD3 = ox8.d(5, ra3Var3);
                if (fi7Var.h()) {
                    di7VarL = di7VarL;
                    d03VarD3 = d03VarD3;
                    ra3Var3.a0(1666827533);
                    ra3Var3.p(false);
                    objU2 = p00Var.u();
                } else {
                    ra3Var3.a0(1666573488);
                    boolean zF4 = ra3Var3.f(fi7Var);
                    objU2 = ra3Var3.O();
                    if (zF4 || objU2 == lo8Var) {
                        dw6 dw6VarD2 = x4a.d();
                        z83 z83VarE2 = dw6VarD2 != null ? dw6VarD2.e() : null;
                        dw6 dw6VarE2 = x4a.e(dw6VarD2);
                        try {
                            Object objU5 = p00Var.u();
                            x4a.g(dw6VarD2, dw6VarE2, z83VarE2);
                            ra3Var3.k0(objU5);
                            objU2 = objU5;
                        } catch (Throwable th2) {
                            x4a.g(dw6VarD2, dw6VarE2, z83VarE2);
                            throw th2;
                        }
                    }
                    ra3Var3.p(false);
                }
                ra3Var3.a0(-2037958114);
                int iOrdinal3 = ((kw3) objU2).ordinal();
                if (iOrdinal3 == 0) {
                    f2 = 1.0f;
                } else {
                    if (iOrdinal3 != 1) {
                        if (iOrdinal3 != 2) {
                            ev2.m();
                            return;
                        }
                    } else if (!z8) {
                        f2 = 1.0f;
                    }
                    f2 = 0.0f;
                }
                ra3Var3.p(false);
                Float fValueOf3 = Float.valueOf(f2);
                boolean zF5 = ra3Var3.f(fi7Var);
                Object objO3 = ra3Var3.O();
                if (zF5 || objO3 == lo8Var) {
                    objO3 = a5a.e(new ma1(fi7Var, 20));
                    ra3Var3.k0(objO3);
                }
                kw3 kw3Var6 = (kw3) ((qz6) objO3).getValue();
                ra3Var3.a0(-2037958114);
                int iOrdinal4 = kw3Var6.ordinal();
                if (iOrdinal4 == 0) {
                    f3 = 1.0f;
                } else {
                    if (iOrdinal4 != 1) {
                        if (iOrdinal4 != 2) {
                            ev2.m();
                            return;
                        }
                    } else if (!z8) {
                        f3 = 1.0f;
                    }
                    f3 = 0.0f;
                }
                ra3Var3.p(false);
                Float fValueOf4 = Float.valueOf(f3);
                boolean zF6 = ra3Var3.f(fi7Var);
                Object objO4 = ra3Var3.O();
                if (zF6 || objO4 == lo8Var) {
                    objO4 = a5a.e(new ma1(fi7Var, 21));
                    ra3Var3.k0(objO4);
                }
                bi7 bi7Var = (bi7) ((qz6) objO4).getValue();
                ra3Var3.a0(-1370891590);
                d03 d03Var = (!bi7Var.b(kw3Var4, kw3Var3) && (bi7Var.b(kw3Var3, kw3Var4) || bi7Var.b(kw3Var2, kw3Var3))) ? d03VarD3 : d03VarD2;
                z3 = false;
                ra3Var3.p(false);
                di7VarL2 = lu9.l(fi7Var, fValueOf3, fValueOf4, d03Var, oj7Var, ra3Var3, 196608);
                ra3Var3.p(false);
            } else {
                di7VarL = di7VarL;
                z3 = false;
                ra3Var3.a0(995231139);
                ra3Var3.p(false);
                di7VarL2 = null;
            }
            if (n93Var3 == null) {
                ra3Var3.a0(995398787);
                ra3Var3.p(z3);
                z4 = z3;
                di7Var = null;
                ra3Var4 = ra3Var3;
            } else {
                ra3Var3.a0(995328541);
                d03 d03VarD4 = ox8.d(4, ra3Var3);
                if (fi7Var.h()) {
                    ra3Var3.a0(1666827533);
                    ra3Var3.p(false);
                    objU = p00Var.u();
                } else {
                    ra3Var3.a0(1666573488);
                    boolean zF7 = ra3Var3.f(fi7Var);
                    objU = ra3Var3.O();
                    if (zF7 || objU == lo8Var) {
                        dw6 dw6VarD3 = x4a.d();
                        z83 z83VarE3 = dw6VarD3 != null ? dw6VarD3.e() : null;
                        dw6 dw6VarE3 = x4a.e(dw6VarD3);
                        try {
                            Object objU6 = p00Var.u();
                            x4a.g(dw6VarD3, dw6VarE3, z83VarE3);
                            ra3Var3.k0(objU6);
                            objU = objU6;
                        } catch (Throwable th3) {
                            x4a.g(dw6VarD3, dw6VarE3, z83VarE3);
                            throw th3;
                        }
                    }
                    ra3Var3.p(false);
                }
                ra3Var3.a0(-2144425951);
                int iOrdinal5 = ((kw3) objU).ordinal();
                if (iOrdinal5 == 0) {
                    f = 1.0f;
                } else {
                    if (iOrdinal5 != 1) {
                        if (iOrdinal5 != 2) {
                            ev2.m();
                            return;
                        }
                    } else if (z8) {
                        f = 0.0f;
                    }
                    f = 1.0f;
                }
                ra3Var3.p(false);
                Float fValueOf5 = Float.valueOf(f);
                boolean zF8 = ra3Var3.f(fi7Var);
                Object objO5 = ra3Var3.O();
                if (zF8 || objO5 == lo8Var) {
                    objO5 = a5a.e(new ma1(fi7Var, 12));
                    ra3Var3.k0(objO5);
                }
                kw3 kw3Var7 = (kw3) ((qz6) objO5).getValue();
                ra3Var3.a0(-2144425951);
                int iOrdinal6 = kw3Var7.ordinal();
                if (iOrdinal6 != 0) {
                    if (iOrdinal6 != 1) {
                        if (iOrdinal6 != 2) {
                            ev2.m();
                            return;
                        }
                    } else if (z8) {
                        f6 = 0.0f;
                    }
                }
                ra3Var3.p(false);
                Float fValueOf6 = Float.valueOf(f6);
                boolean zF9 = ra3Var3.f(fi7Var);
                Object objO6 = ra3Var3.O();
                if (zF9 || objO6 == lo8Var) {
                    objO6 = a5a.e(new ma1(fi7Var, 13));
                    ra3Var3.k0(objO6);
                }
                ra3Var3.a0(-735253059);
                z4 = false;
                ra3Var3.p(false);
                ra3 ra3Var5 = ra3Var3;
                di7 di7VarL3 = lu9.l(fi7Var, fValueOf5, fValueOf6, d03VarD4, oj7Var, ra3Var5, 196608);
                ra3Var4 = ra3Var5;
                ra3Var4.p(false);
                di7Var = di7VarL3;
            }
            if (o93Var == null) {
                ra3Var4.a0(995485028);
                ra3Var4.p(z4);
                ma7Var2 = ma7Var;
                di7Var2 = di7VarL2;
                z5 = zBooleanValue;
                ij1Var = null;
                hd7Var = hd7Var2;
                di7Var3 = di7VarL;
            } else {
                ra3Var4.a0(995485029);
                boolean z9 = z4;
                di7Var2 = di7VarL2;
                z5 = zBooleanValue;
                hd7 hd7Var4 = hd7Var2;
                di7 di7Var4 = di7VarL;
                di7Var3 = di7Var4;
                ma7Var2 = ma7Var;
                hd7Var = hd7Var4;
                ij1 ij1VarC = i29.c(-568812970, new qa7(di7Var4, ma7Var, z2, z5, z7, fi7Var, hd7Var3, hd7Var4, o93Var), ra3Var4);
                ra3Var4.p(z9);
                ij1Var = ij1VarC;
            }
            if (z2) {
                j = z5 ? ma7Var2.B : ma7Var2.C;
            } else {
                j = ma7Var2.D;
            }
            Object objO7 = ra3Var4.O();
            if (objO7 == lo8Var) {
                objO7 = a5a.f(new gs6(di7Var2, 5), z09Var);
                ra3Var4.k0(objO7);
            }
            qz6 qz6Var = (qz6) objO7;
            if (n93Var2 != null && charSequence.length() == 0 && ((Boolean) qz6Var.getValue()).booleanValue()) {
                ra3Var4.a0(996556513);
                ij1 ij1VarC2 = i29.c(1789869489, new h75(j, hd7Var, n93Var2), ra3Var4);
                ra3Var4.p(false);
                ij1Var2 = ij1VarC2;
            } else {
                ra3Var4.a0(996868186);
                ra3Var4.p(false);
                ij1Var2 = null;
            }
            if (z2) {
                j2 = z5 ? ma7Var2.J : ma7Var2.K;
            } else {
                j2 = ma7Var2.L;
            }
            long j4 = j2;
            Object objO8 = ra3Var4.O();
            if (objO8 == lo8Var) {
                objO8 = a5a.f(new gs6(di7Var, 6), r26);
                ra3Var4.k0(objO8);
            }
            qz6 qz6Var2 = (qz6) objO8;
            if (n93Var3 == null || !((Boolean) qz6Var2.getValue()).booleanValue()) {
                z6 = false;
                ra3Var4.a0(997311610);
                ra3Var4.p(false);
                ij1Var3 = null;
            } else {
                ra3Var4.a0(997164268);
                ij1 ij1VarC3 = i29.c(863320535, new qd(j4, hd7Var, n93Var3, 6), ra3Var4);
                z6 = false;
                ra3Var4.p(false);
                ij1Var3 = ij1VarC3;
            }
            ra3Var4.a0(997632026);
            ra3Var4.p(z6);
            ra3Var4.a0(997794745);
            ra3Var4.p(z6);
            ra3Var4.a0(998054680);
            ra3Var4.p(z6);
            ra3Var4.a0(998325155);
            ra3Var4.p(z6);
            boolean zF10 = ra3Var4.f(di7Var3);
            Object objO9 = ra3Var4.O();
            if (zF10 || objO9 == lo8Var) {
                objO9 = new gs6(di7Var3, 7);
                ra3Var4.k0(objO9);
            }
            x83 x83Var = (x83) objO9;
            boolean zF11 = ra3Var4.f(di7Var2);
            Object objO10 = ra3Var4.O();
            if (zF11 || objO10 == lo8Var) {
                objO10 = new gs6(di7Var2, 3);
                ra3Var4.k0(objO10);
            }
            x83 x83Var2 = (x83) objO10;
            boolean zF12 = ra3Var4.f(di7Var);
            Object objO11 = ra3Var4.O();
            if (zF12 || objO11 == lo8Var) {
                objO11 = new gs6(di7Var, 4);
                ra3Var4.k0(objO11);
            }
            ra3Var4.a0(1000494784);
            n93Var5 = n93Var4;
            ij1 ij1VarC4 = i29.c(590261845, new f9(n93Var5, 5, (byte) 0), ra3Var4);
            va7 va7Var = new va7(x83Var);
            va7 va7Var2 = new va7(x83Var2);
            va7 va7Var3 = new va7((x83) objO11);
            int i9 = (i7 & 112) | 6 | ((i7 << 6) & 896) | ((i8 << 27) & 1879048192);
            int i10 = ((i7 >> 6) & 14) | 24576 | (3670016 & (i8 << 6));
            ra3 ra3Var6 = ra3Var4;
            d(n93Var, charSequence, ij1Var, ij1Var2, null, null, ij1Var3, null, z, ab7Var, va7Var, va7Var2, va7Var3, ij1VarC4, null, wf5Var, ra3Var6, i9, i10);
            ra3Var2 = ra3Var6;
            ra3Var2.p(false);
        } else {
            ra3Var2 = ra3Var;
            ma7Var2 = ma7Var;
            n93Var5 = n93Var4;
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            final ma7 ma7Var3 = ma7Var2;
            m16VarT.d = new n93() { // from class: sa7
                @Override // defpackage.n93
                public final Object k(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iJ = hv9.j(i | 1);
                    int iJ2 = hv9.j(i2);
                    m9a.a(charSequence, n93Var, ab7Var, o93Var, n93Var2, n93Var3, z, z2, nx4Var, wf5Var, ma7Var3, n93Var5, (ra3) obj, iJ, iJ2);
                    return mm7.a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:126:0x0202  */
    /* JADX WARN: Code duplicated, block: B:129:0x0227  */
    /* JADX WARN: Code duplicated, block: B:131:0x022b  */
    /* JADX WARN: Code duplicated, block: B:143:0x0251  */
    /* JADX WARN: Code duplicated, block: B:194:0x037f  */
    /* JADX WARN: Code duplicated, block: B:206:0x03bd  */
    /* JADX WARN: Code duplicated, block: B:209:0x03e7  */
    /* JADX WARN: Code duplicated, block: B:210:0x03f2  */
    /* JADX WARN: Code duplicated, block: B:219:0x0422 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:220:0x0424  */
    /* JADX WARN: Code duplicated, block: B:235:0x0468  */
    /* JADX WARN: Code duplicated, block: B:238:0x0488  */
    /* JADX WARN: Code duplicated, block: B:241:0x048e  */
    /* JADX WARN: Code duplicated, block: B:244:0x04d6  */
    /* JADX WARN: Code duplicated, block: B:245:0x04d9  */
    /* JADX WARN: Code duplicated, block: B:248:0x04de  */
    /* JADX WARN: Code duplicated, block: B:249:0x04e1  */
    /* JADX WARN: Code duplicated, block: B:252:0x04ec  */
    /* JADX WARN: Code duplicated, block: B:256:0x04f2  */
    /* JADX WARN: Code duplicated, block: B:261:0x0535 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:262:0x0537  */
    /* JADX WARN: Code duplicated, block: B:264:0x0557  */
    /* JADX WARN: Code duplicated, block: B:266:0x055a  */
    /* JADX WARN: Code duplicated, block: B:267:0x0574  */
    /* JADX WARN: Code duplicated, block: B:272:0x0584 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:273:0x0586  */
    /* JADX WARN: Code duplicated, block: B:277:0x05e8  */
    /* JADX WARN: Code duplicated, block: B:280:0x05ee  */
    /* JADX WARN: Code duplicated, block: B:285:0x0610  */
    /* JADX WARN: Code duplicated, block: B:287:0x0614  */
    /* JADX WARN: Code duplicated, block: B:290:0x0619  */
    /* JADX WARN: Code duplicated, block: B:293:0x061e  */
    /* JADX WARN: Code duplicated, block: B:294:0x0621  */
    /* JADX WARN: Code duplicated, block: B:297:0x06a4  */
    /* JADX WARN: Code duplicated, block: B:298:0x06ce  */
    public static final void b(qz6 qz6Var, ma7 ma7Var, boolean z, boolean z2, boolean z3, fi7 fi7Var, hd7 hd7Var, hd7 hd7Var2, o93 o93Var, ra3 ra3Var, int i) {
        long j;
        ji5 ji5Var;
        ta7 ta7Var;
        boolean z4;
        int i2;
        int i3;
        ra3 ra3Var2;
        di7 di7VarL;
        int i4;
        boolean z5;
        Object objU;
        di7 di7Var;
        boolean z6;
        Object objO;
        boolean z7;
        Object objO2;
        di7 di7Var2;
        float fFloatValue;
        hd7 hd7Var3;
        cc7 cc7Var;
        cc7 cc7Var2;
        boolean z8;
        cc7 z80Var;
        n63 n63Var;
        n63 n63Var2;
        v10 v10Var;
        float f;
        v10 v10Var2;
        float f2;
        dc7 dc7Var;
        dc7 dc7Var2;
        dc7 dc7Var3;
        io6 io6Var;
        io6 io6Var2;
        io6 io6VarC;
        io6 io6Var3;
        jm5 jm5Var;
        jm5 jm5Var2;
        ec7 ec7Var;
        ec7 ec7Var2;
        cm5 cm5Var;
        cm5 cm5Var2;
        cm5 cm5Var3;
        boolean z9;
        boolean z10;
        cm5 cm5Var4;
        hd7 hd7VarA;
        int i5;
        boolean z11;
        Object objU2;
        boolean z12;
        Object objO3;
        kw3 kw3Var;
        long j2;
        boolean z13;
        Object objO4;
        fi7 fi7Var2 = fi7Var;
        o93 o93Var2 = o93Var;
        p00 p00Var = fi7Var2.a;
        ji5 ji5Var2 = fi7Var2.d;
        yj yjVar = yj.d0;
        ra3Var.c0(376119213);
        int i6 = i | (ra3Var.f(qz6Var) ? 4 : 2) | (ra3Var.f(ma7Var) ? 32 : 16) | (ra3Var.g(z) ? 256 : 128) | (ra3Var.g(false) ? 2048 : 1024) | (ra3Var.g(z2) ? 16384 : 8192) | (ra3Var.g(z3) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND) | (ra3Var.f(fi7Var2) ? 1048576 : 524288) | (ra3Var.f(hd7Var) ? 8388608 : 4194304) | (ra3Var.f(hd7Var2) ? 67108864 : 33554432) | (ra3Var.h(o93Var2) ? 536870912 : 268435456);
        if (ra3Var.R(i6 & 1, (i6 & 306783379) != 306783378)) {
            Object objO5 = ra3Var.O();
            lo8 lo8Var = wk1.a;
            if (objO5 == lo8Var) {
                objO5 = new ta7();
                ra3Var.k0(objO5);
            }
            ta7 ta7Var2 = (ta7) objO5;
            if (z) {
                j = z2 ? ma7Var.x : ma7Var.y;
            } else {
                j = ma7Var.z;
            }
            if (z3) {
                i3 = 14;
                ra3Var.a0(-601510006);
                long jB = hd7Var.b();
                if (z3 && jB == 16) {
                    jB = j;
                }
                long jB2 = hd7Var2.b();
                if (z3 && jB2 == 16) {
                    jB2 = j;
                }
                d03 d03VarD = ox8.d(4, ra3Var);
                int i7 = ((i6 >> 18) & 14) | 384;
                kw3 kw3Var2 = (kw3) ji5Var2.getValue();
                ra3Var.a0(-759924327);
                int[] iArr = ua7.a;
                long j3 = iArr[kw3Var2.ordinal()] == 1 ? jB : jB2;
                ra3Var.p(false);
                ig1 ig1VarG = ef1.g(j3);
                boolean zF = ra3Var.f(ig1VarG);
                Object objO6 = ra3Var.O();
                if (zF || objO6 == lo8Var) {
                    oj7 oj7Var = new oj7(yjVar, new tk(1, ig1VarG));
                    ra3Var.k0(oj7Var);
                    objO6 = oj7Var;
                }
                oj7 oj7Var2 = (oj7) objO6;
                int i8 = (i7 & 14) | 3072;
                if (fi7Var2.h()) {
                    i5 = i8;
                    oj7Var2 = oj7Var2;
                    z11 = false;
                    ra3Var.a0(1666827533);
                    ra3Var.p(false);
                    objU2 = p00Var.u();
                } else {
                    ra3Var.a0(1666573488);
                    i5 = i8;
                    boolean z14 = (((i8 & 14) ^ 6) > 4 && ra3Var.f(fi7Var2)) || (i5 & 6) == 4;
                    objU2 = ra3Var.O();
                    if (z14 || objU2 == lo8Var) {
                        dw6 dw6VarD = x4a.d();
                        z83 z83VarE = dw6VarD != null ? dw6VarD.e() : null;
                        dw6 dw6VarE = x4a.e(dw6VarD);
                        try {
                            Object objU3 = p00Var.u();
                            x4a.g(dw6VarD, dw6VarE, z83VarE);
                            ra3Var.k0(objU3);
                            objU2 = objU3;
                        } catch (Throwable th) {
                            x4a.g(dw6VarD, dw6VarE, z83VarE);
                            throw th;
                        }
                    }
                    z11 = false;
                    ra3Var.p(false);
                }
                ra3Var.a0(-759924327);
                long j4 = iArr[((kw3) objU2).ordinal()] == 1 ? jB : jB2;
                ra3Var.p(z11);
                ef1 ef1Var = new ef1(j4);
                int i9 = i5 & 14;
                int i10 = i9 ^ 6;
                if (i10 <= 4 || !ra3Var.f(fi7Var2)) {
                    ji5Var = ji5Var2;
                    if ((i5 & 6) != 4) {
                        z12 = false;
                    }
                    objO3 = ra3Var.O();
                    if (z12 || objO3 == lo8Var) {
                        objO3 = a5a.e(new ma1(fi7Var2, 18));
                        ra3Var.k0(objO3);
                    }
                    kw3Var = (kw3) ((qz6) objO3).getValue();
                    ra3Var.a0(-759924327);
                    if (iArr[kw3Var.ordinal()] == 1) {
                        j2 = jB;
                    } else {
                        j2 = jB2;
                    }
                    ra3Var.p(false);
                    ef1 ef1Var2 = new ef1(j2);
                    fi7Var2 = fi7Var;
                    z13 = (i10 <= 4 && ra3Var.f(fi7Var2)) || (i5 & 6) == 4;
                    objO4 = ra3Var.O();
                    if (z13 || objO4 == lo8Var) {
                        objO4 = a5a.e(new ma1(fi7Var2, 19));
                        ra3Var.k0(objO4);
                    }
                    ra3Var.a0(1730286052);
                    z4 = false;
                    ra3Var.p(false);
                    i2 = 4;
                    ra3Var2 = ra3Var;
                    ta7Var = ta7Var2;
                    di7VarL = lu9.l(fi7Var2, ef1Var, ef1Var2, d03VarD, oj7Var2, ra3Var2, i9 | 196608);
                    ra3Var2.p(false);
                } else {
                    ji5Var = ji5Var2;
                }
                z12 = true;
                objO3 = ra3Var.O();
                if (z12) {
                    objO3 = a5a.e(new ma1(fi7Var2, 18));
                    ra3Var.k0(objO3);
                } else {
                    objO3 = a5a.e(new ma1(fi7Var2, 18));
                    ra3Var.k0(objO3);
                }
                kw3Var = (kw3) ((qz6) objO3).getValue();
                ra3Var.a0(-759924327);
                if (iArr[kw3Var.ordinal()] == 1) {
                    j2 = jB;
                } else {
                    j2 = jB2;
                }
                ra3Var.p(false);
                ef1 ef1Var3 = new ef1(j2);
                fi7Var2 = fi7Var;
                if (i10 <= 4) {
                }
                objO4 = ra3Var.O();
                if (z13) {
                    objO4 = a5a.e(new ma1(fi7Var2, 19));
                    ra3Var.k0(objO4);
                } else {
                    objO4 = a5a.e(new ma1(fi7Var2, 19));
                    ra3Var.k0(objO4);
                }
                ra3Var.a0(1730286052);
                z4 = false;
                ra3Var.p(false);
                i2 = 4;
                ra3Var2 = ra3Var;
                ta7Var = ta7Var2;
                di7VarL = lu9.l(fi7Var2, ef1Var, ef1Var3, d03VarD, oj7Var2, ra3Var2, i9 | 196608);
                ra3Var2.p(false);
            } else {
                ji5Var = ji5Var2;
                ta7Var = ta7Var2;
                z4 = false;
                i2 = 4;
                i3 = 14;
                ra3Var2 = ra3Var;
                ra3Var2.a0(-601031335);
                ra3Var2.p(false);
                di7VarL = null;
            }
            d03 d03VarD2 = ox8.d(i2, ra3Var2);
            int i11 = ((i6 >> 18) & 14) | 384;
            ra3Var2.a0(1139343725);
            ra3Var2.p(z4);
            ig1 ig1VarG2 = ef1.g(j);
            boolean zF2 = ra3Var2.f(ig1VarG2);
            Object objO7 = ra3Var2.O();
            if (zF2 || objO7 == lo8Var) {
                i4 = 1;
                oj7 oj7Var3 = new oj7(yjVar, new tk(i4, ig1VarG2));
                ra3Var2.k0(oj7Var3);
                objO7 = oj7Var3;
            } else {
                i4 = 1;
            }
            oj7 oj7Var4 = (oj7) objO7;
            int i12 = (i11 & 14) | 3072;
            if (fi7Var2.h()) {
                i12 = i12;
                z5 = false;
                ra3Var2.a0(1666827533);
                ra3Var2.p(false);
                objU = p00Var.u();
            } else {
                ra3Var2.a0(1666573488);
                int i13 = ((((i12 & 14) ^ 6) <= 4 || !ra3Var2.f(fi7Var2)) && (i12 & 6) != 4) ? 0 : i4;
                objU = ra3Var2.O();
                if (i13 != 0 || objU == lo8Var) {
                    dw6 dw6VarD2 = x4a.d();
                    z83 z83VarE2 = dw6VarD2 != null ? dw6VarD2.e() : null;
                    dw6 dw6VarE2 = x4a.e(dw6VarD2);
                    try {
                        Object objU4 = p00Var.u();
                        x4a.g(dw6VarD2, dw6VarE2, z83VarE2);
                        ra3Var2.k0(objU4);
                        objU = objU4;
                    } catch (Throwable th2) {
                        x4a.g(dw6VarD2, dw6VarE2, z83VarE2);
                        throw th2;
                    }
                }
                z5 = false;
                ra3Var2.p(false);
            }
            ra3Var2.a0(1139343725);
            ra3Var2.p(z5);
            di7 di7Var3 = di7VarL;
            ef1 ef1Var4 = new ef1(j);
            int i14 = i12 & 14;
            int i15 = i14 ^ 6;
            if (i15 <= 4 || !ra3Var2.f(fi7Var2)) {
                di7Var = di7Var3;
                if ((i12 & 6) != 4) {
                    z6 = false;
                }
                objO = ra3Var2.O();
                if (z6 || objO == lo8Var) {
                    objO = a5a.e(new ma1(fi7Var2, i3));
                    ra3Var2.k0(objO);
                }
                ra3Var2.a0(1139343725);
                ra3Var2.p(false);
                ef1 ef1Var5 = new ef1(j);
                z7 = (i15 <= 4 && ra3Var2.f(fi7Var2)) || (i12 & 6) == 4;
                objO2 = ra3Var2.O();
                if (z7 || objO2 == lo8Var) {
                    objO2 = a5a.e(new ma1(fi7Var2, 15));
                    ra3Var2.k0(objO2);
                }
                ra3Var2.a0(-1207102280);
                ra3Var2.p(false);
                di7Var2 = di7Var;
                di7 di7VarL2 = lu9.l(fi7Var2, ef1Var4, ef1Var5, d03VarD2, oj7Var4, ra3Var2, i14 | 196608);
                if (qz6Var != null) {
                    fFloatValue = ((Number) qz6Var.getValue()).floatValue();
                } else {
                    fFloatValue = 1.0f;
                }
                px6 px6Var = hd7Var2.a;
                px6 px6Var2 = hd7Var.a;
                cc7 cc7Var3 = qx6.d;
                cc7Var = px6Var.a;
                cc7Var2 = px6Var2.a;
                z8 = cc7Var instanceof z80;
                z80Var = bc7.a;
                if (z8 && !(cc7Var2 instanceof z80)) {
                    long jH = hw4.h(cc7Var.a(), cc7Var2.a(), fFloatValue);
                    if (jH != 16) {
                        z80Var = new mg1(jH);
                    }
                } else if (z8 || !(cc7Var2 instanceof z80)) {
                    z80Var = (cc7) qx6.b(cc7Var, cc7Var2, fFloatValue);
                } else {
                    z80 z80Var2 = (z80) cc7Var;
                    z80 z80Var3 = (z80) cc7Var2;
                    x80 x80Var = (x80) qx6.b(z80Var2.a, z80Var3.a, fFloatValue);
                    float fE = q58.e(z80Var2.b, z80Var3.b, fFloatValue);
                    if (x80Var != null) {
                        if (x80Var instanceof ex6) {
                            long jB3 = j9a.b(fE, ((ex6) x80Var).a);
                            if (jB3 != 16) {
                                z80Var = new mg1(jB3);
                            }
                        } else {
                            if (!(x80Var instanceof go6)) {
                                ev2.m();
                                return;
                            }
                            z80Var = new z80((go6) x80Var, fE);
                        }
                    }
                }
                cc7 cc7Var4 = z80Var;
                n53 n53Var = (n53) qx6.b(px6Var.f, px6Var2.f, fFloatValue);
                long jC = qx6.c(px6Var.b, px6Var2.b, fFloatValue);
                n63Var = px6Var.c;
                if (n63Var == null) {
                    n63Var = n63.a0;
                }
                n63Var2 = px6Var2.c;
                if (n63Var2 == null) {
                    n63Var2 = n63.a0;
                }
                n63 n63Var3 = new n63(xu9.c(q58.f(fFloatValue, n63Var.U, n63Var2.U), 1, 1000));
                j63 j63Var = (j63) qx6.b(px6Var.d, px6Var2.d, fFloatValue);
                k63 k63Var = (k63) qx6.b(px6Var.e, px6Var2.e, fFloatValue);
                String str = (String) qx6.b(px6Var.g, px6Var2.g, fFloatValue);
                long jC2 = qx6.c(px6Var.h, px6Var2.h, fFloatValue);
                v10Var = px6Var.i;
                if (v10Var != null) {
                    f = v10Var.a;
                } else {
                    f = 0.0f;
                }
                v10Var2 = px6Var2.i;
                if (v10Var2 != null) {
                    f2 = v10Var2.a;
                } else {
                    f2 = 0.0f;
                }
                float fE2 = q58.e(f, f2, fFloatValue);
                dc7Var = px6Var.j;
                dc7Var2 = dc7.c;
                if (dc7Var == null) {
                    dc7Var = dc7Var2;
                }
                dc7Var3 = px6Var2.j;
                if (dc7Var3 != null) {
                    dc7Var2 = dc7Var3;
                }
                dc7 dc7Var4 = new dc7(q58.e(dc7Var.a, dc7Var2.a, fFloatValue), q58.e(dc7Var.b, dc7Var2.b, fFloatValue));
                kf4 kf4Var = (kf4) qx6.b(px6Var.k, px6Var2.k, fFloatValue);
                long jH2 = hw4.h(px6Var.l, px6Var2.l, fFloatValue);
                ga7 ga7Var = (ga7) qx6.b(px6Var.m, px6Var2.m, fFloatValue);
                io6Var = px6Var.n;
                io6Var2 = px6Var2.n;
                if (io6Var == null || io6Var2 != null) {
                    if (io6Var == null) {
                        io6Var2.getClass();
                        io6VarC = y2a.c(new io6(ef1.b(0.0f, io6Var2.a), io6Var2.b, io6Var2.c), io6Var2, fFloatValue);
                    } else if (io6Var2 == null) {
                        io6VarC = y2a.c(io6Var, new io6(ef1.b(0.0f, io6Var.a), io6Var.b, io6Var.c), fFloatValue);
                    } else {
                        io6VarC = y2a.c(io6Var, io6Var2, fFloatValue);
                    }
                    io6Var3 = io6VarC;
                } else {
                    io6Var3 = null;
                }
                jm5Var = px6Var.o;
                jm5 jm5Var3 = px6Var2.o;
                if (jm5Var == null || jm5Var3 != null) {
                    if (jm5Var == null) {
                        jm5Var = jm5.a;
                    }
                    jm5Var2 = jm5Var;
                } else {
                    jm5Var2 = null;
                }
                px6 px6Var3 = new px6(cc7Var4, jC, n63Var3, j63Var, k63Var, n53Var, str, jC2, new v10(fE2), dc7Var4, kf4Var, jH2, ga7Var, io6Var3, jm5Var2, (mj2) qx6.b(px6Var.p, px6Var2.p, fFloatValue));
                yh5 yh5Var = hd7Var2.b;
                yh5 yh5Var2 = hd7Var.b;
                int i16 = zh5.b;
                int i17 = ((z87) qx6.b(new z87(yh5Var.a), new z87(yh5Var2.a), fFloatValue)).a;
                int i18 = ((ja7) qx6.b(new ja7(yh5Var.b), new ja7(yh5Var2.b), fFloatValue)).a;
                long jC3 = qx6.c(yh5Var.c, yh5Var2.c, fFloatValue);
                ec7Var = yh5Var.d;
                if (ec7Var == null) {
                    ec7Var = ec7.c;
                }
                ec7Var2 = yh5Var2.d;
                if (ec7Var2 == null) {
                    ec7Var2 = ec7.c;
                }
                ec7 ec7Var3 = new ec7(qx6.c(ec7Var.a, ec7Var2.a, fFloatValue), qx6.c(ec7Var.b, ec7Var2.b, fFloatValue));
                cm5Var = yh5Var.e;
                cm5Var2 = yh5Var2.e;
                if (cm5Var == null || cm5Var2 != null) {
                    cm5Var3 = cm5.c;
                    if (cm5Var == null) {
                        cm5Var = cm5Var3;
                    }
                    z9 = cm5Var.a;
                    if (cm5Var2 == null) {
                        cm5Var2 = cm5Var3;
                    }
                    z10 = cm5Var2.a;
                    if (z9 == z10) {
                        cm5Var4 = cm5Var;
                    } else {
                        cm5Var4 = new cm5(((wq2) qx6.b(new wq2(cm5Var.b), new wq2(cm5Var2.b), fFloatValue)).a, ((Boolean) qx6.b(Boolean.valueOf(z9), Boolean.valueOf(z10), fFloatValue)).booleanValue());
                    }
                } else {
                    cm5Var4 = null;
                }
                hd7Var3 = new hd7(px6Var3, new yh5(i17, i18, jC3, ec7Var3, cm5Var4, (bd4) qx6.b(yh5Var.f, yh5Var2.f, fFloatValue), ((vc4) qx6.b(new vc4(yh5Var.g), new vc4(yh5Var2.g), fFloatValue)).a, ((qp3) qx6.b(new qp3(yh5Var.h), new qp3(yh5Var2.h), fFloatValue)).a, (yc7) qx6.b(yh5Var.i, yh5Var2.i, fFloatValue)));
                if (z3) {
                    di7Var2.getClass();
                    hd7VarA = hd7.a(hd7Var3, ((ef1) di7Var2.d0.getValue()).a, 0L, null, null, 0L, 0L, null, null, 0, 16777214);
                } else {
                    hd7VarA = hd7Var3;
                }
                o93Var2 = o93Var;
                c(((ef1) di7VarL2.d0.getValue()).a, hd7VarA, i29.c(57043598, new ds6(4, o93Var2, ta7Var), ra3Var), ra3Var, 384);
            } else {
                di7Var = di7Var3;
            }
            z6 = true;
            objO = ra3Var2.O();
            if (z6) {
                objO = a5a.e(new ma1(fi7Var2, i3));
                ra3Var2.k0(objO);
            } else {
                objO = a5a.e(new ma1(fi7Var2, i3));
                ra3Var2.k0(objO);
            }
            ra3Var2.a0(1139343725);
            ra3Var2.p(false);
            ef1 ef1Var6 = new ef1(j);
            if (i15 <= 4) {
            }
            objO2 = ra3Var2.O();
            if (z7) {
                objO2 = a5a.e(new ma1(fi7Var2, 15));
                ra3Var2.k0(objO2);
            } else {
                objO2 = a5a.e(new ma1(fi7Var2, 15));
                ra3Var2.k0(objO2);
            }
            ra3Var2.a0(-1207102280);
            ra3Var2.p(false);
            di7Var2 = di7Var;
            di7 di7VarL3 = lu9.l(fi7Var2, ef1Var4, ef1Var6, d03VarD2, oj7Var4, ra3Var2, i14 | 196608);
            if (qz6Var != null) {
                fFloatValue = ((Number) qz6Var.getValue()).floatValue();
            } else {
                fFloatValue = 1.0f;
            }
            px6 px6Var4 = hd7Var2.a;
            px6 px6Var5 = hd7Var.a;
            cc7 cc7Var5 = qx6.d;
            cc7Var = px6Var4.a;
            cc7Var2 = px6Var5.a;
            z8 = cc7Var instanceof z80;
            z80Var = bc7.a;
            if (z8) {
                if (z8) {
                    z80Var = (cc7) qx6.b(cc7Var, cc7Var2, fFloatValue);
                } else {
                    z80Var = (cc7) qx6.b(cc7Var, cc7Var2, fFloatValue);
                }
            } else if (z8) {
                z80Var = (cc7) qx6.b(cc7Var, cc7Var2, fFloatValue);
            } else {
                z80Var = (cc7) qx6.b(cc7Var, cc7Var2, fFloatValue);
            }
            cc7 cc7Var6 = z80Var;
            n53 n53Var2 = (n53) qx6.b(px6Var4.f, px6Var5.f, fFloatValue);
            long jC4 = qx6.c(px6Var4.b, px6Var5.b, fFloatValue);
            n63Var = px6Var4.c;
            if (n63Var == null) {
                n63Var = n63.a0;
            }
            n63Var2 = px6Var5.c;
            if (n63Var2 == null) {
                n63Var2 = n63.a0;
            }
            n63 n63Var4 = new n63(xu9.c(q58.f(fFloatValue, n63Var.U, n63Var2.U), 1, 1000));
            j63 j63Var2 = (j63) qx6.b(px6Var4.d, px6Var5.d, fFloatValue);
            k63 k63Var2 = (k63) qx6.b(px6Var4.e, px6Var5.e, fFloatValue);
            String str2 = (String) qx6.b(px6Var4.g, px6Var5.g, fFloatValue);
            long jC5 = qx6.c(px6Var4.h, px6Var5.h, fFloatValue);
            v10Var = px6Var4.i;
            if (v10Var != null) {
                f = v10Var.a;
            } else {
                f = 0.0f;
            }
            v10Var2 = px6Var5.i;
            if (v10Var2 != null) {
                f2 = v10Var2.a;
            } else {
                f2 = 0.0f;
            }
            float fE3 = q58.e(f, f2, fFloatValue);
            dc7Var = px6Var4.j;
            dc7Var2 = dc7.c;
            if (dc7Var == null) {
                dc7Var = dc7Var2;
            }
            dc7Var3 = px6Var5.j;
            if (dc7Var3 != null) {
                dc7Var2 = dc7Var3;
            }
            dc7 dc7Var5 = new dc7(q58.e(dc7Var.a, dc7Var2.a, fFloatValue), q58.e(dc7Var.b, dc7Var2.b, fFloatValue));
            kf4 kf4Var2 = (kf4) qx6.b(px6Var4.k, px6Var5.k, fFloatValue);
            long jH3 = hw4.h(px6Var4.l, px6Var5.l, fFloatValue);
            ga7 ga7Var2 = (ga7) qx6.b(px6Var4.m, px6Var5.m, fFloatValue);
            io6Var = px6Var4.n;
            io6Var2 = px6Var5.n;
            if (io6Var == null) {
                if (io6Var == null) {
                    io6Var2.getClass();
                    io6VarC = y2a.c(new io6(ef1.b(0.0f, io6Var2.a), io6Var2.b, io6Var2.c), io6Var2, fFloatValue);
                } else if (io6Var2 == null) {
                    io6VarC = y2a.c(io6Var, new io6(ef1.b(0.0f, io6Var.a), io6Var.b, io6Var.c), fFloatValue);
                } else {
                    io6VarC = y2a.c(io6Var, io6Var2, fFloatValue);
                }
                io6Var3 = io6VarC;
            } else {
                if (io6Var == null) {
                    io6Var2.getClass();
                    io6VarC = y2a.c(new io6(ef1.b(0.0f, io6Var2.a), io6Var2.b, io6Var2.c), io6Var2, fFloatValue);
                } else if (io6Var2 == null) {
                    io6VarC = y2a.c(io6Var, new io6(ef1.b(0.0f, io6Var.a), io6Var.b, io6Var.c), fFloatValue);
                } else {
                    io6VarC = y2a.c(io6Var, io6Var2, fFloatValue);
                }
                io6Var3 = io6VarC;
            }
            jm5Var = px6Var4.o;
            jm5 jm5Var4 = px6Var5.o;
            if (jm5Var == null) {
                if (jm5Var == null) {
                    jm5Var = jm5.a;
                }
                jm5Var2 = jm5Var;
            } else {
                if (jm5Var == null) {
                    jm5Var = jm5.a;
                }
                jm5Var2 = jm5Var;
            }
            px6 px6Var6 = new px6(cc7Var6, jC4, n63Var4, j63Var2, k63Var2, n53Var2, str2, jC5, new v10(fE3), dc7Var5, kf4Var2, jH3, ga7Var2, io6Var3, jm5Var2, (mj2) qx6.b(px6Var4.p, px6Var5.p, fFloatValue));
            yh5 yh5Var3 = hd7Var2.b;
            yh5 yh5Var4 = hd7Var.b;
            int i19 = zh5.b;
            int i110 = ((z87) qx6.b(new z87(yh5Var3.a), new z87(yh5Var4.a), fFloatValue)).a;
            int i111 = ((ja7) qx6.b(new ja7(yh5Var3.b), new ja7(yh5Var4.b), fFloatValue)).a;
            long jC6 = qx6.c(yh5Var3.c, yh5Var4.c, fFloatValue);
            ec7Var = yh5Var3.d;
            if (ec7Var == null) {
                ec7Var = ec7.c;
            }
            ec7Var2 = yh5Var4.d;
            if (ec7Var2 == null) {
                ec7Var2 = ec7.c;
            }
            ec7 ec7Var4 = new ec7(qx6.c(ec7Var.a, ec7Var2.a, fFloatValue), qx6.c(ec7Var.b, ec7Var2.b, fFloatValue));
            cm5Var = yh5Var3.e;
            cm5Var2 = yh5Var4.e;
            if (cm5Var == null) {
                cm5Var3 = cm5.c;
                if (cm5Var == null) {
                    cm5Var = cm5Var3;
                }
                z9 = cm5Var.a;
                if (cm5Var2 == null) {
                    cm5Var2 = cm5Var3;
                }
                z10 = cm5Var2.a;
                if (z9 == z10) {
                    cm5Var4 = cm5Var;
                } else {
                    cm5Var4 = new cm5(((wq2) qx6.b(new wq2(cm5Var.b), new wq2(cm5Var2.b), fFloatValue)).a, ((Boolean) qx6.b(Boolean.valueOf(z9), Boolean.valueOf(z10), fFloatValue)).booleanValue());
                }
            } else {
                cm5Var3 = cm5.c;
                if (cm5Var == null) {
                    cm5Var = cm5Var3;
                }
                z9 = cm5Var.a;
                if (cm5Var2 == null) {
                    cm5Var2 = cm5Var3;
                }
                z10 = cm5Var2.a;
                if (z9 == z10) {
                    cm5Var4 = cm5Var;
                } else {
                    cm5Var4 = new cm5(((wq2) qx6.b(new wq2(cm5Var.b), new wq2(cm5Var2.b), fFloatValue)).a, ((Boolean) qx6.b(Boolean.valueOf(z9), Boolean.valueOf(z10), fFloatValue)).booleanValue());
                }
            }
            hd7Var3 = new hd7(px6Var6, new yh5(i110, i111, jC6, ec7Var4, cm5Var4, (bd4) qx6.b(yh5Var3.f, yh5Var4.f, fFloatValue), ((vc4) qx6.b(new vc4(yh5Var3.g), new vc4(yh5Var4.g), fFloatValue)).a, ((qp3) qx6.b(new qp3(yh5Var3.h), new qp3(yh5Var4.h), fFloatValue)).a, (yc7) qx6.b(yh5Var3.i, yh5Var4.i, fFloatValue)));
            if (z3) {
                di7Var2.getClass();
                hd7VarA = hd7.a(hd7Var3, ((ef1) di7Var2.d0.getValue()).a, 0L, null, null, 0L, 0L, null, null, 0, 16777214);
            } else {
                hd7VarA = hd7Var3;
            }
            o93Var2 = o93Var;
            c(((ef1) di7VarL3.d0.getValue()).a, hd7VarA, i29.c(57043598, new ds6(4, o93Var2, ta7Var), ra3Var), ra3Var, 384);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new qa7(qz6Var, ma7Var, z, z2, z3, fi7Var, hd7Var, hd7Var2, o93Var2, i);
        }
    }

    public static final void c(long j, hd7 hd7Var, n93 n93Var, ra3 ra3Var, int i) {
        long j2;
        hd7 hd7Var2;
        n93 n93Var2;
        ra3 ra3Var2;
        ra3Var.c0(396611577);
        int i2 = (ra3Var.e(j) ? 4 : 2) | i | (ra3Var.f(hd7Var) ? 32 : 16);
        if ((i & 384) == 0) {
            i2 |= ra3Var.h(n93Var) ? 256 : 128;
        }
        if (ra3Var.R(i2 & 1, (i2 & 147) != 146)) {
            ra3Var2 = ra3Var;
            ys9.a(j, hd7Var, n93Var, ra3Var2, i2 & 1022);
            j2 = j;
            hd7Var2 = hd7Var;
            n93Var2 = n93Var;
        } else {
            j2 = j;
            hd7Var2 = hd7Var;
            n93Var2 = n93Var;
            ra3Var2 = ra3Var;
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new fx5(j2, hd7Var2, n93Var2, i, 1);
        }
    }

    public static final void d(n93 n93Var, final CharSequence charSequence, n93 n93Var2, final o93 o93Var, final n93 n93Var3, final n93 n93Var4, final n93 n93Var5, final n93 n93Var6, final boolean z, final ab7 ab7Var, final va7 va7Var, final va7 va7Var2, final va7 va7Var3, final ij1 ij1Var, n93 n93Var7, final wf5 wf5Var, ra3 ra3Var, final int i, final int i2) {
        int i3;
        int i4;
        n93 n93Var8;
        n93 n93Var9;
        n93 n93Var10;
        n93 n93Var11;
        ra3 ra3Var2;
        Object eb7Var;
        ra3 ra3Var3;
        d64 d64Var;
        boolean z2;
        n93 n93Var12;
        e04 e04Var;
        float f;
        xj1 xj1Var;
        n93 n93Var13;
        e04 e04Var2;
        n93 n93Var14;
        boolean z3;
        b30 b30Var = ro3.V;
        ra3Var.c0(908032139);
        int i5 = i & 6;
        iu4 iu4Var = iu4.b;
        if (i5 == 0) {
            i3 = i | (ra3Var.f(iu4Var) ? 4 : 2);
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= ra3Var.h(n93Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= ra3Var.h(charSequence) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= ra3Var.h(n93Var2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= ra3Var.h(o93Var) ? 16384 : 8192;
        }
        int i6 = i & 196608;
        int i7 = ShadeBlockUserService.DISABLE_EXPAND;
        if (i6 == 0) {
            i3 |= ra3Var.h(n93Var3) ? 131072 : 65536;
        }
        if ((i & 1572864) == 0) {
            i3 |= ra3Var.h(n93Var4) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i3 |= ra3Var.h(n93Var5) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i3 |= ra3Var.h(n93Var6) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i3 |= ra3Var.g(z) ? 536870912 : 268435456;
        }
        if ((i2 & 6) == 0) {
            i4 = i2 | (ra3Var.f(ab7Var) ? 4 : 2);
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= (i2 & 64) == 0 ? ra3Var.f(va7Var) : ra3Var.h(va7Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= (i2 & 512) == 0 ? ra3Var.f(va7Var2) : ra3Var.h(va7Var2) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= (i2 & 4096) == 0 ? ra3Var.f(va7Var3) : ra3Var.h(va7Var3) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            ij1 ij1Var2 = ij1Var;
            i4 |= ra3Var.h(ij1Var2) ? 16384 : 8192;
            n93Var8 = ij1Var2;
        } else {
            n93Var8 = ij1Var;
        }
        if ((i2 & 196608) == 0) {
            if (ra3Var.h(n93Var7)) {
                i7 = 131072;
            }
            i4 |= i7;
        }
        if ((i2 & 1572864) == 0) {
            i4 |= ra3Var.f(wf5Var) ? 1048576 : 524288;
        }
        int i8 = i4;
        if (ra3Var.R(i3 & 1, ((i3 & 306783379) == 306783378 && (599187 & i8) == 599186) ? false : true)) {
            long j = ((hn4) ra3Var.j(jn4.a)).b.l.b.c;
            long jE = jaa.e(16.0d);
            if (!kd7.e(j)) {
                j = jE;
            }
            float fP = ((dc2) ra3Var.j(ol1.h)).P(j) / 2.0f;
            int i9 = i8 & 112;
            boolean zC = ((3670016 & i8) == 1048576) | ((i8 & 14) == 4) | ((i3 & 1879048192) == 536870912) | (i9 == 32 || ((i8 & 64) != 0 && ra3Var.f(va7Var))) | ((i8 & 896) == 256 || ((i8 & 512) != 0 && ra3Var.f(va7Var2))) | ((i8 & 7168) == 2048 || ((i8 & 4096) != 0 && ra3Var.f(va7Var3))) | ra3Var.c(fP);
            Object objO = ra3Var.O();
            lo8 lo8Var = wk1.a;
            if (zC || objO == lo8Var) {
                ra3 ra3Var4 = ra3Var;
                eb7Var = new eb7(z, ab7Var, va7Var, va7Var2, va7Var3, wf5Var, fP);
                ra3Var4.k0(eb7Var);
                ra3Var3 = ra3Var4;
            } else {
                ra3Var3 = ra3Var;
                eb7Var = objO;
            }
            eb7 eb7Var2 = (eb7) eb7Var;
            d64 d64Var2 = (d64) ra3Var3.j(ol1.n);
            int iHashCode = Long.hashCode(ra3Var3.T);
            qk5 qk5VarL = ra3Var3.l();
            lu4 lu4VarD = x29.d(ra3Var3, iu4Var);
            qk1.h.getClass();
            ra3Var3.e0();
            boolean z4 = ra3Var3.S;
            e04 e04Var3 = u64.M0;
            if (z4) {
                ra3Var3.k(e04Var3);
            } else {
                ra3Var3.n0();
            }
            xj1 xj1Var2 = m7a.a0;
            t58.e(xj1Var2, ra3Var3, eb7Var2);
            xj1 xj1Var3 = m7a.Z;
            t58.e(xj1Var3, ra3Var3, qk5VarL);
            Integer numValueOf = Integer.valueOf(iHashCode);
            xj1 xj1Var4 = m7a.b0;
            t58.e(xj1Var4, ra3Var3, numValueOf);
            t58.d(ra3Var3);
            xj1 xj1Var5 = m7a.Y;
            t58.e(xj1Var5, ra3Var3, lu4VarD);
            int i10 = 14;
            n93Var8.k(ra3Var3, Integer.valueOf((i8 >> 12) & 14));
            ct4 ct4Var = ct4.b;
            if (n93Var3 != null) {
                ra3Var3.a0(-556998400);
                lu4 lu4VarC = z99.c(iu4Var, "Leading");
                dl3 dl3Var = ty3.a;
                lu4 lu4VarC2 = lu4VarC.c(ct4Var);
                sn4 sn4VarD = o70.d(ro3.Z, false);
                int iHashCode2 = Long.hashCode(ra3Var3.T);
                qk5 qk5VarL2 = ra3Var3.l();
                lu4 lu4VarD2 = x29.d(ra3Var3, lu4VarC2);
                ra3Var3.e0();
                d64Var = d64Var2;
                if (ra3Var3.S) {
                    ra3Var3.k(e04Var3);
                } else {
                    ra3Var3.n0();
                }
                t58.e(xj1Var2, ra3Var3, sn4VarD);
                t58.e(xj1Var3, ra3Var3, qk5VarL2);
                hi0.r(iHashCode2, ra3Var3, xj1Var4, ra3Var3);
                t58.e(xj1Var5, ra3Var3, lu4VarD2);
                n93Var3.k(ra3Var3, Integer.valueOf((i3 >> 15) & 14));
                ra3Var3.p(true);
                z2 = false;
                ra3Var3.p(false);
            } else {
                d64Var = d64Var2;
                z2 = false;
                ra3Var3.a0(-556752384);
                ra3Var3.p(false);
            }
            if (n93Var4 != null) {
                ra3Var3.a0(-556709666);
                lu4 lu4VarC3 = z99.c(iu4Var, "Trailing");
                dl3 dl3Var2 = ty3.a;
                lu4 lu4VarC4 = lu4VarC3.c(ct4Var);
                sn4 sn4VarD2 = o70.d(ro3.Z, z2);
                int iHashCode3 = Long.hashCode(ra3Var3.T);
                qk5 qk5VarL3 = ra3Var3.l();
                lu4 lu4VarD3 = x29.d(ra3Var3, lu4VarC4);
                ra3Var3.e0();
                if (ra3Var3.S) {
                    ra3Var3.k(e04Var3);
                } else {
                    ra3Var3.n0();
                }
                t58.e(xj1Var2, ra3Var3, sn4VarD2);
                t58.e(xj1Var3, ra3Var3, qk5VarL3);
                hi0.r(iHashCode3, ra3Var3, xj1Var4, ra3Var3);
                t58.e(xj1Var5, ra3Var3, lu4VarD3);
                n93Var4.k(ra3Var3, Integer.valueOf((i3 >> 18) & 14));
                ra3Var3.p(true);
                ra3Var3.p(false);
            } else {
                ra3Var3.a0(-556461728);
                ra3Var3.p(z2);
            }
            d64 d64Var3 = d64Var;
            float fG = ze9.g(wf5Var, d64Var3);
            float f2 = ze9.f(wf5Var, d64Var3);
            float f3 = ((ch2) ra3Var3.j(ty3.c)).U;
            if (Float.isNaN(f3)) {
                f3 = 0.0f;
            }
            float f4 = (f3 - 24.0f) / 2.0f;
            if (f4 < 0.0f) {
                f4 = 0.0f;
            }
            if (n93Var3 != null) {
                fG -= f4;
                if (fG < 0.0f) {
                    fG = 0.0f;
                }
            }
            float f5 = fG;
            if (n93Var4 != null) {
                f2 -= f4;
                if (f2 < 0.0f) {
                    f2 = 0.0f;
                }
            }
            if (n93Var5 != null) {
                ra3Var3.a0(-555685333);
                lu4 lu4VarM = ze9.m(nt6.p(nt6.f(z99.c(iu4Var, "Prefix"), 24.0f, Float.NaN), 3), f5, 0.0f, 2.0f, 0.0f, 10);
                sn4 sn4VarD3 = o70.d(b30Var, false);
                e04Var = e04Var3;
                int iHashCode4 = Long.hashCode(ra3Var3.T);
                qk5 qk5VarL4 = ra3Var3.l();
                lu4 lu4VarD4 = x29.d(ra3Var3, lu4VarM);
                ra3Var3.e0();
                if (ra3Var3.S) {
                    ra3Var3.k(e04Var);
                } else {
                    ra3Var3.n0();
                }
                t58.e(xj1Var2, ra3Var3, sn4VarD3);
                t58.e(xj1Var3, ra3Var3, qk5VarL4);
                hi0.r(iHashCode4, ra3Var3, xj1Var4, ra3Var3);
                t58.e(xj1Var5, ra3Var3, lu4VarD4);
                n93 n93Var15 = n93Var5;
                n93Var15.k(ra3Var3, Integer.valueOf((i3 >> 21) & 14));
                ra3Var3.p(true);
                ra3Var3.p(false);
                n93Var12 = n93Var15;
            } else {
                n93Var12 = n93Var5;
                e04Var = e04Var3;
                ra3Var3.a0(-555357632);
                ra3Var3.p(false);
            }
            if (n93Var6 != null) {
                ra3Var3.a0(-555314387);
                f = f2;
                lu4 lu4VarM2 = ze9.m(nt6.p(nt6.f(z99.c(iu4Var, "Suffix"), 24.0f, Float.NaN), 3), 2.0f, 0.0f, f, 0.0f, 10);
                sn4 sn4VarD4 = o70.d(r16, false);
                xj1Var = xj1Var5;
                int iHashCode5 = Long.hashCode(ra3Var3.T);
                qk5 qk5VarL5 = ra3Var3.l();
                lu4 lu4VarD5 = x29.d(ra3Var3, lu4VarM2);
                ra3Var3.e0();
                if (ra3Var3.S) {
                    ra3Var3.k(e04Var);
                } else {
                    ra3Var3.n0();
                }
                t58.e(xj1Var2, ra3Var3, sn4VarD4);
                t58.e(xj1Var3, ra3Var3, qk5VarL5);
                hi0.r(iHashCode5, ra3Var3, xj1Var4, ra3Var3);
                t58.e(xj1Var, ra3Var3, lu4VarD5);
                n93Var6.k(ra3Var3, Integer.valueOf((i3 >> 24) & 14));
                ra3Var3.p(true);
                ra3Var3.p(false);
            } else {
                f = f2;
                xj1Var = xj1Var5;
                ra3Var3.a0(-554988608);
                ra3Var3.p(false);
            }
            e04 e04Var4 = e04Var;
            xj1 xj1Var6 = xj1Var;
            lu4 lu4VarM3 = ze9.m(iu4Var, f5, 0.0f, f, 0.0f, 10);
            if (n93Var2 != null) {
                ra3Var3.a0(-554488733);
                lu4 lu4VarC5 = z99.c(iu4Var, "Label");
                boolean z5 = i9 == 32 || ((i8 & 64) != 0 && ra3Var3.h(va7Var));
                Object objO2 = ra3Var3.O();
                if (z5 || objO2 == lo8Var) {
                    objO2 = new fa5(29, va7Var);
                    ra3Var3.k0(objO2);
                }
                lu4 lu4VarC6 = nt6.p(ia9.d(lu4VarC5, new kq0(i10, (x83) objO2)), 3).c(lu4VarM3);
                sn4 sn4VarD5 = o70.d(r16, false);
                int iHashCode6 = Long.hashCode(ra3Var3.T);
                qk5 qk5VarL6 = ra3Var3.l();
                lu4 lu4VarD6 = x29.d(ra3Var3, lu4VarC6);
                ra3Var3.e0();
                if (ra3Var3.S) {
                    e04Var2 = e04Var4;
                    ra3Var3.k(e04Var2);
                } else {
                    e04Var2 = e04Var4;
                    ra3Var3.n0();
                }
                t58.e(xj1Var2, ra3Var3, sn4VarD5);
                t58.e(xj1Var3, ra3Var3, qk5VarL6);
                hi0.r(iHashCode6, ra3Var3, xj1Var4, ra3Var3);
                t58.e(xj1Var6, ra3Var3, lu4VarD6);
                n93 n93Var16 = n93Var2;
                n93Var16.k(ra3Var3, Integer.valueOf((i3 >> 9) & 14));
                ra3Var3.p(true);
                ra3Var3.p(false);
                n93Var13 = n93Var16;
            } else {
                n93Var13 = n93Var2;
                e04Var2 = e04Var4;
                ra3Var3.a0(-554091840);
                ra3Var3.p(false);
            }
            lu4 lu4VarM4 = ze9.m(nt6.p(nt6.f(iu4Var, 24.0f, Float.NaN), 3), n93Var12 == null ? f5 : 0.0f, 0.0f, n93Var6 == null ? f : 0.0f, 0.0f, 10);
            if (o93Var != null) {
                ra3Var3.a0(-553721855);
                o93Var.h(z99.c(iu4Var, "Hint").c(lu4VarM4), ra3Var3, Integer.valueOf((i3 >> 9) & 112));
                ra3Var3.p(false);
            } else {
                ra3Var3.a0(-553630560);
                ra3Var3.p(false);
            }
            lu4 lu4VarC7 = z99.c(iu4Var, "TextField").c((!(n93Var12 != null || n93Var6 != null) || charSequence.length() <= 0) ? iu4Var : pk6.b(iu4Var, false, new y97(2, charSequence))).c(lu4VarM4);
            sn4 sn4VarD6 = o70.d(r16, true);
            int iHashCode7 = Long.hashCode(ra3Var3.T);
            qk5 qk5VarL7 = ra3Var3.l();
            lu4 lu4VarD7 = x29.d(ra3Var3, lu4VarC7);
            ra3Var3.e0();
            if (ra3Var3.S) {
                ra3Var3.k(e04Var2);
            } else {
                ra3Var3.n0();
            }
            t58.e(xj1Var2, ra3Var3, sn4VarD6);
            t58.e(xj1Var3, ra3Var3, qk5VarL7);
            hi0.r(iHashCode7, ra3Var3, xj1Var4, ra3Var3);
            t58.e(xj1Var6, ra3Var3, lu4VarD7);
            n93 n93Var17 = n93Var;
            n93Var17.k(ra3Var3, Integer.valueOf((i3 >> 3) & 14));
            ra3Var3.p(true);
            if (n93Var7 != null) {
                ra3Var3.a0(-553246997);
                lu4 lu4VarH = ze9.h(nt6.p(nt6.f(z99.c(iu4Var, "Supporting"), 16.0f, Float.NaN), 3), new wf5(16.0f, 4.0f, 16.0f, 0.0f));
                sn4 sn4VarD7 = o70.d(r16, false);
                int iHashCode8 = Long.hashCode(ra3Var3.T);
                qk5 qk5VarL8 = ra3Var3.l();
                lu4 lu4VarD8 = x29.d(ra3Var3, lu4VarH);
                ra3Var3.e0();
                if (ra3Var3.S) {
                    ra3Var3.k(e04Var2);
                } else {
                    ra3Var3.n0();
                }
                t58.e(xj1Var2, ra3Var3, sn4VarD7);
                t58.e(xj1Var3, ra3Var3, qk5VarL8);
                hi0.r(iHashCode8, ra3Var3, xj1Var4, ra3Var3);
                t58.e(xj1Var6, ra3Var3, lu4VarD8);
                n93 n93Var18 = n93Var7;
                n93Var18.k(ra3Var3, Integer.valueOf((i8 >> 15) & 14));
                z3 = true;
                ra3Var3.p(true);
                ra3Var3.p(false);
                n93Var14 = n93Var18;
            } else {
                n93Var14 = n93Var7;
                z3 = true;
                ra3Var3.a0(-552857792);
                ra3Var3.p(false);
            }
            ra3Var3.p(z3);
            ra3Var2 = ra3Var3;
            n93Var9 = n93Var17;
            n93Var10 = n93Var14;
            n93Var11 = n93Var13;
        } else {
            n93Var9 = n93Var;
            n93Var10 = n93Var7;
            n93Var11 = n93Var2;
            ra3 ra3Var5 = ra3Var;
            ra3Var5.U();
            ra3Var2 = ra3Var5;
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            final n93 n93Var19 = n93Var9;
            final n93 n93Var20 = n93Var10;
            final n93 n93Var21 = n93Var11;
            m16VarT.d = new n93() { // from class: ra7
                @Override // defpackage.n93
                public final Object k(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iJ = hv9.j(i | 1);
                    int iJ2 = hv9.j(i2);
                    m9a.d(n93Var19, charSequence, n93Var21, o93Var, n93Var3, n93Var4, n93Var5, n93Var6, z, ab7Var, va7Var, va7Var2, va7Var3, ij1Var, n93Var20, wf5Var, (ra3) obj, iJ, iJ2);
                    return mm7.a;
                }
            };
        }
    }

    public static pe0 e(int i) {
        c83 c83Var = c83.k;
        float fD = e58.d((i >> 16) & 255);
        float fD2 = e58.d((i >> 8) & 255);
        float fD3 = e58.d(i & 255);
        double d = fD;
        double[][] dArr = e58.d;
        double[] dArr2 = dArr[0];
        double d2 = fD2;
        double d3 = fD3;
        double d4 = (dArr2[2] * d3) + (dArr2[1] * d2) + (dArr2[0] * d);
        double[] dArr3 = dArr[1];
        double d5 = (dArr3[2] * d3) + (dArr3[1] * d2) + (dArr3[0] * d);
        double[] dArr4 = dArr[2];
        float[] fArr = {(float) d4, (float) d5, (float) ((d3 * dArr4[2]) + (d2 * dArr4[1]) + (d * dArr4[0]))};
        float f = fArr[0];
        float[][] fArr2 = e58.a;
        float[] fArr3 = fArr2[0];
        float f2 = fArr3[0] * f;
        float f3 = fArr[1];
        float f4 = (fArr3[1] * f3) + f2;
        float f5 = fArr[2];
        float f6 = (fArr3[2] * f5) + f4;
        float[] fArr4 = fArr2[1];
        float f7 = (fArr4[2] * f5) + (fArr4[1] * f3) + (fArr4[0] * f);
        float[] fArr5 = fArr2[2];
        float f8 = (f5 * fArr5[2]) + (f3 * fArr5[1]) + (f * fArr5[0]);
        float[] fArr6 = c83Var.g;
        float f9 = c83Var.e;
        float f10 = c83Var.b;
        float f11 = fArr6[0] * f6;
        float f12 = fArr6[1] * f7;
        float f13 = fArr6[2] * f8;
        float f14 = c83Var.h;
        float fPow = (float) Math.pow((Math.abs(f11) * f14) / 100.0f, 0.41999998688697815d);
        float fPow2 = (float) Math.pow((Math.abs(f12) * f14) / 100.0f, 0.41999998688697815d);
        float fPow3 = (float) Math.pow((Math.abs(f13) * f14) / 100.0f, 0.41999998688697815d);
        float fSignum = ((Math.signum(f11) * 400.0f) * fPow) / (fPow + 27.13f);
        float fSignum2 = ((Math.signum(f12) * 400.0f) * fPow2) / (fPow2 + 27.13f);
        float fSignum3 = ((Math.signum(f13) * 400.0f) * fPow3) / (fPow3 + 27.13f);
        float f15 = ((((-12.0f) * fSignum2) + (fSignum * 11.0f)) + fSignum3) / 11.0f;
        float f16 = ((fSignum + fSignum2) - (fSignum3 * 2.0f)) / 9.0f;
        float f17 = fSignum2 * 20.0f;
        float f18 = ((21.0f * fSignum3) + ((fSignum * 20.0f) + f17)) / 20.0f;
        float f19 = (((fSignum * 40.0f) + f17) + fSignum3) / 20.0f;
        float fAtan2 = (((float) Math.atan2(f16, f15)) * 180.0f) / 3.1415927f;
        if (fAtan2 < 0.0f) {
            fAtan2 += 360.0f;
        } else if (fAtan2 >= 360.0f) {
            fAtan2 -= 360.0f;
        }
        float f20 = fAtan2;
        float f21 = (f20 * 3.1415927f) / 180.0f;
        float fPow4 = ((float) Math.pow((f19 * c83Var.c) / f10, c83Var.j * f9)) * 100.0f;
        float fPow5 = ((float) Math.pow(((((((((float) Math.cos((((((double) f20) < 20.14d ? 360.0f + f20 : f20) * 3.1415927f) / 180.0f) + 2.0f)) + 3.8f) * 0.25f) * 3846.1538f) * c83Var.f) * c83Var.d) * ((float) Math.sqrt((f16 * f16) + (f15 * f15)))) / (f18 + 0.305f), 0.8999999761581421d)) * ((float) Math.pow(1.64f - ((float) Math.pow(0.28999999165534973d, c83Var.a)), 0.7300000190734863d));
        float fSqrt = fPow5 * ((float) Math.sqrt(fPow4 / 100.0f));
        float f22 = c83Var.i * fSqrt;
        Math.sqrt((fPow5 * f9) / (f10 + 4.0f));
        float f23 = (1.7f * fPow4) / ((0.007f * fPow4) + 1.0f);
        float fLog = ((float) Math.log((f22 * 0.0228f) + 1.0f)) * 43.85965f;
        double d6 = f21;
        return new pe0(f20, fSqrt, fPow4, f23, fLog * ((float) Math.cos(d6)), fLog * ((float) Math.sin(d6)));
    }

    public static pe0 f(float f, float f2, float f3) {
        c83 c83Var = c83.k;
        float f4 = c83Var.i * f2;
        Math.sqrt(((f2 / ((float) Math.sqrt(((double) f) / 100.0d))) * c83Var.e) / (c83Var.b + 4.0f));
        float f5 = (1.7f * f) / ((0.007f * f) + 1.0f);
        float fLog = ((float) Math.log((((double) f4) * 0.0228d) + 1.0d)) * 43.85965f;
        double d = (3.1415927f * f3) / 180.0f;
        return new pe0(f3, f2, f, f5, fLog * ((float) Math.cos(d)), fLog * ((float) Math.sin(d)));
    }

    public static final int g(o94 o94Var) {
        List list = o94Var.l;
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += ((p94) list.get(i2)).p;
        }
        return (i / list.size()) + o94Var.r;
    }
}
