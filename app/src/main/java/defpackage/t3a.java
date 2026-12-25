package defpackage;

import com.pryshedko.mtisland.utils.shizuku.ShadeBlockUserService;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class t3a {
    public static kt3 a;
    public static kt3 b;

    public static final void a(final lj ljVar, final boolean z, final ed0 ed0Var, final boolean z2, final x83 x83Var, final boolean z3, ra3 ra3Var, final int i) {
        int i2;
        boolean z4;
        boolean z5;
        ra3Var.c0(-214928035);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? ra3Var.f(ljVar) : ra3Var.h(ljVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            z4 = z;
            i2 |= ra3Var.g(z4) ? 32 : 16;
        } else {
            z4 = z;
        }
        if ((i & 384) == 0) {
            i2 |= (i & 512) == 0 ? ra3Var.f(ed0Var) : ra3Var.h(ed0Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= ra3Var.g(z2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= ra3Var.h(x83Var) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            z5 = z3;
            i2 |= ra3Var.g(z5) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND;
        } else {
            z5 = z3;
        }
        if (ra3Var.R(i2 & 1, (74899 & i2) != 74898)) {
            oy4 oy4VarN = a5a.n(x83Var, ra3Var);
            Boolean boolValueOf = Boolean.valueOf(z4);
            boolean zF = ((i2 & 14) == 4 || ((i2 & 8) != 0 && ra3Var.h(ljVar))) | ((i2 & 112) == 32) | ((i2 & 896) == 256 || ((i2 & 512) != 0 && ra3Var.h(ed0Var))) | ra3Var.f(oy4VarN) | ((i2 & 7168) == 2048) | ((i2 & 458752) == 131072);
            Object objO = ra3Var.O();
            if (zF || objO == wk1.a) {
                Object cs6Var = new cs6(z4, z2, ljVar, z5, ed0Var, oy4VarN, null);
                ra3Var.k0(cs6Var);
                objO = cs6Var;
            }
            f79.c((n93) objO, ra3Var, boolValueOf);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new n93() { // from class: bs6
                @Override // defpackage.n93
                public final Object k(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    t3a.a(ljVar, z, ed0Var, z2, x83Var, z3, (ra3) obj, hv9.j(i | 1));
                    return mm7.a;
                }
            };
        }
    }

    public static final void b(final x83 x83Var, final x83 x83Var2, final hp0 hp0Var, final boolean z, final x83 x83Var3, final boolean z2, ra3 ra3Var, final int i) {
        m16 m16VarT;
        n93 n93Var;
        boolean z3;
        lj ljVar;
        lj ljVar2;
        oy4 oy4Var;
        ra3 ra3Var2 = ra3Var;
        x83Var.getClass();
        x83Var2.getClass();
        ra3Var2.c0(622186310);
        int i2 = i | (ra3Var2.h(x83Var) ? 4 : 2) | (ra3Var2.h(x83Var2) ? 32 : 16) | (ra3Var2.f(hp0Var) ? 256 : 128) | (ra3Var2.g(z) ? 2048 : 1024) | (ra3Var2.g(z2) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND);
        if (ra3Var2.R(i2 & 1, (74899 & i2) != 74898)) {
            qx0 qx0Var = (qx0) ra3Var2.j(xq7.b);
            ed0 ed0Var = (ed0) ra3Var2.j(xq7.c);
            dc2 dc2Var = (dc2) ra3Var2.j(ol1.h);
            oy4 oy4VarC = a5a.c(qx0Var.C0, ra3Var2);
            oy4 oy4VarN = a5a.n(x83Var, ra3Var2);
            oy4 oy4VarN2 = a5a.n(x83Var2, ra3Var2);
            Object objO = ra3Var2.O();
            lo8 lo8Var = wk1.a;
            if (objO == lo8Var) {
                objO = a5a.e(new tn6(oy4VarN2, 3));
                ra3Var2.k0(objO);
            }
            qz6 qz6Var = (qz6) objO;
            zr6 zr6Var = (zr6) oy4VarC.getValue();
            boolean z4 = (zr6Var.a || zr6Var.b) && ((Boolean) qz6Var.getValue()).booleanValue();
            Object objO2 = ra3Var2.O();
            if (objO2 == lo8Var) {
                objO2 = pk4.a(0.0f);
                ra3Var2.k0(objO2);
            }
            lj ljVar3 = (lj) objO2;
            Object objO3 = ra3Var2.O();
            if (objO3 == lo8Var) {
                objO3 = pk4.a(0.0f);
                ra3Var2.k0(objO3);
            }
            lj ljVar4 = (lj) objO3;
            Object objO4 = ra3Var2.O();
            if (objO4 == lo8Var) {
                objO4 = a5a.k(null);
                ra3Var2.k0(objO4);
            }
            oy4 oy4Var2 = (oy4) objO4;
            Boolean boolValueOf = Boolean.valueOf(z4);
            boolean zG = ra3Var2.g(z4) | ra3Var2.h(ljVar3) | ra3Var2.h(ljVar4) | ra3Var2.f(oy4VarN);
            Object objO5 = ra3Var2.O();
            if (zG || objO5 == lo8Var) {
                z3 = z4;
                ljVar = ljVar4;
                objO5 = new rn0(z3, oy4Var2, ljVar3, ljVar, oy4VarN, (rp1) null);
                ljVar2 = ljVar3;
                oy4Var = oy4VarN;
                ra3Var2.k0(objO5);
            } else {
                z3 = z4;
                ljVar2 = ljVar3;
                ljVar = ljVar4;
                oy4Var = oy4VarN;
            }
            f79.c((n93) objO5, ra3Var2, boolValueOf);
            int i3 = (i2 & 458752) | (i2 & 7168) | 25096;
            lj ljVar5 = ljVar2;
            a(ljVar5, ((zr6) oy4VarC.getValue()).a && ((Boolean) qz6Var.getValue()).booleanValue(), ed0Var, z, x83Var3, z2, ra3Var2, i3);
            ra3Var2 = ra3Var;
            lj ljVar6 = ljVar;
            a(ljVar6, ((zr6) oy4VarC.getValue()).b && ((Boolean) qz6Var.getValue()).booleanValue(), ed0Var, z, x83Var3, z2, ra3Var2, i3);
            Object objO6 = ra3Var2.O();
            if (objO6 == lo8Var) {
                objO6 = a5a.e(new ga5(15, ljVar5, ljVar6));
                ra3Var2.k0(objO6);
            }
            qz6 qz6Var2 = (qz6) objO6;
            if (z3 || !((Boolean) qz6Var2.getValue()).booleanValue()) {
                float fC = dc2Var.C(1.75f);
                long j = hp0Var.h ? hp0Var.b : hp0Var.a;
                lu4 lu4VarC = nt6.c(iu4.b, 1.0f);
                boolean zF = ra3Var2.f(oy4Var);
                Object objO7 = ra3Var2.O();
                if (zF || objO7 == lo8Var) {
                    objO7 = new nh4(oy4Var2, oy4Var, 2);
                    ra3Var2.k0(objO7);
                }
                x83 x83Var4 = (x83) objO7;
                Object objO8 = ra3Var2.O();
                if (objO8 == lo8Var) {
                    objO8 = new cm6(8);
                    ra3Var2.k0(objO8);
                }
                lu4 lu4VarW = f58.w(lu4VarC, x83Var4, (x83) objO8);
                boolean zF2 = ra3Var2.f(oy4Var) | ra3Var2.h(ljVar5) | ra3Var2.h(ljVar6) | ra3Var2.e(j) | ra3Var2.c(fC) | ra3Var2.h(ed0Var);
                Object objO9 = ra3Var2.O();
                if (zF2 || objO9 == lo8Var) {
                    dn0 dn0Var = new dn0(oy4Var2, ljVar5, ljVar6, j, fC, ed0Var, oy4Var, 1);
                    ra3Var2.k0(dn0Var);
                    objO9 = dn0Var;
                }
                o70.a(d79.b(lu4VarW, (z83) objO9), ra3Var2, 0);
            } else {
                m16VarT = ra3Var2.t();
                if (m16VarT == null) {
                    return;
                }
                final int i4 = 0;
                n93Var = new n93(x83Var, x83Var2, hp0Var, z, x83Var3, z2, i, i4) { // from class: as6
                    public final /* synthetic */ int U;
                    public final /* synthetic */ x83 V;
                    public final /* synthetic */ x83 W;
                    public final /* synthetic */ hp0 X;
                    public final /* synthetic */ boolean Y;
                    public final /* synthetic */ x83 Z;
                    public final /* synthetic */ boolean a0;

                    {
                        this.U = i4;
                    }

                    @Override // defpackage.n93
                    public final Object k(Object obj, Object obj2) {
                        int i5 = this.U;
                        mm7 mm7Var = mm7.a;
                        switch (i5) {
                            case 0:
                                ((Integer) obj2).getClass();
                                int iJ = hv9.j(24577);
                                t3a.b(this.V, this.W, this.X, this.Y, this.Z, this.a0, (ra3) obj, iJ);
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                int iJ2 = hv9.j(24577);
                                t3a.b(this.V, this.W, this.X, this.Y, this.Z, this.a0, (ra3) obj, iJ2);
                                break;
                        }
                        return mm7Var;
                    }
                };
            }
            m16VarT.d = n93Var;
        }
        ra3Var2.U();
        m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            final int i5 = 1;
            n93Var = new n93(x83Var, x83Var2, hp0Var, z, x83Var3, z2, i, i5) { // from class: as6
                public final /* synthetic */ int U;
                public final /* synthetic */ x83 V;
                public final /* synthetic */ x83 W;
                public final /* synthetic */ hp0 X;
                public final /* synthetic */ boolean Y;
                public final /* synthetic */ x83 Z;
                public final /* synthetic */ boolean a0;

                {
                    this.U = i5;
                }

                @Override // defpackage.n93
                public final Object k(Object obj, Object obj2) {
                    int i6 = this.U;
                    mm7 mm7Var = mm7.a;
                    switch (i6) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int iJ = hv9.j(24577);
                            t3a.b(this.V, this.W, this.X, this.Y, this.Z, this.a0, (ra3) obj, iJ);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int iJ2 = hv9.j(24577);
                            t3a.b(this.V, this.W, this.X, this.Y, this.Z, this.a0, (ra3) obj, iJ2);
                            break;
                    }
                    return mm7Var;
                }
            };
            m16VarT.d = n93Var;
        }
    }

    public static final void c(lj2 lj2Var, float f, float f2, rs1 rs1Var, float f3, boolean z, long j, a37 a37Var, boolean z2, float f4) {
        float fB;
        float f5;
        if (f4 <= 0.0f) {
            return;
        }
        float fE = q58.e(-f, (f / 2.0f) + (0.13f * f2), f4);
        float f6 = fE * 2.0f;
        float f7 = rs1Var.c + f6;
        float f8 = rs1Var.d + f6;
        if (f7 <= 0.0f || f8 <= 0.0f) {
            return;
        }
        float fMin = Math.min(f7, f8) / 2.0f;
        float fB2 = xu9.b(rs1Var.e + fE, 0.0f, fMin);
        zf zfVarB = e3a.b((((long) Float.floatToRawIntBits(rs1Var.b - fE)) & 4294967295L) | (((long) Float.floatToRawIntBits(rs1Var.a - fE)) << 32), (((long) Float.floatToRawIntBits(f7)) << 32) | (((long) Float.floatToRawIntBits(f8)) & 4294967295L), fB2, f3);
        if (fB2 > 0.0f) {
            fB = xu9.b(f3, 0.0f, 1.0f);
            float f9 = (fMin / fB2) - 1.0f;
            if (f9 < 0.0f) {
                f9 = 0.0f;
            }
            if (fB > f9) {
                fB = f9;
            }
        } else {
            fB = 0.0f;
        }
        ag agVarD = k2a.d();
        agVarD.b(zfVarB, false);
        float length = agVarD.a.getLength();
        float f10 = (fB + 1.0f) * fB2 * 2.0f;
        float f11 = f7 - f10;
        float f12 = f8 - f10;
        float f13 = ((length - (f11 * 2.0f)) - (f12 * 2.0f)) / 4.0f;
        if (z && z2) {
            f5 = f11 / 2.0f;
        } else if (z) {
            f5 = (f11 / 2.0f) + f11 + f13 + f12 + f13;
        } else {
            f5 = z2 ? (length - f13) - (f12 / 2.0f) : f11 + f13 + (f12 / 2.0f);
        }
        float fE2 = q58.e(0.6f, 1.0f, xu9.b(f4, 0.0f, 1.0f)) * 25.0f;
        if (!z) {
            f7 = f8;
        }
        float radians = (f7 / 2.0f) * ((float) Math.toRadians(fE2));
        zf zfVarA = bg.a();
        float f14 = f5 - radians;
        if (f14 < 0.0f) {
            agVarD.a(f14 + length, length, zfVarA, true);
            agVarD.a(0.0f, f5 + radians, zfVarA, false);
        } else {
            agVarD.a(f14, f5 + radians, zfVarA, true);
        }
        lj2.G0(lj2Var, zfVarA, j, xu9.b(f4 / 0.25f, 0.0f, 1.0f), a37Var, 48);
    }

    public static final kt3 d() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.ArrowForward", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarW = j33.w(12.0f, 4.0f, -1.41f, 1.41f);
        bj5VarW.h(16.17f, 11.0f);
        bj5VarW.f(4.0f);
        bj5VarW.o(2.0f);
        bj5VarW.g(12.17f);
        bj5VarW.i(-5.58f, 5.59f);
        bj5VarW.h(12.0f, 20.0f);
        j33.t(bj5VarW, 8.0f, -8.0f, -8.0f, -8.0f);
        jt3.a(jt3Var, bj5VarW.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }

    public static final kt3 e() {
        kt3 kt3Var = b;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.Home", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5Var = new bj5(0);
        bj5Var.j(12.0f, 5.69f);
        bj5Var.i(5.0f, 4.5f);
        bj5Var.n(18.0f);
        bj5Var.g(-2.0f);
        bj5Var.o(-6.0f);
        bj5Var.f(9.0f);
        bj5Var.o(6.0f);
        bj5Var.f(7.0f);
        bj5Var.o(-7.81f);
        bj5Var.i(5.0f, -4.5f);
        bj5Var.j(12.0f, 3.0f);
        uq1.B(bj5Var, 2.0f, 12.0f, 3.0f, 8.0f);
        bj5Var.g(6.0f);
        bj5Var.o(-6.0f);
        bj5Var.g(2.0f);
        bj5Var.o(6.0f);
        bj5Var.g(6.0f);
        bj5Var.o(-8.0f);
        bj5Var.g(3.0f);
        bj5Var.h(12.0f, 3.0f);
        bj5Var.c();
        jt3.a(jt3Var, bj5Var.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        b = kt3VarB;
        return kt3VarB;
    }
}
