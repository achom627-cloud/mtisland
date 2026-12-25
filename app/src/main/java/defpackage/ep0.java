package defpackage;

import com.pryshedko.mtisland.utils.shizuku.ShadeBlockUserService;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ep0 implements jb3 {
    public static final ep0 a;
    private static final rl6 descriptor;

    static {
        ep0 ep0Var = new ep0();
        a = ep0Var;
        aq5 aq5Var = new aq5("com.pryshedko.mtisland.service.CapsuleCardSettings", ep0Var, 18);
        aq5Var.l("cardColorCombinationId", true);
        aq5Var.l("cardColorCombinationIsDefault", true);
        aq5Var.l("cardTransparency", true);
        aq5Var.l("outline", true);
        aq5Var.l("outlineWidth", true);
        aq5Var.l("outlineColorCombinationId", true);
        aq5Var.l("outlineColorCombinationIsDefault", true);
        aq5Var.l("outlineTransparency", true);
        aq5Var.l("ripple", true);
        aq5Var.l("rippleColorCombinationId", true);
        aq5Var.l("rippleColorCombinationIsDefault", true);
        aq5Var.l("rippleTransparency", true);
        aq5Var.l("rippleStyle", true);
        aq5Var.l("softLight", true);
        aq5Var.l("shadow", true);
        aq5Var.l("bouncyEffect", true);
        aq5Var.l("gradient", true);
        aq5Var.l("grain", true);
        descriptor = aq5Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.jb3
    public final p34[] a() {
        m74[] m74VarArr = gp0.s;
        ug4 ug4Var = ug4.a;
        p50 p50Var = p50.a;
        h13 h13Var = h13.a;
        return new p34[]{ug4Var, p50Var, h13Var, p50Var, h13Var, ug4Var, p50Var, h13Var, p50Var, ug4Var, p50Var, h13Var, m74VarArr[12].getValue(), p50Var, p50Var, p50Var, p50Var, p50Var};
    }

    @Override // defpackage.p34
    public final Object b(v82 v82Var) {
        int i;
        rl6 rl6Var = descriptor;
        bl1 bl1VarA = v82Var.A(rl6Var);
        m74[] m74VarArr = gp0.s;
        w76 w76Var = null;
        int i2 = 0;
        boolean zR = false;
        boolean zR2 = false;
        boolean zR3 = false;
        boolean zR4 = false;
        boolean zR5 = false;
        boolean zR6 = false;
        boolean zR7 = false;
        boolean zR8 = false;
        boolean zR9 = false;
        boolean zR10 = false;
        long jZ = 0;
        long jZ2 = 0;
        long jZ3 = 0;
        float fG = 0.0f;
        float fG2 = 0.0f;
        float fG3 = 0.0f;
        float fG4 = 0.0f;
        boolean z = true;
        while (z) {
            int i3 = bl1VarA.i(rl6Var);
            switch (i3) {
                case -1:
                    z = false;
                    continue;
                case 0:
                    jZ = bl1VarA.z(rl6Var, 0);
                    i2 |= 1;
                    continue;
                case 1:
                    zR = bl1VarA.r(rl6Var, 1);
                    i2 |= 2;
                    continue;
                case 2:
                    fG = bl1VarA.g(rl6Var, 2);
                    i2 |= 4;
                    continue;
                case 3:
                    zR2 = bl1VarA.r(rl6Var, 3);
                    i2 |= 8;
                    continue;
                case 4:
                    fG2 = bl1VarA.g(rl6Var, 4);
                    i2 |= 16;
                    continue;
                case 5:
                    jZ2 = bl1VarA.z(rl6Var, 5);
                    i2 |= 32;
                    continue;
                case 6:
                    zR3 = bl1VarA.r(rl6Var, 6);
                    i2 |= 64;
                    continue;
                case 7:
                    fG3 = bl1VarA.g(rl6Var, 7);
                    i2 |= 128;
                    continue;
                case 8:
                    zR4 = bl1VarA.r(rl6Var, 8);
                    i2 |= 256;
                    continue;
                case 9:
                    jZ3 = bl1VarA.z(rl6Var, 9);
                    i2 |= 512;
                    continue;
                case 10:
                    zR5 = bl1VarA.r(rl6Var, 10);
                    i2 |= 1024;
                    continue;
                case 11:
                    fG4 = bl1VarA.g(rl6Var, 11);
                    i2 |= 2048;
                    continue;
                case 12:
                    w76Var = (w76) bl1VarA.u(rl6Var, 12, (p34) m74VarArr[12].getValue(), w76Var);
                    i2 |= 4096;
                    continue;
                case 13:
                    zR6 = bl1VarA.r(rl6Var, 13);
                    i2 |= 8192;
                    continue;
                case 14:
                    zR7 = bl1VarA.r(rl6Var, 14);
                    i2 |= 16384;
                    continue;
                case 15:
                    zR8 = bl1VarA.r(rl6Var, 15);
                    i = 32768;
                    break;
                case 16:
                    zR9 = bl1VarA.r(rl6Var, 16);
                    i = ShadeBlockUserService.DISABLE_EXPAND;
                    break;
                case 17:
                    zR10 = bl1VarA.r(rl6Var, 17);
                    i = 131072;
                    break;
                default:
                    throw new um7(i3);
            }
            i2 |= i;
        }
        bl1VarA.p(rl6Var);
        return new gp0(i2, jZ, zR, fG, zR2, fG2, jZ2, zR3, fG3, zR4, jZ3, zR5, fG4, w76Var, zR6, zR7, zR8, zR9, zR10);
    }

    @Override // defpackage.p34
    public final rl6 c() {
        return descriptor;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0179 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:103:0x017b  */
    /* JADX WARN: Code duplicated, block: B:68:0x0101  */
    /* JADX WARN: Code duplicated, block: B:69:0x0104  */
    /* JADX WARN: Code duplicated, block: B:74:0x011a  */
    /* JADX WARN: Code duplicated, block: B:75:0x011d  */
    /* JADX WARN: Code duplicated, block: B:81:0x0137 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:82:0x0139  */
    /* JADX WARN: Code duplicated, block: B:86:0x0147 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:87:0x0149  */
    /* JADX WARN: Code duplicated, block: B:90:0x0156  */
    /* JADX WARN: Code duplicated, block: B:91:0x0159  */
    /* JADX WARN: Code duplicated, block: B:97:0x0169 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:98:0x016b  */
    @Override // defpackage.p34
    public final void d(e27 e27Var, Object obj) {
        boolean z;
        float f;
        w76 w76Var;
        boolean z2;
        gp0 gp0Var = (gp0) obj;
        gp0Var.getClass();
        boolean z3 = gp0Var.r;
        boolean z4 = gp0Var.q;
        boolean z5 = gp0Var.p;
        boolean z6 = gp0Var.o;
        boolean z7 = gp0Var.n;
        w76 w76Var2 = gp0Var.m;
        float f2 = gp0Var.l;
        boolean z8 = gp0Var.k;
        long j = gp0Var.j;
        boolean z9 = gp0Var.i;
        float f3 = gp0Var.h;
        boolean z10 = gp0Var.g;
        long j2 = gp0Var.f;
        float f4 = gp0Var.e;
        boolean z11 = gp0Var.d;
        float f5 = gp0Var.c;
        boolean z12 = gp0Var.b;
        long j3 = gp0Var.a;
        rl6 rl6Var = descriptor;
        e27 e27VarA = e27Var.a(rl6Var);
        m74[] m74VarArr = gp0.s;
        if (e27VarA.x(rl6Var) || j3 != 0) {
            e27VarA.o(rl6Var, 0, j3);
        }
        if (e27VarA.x(rl6Var) || !z12) {
            e27VarA.c(rl6Var, 1, z12);
        }
        if (e27VarA.x(rl6Var) || Float.compare(f5, 0.0f) != 0) {
            e27VarA.i(rl6Var, 2, f5);
        }
        if (e27VarA.x(rl6Var) || z11) {
            e27VarA.c(rl6Var, 3, z11);
        }
        if (e27VarA.x(rl6Var) || Float.compare(f4, 1.0f) != 0) {
            e27VarA.i(rl6Var, 4, f4);
        }
        if (e27VarA.x(rl6Var) || j2 != 7) {
            e27VarA.o(rl6Var, 5, j2);
        }
        if (e27VarA.x(rl6Var) || !z10) {
            e27VarA.c(rl6Var, 6, z10);
        }
        if (e27VarA.x(rl6Var) || Float.compare(f3, 0.7f) != 0) {
            e27VarA.i(rl6Var, 7, f3);
        }
        if (e27VarA.x(rl6Var) || !z9) {
            e27VarA.c(rl6Var, 8, z9);
        }
        if (e27VarA.x(rl6Var) || j != 7) {
            e27VarA.o(rl6Var, 9, j);
        }
        if (!e27VarA.x(rl6Var)) {
            z = z8;
            if (!z) {
            }
            if (e27VarA.x(rl6Var)) {
                f = f2;
                if (Float.compare(f, 0.2f) != 0) {
                }
                if (e27VarA.x(rl6Var)) {
                    w76Var = w76Var2;
                    if (w76Var != w76.V) {
                    }
                    if (e27VarA.x(rl6Var) || z7) {
                        e27VarA.c(rl6Var, 13, z7);
                    }
                    if (e27VarA.x(rl6Var) || z6) {
                        e27VarA.c(rl6Var, 14, z6);
                    }
                    if (e27VarA.x(rl6Var)) {
                        z2 = z5;
                        if (!z2) {
                        }
                        if (e27VarA.x(rl6Var) || z4) {
                            e27VarA.c(rl6Var, 16, z4);
                        }
                        if (e27VarA.x(rl6Var) || z3) {
                            e27VarA.c(rl6Var, 17, z3);
                        }
                        e27VarA.w(rl6Var);
                    }
                    z2 = z5;
                    e27VarA.c(rl6Var, 15, z2);
                    if (e27VarA.x(rl6Var)) {
                        e27VarA.c(rl6Var, 16, z4);
                    } else {
                        e27VarA.c(rl6Var, 16, z4);
                    }
                    if (e27VarA.x(rl6Var)) {
                        e27VarA.c(rl6Var, 17, z3);
                    } else {
                        e27VarA.c(rl6Var, 17, z3);
                    }
                    e27VarA.w(rl6Var);
                }
                w76Var = w76Var2;
                e27VarA.r(rl6Var, 12, (p34) m74VarArr[12].getValue(), w76Var);
                if (e27VarA.x(rl6Var)) {
                    e27VarA.c(rl6Var, 13, z7);
                } else {
                    e27VarA.c(rl6Var, 13, z7);
                }
                if (e27VarA.x(rl6Var)) {
                    e27VarA.c(rl6Var, 14, z6);
                } else {
                    e27VarA.c(rl6Var, 14, z6);
                }
                if (e27VarA.x(rl6Var)) {
                    z2 = z5;
                    if (!z2) {
                    }
                    if (e27VarA.x(rl6Var)) {
                        e27VarA.c(rl6Var, 16, z4);
                    } else {
                        e27VarA.c(rl6Var, 16, z4);
                    }
                    if (e27VarA.x(rl6Var)) {
                        e27VarA.c(rl6Var, 17, z3);
                    } else {
                        e27VarA.c(rl6Var, 17, z3);
                    }
                    e27VarA.w(rl6Var);
                }
                z2 = z5;
                e27VarA.c(rl6Var, 15, z2);
                if (e27VarA.x(rl6Var)) {
                    e27VarA.c(rl6Var, 16, z4);
                } else {
                    e27VarA.c(rl6Var, 16, z4);
                }
                if (e27VarA.x(rl6Var)) {
                    e27VarA.c(rl6Var, 17, z3);
                } else {
                    e27VarA.c(rl6Var, 17, z3);
                }
                e27VarA.w(rl6Var);
            }
            f = f2;
            e27VarA.i(rl6Var, 11, f);
            if (e27VarA.x(rl6Var)) {
                w76Var = w76Var2;
                if (w76Var != w76.V) {
                }
                if (e27VarA.x(rl6Var)) {
                    e27VarA.c(rl6Var, 13, z7);
                } else {
                    e27VarA.c(rl6Var, 13, z7);
                }
                if (e27VarA.x(rl6Var)) {
                    e27VarA.c(rl6Var, 14, z6);
                } else {
                    e27VarA.c(rl6Var, 14, z6);
                }
                if (e27VarA.x(rl6Var)) {
                    z2 = z5;
                    if (!z2) {
                    }
                    if (e27VarA.x(rl6Var)) {
                        e27VarA.c(rl6Var, 16, z4);
                    } else {
                        e27VarA.c(rl6Var, 16, z4);
                    }
                    if (e27VarA.x(rl6Var)) {
                        e27VarA.c(rl6Var, 17, z3);
                    } else {
                        e27VarA.c(rl6Var, 17, z3);
                    }
                    e27VarA.w(rl6Var);
                }
                z2 = z5;
                e27VarA.c(rl6Var, 15, z2);
                if (e27VarA.x(rl6Var)) {
                    e27VarA.c(rl6Var, 16, z4);
                } else {
                    e27VarA.c(rl6Var, 16, z4);
                }
                if (e27VarA.x(rl6Var)) {
                    e27VarA.c(rl6Var, 17, z3);
                } else {
                    e27VarA.c(rl6Var, 17, z3);
                }
                e27VarA.w(rl6Var);
            }
            w76Var = w76Var2;
            e27VarA.r(rl6Var, 12, (p34) m74VarArr[12].getValue(), w76Var);
            if (e27VarA.x(rl6Var)) {
                e27VarA.c(rl6Var, 13, z7);
            } else {
                e27VarA.c(rl6Var, 13, z7);
            }
            if (e27VarA.x(rl6Var)) {
                e27VarA.c(rl6Var, 14, z6);
            } else {
                e27VarA.c(rl6Var, 14, z6);
            }
            if (e27VarA.x(rl6Var)) {
                z2 = z5;
                if (!z2) {
                }
                if (e27VarA.x(rl6Var)) {
                    e27VarA.c(rl6Var, 16, z4);
                } else {
                    e27VarA.c(rl6Var, 16, z4);
                }
                if (e27VarA.x(rl6Var)) {
                    e27VarA.c(rl6Var, 17, z3);
                } else {
                    e27VarA.c(rl6Var, 17, z3);
                }
                e27VarA.w(rl6Var);
            }
            z2 = z5;
            e27VarA.c(rl6Var, 15, z2);
            if (e27VarA.x(rl6Var)) {
                e27VarA.c(rl6Var, 16, z4);
            } else {
                e27VarA.c(rl6Var, 16, z4);
            }
            if (e27VarA.x(rl6Var)) {
                e27VarA.c(rl6Var, 17, z3);
            } else {
                e27VarA.c(rl6Var, 17, z3);
            }
            e27VarA.w(rl6Var);
        }
        z = z8;
        e27VarA.c(rl6Var, 10, z);
        if (e27VarA.x(rl6Var)) {
            f = f2;
            if (Float.compare(f, 0.2f) != 0) {
            }
            if (e27VarA.x(rl6Var)) {
                w76Var = w76Var2;
                if (w76Var != w76.V) {
                }
                if (e27VarA.x(rl6Var)) {
                    e27VarA.c(rl6Var, 13, z7);
                } else {
                    e27VarA.c(rl6Var, 13, z7);
                }
                if (e27VarA.x(rl6Var)) {
                    e27VarA.c(rl6Var, 14, z6);
                } else {
                    e27VarA.c(rl6Var, 14, z6);
                }
                if (e27VarA.x(rl6Var)) {
                    z2 = z5;
                    if (!z2) {
                    }
                    if (e27VarA.x(rl6Var)) {
                        e27VarA.c(rl6Var, 16, z4);
                    } else {
                        e27VarA.c(rl6Var, 16, z4);
                    }
                    if (e27VarA.x(rl6Var)) {
                        e27VarA.c(rl6Var, 17, z3);
                    } else {
                        e27VarA.c(rl6Var, 17, z3);
                    }
                    e27VarA.w(rl6Var);
                }
                z2 = z5;
                e27VarA.c(rl6Var, 15, z2);
                if (e27VarA.x(rl6Var)) {
                    e27VarA.c(rl6Var, 16, z4);
                } else {
                    e27VarA.c(rl6Var, 16, z4);
                }
                if (e27VarA.x(rl6Var)) {
                    e27VarA.c(rl6Var, 17, z3);
                } else {
                    e27VarA.c(rl6Var, 17, z3);
                }
                e27VarA.w(rl6Var);
            }
            w76Var = w76Var2;
            e27VarA.r(rl6Var, 12, (p34) m74VarArr[12].getValue(), w76Var);
            if (e27VarA.x(rl6Var)) {
                e27VarA.c(rl6Var, 13, z7);
            } else {
                e27VarA.c(rl6Var, 13, z7);
            }
            if (e27VarA.x(rl6Var)) {
                e27VarA.c(rl6Var, 14, z6);
            } else {
                e27VarA.c(rl6Var, 14, z6);
            }
            if (e27VarA.x(rl6Var)) {
                z2 = z5;
                if (!z2) {
                }
                if (e27VarA.x(rl6Var)) {
                    e27VarA.c(rl6Var, 16, z4);
                } else {
                    e27VarA.c(rl6Var, 16, z4);
                }
                if (e27VarA.x(rl6Var)) {
                    e27VarA.c(rl6Var, 17, z3);
                } else {
                    e27VarA.c(rl6Var, 17, z3);
                }
                e27VarA.w(rl6Var);
            }
            z2 = z5;
            e27VarA.c(rl6Var, 15, z2);
            if (e27VarA.x(rl6Var)) {
                e27VarA.c(rl6Var, 16, z4);
            } else {
                e27VarA.c(rl6Var, 16, z4);
            }
            if (e27VarA.x(rl6Var)) {
                e27VarA.c(rl6Var, 17, z3);
            } else {
                e27VarA.c(rl6Var, 17, z3);
            }
            e27VarA.w(rl6Var);
        }
        f = f2;
        e27VarA.i(rl6Var, 11, f);
        if (e27VarA.x(rl6Var)) {
            w76Var = w76Var2;
            if (w76Var != w76.V) {
            }
            if (e27VarA.x(rl6Var)) {
                e27VarA.c(rl6Var, 13, z7);
            } else {
                e27VarA.c(rl6Var, 13, z7);
            }
            if (e27VarA.x(rl6Var)) {
                e27VarA.c(rl6Var, 14, z6);
            } else {
                e27VarA.c(rl6Var, 14, z6);
            }
            if (e27VarA.x(rl6Var)) {
                z2 = z5;
                if (!z2) {
                }
                if (e27VarA.x(rl6Var)) {
                    e27VarA.c(rl6Var, 16, z4);
                } else {
                    e27VarA.c(rl6Var, 16, z4);
                }
                if (e27VarA.x(rl6Var)) {
                    e27VarA.c(rl6Var, 17, z3);
                } else {
                    e27VarA.c(rl6Var, 17, z3);
                }
                e27VarA.w(rl6Var);
            }
            z2 = z5;
            e27VarA.c(rl6Var, 15, z2);
            if (e27VarA.x(rl6Var)) {
                e27VarA.c(rl6Var, 16, z4);
            } else {
                e27VarA.c(rl6Var, 16, z4);
            }
            if (e27VarA.x(rl6Var)) {
                e27VarA.c(rl6Var, 17, z3);
            } else {
                e27VarA.c(rl6Var, 17, z3);
            }
            e27VarA.w(rl6Var);
        }
        w76Var = w76Var2;
        e27VarA.r(rl6Var, 12, (p34) m74VarArr[12].getValue(), w76Var);
        if (e27VarA.x(rl6Var)) {
            e27VarA.c(rl6Var, 13, z7);
        } else {
            e27VarA.c(rl6Var, 13, z7);
        }
        if (e27VarA.x(rl6Var)) {
            e27VarA.c(rl6Var, 14, z6);
        } else {
            e27VarA.c(rl6Var, 14, z6);
        }
        if (e27VarA.x(rl6Var)) {
            z2 = z5;
            if (!z2) {
            }
            if (e27VarA.x(rl6Var)) {
                e27VarA.c(rl6Var, 16, z4);
            } else {
                e27VarA.c(rl6Var, 16, z4);
            }
            if (e27VarA.x(rl6Var)) {
                e27VarA.c(rl6Var, 17, z3);
            } else {
                e27VarA.c(rl6Var, 17, z3);
            }
            e27VarA.w(rl6Var);
        }
        z2 = z5;
        e27VarA.c(rl6Var, 15, z2);
        if (e27VarA.x(rl6Var)) {
            e27VarA.c(rl6Var, 16, z4);
        } else {
            e27VarA.c(rl6Var, 16, z4);
        }
        if (e27VarA.x(rl6Var)) {
            e27VarA.c(rl6Var, 17, z3);
        } else {
            e27VarA.c(rl6Var, 17, z3);
        }
        e27VarA.w(rl6Var);
    }
}
