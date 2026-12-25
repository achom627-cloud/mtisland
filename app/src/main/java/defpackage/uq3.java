package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class uq3 {
    public static final lu4 a = nt6.i(iu4.b, 24.0f);

    public static final void a(kt3 kt3Var, String str, lu4 lu4Var, long j, ra3 ra3Var, int i, int i2) {
        int i3;
        lu4 lu4Var2;
        long j2;
        ra3Var.c0(-126890956);
        if ((i & 6) == 0) {
            i3 = (ra3Var.f(kt3Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= ra3Var.f(str) ? 32 : 16;
        }
        int i4 = i2 & 4;
        if (i4 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= ra3Var.f(lu4Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= ((i2 & 8) == 0 && ra3Var.e(j)) ? 2048 : 1024;
        }
        if (ra3Var.R(i3 & 1, (i3 & 1171) != 1170)) {
            ra3Var.W();
            if ((i & 1) == 0 || ra3Var.A()) {
                if (i4 != 0) {
                    lu4Var = iu4.b;
                }
                if ((i2 & 8) != 0) {
                    j = ((ef1) ra3Var.j(ao1.a)).a;
                    i3 &= -7169;
                }
            } else {
                ra3Var.U();
                if ((i2 & 8) != 0) {
                    i3 &= -7169;
                }
            }
            lu4 lu4Var3 = lu4Var;
            long j3 = j;
            ra3Var.q();
            b(do8.d(kt3Var, ra3Var), str, lu4Var3, j3, ra3Var, (i3 & 112) | 8 | (i3 & 896) | (i3 & 7168), 0);
            j2 = j3;
            lu4Var2 = lu4Var3;
        } else {
            ra3Var.U();
            lu4Var2 = lu4Var;
            j2 = j;
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new u91(kt3Var, str, lu4Var2, j2, i, i2, 2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0179  */
    /* JADX WARN: Code duplicated, block: B:102:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:33:0x0059  */
    /* JADX WARN: Code duplicated, block: B:38:0x0067  */
    /* JADX WARN: Code duplicated, block: B:40:0x006b  */
    /* JADX WARN: Code duplicated, block: B:43:0x0073  */
    /* JADX WARN: Code duplicated, block: B:44:0x0075  */
    /* JADX WARN: Code duplicated, block: B:47:0x007e  */
    /* JADX WARN: Code duplicated, block: B:56:0x009d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:57:0x009f  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:72:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:74:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:75:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:79:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:81:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:82:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:86:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:88:0x0111  */
    /* JADX WARN: Code duplicated, block: B:91:0x012e  */
    /* JADX WARN: Code duplicated, block: B:95:0x0150  */
    /* JADX WARN: Code duplicated, block: B:97:0x016e  */
    public static final void b(zg5 zg5Var, String str, lu4 lu4Var, long j, ra3 ra3Var, int i, int i2) {
        int i3;
        lu4 lu4Var2;
        long j2;
        boolean z;
        lu4 lu4Var3;
        long j3;
        m16 m16VarT;
        int i4;
        lu4 lu4Var4;
        long j4;
        boolean z2;
        Object objO;
        lu4 lu4Var5;
        long jI;
        boolean z3;
        Object objO2;
        int i5;
        ra3Var.c0(-2142239481);
        if ((i & 6) == 0) {
            i3 = ((i & 8) == 0 ? ra3Var.f(zg5Var) : ra3Var.h(zg5Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= ra3Var.f(str) ? 32 : 16;
        }
        int i6 = i2 & 4;
        if (i6 == 0) {
            if ((i & 384) == 0) {
                lu4Var2 = lu4Var;
                i3 |= ra3Var.f(lu4Var2) ? 256 : 128;
            }
            if ((i & 3072) == 0) {
                j2 = j;
                if ((i2 & 8) == 0 || !ra3Var.e(j2)) {
                    i5 = 1024;
                } else {
                    i5 = 2048;
                }
                i3 |= i5;
            } else {
                j2 = j;
            }
            if ((i3 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (ra3Var.R(i3 & 1, z)) {
                ra3Var.W();
                i4 = i & 1;
                lu4Var4 = iu4.b;
                if (i4 != 0 || ra3Var.A()) {
                    if (i6 != 0) {
                        lu4Var2 = lu4Var4;
                    }
                    if ((i2 & 8) != 0) {
                        j2 = ((ef1) ra3Var.j(ao1.a)).a;
                        i3 &= -7169;
                    }
                } else {
                    ra3Var.U();
                    if ((i2 & 8) != 0) {
                        i3 &= -7169;
                    }
                }
                j4 = j2;
                lu4 lu4Var6 = lu4Var2;
                ra3Var.q();
                z2 = (((i3 & 7168) ^ 3072) <= 2048 && ra3Var.e(j4)) || (i3 & 3072) == 2048;
                objO = ra3Var.O();
                lo8 lo8Var = wk1.a;
                if (z2 || objO == lo8Var) {
                    if (ef1.d(j4, ef1.j)) {
                        objO = null;
                    } else {
                        objO = new o40(5, j4);
                    }
                    ra3Var.k0(objO);
                }
                o40 o40Var = (o40) objO;
                if (str != null) {
                    ra3Var.a0(-537002883);
                    if ((i3 & 112) == 32) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    objO2 = ra3Var.O();
                    if (z3 || objO2 == lo8Var) {
                        objO2 = new m5(str, 17);
                        ra3Var.k0(objO2);
                    }
                    lu4 lu4VarB = pk6.b(lu4Var4, false, (z83) objO2);
                    ra3Var.p(false);
                    lu4Var5 = lu4VarB;
                } else {
                    ra3Var.a0(-536844101);
                    ra3Var.p(false);
                    lu4Var5 = lu4Var4;
                }
                if (ht6.a(zg5Var.i(), 9205357640488583168L)) {
                    lu4Var4 = a;
                } else {
                    jI = zg5Var.i();
                    if (Float.isInfinite(Float.intBitsToFloat((int) (jI >> 32))) && Float.isInfinite(Float.intBitsToFloat((int) (jI & 4294967295L)))) {
                        lu4Var4 = a;
                    }
                }
                o70.a(df9.i(lu4Var6.c(lu4Var4), zg5Var, null, yo1.b, 0.0f, o40Var, 22).c(lu4Var5), ra3Var, 0);
                lu4Var3 = lu4Var6;
                j3 = j4;
            } else {
                ra3Var.U();
                lu4Var3 = lu4Var2;
                j3 = j2;
            }
            m16VarT = ra3Var.t();
            if (m16VarT != null) {
                m16VarT.d = new u91(zg5Var, str, lu4Var3, j3, i, i2, 3);
            }
        }
        i3 |= 384;
        lu4Var2 = lu4Var;
        if ((i & 3072) == 0) {
            j2 = j;
            if ((i2 & 8) == 0) {
                i5 = 1024;
            } else {
                i5 = 1024;
            }
            i3 |= i5;
        } else {
            j2 = j;
        }
        if ((i3 & 1171) != 1170) {
            z = true;
        } else {
            z = false;
        }
        if (ra3Var.R(i3 & 1, z)) {
            ra3Var.W();
            i4 = i & 1;
            lu4Var4 = iu4.b;
            if (i4 != 0) {
                if (i6 != 0) {
                    lu4Var2 = lu4Var4;
                }
                if ((i2 & 8) != 0) {
                    j2 = ((ef1) ra3Var.j(ao1.a)).a;
                    i3 &= -7169;
                }
            } else {
                if (i6 != 0) {
                    lu4Var2 = lu4Var4;
                }
                if ((i2 & 8) != 0) {
                    j2 = ((ef1) ra3Var.j(ao1.a)).a;
                    i3 &= -7169;
                }
            }
            j4 = j2;
            lu4 lu4Var7 = lu4Var2;
            ra3Var.q();
            if (((i3 & 7168) ^ 3072) <= 2048) {
            }
            objO = ra3Var.O();
            lo8 lo8Var2 = wk1.a;
            if (z2) {
                if (ef1.d(j4, ef1.j)) {
                    objO = null;
                } else {
                    objO = new o40(5, j4);
                }
                ra3Var.k0(objO);
            } else {
                if (ef1.d(j4, ef1.j)) {
                    objO = null;
                } else {
                    objO = new o40(5, j4);
                }
                ra3Var.k0(objO);
            }
            o40 o40Var2 = (o40) objO;
            if (str != null) {
                ra3Var.a0(-537002883);
                if ((i3 & 112) == 32) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                objO2 = ra3Var.O();
                if (z3) {
                    objO2 = new m5(str, 17);
                    ra3Var.k0(objO2);
                } else {
                    objO2 = new m5(str, 17);
                    ra3Var.k0(objO2);
                }
                lu4 lu4VarB2 = pk6.b(lu4Var4, false, (z83) objO2);
                ra3Var.p(false);
                lu4Var5 = lu4VarB2;
            } else {
                ra3Var.a0(-536844101);
                ra3Var.p(false);
                lu4Var5 = lu4Var4;
            }
            if (ht6.a(zg5Var.i(), 9205357640488583168L)) {
                jI = zg5Var.i();
                if (Float.isInfinite(Float.intBitsToFloat((int) (jI >> 32)))) {
                    lu4Var4 = a;
                }
            } else {
                lu4Var4 = a;
            }
            o70.a(df9.i(lu4Var7.c(lu4Var4), zg5Var, null, yo1.b, 0.0f, o40Var2, 22).c(lu4Var5), ra3Var, 0);
            lu4Var3 = lu4Var7;
            j3 = j4;
        } else {
            ra3Var.U();
            lu4Var3 = lu4Var2;
            j3 = j2;
        }
        m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new u91(zg5Var, str, lu4Var3, j3, i, i2, 3);
        }
    }
}
