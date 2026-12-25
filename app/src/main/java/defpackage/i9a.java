package defpackage;

import com.pryshedko.mtisland.utils.shizuku.ShadeBlockUserService;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class i9a {
    public static kt3 a;

    /* JADX WARN: Code duplicated, block: B:240:0x0375 A[PHI: r11
      0x0375: PHI (r11v68 int) = (r11v63 int), (r11v69 int) binds: [B:239:0x0373, B:235:0x036c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:247:0x038f  */
    /* JADX WARN: Code duplicated, block: B:250:0x03aa  */
    /* JADX WARN: Code duplicated, block: B:251:0x03ad  */
    /* JADX WARN: Code duplicated, block: B:263:0x03cd  */
    /* JADX WARN: Code duplicated, block: B:266:0x03dd  */
    /* JADX WARN: Code duplicated, block: B:267:0x03e0  */
    /* JADX WARN: Code duplicated, block: B:270:0x03e7  */
    /* JADX WARN: Code duplicated, block: B:271:0x03ea  */
    /* JADX WARN: Code duplicated, block: B:277:0x03f8  */
    /* JADX WARN: Code duplicated, block: B:280:0x0416  */
    /* JADX WARN: Code duplicated, block: B:281:0x0419  */
    /* JADX WARN: Code duplicated, block: B:285:0x0431  */
    /* JADX WARN: Code duplicated, block: B:288:0x043f  */
    /* JADX WARN: Code duplicated, block: B:307:0x0484  */
    /* JADX WARN: Code duplicated, block: B:309:0x0499  */
    /* JADX WARN: Code duplicated, block: B:312:0x04ba  */
    /* JADX WARN: Code duplicated, block: B:313:0x04bd  */
    /* JADX WARN: Code duplicated, block: B:315:0x04c0  */
    /* JADX WARN: Code duplicated, block: B:316:0x04d0  */
    public static final void a(lu4 lu4Var, ug5 ug5Var, final wf5 wf5Var, final vd5 vd5Var, xv6 xv6Var, final boolean z, final ie ieVar, int i, final float f, final zf5 zf5Var, y15 y15Var, final z83 z83Var, final z20 z20Var, final a30 a30Var, final g68 g68Var, final ij1 ij1Var, ra3 ra3Var, final int i2, final int i3) {
        int i4;
        int i5;
        g68 g68Var2;
        lu4 lu4Var2;
        y15 y15Var2;
        xv6 xv6Var2;
        int i6;
        ug5 ug5Var2;
        boolean z2;
        boolean zF;
        Object objO;
        ra3 ra3Var2;
        gr1 gr1Var;
        int i7;
        vd5 vd5Var2;
        vd5 vd5Var3;
        boolean z3;
        boolean zG;
        Object objO2;
        boolean z4;
        boolean z5;
        boolean z6;
        Object objO3;
        m80 m80Var;
        d64 d64Var;
        boolean z7;
        boolean zF2;
        Object objO4;
        iu4 iu4Var;
        lu4 lu4VarC;
        lu4 lu4VarC2;
        boolean z8;
        lu4 lu4VarC3;
        boolean z9;
        Object objO5;
        ra3Var.c0(-572816025);
        if ((i2 & 6) == 0) {
            i4 = i2 | (ra3Var.f(lu4Var) ? 4 : 2);
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= ra3Var.f(ug5Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= ra3Var.f(wf5Var) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= ra3Var.g(false) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i4 |= ra3Var.d(vd5Var.ordinal()) ? 16384 : 8192;
        }
        int i8 = i2 & 196608;
        int i9 = ShadeBlockUserService.DISABLE_EXPAND;
        if (i8 == 0) {
            i4 |= ra3Var.f(xv6Var) ? 131072 : 65536;
        }
        if ((i2 & 1572864) == 0) {
            i4 |= ra3Var.g(z) ? 1048576 : 524288;
        }
        if ((i2 & 12582912) == 0) {
            i4 |= ra3Var.f(ieVar) ? 8388608 : 4194304;
        }
        if ((i2 & 100663296) == 0) {
            i4 |= ra3Var.d(i) ? 67108864 : 33554432;
        }
        if ((i2 & 805306368) == 0) {
            i4 |= ra3Var.c(f) ? 536870912 : 268435456;
        }
        if ((i3 & 6) == 0) {
            i5 = i3 | (ra3Var.f(zf5Var) ? 4 : 2);
        } else {
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            i5 |= ra3Var.h(y15Var) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i5 |= ra3Var.h(z83Var) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i5 |= ra3Var.f(z20Var) ? 2048 : 1024;
        }
        if ((i3 & 24576) == 0) {
            i5 |= ra3Var.f(a30Var) ? 16384 : 8192;
        }
        if ((i3 & 196608) == 0) {
            g68Var2 = g68Var;
            if (ra3Var.f(g68Var2)) {
                i9 = 131072;
            }
            i5 |= i9;
        } else {
            g68Var2 = g68Var;
        }
        if ((i3 & 1572864) == 0) {
            i5 |= ra3Var.h(ij1Var) ? 1048576 : 524288;
        }
        int i10 = i5;
        if (ra3Var.R(i4 & 1, ((i4 & 306783379) == 306783378 && (599187 & i10) == 599186) ? false : true)) {
            if (i < 0) {
                yv3.a("beyondViewportPageCount should be greater than or equal to 0, you selected " + i);
            }
            int i11 = i4 & 112;
            boolean z10 = i11 == 32;
            Object objO6 = ra3Var.O();
            lo8 lo8Var = wk1.a;
            if (z10 || objO6 == lo8Var) {
                objO6 = new nq0(ug5Var, 3);
                ra3Var.k0(objO6);
            }
            x83 x83Var = (x83) objO6;
            int i12 = i4 >> 3;
            int i13 = i12 & 14;
            int i14 = i10 >> 15;
            int i15 = i13 | (i14 & 112) | (i10 & 896);
            oy4 oy4VarN = a5a.n(ij1Var, ra3Var);
            oy4 oy4VarN2 = a5a.n(z83Var, ra3Var);
            boolean zF3 = ((((i15 & 14) ^ 6) > 4 && ra3Var.f(ug5Var)) || (i15 & 6) == 4) | ra3Var.f(oy4VarN) | ra3Var.f(oy4VarN2) | ra3Var.f(x83Var);
            Object objO7 = ra3Var.O();
            if (zF3 || objO7 == lo8Var) {
                hu4 hu4Var = hu4.a0;
                objO7 = new r84(0, 0, qz6.class, a5a.f(new zy2(14, a5a.f(new e5(19, (Object) oy4VarN, (Object) oy4VarN2, (Object) x83Var), hu4Var), ug5Var), hu4Var), "value", "getValue()Ljava/lang/Object;");
                ra3Var.k0(objO7);
            }
            r84 r84Var = (r84) objO7;
            Object objO8 = ra3Var.O();
            if (objO8 == lo8Var) {
                objO8 = f79.j(ra3Var);
                ra3Var.k0(objO8);
            }
            gr1 gr1Var2 = (gr1) objO8;
            boolean z11 = i11 == 32;
            Object objO9 = ra3Var.O();
            if (z11 || objO9 == lo8Var) {
                objO9 = new nq0(ug5Var, 4);
                ra3Var.k0(objO9);
            }
            x83 x83Var2 = (x83) objO9;
            int i16 = i4 >> 9;
            int i17 = (i4 & 65520) | (i16 & 458752) | (i16 & 3670016) | ((i10 << 21) & 29360128);
            int i18 = i10 << 15;
            int i19 = i17 | (i18 & 234881024) | (i18 & 1879048192);
            boolean zF4 = ((((i19 & 896) ^ 384) > 256 && ra3Var.f(wf5Var)) || (i19 & 384) == 256) | ((((i19 & 112) ^ 48) > 32 && ra3Var.f(ug5Var)) || (i19 & 48) == 32) | ((((i19 & 7168) ^ 3072) > 2048 && ra3Var.g(false)) || (i19 & 3072) == 2048) | ((((57344 & i19) ^ 24576) > 16384 && ra3Var.d(vd5Var.ordinal())) || (i19 & 24576) == 16384) | ((((i19 & 234881024) ^ 100663296) > 67108864 && ra3Var.f(z20Var)) || (i19 & 100663296) == 67108864) | ((((i19 & 1879048192) ^ 805306368) > 536870912 && ra3Var.f(a30Var)) || (i19 & 805306368) == 536870912) | ((((i19 & 3670016) ^ 1572864) > 1048576 && ra3Var.c(f)) || (i19 & 1572864) == 1048576) | ((((i19 & 29360128) ^ 12582912) > 8388608 && ra3Var.f(zf5Var)) || (i19 & 12582912) == 8388608) | ((((i14 & 14) ^ 6) > 4 && ra3Var.f(g68Var2)) || (i14 & 6) == 4) | ra3Var.f(x83Var2);
            if (((i19 & 458752) ^ 196608) > 131072) {
                i6 = i;
                if (ra3Var.d(i6)) {
                    z2 = true;
                }
                zF = z2 | zF4 | ra3Var.f(gr1Var2);
                objO = ra3Var.O();
                if (!zF || objO == lo8Var) {
                    ra3Var2 = ra3Var;
                    int i20 = i6;
                    gr1Var = gr1Var2;
                    i7 = 4;
                    vd5Var2 = vd5Var;
                    objO = new kg5(ug5Var, vd5Var2, wf5Var, f, zf5Var, r84Var, x83Var2, a30Var, z20Var, i20, g68Var2, gr1Var);
                    i6 = i20;
                    ra3Var2.k0(objO);
                } else {
                    vd5Var2 = vd5Var;
                    gr1Var = gr1Var2;
                    ra3Var2 = ra3Var;
                    i7 = 4;
                }
                m84 m84Var = (m84) objO;
                vd5Var3 = vd5.U;
                if (vd5Var2 == vd5Var3) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                zG = (((i13 ^ 6) <= i7 && ra3Var2.f(ug5Var)) || (i12 & 6) == i7) | ra3Var2.g(z3);
                objO2 = ra3Var2.O();
                if (zG || objO2 == lo8Var) {
                    objO2 = new b94(ug5Var, z3);
                    ra3Var2.k0(objO2);
                }
                a94 a94Var = (a94) objO2;
                if (i11 == 32) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if ((i4 & 458752) == 131072) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                z6 = z4 | z5;
                objO3 = ra3Var2.O();
                if (!z6 || objO3 == lo8Var) {
                    xv6Var2 = xv6Var;
                    objO3 = new yg5(xv6Var2, ug5Var);
                    ra3Var2.k0(objO3);
                } else {
                    xv6Var2 = xv6Var;
                }
                yg5 yg5Var = (yg5) objO3;
                m80Var = (m80) ra3Var2.j(o80.a);
                d64Var = (d64) ra3Var2.j(ol1.n);
                if (i11 == 32) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                zF2 = z7 | ra3Var2.f(m80Var) | ra3Var2.d(d64Var.ordinal());
                objO4 = ra3Var2.O();
                if (zF2 || objO4 == lo8Var) {
                    objO4 = new bg5(ug5Var, m80Var, d64Var);
                    ra3Var2.k0(objO4);
                }
                bg5 bg5Var = (bg5) objO4;
                iu4Var = iu4.b;
                if (z) {
                    ra3Var2.a0(-853734429);
                    int i21 = i13 | ((i4 >> 21) & 112);
                    z9 = ((((i21 & 14) ^ 6) <= 4 && ra3Var2.f(ug5Var)) || (i21 & 6) == 4) | ((((i21 & 112) ^ 48) <= 32 && ra3Var2.d(i6)) || (i21 & 48) == 32);
                    objO5 = ra3Var2.O();
                    if (z9 || objO5 == lo8Var) {
                        objO5 = new ag5(ug5Var, i6);
                        ra3Var2.k0(objO5);
                    }
                    lu4VarC = ja9.c((ag5) objO5, ug5Var.v, vd5Var2);
                    ra3Var2.p(false);
                } else {
                    ra3Var2.a0(-853304645);
                    ra3Var2.p(false);
                    lu4VarC = iu4Var;
                }
                lu4Var2 = lu4Var;
                lu4VarC2 = ra9.c(lu4Var2.c(ug5Var.y).c(ug5Var.w), r84Var, a94Var, vd5Var2, z);
                if (vd5Var2 == vd5Var3) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (z) {
                    lu4VarC3 = lu4VarC2.c(pk6.b(iu4Var, false, new y41(z8, ug5Var, gr1Var, 3)));
                } else {
                    lu4VarC3 = lu4VarC2.c(iu4Var);
                }
                lu4 lu4VarC4 = jm9.c(lu4VarC3.c(lu4VarC), ug5Var, vd5Var, ieVar, z, yg5Var, ug5Var.p, bg5Var);
                ug5Var2 = ug5Var;
                y15Var2 = y15Var;
                h9a.a(r84Var, kc9.g(lu4VarC4.c(h67.a(iu4Var, ug5Var2, new he(5, ug5Var2))), y15Var2, null), ug5Var2.t, m84Var, ra3Var, 0);
            } else {
                i6 = i;
            }
            if ((i19 & 196608) == 131072) {
                z2 = true;
            } else {
                z2 = false;
            }
            zF = z2 | zF4 | ra3Var.f(gr1Var2);
            objO = ra3Var.O();
            if (zF) {
                ra3Var2 = ra3Var;
                int i22 = i6;
                gr1Var = gr1Var2;
                i7 = 4;
                vd5Var2 = vd5Var;
                objO = new kg5(ug5Var, vd5Var2, wf5Var, f, zf5Var, r84Var, x83Var2, a30Var, z20Var, i22, g68Var2, gr1Var);
                i6 = i22;
                ra3Var2.k0(objO);
            } else {
                ra3Var2 = ra3Var;
                int i23 = i6;
                gr1Var = gr1Var2;
                i7 = 4;
                vd5Var2 = vd5Var;
                objO = new kg5(ug5Var, vd5Var2, wf5Var, f, zf5Var, r84Var, x83Var2, a30Var, z20Var, i23, g68Var2, gr1Var);
                i6 = i23;
                ra3Var2.k0(objO);
            }
            m84 m84Var2 = (m84) objO;
            vd5Var3 = vd5.U;
            if (vd5Var2 == vd5Var3) {
                z3 = true;
            } else {
                z3 = false;
            }
            zG = (((i13 ^ 6) <= i7 && ra3Var2.f(ug5Var)) || (i12 & 6) == i7) | ra3Var2.g(z3);
            objO2 = ra3Var2.O();
            if (zG) {
                objO2 = new b94(ug5Var, z3);
                ra3Var2.k0(objO2);
            } else {
                objO2 = new b94(ug5Var, z3);
                ra3Var2.k0(objO2);
            }
            a94 a94Var2 = (a94) objO2;
            if (i11 == 32) {
                z4 = true;
            } else {
                z4 = false;
            }
            if ((i4 & 458752) == 131072) {
                z5 = true;
            } else {
                z5 = false;
            }
            z6 = z4 | z5;
            objO3 = ra3Var2.O();
            if (z6) {
                xv6Var2 = xv6Var;
                objO3 = new yg5(xv6Var2, ug5Var);
                ra3Var2.k0(objO3);
            } else {
                xv6Var2 = xv6Var;
                objO3 = new yg5(xv6Var2, ug5Var);
                ra3Var2.k0(objO3);
            }
            yg5 yg5Var2 = (yg5) objO3;
            m80Var = (m80) ra3Var2.j(o80.a);
            d64Var = (d64) ra3Var2.j(ol1.n);
            if (i11 == 32) {
                z7 = true;
            } else {
                z7 = false;
            }
            zF2 = z7 | ra3Var2.f(m80Var) | ra3Var2.d(d64Var.ordinal());
            objO4 = ra3Var2.O();
            if (zF2) {
                objO4 = new bg5(ug5Var, m80Var, d64Var);
                ra3Var2.k0(objO4);
            } else {
                objO4 = new bg5(ug5Var, m80Var, d64Var);
                ra3Var2.k0(objO4);
            }
            bg5 bg5Var2 = (bg5) objO4;
            iu4Var = iu4.b;
            if (z) {
                ra3Var2.a0(-853734429);
                int i24 = i13 | ((i4 >> 21) & 112);
                z9 = ((((i24 & 14) ^ 6) <= 4 && ra3Var2.f(ug5Var)) || (i24 & 6) == 4) | ((((i24 & 112) ^ 48) <= 32 && ra3Var2.d(i6)) || (i24 & 48) == 32);
                objO5 = ra3Var2.O();
                if (z9) {
                    objO5 = new ag5(ug5Var, i6);
                    ra3Var2.k0(objO5);
                } else {
                    objO5 = new ag5(ug5Var, i6);
                    ra3Var2.k0(objO5);
                }
                lu4VarC = ja9.c((ag5) objO5, ug5Var.v, vd5Var2);
                ra3Var2.p(false);
            } else {
                ra3Var2.a0(-853304645);
                ra3Var2.p(false);
                lu4VarC = iu4Var;
            }
            lu4Var2 = lu4Var;
            lu4VarC2 = ra9.c(lu4Var2.c(ug5Var.y).c(ug5Var.w), r84Var, a94Var2, vd5Var2, z);
            if (vd5Var2 == vd5Var3) {
                z8 = true;
            } else {
                z8 = false;
            }
            if (z) {
                lu4VarC3 = lu4VarC2.c(pk6.b(iu4Var, false, new y41(z8, ug5Var, gr1Var, 3)));
            } else {
                lu4VarC3 = lu4VarC2.c(iu4Var);
            }
            lu4 lu4VarC5 = jm9.c(lu4VarC3.c(lu4VarC), ug5Var, vd5Var, ieVar, z, yg5Var2, ug5Var.p, bg5Var2);
            ug5Var2 = ug5Var;
            y15Var2 = y15Var;
            h9a.a(r84Var, kc9.g(lu4VarC5.c(h67.a(iu4Var, ug5Var2, new he(5, ug5Var2))), y15Var2, null), ug5Var2.t, m84Var2, ra3Var, 0);
        } else {
            lu4Var2 = lu4Var;
            y15Var2 = y15Var;
            xv6Var2 = xv6Var;
            i6 = i;
            ug5Var2 = ug5Var;
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            final ug5 ug5Var3 = ug5Var2;
            final int i25 = i6;
            final xv6 xv6Var3 = xv6Var2;
            final lu4 lu4Var3 = lu4Var2;
            final y15 y15Var3 = y15Var2;
            m16VarT.d = new n93() { // from class: q84
                @Override // defpackage.n93
                public final Object k(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iJ = hv9.j(i2 | 1);
                    int iJ2 = hv9.j(i3);
                    i9a.a(lu4Var3, ug5Var3, wf5Var, vd5Var, xv6Var3, z, ieVar, i25, f, zf5Var, y15Var3, z83Var, z20Var, a30Var, g68Var, ij1Var, (ra3) obj, iJ, iJ2);
                    return mm7.a;
                }
            };
        }
    }

    public static final int b(float f) {
        return Math.round((float) Math.ceil(f));
    }

    public static final kt3 c() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.Call", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarI = j33.i(6.54f, 5.0f);
        bj5VarI.e(0.06f, 0.89f, 0.21f, 1.76f, 0.45f, 2.59f);
        bj5VarI.i(-1.2f, 1.2f);
        bj5VarI.e(-0.41f, -1.2f, -0.67f, -2.47f, -0.76f, -3.79f);
        bj5VarI.g(1.51f);
        bj5VarI.k(9.86f, 12.02f);
        bj5VarI.e(0.85f, 0.24f, 1.72f, 0.39f, 2.6f, 0.45f);
        bj5VarI.o(1.49f);
        bj5VarI.e(-1.32f, -0.09f, -2.59f, -0.35f, -3.8f, -0.75f);
        bj5VarI.i(1.2f, -1.19f);
        bj5VarI.j(7.5f, 3.0f);
        bj5VarI.f(4.0f);
        bj5VarI.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        bj5VarI.e(0.0f, 9.39f, 7.61f, 17.0f, 17.0f, 17.0f);
        bj5VarI.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        bj5VarI.o(-3.49f);
        bj5VarI.e(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        bj5VarI.e(-1.24f, 0.0f, -2.45f, -0.2f, -3.57f, -0.57f);
        bj5VarI.e(-0.1f, -0.04f, -0.21f, -0.05f, -0.31f, -0.05f);
        bj5VarI.e(-0.26f, 0.0f, -0.51f, 0.1f, -0.71f, 0.29f);
        bj5VarI.i(-2.2f, 2.2f);
        bj5VarI.e(-2.83f, -1.45f, -5.15f, -3.76f, -6.59f, -6.59f);
        bj5VarI.i(2.2f, -2.2f);
        bj5VarI.e(0.28f, -0.28f, 0.36f, -0.67f, 0.25f, -1.02f);
        bj5VarI.d(8.7f, 6.45f, 8.5f, 5.25f, 8.5f, 4.0f);
        bj5VarI.e(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        bj5VarI.c();
        jt3.a(jt3Var, bj5VarI.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }
}
