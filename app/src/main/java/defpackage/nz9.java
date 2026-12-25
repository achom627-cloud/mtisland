package defpackage;

import com.pryshedko.mtisland.utils.shizuku.ShadeBlockUserService;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class nz9 {
    public static kt3 a;

    public static final void a(final x83 x83Var, final lu4 lu4Var, mo6 mo6Var, final long j, final long j2, l13 l13Var, final nx4 nx4Var, final ij1 ij1Var, ra3 ra3Var, final int i, final int i2) {
        x83 x83Var2;
        int i3;
        lu4 lu4Var2;
        final mo6 mo6VarB;
        long j3;
        long j4;
        final l13 l13Var2;
        nx4 nx4Var2;
        ij1 ij1Var2;
        int i4;
        ra3Var.c0(748201188);
        if ((i & 6) == 0) {
            x83Var2 = x83Var;
            i3 = (ra3Var.h(x83Var2) ? 4 : 2) | i;
        } else {
            x83Var2 = x83Var;
            i3 = i;
        }
        if ((i & 48) == 0) {
            lu4Var2 = lu4Var;
            i3 |= ra3Var.f(lu4Var2) ? 32 : 16;
        } else {
            lu4Var2 = lu4Var;
        }
        if ((i & 384) == 0) {
            if ((i2 & 4) == 0) {
                mo6VarB = mo6Var;
                int i5 = ra3Var.f(mo6VarB) ? 256 : 128;
                i3 |= i5;
            } else {
                mo6VarB = mo6Var;
            }
            i3 |= i5;
        } else {
            mo6VarB = mo6Var;
        }
        if ((i & 3072) == 0) {
            j3 = j;
            i3 |= ra3Var.e(j3) ? 2048 : 1024;
        } else {
            j3 = j;
        }
        if ((i & 24576) == 0) {
            j4 = j2;
            i3 |= ra3Var.e(j4) ? 16384 : 8192;
        } else {
            j4 = j2;
        }
        if ((196608 & i) == 0) {
            if ((i2 & 32) == 0) {
                l13Var2 = l13Var;
                if (ra3Var.f(l13Var2)) {
                    i4 = 131072;
                }
                i3 |= i4;
            } else {
                l13Var2 = l13Var;
            }
            i4 = ShadeBlockUserService.DISABLE_EXPAND;
            i3 |= i4;
        } else {
            l13Var2 = l13Var;
        }
        if ((1572864 & i) == 0) {
            nx4Var2 = nx4Var;
            i3 |= ra3Var.f(nx4Var2) ? 1048576 : 524288;
        } else {
            nx4Var2 = nx4Var;
        }
        if ((12582912 & i) == 0) {
            ij1Var2 = ij1Var;
            i3 |= ra3Var.h(ij1Var2) ? 8388608 : 4194304;
        } else {
            ij1Var2 = ij1Var;
        }
        if (ra3Var.R(i3 & 1, (4793491 & i3) != 4793490)) {
            ra3Var.W();
            if ((i & 1) == 0 || ra3Var.A()) {
                if ((i2 & 4) != 0) {
                    mo6VarB = vp6.b(7, ra3Var);
                    i3 &= -897;
                }
                if ((i2 & 32) != 0) {
                    l13Var2 = new l13(6.0f, 6.0f, 6.0f, 8.0f);
                    i3 &= -458753;
                }
            } else {
                ra3Var.U();
                if ((i2 & 4) != 0) {
                    i3 &= -897;
                }
                if ((i2 & 32) != 0) {
                    i3 &= -458753;
                }
            }
            ra3Var.q();
            int i6 = i3 << 9;
            b(x83Var2, xu9.g(9, ra3Var), lu4Var2, mo6VarB, j3, j4, l13Var2, nx4Var2, ij1Var2, ra3Var, (i3 & 14) | (i6 & 57344) | (i6 & 458752) | (i6 & 3670016) | (i6 & 29360128) | (i6 & 234881024) | (i6 & 1879048192), (i3 >> 21) & 14);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new n93() { // from class: p13
                @Override // defpackage.n93
                public final Object k(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    nz9.a(x83Var, lu4Var, mo6VarB, j, j2, l13Var2, nx4Var, ij1Var, (ra3) obj, hv9.j(i | 1), i2);
                    return mm7.a;
                }
            };
        }
    }

    public static final void b(final x83 x83Var, final hd7 hd7Var, final lu4 lu4Var, final mo6 mo6Var, final long j, final long j2, final l13 l13Var, final nx4 nx4Var, final ij1 ij1Var, ra3 ra3Var, final int i, final int i2) {
        int i3;
        long j3;
        int i4;
        nx4 nx4Var2;
        ra3Var.c0(121669932);
        if ((i & 6) == 0) {
            i3 = (ra3Var.h(x83Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= ra3Var.f(hd7Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= ra3Var.c(56.0f) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= ra3Var.c(56.0f) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= ra3Var.f(lu4Var) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i3 |= ra3Var.f(mo6Var) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND;
        }
        if ((1572864 & i) == 0) {
            i3 |= ra3Var.e(j) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            j3 = j2;
            i3 |= ra3Var.e(j3) ? 8388608 : 4194304;
        } else {
            j3 = j2;
        }
        if ((i & 100663296) == 0) {
            i3 |= ra3Var.f(l13Var) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i3 |= ra3Var.f(nx4Var) ? 536870912 : 268435456;
        }
        if ((i2 & 6) == 0) {
            i4 = i2 | (ra3Var.h(ij1Var) ? 4 : 2);
        } else {
            i4 = i2;
        }
        boolean z = true;
        if (ra3Var.R(i3 & 1, ((i3 & 306783379) == 306783378 && (i4 & 3) == 2) ? false : true)) {
            ra3Var.W();
            if ((i & 1) != 0 && !ra3Var.A()) {
                ra3Var.U();
            }
            ra3Var.q();
            Object obj = wk1.a;
            if (nx4Var == null) {
                ra3Var.a0(-282853233);
                Object objO = ra3Var.O();
                if (objO == obj) {
                    objO = hi0.e(ra3Var);
                }
                nx4Var2 = (nx4) objO;
                ra3Var.p(false);
            } else {
                ra3Var.a0(960706376);
                ra3Var.p(false);
                nx4Var2 = nx4Var;
            }
            Object objO2 = ra3Var.O();
            if (objO2 == obj) {
                objO2 = new sd2(22);
                ra3Var.k0(objO2);
            }
            lu4 lu4VarB = pk6.b(lu4Var, false, (z83) objO2);
            float f = l13Var.a;
            int i5 = i3 >> 21;
            int i6 = i5 & 112;
            boolean zF = ra3Var.f(nx4Var2);
            Object objO3 = ra3Var.O();
            if (zF || objO3 == obj) {
                objO3 = new o13(l13Var.a, l13Var.b, l13Var.d, l13Var.c);
                ra3Var.k0(objO3);
            }
            o13 o13Var = (o13) objO3;
            boolean zH = ra3Var.h(o13Var);
            if (((i6 ^ 48) <= 32 || !ra3Var.f(l13Var)) && (i5 & 48) != 32) {
                z = false;
            }
            boolean z2 = zH | z;
            Object objO4 = ra3Var.O();
            rp1 rp1Var = null;
            if (z2 || objO4 == obj) {
                objO4 = new jn2(o13Var, l13Var, rp1Var, 14);
                ra3Var.k0(objO4);
            }
            f79.c((n93) objO4, ra3Var, l13Var);
            boolean zF2 = ra3Var.f(nx4Var2) | ra3Var.h(o13Var);
            Object objO5 = ra3Var.O();
            if (zF2 || objO5 == obj) {
                objO5 = new cz1(nx4Var2, o13Var, rp1Var, 10);
                ra3Var.k0(objO5);
            }
            f79.c((n93) objO5, ra3Var, nx4Var2);
            int i7 = i3 >> 6;
            l57.b(x83Var, lu4VarB, false, mo6Var, j, j2, f, ((ch2) o13Var.e.c.V.getValue()).U, null, nx4Var2, i29.c(-1779603465, new qd(j3, hd7Var, ij1Var, 3), ra3Var), ra3Var, (i3 & 14) | (i7 & 7168) | (57344 & i7) | (i7 & 458752), 260);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new n93() { // from class: q13
                @Override // defpackage.n93
                public final Object k(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int iJ = hv9.j(i | 1);
                    int iJ2 = hv9.j(i2);
                    nz9.b(x83Var, hd7Var, lu4Var, mo6Var, j, j2, l13Var, nx4Var, ij1Var, (ra3) obj2, iJ, iJ2);
                    return mm7.a;
                }
            };
        }
    }

    public static final kt3 c() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.Save", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarI = j33.i(17.59f, 3.59f);
        bj5VarI.e(-0.38f, -0.38f, -0.89f, -0.59f, -1.42f, -0.59f);
        bj5VarI.h(5.0f, 3.0f);
        bj5VarI.e(-1.11f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        bj5VarI.o(14.0f);
        bj5VarI.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        bj5VarI.g(14.0f);
        bj5VarI.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        bj5VarI.h(21.0f, 7.83f);
        bj5VarI.e(0.0f, -0.53f, -0.21f, -1.04f, -0.59f, -1.41f);
        bj5VarI.i(-2.82f, -2.83f);
        bj5VarI.c();
        bj5VarI.j(12.0f, 19.0f);
        bj5VarI.e(-1.66f, 0.0f, -3.0f, -1.34f, -3.0f, -3.0f);
        bj5VarI.m(1.34f, -3.0f, 3.0f, -3.0f);
        bj5VarI.m(3.0f, 1.34f, 3.0f, 3.0f);
        bj5VarI.m(-1.34f, 3.0f, -3.0f, 3.0f);
        hi0.y(bj5VarI, 13.0f, 9.0f, 7.0f, 9.0f);
        bj5VarI.e(-1.1f, 0.0f, -2.0f, -0.9f, -2.0f, -2.0f);
        bj5VarI.m(0.9f, -2.0f, 2.0f, -2.0f);
        bj5VarI.g(6.0f);
        bj5VarI.e(1.1f, 0.0f, 2.0f, 0.9f, 2.0f, 2.0f);
        bj5VarI.m(-0.9f, 2.0f, -2.0f, 2.0f);
        bj5VarI.c();
        jt3.a(jt3Var, bj5VarI.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }
}
