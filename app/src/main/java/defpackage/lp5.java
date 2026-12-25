package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class lp5 {
    public static final i07 a = new i07(new ba5(12));

    /* JADX WARN: Code duplicated, block: B:33:0x0057  */
    /* JADX WARN: Code duplicated, block: B:35:0x005d  */
    /* JADX WARN: Code duplicated, block: B:36:0x0060  */
    /* JADX WARN: Code duplicated, block: B:40:0x006b  */
    /* JADX WARN: Code duplicated, block: B:41:0x006d  */
    /* JADX WARN: Code duplicated, block: B:44:0x0076  */
    /* JADX WARN: Code duplicated, block: B:46:0x007a  */
    /* JADX WARN: Code duplicated, block: B:47:0x007c  */
    /* JADX WARN: Code duplicated, block: B:50:0x008b  */
    /* JADX WARN: Code duplicated, block: B:52:0x0097  */
    /* JADX WARN: Code duplicated, block: B:53:0x00af  */
    /* JADX WARN: Code duplicated, block: B:55:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:56:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:60:0x0116  */
    /* JADX WARN: Code duplicated, block: B:63:0x0124  */
    /* JADX WARN: Code duplicated, block: B:65:0x0138  */
    /* JADX WARN: Code duplicated, block: B:67:0x016e  */
    /* JADX WARN: Code duplicated, block: B:70:0x0178  */
    /* JADX WARN: Code duplicated, block: B:71:0x0186 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:72:? A[RETURN, SYNTHETIC] */
    public static final void a(final Object obj, final z83 z83Var, lu4 lu4Var, final ij1 ij1Var, ra3 ra3Var, final int i, final int i2) {
        int i3;
        final lu4 lu4Var2;
        int i4;
        boolean z;
        ij1 ij1Var2;
        m16 m16VarT;
        n93 n93Var;
        iu4 iu4Var;
        lu4 lu4Var3;
        Object objO;
        int i5;
        z83Var.getClass();
        ra3Var.c0(-1164187615);
        if ((i & 6) == 0) {
            i3 = ((i & 8) == 0 ? ra3Var.f(obj) : ra3Var.h(obj) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= ra3Var.h(z83Var) ? 32 : 16;
        }
        int i6 = i2 & 4;
        if (i6 == 0) {
            if ((i & 384) == 0) {
                lu4Var2 = lu4Var;
                i3 |= ra3Var.f(lu4Var2) ? 256 : 128;
            }
            if ((i & 3072) == 0) {
                if (ra3Var.h(ij1Var)) {
                    i5 = 2048;
                } else {
                    i5 = 1024;
                }
                i3 |= i5;
            }
            i4 = 1;
            if ((i3 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (ra3Var.R(i3 & 1, z)) {
                iu4Var = iu4.b;
                if (i6 != 0) {
                    lu4Var3 = iu4Var;
                } else {
                    lu4Var3 = lu4Var2;
                }
                if (((Boolean) ra3Var.j(a)).booleanValue()) {
                    ij1Var2 = ij1Var;
                    ra3Var.a0(-451983007);
                    ra3Var.p(false);
                    b30 b30Var = ro3.Z;
                    objO = ra3Var.O();
                    if (objO == wk1.a) {
                        objO = new sn5(7);
                        ra3Var.k0(objO);
                    }
                    ln4.b(obj, lu4Var3, (z83) objO, b30Var, "playerPartStyle", z83Var, i29.c(-1063526032, new eu1(i3, i4, ij1Var2), ra3Var), ra3Var, 1600896 | (i3 & 8) | (i3 & 14) | ((i3 >> 3) & 112) | ((i3 << 12) & 458752), 0);
                    lu4Var2 = lu4Var3;
                } else {
                    ra3Var.a0(-452128118);
                    if (oz3.d(lu4Var3, iu4Var)) {
                        ra3Var.a0(-2092793744);
                        ij1Var.h(obj, ra3Var, Integer.valueOf(((i3 >> 6) & 112) | (i3 & 14)));
                        ra3Var.p(false);
                    } else {
                        ra3Var.a0(-2092792766);
                        int i7 = i3 >> 6;
                        sn4 sn4VarD = o70.d(ro3.V, true);
                        int iHashCode = Long.hashCode(ra3Var.T);
                        qk5 qk5VarL = ra3Var.l();
                        lu4 lu4VarD = x29.d(ra3Var, lu4Var3);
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
                        ij1Var.h(obj, ra3Var, Integer.valueOf((i3 & 14) | (i7 & 112)));
                        ra3Var.p(true);
                        ra3Var.p(false);
                    }
                    ra3Var.p(false);
                    m16VarT = ra3Var.t();
                    if (m16VarT != null) {
                        return;
                    }
                    final int i8 = 0;
                    final lu4 lu4Var4 = lu4Var3;
                    n93Var = new n93() { // from class: kp5
                        @Override // defpackage.n93
                        public final Object k(Object obj2, Object obj3) {
                            int i9 = i8;
                            mm7 mm7Var = mm7.a;
                            int i10 = i;
                            switch (i9) {
                                case 0:
                                    ((Integer) obj3).getClass();
                                    int iJ = hv9.j(i10 | 1);
                                    lp5.a(obj, z83Var, lu4Var4, ij1Var, (ra3) obj2, iJ, i2);
                                    break;
                                default:
                                    ((Integer) obj3).getClass();
                                    int iJ2 = hv9.j(i10 | 1);
                                    lp5.a(obj, z83Var, lu4Var4, ij1Var, (ra3) obj2, iJ2, i2);
                                    break;
                            }
                            return mm7Var;
                        }
                    };
                }
                m16VarT.d = n93Var;
            }
            ij1Var2 = ij1Var;
            ra3Var.U();
            m16VarT = ra3Var.t();
            if (m16VarT != null) {
                final int i9 = 1;
                final ij1 ij1Var3 = ij1Var2;
                n93Var = new n93() { // from class: kp5
                    @Override // defpackage.n93
                    public final Object k(Object obj2, Object obj3) {
                        int i10 = i9;
                        mm7 mm7Var = mm7.a;
                        int i11 = i;
                        switch (i10) {
                            case 0:
                                ((Integer) obj3).getClass();
                                int iJ = hv9.j(i11 | 1);
                                lp5.a(obj, z83Var, lu4Var2, ij1Var3, (ra3) obj2, iJ, i2);
                                break;
                            default:
                                ((Integer) obj3).getClass();
                                int iJ2 = hv9.j(i11 | 1);
                                lp5.a(obj, z83Var, lu4Var2, ij1Var3, (ra3) obj2, iJ2, i2);
                                break;
                        }
                        return mm7Var;
                    }
                };
                m16VarT.d = n93Var;
            }
        }
        i3 |= 384;
        lu4Var2 = lu4Var;
        if ((i & 3072) == 0) {
            if (ra3Var.h(ij1Var)) {
                i5 = 2048;
            } else {
                i5 = 1024;
            }
            i3 |= i5;
        }
        i4 = 1;
        if ((i3 & 1171) != 1170) {
            z = true;
        } else {
            z = false;
        }
        if (ra3Var.R(i3 & 1, z)) {
            iu4Var = iu4.b;
            if (i6 != 0) {
                lu4Var3 = iu4Var;
            } else {
                lu4Var3 = lu4Var2;
            }
            if (((Boolean) ra3Var.j(a)).booleanValue()) {
                ra3Var.a0(-452128118);
                if (oz3.d(lu4Var3, iu4Var)) {
                    ra3Var.a0(-2092793744);
                    ij1Var.h(obj, ra3Var, Integer.valueOf(((i3 >> 6) & 112) | (i3 & 14)));
                    ra3Var.p(false);
                } else {
                    ra3Var.a0(-2092792766);
                    int i10 = i3 >> 6;
                    sn4 sn4VarD2 = o70.d(ro3.V, true);
                    int iHashCode2 = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL2 = ra3Var.l();
                    lu4 lu4VarD2 = x29.d(ra3Var, lu4Var3);
                    qk1.h.getClass();
                    ra3Var.e0();
                    if (ra3Var.S) {
                        ra3Var.k(u64.M0);
                    } else {
                        ra3Var.n0();
                    }
                    t58.e(m7a.a0, ra3Var, sn4VarD2);
                    t58.e(m7a.Z, ra3Var, qk5VarL2);
                    t58.e(m7a.b0, ra3Var, Integer.valueOf(iHashCode2));
                    t58.d(ra3Var);
                    t58.e(m7a.Y, ra3Var, lu4VarD2);
                    ij1Var.h(obj, ra3Var, Integer.valueOf((i3 & 14) | (i10 & 112)));
                    ra3Var.p(true);
                    ra3Var.p(false);
                }
                ra3Var.p(false);
                m16VarT = ra3Var.t();
                if (m16VarT != null) {
                    return;
                }
                final int i11 = 0;
                final lu4 lu4Var5 = lu4Var3;
                n93Var = new n93() { // from class: kp5
                    @Override // defpackage.n93
                    public final Object k(Object obj2, Object obj3) {
                        int i12 = i11;
                        mm7 mm7Var = mm7.a;
                        int i13 = i;
                        switch (i12) {
                            case 0:
                                ((Integer) obj3).getClass();
                                int iJ = hv9.j(i13 | 1);
                                lp5.a(obj, z83Var, lu4Var5, ij1Var, (ra3) obj2, iJ, i2);
                                break;
                            default:
                                ((Integer) obj3).getClass();
                                int iJ2 = hv9.j(i13 | 1);
                                lp5.a(obj, z83Var, lu4Var5, ij1Var, (ra3) obj2, iJ2, i2);
                                break;
                        }
                        return mm7Var;
                    }
                };
            } else {
                ij1Var2 = ij1Var;
                ra3Var.a0(-451983007);
                ra3Var.p(false);
                b30 b30Var2 = ro3.Z;
                objO = ra3Var.O();
                if (objO == wk1.a) {
                    objO = new sn5(7);
                    ra3Var.k0(objO);
                }
                ln4.b(obj, lu4Var3, (z83) objO, b30Var2, "playerPartStyle", z83Var, i29.c(-1063526032, new eu1(i3, i4, ij1Var2), ra3Var), ra3Var, 1600896 | (i3 & 8) | (i3 & 14) | ((i3 >> 3) & 112) | ((i3 << 12) & 458752), 0);
                lu4Var2 = lu4Var3;
            }
            m16VarT.d = n93Var;
        }
        ij1Var2 = ij1Var;
        ra3Var.U();
        m16VarT = ra3Var.t();
        if (m16VarT != null) {
            final int i12 = 1;
            final ij1 ij1Var4 = ij1Var2;
            n93Var = new n93() { // from class: kp5
                @Override // defpackage.n93
                public final Object k(Object obj2, Object obj3) {
                    int i13 = i12;
                    mm7 mm7Var = mm7.a;
                    int i14 = i;
                    switch (i13) {
                        case 0:
                            ((Integer) obj3).getClass();
                            int iJ = hv9.j(i14 | 1);
                            lp5.a(obj, z83Var, lu4Var2, ij1Var4, (ra3) obj2, iJ, i2);
                            break;
                        default:
                            ((Integer) obj3).getClass();
                            int iJ2 = hv9.j(i14 | 1);
                            lp5.a(obj, z83Var, lu4Var2, ij1Var4, (ra3) obj2, iJ2, i2);
                            break;
                    }
                    return mm7Var;
                }
            };
            m16VarT.d = n93Var;
        }
    }

    public static final List b(k21 k21Var) {
        k21Var.getClass();
        return qz8.l(k21Var.g0, k21Var.f0, k21Var.m0, k21Var.N);
    }
}
