package defpackage;

import com.pryshedko.mtisland.R;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class us9 {
    public static final Object a = new Object();

    /* JADX WARN: Code duplicated, block: B:27:0x005c  */
    /* JADX WARN: Code duplicated, block: B:28:0x005e  */
    /* JADX WARN: Code duplicated, block: B:31:0x0067 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x0069  */
    /* JADX WARN: Code duplicated, block: B:33:0x006c  */
    /* JADX WARN: Code duplicated, block: B:35:0x0070  */
    /* JADX WARN: Code duplicated, block: B:36:0x0073  */
    /* JADX WARN: Code duplicated, block: B:39:0x007d  */
    /* JADX WARN: Code duplicated, block: B:42:0x0089  */
    /* JADX WARN: Code duplicated, block: B:45:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:46:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:50:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:53:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:55:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:57:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:73:0x0158  */
    /* JADX WARN: Code duplicated, block: B:75:0x0167  */
    /* JADX WARN: Code duplicated, block: B:77:0x018a  */
    /* JADX WARN: Code duplicated, block: B:78:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:79:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:81:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:84:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:86:? A[RETURN, SYNTHETIC] */
    public static final void a(float f, a01 a01Var, ht0 ht0Var, boolean z, ra3 ra3Var, int i, int i2) {
        boolean z2;
        boolean z3;
        boolean z4;
        m16 m16VarT;
        boolean z5;
        lu4 lu4Var;
        Object objO;
        lo8 lo8Var;
        fi5 fi5Var;
        Object objO2;
        oy4 oy4Var;
        int i3;
        int i4;
        boolean z6;
        Object objO3;
        int iOrdinal;
        Integer numValueOf;
        a01Var.getClass();
        iu0 iu0Var = a01Var.a;
        ht0Var.getClass();
        ra3Var.c0(1842050825);
        int i5 = (ra3Var.c(f) ? 4 : 2) | i | (ra3Var.f(a01Var) ? 32 : 16) | (ra3Var.f(ht0Var) ? 256 : 128);
        int i6 = i2 & 8;
        if (i6 == 0) {
            if ((i & 3072) == 0) {
                z2 = z;
                i5 |= ra3Var.g(z2) ? 2048 : 1024;
            }
            if ((i5 & 1171) != 1170) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (ra3Var.R(i5 & 1, z3)) {
                if (i6 != 0) {
                    z5 = false;
                } else {
                    z5 = z2;
                }
                if (z5) {
                    lu4Var = ht0Var.e;
                } else {
                    lu4Var = ht0Var.f;
                }
                objO = ra3Var.O();
                lo8Var = wk1.a;
                if (objO == lo8Var) {
                    objO = j33.g(f, ra3Var);
                }
                fi5Var = (fi5) objO;
                objO2 = ra3Var.O();
                if (objO2 == lo8Var) {
                    objO2 = a5a.k(d.U);
                    ra3Var.k0(objO2);
                }
                oy4Var = (oy4) objO2;
                i3 = ln4.i(100.0f * f);
                Float fValueOf = Float.valueOf(f);
                i4 = i5 & 14;
                if (i4 == 4) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                objO3 = ra3Var.O();
                if (z6 || objO3 == lo8Var) {
                    objO3 = new cj(oy4Var, f, fi5Var, (rp1) null);
                    ra3Var.k0(objO3);
                }
                f79.c((n93) objO3, ra3Var, fValueOf);
                iOrdinal = iu0Var.ordinal();
                if (iOrdinal != 2) {
                    z5 = z5;
                    ra3Var.a0(-259966545);
                    za9.a(f, a01Var.g, lu4Var, a01Var, null, 0.0f, ra3Var, i4 | ((i5 << 6) & 7168), 48);
                    ra3Var.p(false);
                } else if (iOrdinal != 3) {
                    z5 = z5;
                    ra3Var.a0(-260139432);
                    za9.a(f, a01Var.g, lu4Var, a01Var, null, 90.0f, ra3Var, 196608 | i4 | ((i5 << 6) & 7168), 16);
                    ra3Var.p(false);
                } else if (iOrdinal != 4) {
                    z5 = z5;
                    ra3Var.a0(-259808755);
                    sb9.a(f, a01Var.g, lu4Var, a01Var, ra3Var, i4 | ((i5 << 6) & 7168));
                    ra3Var.p(false);
                } else if (iOrdinal != 8 || iOrdinal == 9) {
                    z5 = z5;
                    int i7 = i5;
                    ra3Var.a0(-259167675);
                    numValueOf = null;
                    if (iu0Var == iu0.c0) {
                        numValueOf = Integer.valueOf(R.drawable.ic_percentage_small_alt);
                    }
                    s69.b(new v85(i3, numValueOf, (d) oy4Var.getValue()), lu4Var, a01Var, null, ra3Var, (i7 << 3) & 896, 8);
                    ra3Var.p(false);
                } else if (iOrdinal != 36) {
                    if (iOrdinal != 38) {
                        ra3Var.a0(-258792265);
                        ra3Var.p(false);
                    } else {
                        ra3Var.a0(684360615);
                        int i8 = i5;
                        int i9 = i8 >> 6;
                        f9a.c(ht0Var, z5, a01Var, taa.m(i3), "100%", null, null, null, false, ra3Var, (i9 & 112) | (i9 & 14) | 24576 | ((i8 << 3) & 896), 480);
                        ra3Var.p(false);
                    }
                    z5 = z5;
                } else {
                    int i10 = i5;
                    boolean z7 = false;
                    ra3Var.a0(-259388395);
                    Integer num = a01Var.i;
                    if (num == null) {
                        ra3Var.a0(-259388396);
                        ra3Var.p(false);
                    } else {
                        ra3Var.a0(-259388395);
                        String strC = p6a.c(num.intValue(), ra3Var);
                        f9a.c(ht0Var, z5, a01Var, strC, strC, null, null, null, false, ra3Var, ((i10 >> 6) & 126) | ((i10 << 3) & 896), 480);
                        z7 = false;
                        ra3Var.p(false);
                    }
                    ra3Var.p(z7);
                }
                z4 = z5;
            } else {
                ra3Var.U();
                z4 = z2;
            }
            m16VarT = ra3Var.t();
            if (m16VarT != null) {
                m16VarT.d = new cd2(f, a01Var, ht0Var, z4, i, i2);
            }
        }
        i5 |= 3072;
        z2 = z;
        if ((i5 & 1171) != 1170) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (ra3Var.R(i5 & 1, z3)) {
            if (i6 != 0) {
                z5 = false;
            } else {
                z5 = z2;
            }
            if (z5) {
                lu4Var = ht0Var.e;
            } else {
                lu4Var = ht0Var.f;
            }
            objO = ra3Var.O();
            lo8Var = wk1.a;
            if (objO == lo8Var) {
                objO = j33.g(f, ra3Var);
            }
            fi5Var = (fi5) objO;
            objO2 = ra3Var.O();
            if (objO2 == lo8Var) {
                objO2 = a5a.k(d.U);
                ra3Var.k0(objO2);
            }
            oy4Var = (oy4) objO2;
            i3 = ln4.i(100.0f * f);
            Float fValueOf2 = Float.valueOf(f);
            i4 = i5 & 14;
            if (i4 == 4) {
                z6 = true;
            } else {
                z6 = false;
            }
            objO3 = ra3Var.O();
            if (z6) {
                objO3 = new cj(oy4Var, f, fi5Var, (rp1) null);
                ra3Var.k0(objO3);
            } else {
                objO3 = new cj(oy4Var, f, fi5Var, (rp1) null);
                ra3Var.k0(objO3);
            }
            f79.c((n93) objO3, ra3Var, fValueOf2);
            iOrdinal = iu0Var.ordinal();
            if (iOrdinal != 2) {
                z5 = z5;
                ra3Var.a0(-259966545);
                za9.a(f, a01Var.g, lu4Var, a01Var, null, 0.0f, ra3Var, i4 | ((i5 << 6) & 7168), 48);
                ra3Var.p(false);
            } else if (iOrdinal != 3) {
                z5 = z5;
                ra3Var.a0(-260139432);
                za9.a(f, a01Var.g, lu4Var, a01Var, null, 90.0f, ra3Var, 196608 | i4 | ((i5 << 6) & 7168), 16);
                ra3Var.p(false);
            } else if (iOrdinal != 4) {
                z5 = z5;
                ra3Var.a0(-259808755);
                sb9.a(f, a01Var.g, lu4Var, a01Var, ra3Var, i4 | ((i5 << 6) & 7168));
                ra3Var.p(false);
            } else if (iOrdinal != 8) {
                z5 = z5;
                int i11 = i5;
                ra3Var.a0(-259167675);
                numValueOf = null;
                if (iu0Var == iu0.c0) {
                    numValueOf = Integer.valueOf(R.drawable.ic_percentage_small_alt);
                }
                s69.b(new v85(i3, numValueOf, (d) oy4Var.getValue()), lu4Var, a01Var, null, ra3Var, (i11 << 3) & 896, 8);
                ra3Var.p(false);
            } else {
                z5 = z5;
                int i12 = i5;
                ra3Var.a0(-259167675);
                numValueOf = null;
                if (iu0Var == iu0.c0) {
                    numValueOf = Integer.valueOf(R.drawable.ic_percentage_small_alt);
                }
                s69.b(new v85(i3, numValueOf, (d) oy4Var.getValue()), lu4Var, a01Var, null, ra3Var, (i12 << 3) & 896, 8);
                ra3Var.p(false);
            }
            z4 = z5;
        } else {
            ra3Var.U();
            z4 = z2;
        }
        m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new cd2(f, a01Var, ht0Var, z4, i, i2);
        }
    }

    public static final void b(hy6 hy6Var) {
        int i = hy6Var.X;
        int[] iArr = hy6Var.V;
        Object[] objArr = hy6Var.W;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            Object obj = objArr[i3];
            if (obj != a) {
                if (i3 != i2) {
                    iArr[i2] = iArr[i3];
                    objArr[i2] = obj;
                    objArr[i3] = null;
                }
                i2++;
            }
        }
        hy6Var.U = false;
        hy6Var.X = i2;
    }

    public abstract void c(s96 s96Var, Object obj);

    public abstract String d();

    public void e(l96 l96Var, Object obj) {
        l96Var.getClass();
        if (obj == null) {
            return;
        }
        s96 s96VarR0 = l96Var.r0(d());
        try {
            c(s96VarR0, obj);
            s96VarR0.m0();
            q4a.c(s96VarR0, null);
            fz9.c(l96Var);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                q4a.c(s96VarR0, th);
                throw th2;
            }
        }
    }
}
