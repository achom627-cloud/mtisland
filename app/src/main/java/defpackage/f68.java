package defpackage;

import com.pryshedko.mtisland.utils.shizuku.ShadeBlockUserService;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class f68 {
    public static e68 a;
    public static final ij1 b = new ij1(-1084925339, false, new sj1(10));
    public static final ij1 c = new ij1(1128271975, false, new sj1(11));
    public static kt3 d;
    public static kt3 e;

    /* JADX WARN: Code duplicated, block: B:30:0x004f  */
    /* JADX WARN: Code duplicated, block: B:32:0x0054  */
    /* JADX WARN: Code duplicated, block: B:34:0x0058  */
    /* JADX WARN: Code duplicated, block: B:36:0x0060  */
    /* JADX WARN: Code duplicated, block: B:37:0x0063  */
    /* JADX WARN: Code duplicated, block: B:41:0x006a  */
    /* JADX WARN: Code duplicated, block: B:44:0x0079  */
    /* JADX WARN: Code duplicated, block: B:45:0x007b  */
    /* JADX WARN: Code duplicated, block: B:48:0x0084  */
    /* JADX WARN: Code duplicated, block: B:50:0x008e  */
    /* JADX WARN: Code duplicated, block: B:54:0x009e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:55:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:56:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:61:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:62:0x0111  */
    /* JADX WARN: Code duplicated, block: B:66:0x0132  */
    /* JADX WARN: Code duplicated, block: B:67:0x0135  */
    /* JADX WARN: Code duplicated, block: B:69:0x0139  */
    /* JADX WARN: Code duplicated, block: B:71:0x0143  */
    /* JADX WARN: Code duplicated, block: B:72:0x0145  */
    /* JADX WARN: Code duplicated, block: B:75:0x014a  */
    /* JADX WARN: Code duplicated, block: B:76:0x014c  */
    /* JADX WARN: Code duplicated, block: B:79:0x0155  */
    /* JADX WARN: Code duplicated, block: B:81:0x0159  */
    /* JADX WARN: Code duplicated, block: B:84:0x0168  */
    /* JADX WARN: Code duplicated, block: B:87:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:90:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:92:? A[RETURN, SYNTHETIC] */
    public static final void a(final boolean z, final z83 z83Var, lu4 lu4Var, boolean z2, ha1 ha1Var, ra3 ra3Var, final int i, final int i2) {
        int i3;
        lu4 lu4Var2;
        int i4;
        boolean z3;
        int i5;
        int i6;
        boolean z4;
        final ha1 ha1Var2;
        final boolean z5;
        final lu4 lu4Var3;
        m16 m16VarT;
        lu4 lu4Var4;
        fg1 fg1Var;
        ha1 ha1Var3;
        int i7;
        ha1 ha1Var4;
        boolean z6;
        bg7 bg7Var;
        x83 x83Var;
        boolean z7;
        boolean z8;
        boolean z9;
        Object objO;
        ra3Var.c0(-1406741137);
        if ((i & 6) == 0) {
            i3 = (ra3Var.g(z) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= ra3Var.h(z83Var) ? 32 : 16;
        }
        int i8 = i2 & 4;
        if (i8 == 0) {
            if ((i & 384) == 0) {
                lu4Var2 = lu4Var;
                i3 |= ra3Var.f(lu4Var2) ? 256 : 128;
            }
            i4 = i2 & 8;
            if (i4 != 0) {
                if ((i & 3072) == 0) {
                    z3 = z2;
                    if (ra3Var.g(z3)) {
                        i5 = 2048;
                    } else {
                        i5 = 1024;
                    }
                    i3 |= i5;
                }
                if ((i & 24576) == 0) {
                    i3 |= 8192;
                }
                i6 = i3 | 196608;
                if ((74899 & i6) != 74898) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (ra3Var.R(i6 & 1, z4)) {
                    ra3Var.W();
                    if ((i & 1) != 0 || ra3Var.A()) {
                        if (i8 != 0) {
                            lu4Var4 = iu4.b;
                        } else {
                            lu4Var4 = lu4Var2;
                        }
                        if (i4 != 0) {
                            z3 = true;
                        }
                        fg1Var = ((hn4) ra3Var.j(jn4.a)).a;
                        ha1Var3 = fg1Var.b0;
                        if (ha1Var3 == null) {
                            int i9 = na1.a;
                            long jD = hg1.d(fg1Var, 9);
                            long j = ef1.i;
                            ha1 ha1Var5 = new ha1(jD, j, hg1.d(fg1Var, 25), j, ef1.b(0.38f, hg1.d(fg1Var, 17)), j, ef1.b(0.38f, hg1.d(fg1Var, 17)), hg1.d(fg1Var, 25), hg1.d(fg1Var, 18), ef1.b(0.38f, hg1.d(fg1Var, 17)), ef1.b(0.38f, hg1.d(fg1Var, 17)), ef1.b(0.38f, hg1.d(fg1Var, 17)), hg1.d(fg1Var, 34));
                            fg1Var.b0 = ha1Var5;
                            ha1Var3 = ha1Var5;
                        }
                        i7 = i6 & (-57345);
                        boolean z10 = z3;
                        ha1Var4 = ha1Var3;
                        z6 = z10;
                        lu4Var2 = lu4Var4;
                    } else {
                        ra3Var.U();
                        i7 = i6 & (-57345);
                        z6 = z3;
                        ha1Var4 = ha1Var;
                    }
                    ra3Var.q();
                    float fFloor = (float) Math.floor(((dc2) ra3Var.j(ol1.h)).C(2.0f));
                    if (z) {
                        bg7Var = bg7.U;
                    } else {
                        bg7Var = bg7.V;
                    }
                    if (z83Var != null) {
                        ra3Var.a0(2066141046);
                        if ((i7 & 112) == 32) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        if ((i7 & 14) == 4) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        z9 = z7 | z8;
                        objO = ra3Var.O();
                        if (z9 || objO == wk1.a) {
                            objO = new ia1(0, z83Var, z);
                            ra3Var.k0(objO);
                        }
                        x83Var = (x83) objO;
                        ra3Var.p(false);
                    } else {
                        ra3Var.a0(2066206735);
                        ra3Var.p(false);
                        x83Var = null;
                    }
                    x83 x83Var2 = x83Var;
                    int i10 = i7 << 6;
                    c(bg7Var, x83Var2, new a37(fFloor, 0.0f, 2, 0, 26), new a37(fFloor, 0.0f, 0, 0, 30), lu4Var2, z6, ha1Var4, ra3Var, (57344 & i10) | 4608 | (458752 & i10) | (i10 & 29360128));
                    z5 = z6;
                    ha1Var2 = ha1Var4;
                } else {
                    ra3Var.U();
                    ha1Var2 = ha1Var;
                    z5 = z3;
                }
                lu4Var3 = lu4Var2;
                m16VarT = ra3Var.t();
                if (m16VarT != null) {
                    m16VarT.d = new n93() { // from class: ja1
                        @Override // defpackage.n93
                        public final Object k(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            f68.a(z, z83Var, lu4Var3, z5, ha1Var2, (ra3) obj, hv9.j(i | 1), i2);
                            return mm7.a;
                        }
                    };
                }
            }
            i3 |= 3072;
            z3 = z2;
            if ((i & 24576) == 0) {
                i3 |= 8192;
            }
            i6 = i3 | 196608;
            if ((74899 & i6) != 74898) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (ra3Var.R(i6 & 1, z4)) {
                ra3Var.W();
                if ((i & 1) != 0) {
                    if (i8 != 0) {
                        lu4Var4 = iu4.b;
                    } else {
                        lu4Var4 = lu4Var2;
                    }
                    if (i4 != 0) {
                        z3 = true;
                    }
                    fg1Var = ((hn4) ra3Var.j(jn4.a)).a;
                    ha1Var3 = fg1Var.b0;
                    if (ha1Var3 == null) {
                        int i11 = na1.a;
                        long jD2 = hg1.d(fg1Var, 9);
                        long j2 = ef1.i;
                        ha1 ha1Var6 = new ha1(jD2, j2, hg1.d(fg1Var, 25), j2, ef1.b(0.38f, hg1.d(fg1Var, 17)), j2, ef1.b(0.38f, hg1.d(fg1Var, 17)), hg1.d(fg1Var, 25), hg1.d(fg1Var, 18), ef1.b(0.38f, hg1.d(fg1Var, 17)), ef1.b(0.38f, hg1.d(fg1Var, 17)), ef1.b(0.38f, hg1.d(fg1Var, 17)), hg1.d(fg1Var, 34));
                        fg1Var.b0 = ha1Var6;
                        ha1Var3 = ha1Var6;
                    }
                    i7 = i6 & (-57345);
                    boolean z11 = z3;
                    ha1Var4 = ha1Var3;
                    z6 = z11;
                    lu4Var2 = lu4Var4;
                } else {
                    if (i8 != 0) {
                        lu4Var4 = iu4.b;
                    } else {
                        lu4Var4 = lu4Var2;
                    }
                    if (i4 != 0) {
                        z3 = true;
                    }
                    fg1Var = ((hn4) ra3Var.j(jn4.a)).a;
                    ha1Var3 = fg1Var.b0;
                    if (ha1Var3 == null) {
                        int i12 = na1.a;
                        long jD3 = hg1.d(fg1Var, 9);
                        long j3 = ef1.i;
                        ha1 ha1Var7 = new ha1(jD3, j3, hg1.d(fg1Var, 25), j3, ef1.b(0.38f, hg1.d(fg1Var, 17)), j3, ef1.b(0.38f, hg1.d(fg1Var, 17)), hg1.d(fg1Var, 25), hg1.d(fg1Var, 18), ef1.b(0.38f, hg1.d(fg1Var, 17)), ef1.b(0.38f, hg1.d(fg1Var, 17)), ef1.b(0.38f, hg1.d(fg1Var, 17)), hg1.d(fg1Var, 34));
                        fg1Var.b0 = ha1Var7;
                        ha1Var3 = ha1Var7;
                    }
                    i7 = i6 & (-57345);
                    boolean z12 = z3;
                    ha1Var4 = ha1Var3;
                    z6 = z12;
                    lu4Var2 = lu4Var4;
                }
                ra3Var.q();
                float fFloor2 = (float) Math.floor(((dc2) ra3Var.j(ol1.h)).C(2.0f));
                if (z) {
                    bg7Var = bg7.U;
                } else {
                    bg7Var = bg7.V;
                }
                if (z83Var != null) {
                    ra3Var.a0(2066141046);
                    if ((i7 & 112) == 32) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if ((i7 & 14) == 4) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    z9 = z7 | z8;
                    objO = ra3Var.O();
                    if (z9) {
                        objO = new ia1(0, z83Var, z);
                        ra3Var.k0(objO);
                    } else {
                        objO = new ia1(0, z83Var, z);
                        ra3Var.k0(objO);
                    }
                    x83Var = (x83) objO;
                    ra3Var.p(false);
                } else {
                    ra3Var.a0(2066206735);
                    ra3Var.p(false);
                    x83Var = null;
                }
                x83 x83Var3 = x83Var;
                int i13 = i7 << 6;
                c(bg7Var, x83Var3, new a37(fFloor2, 0.0f, 2, 0, 26), new a37(fFloor2, 0.0f, 0, 0, 30), lu4Var2, z6, ha1Var4, ra3Var, (57344 & i13) | 4608 | (458752 & i13) | (i13 & 29360128));
                z5 = z6;
                ha1Var2 = ha1Var4;
            } else {
                ra3Var.U();
                ha1Var2 = ha1Var;
                z5 = z3;
            }
            lu4Var3 = lu4Var2;
            m16VarT = ra3Var.t();
            if (m16VarT != null) {
                m16VarT.d = new n93() { // from class: ja1
                    @Override // defpackage.n93
                    public final Object k(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        f68.a(z, z83Var, lu4Var3, z5, ha1Var2, (ra3) obj, hv9.j(i | 1), i2);
                        return mm7.a;
                    }
                };
            }
        }
        i3 |= 384;
        lu4Var2 = lu4Var;
        i4 = i2 & 8;
        if (i4 != 0) {
            if ((i & 3072) == 0) {
                z3 = z2;
                if (ra3Var.g(z3)) {
                    i5 = 2048;
                } else {
                    i5 = 1024;
                }
                i3 |= i5;
            }
            if ((i & 24576) == 0) {
                i3 |= 8192;
            }
            i6 = i3 | 196608;
            if ((74899 & i6) != 74898) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (ra3Var.R(i6 & 1, z4)) {
                ra3Var.W();
                if ((i & 1) != 0) {
                    if (i8 != 0) {
                        lu4Var4 = iu4.b;
                    } else {
                        lu4Var4 = lu4Var2;
                    }
                    if (i4 != 0) {
                        z3 = true;
                    }
                    fg1Var = ((hn4) ra3Var.j(jn4.a)).a;
                    ha1Var3 = fg1Var.b0;
                    if (ha1Var3 == null) {
                        int i14 = na1.a;
                        long jD4 = hg1.d(fg1Var, 9);
                        long j4 = ef1.i;
                        ha1 ha1Var8 = new ha1(jD4, j4, hg1.d(fg1Var, 25), j4, ef1.b(0.38f, hg1.d(fg1Var, 17)), j4, ef1.b(0.38f, hg1.d(fg1Var, 17)), hg1.d(fg1Var, 25), hg1.d(fg1Var, 18), ef1.b(0.38f, hg1.d(fg1Var, 17)), ef1.b(0.38f, hg1.d(fg1Var, 17)), ef1.b(0.38f, hg1.d(fg1Var, 17)), hg1.d(fg1Var, 34));
                        fg1Var.b0 = ha1Var8;
                        ha1Var3 = ha1Var8;
                    }
                    i7 = i6 & (-57345);
                    boolean z13 = z3;
                    ha1Var4 = ha1Var3;
                    z6 = z13;
                    lu4Var2 = lu4Var4;
                } else {
                    if (i8 != 0) {
                        lu4Var4 = iu4.b;
                    } else {
                        lu4Var4 = lu4Var2;
                    }
                    if (i4 != 0) {
                        z3 = true;
                    }
                    fg1Var = ((hn4) ra3Var.j(jn4.a)).a;
                    ha1Var3 = fg1Var.b0;
                    if (ha1Var3 == null) {
                        int i15 = na1.a;
                        long jD5 = hg1.d(fg1Var, 9);
                        long j5 = ef1.i;
                        ha1 ha1Var9 = new ha1(jD5, j5, hg1.d(fg1Var, 25), j5, ef1.b(0.38f, hg1.d(fg1Var, 17)), j5, ef1.b(0.38f, hg1.d(fg1Var, 17)), hg1.d(fg1Var, 25), hg1.d(fg1Var, 18), ef1.b(0.38f, hg1.d(fg1Var, 17)), ef1.b(0.38f, hg1.d(fg1Var, 17)), ef1.b(0.38f, hg1.d(fg1Var, 17)), hg1.d(fg1Var, 34));
                        fg1Var.b0 = ha1Var9;
                        ha1Var3 = ha1Var9;
                    }
                    i7 = i6 & (-57345);
                    boolean z14 = z3;
                    ha1Var4 = ha1Var3;
                    z6 = z14;
                    lu4Var2 = lu4Var4;
                }
                ra3Var.q();
                float fFloor3 = (float) Math.floor(((dc2) ra3Var.j(ol1.h)).C(2.0f));
                if (z) {
                    bg7Var = bg7.U;
                } else {
                    bg7Var = bg7.V;
                }
                if (z83Var != null) {
                    ra3Var.a0(2066141046);
                    if ((i7 & 112) == 32) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if ((i7 & 14) == 4) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    z9 = z7 | z8;
                    objO = ra3Var.O();
                    if (z9) {
                        objO = new ia1(0, z83Var, z);
                        ra3Var.k0(objO);
                    } else {
                        objO = new ia1(0, z83Var, z);
                        ra3Var.k0(objO);
                    }
                    x83Var = (x83) objO;
                    ra3Var.p(false);
                } else {
                    ra3Var.a0(2066206735);
                    ra3Var.p(false);
                    x83Var = null;
                }
                x83 x83Var4 = x83Var;
                int i16 = i7 << 6;
                c(bg7Var, x83Var4, new a37(fFloor3, 0.0f, 2, 0, 26), new a37(fFloor3, 0.0f, 0, 0, 30), lu4Var2, z6, ha1Var4, ra3Var, (57344 & i16) | 4608 | (458752 & i16) | (i16 & 29360128));
                z5 = z6;
                ha1Var2 = ha1Var4;
            } else {
                ra3Var.U();
                ha1Var2 = ha1Var;
                z5 = z3;
            }
            lu4Var3 = lu4Var2;
            m16VarT = ra3Var.t();
            if (m16VarT != null) {
                m16VarT.d = new n93() { // from class: ja1
                    @Override // defpackage.n93
                    public final Object k(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        f68.a(z, z83Var, lu4Var3, z5, ha1Var2, (ra3) obj, hv9.j(i | 1), i2);
                        return mm7.a;
                    }
                };
            }
        }
        i3 |= 3072;
        z3 = z2;
        if ((i & 24576) == 0) {
            i3 |= 8192;
        }
        i6 = i3 | 196608;
        if ((74899 & i6) != 74898) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (ra3Var.R(i6 & 1, z4)) {
            ra3Var.W();
            if ((i & 1) != 0) {
                if (i8 != 0) {
                    lu4Var4 = iu4.b;
                } else {
                    lu4Var4 = lu4Var2;
                }
                if (i4 != 0) {
                    z3 = true;
                }
                fg1Var = ((hn4) ra3Var.j(jn4.a)).a;
                ha1Var3 = fg1Var.b0;
                if (ha1Var3 == null) {
                    int i17 = na1.a;
                    long jD6 = hg1.d(fg1Var, 9);
                    long j6 = ef1.i;
                    ha1 ha1Var10 = new ha1(jD6, j6, hg1.d(fg1Var, 25), j6, ef1.b(0.38f, hg1.d(fg1Var, 17)), j6, ef1.b(0.38f, hg1.d(fg1Var, 17)), hg1.d(fg1Var, 25), hg1.d(fg1Var, 18), ef1.b(0.38f, hg1.d(fg1Var, 17)), ef1.b(0.38f, hg1.d(fg1Var, 17)), ef1.b(0.38f, hg1.d(fg1Var, 17)), hg1.d(fg1Var, 34));
                    fg1Var.b0 = ha1Var10;
                    ha1Var3 = ha1Var10;
                }
                i7 = i6 & (-57345);
                boolean z15 = z3;
                ha1Var4 = ha1Var3;
                z6 = z15;
                lu4Var2 = lu4Var4;
            } else {
                if (i8 != 0) {
                    lu4Var4 = iu4.b;
                } else {
                    lu4Var4 = lu4Var2;
                }
                if (i4 != 0) {
                    z3 = true;
                }
                fg1Var = ((hn4) ra3Var.j(jn4.a)).a;
                ha1Var3 = fg1Var.b0;
                if (ha1Var3 == null) {
                    int i18 = na1.a;
                    long jD7 = hg1.d(fg1Var, 9);
                    long j7 = ef1.i;
                    ha1 ha1Var11 = new ha1(jD7, j7, hg1.d(fg1Var, 25), j7, ef1.b(0.38f, hg1.d(fg1Var, 17)), j7, ef1.b(0.38f, hg1.d(fg1Var, 17)), hg1.d(fg1Var, 25), hg1.d(fg1Var, 18), ef1.b(0.38f, hg1.d(fg1Var, 17)), ef1.b(0.38f, hg1.d(fg1Var, 17)), ef1.b(0.38f, hg1.d(fg1Var, 17)), hg1.d(fg1Var, 34));
                    fg1Var.b0 = ha1Var11;
                    ha1Var3 = ha1Var11;
                }
                i7 = i6 & (-57345);
                boolean z16 = z3;
                ha1Var4 = ha1Var3;
                z6 = z16;
                lu4Var2 = lu4Var4;
            }
            ra3Var.q();
            float fFloor4 = (float) Math.floor(((dc2) ra3Var.j(ol1.h)).C(2.0f));
            if (z) {
                bg7Var = bg7.U;
            } else {
                bg7Var = bg7.V;
            }
            if (z83Var != null) {
                ra3Var.a0(2066141046);
                if ((i7 & 112) == 32) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if ((i7 & 14) == 4) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                z9 = z7 | z8;
                objO = ra3Var.O();
                if (z9) {
                    objO = new ia1(0, z83Var, z);
                    ra3Var.k0(objO);
                } else {
                    objO = new ia1(0, z83Var, z);
                    ra3Var.k0(objO);
                }
                x83Var = (x83) objO;
                ra3Var.p(false);
            } else {
                ra3Var.a0(2066206735);
                ra3Var.p(false);
                x83Var = null;
            }
            x83 x83Var5 = x83Var;
            int i19 = i7 << 6;
            c(bg7Var, x83Var5, new a37(fFloor4, 0.0f, 2, 0, 26), new a37(fFloor4, 0.0f, 0, 0, 30), lu4Var2, z6, ha1Var4, ra3Var, (57344 & i19) | 4608 | (458752 & i19) | (i19 & 29360128));
            z5 = z6;
            ha1Var2 = ha1Var4;
        } else {
            ra3Var.U();
            ha1Var2 = ha1Var;
            z5 = z3;
        }
        lu4Var3 = lu4Var2;
        m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new n93() { // from class: ja1
                @Override // defpackage.n93
                public final Object k(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    f68.a(z, z83Var, lu4Var3, z5, ha1Var2, (ra3) obj, hv9.j(i | 1), i2);
                    return mm7.a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:173:0x02e7  */
    /* JADX WARN: Code duplicated, block: B:176:0x02fc  */
    /* JADX WARN: Code duplicated, block: B:177:0x02ff  */
    /* JADX WARN: Code duplicated, block: B:180:0x031b  */
    /* JADX WARN: Code duplicated, block: B:182:0x0321  */
    /* JADX WARN: Code duplicated, block: B:184:0x0324  */
    /* JADX WARN: Code duplicated, block: B:187:0x0328  */
    /* JADX WARN: Code duplicated, block: B:189:0x032c  */
    /* JADX WARN: Code duplicated, block: B:190:0x032f  */
    /* JADX WARN: Code duplicated, block: B:191:0x0332  */
    /* JADX WARN: Code duplicated, block: B:193:0x0338  */
    /* JADX WARN: Code duplicated, block: B:195:0x033b  */
    /* JADX WARN: Code duplicated, block: B:197:0x033e  */
    /* JADX WARN: Code duplicated, block: B:198:0x0341  */
    /* JADX WARN: Code duplicated, block: B:200:0x0345  */
    /* JADX WARN: Code duplicated, block: B:201:0x0348  */
    /* JADX WARN: Code duplicated, block: B:203:0x034c  */
    /* JADX WARN: Code duplicated, block: B:204:0x036d  */
    /* JADX WARN: Code duplicated, block: B:206:0x0383  */
    /* JADX WARN: Code duplicated, block: B:208:0x0389  */
    /* JADX WARN: Code duplicated, block: B:210:0x038c  */
    /* JADX WARN: Code duplicated, block: B:213:0x0390  */
    /* JADX WARN: Code duplicated, block: B:215:0x0394  */
    /* JADX WARN: Code duplicated, block: B:217:0x0398  */
    /* JADX WARN: Code duplicated, block: B:218:0x039b  */
    /* JADX WARN: Code duplicated, block: B:220:0x03a1  */
    /* JADX WARN: Code duplicated, block: B:222:0x03a4  */
    /* JADX WARN: Code duplicated, block: B:224:0x03a7  */
    /* JADX WARN: Code duplicated, block: B:225:0x03aa  */
    /* JADX WARN: Code duplicated, block: B:227:0x03ae  */
    /* JADX WARN: Code duplicated, block: B:228:0x03b1  */
    /* JADX WARN: Code duplicated, block: B:230:0x03b6  */
    /* JADX WARN: Code duplicated, block: B:232:0x03d9  */
    /* JADX WARN: Code duplicated, block: B:241:0x042d  */
    /* JADX WARN: Code duplicated, block: B:250:0x0454  */
    /* JADX WARN: Code duplicated, block: B:256:0x0463  */
    public static final void b(boolean z, bg7 bg7Var, lu4 lu4Var, ha1 ha1Var, a37 a37Var, a37 a37Var2, ra3 ra3Var, int i) {
        int i2;
        ra3 ra3Var2;
        Object objU;
        float f;
        float f2;
        Object objE;
        Object objU2;
        float f3;
        int i3;
        Object objE2;
        d03 cw6Var;
        di7 di7VarL;
        Object objO;
        ga1 ga1Var;
        long j;
        qz6 qz6VarB;
        ra3 ra3Var3;
        int iOrdinal;
        long j2;
        qz6 qz6VarN;
        int iOrdinal2;
        long j3;
        qz6 qz6VarN2;
        qz6 qz6Var;
        boolean z2;
        boolean z3;
        boolean z4;
        Object objO2;
        int i4;
        int iOrdinal3;
        int iOrdinal4;
        ra3Var.c0(-891330208);
        if ((i & 6) == 0) {
            i2 = (ra3Var.g(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ra3Var.d(bg7Var.ordinal()) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= ra3Var.f(lu4Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= ra3Var.f(ha1Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= (i & 32768) == 0 ? ra3Var.f(a37Var) : ra3Var.h(a37Var) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= (i & 262144) == 0 ? ra3Var.f(a37Var2) : ra3Var.h(a37Var2) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND;
        }
        boolean z5 = false;
        if (ra3Var.R(i2 & 1, (74899 & i2) != 74898)) {
            fi7 fi7VarN = lu9.n(bg7Var, null, ra3Var, (i2 >> 3) & 14, 2);
            p00 p00Var = fi7VarN.a;
            d03 d03VarD = ox8.d(0, ra3Var);
            boolean zH = fi7VarN.h();
            lo8 lo8Var = wk1.a;
            if (zH) {
                ra3Var.a0(1666827533);
                ra3Var.p(false);
                objU = p00Var.u();
            } else {
                ra3Var.a0(1666573488);
                boolean zF = ra3Var.f(fi7VarN);
                objU = ra3Var.O();
                if (zF || objU == lo8Var) {
                    dw6 dw6VarD = x4a.d();
                    z83 z83VarE = dw6VarD != null ? dw6VarD.e() : null;
                    dw6 dw6VarE = x4a.e(dw6VarD);
                    try {
                        Object objU3 = p00Var.u();
                        x4a.g(dw6VarD, dw6VarE, z83VarE);
                        ra3Var.k0(objU3);
                        objU = objU3;
                        z5 = false;
                    } catch (Throwable th) {
                        x4a.g(dw6VarD, dw6VarE, z83VarE);
                        throw th;
                    }
                }
                ra3Var.p(z5);
            }
            ra3Var.a0(-768316570);
            int iOrdinal5 = ((bg7) objU).ordinal();
            float f4 = 0.0f;
            if (iOrdinal5 == 0) {
                f = 1.0f;
            } else if (iOrdinal5 != 1) {
                if (iOrdinal5 != 2) {
                    ev2.m();
                    return;
                }
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            int i5 = 0;
            ra3Var.p(false);
            Float fValueOf = Float.valueOf(f);
            boolean zF2 = ra3Var.f(fi7VarN);
            Object objO3 = ra3Var.O();
            if (zF2 || objO3 == lo8Var) {
                objO3 = a5a.e(new ma1(fi7VarN, i5));
                ra3Var.k0(objO3);
            }
            bg7 bg7Var2 = (bg7) ((qz6) objO3).getValue();
            ra3Var.a0(-768316570);
            int iOrdinal6 = bg7Var2.ordinal();
            if (iOrdinal6 == 0) {
                f2 = 1.0f;
            } else if (iOrdinal6 != 1) {
                if (iOrdinal6 != 2) {
                    ev2.m();
                    return;
                }
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            ra3Var.p(false);
            Float fValueOf2 = Float.valueOf(f2);
            boolean zF3 = ra3Var.f(fi7VarN);
            Object objO4 = ra3Var.O();
            if (zF3 || objO4 == lo8Var) {
                objE = a5a.e(new ma1(fi7VarN, 1));
                ra3Var.k0(objE);
            } else {
                objE = objO4;
            }
            bi7 bi7Var = (bi7) ((qz6) objE).getValue();
            ra3Var.a0(1780794470);
            Object objC = bi7Var.c();
            bg7 bg7Var3 = bg7.V;
            d03 cw6Var2 = (objC != bg7Var3 && bi7Var.d() == bg7Var3) ? new cw6(100) : d03VarD;
            ra3Var.p(false);
            oj7 oj7Var = hv9.a;
            di7 di7VarL2 = lu9.l(fi7VarN, fValueOf, fValueOf2, cw6Var2, oj7Var, ra3Var, 0);
            if (fi7VarN.h()) {
                ra3Var.a0(1666827533);
                ra3Var.p(false);
                objU2 = p00Var.u();
            } else {
                ra3Var.a0(1666573488);
                boolean zF4 = ra3Var.f(fi7VarN);
                Object objO5 = ra3Var.O();
                if (zF4 || objO5 == lo8Var) {
                    dw6 dw6VarD2 = x4a.d();
                    z83 z83VarE2 = dw6VarD2 != null ? dw6VarD2.e() : null;
                    dw6 dw6VarE2 = x4a.e(dw6VarD2);
                    try {
                        objU2 = p00Var.u();
                        x4a.g(dw6VarD2, dw6VarE2, z83VarE2);
                        ra3Var.k0(objU2);
                    } catch (Throwable th2) {
                        x4a.g(dw6VarD2, dw6VarE2, z83VarE2);
                        throw th2;
                    }
                } else {
                    objU2 = objO5;
                }
                ra3Var.p(false);
            }
            ra3Var.a0(1840054703);
            int iOrdinal7 = ((bg7) objU2).ordinal();
            if (iOrdinal7 == 0 || iOrdinal7 == 1) {
                f3 = 0.0f;
            } else {
                if (iOrdinal7 != 2) {
                    ev2.m();
                    return;
                }
                f3 = 1.0f;
            }
            ra3Var.p(false);
            Float fValueOf3 = Float.valueOf(f3);
            boolean zF5 = ra3Var.f(fi7VarN);
            Object objO6 = ra3Var.O();
            if (zF5 || objO6 == lo8Var) {
                i3 = 2;
                objE2 = a5a.e(new ma1(fi7VarN, i3));
                ra3Var.k0(objE2);
            } else {
                objE2 = objO6;
                i3 = 2;
            }
            bg7 bg7Var4 = (bg7) ((qz6) objE2).getValue();
            ra3Var.a0(1840054703);
            int iOrdinal8 = bg7Var4.ordinal();
            if (iOrdinal8 != 0 && iOrdinal8 != 1) {
                if (iOrdinal8 != i3) {
                    ev2.m();
                    return;
                }
                f4 = 1.0f;
            }
            ra3Var.p(false);
            Float fValueOf4 = Float.valueOf(f4);
            boolean zF6 = ra3Var.f(fi7VarN);
            Object objO7 = ra3Var.O();
            if (zF6 || objO7 == lo8Var) {
                objO7 = a5a.e(new ma1(fi7VarN, 3));
                ra3Var.k0(objO7);
            }
            bi7 bi7Var2 = (bi7) ((qz6) objO7).getValue();
            ra3Var.a0(630790831);
            if (bi7Var2.c() == bg7Var3) {
                d03VarD = u2a.d();
            } else {
                if (bi7Var2.d() == bg7Var3) {
                    cw6Var = new cw6(100);
                }
                ra3Var.p(false);
                di7VarL = lu9.l(fi7VarN, fValueOf3, fValueOf4, cw6Var, oj7Var, ra3Var, 0);
                objO = ra3Var.O();
                if (objO == lo8Var) {
                    objO = new ga1();
                    ra3Var.k0(objO);
                }
                ga1Var = (ga1) objO;
                ra3Var.a0(-2128520210);
                ha1Var.getClass();
                if (bg7Var == bg7Var3) {
                    j = ha1Var.b;
                } else {
                    j = ha1Var.a;
                }
                qz6VarB = at6.b(j, ha1.a(bg7Var, ra3Var), null, ra3Var, 0, 12);
                ra3Var3 = ra3Var;
                ra3Var3.p(false);
                if (z) {
                    iOrdinal4 = bg7Var.ordinal();
                    if (iOrdinal4 == 0) {
                        j2 = ha1Var.c;
                    } else if (iOrdinal4 != 1) {
                        if (iOrdinal4 != 2) {
                            ev2.m();
                            return;
                        }
                        j2 = ha1Var.c;
                    } else {
                        j2 = ha1Var.d;
                    }
                } else {
                    iOrdinal = bg7Var.ordinal();
                    if (iOrdinal != 0) {
                        j2 = ha1Var.e;
                    } else if (iOrdinal != 1) {
                        j2 = ha1Var.f;
                    } else {
                        if (iOrdinal == 2) {
                            ev2.m();
                            return;
                        }
                        j2 = ha1Var.g;
                    }
                }
                if (z) {
                    ra3Var3.a0(496026915);
                    qz6VarN = at6.b(j2, ha1.a(bg7Var, ra3Var3), null, ra3Var, 0, 12);
                    ra3Var3 = ra3Var;
                    ra3Var3.p(false);
                } else {
                    ra3Var3.a0(496117125);
                    qz6VarN = a5a.n(new ef1(j2), ra3Var3);
                    ra3Var3.p(false);
                }
                if (z) {
                    iOrdinal3 = bg7Var.ordinal();
                    if (iOrdinal3 == 0) {
                        j3 = ha1Var.h;
                    } else if (iOrdinal3 != 1) {
                        if (iOrdinal3 != 2) {
                            ev2.m();
                            return;
                        }
                        j3 = ha1Var.h;
                    } else {
                        j3 = ha1Var.i;
                    }
                } else {
                    iOrdinal2 = bg7Var.ordinal();
                    if (iOrdinal2 != 0) {
                        j3 = ha1Var.j;
                    } else if (iOrdinal2 != 1) {
                        j3 = ha1Var.k;
                    } else {
                        if (iOrdinal2 == 2) {
                            ev2.m();
                            return;
                        }
                        j3 = ha1Var.l;
                    }
                }
                if (z) {
                    ra3Var3.a0(633206758);
                    qz6VarN2 = at6.b(j3, ha1.a(bg7Var, ra3Var3), null, ra3Var, 0, 12);
                    ra3Var2 = ra3Var;
                    ra3Var2.p(false);
                } else {
                    long j4 = j3;
                    ra3Var2 = ra3Var3;
                    ra3Var2.a0(633296968);
                    qz6VarN2 = a5a.n(new ef1(j4), ra3Var2);
                    ra3Var2.p(false);
                }
                lu4 lu4VarC = nt6.q(lu4Var, 2).c(new mt6(20.0f, 20.0f, 20.0f, 20.0f, false));
                boolean zF7 = ra3Var2.f(qz6VarN) | ra3Var2.f(qz6VarN2);
                qz6Var = qz6VarN2;
                if ((i2 & 458752) != 131072 || ((i2 & 262144) != 0 && ra3Var2.h(a37Var2))) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                boolean zF8 = z2 | zF7 | ra3Var2.f(qz6VarB) | ra3Var2.f(di7VarL2) | ra3Var2.f(di7VarL);
                if ((57344 & i2) != 16384 || ((i2 & 32768) != 0 && ra3Var2.h(a37Var))) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                z4 = zF8 | z3;
                objO2 = ra3Var2.O();
                if (!z4 || objO2 == lo8Var) {
                    i4 = 0;
                    objO2 = new la1(qz6VarN, qz6Var, a37Var2, qz6VarB, di7VarL2, di7VarL, a37Var, ga1Var);
                    ra3Var2.k0(objO2);
                } else {
                    i4 = 0;
                }
                naa.a(lu4VarC, (z83) objO2, ra3Var2, i4);
            }
            cw6Var = d03VarD;
            ra3Var.p(false);
            di7VarL = lu9.l(fi7VarN, fValueOf3, fValueOf4, cw6Var, oj7Var, ra3Var, 0);
            objO = ra3Var.O();
            if (objO == lo8Var) {
                objO = new ga1();
                ra3Var.k0(objO);
            }
            ga1Var = (ga1) objO;
            ra3Var.a0(-2128520210);
            ha1Var.getClass();
            if (bg7Var == bg7Var3) {
                j = ha1Var.b;
            } else {
                j = ha1Var.a;
            }
            qz6VarB = at6.b(j, ha1.a(bg7Var, ra3Var), null, ra3Var, 0, 12);
            ra3Var3 = ra3Var;
            ra3Var3.p(false);
            if (z) {
                iOrdinal4 = bg7Var.ordinal();
                if (iOrdinal4 == 0) {
                    j2 = ha1Var.c;
                } else if (iOrdinal4 != 1) {
                    if (iOrdinal4 != 2) {
                        ev2.m();
                        return;
                    }
                    j2 = ha1Var.c;
                } else {
                    j2 = ha1Var.d;
                }
            } else {
                iOrdinal = bg7Var.ordinal();
                if (iOrdinal != 0) {
                    j2 = ha1Var.e;
                } else if (iOrdinal != 1) {
                    j2 = ha1Var.f;
                } else {
                    if (iOrdinal == 2) {
                        ev2.m();
                        return;
                    }
                    j2 = ha1Var.g;
                }
            }
            if (z) {
                ra3Var3.a0(496026915);
                qz6VarN = at6.b(j2, ha1.a(bg7Var, ra3Var3), null, ra3Var, 0, 12);
                ra3Var3 = ra3Var;
                ra3Var3.p(false);
            } else {
                ra3Var3.a0(496117125);
                qz6VarN = a5a.n(new ef1(j2), ra3Var3);
                ra3Var3.p(false);
            }
            if (z) {
                iOrdinal3 = bg7Var.ordinal();
                if (iOrdinal3 == 0) {
                    j3 = ha1Var.h;
                } else if (iOrdinal3 != 1) {
                    if (iOrdinal3 != 2) {
                        ev2.m();
                        return;
                    }
                    j3 = ha1Var.h;
                } else {
                    j3 = ha1Var.i;
                }
            } else {
                iOrdinal2 = bg7Var.ordinal();
                if (iOrdinal2 != 0) {
                    j3 = ha1Var.j;
                } else if (iOrdinal2 != 1) {
                    j3 = ha1Var.k;
                } else {
                    if (iOrdinal2 == 2) {
                        ev2.m();
                        return;
                    }
                    j3 = ha1Var.l;
                }
            }
            if (z) {
                ra3Var3.a0(633206758);
                qz6VarN2 = at6.b(j3, ha1.a(bg7Var, ra3Var3), null, ra3Var, 0, 12);
                ra3Var2 = ra3Var;
                ra3Var2.p(false);
            } else {
                long j5 = j3;
                ra3Var2 = ra3Var3;
                ra3Var2.a0(633296968);
                qz6VarN2 = a5a.n(new ef1(j5), ra3Var2);
                ra3Var2.p(false);
            }
            lu4 lu4VarC2 = nt6.q(lu4Var, 2).c(new mt6(20.0f, 20.0f, 20.0f, 20.0f, false));
            boolean zF9 = ra3Var2.f(qz6VarN) | ra3Var2.f(qz6VarN2);
            qz6Var = qz6VarN2;
            if ((i2 & 458752) != 131072) {
                z2 = true;
            } else {
                z2 = true;
            }
            boolean zF10 = z2 | zF9 | ra3Var2.f(qz6VarB) | ra3Var2.f(di7VarL2) | ra3Var2.f(di7VarL);
            if ((57344 & i2) != 16384) {
                z3 = true;
            } else {
                z3 = true;
            }
            z4 = zF10 | z3;
            objO2 = ra3Var2.O();
            if (z4) {
                i4 = 0;
                objO2 = new la1(qz6VarN, qz6Var, a37Var2, qz6VarB, di7VarL2, di7VarL, a37Var, ga1Var);
                ra3Var2.k0(objO2);
            } else {
                i4 = 0;
                objO2 = new la1(qz6VarN, qz6Var, a37Var2, qz6VarB, di7VarL2, di7VarL, a37Var, ga1Var);
                ra3Var2.k0(objO2);
            }
            naa.a(lu4VarC2, (z83) objO2, ra3Var2, i4);
        } else {
            ra3Var2 = ra3Var;
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new k20(z, bg7Var, lu4Var, ha1Var, a37Var, a37Var2, i);
        }
    }

    public static final void c(bg7 bg7Var, x83 x83Var, a37 a37Var, a37 a37Var2, lu4 lu4Var, boolean z, ha1 ha1Var, ra3 ra3Var, int i) {
        int i2;
        lu4 ri7Var;
        lu4 lu4Var2;
        ra3Var.c0(-406243761);
        if ((i & 6) == 0) {
            i2 = (ra3Var.d(bg7Var.ordinal()) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ra3Var.h(x83Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= (i & 512) == 0 ? ra3Var.f(a37Var) : ra3Var.h(a37Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= (i & 4096) == 0 ? ra3Var.f(a37Var2) : ra3Var.h(a37Var2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= ra3Var.f(lu4Var) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= ra3Var.g(z) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND;
        }
        if ((1572864 & i) == 0) {
            i2 |= ra3Var.f(ha1Var) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i2 |= ra3Var.f(null) ? 8388608 : 4194304;
        }
        int i3 = i2;
        if (ra3Var.R(i3 & 1, (4793491 & i3) != 4793490)) {
            ra3Var.W();
            if ((i & 1) != 0 && !ra3Var.A()) {
                ra3Var.U();
            }
            ra3Var.q();
            int i4 = na1.a;
            v76 v76VarA = k76.a(ef1.j, t86.a(25), 240);
            iu4 iu4Var = iu4.b;
            if (x83Var != null) {
                y76 y76Var = new y76(1);
                if (v76VarA != null) {
                    ri7Var = new ri7(bg7Var, null, v76VarA, z, y76Var, x83Var);
                } else {
                    ri7Var = v76VarA == null ? new ri7(bg7Var, null, null, z, y76Var, x83Var) : x29.a(iu4Var, new zf7(v76VarA, bg7Var, z, y76Var, x83Var));
                }
            } else {
                ri7Var = iu4Var;
            }
            if (x83Var != null) {
                dl3 dl3Var = ty3.a;
                lu4Var2 = ct4.b;
            } else {
                lu4Var2 = iu4Var;
            }
            int i5 = i3 << 6;
            b(z, bg7Var, lu4Var.c(lu4Var2).c(ri7Var).c(ze9.i(iu4Var, 2.0f)), ha1Var, a37Var, a37Var2, ra3Var, ((i3 >> 15) & 14) | ((i3 << 3) & 112) | ((i3 >> 9) & 7168) | 32768 | (57344 & i5) | 262144 | (i5 & 458752));
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new ka1(bg7Var, x83Var, a37Var, a37Var2, lu4Var, z, ha1Var, i);
        }
    }

    public static final kt3 d() {
        kt3 kt3Var = d;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.Menu", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5Var = new bj5(0);
        bj5Var.j(3.0f, 18.0f);
        bj5Var.g(18.0f);
        bj5Var.o(-2.0f);
        j33.s(bj5Var, 3.0f, 16.0f, 2.0f);
        hi0.B(bj5Var, 3.0f, 13.0f, 18.0f, -2.0f);
        j33.s(bj5Var, 3.0f, 11.0f, 2.0f);
        bj5Var.j(3.0f, 6.0f);
        bj5Var.o(2.0f);
        bj5Var.g(18.0f);
        hi0.A(bj5Var, 21.0f, 6.0f, 3.0f, 6.0f);
        jt3.a(jt3Var, bj5Var.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        d = kt3VarB;
        return kt3VarB;
    }

    public static final kt3 e() {
        kt3 kt3Var = e;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.Usb", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5Var = new bj5(0);
        bj5Var.j(15.0f, 7.0f);
        bj5Var.o(4.0f);
        bj5Var.g(1.0f);
        bj5Var.o(2.0f);
        bj5Var.g(-3.0f);
        bj5Var.n(5.0f);
        bj5Var.g(2.0f);
        bj5Var.i(-3.0f, -4.0f);
        bj5Var.i(-3.0f, 4.0f);
        bj5Var.g(2.0f);
        bj5Var.o(8.0f);
        bj5Var.f(8.0f);
        bj5Var.o(-2.07f);
        bj5Var.e(0.7f, -0.37f, 1.2f, -1.08f, 1.2f, -1.93f);
        bj5Var.e(0.0f, -1.21f, -0.99f, -2.2f, -2.2f, -2.2f);
        bj5Var.l(4.8f, 7.79f, 4.8f, 9.0f);
        bj5Var.e(0.0f, 0.85f, 0.5f, 1.56f, 1.2f, 1.93f);
        bj5Var.n(13.0f);
        bj5Var.e(0.0f, 1.11f, 0.89f, 2.0f, 2.0f, 2.0f);
        bj5Var.g(3.0f);
        bj5Var.o(3.05f);
        bj5Var.e(-0.71f, 0.37f, -1.2f, 1.1f, -1.2f, 1.95f);
        bj5Var.e(0.0f, 1.22f, 0.99f, 2.2f, 2.2f, 2.2f);
        bj5Var.m(2.2f, -0.98f, 2.2f, -2.2f);
        bj5Var.e(0.0f, -0.85f, -0.49f, -1.58f, -1.2f, -1.95f);
        bj5Var.n(15.0f);
        bj5Var.g(3.0f);
        bj5Var.e(1.11f, 0.0f, 2.0f, -0.89f, 2.0f, -2.0f);
        bj5Var.o(-2.0f);
        bj5Var.g(1.0f);
        bj5Var.n(7.0f);
        bj5Var.g(-4.0f);
        bj5Var.c();
        jt3.a(jt3Var, bj5Var.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        e = kt3VarB;
        return kt3VarB;
    }
}
