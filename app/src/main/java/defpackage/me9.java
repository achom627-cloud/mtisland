package defpackage;

import android.content.Context;
import android.view.DragEvent;
import com.pryshedko.mtisland.R;
import com.pryshedko.mtisland.utils.shizuku.ShadeBlockUserService;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class me9 {
    public static final void a(w7 w7Var, ra3 ra3Var, int i) {
        w7Var.getClass();
        ra3Var.c0(281731366);
        int i2 = i | (ra3Var.h(w7Var) ? 4 : 2);
        if (ra3Var.R(i2 & 1, (i2 & 3) != 2)) {
            oy4 oy4VarC = a5a.c(w7Var.p, ra3Var);
            lu4 lu4VarE = x79.e(nt6.c, 22.0f, 0.0f, 0.0f, ra3Var, 14);
            int i3 = st6.a;
            wf5 wf5VarD = ze9.d(0.0f, 0.0f, 0.0f, x79.h(ra3Var) + 98.0f, 7);
            boolean zF = ra3Var.f(oy4VarC) | ((i2 & 14) == 4 || ra3Var.h(w7Var));
            Object objO = ra3Var.O();
            if (zF || objO == wk1.a) {
                objO = new z94(20, w7Var, oy4VarC);
                ra3Var.k0(objO);
            }
            s8a.a(lu4VarE, null, wf5VarD, null, null, null, false, null, (z83) objO, ra3Var, 0, 506);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new p7(w7Var, i, 15);
        }
    }

    public static final void b(final a01 a01Var, final a01 a01Var2, final ht0 ht0Var, final ao5 ao5Var, final boolean z, final Integer num, final int i, final long j, final long j2, final int i2, final boolean z2, final long j3, boolean z3, final String str, ra3 ra3Var, final int i3, final int i4, final int i5) {
        int i6;
        boolean z4;
        int i7;
        boolean z5;
        int i8;
        final boolean z6;
        ht0Var.getClass();
        ra3Var.c0(1781723451);
        if ((i3 & 6) == 0) {
            i6 = ((i3 & 8) == 0 ? ra3Var.f(a01Var) : ra3Var.h(a01Var) ? 4 : 2) | i3;
        } else {
            i6 = i3;
        }
        if ((i3 & 48) == 0) {
            i6 |= (i3 & 64) == 0 ? ra3Var.f(a01Var2) : ra3Var.h(a01Var2) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i6 |= (i3 & 512) == 0 ? ra3Var.f(ht0Var) : ra3Var.h(ht0Var) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i6 |= (i3 & 4096) == 0 ? ra3Var.f(ao5Var) : ra3Var.h(ao5Var) ? 2048 : 1024;
        }
        if ((i3 & 24576) == 0) {
            z4 = z;
            i6 |= ra3Var.g(z4) ? 16384 : 8192;
        } else {
            z4 = z;
        }
        if ((i3 & 196608) == 0) {
            i6 |= ra3Var.f(num) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND;
        }
        if ((i3 & 1572864) == 0) {
            i6 |= ra3Var.d(i) ? 1048576 : 524288;
        }
        if ((i3 & 12582912) == 0) {
            i6 |= ra3Var.e(j) ? 8388608 : 4194304;
        }
        if ((i3 & 100663296) == 0) {
            i6 |= ra3Var.e(j2) ? 67108864 : 33554432;
        }
        if ((i3 & 805306368) == 0) {
            i6 |= ra3Var.d(i2) ? 536870912 : 268435456;
        }
        int i9 = i6;
        if ((i4 & 6) == 0) {
            i7 = i4 | (ra3Var.g(z2) ? 4 : 2);
        } else {
            i7 = i4;
        }
        int i10 = i7 | (ra3Var.e(j3) ? 32 : 16);
        int i11 = i5 & 4096;
        if (i11 != 0) {
            i8 = i10 | 384;
            z5 = z3;
        } else {
            z5 = z3;
            i8 = i10 | (ra3Var.g(z5) ? 256 : 128);
        }
        if (ra3Var.R(i9 & 1, ((i9 & 306783379) == 306783378 && ((i8 | (ra3Var.f(str) ? 2048 : 1024)) & 1171) == 1170) ? false : true)) {
            if (i11 != 0) {
                z5 = false;
            }
            iu0 iu0Var = a01Var.a;
            iu0Var.getClass();
            final boolean z7 = z5;
            r19.a(ht0Var, a01Var.e, a01Var2.e, i29.c(10081068, new eo5(a01Var, ht0Var, i2, ao5Var, z4, iu0Var == iu0.i0 || iu0Var == iu0.O0, j, z2), ra3Var), i29.c(-1039290933, new n93() { // from class: uo5
                @Override // defpackage.n93
                public final Object k(Object obj, Object obj2) {
                    a01 a01Var3 = a01Var2;
                    iu0 iu0Var2 = a01Var3.a;
                    ra3 ra3Var2 = (ra3) obj;
                    int iIntValue = ((Integer) obj2).intValue();
                    if (ra3Var2.R(iIntValue & 1, (iIntValue & 3) != 2)) {
                        int iOrdinal = iu0Var2.ordinal();
                        ht0 ht0Var2 = ht0Var;
                        ra3 ra3Var3 = ra3Var2;
                        long j4 = j2;
                        int i12 = i;
                        if (iOrdinal == 2 || iOrdinal == 3) {
                            ra3Var3.a0(1968879027);
                            za9.a(i12 / 100.0f, a01Var3.g, ht0Var2.f, a01Var3, new ef1(j4), iu0Var2 == iu0.X ? 90.0f : 0.0f, ra3Var3, 0, 0);
                            ra3Var3.p(false);
                        } else if (iOrdinal == 9) {
                            ra3Var3.a0(1968864011);
                            s69.b(new v85(i12, Integer.valueOf(R.drawable.ic_percentage_small_alt), d.U), ht0Var2.f, a01Var3, new ef1(j4), ra3Var3, 0, 0);
                            ra3Var3.p(false);
                        } else if (iOrdinal == 40) {
                            ra3Var3.a0(1968852306);
                            ef1 ef1Var = new ef1(j4);
                            String str2 = str;
                            f9a.c(ht0Var2, false, a01Var3, str2, str2, ef1Var, null, null, false, ra3Var3, 48, 448);
                            ra3Var3.p(false);
                        } else if (iOrdinal == 37) {
                            ra3Var3.a0(1968844265);
                            long j5 = j3;
                            boolean zE = ra3Var3.e(j5 / 1000);
                            Object objO = ra3Var3.O();
                            if (zE || objO == wk1.a) {
                                objO = po8.f(j5);
                                ra3Var3.k0(objO);
                            }
                            f9a.c(ht0Var2, false, a01Var3, (String) objO, z7 ? "0:00:00" : "00:00", new ef1(j4), null, null, false, ra3Var3, 48, 448);
                            ra3Var3.p(false);
                        } else if (iOrdinal != 38) {
                            boolean z8 = z;
                            if (iOrdinal == 48) {
                                ra3Var3.a0(1968810833);
                                m79.b(ht0Var2.f, z8, a01Var3, new ef1(j4), ra3Var3, 0);
                                ra3Var3.p(false);
                            } else if (iOrdinal != 49) {
                                switch (iOrdinal) {
                                    case 16:
                                        ra3Var3.a0(1968796200);
                                        lu4 lu4Var = ht0Var2.f;
                                        Integer num2 = num;
                                        x89.a(lu4Var, a01Var3, Integer.valueOf(num2 != null ? num2.intValue() : R.drawable.ic_small_other), new ef1(j4), ra3Var3, 0, 0);
                                        ra3Var3.p(false);
                                        break;
                                    case 17:
                                        ra3Var3.a0(1968803856);
                                        m79.c(ht0Var2.f, z8, a01Var3, new ef1(j4), 0, 0.0f, 0.0f, ra3Var3, 0, 112);
                                        ra3Var3.p(false);
                                        break;
                                    case 18:
                                        ra3Var3.a0(1968837427);
                                        l79.a(ht0Var2.f, z8, a01Var3, j4, ra3Var3, 0);
                                        ra3Var3.p(false);
                                        break;
                                    default:
                                        ra3Var3.a0(906075541);
                                        ra3Var3.p(false);
                                        break;
                                }
                            } else {
                                ra3Var3.a0(1968821829);
                                if (ht0Var2.n) {
                                    ra3Var3.a0(1968822402);
                                    m79.d(ht0Var2.h, ht0Var2.d, ht0Var2.k, z8, a01Var3, new ef1(j4), ra3Var3, 0);
                                    ra3Var3.p(false);
                                } else {
                                    ra3Var3.a0(1968830416);
                                    m79.c(ht0Var2.f, z8, a01Var3, new ef1(j4), 0, 0.0f, 0.0f, ra3Var3, 0, 112);
                                    ra3Var3 = ra3Var3;
                                    ra3Var3.p(false);
                                }
                                ra3Var3.p(false);
                            }
                        } else {
                            ra3Var3.a0(1968856708);
                            f9a.c(ht0Var2, false, a01Var3, taa.m(i12), "100%", new ef1(j4), null, null, false, ra3Var3, 24624, 448);
                            ra3Var3.p(false);
                        }
                    } else {
                        ra3Var2.U();
                    }
                    return mm7.a;
                }
            }, ra3Var), ra3Var, 27648 | ((i9 >> 6) & 14));
            z6 = z7;
        } else {
            ra3Var.U();
            z6 = z5;
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new n93() { // from class: vo5
                @Override // defpackage.n93
                public final Object k(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iJ = hv9.j(i3 | 1);
                    int iJ2 = hv9.j(i4);
                    me9.b(a01Var, a01Var2, ht0Var, ao5Var, z, num, i, j, j2, i2, z2, j3, z6, str, (ra3) obj, iJ, iJ2, i5);
                    return mm7.a;
                }
            };
        }
    }

    public static final void c(fr0 fr0Var, ht0 ht0Var, ra3 ra3Var, int i) {
        int i2;
        ht0 ht0Var2;
        Object qn0Var;
        a01 a01Var;
        qx0 qx0Var;
        ra3 ra3Var2;
        oy4 oy4Var;
        oy4 oy4Var2;
        oy4 oy4Var3;
        oy4 oy4Var4;
        oy4 oy4Var5;
        fr0Var.getClass();
        ht0Var.getClass();
        ra3Var.c0(892432747);
        if ((i & 6) == 0) {
            i2 = i | ((i & 8) == 0 ? ra3Var.f(fr0Var) : ra3Var.h(fr0Var) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? ra3Var.f(ht0Var) : ra3Var.h(ht0Var) ? 32 : 16;
        }
        int i3 = i2;
        if (ra3Var.R(i3 & 1, (i3 & 19) != 18)) {
            boolean zD = j89.d(ra3Var);
            Context context = (Context) ra3Var.j(id.b);
            pg1 pg1Var = (pg1) ra3Var.j(xq7.a);
            qx0 qx0Var2 = (qx0) ra3Var.j(xq7.b);
            a01 a01VarB = fr0Var.b(context, zD, pg1Var);
            long j = a01VarB.b;
            a01 a01VarC = fr0Var.c(context, zD, pg1Var);
            long j2 = a01VarC.b;
            Object objO = ra3Var.O();
            lo8 lo8Var = wk1.a;
            if (objO == lo8Var) {
                objO = a5a.k(0);
                ra3Var.k0(objO);
            }
            oy4 oy4Var6 = (oy4) objO;
            Object objO2 = ra3Var.O();
            if (objO2 == lo8Var) {
                objO2 = a5a.k(null);
                ra3Var.k0(objO2);
            }
            oy4 oy4Var7 = (oy4) objO2;
            Object objO3 = ra3Var.O();
            if (objO3 == lo8Var) {
                objO3 = a5a.k(null);
                ra3Var.k0(objO3);
            }
            oy4 oy4Var8 = (oy4) objO3;
            Object objO4 = ra3Var.O();
            if (objO4 == lo8Var) {
                objO4 = a5a.k(0);
                ra3Var.k0(objO4);
            }
            oy4 oy4Var9 = (oy4) objO4;
            qz6 qz6VarC = wj.c(((Number) oy4Var9.getValue()).intValue(), null, ra3Var, 14);
            Object objO5 = ra3Var.O();
            if (objO5 == lo8Var) {
                objO5 = a5a.k(0L);
                ra3Var.k0(objO5);
            }
            oy4 oy4Var10 = (oy4) objO5;
            Object objO6 = ra3Var.O();
            if (objO6 == lo8Var) {
                objO6 = a5a.k(Boolean.FALSE);
                ra3Var.k0(objO6);
            }
            oy4 oy4Var11 = (oy4) objO6;
            boolean zE = ra3Var.e(j);
            Object objO7 = ra3Var.O();
            if (zE || objO7 == lo8Var) {
                objO7 = a5a.k(new ef1(j));
                ra3Var.k0(objO7);
            }
            oy4 oy4Var12 = (oy4) objO7;
            boolean zE2 = ra3Var.e(j2);
            Object objO8 = ra3Var.O();
            if (zE2 || objO8 == lo8Var) {
                objO8 = a5a.k(new ef1(j2));
                ra3Var.k0(objO8);
            }
            oy4 oy4Var13 = (oy4) objO8;
            qz6 qz6VarB = at6.b(((ef1) oy4Var12.getValue()).a, null, null, ra3Var, 0, 14);
            qz6 qz6VarB2 = at6.b(((ef1) oy4Var13.getValue()).a, null, null, ra3Var, 0, 14);
            boolean zH = ra3Var.h(qx0Var2) | ((i3 & 14) == 4 || ((i3 & 8) != 0 && ra3Var.h(fr0Var))) | ra3Var.f(oy4Var12) | ra3Var.h(a01VarB) | ra3Var.f(oy4Var13) | ra3Var.h(a01VarC);
            Object objO9 = ra3Var.O();
            if (zH || objO9 == lo8Var) {
                a01Var = a01VarC;
                qx0Var = qx0Var2;
                ra3Var2 = ra3Var;
                oy4Var = oy4Var6;
                oy4Var2 = oy4Var7;
                oy4Var3 = oy4Var8;
                qn0Var = new qn0(qx0Var, fr0Var, oy4Var12, a01VarB, oy4Var13, a01Var, oy4Var2, oy4Var3, oy4Var, (rp1) null);
                ra3Var2.k0(qn0Var);
            } else {
                qn0Var = objO9;
                oy4Var = oy4Var6;
                oy4Var2 = oy4Var7;
                oy4Var3 = oy4Var8;
                a01Var = a01VarC;
                qx0Var = qx0Var2;
                ra3Var2 = ra3Var;
            }
            f79.c((n93) qn0Var, ra3Var2, mm7.a);
            iu0 iu0Var = a01Var.a;
            boolean zH2 = ra3Var2.h(a01Var) | ra3Var2.h(qx0Var);
            Object objO10 = ra3Var2.O();
            if (zH2 || objO10 == lo8Var) {
                oy4Var4 = oy4Var10;
                oy4Var5 = oy4Var11;
                objO10 = new id1(a01Var, qx0Var, oy4Var4, oy4Var5, oy4Var9, (rp1) null);
                ra3Var2.k0(objO10);
            } else {
                oy4Var4 = oy4Var10;
                oy4Var5 = oy4Var11;
            }
            f79.c((n93) objO10, ra3Var2, iu0Var);
            ao5 ao5Var = (ao5) oy4Var3.getValue();
            yp5 yp5Var = (yp5) oy4Var2.getValue();
            boolean z = yp5Var != null ? yp5Var.d : false;
            yp5 yp5Var2 = (yp5) oy4Var2.getValue();
            Integer numValueOf = yp5Var2 != null ? Integer.valueOf(yp5Var2.f) : null;
            int iIntValue = ((Number) qz6VarC.getValue()).intValue();
            long j3 = ((ef1) qz6VarB.getValue()).a;
            long j4 = ((ef1) qz6VarB2.getValue()).a;
            int iIntValue2 = ((Number) oy4Var.getValue()).intValue();
            boolean z2 = !((ed0) ra3Var2.j(xq7.c)).Q;
            long jLongValue = ((Number) oy4Var4.getValue()).longValue();
            boolean zBooleanValue = ((Boolean) oy4Var5.getValue()).booleanValue();
            yp5 yp5Var3 = (yp5) oy4Var2.getValue();
            String str = yp5Var3 != null ? yp5Var3.e : null;
            if (str == null) {
                str = "";
            }
            ht0Var2 = ht0Var;
            b(a01VarB, a01Var, ht0Var2, ao5Var, z, numValueOf, iIntValue, j3, j4, iIntValue2, z2, jLongValue, zBooleanValue, str, ra3Var2, ((i3 << 3) & 896) | 4096, 0, 0);
        } else {
            ht0Var2 = ht0Var;
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new cd1(fr0Var, ht0Var2, i, 3);
        }
    }

    public static final long d(i86 i86Var) {
        DragEvent dragEvent = (DragEvent) i86Var.V;
        float x = dragEvent.getX();
        float y = dragEvent.getY();
        return (((long) Float.floatToRawIntBits(x)) << 32) | (((long) Float.floatToRawIntBits(y)) & 4294967295L);
    }
}
