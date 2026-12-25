package defpackage;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ta2 {
    public static final pr5 a = new pr5(30, true);

    public static final void a(ca7 ca7Var, p97 p97Var, ra3 ra3Var, int i) {
        ra3 ra3Var2;
        ra3Var.c0(1904307118);
        int i2 = (ra3Var.f(ca7Var) ? 4 : 2) | i | (ra3Var.h(p97Var) ? 32 : 16);
        if (ra3Var.R(i2 & 1, (i2 & 19) != 18)) {
            ra3Var.a0(-1009482584);
            Context context = (Context) ra3Var.j(id.b);
            ra3Var.p(false);
            int i3 = 14;
            boolean zH = ra3Var.h(p97Var) | ((i2 & 14) == 4) | ra3Var.h(context);
            Object objO = ra3Var.O();
            if (zH || objO == wk1.a) {
                objO = new ni(i3, p97Var, context, ca7Var);
                ra3Var.k0(objO);
            }
            ra3Var2 = ra3Var;
            op1.b(null, null, (z83) objO, ra3Var2, 0, 3);
        } else {
            ra3Var2 = ra3Var;
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new vo0(i, ca7Var, p97Var, 23);
        }
    }

    public static final void b(final int i, final int i2, final long j, ra3 ra3Var) {
        final int i3;
        int i4;
        m16 m16VarT;
        n93 n93Var;
        ra3Var.c0(-1240244237);
        if ((i2 & 6) == 0) {
            i3 = i;
            i4 = i2 | (ra3Var.d(i3) ? 4 : 2);
        } else {
            i3 = i;
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= ra3Var.e(j) ? 32 : 16;
        }
        if (ra3Var.R(i4 & 1, (i4 & 19) != 18)) {
            Context context = (Context) ra3Var.j(id.b);
            boolean zF = ((i4 & 14) == 4) | ra3Var.f(context);
            Object objO = ra3Var.O();
            Object obj = wk1.a;
            if (zF || objO == obj) {
                objO = Integer.valueOf(context.obtainStyledAttributes(new int[]{i3}).getResourceId(0, -1));
                ra3Var.k0(objO);
            }
            int iIntValue = ((Number) objO).intValue();
            if (iIntValue == -1) {
                m16VarT = ra3Var.t();
                if (m16VarT == null) {
                    return;
                }
                final int i5 = 1;
                n93Var = new n93() { // from class: sa2
                    @Override // defpackage.n93
                    public final Object k(Object obj2, Object obj3) {
                        int i6 = i5;
                        mm7 mm7Var = mm7.a;
                        int i7 = i2;
                        long j2 = j;
                        int i8 = i3;
                        ra3 ra3Var2 = (ra3) obj2;
                        ((Integer) obj3).getClass();
                        switch (i6) {
                            case 0:
                                ta2.b(i8, hv9.j(i7 | 1), j2, ra3Var2);
                                break;
                            default:
                                ta2.b(i8, hv9.j(i7 | 1), j2, ra3Var2);
                                break;
                        }
                        return mm7Var;
                    }
                };
            } else {
                zg5 zg5VarB = r89.b(iIntValue, ra3Var, 0);
                boolean z = (i4 & 112) == 32;
                Object objO2 = ra3Var.O();
                if (z || objO2 == obj) {
                    objO2 = j == 16 ? null : new o40(5, j);
                    ra3Var.k0(objO2);
                }
                o70.a(df9.i(nt6.i(iu4.b, np1.e), zg5VarB, null, yo1.b, 0.0f, (o40) objO2, 22), ra3Var, 0);
            }
            m16VarT.d = n93Var;
        }
        ra3Var.U();
        m16VarT = ra3Var.t();
        if (m16VarT != null) {
            final int i6 = 0;
            n93Var = new n93() { // from class: sa2
                @Override // defpackage.n93
                public final Object k(Object obj2, Object obj3) {
                    int i7 = i6;
                    mm7 mm7Var = mm7.a;
                    int i8 = i2;
                    long j2 = j;
                    int i9 = i;
                    ra3 ra3Var2 = (ra3) obj2;
                    ((Integer) obj3).getClass();
                    switch (i7) {
                        case 0:
                            ta2.b(i9, hv9.j(i8 | 1), j2, ra3Var2);
                            break;
                        default:
                            ta2.b(i9, hv9.j(i8 | 1), j2, ra3Var2);
                            break;
                    }
                    return mm7Var;
                }
            };
            m16VarT.d = n93Var;
        }
    }

    public static final void c(ca7 ca7Var, q97 q97Var, x83 x83Var, ra3 ra3Var, int i) {
        int i2;
        ra3Var.c0(-2040393164);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? ra3Var.f(ca7Var) : ra3Var.h(ca7Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? ra3Var.f(q97Var) : ra3Var.h(q97Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= ra3Var.h(x83Var) ? 256 : 128;
        }
        boolean z = false;
        if (ra3Var.R(i2 & 1, (i2 & 147) != 146)) {
            boolean z2 = (i2 & 112) == 32 || ((i2 & 64) != 0 && ra3Var.f(q97Var));
            Object objO = ra3Var.O();
            lo8 lo8Var = wk1.a;
            if (z2 || objO == lo8Var) {
                objO = new bl4(new i86(19, new up0(17, q97Var, x83Var)));
                ra3Var.k0(objO);
            }
            bl4 bl4Var = (bl4) objO;
            if ((i2 & 14) == 4 || ((i2 & 8) != 0 && ra3Var.h(ca7Var))) {
                z = true;
            }
            Object objO2 = ra3Var.O();
            if (z || objO2 == lo8Var) {
                objO2 = new o8(27, ca7Var);
                ra3Var.k0(objO2);
            }
            pg.a(bl4Var, (x83) objO2, a, i29.c(1315155414, new vo0(22, q97Var, ca7Var), ra3Var), ra3Var, 3456, 0);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new yd(ca7Var, q97Var, x83Var, i);
        }
    }

    public static final void d(lu4 lu4Var, ij1 ij1Var, ra3 ra3Var, int i) {
        int i2;
        ra3Var.c0(1392105195);
        int i3 = 2;
        if ((i & 6) == 0) {
            i2 = (ra3Var.f(lu4Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ra3Var.h(ij1Var) ? 32 : 16;
        }
        if (ra3Var.R(i2 & 1, (i2 & 19) != 18)) {
            h5a.a(lu4Var, aa7.a, ij1Var, ra3Var, ((i2 << 6) & 7168) | (i2 & 14) | 432);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new qh(lu4Var, ij1Var, i, i3);
        }
    }
}
