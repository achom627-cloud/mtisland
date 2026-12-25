package defpackage;

import android.app.Activity;
import android.content.Context;
import com.pryshedko.mtisland.R;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class cn7 {
    public static final List a = qz8.l(new pu5(R.drawable.ic_multiple_cards_filled, R.string.unlock_pro_multiple_cards, false), new pu5(R.drawable.ic_cards, R.string.unlock_pro_unlimited, false), new pu5(R.drawable.ic_paint_outline, R.string.events_edit_all, false), new pu5(R.drawable.ic_gesture_test_2, R.string.unlock_pro_gestures, false), new pu5(R.drawable.ic_widget, R.string.unlock_pro_widgets, false), new pu5(R.drawable.ic_notification, R.string.unlock_pro_notifications, false), new pu5(R.drawable.ic_fuel_updates, R.string.unlock_pro_support, false), new pu5(R.drawable.ic_big_arrow_right, R.string.unlock_pro_more, true));
    public static final float b = 16.0f;
    public static final float c = 24.0f;

    public static final void a(final lu4 lu4Var, final pu5 pu5Var, final x83 x83Var, ra3 ra3Var, final int i) {
        lu4 lu4Var2;
        pu5 pu5Var2;
        m16 m16VarT;
        n93 n93Var;
        xj1 xj1Var = m7a.Y;
        xj1 xj1Var2 = m7a.b0;
        xj1 xj1Var3 = m7a.Z;
        xj1 xj1Var4 = m7a.a0;
        ra3Var.c0(-799079157);
        int i2 = i | (ra3Var.f(lu4Var) ? 4 : 2) | (ra3Var.f(pu5Var) ? 32 : 16) | (ra3Var.h(x83Var) ? 256 : 128);
        if (ra3Var.R(i2 & 1, (i2 & 147) != 146)) {
            boolean z = pu5Var.c;
            e04 e04Var = u64.M0;
            if (z) {
                ra3Var.a0(1636667546);
                sn4 sn4VarD = o70.d(ro3.Y, false);
                int iHashCode = Long.hashCode(ra3Var.T);
                qk5 qk5VarL = ra3Var.l();
                lu4 lu4VarD = x29.d(ra3Var, lu4Var);
                qk1.h.getClass();
                ra3Var.e0();
                if (ra3Var.S) {
                    ra3Var.k(e04Var);
                } else {
                    ra3Var.n0();
                }
                t58.e(xj1Var4, ra3Var, sn4VarD);
                t58.e(xj1Var3, ra3Var, qk5VarL);
                t58.e(xj1Var2, ra3Var, Integer.valueOf(iHashCode));
                t58.d(ra3Var);
                t58.e(xj1Var, ra3Var, lu4VarD);
                c(pu5Var, x83Var, ra3Var, (i2 >> 3) & 126);
                ra3Var.p(true);
                ra3Var.p(false);
                m16VarT = ra3Var.t();
                if (m16VarT == null) {
                    return;
                }
                final int i3 = 0;
                n93Var = new n93(lu4Var, pu5Var, x83Var, i, i3) { // from class: bn7
                    public final /* synthetic */ int U;
                    public final /* synthetic */ lu4 V;
                    public final /* synthetic */ pu5 W;
                    public final /* synthetic */ x83 X;

                    {
                        this.U = i3;
                    }

                    @Override // defpackage.n93
                    public final Object k(Object obj, Object obj2) {
                        int i4 = this.U;
                        mm7 mm7Var = mm7.a;
                        x83 x83Var2 = this.X;
                        pu5 pu5Var3 = this.W;
                        lu4 lu4Var3 = this.V;
                        ra3 ra3Var2 = (ra3) obj;
                        ((Integer) obj2).getClass();
                        switch (i4) {
                            case 0:
                                cn7.a(lu4Var3, pu5Var3, x83Var2, ra3Var2, hv9.j(1));
                                break;
                            default:
                                cn7.a(lu4Var3, pu5Var3, x83Var2, ra3Var2, hv9.j(1));
                                break;
                        }
                        return mm7Var;
                    }
                };
            } else {
                lu4Var2 = lu4Var;
                pu5Var2 = pu5Var;
                ra3Var.a0(1636787671);
                ra3Var.p(false);
                lu4 lu4VarP = nt6.p(lu4Var2, 3);
                f96 f96VarA = e96.a(i18.a, ro3.f0, ra3Var, 48);
                int iHashCode2 = Long.hashCode(ra3Var.T);
                qk5 qk5VarL2 = ra3Var.l();
                lu4 lu4VarD2 = x29.d(ra3Var, lu4VarP);
                qk1.h.getClass();
                ra3Var.e0();
                if (ra3Var.S) {
                    ra3Var.k(e04Var);
                } else {
                    ra3Var.n0();
                }
                t58.e(xj1Var4, ra3Var, f96VarA);
                t58.e(xj1Var3, ra3Var, qk5VarL2);
                t58.e(xj1Var2, ra3Var, Integer.valueOf(iHashCode2));
                t58.d(ra3Var);
                t58.e(xj1Var, ra3Var, lu4VarD2);
                uq3.a(no8.e(pu5Var2.a, ra3Var, 6), null, nt6.i(ze9.m(iu4.b, 0.0f, 0.0f, 8.0f, 0.0f, 11), c), ((hn4) ra3Var.j(jn4.a)).a.f, ra3Var, 48, 0);
                vaa.a(i29.c(-676630245, new aw4(23, pu5Var2), ra3Var), ra3Var, 6);
                ra3Var.p(true);
            }
            m16VarT.d = n93Var;
        }
        lu4Var2 = lu4Var;
        pu5Var2 = pu5Var;
        ra3Var.U();
        m16VarT = ra3Var.t();
        if (m16VarT != null) {
            final int i4 = 1;
            final lu4 lu4Var3 = lu4Var2;
            final pu5 pu5Var3 = pu5Var2;
            n93Var = new n93(lu4Var3, pu5Var3, x83Var, i, i4) { // from class: bn7
                public final /* synthetic */ int U;
                public final /* synthetic */ lu4 V;
                public final /* synthetic */ pu5 W;
                public final /* synthetic */ x83 X;

                {
                    this.U = i4;
                }

                @Override // defpackage.n93
                public final Object k(Object obj, Object obj2) {
                    int i5 = this.U;
                    mm7 mm7Var = mm7.a;
                    x83 x83Var2 = this.X;
                    pu5 pu5Var4 = this.W;
                    lu4 lu4Var4 = this.V;
                    ra3 ra3Var2 = (ra3) obj;
                    ((Integer) obj2).getClass();
                    switch (i5) {
                        case 0:
                            cn7.a(lu4Var4, pu5Var4, x83Var2, ra3Var2, hv9.j(1));
                            break;
                        default:
                            cn7.a(lu4Var4, pu5Var4, x83Var2, ra3Var2, hv9.j(1));
                            break;
                    }
                    return mm7Var;
                }
            };
            m16VarT.d = n93Var;
        }
    }

    public static final void b(aq6 aq6Var, q05 q05Var, ra3 ra3Var, int i) {
        int i2;
        aq6Var.getClass();
        q05Var.getClass();
        ra3Var.c0(-305261553);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? ra3Var.f(aq6Var) : ra3Var.h(aq6Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ra3Var.h(q05Var) ? 32 : 16;
        }
        boolean z = false;
        if (ra3Var.R(i2 & 1, (i2 & 19) != 18)) {
            String strC = p6a.c(R.string.dialog_unlock_toast_purchase_error, ra3Var);
            String strC2 = p6a.c(R.string.purchase_pending_toast, ra3Var);
            Context context = (Context) ra3Var.j(id.b);
            if ((i2 & 14) == 4 || ((i2 & 8) != 0 && ra3Var.h(aq6Var))) {
                z = true;
            }
            boolean zH = ra3Var.h(q05Var) | z | ra3Var.h(context) | ra3Var.f(strC) | ra3Var.f(strC2);
            Object objO = ra3Var.O();
            if (zH || objO == wk1.a) {
                gf gfVar = new gf(aq6Var, q05Var, context, strC, strC2, null, 22);
                ra3Var.k0(gfVar);
                objO = gfVar;
            }
            f79.c((n93) objO, ra3Var, mm7.a);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new xl7(aq6Var, q05Var, i, 1);
        }
    }

    public static final void c(pu5 pu5Var, x83 x83Var, ra3 ra3Var, int i) {
        int i2;
        ra3Var.c0(1292932170);
        if ((i & 6) == 0) {
            i2 = (ra3Var.f(pu5Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ra3Var.h(x83Var) ? 32 : 16;
        }
        if (ra3Var.R(i2 & 1, (i2 & 19) != 18)) {
            fg1 fg1Var = ((hn4) ra3Var.j(jn4.a)).a;
            s86 s86VarA = t86.a(100);
            iu4 iu4Var = iu4.b;
            lu4 lu4VarE = ln8.e(iu4Var, s86VarA);
            boolean z = (i2 & 112) == 32;
            Object objO = ra3Var.O();
            if (z || objO == wk1.a) {
                objO = new v07(10, x83Var);
                ra3Var.k0(objO);
            }
            lu4 lu4VarM = ze9.m(u58.b(lu4VarE, false, null, null, (x83) objO, 15), 0.0f, 0.0f, 12.0f, 0.0f, 11);
            f96 f96VarA = e96.a(i18.a, ro3.f0, ra3Var, 48);
            int iHashCode = Long.hashCode(ra3Var.T);
            qk5 qk5VarL = ra3Var.l();
            lu4 lu4VarD = x29.d(ra3Var, lu4VarM);
            qk1.h.getClass();
            ra3Var.e0();
            if (ra3Var.S) {
                ra3Var.k(u64.M0);
            } else {
                ra3Var.n0();
            }
            t58.e(m7a.a0, ra3Var, f96VarA);
            t58.e(m7a.Z, ra3Var, qk5VarL);
            t58.e(m7a.b0, ra3Var, Integer.valueOf(iHashCode));
            t58.d(ra3Var);
            t58.e(m7a.Y, ra3Var, lu4VarD);
            uq3.a(no8.e(pu5Var.a, ra3Var, 6), null, nt6.i(ze9.m(iu4Var, 0.0f, 0.0f, 8.0f, 0.0f, 11), c), fg1Var.a, ra3Var, 48, 0);
            vaa.a(i29.c(1906791994, new ds6(13, pu5Var, fg1Var), ra3Var), ra3Var, 6);
            ra3Var.p(true);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new xq(i, pu5Var, x83Var, 20);
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0059  */
    /* JADX WARN: Code duplicated, block: B:29:0x005c  */
    /* JADX WARN: Code duplicated, block: B:32:0x0065  */
    /* JADX WARN: Code duplicated, block: B:33:0x0067  */
    /* JADX WARN: Code duplicated, block: B:36:0x0070 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:37:0x0072  */
    /* JADX WARN: Code duplicated, block: B:38:0x0075  */
    /* JADX WARN: Code duplicated, block: B:41:0x007f  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:48:0x00de  */
    /* JADX WARN: Code duplicated, block: B:49:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:52:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:53:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:56:0x0101  */
    /* JADX WARN: Code duplicated, block: B:57:0x0104  */
    /* JADX WARN: Code duplicated, block: B:60:0x0113  */
    /* JADX WARN: Code duplicated, block: B:61:0x011a  */
    /* JADX WARN: Code duplicated, block: B:64:0x012f  */
    /* JADX WARN: Code duplicated, block: B:65:0x0133  */
    /* JADX WARN: Code duplicated, block: B:68:0x015e  */
    /* JADX WARN: Code duplicated, block: B:69:0x0161  */
    /* JADX WARN: Code duplicated, block: B:75:0x0175  */
    /* JADX WARN: Code duplicated, block: B:77:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:80:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:82:? A[RETURN, SYNTHETIC] */
    public static final void d(lu4 lu4Var, om7 om7Var, boolean z, int i, x83 x83Var, ra3 ra3Var, int i2, int i3) {
        int i4;
        int i5;
        int i6;
        boolean z2;
        boolean z3;
        ra3 ra3Var2;
        m16 m16VarT;
        int i7;
        Object objO;
        lo8 lo8Var;
        lj ljVar;
        long j;
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        long j7;
        long j8;
        long j9;
        long j10;
        long j11;
        float f;
        int i8;
        boolean z4;
        boolean zH;
        Object objO2;
        lu4Var.getClass();
        ra3Var.c0(232831374);
        int i9 = (ra3Var.f(lu4Var) ? 4 : 2) | i2 | (ra3Var.f(om7Var) ? 32 : 16) | (ra3Var.g(z) ? 256 : 128);
        int i10 = i3 & 8;
        if (i10 == 0) {
            if ((i2 & 3072) == 0) {
                i4 = i;
                i9 |= ra3Var.d(i4) ? 2048 : 1024;
            }
            if (ra3Var.h(x83Var)) {
                i5 = 16384;
            } else {
                i5 = 8192;
            }
            i6 = i9 | i5;
            if ((i6 & 9363) != 9362) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (ra3Var.R(i6 & 1, z2)) {
                if (i10 != 0) {
                    i7 = 1;
                } else {
                    i7 = i4;
                }
                objO = ra3Var.O();
                lo8Var = wk1.a;
                if (objO == lo8Var) {
                    objO = pk4.a(0.0f);
                    ra3Var.k0(objO);
                }
                ljVar = (lj) objO;
                j = p58.f(ra3Var).D;
                j2 = p58.f(ra3Var).q;
                j3 = p58.f(ra3Var).a;
                j4 = p58.f(ra3Var).b;
                j5 = p58.f(ra3Var).h;
                j6 = p58.f(ra3Var).a;
                j7 = p58.f(ra3Var).h;
                j8 = p58.f(ra3Var).a;
                if (!z) {
                    j7 = j;
                }
                qz6 qz6VarB = at6.b(j7, null, null, ra3Var, 0, 14);
                if (z) {
                    j9 = j8;
                } else {
                    j9 = j2;
                }
                qz6 qz6VarB2 = at6.b(j9, null, null, ra3Var, 0, 14);
                if (z) {
                    j10 = j3;
                } else {
                    j10 = j5;
                }
                qz6 qz6VarB3 = at6.b(j10, null, null, ra3Var, 0, 14);
                if (z) {
                    j11 = j4;
                } else {
                    j11 = j6;
                }
                qz6 qz6VarB4 = at6.b(j11, null, null, ra3Var, 0, 14);
                if (z) {
                    f = st6.d;
                } else {
                    f = st6.d * 1.2f;
                }
                qz6 qz6VarA = wj.a(f, mn1.c, null, ra3Var, 0, 12);
                ra3Var2 = ra3Var;
                String str = om7Var.b;
                String str2 = om7Var.d;
                if (z) {
                    i8 = R.string.accessibility_selected;
                } else {
                    i8 = R.string.accessibility_not_selected;
                }
                String str3 = str + " " + str2 + " " + p6a.c(i8, ra3Var2);
                Boolean boolValueOf = Boolean.valueOf(z);
                if ((i6 & 896) == 256) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                zH = z4 | ra3Var2.h(ljVar);
                objO2 = ra3Var2.O();
                if (!zH || objO2 == lo8Var) {
                    z3 = z;
                    objO2 = new ot2(z3, ljVar, (rp1) null, 5);
                    ra3Var2.k0(objO2);
                } else {
                    z3 = z;
                }
                f79.c((n93) objO2, ra3Var2, boolValueOf);
                int i11 = i7;
                vaa.a(i29.c(1703755802, new t05(lu4Var, qz6VarB, t86.b(((ch2) qz6VarA.getValue()).U), str3, x83Var, om7Var, qz6VarB3, qz6VarB2, i11, qz6VarB4), ra3Var2), ra3Var2, 6);
                i4 = i11;
            } else {
                z3 = z;
                ra3Var2 = ra3Var;
                ra3Var2.U();
            }
            m16VarT = ra3Var2.t();
            if (m16VarT != null) {
                m16VarT.d = new xn1(lu4Var, om7Var, z3, i4, x83Var, i2, i3);
            }
        }
        i9 |= 3072;
        i4 = i;
        if (ra3Var.h(x83Var)) {
            i5 = 16384;
        } else {
            i5 = 8192;
        }
        i6 = i9 | i5;
        if ((i6 & 9363) != 9362) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (ra3Var.R(i6 & 1, z2)) {
            if (i10 != 0) {
                i7 = 1;
            } else {
                i7 = i4;
            }
            objO = ra3Var.O();
            lo8Var = wk1.a;
            if (objO == lo8Var) {
                objO = pk4.a(0.0f);
                ra3Var.k0(objO);
            }
            ljVar = (lj) objO;
            j = p58.f(ra3Var).D;
            j2 = p58.f(ra3Var).q;
            j3 = p58.f(ra3Var).a;
            j4 = p58.f(ra3Var).b;
            j5 = p58.f(ra3Var).h;
            j6 = p58.f(ra3Var).a;
            j7 = p58.f(ra3Var).h;
            j8 = p58.f(ra3Var).a;
            if (!z) {
                j7 = j;
            }
            qz6 qz6VarB5 = at6.b(j7, null, null, ra3Var, 0, 14);
            if (z) {
                j9 = j8;
            } else {
                j9 = j2;
            }
            qz6 qz6VarB6 = at6.b(j9, null, null, ra3Var, 0, 14);
            if (z) {
                j10 = j3;
            } else {
                j10 = j5;
            }
            qz6 qz6VarB7 = at6.b(j10, null, null, ra3Var, 0, 14);
            if (z) {
                j11 = j4;
            } else {
                j11 = j6;
            }
            qz6 qz6VarB8 = at6.b(j11, null, null, ra3Var, 0, 14);
            if (z) {
                f = st6.d * 1.2f;
            } else {
                f = st6.d;
            }
            qz6 qz6VarA2 = wj.a(f, mn1.c, null, ra3Var, 0, 12);
            ra3Var2 = ra3Var;
            String str4 = om7Var.b;
            String str5 = om7Var.d;
            if (z) {
                i8 = R.string.accessibility_selected;
            } else {
                i8 = R.string.accessibility_not_selected;
            }
            String str6 = str4 + " " + str5 + " " + p6a.c(i8, ra3Var2);
            Boolean boolValueOf2 = Boolean.valueOf(z);
            if ((i6 & 896) == 256) {
                z4 = true;
            } else {
                z4 = false;
            }
            zH = z4 | ra3Var2.h(ljVar);
            objO2 = ra3Var2.O();
            if (zH) {
                z3 = z;
                objO2 = new ot2(z3, ljVar, (rp1) null, 5);
                ra3Var2.k0(objO2);
            } else {
                z3 = z;
                objO2 = new ot2(z3, ljVar, (rp1) null, 5);
                ra3Var2.k0(objO2);
            }
            f79.c((n93) objO2, ra3Var2, boolValueOf2);
            int i12 = i7;
            vaa.a(i29.c(1703755802, new t05(lu4Var, qz6VarB5, t86.b(((ch2) qz6VarA2.getValue()).U), str6, x83Var, om7Var, qz6VarB7, qz6VarB6, i12, qz6VarB8), ra3Var2), ra3Var2, 6);
            i4 = i12;
        } else {
            z3 = z;
            ra3Var2 = ra3Var;
            ra3Var2.U();
        }
        m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new xn1(lu4Var, om7Var, z3, i4, x83Var, i2, i3);
        }
    }

    public static final void e(en7 en7Var, q05 q05Var, ra3 ra3Var, int i) {
        en7 en7Var2;
        int i2;
        en7 en7Var3;
        q05Var.getClass();
        ra3Var.c0(-939860441);
        int i3 = i | 2 | (ra3Var.h(q05Var) ? 32 : 16);
        if (ra3Var.R(i3 & 1, (i3 & 19) != 18)) {
            ra3Var.W();
            if ((i & 1) == 0 || ra3Var.A()) {
                ju7 ju7VarA = if4.a(ra3Var);
                if (ju7VarA == null) {
                    ev2.r("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    return;
                } else {
                    i2 = i3 & (-15);
                    en7Var3 = (en7) fz8.c(m26.a(en7.class), ju7VarA, o3a.c(iz8.d(ju7VarA), ra3Var), iz8.c(ju7VarA), ra3Var);
                }
            } else {
                ra3Var.U();
                i2 = i3 & (-15);
                en7Var3 = en7Var;
            }
            ra3Var.q();
            boolean zH = ra3Var.h(en7Var3) | ra3Var.h(q05Var);
            Object objO = ra3Var.O();
            lo8 lo8Var = wk1.a;
            if (zH || objO == lo8Var) {
                objO = new un6(en7Var3, q05Var, (rp1) null, 8);
                ra3Var.k0(objO);
            }
            f79.c((n93) objO, ra3Var, mm7.a);
            int i4 = i2 & 112;
            xl4.b(en7Var3.h, q05Var, ra3Var, i4);
            b(en7Var3.l, q05Var, ra3Var, i4);
            dt7 dt7Var = (dt7) ra3Var.j(xq7.f);
            oy4 oy4VarC = a5a.c(en7Var3.j, ra3Var);
            oy4 oy4VarC2 = a5a.c(en7Var3.k, ra3Var);
            Activity activity = (Activity) ra3Var.j(ye4.a);
            boolean zH2 = ra3Var.h(q05Var);
            Object objO2 = ra3Var.O();
            if (zH2 || objO2 == lo8Var) {
                objO2 = new ak4(q05Var, 26);
                ra3Var.k0(objO2);
            }
            en7Var2 = en7Var3;
            gb9.a((x83) objO2, 0.0f, false, i29.c(1162542258, new l21(q05Var, oy4VarC, en7Var3, oy4VarC2, dt7Var, activity), ra3Var), ra3Var, 3072, 6);
        } else {
            ra3Var.U();
            en7Var2 = en7Var;
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new ds6(i, en7Var2, q05Var, 14);
        }
    }
}
