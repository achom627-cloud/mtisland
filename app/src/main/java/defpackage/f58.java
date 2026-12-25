package defpackage;

import android.appwidget.AppWidgetHostView;
import android.appwidget.AppWidgetManager;
import android.content.Context;
import android.os.Build;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import com.pryshedko.mtisland.R;
import com.pryshedko.mtisland.utils.shizuku.ShadeBlockUserService;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class f58 {
    public static final xy6 A(int i) {
        if (i < 16) {
            i = 16;
        }
        float f = 4.6f / (i / 1000.0f);
        return new xy6(1.0f, f * f, Float.valueOf(0.003f));
    }

    public static final Object B(cc6 cc6Var, boolean z, cc6 cc6Var2, n93 n93Var) {
        Object hi1Var;
        Object objF0;
        try {
            if (n93Var instanceof u00) {
                qj7.f(2, n93Var);
                hi1Var = n93Var.k(cc6Var2, cc6Var);
            } else {
                hi1Var = o6a.e(n93Var, cc6Var2, cc6Var);
            }
        } catch (te2 e) {
            Throwable th = e.U;
            cc6Var.e0(new hi1(th, false));
            throw th;
        } catch (Throwable th2) {
            hi1Var = new hi1(th2, false);
        }
        hr1 hr1Var = hr1.U;
        if (hi1Var == hr1Var || (objF0 = cc6Var.f0(hi1Var)) == l99.b) {
            return hr1Var;
        }
        cc6Var.B0();
        if (!(objF0 instanceof hi1)) {
            return l99.b(objF0);
        }
        if (!z) {
            Throwable th3 = ((hi1) objF0).a;
            if ((th3 instanceof df7) && ((df7) th3).U == cc6Var) {
                if (hi1Var instanceof hi1) {
                    throw ((hi1) hi1Var).a;
                }
                return hi1Var;
            }
        }
        throw ((hi1) objF0).a;
    }

    public static final void a(u20 u20Var, long j, int i, s86 s86Var, lu4 lu4Var, ra3 ra3Var, int i2) {
        int i3;
        ra3 ra3Var2;
        boolean z;
        float f;
        int i4;
        long j2;
        jv3 jv3VarA;
        boolean z2;
        int i5;
        String strC;
        ra3 ra3Var3 = ra3Var;
        ra3Var3.c0(-791253154);
        if ((i2 & 6) == 0) {
            i3 = ((i2 & 8) == 0 ? ra3Var3.f(u20Var) : ra3Var3.h(u20Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= ra3Var3.e(j) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= ra3Var3.d(i) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= ra3Var3.f(s86Var) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= ra3Var3.f(lu4Var) ? 16384 : 8192;
        }
        if (ra3Var3.R(i3 & 1, (i3 & 9363) != 9362)) {
            ba1 ba1Var = u20Var.a;
            int i6 = u20Var.b;
            boolean z3 = ba1Var != ba1.U;
            int i7 = i3;
            qz6 qz6VarB = wj.b(xu9.b(i6 / 100.0f, 0.0f, 1.0f), u2a.e(0.75f, 200.0f, null, 4), "chargeLevel", ra3Var3, 3120, 20);
            if (z3) {
                ra3Var3.a0(-1441716343);
                i4 = 32;
                j2 = 0;
                z = false;
                f = 1.0f;
                jv3VarA = q5a.a(q5a.d("chargeBreath", ra3Var3, 0), 0.0f, 1.0f, u2a.b(u2a.f(1600, 0, nm2.a, 2), c46.V, 0L, 4), "chargeBreathValue", ra3Var3, 29112, 0);
                ra3Var2 = ra3Var3;
                ra3Var2.p(false);
            } else {
                ra3Var2 = ra3Var3;
                z = false;
                f = 1.0f;
                i4 = 32;
                j2 = 0;
                ra3Var2.a0(-1441469057);
                ra3Var2.p(false);
                jv3VarA = null;
            }
            lu4 lu4VarD = r48.d(ln8.e(nt6.b(lu4Var, f), s86Var), ef1.b(0.14f, j), ej9.a);
            boolean zF = ra3Var2.f(qz6VarB) | ra3Var2.f(jv3VarA) | ((i7 & 112) == i4 ? true : z);
            Object objO = ra3Var2.O();
            if (zF || objO == wk1.a) {
                objO = new jq0(jv3VarA, j, qz6VarB);
                ra3Var2.k0(objO);
            }
            lu4 lu4VarK = ze9.k(d79.b(lu4VarD, (z83) objO), 12.0f, 0.0f, 2);
            sn4 sn4VarD = o70.d(ro3.Y, z);
            int iHashCode = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL = ra3Var2.l();
            lu4 lu4VarD2 = x29.d(ra3Var2, lu4VarK);
            qk1.h.getClass();
            ra3Var2.e0();
            boolean z4 = ra3Var2.S;
            e04 e04Var = u64.M0;
            if (z4) {
                ra3Var2.k(e04Var);
            } else {
                ra3Var2.n0();
            }
            xj1 xj1Var = m7a.a0;
            t58.e(xj1Var, ra3Var2, sn4VarD);
            xj1 xj1Var2 = m7a.Z;
            t58.e(xj1Var2, ra3Var2, qk5VarL);
            Integer numValueOf = Integer.valueOf(iHashCode);
            xj1 xj1Var3 = m7a.b0;
            t58.e(xj1Var3, ra3Var2, numValueOf);
            t58.d(ra3Var2);
            xj1 xj1Var4 = m7a.Y;
            t58.e(xj1Var4, ra3Var2, lu4VarD2);
            f96 f96VarA = e96.a(i18.a, ro3.f0, ra3Var2, 48);
            int iHashCode2 = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL2 = ra3Var2.l();
            iu4 iu4Var = iu4.b;
            lu4 lu4VarD3 = x29.d(ra3Var2, iu4Var);
            ra3Var2.e0();
            if (ra3Var2.S) {
                ra3Var2.k(e04Var);
            } else {
                ra3Var2.n0();
            }
            t58.e(xj1Var, ra3Var2, f96VarA);
            t58.e(xj1Var2, ra3Var2, qk5VarL2);
            hi0.r(iHashCode2, ra3Var2, xj1Var3, ra3Var2);
            t58.e(xj1Var4, ra3Var2, lu4VarD3);
            ra3 ra3Var4 = ra3Var2;
            long j3 = j2;
            uq3.a(no8.e(z3 ? R.drawable.ic_charging_0 : R.drawable.ic_unplug_charger_0, ra3Var2, 6), null, nt6.i(iu4Var, 20.0f), j, ra3Var4, ((i7 << 6) & 7168) | 432, 0);
            h5a.b(ra3Var4, nt6.n(iu4Var, 8.0f));
            hh1 hh1VarA = gh1.a(i18.c, ro3.h0, ra3Var4, 0);
            int iHashCode3 = Long.hashCode(ra3Var4.T);
            qk5 qk5VarL3 = ra3Var4.l();
            lu4 lu4VarD4 = x29.d(ra3Var4, iu4Var);
            ra3Var4.e0();
            if (ra3Var4.S) {
                ra3Var4.k(e04Var);
            } else {
                ra3Var4.n0();
            }
            t58.e(xj1Var, ra3Var4, hh1VarA);
            t58.e(xj1Var2, ra3Var4, qk5VarL3);
            hi0.r(iHashCode3, ra3Var4, xj1Var3, ra3Var4);
            t58.e(xj1Var4, ra3Var4, lu4VarD4);
            i07 i07Var = jn4.a;
            nc7.b(i6 + "%", null, j, null, 0L, n63.d0, null, 0L, null, 0L, 0, false, 1, 0, ze9.n(((hn4) ra3Var4.j(i07Var)).b.g, i), ra3Var, ((i7 << 3) & 896) | 1572864, 24576, 114618);
            ra3Var.a0(244527072);
            long j4 = u20Var.g;
            if (j4 > j3) {
                long j5 = (j4 / 1000) / 60;
                strC = String.format(Locale.getDefault(), "%d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(j5 / 60), Long.valueOf(j5 % 60)}, 2));
                ra3Var.p(false);
                z2 = true;
            } else {
                int iOrdinal = u20Var.a.ordinal();
                if (iOrdinal != 0) {
                    z2 = true;
                    if (iOrdinal == 1) {
                        i5 = R.string.card_charging_status_ac_charging;
                    } else if (iOrdinal == 2) {
                        i5 = R.string.card_charging_status_usb_charging;
                    } else if (iOrdinal == 3) {
                        i5 = R.string.card_charging_status_wireless_charging;
                    } else {
                        if (iOrdinal != 4) {
                            ev2.m();
                            return;
                        }
                        i5 = R.string.card_charging_status_charged;
                    }
                } else {
                    z2 = true;
                    i5 = R.string.card_charging_status_not_charging;
                }
                strC = p6a.c(i5, ra3Var);
                ra3Var.p(false);
            }
            boolean z5 = z2;
            nc7.b(strC, null, ef1.b(0.8f, j), null, 0L, null, null, 0L, null, 0L, 2, false, 1, 0, ze9.n(((hn4) ra3Var.j(i07Var)).b.n, i), ra3Var, 0, 24960, 110586);
            ra3Var3 = ra3Var;
            uq1.s(ra3Var3, z5, z5, z5);
        } else {
            ra3Var3.U();
        }
        m16 m16VarT = ra3Var3.t();
        if (m16VarT != null) {
            m16VarT.d = new u91(u20Var, j, i, s86Var, lu4Var, i2, 0);
        }
    }

    public static final void b(u70 u70Var, final g21 g21Var, z83 z83Var, z83 z83Var2, ra3 ra3Var, int i) {
        int i2;
        final g21 g21Var2;
        ra3 ra3Var2;
        Object obj;
        boolean z;
        boolean z2;
        Object obj2;
        Object qVar;
        v92 v92Var;
        int i3;
        u70Var.getClass();
        g21Var.getClass();
        z83Var.getClass();
        ra3Var.c0(-2032329261);
        if ((i & 6) == 0) {
            i2 = (ra3Var.f(u70Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? ra3Var.f(g21Var) : ra3Var.h(g21Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= ra3Var.h(z83Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= ra3Var.h(z83Var2) ? 2048 : 1024;
        }
        if (ra3Var.R(i2 & 1, (i2 & 1171) != 1170)) {
            final ed0 ed0Var = (ed0) ra3Var.j(xq7.c);
            mt0 mt0Var = ed0Var.K;
            final qx0 qx0Var = (qx0) ra3Var.j(xq7.b);
            oy4 oy4VarC = a5a.c(qx0Var.V, ra3Var);
            final dc2 dc2Var = (dc2) ra3Var.j(ol1.h);
            dt7 dt7Var = (dt7) ra3Var.j(xq7.f);
            oy4 oy4VarC2 = a5a.c(qx0Var.I, ra3Var);
            Object objO = ra3Var.O();
            lo8 lo8Var = wk1.a;
            Object obj3 = objO;
            if (objO == lo8Var) {
                mc2 mc2VarE = a5a.e(new yu(oy4VarC2, 2));
                ra3Var.k0(mc2VarE);
                obj3 = mc2VarE;
            }
            qz6 qz6Var = (qz6) obj3;
            Object objO2 = ra3Var.O();
            if (objO2 == lo8Var) {
                mc2 mc2VarE2 = a5a.e(new yu(oy4VarC2, 3));
                ra3Var.k0(mc2VarE2);
                obj = mc2VarE2;
            } else {
                obj = objO2;
            }
            if (g21Var instanceof w11) {
                ra3Var.a0(1034094374);
                Object objO3 = ra3Var.O();
                Object obj4 = objO3;
                if (objO3 == lo8Var) {
                    gr1 gr1VarJ = f79.j(ra3Var);
                    ra3Var.k0(gr1VarJ);
                    obj4 = gr1VarJ;
                }
                gr1 gr1Var = (gr1) obj4;
                w11 w11Var = (w11) g21Var;
                final List list = w11Var.c;
                boolean zC = ra3Var.c(ed0Var.o) | ra3Var.d(mt0Var.ordinal());
                Object objO4 = ra3Var.O();
                Object obj5 = objO4;
                if (zC || objO4 == lo8Var) {
                    Float fValueOf = Float.valueOf(ed0Var.o);
                    ra3Var.k0(fValueOf);
                    obj5 = fValueOf;
                }
                float fFloatValue = ((Number) obj5).floatValue();
                boolean zC2 = ra3Var.c(fFloatValue) | ra3Var.f(dc2Var);
                Object objO5 = ra3Var.O();
                Object obj6 = objO5;
                if (zC2 || objO5 == lo8Var) {
                    ch2 ch2Var = new ch2(dc2Var.F0(fFloatValue));
                    ra3Var.k0(ch2Var);
                    obj6 = ch2Var;
                }
                final float f = ((ch2) obj6).U;
                int i4 = w11Var.b;
                boolean zH = ra3Var.h(list);
                Object objO6 = ra3Var.O();
                if (zH || objO6 == lo8Var) {
                    pp0 pp0Var = new pp0(0, list);
                    ra3Var.k0(pp0Var);
                    obj2 = pp0Var;
                } else {
                    obj2 = objO6;
                }
                v92 v92VarB = wg5.b(i4, (x83) obj2, ra3Var, 2);
                boolean zF = ((i2 & 896) == 256) | ra3Var.f(v92VarB) | ra3Var.h(list);
                Object objO7 = ra3Var.O();
                if (zF || objO7 == lo8Var) {
                    v92Var = v92VarB;
                    i3 = 0;
                    qVar = new q(v92Var, list, z83Var, null, 21);
                    ra3Var.k0(qVar);
                } else {
                    i3 = 0;
                    qVar = objO7;
                    v92Var = v92VarB;
                }
                f79.d(v92Var, list, (n93) qVar, ra3Var);
                boolean z3 = ((((i2 & 7168) == 2048 ? 1 : i3) | (ra3Var.h(list) ? 1 : 0)) == true ? 1 : 0) | (ra3Var.f(v92Var) ? 1 : 0);
                Object objO8 = ra3Var.O();
                Object obj7 = objO8;
                if (z3 != 0 || objO8 == lo8Var) {
                    ni niVar = new ni(4, z83Var2, list, v92Var);
                    ra3Var.k0(niVar);
                    obj7 = niVar;
                }
                f79.b(v92Var, list, (z83) obj7, ra3Var);
                dq6 dq6Var = qx0Var.G;
                boolean zF2 = ra3Var.f(oy4VarC) | ra3Var.h(dt7Var);
                Object objO9 = ra3Var.O();
                Object obj8 = objO9;
                if (zF2 || objO9 == lo8Var) {
                    rp0 rp0Var = new rp0(oy4VarC, dt7Var, i3);
                    ra3Var.k0(rp0Var);
                    obj8 = rp0Var;
                }
                p(v92Var, dq6Var, (z83) obj8, ra3Var, i3);
                xz2 xz2Var = nt6.c;
                float f2 = ed0Var.n;
                boolean zH2 = ra3Var.h(qx0Var);
                Object objO10 = ra3Var.O();
                Object obj9 = objO10;
                if (zH2 || objO10 == lo8Var) {
                    zq zqVar = new zq(qx0Var, 2);
                    ra3Var.k0(zqVar);
                    obj9 = zqVar;
                }
                z83 z83Var3 = (z83) obj9;
                boolean zF3 = ra3Var.f(oy4VarC) | ra3Var.h(dt7Var);
                Object objO11 = ra3Var.O();
                Object obj10 = objO11;
                if (zF3 || objO11 == lo8Var) {
                    rp0 rp0Var2 = new rp0(oy4VarC, dt7Var, 1);
                    ra3Var.k0(rp0Var2);
                    obj10 = rp0Var2;
                }
                z83 z83Var4 = (z83) obj10;
                boolean zH3 = ra3Var.h(gr1Var) | ra3Var.f(v92Var);
                Object objO12 = ra3Var.O();
                Object obj11 = objO12;
                if (zH3 || objO12 == lo8Var) {
                    n nVar = new n(21, gr1Var, v92Var);
                    ra3Var.k0(nVar);
                    obj11 = nVar;
                }
                z83 z83Var5 = (z83) obj11;
                xz2Var.getClass();
                z83Var3.getClass();
                z83Var4.getClass();
                z83Var5.getClass();
                final v92 v92Var2 = v92Var;
                g21Var2 = g21Var;
                g89.e(v92Var, h67.b(xz2Var, new Object[]{v92Var, Float.valueOf(f2), mt0Var}, new au1(f2, mt0Var, v92Var, z83Var4, z83Var5)), null, null, !ed0Var.Q ? 1 : 0, 4.0f, null, null, (mt0Var == mt0.W || ((Boolean) qz6Var.getValue()).booleanValue()) ? false : true, null, null, null, i29.c(847474636, new p93() { // from class: sp0
                    @Override // defpackage.p93
                    public final Object s(Object obj12, Object obj13, Object obj14, Object obj15) {
                        int iIntValue = ((Integer) obj13).intValue();
                        ra3 ra3Var3 = (ra3) obj14;
                        int iIntValue2 = ((Integer) obj15).intValue();
                        ((mg5) obj12).getClass();
                        if ((iIntValue2 & 48) == 0) {
                            iIntValue2 |= ra3Var3.d(iIntValue) ? 32 : 16;
                        }
                        if (ra3Var3.R(iIntValue2 & 1, (iIntValue2 & 145) != 144)) {
                            y31 y31Var = (y31) list.get(iIntValue);
                            lu4 lu4VarC = x29.a(iu4.b, new t71(v92Var2, iIntValue, 5)).c(nt6.c);
                            lu4 lu4VarK = ze9.k(lu4VarC, f, 0.0f, 2);
                            k21 k21Var = y31Var.a;
                            int iOrdinal = k21Var.c.ordinal();
                            qx0 qx0Var2 = qx0Var;
                            switch (iOrdinal) {
                                case 0:
                                    ra3Var3.a0(1299509975);
                                    gs9.j(qx0Var2, lu4VarK, y31Var, ra3Var3, (y31.c << 6) | 8);
                                    ra3Var3.p(false);
                                    break;
                                case 1:
                                case 3:
                                case 4:
                                    ra3Var3.a0(1300683759);
                                    if (aba.g(g21Var) != null) {
                                        ra3Var3.a0(1300797994);
                                        ed0 ed0Var2 = ed0Var;
                                        float f3 = ed0Var2.o;
                                        dc2 dc2Var2 = dc2Var;
                                        wt6.a(qx0Var2, ze9.h(lu4VarC, new wf5(dc2Var2.F0(f3), dc2Var2.F0(ed0Var2.n), dc2Var2.F0(ed0Var2.o), dc2Var2.F0(ed0Var2.U))), y31Var, true, ra3Var3, 3080 | (y31.c << 6), 0);
                                        ra3Var3.p(false);
                                    } else {
                                        ra3Var3.a0(1301556626);
                                        wt6.a(qx0Var2, lu4VarK, y31Var, false, ra3Var3, 8 | (y31.c << 6), 8);
                                        ra3Var3.p(false);
                                    }
                                    ra3Var3.p(false);
                                    break;
                                case 2:
                                    ra3Var3.a0(1299779024);
                                    g77 g77Var = k21.h1;
                                    od9.c(k21Var, lu4VarC, ra3Var3, 8);
                                    ra3Var3.p(false);
                                    break;
                                case 5:
                                case 8:
                                case 10:
                                case 11:
                                default:
                                    ra3Var3.a0(-1620564144);
                                    ra3Var3.p(false);
                                    break;
                                case 6:
                                    ra3Var3.a0(1299645817);
                                    t48.a(qx0Var2, lu4VarK, y31Var, ra3Var3, (y31.c << 6) | 8);
                                    ra3Var3.p(false);
                                    break;
                                case 7:
                                    ra3Var3.a0(1301733791);
                                    rv9.a(qx0Var2, lu4VarK, ra3Var3, 8);
                                    ra3Var3.p(false);
                                    break;
                                case 9:
                                    ra3Var3.a0(1299921841);
                                    g77 g77Var2 = k21.h1;
                                    xl4.a(k21Var, lu4VarC, ra3Var3, 8);
                                    ra3Var3.p(false);
                                    break;
                                case 12:
                                    ra3Var3.a0(1301869788);
                                    vh9.a(qx0Var2, lu4VarK, ra3Var3, 8);
                                    ra3Var3.p(false);
                                    break;
                                case 13:
                                    ra3Var3.a0(1302003677);
                                    or.b(qx0Var2, lu4VarK, ra3Var3, 8);
                                    ra3Var3.p(false);
                                    break;
                                case 14:
                                    ra3Var3.a0(1300073462);
                                    g77 g77Var3 = k21.h1;
                                    n39.b(k21Var, lu4VarC, ra3Var3, 8);
                                    ra3Var3.p(false);
                                    break;
                                case 15:
                                    ra3Var3.a0(1300340372);
                                    g77 g77Var4 = k21.h1;
                                    iv7.e(k21Var, lu4VarC, ra3Var3, 8);
                                    ra3Var3.p(false);
                                    break;
                            }
                        } else {
                            ra3Var3.U();
                        }
                        return mm7.a;
                    }
                }, ra3Var), ra3Var, 196608);
                ra3Var2 = ra3Var;
                ra3Var2.p(false);
            } else {
                g21Var2 = g21Var;
                ra3Var2 = ra3Var;
                if ((g21Var2 instanceof f21) || (g21Var2 instanceof c21)) {
                    ra3Var2.a0(1039700724);
                    float fF0 = dc2Var.F0(ed0Var.p);
                    float fF1 = dc2Var.F0(ed0Var.q);
                    final float fD = u70Var.d();
                    final float fC = u70Var.c();
                    xz2 xz2Var2 = nt6.c;
                    lu4 lu4VarJ = ze9.j(t70.a.a(xz2Var2, ro3.Z), fF1, fF0);
                    b30 b30Var = ro3.V;
                    sn4 sn4VarD = o70.d(b30Var, false);
                    int iHashCode = Long.hashCode(ra3Var2.T);
                    qk5 qk5VarL = ra3Var2.l();
                    lu4 lu4VarD = x29.d(ra3Var2, lu4VarJ);
                    qk1.h.getClass();
                    ra3Var2.e0();
                    boolean z4 = ra3Var2.S;
                    e04 e04Var = u64.M0;
                    if (z4) {
                        ra3Var2.k(e04Var);
                    } else {
                        ra3Var2.n0();
                    }
                    xj1 xj1Var = m7a.a0;
                    t58.e(xj1Var, ra3Var2, sn4VarD);
                    xj1 xj1Var2 = m7a.Z;
                    t58.e(xj1Var2, ra3Var2, qk5VarL);
                    Integer numValueOf = Integer.valueOf(iHashCode);
                    xj1 xj1Var3 = m7a.b0;
                    t58.e(xj1Var3, ra3Var2, numValueOf);
                    t58.d(ra3Var2);
                    xj1 xj1Var4 = m7a.Y;
                    t58.e(xj1Var4, ra3Var2, lu4VarD);
                    e21 e21Var = (e21) g21Var2;
                    int i5 = i2;
                    if (e21Var instanceof f21) {
                        ra3Var2.a0(180408808);
                        boolean zH4 = ra3Var2.h(qx0Var) | ((i5 & 112) == 32 || ((i5 & 64) != 0 && ra3Var2.h(g21Var2)));
                        Object objO13 = ra3Var2.O();
                        if (zH4 || objO13 == lo8Var) {
                            objO13 = new p3(29, g21Var2, qx0Var);
                            ra3Var2.k0(objO13);
                        }
                        c69.a((x83) objO13, i29.c(-1179591385, new n93() { // from class: op0
                            @Override // defpackage.n93
                            public final Object k(Object obj12, Object obj13) {
                                ra3 ra3Var3 = (ra3) obj12;
                                int iIntValue = ((Integer) obj13).intValue();
                                boolean zR = ra3Var3.R(iIntValue & 1, (iIntValue & 3) != 2);
                                mm7 mm7Var = mm7.a;
                                if (!zR) {
                                    ra3Var3.U();
                                    return mm7Var;
                                }
                                Object objO14 = ra3Var3.O();
                                lo8 lo8Var2 = wk1.a;
                                if (objO14 == lo8Var2) {
                                    objO14 = a5a.k(null);
                                    ra3Var3.k0(objO14);
                                }
                                oy4 oy4Var = (oy4) objO14;
                                qx0 qx0Var2 = qx0Var;
                                boolean zH5 = ra3Var3.h(qx0Var2);
                                g21 g21Var3 = g21Var2;
                                boolean zH6 = zH5 | ra3Var3.h(g21Var3);
                                Object objO15 = ra3Var3.O();
                                if (zH6 || objO15 == lo8Var2) {
                                    objO15 = new ni(5, qx0Var2, oy4Var, g21Var3);
                                    ra3Var3.k0(objO15);
                                }
                                f79.a(mm7Var, (z83) objO15, ra3Var3);
                                boolean z5 = ch2.a(st6.F * ((float) ((f21) g21Var3).f), 360.0f) >= 0;
                                float f3 = fD;
                                boolean zC3 = ra3Var3.c(f3);
                                float f4 = fC;
                                boolean zC4 = zC3 | ra3Var3.c(f4) | ra3Var3.g(z5);
                                Object objO16 = ra3Var3.O();
                                if (zC4 || objO16 == lo8Var2) {
                                    if (z5) {
                                        float f5 = 379.0f / f3;
                                        objO16 = new ij7(new ch2(379.0f), new ch2(f4 * f5), Float.valueOf(f5));
                                    } else {
                                        objO16 = new ij7(new ch2(f3), new ch2(f4), Float.valueOf(1.0f));
                                    }
                                    ra3Var3.k0(objO16);
                                }
                                ij7 ij7Var = (ij7) objO16;
                                float f6 = ((ch2) ij7Var.U).U;
                                float f7 = ((ch2) ij7Var.V).U;
                                float fFloatValue2 = ((Number) ij7Var.W).floatValue();
                                AppWidgetHostView appWidgetHostView = (AppWidgetHostView) oy4Var.getValue();
                                if (appWidgetHostView == null) {
                                    ra3Var3.a0(216788294);
                                    ra3Var3.p(false);
                                    return mm7Var;
                                }
                                ra3Var3.a0(216788295);
                                f58.n(appWidgetHostView, g0a.b(nt6.k(iu4.b, f6, f7), fFloatValue2, fFloatValue2), qx0Var2.l, ra3Var3, 0);
                                ra3Var3.p(false);
                                return mm7Var;
                            }
                        }, ra3Var2), ra3Var2, 390);
                        z = false;
                        ra3Var2.p(false);
                        z2 = true;
                    } else {
                        if (!(e21Var instanceof c21)) {
                            throw j33.c(-964013170, ra3Var2, false);
                        }
                        ra3Var2.a0(182360165);
                        lu4 lu4VarE = ln8.e(r48.d(iu4.b, ef1.e, t86.b(8.0f)), t86.b(8.0f));
                        boolean zH5 = ra3Var2.h(qx0Var);
                        Object objO14 = ra3Var2.O();
                        if (zH5 || objO14 == lo8Var) {
                            objO14 = new oz(qx0Var, 2);
                            ra3Var2.k0(objO14);
                        }
                        lu4 lu4VarI = ze9.i(u58.b(lu4VarE, false, null, null, (x83) objO14, 15), 8.0f);
                        sn4 sn4VarD2 = o70.d(b30Var, false);
                        int iHashCode2 = Long.hashCode(ra3Var2.T);
                        qk5 qk5VarL2 = ra3Var2.l();
                        lu4 lu4VarD2 = x29.d(ra3Var2, lu4VarI);
                        ra3Var2.e0();
                        if (ra3Var2.S) {
                            ra3Var2.k(e04Var);
                        } else {
                            ra3Var2.n0();
                        }
                        t58.e(xj1Var, ra3Var2, sn4VarD2);
                        t58.e(xj1Var2, ra3Var2, qk5VarL2);
                        hi0.r(iHashCode2, ra3Var2, xj1Var3, ra3Var2);
                        t58.e(xj1Var4, ra3Var2, lu4VarD2);
                        z = false;
                        qt9.a(((c21) g21Var2).b, xz2Var2, null, null, null, ra3Var2, 48);
                        z2 = true;
                        ra3Var2.p(true);
                        ra3Var2.p(false);
                    }
                    ra3Var2.p(z2);
                    ra3Var2.p(z);
                } else {
                    boolean z5 = g21Var2 instanceof a21;
                    if (z5 || (g21Var2 instanceof b21) || (g21Var2 instanceof z11) || (g21Var2 instanceof x11) || (g21Var2 instanceof v11) || (g21Var2 instanceof d21)) {
                        ra3Var2.a0(1043042028);
                        if (g21Var2 instanceof z11) {
                            ra3Var2.a0(1142026885);
                            w59.a(((z11) g21Var2).b, ra3Var2, 8);
                            ra3Var2.p(false);
                        } else if (z5) {
                            ra3Var2.a0(1142029979);
                            k21 k21Var = ((a21) g21Var2).b;
                            g77 g77Var = k21.h1;
                            ud9.d(k21Var, ra3Var2, 8);
                            ra3Var2.p(false);
                        } else if (g21Var2 instanceof b21) {
                            ra3Var2.a0(1142033085);
                            k21 k21Var2 = ((b21) g21Var2).b;
                            g77 g77Var2 = k21.h1;
                            ms9.b(k21Var2, false, ra3Var2, 8, 2);
                            ra3Var2.p(false);
                        } else if (g21Var2 instanceof x11) {
                            ra3Var2.a0(1142035738);
                            k21 k21Var3 = ((x11) g21Var2).b;
                            g77 g77Var3 = k21.h1;
                            no8.a(k21Var3, false, ra3Var2, 8, 2);
                            ra3Var2.p(false);
                        } else if (g21Var2 instanceof v11) {
                            ra3Var2.a0(1142038265);
                            k21 k21Var4 = ((v11) g21Var2).b;
                            g77 g77Var4 = k21.h1;
                            d9a.b(k21Var4, false, ra3Var2, 8, 2);
                            ra3Var2.p(false);
                        } else {
                            if (!(g21Var2 instanceof d21)) {
                                throw j33.c(1142025174, ra3Var2, false);
                            }
                            ra3Var2.a0(1142041900);
                            lu9.f(((d21) g21Var2).b, false, ra3Var, 0, 2);
                            ra3Var2 = ra3Var;
                            ra3Var2.p(false);
                        }
                        ra3Var2.p(false);
                    } else {
                        ra3Var2.a0(1043658029);
                        ra3Var2.p(false);
                    }
                }
            }
        } else {
            g21Var2 = g21Var;
            ra3Var2 = ra3Var;
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new k9(u70Var, g21Var2, z83Var, z83Var2, i, 2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:397:0x1010  */
    /* JADX WARN: Code duplicated, block: B:401:0x102c  */
    /* JADX WARN: Code duplicated, block: B:407:0x105b  */
    /* JADX WARN: Code duplicated, block: B:411:0x1083  */
    /* JADX WARN: Code duplicated, block: B:415:0x10ab  */
    public static final void c(int i, ra3 ra3Var) {
        Object sq0Var;
        fi5 fi5Var;
        fi5 fi5Var2;
        oy4 oy4Var;
        oy4 oy4Var2;
        oy4 oy4Var3;
        Object obj;
        Object tq0Var;
        Object uq0Var;
        fi5 fi5Var3;
        oy4 oy4Var4;
        oy4 oy4Var5;
        fi5 fi5Var4;
        fi5 fi5Var5;
        oy4 oy4Var6;
        oy4 oy4Var7;
        fi5 fi5Var6;
        oy4 oy4Var8;
        an0 an0Var;
        oy4 oy4Var9;
        oy4 oy4Var10;
        Object sq0Var2;
        oy4 oy4Var11;
        ed0 ed0Var;
        qx0 qx0Var;
        an0 an0Var2;
        dt7 dt7Var;
        oy4 oy4Var12;
        Context context;
        Object objValueOf;
        oy4 oy4Var13;
        final oy4 oy4Var14;
        ed0 ed0Var2;
        yl ylVarA;
        float f;
        hp0 hp0Var;
        int i2;
        fi5 fi5Var7;
        final ed0 ed0Var3;
        final oy4 oy4Var15;
        oy4 oy4Var16;
        lo8 lo8Var;
        lj ljVar;
        boolean z;
        final qz6 qz6Var;
        boolean zF;
        Object objO;
        boolean zF2;
        Object objO2;
        boolean zH;
        Object objO3;
        final hp0 hp0Var2;
        boolean zF3;
        Object objO4;
        boolean zF4;
        Object objO5;
        ra3 ra3Var2 = ra3Var;
        ra3Var2.c0(1610210539);
        if (ra3Var2.R(i & 1, i != 0)) {
            Object objO6 = ra3Var2.O();
            lo8 lo8Var2 = wk1.a;
            if (objO6 == lo8Var2) {
                objO6 = new kj1();
                ra3Var2.k0(objO6);
            }
            kj1 kj1Var = (kj1) objO6;
            m(kj1Var, ra3Var2, 6);
            Context context2 = (Context) ra3Var2.j(id.a());
            qx0 qx0Var2 = (qx0) ra3Var2.j(xq7.x());
            ed0 ed0Var4 = (ed0) ra3Var2.j(xq7.w());
            g06 g06VarL = qx0Var2.l();
            tz6 tz6Var = qx0Var2.x0;
            oy4 oy4VarC = a5a.c(g06VarL, ra3Var2);
            Object objO7 = ra3Var2.O();
            if (objO7 == lo8Var2) {
                objO7 = a5a.k(Boolean.FALSE);
                ra3Var2.k0(objO7);
            }
            oy4 oy4Var17 = (oy4) objO7;
            Object objO8 = ra3Var2.O();
            if (objO8 == lo8Var2) {
                objO8 = a5a.k(3000L);
                ra3Var2.k0(objO8);
            }
            final oy4 oy4Var18 = (oy4) objO8;
            oy4 oy4VarC2 = a5a.c(qx0Var2.k(), ra3Var2);
            Object objO9 = ra3Var2.O();
            if (objO9 == lo8Var2) {
                objO9 = jm9.b(ed0Var4.r().c());
                ra3Var2.k0(objO9);
            }
            fi5 fi5Var8 = (fi5) objO9;
            Object objO10 = ra3Var2.O();
            if (objO10 == lo8Var2) {
                objO10 = jm9.b(ed0Var4.r().a());
                ra3Var2.k0(objO10);
            }
            fi5 fi5Var9 = (fi5) objO10;
            Object objO11 = ra3Var2.O();
            if (objO11 == lo8Var2) {
                objO11 = a5a.k(Boolean.FALSE);
                ra3Var2.k0(objO11);
            }
            final oy4 oy4Var19 = (oy4) objO11;
            Object objO12 = ra3Var2.O();
            if (objO12 == lo8Var2) {
                objO12 = a5a.k(Boolean.FALSE);
                ra3Var2.k0(objO12);
            }
            oy4 oy4Var20 = (oy4) objO12;
            oy4 oy4VarC3 = a5a.c(qx0Var2.g(), ra3Var2);
            dt7 dt7Var2 = (dt7) ra3Var2.j(xq7.f);
            final dc2 dc2Var = (dc2) ra3Var2.j(ol1.b());
            final boolean zU = ed0Var4.u();
            dp0 dp0Var = (dp0) a5a.c(qx0Var2.f(), ra3Var2).getValue();
            int i3 = dp0.c;
            final hp0 hp0VarD = saa.d(dp0Var, ra3Var2);
            oy4 oy4VarC4 = a5a.c(tz6Var, ra3Var2);
            z83 z83VarJ = f9a.j(ra3Var2);
            oy4 oy4Var21 = oy4Var17;
            Object objO13 = ra3Var2.O();
            if (objO13 == lo8Var2) {
                objO13 = f79.j(ra3Var2);
                ra3Var2.k0(objO13);
            }
            gr1 gr1Var = (gr1) objO13;
            Object objO14 = ra3Var2.O();
            if (objO14 == lo8Var2) {
                objO14 = a5a.k(Boolean.FALSE);
                ra3Var2.k0(objO14);
            }
            oy4 oy4Var22 = (oy4) objO14;
            Object objO15 = ra3Var2.O();
            if (objO15 == lo8Var2) {
                objO15 = a5a.k(Boolean.FALSE);
                ra3Var2.k0(objO15);
            }
            oy4 oy4Var23 = (oy4) objO15;
            Object objO16 = ra3Var2.O();
            if (objO16 == lo8Var2) {
                objO16 = a5a.k(y11.a);
                ra3Var2.k0(objO16);
            }
            oy4 oy4Var24 = (oy4) objO16;
            Object objO17 = ra3Var2.O();
            if (objO17 == lo8Var2) {
                objO17 = a5a.k(wz0.a);
                ra3Var2.k0(objO17);
            }
            oy4 oy4Var25 = (oy4) objO17;
            Object objO18 = ra3Var2.O();
            if (objO18 == lo8Var2) {
                objO18 = a5a.k(Boolean.FALSE);
                ra3Var2.k0(objO18);
            }
            oy4 oy4Var26 = (oy4) objO18;
            an0 an0VarE = oaa.e(ed0Var4.k(), ra3Var2);
            boolean zF5 = ra3Var2.f(an0VarE) | ra3Var2.g(zU);
            Object objO19 = ra3Var2.O();
            if (zF5 || objO19 == lo8Var2) {
                objO19 = a5a.e(new cn0(an0VarE, zU, 1));
                ra3Var2.k0(objO19);
            }
            final qz6 qz6Var2 = (qz6) objO19;
            Object objO20 = ra3Var2.O();
            if (objO20 == lo8Var2) {
                objO20 = jm9.b(0.0f);
                ra3Var2.k0(objO20);
            }
            fi5 fi5Var10 = (fi5) objO20;
            Object objO21 = ra3Var2.O();
            if (objO21 == lo8Var2) {
                objO21 = jm9.b(1.0f);
                ra3Var2.k0(objO21);
            }
            fi5 fi5Var11 = (fi5) objO21;
            mt0 mt0VarI = ed0Var4.i();
            Object objO22 = ra3Var2.O();
            rp1 rp1Var = null;
            if (objO22 == lo8Var2) {
                objO22 = a5a.k(null);
                ra3Var2.k0(objO22);
            }
            oy4 oy4Var27 = (oy4) objO22;
            Object objO23 = ra3Var2.O();
            if (objO23 == lo8Var2) {
                objO23 = a5a.k(Boolean.FALSE);
                ra3Var2.k0(objO23);
            }
            oy4 oy4Var28 = (oy4) objO23;
            Object objO24 = ra3Var2.O();
            int i4 = 23;
            if (objO24 == lo8Var2) {
                objO24 = a5a.k(new e4(i4));
                ra3Var2.k0(objO24);
            }
            oy4 oy4Var29 = (oy4) objO24;
            bx6 bx6Var = (bx6) ra3Var2.j(ol1.c());
            oy4 oy4VarC5 = a5a.c(qx0Var2.e(), ra3Var2);
            oy4 oy4VarC6 = a5a.c(qx0Var2.i(), ra3Var2);
            boolean zF6 = ra3Var2.f(oy4VarC5) | ra3Var2.f(dc2Var) | ra3Var2.f(oy4VarC6) | ra3Var2.f(oy4VarC3) | ra3Var2.h(qx0Var2) | ra3Var2.h(ed0Var4) | ra3Var2.f(an0VarE);
            Object objO25 = ra3Var2.O();
            if (zF6 || objO25 == lo8Var2) {
                fi5Var = fi5Var8;
                fi5Var2 = fi5Var9;
                sq0Var = new sq0(oy4Var24, oy4VarC5, dc2Var, oy4VarC6, oy4VarC3, qx0Var2, ed0Var4, fi5Var, fi5Var10, oy4Var25, an0VarE, fi5Var2, (rp1) null);
                oy4Var = oy4VarC6;
                oy4Var2 = oy4VarC3;
                fi5Var10 = fi5Var10;
                oy4Var3 = oy4Var25;
                ra3Var2.k0(sq0Var);
            } else {
                sq0Var = objO25;
                oy4Var2 = oy4VarC3;
                oy4Var = oy4VarC6;
                fi5Var = fi5Var8;
                fi5Var2 = fi5Var9;
                oy4Var3 = oy4Var25;
            }
            mm7 mm7Var = mm7.a;
            f79.c((n93) sq0Var, ra3Var2, mm7Var);
            Object value = oy4VarC2.getValue();
            boolean zH2 = ra3Var2.h(ed0Var4) | ra3Var2.f(oy4VarC2) | ra3Var2.h(qx0Var2) | ra3Var2.f(r26);
            Object objO26 = ra3Var2.O();
            if (zH2 || objO26 == lo8Var2) {
                obj = value;
                tq0Var = new tq0(ed0Var4, oy4VarC2, qx0Var2, oy4Var3, fi5Var10, r26, null);
                ra3Var2.k0(tq0Var);
            } else {
                tq0Var = objO26;
                obj = value;
            }
            f79.c((n93) tq0Var, ra3Var2, obj);
            Object value2 = oy4Var2.getValue();
            oy4 oy4Var30 = oy4Var2;
            boolean zF7 = ra3Var2.f(oy4Var2) | ra3Var2.f(z83VarJ) | ra3Var2.h(ed0Var4) | ra3Var2.f(oy4VarC4) | ra3Var2.f(oy4VarC2) | ra3Var2.f(oy4VarC5) | ra3Var2.f(dc2Var) | ra3Var2.f(oy4Var) | ra3Var2.f(r26) | ra3Var2.h(qx0Var2) | ra3Var2.f(bx6Var) | ra3Var2.f(oy4VarC) | ra3Var2.h(dt7Var2);
            Object objO27 = ra3Var2.O();
            if (zF7 || objO27 == lo8Var2) {
                fi5Var3 = fi5Var10;
                oy4Var4 = oy4Var22;
                oy4Var5 = oy4Var23;
                fi5Var4 = fi5Var2;
                fi5Var5 = fi5Var;
                oy4 oy4Var31 = oy4Var3;
                uq0Var = new uq0(oy4Var30, oy4Var4, oy4Var5, oy4VarC4, ed0Var4, oy4VarC2, oy4Var27, oy4Var31, oy4Var26, fi5Var11, qx0Var2, oy4Var24, oy4Var21, oy4Var18, oy4Var19, bx6Var, oy4Var20, z83VarJ, kj1Var, dc2Var, fi5Var5, fi5Var4, oy4VarC5, oy4Var, fi5Var3, r26, oy4VarC, dt7Var2, null);
                oy4Var6 = oy4Var30;
                oy4Var7 = oy4VarC4;
                oy4Var27 = oy4Var27;
                oy4Var3 = oy4Var31;
                fi5Var6 = fi5Var11;
                oy4Var8 = oy4Var24;
                oy4Var21 = oy4Var21;
                an0Var = r26;
                oy4Var9 = oy4VarC;
                oy4Var10 = oy4Var26;
                ra3Var2.k0(uq0Var);
            } else {
                uq0Var = objO27;
                oy4Var9 = oy4VarC;
                an0Var = an0VarE;
                fi5Var3 = fi5Var10;
                oy4Var8 = oy4Var24;
                oy4Var4 = oy4Var22;
                oy4Var5 = oy4Var23;
                oy4Var10 = oy4Var26;
                fi5Var6 = fi5Var11;
                oy4Var7 = oy4VarC4;
                oy4Var6 = oy4Var30;
                fi5Var5 = fi5Var;
                fi5Var4 = fi5Var2;
            }
            f79.c((n93) uq0Var, ra3Var2, value2);
            Object value3 = oy4Var7.getValue();
            oy4 oy4Var32 = oy4Var6;
            boolean zF8 = ra3Var2.f(z83VarJ) | ra3Var2.h(ed0Var4) | ra3Var2.f(oy4Var7) | ra3Var2.h(qx0Var2) | ra3Var2.f(oy4Var6) | ra3Var2.f(oy4VarC2) | ra3Var2.h(gr1Var) | ra3Var2.f(an0Var) | ra3Var2.f(oy4Var9) | ra3Var2.h(r43);
            oy4 oy4Var33 = oy4Var9;
            Object objO28 = ra3Var2.O();
            if (zF8 || objO28 == lo8Var2) {
                oy4 oy4Var34 = oy4Var7;
                an0 an0Var3 = an0Var;
                oy4Var11 = oy4Var32;
                ed0Var = ed0Var4;
                sq0Var2 = new sq0(oy4Var34, oy4Var5, qx0Var2, oy4Var4, oy4Var11, oy4Var3, ed0Var, oy4VarC2, gr1Var, an0Var3, z83VarJ, oy4Var33, r43, null);
                qx0Var = qx0Var2;
                an0Var2 = an0Var3;
                dt7Var = r43;
                oy4Var12 = oy4Var34;
                ra3Var2.k0(sq0Var2);
            } else {
                sq0Var2 = objO28;
                dt7Var = dt7Var2;
                qx0Var = qx0Var2;
                oy4Var12 = oy4Var7;
                an0Var2 = an0Var;
                oy4Var11 = oy4Var32;
                ed0Var = ed0Var4;
            }
            f79.c((n93) sq0Var2, ra3Var2, value3);
            ns1 ns1Var = mn1.a;
            final float fC = dc2Var.C(12.0f);
            final float fC2 = dc2Var.C(40.0f);
            Object objO29 = ra3Var2.O();
            if (objO29 == lo8Var2) {
                objO29 = Float.valueOf(ed0Var.s().e);
                ra3Var2.k0(objO29);
            }
            float fFloatValue = ((Number) objO29).floatValue();
            Object objO30 = ra3Var2.O();
            if (objO30 == lo8Var2) {
                objO30 = Float.valueOf(ed0Var.s().f);
                ra3Var2.k0(objO30);
            }
            float fFloatValue2 = ((Number) objO30).floatValue();
            Object objO31 = ra3Var2.O();
            if (objO31 == lo8Var2) {
                objO31 = Float.valueOf(ed0Var.s().c());
                ra3Var2.k0(objO31);
            }
            float fFloatValue3 = ((Number) objO31).floatValue();
            Object objO32 = ra3Var2.O();
            if (objO32 == lo8Var2) {
                objO32 = Float.valueOf(ed0Var.s().a());
                ra3Var2.k0(objO32);
            }
            float fFloatValue4 = ((Number) objO32).floatValue();
            boolean z2 = ed0Var.v().w;
            boolean zG = ra3Var2.g(z2);
            Object objO33 = ra3Var2.O();
            if (zG || objO33 == lo8Var2) {
                objO33 = Float.valueOf(ed0Var.s().g);
                ra3Var2.k0(objO33);
            }
            float fFloatValue5 = ((Number) objO33).floatValue();
            boolean zG2 = ra3Var2.g(z2);
            Object objO34 = ra3Var2.O();
            if (zG2 || objO34 == lo8Var2) {
                objO34 = Float.valueOf(ed0Var.s().b());
                ra3Var2.k0(objO34);
            }
            float fFloatValue6 = ((Number) objO34).floatValue();
            boolean zF9 = ra3Var2.f(dc2Var);
            Object objO35 = ra3Var2.O();
            if (zF9 || objO35 == lo8Var2) {
                context = context2;
                objValueOf = Float.valueOf(xq7.i(context, 60));
                ra3Var2.k0(objValueOf);
            } else {
                objValueOf = objO35;
                context = context2;
            }
            fi5 fi5Var12 = fi5Var6;
            final an0 an0Var4 = an0Var2;
            ed0 ed0Var5 = ed0Var;
            oy4 oy4Var35 = oy4Var8;
            dt7 dt7Var3 = dt7Var;
            Context context3 = context;
            rs1 rs1VarA = o79.a(fFloatValue, fFloatValue2, fFloatValue3, fFloatValue4, fFloatValue5, fFloatValue6, ((Number) objValueOf).floatValue(), zU, ra3Var2, 3510);
            oy4 oy4VarC7 = a5a.c(qx0Var.h(), ra3Var2);
            oy4 oy4VarC8 = a5a.c(qx0Var.m(), ra3Var2);
            Object objO36 = ra3Var2.O();
            if (objO36 == lo8Var2) {
                oy4 oy4Var36 = oy4Var11;
                oy4Var14 = oy4Var28;
                oy4Var13 = oy4Var36;
                objO36 = a5a.e(new hg(oy4Var28, oy4Var36, oy4Var10, oy4VarC7, oy4VarC8, 1));
                ra3Var2.k0(objO36);
            } else {
                oy4Var13 = oy4Var11;
                oy4Var14 = oy4Var28;
            }
            qz6 qz6Var3 = (qz6) objO36;
            Object objO37 = ra3Var2.O();
            if (objO37 == lo8Var2) {
                objO37 = pk4.a(0.0f);
                ra3Var2.k0(objO37);
            }
            final lj ljVar2 = (lj) objO37;
            Boolean bool = (Boolean) qz6Var3.getValue();
            bool.getClass();
            boolean zH3 = ra3Var2.h(ljVar2) | ra3Var2.h(ed0Var5);
            Object objO38 = ra3Var2.O();
            if (zH3 || objO38 == lo8Var2) {
                q qVar = new q(ljVar2, ed0Var5, qz6Var3, rp1Var, 22);
                ed0Var2 = ed0Var5;
                ra3Var2.k0(qVar);
                objO38 = qVar;
            } else {
                ed0Var2 = ed0Var5;
            }
            f79.c((n93) objO38, ra3Var2, bool);
            boolean zF10 = ra3Var2.f(dc2Var);
            Object objO39 = ra3Var2.O();
            if (zF10 || objO39 == lo8Var2) {
                objO39 = Float.valueOf(xq7.j(st6.a(), context3));
                ra3Var2.k0(objO39);
            }
            final float fFloatValue7 = ((Number) objO39).floatValue();
            float f2 = -fFloatValue7;
            final float fW = dc2Var.W(st6.b());
            y31 y31Var = (y31) oy4Var27.getValue();
            Object objO40 = ra3Var2.O();
            int i5 = 7;
            if (objO40 == lo8Var2) {
                objO40 = a5a.e(new e5(i5, (Object) oy4Var27, (Object) oy4Var19, (Object) ljVar2));
                ra3Var2.k0(objO40);
            }
            qz6 qz6Var4 = (qz6) objO40;
            boolean zH4 = ra3Var2.h(qx0Var);
            Object objO41 = ra3Var2.O();
            if (zH4 || objO41 == lo8Var2) {
                objO41 = new he(1, qx0Var);
                ra3Var2.k0(objO41);
            }
            iu4 iu4Var = iu4.b;
            lu4 lu4VarA = h67.a(iu4Var, mm7Var, (PointerInputEventHandler) objO41);
            b30 b30Var = ro3.V;
            sn4 sn4VarD = o70.d(b30Var, false);
            int iHashCode = Long.hashCode(l29.c(ra3Var2));
            qk5 qk5VarY = ra3Var2.y();
            lu4 lu4VarD = x29.d(ra3Var2, lu4VarA);
            qk1.h.getClass();
            ra3Var2.e0();
            boolean zC = ra3Var2.C();
            e04 e04Var = u64.M0;
            if (zC) {
                ra3Var2.k(e04Var);
            } else {
                ra3Var2.n0();
            }
            xj1 xj1Var = m7a.a0;
            t58.e(xj1Var, ra3Var2, sn4VarD);
            xj1 xj1Var2 = m7a.Z;
            t58.e(xj1Var2, ra3Var2, qk5VarY);
            Integer numValueOf = Integer.valueOf(iHashCode);
            xj1 xj1Var3 = m7a.b0;
            t58.e(xj1Var3, ra3Var2, numValueOf);
            t58.d(ra3Var2);
            xj1 xj1Var4 = m7a.Y;
            t58.e(xj1Var4, ra3Var2, lu4VarD);
            boolean zBooleanValue = ((Boolean) a5a.c(qx0Var.j(), ra3Var2).getValue()).booleanValue();
            float f3 = zBooleanValue ? 1.06f : 1.0f;
            ed0 ed0Var6 = ed0Var2;
            if (zBooleanValue) {
                ra3Var2.a0(1116351468);
                ylVarA = u2a.f((int) (((yt7) ra3Var2.j(ol1.d())).c() * 0.8f), 0, new ns1(0.2f, 0.0f, 0.0f, 1.0f), 2);
                ra3Var2.s();
            } else {
                ra3Var2.a0(1116357897);
                ra3Var2.s();
                ylVarA = A(ed0Var6.j());
            }
            final oy4 oy4Var37 = oy4Var13;
            qz6 qz6VarB = wj.b(f3, ylVarA, "scaleAnim", ra3Var, 3072, 20);
            ic1 ic1VarY = y(ra3Var);
            Context context4 = (Context) ra3Var.j(id.a());
            boolean zD = j89.d(ra3Var);
            pg1 pg1Var = (pg1) ra3Var.j(xq7.a);
            oy4 oy4VarN = a5a.n(Boolean.valueOf(zD), ra3Var);
            oy4 oy4VarN2 = a5a.n(pg1Var, ra3Var);
            boolean zF11 = ra3Var.f(qx0Var);
            Object objO42 = ra3Var.O();
            if (zF11 || objO42 == lo8Var2) {
                f = f2;
                yq0 yq0Var = new yq0(tz6Var, context4, oy4VarN, oy4VarN2, 0);
                ra3Var.k0(yq0Var);
                objO42 = yq0Var;
            } else {
                f = f2;
            }
            t13 t13Var = (t13) objO42;
            lu4 lu4VarC = nt6.c(iu4Var, 1.0f);
            b3a.b(lu4VarC, t13Var, ra3Var);
            sn4 sn4VarD2 = o70.d(b30Var, false);
            int iHashCode2 = Long.hashCode(l29.c(ra3Var));
            qk5 qk5VarY2 = ra3Var.y();
            lu4 lu4VarD2 = x29.d(ra3Var, lu4VarC);
            ra3Var.e0();
            if (ra3Var.C()) {
                ra3Var.k(e04Var);
            } else {
                ra3Var.n0();
            }
            t58.e(xj1Var, ra3Var, sn4VarD2);
            t58.e(xj1Var2, ra3Var, qk5VarY2);
            hi0.r(iHashCode2, ra3Var, xj1Var3, ra3Var);
            t58.e(xj1Var4, ra3Var, lu4VarD2);
            lu4 lu4VarC2 = nt6.c(iu4Var, 1.0f);
            boolean zF12 = ra3Var.f(qz6Var2);
            Object objO43 = ra3Var.O();
            if (zF12 || objO43 == lo8Var2) {
                objO43 = new yu(qz6Var2, 22);
                ra3Var.k0(objO43);
            }
            x83 x83Var = (x83) objO43;
            boolean zH5 = ra3Var.h(hp0VarD) | ra3Var.f(dc2Var) | ra3Var.c(fC2) | ra3Var.c(fC) | ra3Var.f(qz6Var2);
            Object objO44 = ra3Var.O();
            if (zH5 || objO44 == lo8Var2) {
                final int i6 = 7;
                objO44 = new x83() { // from class: qp0
                    @Override // defpackage.x83
                    public final Object c() {
                        float fG;
                        int i7 = i6;
                        float f4 = fC;
                        float f5 = fC2;
                        dc2 dc2Var2 = dc2Var;
                        hp0 hp0Var3 = hp0VarD;
                        qz6 qz6Var5 = qz6Var2;
                        switch (i7) {
                            case 0:
                                fG = f58.g(hp0Var3, dc2Var2, f5, f4, (rs1) qz6Var5.getValue());
                                break;
                            case 1:
                                fG = f58.g(hp0Var3, dc2Var2, f5, f4, (rs1) qz6Var5.getValue());
                                break;
                            case 2:
                                fG = f58.g(hp0Var3, dc2Var2, f5, f4, (rs1) qz6Var5.getValue());
                                break;
                            case 3:
                                fG = f58.g(hp0Var3, dc2Var2, f5, f4, (rs1) qz6Var5.getValue());
                                break;
                            case 4:
                                fG = f58.g(hp0Var3, dc2Var2, f5, f4, (rs1) qz6Var5.getValue());
                                break;
                            case 5:
                                fG = f58.g(hp0Var3, dc2Var2, f5, f4, (rs1) qz6Var5.getValue());
                                break;
                            case 6:
                                fG = f58.g(hp0Var3, dc2Var2, f5, f4, (rs1) qz6Var5.getValue());
                                break;
                            case 7:
                                fG = f58.g(hp0Var3, dc2Var2, f5, f4, (rs1) qz6Var5.getValue());
                                break;
                            case 8:
                                fG = f58.g(hp0Var3, dc2Var2, f5, f4, (rs1) qz6Var5.getValue());
                                break;
                            default:
                                fG = f58.g(hp0Var3, dc2Var2, f5, f4, (rs1) qz6Var5.getValue());
                                break;
                        }
                        return Float.valueOf(fG);
                    }
                };
                hp0Var = hp0VarD;
                ra3Var.k0(objO44);
            } else {
                hp0Var = hp0VarD;
            }
            lu4 lu4VarW = w(lu4VarC2, x83Var, (x83) objO44);
            boolean zF13 = ra3Var.f(qz6Var2);
            Object objO45 = ra3Var.O();
            if (zF13 || objO45 == lo8Var2) {
                objO45 = new yu(qz6Var2, 26);
                ra3Var.k0(objO45);
            }
            final float f4 = f;
            o70.a(vz0.d(lu4VarW, (x83) objO45, t13Var, false, ra3Var, 0, 252), ra3Var, 0);
            lu4 lu4VarC3 = nt6.c(iu4Var, 1.0f);
            boolean zF14 = ra3Var.f(qz6Var2);
            Object objO46 = ra3Var.O();
            if (zF14 || objO46 == lo8Var2) {
                objO46 = new yu(qz6Var2, 27);
                ra3Var.k0(objO46);
            }
            x83 x83Var2 = (x83) objO46;
            boolean zH6 = ra3Var.h(hp0Var) | ra3Var.f(dc2Var) | ra3Var.c(fC2) | ra3Var.c(fC) | ra3Var.f(qz6Var2);
            Object objO47 = ra3Var.O();
            if (zH6 || objO47 == lo8Var2) {
                final int i7 = 8;
                final hp0 hp0Var3 = hp0Var;
                objO47 = new x83() { // from class: qp0
                    @Override // defpackage.x83
                    public final Object c() {
                        float fG;
                        int i8 = i7;
                        float f5 = fC;
                        float f6 = fC2;
                        dc2 dc2Var2 = dc2Var;
                        hp0 hp0Var4 = hp0Var3;
                        qz6 qz6Var5 = qz6Var2;
                        switch (i8) {
                            case 0:
                                fG = f58.g(hp0Var4, dc2Var2, f6, f5, (rs1) qz6Var5.getValue());
                                break;
                            case 1:
                                fG = f58.g(hp0Var4, dc2Var2, f6, f5, (rs1) qz6Var5.getValue());
                                break;
                            case 2:
                                fG = f58.g(hp0Var4, dc2Var2, f6, f5, (rs1) qz6Var5.getValue());
                                break;
                            case 3:
                                fG = f58.g(hp0Var4, dc2Var2, f6, f5, (rs1) qz6Var5.getValue());
                                break;
                            case 4:
                                fG = f58.g(hp0Var4, dc2Var2, f6, f5, (rs1) qz6Var5.getValue());
                                break;
                            case 5:
                                fG = f58.g(hp0Var4, dc2Var2, f6, f5, (rs1) qz6Var5.getValue());
                                break;
                            case 6:
                                fG = f58.g(hp0Var4, dc2Var2, f6, f5, (rs1) qz6Var5.getValue());
                                break;
                            case 7:
                                fG = f58.g(hp0Var4, dc2Var2, f6, f5, (rs1) qz6Var5.getValue());
                                break;
                            case 8:
                                fG = f58.g(hp0Var4, dc2Var2, f6, f5, (rs1) qz6Var5.getValue());
                                break;
                            default:
                                fG = f58.g(hp0Var4, dc2Var2, f6, f5, (rs1) qz6Var5.getValue());
                                break;
                        }
                        return Float.valueOf(fG);
                    }
                };
                ra3Var.k0(objO47);
            }
            lu4 lu4VarW2 = w(lu4VarC3, x83Var2, (x83) objO47);
            boolean zF15 = ra3Var.f(qz6Var2);
            Object objO48 = ra3Var.O();
            if (zF15 || objO48 == lo8Var2) {
                objO48 = new yu(qz6Var2, 28);
                ra3Var.k0(objO48);
            }
            int i8 = 0;
            o70.a(hu0.a(lu4VarW2, (x83) objO48, t13Var, false, ra3Var, 0, 508), ra3Var, 0);
            lu4 lu4VarC4 = nt6.c(iu4Var, 1.0f);
            boolean zF16 = ra3Var.f(qz6Var2);
            Object objO49 = ra3Var.O();
            if (zF16 || objO49 == lo8Var2) {
                objO49 = new fq0(qz6Var2, i8);
                ra3Var.k0(objO49);
            }
            x83 x83Var3 = (x83) objO49;
            boolean zH7 = ra3Var.h(hp0Var) | ra3Var.f(dc2Var) | ra3Var.c(fC2) | ra3Var.c(fC) | ra3Var.f(qz6Var2);
            Object objO50 = ra3Var.O();
            if (zH7 || objO50 == lo8Var2) {
                final int i9 = 9;
                final hp0 hp0Var4 = hp0Var;
                objO50 = new x83() { // from class: qp0
                    @Override // defpackage.x83
                    public final Object c() {
                        float fG;
                        int i10 = i9;
                        float f5 = fC;
                        float f6 = fC2;
                        dc2 dc2Var2 = dc2Var;
                        hp0 hp0Var5 = hp0Var4;
                        qz6 qz6Var5 = qz6Var2;
                        switch (i10) {
                            case 0:
                                fG = f58.g(hp0Var5, dc2Var2, f6, f5, (rs1) qz6Var5.getValue());
                                break;
                            case 1:
                                fG = f58.g(hp0Var5, dc2Var2, f6, f5, (rs1) qz6Var5.getValue());
                                break;
                            case 2:
                                fG = f58.g(hp0Var5, dc2Var2, f6, f5, (rs1) qz6Var5.getValue());
                                break;
                            case 3:
                                fG = f58.g(hp0Var5, dc2Var2, f6, f5, (rs1) qz6Var5.getValue());
                                break;
                            case 4:
                                fG = f58.g(hp0Var5, dc2Var2, f6, f5, (rs1) qz6Var5.getValue());
                                break;
                            case 5:
                                fG = f58.g(hp0Var5, dc2Var2, f6, f5, (rs1) qz6Var5.getValue());
                                break;
                            case 6:
                                fG = f58.g(hp0Var5, dc2Var2, f6, f5, (rs1) qz6Var5.getValue());
                                break;
                            case 7:
                                fG = f58.g(hp0Var5, dc2Var2, f6, f5, (rs1) qz6Var5.getValue());
                                break;
                            case 8:
                                fG = f58.g(hp0Var5, dc2Var2, f6, f5, (rs1) qz6Var5.getValue());
                                break;
                            default:
                                fG = f58.g(hp0Var5, dc2Var2, f6, f5, (rs1) qz6Var5.getValue());
                                break;
                        }
                        return Float.valueOf(fG);
                    }
                };
                ra3Var.k0(objO50);
            }
            lu4 lu4VarW3 = w(lu4VarC4, x83Var3, (x83) objO50);
            boolean zF17 = ra3Var.f(qz6Var2);
            Object objO51 = ra3Var.O();
            int i10 = 4;
            if (zF17 || objO51 == lo8Var2) {
                objO51 = new fq0(qz6Var2, i10);
                ra3Var.k0(objO51);
            }
            o70.a(n01.d(lu4VarW3, (x83) objO51, t13Var, false, ra3Var, 0, 124), ra3Var, 0);
            lu4 lu4VarC5 = nt6.c(iu4Var, 1.0f);
            boolean zF18 = ra3Var.f(qz6Var2);
            Object objO52 = ra3Var.O();
            int i11 = 5;
            if (zF18 || objO52 == lo8Var2) {
                objO52 = new fq0(qz6Var2, i11);
                ra3Var.k0(objO52);
            }
            x83 x83Var4 = (x83) objO52;
            boolean zH8 = ra3Var.h(hp0Var) | ra3Var.f(dc2Var) | ra3Var.c(fC2) | ra3Var.c(fC) | ra3Var.f(qz6Var2);
            Object objO53 = ra3Var.O();
            if (zH8 || objO53 == lo8Var2) {
                final int i12 = 0;
                final hp0 hp0Var5 = hp0Var;
                objO53 = new x83() { // from class: qp0
                    @Override // defpackage.x83
                    public final Object c() {
                        float fG;
                        int i13 = i12;
                        float f5 = fC;
                        float f6 = fC2;
                        dc2 dc2Var2 = dc2Var;
                        hp0 hp0Var6 = hp0Var5;
                        qz6 qz6Var5 = qz6Var2;
                        switch (i13) {
                            case 0:
                                fG = f58.g(hp0Var6, dc2Var2, f6, f5, (rs1) qz6Var5.getValue());
                                break;
                            case 1:
                                fG = f58.g(hp0Var6, dc2Var2, f6, f5, (rs1) qz6Var5.getValue());
                                break;
                            case 2:
                                fG = f58.g(hp0Var6, dc2Var2, f6, f5, (rs1) qz6Var5.getValue());
                                break;
                            case 3:
                                fG = f58.g(hp0Var6, dc2Var2, f6, f5, (rs1) qz6Var5.getValue());
                                break;
                            case 4:
                                fG = f58.g(hp0Var6, dc2Var2, f6, f5, (rs1) qz6Var5.getValue());
                                break;
                            case 5:
                                fG = f58.g(hp0Var6, dc2Var2, f6, f5, (rs1) qz6Var5.getValue());
                                break;
                            case 6:
                                fG = f58.g(hp0Var6, dc2Var2, f6, f5, (rs1) qz6Var5.getValue());
                                break;
                            case 7:
                                fG = f58.g(hp0Var6, dc2Var2, f6, f5, (rs1) qz6Var5.getValue());
                                break;
                            case 8:
                                fG = f58.g(hp0Var6, dc2Var2, f6, f5, (rs1) qz6Var5.getValue());
                                break;
                            default:
                                fG = f58.g(hp0Var6, dc2Var2, f6, f5, (rs1) qz6Var5.getValue());
                                break;
                        }
                        return Float.valueOf(fG);
                    }
                };
                ra3Var.k0(objO53);
            }
            lu4 lu4VarW4 = w(lu4VarC5, x83Var4, (x83) objO53);
            boolean zF19 = ra3Var.f(qz6Var2);
            Object objO54 = ra3Var.O();
            if (zF19 || objO54 == lo8Var2) {
                objO54 = new yu(qz6Var2, i10);
                ra3Var.k0(objO54);
            }
            o70.a(gt0.b(lu4VarW4, (x83) objO54, t13Var, false, ra3Var, 0, 252), ra3Var, 0);
            lu4 lu4VarC6 = nt6.c(iu4Var, 1.0f);
            boolean zF20 = ra3Var.f(qz6Var2);
            Object objO55 = ra3Var.O();
            if (zF20 || objO55 == lo8Var2) {
                objO55 = new yu(qz6Var2, i11);
                ra3Var.k0(objO55);
            }
            x83 x83Var5 = (x83) objO55;
            boolean zH9 = ra3Var.h(hp0Var) | ra3Var.f(dc2Var) | ra3Var.c(fC2) | ra3Var.c(fC) | ra3Var.f(qz6Var2);
            Object objO56 = ra3Var.O();
            if (zH9 || objO56 == lo8Var2) {
                final int i13 = 1;
                final hp0 hp0Var6 = hp0Var;
                objO56 = new x83() { // from class: qp0
                    @Override // defpackage.x83
                    public final Object c() {
                        float fG;
                        int i14 = i13;
                        float f5 = fC;
                        float f6 = fC2;
                        dc2 dc2Var2 = dc2Var;
                        hp0 hp0Var7 = hp0Var6;
                        qz6 qz6Var5 = qz6Var2;
                        switch (i14) {
                            case 0:
                                fG = f58.g(hp0Var7, dc2Var2, f6, f5, (rs1) qz6Var5.getValue());
                                break;
                            case 1:
                                fG = f58.g(hp0Var7, dc2Var2, f6, f5, (rs1) qz6Var5.getValue());
                                break;
                            case 2:
                                fG = f58.g(hp0Var7, dc2Var2, f6, f5, (rs1) qz6Var5.getValue());
                                break;
                            case 3:
                                fG = f58.g(hp0Var7, dc2Var2, f6, f5, (rs1) qz6Var5.getValue());
                                break;
                            case 4:
                                fG = f58.g(hp0Var7, dc2Var2, f6, f5, (rs1) qz6Var5.getValue());
                                break;
                            case 5:
                                fG = f58.g(hp0Var7, dc2Var2, f6, f5, (rs1) qz6Var5.getValue());
                                break;
                            case 6:
                                fG = f58.g(hp0Var7, dc2Var2, f6, f5, (rs1) qz6Var5.getValue());
                                break;
                            case 7:
                                fG = f58.g(hp0Var7, dc2Var2, f6, f5, (rs1) qz6Var5.getValue());
                                break;
                            case 8:
                                fG = f58.g(hp0Var7, dc2Var2, f6, f5, (rs1) qz6Var5.getValue());
                                break;
                            default:
                                fG = f58.g(hp0Var7, dc2Var2, f6, f5, (rs1) qz6Var5.getValue());
                                break;
                        }
                        return Float.valueOf(fG);
                    }
                };
                ra3Var.k0(objO56);
            }
            lu4 lu4VarW5 = w(lu4VarC6, x83Var5, (x83) objO56);
            boolean zF21 = ra3Var.f(qz6Var2);
            Object objO57 = ra3Var.O();
            if (zF21 || objO57 == lo8Var2) {
                objO57 = new yu(qz6Var2, 6);
                ra3Var.k0(objO57);
            }
            o70.a(waa.e(lu4VarW5, (x83) objO57, t13Var, false, ra3Var, 0, 252), ra3Var, 0);
            lu4 lu4VarC7 = nt6.c(iu4Var, 1.0f);
            boolean zF22 = ra3Var.f(qz6Var2);
            Object objO58 = ra3Var.O();
            if (zF22 || objO58 == lo8Var2) {
                objO58 = new yu(qz6Var2, 7);
                ra3Var.k0(objO58);
            }
            x83 x83Var6 = (x83) objO58;
            boolean zH10 = ra3Var.h(hp0Var) | ra3Var.f(dc2Var) | ra3Var.c(fC2) | ra3Var.c(fC) | ra3Var.f(qz6Var2);
            Object objO59 = ra3Var.O();
            if (zH10 || objO59 == lo8Var2) {
                final int i14 = 2;
                final hp0 hp0Var7 = hp0Var;
                objO59 = new x83() { // from class: qp0
                    @Override // defpackage.x83
                    public final Object c() {
                        float fG;
                        int i15 = i14;
                        float f5 = fC;
                        float f6 = fC2;
                        dc2 dc2Var2 = dc2Var;
                        hp0 hp0Var8 = hp0Var7;
                        qz6 qz6Var5 = qz6Var2;
                        switch (i15) {
                            case 0:
                                fG = f58.g(hp0Var8, dc2Var2, f6, f5, (rs1) qz6Var5.getValue());
                                break;
                            case 1:
                                fG = f58.g(hp0Var8, dc2Var2, f6, f5, (rs1) qz6Var5.getValue());
                                break;
                            case 2:
                                fG = f58.g(hp0Var8, dc2Var2, f6, f5, (rs1) qz6Var5.getValue());
                                break;
                            case 3:
                                fG = f58.g(hp0Var8, dc2Var2, f6, f5, (rs1) qz6Var5.getValue());
                                break;
                            case 4:
                                fG = f58.g(hp0Var8, dc2Var2, f6, f5, (rs1) qz6Var5.getValue());
                                break;
                            case 5:
                                fG = f58.g(hp0Var8, dc2Var2, f6, f5, (rs1) qz6Var5.getValue());
                                break;
                            case 6:
                                fG = f58.g(hp0Var8, dc2Var2, f6, f5, (rs1) qz6Var5.getValue());
                                break;
                            case 7:
                                fG = f58.g(hp0Var8, dc2Var2, f6, f5, (rs1) qz6Var5.getValue());
                                break;
                            case 8:
                                fG = f58.g(hp0Var8, dc2Var2, f6, f5, (rs1) qz6Var5.getValue());
                                break;
                            default:
                                fG = f58.g(hp0Var8, dc2Var2, f6, f5, (rs1) qz6Var5.getValue());
                                break;
                        }
                        return Float.valueOf(fG);
                    }
                };
                ra3Var.k0(objO59);
            }
            lu4 lu4VarW6 = w(lu4VarC7, x83Var6, (x83) objO59);
            boolean zF23 = ra3Var.f(qz6Var2);
            Object objO60 = ra3Var.O();
            if (zF23 || objO60 == lo8Var2) {
                objO60 = new yu(qz6Var2, 8);
                ra3Var.k0(objO60);
            }
            o70.a(uaa.b(lu4VarW6, (x83) objO60, t13Var, false, ra3Var, 0, 28), ra3Var, 0);
            lu4 lu4VarC8 = nt6.c(iu4Var, 1.0f);
            boolean zF24 = ra3Var.f(qz6Var2);
            Object objO61 = ra3Var.O();
            int i15 = 9;
            if (zF24 || objO61 == lo8Var2) {
                objO61 = new yu(qz6Var2, i15);
                ra3Var.k0(objO61);
            }
            x83 x83Var7 = (x83) objO61;
            boolean zH11 = ra3Var.h(hp0Var) | ra3Var.f(dc2Var) | ra3Var.c(fC2) | ra3Var.c(fC) | ra3Var.f(qz6Var2);
            Object objO62 = ra3Var.O();
            if (zH11 || objO62 == lo8Var2) {
                final int i16 = 3;
                final hp0 hp0Var8 = hp0Var;
                objO62 = new x83() { // from class: qp0
                    @Override // defpackage.x83
                    public final Object c() {
                        float fG;
                        int i17 = i16;
                        float f5 = fC;
                        float f6 = fC2;
                        dc2 dc2Var2 = dc2Var;
                        hp0 hp0Var9 = hp0Var8;
                        qz6 qz6Var5 = qz6Var2;
                        switch (i17) {
                            case 0:
                                fG = f58.g(hp0Var9, dc2Var2, f6, f5, (rs1) qz6Var5.getValue());
                                break;
                            case 1:
                                fG = f58.g(hp0Var9, dc2Var2, f6, f5, (rs1) qz6Var5.getValue());
                                break;
                            case 2:
                                fG = f58.g(hp0Var9, dc2Var2, f6, f5, (rs1) qz6Var5.getValue());
                                break;
                            case 3:
                                fG = f58.g(hp0Var9, dc2Var2, f6, f5, (rs1) qz6Var5.getValue());
                                break;
                            case 4:
                                fG = f58.g(hp0Var9, dc2Var2, f6, f5, (rs1) qz6Var5.getValue());
                                break;
                            case 5:
                                fG = f58.g(hp0Var9, dc2Var2, f6, f5, (rs1) qz6Var5.getValue());
                                break;
                            case 6:
                                fG = f58.g(hp0Var9, dc2Var2, f6, f5, (rs1) qz6Var5.getValue());
                                break;
                            case 7:
                                fG = f58.g(hp0Var9, dc2Var2, f6, f5, (rs1) qz6Var5.getValue());
                                break;
                            case 8:
                                fG = f58.g(hp0Var9, dc2Var2, f6, f5, (rs1) qz6Var5.getValue());
                                break;
                            default:
                                fG = f58.g(hp0Var9, dc2Var2, f6, f5, (rs1) qz6Var5.getValue());
                                break;
                        }
                        return Float.valueOf(fG);
                    }
                };
                ra3Var.k0(objO62);
            }
            lu4 lu4VarW7 = w(lu4VarC8, x83Var7, (x83) objO62);
            boolean zF25 = ra3Var.f(qz6Var2);
            Object objO63 = ra3Var.O();
            if (zF25 || objO63 == lo8Var2) {
                objO63 = new yu(qz6Var2, 10);
                ra3Var.k0(objO63);
            }
            o70.a(d01.a(lu4VarW7, (x83) objO63, t13Var, false, ra3Var, 0, 12), ra3Var, 0);
            lu4 lu4VarC9 = nt6.c(iu4Var, 1.0f);
            boolean zF26 = ra3Var.f(qz6Var2);
            Object objO64 = ra3Var.O();
            if (zF26 || objO64 == lo8Var2) {
                i2 = 11;
                objO64 = new yu(qz6Var2, i2);
                ra3Var.k0(objO64);
            } else {
                i2 = 11;
            }
            x83 x83Var8 = (x83) objO64;
            boolean zH12 = ra3Var.h(hp0Var) | ra3Var.f(dc2Var) | ra3Var.c(fC2) | ra3Var.c(fC) | ra3Var.f(qz6Var2);
            Object objO65 = ra3Var.O();
            if (zH12 || objO65 == lo8Var2) {
                final int i17 = 4;
                final hp0 hp0Var9 = hp0Var;
                objO65 = new x83() { // from class: qp0
                    @Override // defpackage.x83
                    public final Object c() {
                        float fG;
                        int i18 = i17;
                        float f5 = fC;
                        float f6 = fC2;
                        dc2 dc2Var2 = dc2Var;
                        hp0 hp0Var10 = hp0Var9;
                        qz6 qz6Var5 = qz6Var2;
                        switch (i18) {
                            case 0:
                                fG = f58.g(hp0Var10, dc2Var2, f6, f5, (rs1) qz6Var5.getValue());
                                break;
                            case 1:
                                fG = f58.g(hp0Var10, dc2Var2, f6, f5, (rs1) qz6Var5.getValue());
                                break;
                            case 2:
                                fG = f58.g(hp0Var10, dc2Var2, f6, f5, (rs1) qz6Var5.getValue());
                                break;
                            case 3:
                                fG = f58.g(hp0Var10, dc2Var2, f6, f5, (rs1) qz6Var5.getValue());
                                break;
                            case 4:
                                fG = f58.g(hp0Var10, dc2Var2, f6, f5, (rs1) qz6Var5.getValue());
                                break;
                            case 5:
                                fG = f58.g(hp0Var10, dc2Var2, f6, f5, (rs1) qz6Var5.getValue());
                                break;
                            case 6:
                                fG = f58.g(hp0Var10, dc2Var2, f6, f5, (rs1) qz6Var5.getValue());
                                break;
                            case 7:
                                fG = f58.g(hp0Var10, dc2Var2, f6, f5, (rs1) qz6Var5.getValue());
                                break;
                            case 8:
                                fG = f58.g(hp0Var10, dc2Var2, f6, f5, (rs1) qz6Var5.getValue());
                                break;
                            default:
                                fG = f58.g(hp0Var10, dc2Var2, f6, f5, (rs1) qz6Var5.getValue());
                                break;
                        }
                        return Float.valueOf(fG);
                    }
                };
                ra3Var.k0(objO65);
            }
            lu4 lu4VarW8 = w(lu4VarC9, x83Var8, (x83) objO65);
            boolean zF27 = ra3Var.f(qz6Var2);
            Object objO66 = ra3Var.O();
            if (zF27 || objO66 == lo8Var2) {
                objO66 = new yu(qz6Var2, 12);
                ra3Var.k0(objO66);
            }
            o70.a(hs0.a(lu4VarW8, (x83) objO66, t13Var, false, ra3Var, 0, 12), ra3Var, 0);
            lu4 lu4VarC10 = nt6.c(iu4Var, 1.0f);
            boolean zF28 = ra3Var.f(qz6Var2);
            Object objO67 = ra3Var.O();
            if (zF28 || objO67 == lo8Var2) {
                objO67 = new yu(qz6Var2, 13);
                ra3Var.k0(objO67);
            }
            x83 x83Var9 = (x83) objO67;
            boolean zH13 = ra3Var.h(hp0Var) | ra3Var.f(dc2Var) | ra3Var.c(fC2) | ra3Var.c(fC) | ra3Var.f(qz6Var2);
            Object objO68 = ra3Var.O();
            if (zH13 || objO68 == lo8Var2) {
                final int i18 = 5;
                final hp0 hp0Var10 = hp0Var;
                objO68 = new x83() { // from class: qp0
                    @Override // defpackage.x83
                    public final Object c() {
                        float fG;
                        int i19 = i18;
                        float f5 = fC;
                        float f6 = fC2;
                        dc2 dc2Var2 = dc2Var;
                        hp0 hp0Var11 = hp0Var10;
                        qz6 qz6Var5 = qz6Var2;
                        switch (i19) {
                            case 0:
                                fG = f58.g(hp0Var11, dc2Var2, f6, f5, (rs1) qz6Var5.getValue());
                                break;
                            case 1:
                                fG = f58.g(hp0Var11, dc2Var2, f6, f5, (rs1) qz6Var5.getValue());
                                break;
                            case 2:
                                fG = f58.g(hp0Var11, dc2Var2, f6, f5, (rs1) qz6Var5.getValue());
                                break;
                            case 3:
                                fG = f58.g(hp0Var11, dc2Var2, f6, f5, (rs1) qz6Var5.getValue());
                                break;
                            case 4:
                                fG = f58.g(hp0Var11, dc2Var2, f6, f5, (rs1) qz6Var5.getValue());
                                break;
                            case 5:
                                fG = f58.g(hp0Var11, dc2Var2, f6, f5, (rs1) qz6Var5.getValue());
                                break;
                            case 6:
                                fG = f58.g(hp0Var11, dc2Var2, f6, f5, (rs1) qz6Var5.getValue());
                                break;
                            case 7:
                                fG = f58.g(hp0Var11, dc2Var2, f6, f5, (rs1) qz6Var5.getValue());
                                break;
                            case 8:
                                fG = f58.g(hp0Var11, dc2Var2, f6, f5, (rs1) qz6Var5.getValue());
                                break;
                            default:
                                fG = f58.g(hp0Var11, dc2Var2, f6, f5, (rs1) qz6Var5.getValue());
                                break;
                        }
                        return Float.valueOf(fG);
                    }
                };
                ra3Var.k0(objO68);
            }
            lu4 lu4VarW9 = w(lu4VarC10, x83Var9, (x83) objO68);
            boolean zF29 = ra3Var.f(qz6Var2);
            Object objO69 = ra3Var.O();
            if (zF29 || objO69 == lo8Var2) {
                objO69 = new yu(qz6Var2, 14);
                ra3Var.k0(objO69);
            }
            o70.a(ws0.b(lu4VarW9, (x83) objO69, t13Var, false, ra3Var, 0, 60), ra3Var, 0);
            lu4 lu4VarC11 = nt6.c(iu4Var, 1.0f);
            boolean zF30 = ra3Var.f(qz6Var2);
            Object objO70 = ra3Var.O();
            if (zF30 || objO70 == lo8Var2) {
                objO70 = new yu(qz6Var2, 15);
                ra3Var.k0(objO70);
            }
            x83 x83Var10 = (x83) objO70;
            boolean zH14 = ra3Var.h(hp0Var) | ra3Var.f(dc2Var) | ra3Var.c(fC2) | ra3Var.c(fC) | ra3Var.f(qz6Var2);
            Object objO71 = ra3Var.O();
            if (zH14 || objO71 == lo8Var2) {
                final int i19 = 6;
                final hp0 hp0Var11 = hp0Var;
                objO71 = new x83() { // from class: qp0
                    @Override // defpackage.x83
                    public final Object c() {
                        float fG;
                        int i110 = i19;
                        float f5 = fC;
                        float f6 = fC2;
                        dc2 dc2Var2 = dc2Var;
                        hp0 hp0Var12 = hp0Var11;
                        qz6 qz6Var5 = qz6Var2;
                        switch (i110) {
                            case 0:
                                fG = f58.g(hp0Var12, dc2Var2, f6, f5, (rs1) qz6Var5.getValue());
                                break;
                            case 1:
                                fG = f58.g(hp0Var12, dc2Var2, f6, f5, (rs1) qz6Var5.getValue());
                                break;
                            case 2:
                                fG = f58.g(hp0Var12, dc2Var2, f6, f5, (rs1) qz6Var5.getValue());
                                break;
                            case 3:
                                fG = f58.g(hp0Var12, dc2Var2, f6, f5, (rs1) qz6Var5.getValue());
                                break;
                            case 4:
                                fG = f58.g(hp0Var12, dc2Var2, f6, f5, (rs1) qz6Var5.getValue());
                                break;
                            case 5:
                                fG = f58.g(hp0Var12, dc2Var2, f6, f5, (rs1) qz6Var5.getValue());
                                break;
                            case 6:
                                fG = f58.g(hp0Var12, dc2Var2, f6, f5, (rs1) qz6Var5.getValue());
                                break;
                            case 7:
                                fG = f58.g(hp0Var12, dc2Var2, f6, f5, (rs1) qz6Var5.getValue());
                                break;
                            case 8:
                                fG = f58.g(hp0Var12, dc2Var2, f6, f5, (rs1) qz6Var5.getValue());
                                break;
                            default:
                                fG = f58.g(hp0Var12, dc2Var2, f6, f5, (rs1) qz6Var5.getValue());
                                break;
                        }
                        return Float.valueOf(fG);
                    }
                };
                ra3Var.k0(objO71);
            }
            lu4 lu4VarW10 = w(lu4VarC11, x83Var10, (x83) objO71);
            boolean zF31 = ra3Var.f(qz6Var2);
            Object objO72 = ra3Var.O();
            if (zF31 || objO72 == lo8Var2) {
                objO72 = new yu(qz6Var2, 16);
                ra3Var.k0(objO72);
            }
            o70.a(tt0.a(lu4VarW10, (x83) objO72, t13Var, false, ra3Var, 0, 28), ra3Var, 0);
            ra3Var.r();
            boolean zF32 = ra3Var.f(qz6Var2);
            Object objO73 = ra3Var.O();
            if (zF32 || objO73 == lo8Var2) {
                objO73 = new yu(qz6Var2, 17);
                ra3Var.k0(objO73);
            }
            x83 x83Var11 = (x83) objO73;
            boolean zF33 = ra3Var.f(an0Var4);
            Object objO74 = ra3Var.O();
            if (zF33 || objO74 == lo8Var2) {
                objO74 = new nn0(an0Var4, 1);
                ra3Var.k0(objO74);
            }
            x83 x83Var12 = (x83) objO74;
            boolean zH15 = ra3Var.h(hp0Var) | ra3Var.f(dc2Var) | ra3Var.c(fC);
            Object objO75 = ra3Var.O();
            if (zH15 || objO75 == lo8Var2) {
                objO75 = new sd(hp0Var, dc2Var, fC, 1);
                ra3Var.k0(objO75);
            }
            z83 z83Var = (z83) objO75;
            Object objO76 = ra3Var.O();
            int i20 = 3;
            if (objO76 == lo8Var2) {
                fi5Var7 = fi5Var12;
                objO76 = new dj(fi5Var7, i20);
                ra3Var.k0(objO76);
            } else {
                fi5Var7 = fi5Var12;
            }
            x83 x83Var13 = (x83) objO76;
            mt0 mt0Var = mt0.V;
            fi5 fi5Var13 = fi5Var7;
            final hp0 hp0Var12 = hp0Var;
            final qx0 qx0Var3 = qx0Var;
            int i21 = 2;
            x3a.f(x83Var11, x83Var12, hp0Var12, zU, z83Var, x83Var13, mt0VarI == mt0Var, ra3Var, 196608);
            boolean zF34 = ra3Var.f(qz6Var2);
            Object objO77 = ra3Var.O();
            if (zF34 || objO77 == lo8Var2) {
                objO77 = new yu(qz6Var2, 18);
                ra3Var.k0(objO77);
            }
            x83 x83Var14 = (x83) objO77;
            boolean zF35 = ra3Var.f(an0Var4);
            Object objO78 = ra3Var.O();
            if (zF35 || objO78 == lo8Var2) {
                objO78 = new nn0(an0Var4, i21);
                ra3Var.k0(objO78);
            }
            x83 x83Var15 = (x83) objO78;
            Object objO79 = ra3Var.O();
            if (objO79 == lo8Var2) {
                objO79 = new dj(fi5Var13, 4);
                ra3Var.k0(objO79);
            }
            t3a.b(x83Var14, x83Var15, hp0Var12, zU, (x83) objO79, mt0VarI == mt0Var, ra3Var, 24576);
            boolean zB = aba.b((zz0) oy4Var37.getValue());
            boolean z3 = mt0VarI != mt0Var;
            lu4 lu4VarC12 = nt6.c(iu4Var, 1.0f);
            boolean zF36 = ra3Var.f(qz6Var2);
            Object objO80 = ra3Var.O();
            if (zF36 || objO80 == lo8Var2) {
                objO80 = new yu(qz6Var2, 19);
                ra3Var.k0(objO80);
            }
            x83 x83Var16 = (x83) objO80;
            boolean zH16 = ra3Var.h(hp0Var12) | ra3Var.f(dc2Var) | ra3Var.c(fC) | ra3Var.f(qz6Var2);
            Object objO81 = ra3Var.O();
            if (zH16 || objO81 == lo8Var2) {
                final int i22 = 0;
                objO81 = new x83() { // from class: xp0
                    @Override // defpackage.x83
                    public final Object c() {
                        float f5;
                        int i23 = i22;
                        float f6 = fC;
                        dc2 dc2Var2 = dc2Var;
                        hp0 hp0Var13 = hp0Var12;
                        qz6 qz6Var5 = qz6Var2;
                        switch (i23) {
                            case 0:
                                f5 = f58.f(hp0Var13, dc2Var2, f6, (rs1) qz6Var5.getValue());
                                break;
                            default:
                                f5 = f58.f(hp0Var13, dc2Var2, f6, (rs1) qz6Var5.getValue());
                                break;
                        }
                        return Float.valueOf(f5);
                    }
                };
                ra3Var.k0(objO81);
            }
            lu4 lu4VarW11 = w(lu4VarC12, x83Var16, (x83) objO81);
            boolean zF37 = ra3Var.f(an0Var4);
            Object objO82 = ra3Var.O();
            if (zF37 || objO82 == lo8Var2) {
                objO82 = new nn0(an0Var4, 3);
                ra3Var.k0(objO82);
            }
            lu4 lu4VarV = v(lu4VarW11, (x83) objO82);
            boolean zF38 = ra3Var.f(qz6Var2);
            Object objO83 = ra3Var.O();
            if (zF38 || objO83 == lo8Var2) {
                objO83 = new yu(qz6Var2, 20);
                ra3Var.k0(objO83);
            }
            x83 x83Var17 = (x83) objO83;
            boolean zH17 = ra3Var.h(rs1VarA);
            Object objO84 = ra3Var.O();
            if (zH17 || objO84 == lo8Var2) {
                objO84 = new qs1(rs1VarA, 1);
                ra3Var.k0(objO84);
            }
            x83 x83Var18 = (x83) objO84;
            boolean zF39 = ra3Var.f(qz6VarB);
            Object objO85 = ra3Var.O();
            if (zF39 || objO85 == lo8Var2) {
                objO85 = new yu(qz6VarB, 21);
                ra3Var.k0(objO85);
            }
            x83 x83Var19 = (x83) objO85;
            boolean zH18 = ra3Var.h(ed0Var6) | ra3Var.f(an0Var4);
            Object objO86 = ra3Var.O();
            if (zH18 || objO86 == lo8Var2) {
                ed0Var3 = ed0Var6;
                yp0 yp0Var = new yp0(ed0Var3, fi5Var5, an0Var4, fi5Var4, 0);
                ra3Var.k0(yp0Var);
                objO86 = yp0Var;
            } else {
                ed0Var3 = ed0Var6;
            }
            x83 x83Var20 = (x83) objO86;
            boolean zF40 = ra3Var.f(an0Var4);
            Object objO87 = ra3Var.O();
            if (zF40 || objO87 == lo8Var2) {
                objO87 = new nn0(an0Var4, 4);
                ra3Var.k0(objO87);
            }
            x83 x83Var21 = (x83) objO87;
            boolean zF41 = ra3Var.f(oy4Var37);
            Object objO88 = ra3Var.O();
            if (zF41 || objO88 == lo8Var2) {
                oy4Var15 = oy4Var35;
                oy4Var16 = oy4Var29;
                objO88 = new zp0(oy4Var15, oy4Var37, oy4Var16, 0);
                ra3Var.k0(objO88);
            } else {
                oy4Var15 = oy4Var35;
                oy4Var16 = oy4Var29;
            }
            x83 x83Var22 = (x83) objO88;
            boolean zH19 = ra3Var.h(qx0Var3);
            Object objO89 = ra3Var.O();
            if (zH19 || objO89 == lo8Var2) {
                objO89 = new n(23, fi5Var3, qx0Var3);
                ra3Var.k0(objO89);
            }
            z83 z83Var2 = (z83) objO89;
            boolean zF42 = ra3Var.f(oy4Var33) | ra3Var.h(dt7Var3);
            Object objO90 = ra3Var.O();
            if (zF42 || objO90 == lo8Var2) {
                objO90 = new up0(1, oy4Var33, dt7Var3);
                ra3Var.k0(objO90);
            }
            final oy4 oy4Var38 = oy4Var12;
            final oy4 oy4Var39 = oy4Var21;
            final fi5 fi5Var14 = fi5Var5;
            final fi5 fi5Var15 = fi5Var4;
            final oy4 oy4Var40 = oy4Var16;
            ij1 ij1VarC = i29.c(1485658231, new o93() { // from class: aq0
                @Override // defpackage.o93
                public final Object h(Object obj2, Object obj3, Object obj4) {
                    boolean z4;
                    float f5;
                    ra3 ra3Var3 = (ra3) obj3;
                    int iIntValue = ((Integer) obj4).intValue();
                    ((s70) obj2).getClass();
                    boolean zR = ra3Var3.R(iIntValue & 1, (iIntValue & 17) != 16);
                    mm7 mm7Var2 = mm7.a;
                    if (!zR) {
                        ra3Var3.U();
                        return mm7Var2;
                    }
                    gx5 gx5VarA = ol1.n.a(d64.U);
                    qz6 qz6Var5 = qz6Var2;
                    an0 an0Var5 = an0Var4;
                    e39.a(gx5VarA, i29.c(2111462711, new vq3(qz6Var5, an0Var5, oy4Var37, oy4Var38, 6), ra3Var3), ra3Var3, 56);
                    oy4 oy4Var41 = oy4Var15;
                    boolean z5 = (oy4Var41.getValue() instanceof z11) && ((Boolean) oy4Var39.getValue()).booleanValue();
                    if (!((Boolean) oy4Var19.getValue()).booleanValue()) {
                        ra3Var3.a0(-388276693);
                        ra3Var3.p(false);
                        return mm7Var2;
                    }
                    ra3Var3.a0(-389506773);
                    g21 g21Var = (g21) oy4Var41.getValue();
                    long jLongValue = ((Number) oy4Var18.getValue()).longValue();
                    boolean zF43 = ra3Var3.f(qz6Var5);
                    Object objO91 = ra3Var3.O();
                    lo8 lo8Var3 = wk1.a;
                    if (zF43 || objO91 == lo8Var3) {
                        objO91 = new fq0(qz6Var5, 1);
                        ra3Var3.k0(objO91);
                    }
                    x83 x83Var23 = (x83) objO91;
                    qx0 qx0Var4 = qx0Var3;
                    boolean zH20 = ra3Var3.h(qx0Var4);
                    Object objO92 = ra3Var3.O();
                    if (zH20 || objO92 == lo8Var3) {
                        objO92 = new hq0(oy4Var41, qx0Var4, 0);
                        ra3Var3.k0(objO92);
                    }
                    x83 x83Var24 = (x83) objO92;
                    g21Var.getClass();
                    x83Var23.getClass();
                    x83Var24.getClass();
                    ra3Var3.a0(-282733625);
                    lu4 lu4VarA2 = iu4.b;
                    if (z5) {
                        oy4 oy4VarN3 = a5a.n(x83Var23, ra3Var3);
                        oy4 oy4VarN4 = a5a.n(x83Var24, ra3Var3);
                        Object objO93 = ra3Var3.O();
                        if (objO93 == lo8Var3) {
                            objO93 = j33.h(0, ra3Var3);
                        }
                        gi5 gi5Var = (gi5) objO93;
                        Object objO94 = ra3Var3.O();
                        if (objO94 == lo8Var3) {
                            objO94 = a5a.k(Boolean.FALSE);
                            ra3Var3.k0(objO94);
                        }
                        oy4 oy4Var42 = (oy4) objO94;
                        Integer numValueOf2 = Integer.valueOf(gi5Var.a());
                        Long lValueOf = Long.valueOf(jLongValue);
                        Boolean bool2 = (Boolean) oy4Var42.getValue();
                        bool2.booleanValue();
                        Object[] objArr = {g21Var, numValueOf2, lValueOf, bool2};
                        boolean zE = ra3Var3.e(jLongValue) | ra3Var3.f(oy4VarN4);
                        Object objO95 = ra3Var3.O();
                        if (zE || objO95 == lo8Var3) {
                            nt0 nt0Var = new nt0(jLongValue, oy4Var42, oy4VarN4, (rp1) null);
                            ra3Var3.k0(nt0Var);
                            objO95 = nt0Var;
                        }
                        f79.f(objArr, (n93) objO95, ra3Var3);
                        boolean zF44 = ra3Var3.f(oy4VarN3);
                        Object objO96 = ra3Var3.O();
                        if (zF44 || objO96 == lo8Var3) {
                            z4 = false;
                            objO96 = new ot0(oy4VarN3, oy4Var42, gi5Var, 0);
                            ra3Var3.k0(objO96);
                        } else {
                            z4 = false;
                        }
                        lu4VarA2 = h67.a(lu4VarA2, mm7Var2, (PointerInputEventHandler) objO96);
                        ra3Var3.p(z4);
                    } else {
                        ra3Var3.p(false);
                    }
                    boolean zF45 = ra3Var3.f(qz6Var5);
                    Object objO97 = ra3Var3.O();
                    if (zF45 || objO97 == lo8Var3) {
                        objO97 = new fq0(qz6Var5, 2);
                        ra3Var3.k0(objO97);
                    }
                    x83 x83Var25 = (x83) objO97;
                    Object objO98 = ra3Var3.O();
                    fi5 fi5Var16 = fi5Var14;
                    fi5 fi5Var17 = fi5Var15;
                    if (objO98 == lo8Var3) {
                        objO98 = new up0(2, fi5Var16, fi5Var17);
                        ra3Var3.k0(objO98);
                    }
                    x83 x83Var26 = (x83) objO98;
                    ed0 ed0Var7 = ed0Var3;
                    boolean zH21 = ra3Var3.h(ed0Var7) | ra3Var3.f(an0Var5);
                    Object objO99 = ra3Var3.O();
                    if (zH21 || objO99 == lo8Var3) {
                        objO99 = new yp0(ed0Var7, fi5Var16, an0Var5, fi5Var17, 1);
                        ra3Var3.k0(objO99);
                    }
                    x83 x83Var27 = (x83) objO99;
                    if (zU) {
                        f5 = 0.0f;
                    } else {
                        ns1 ns1Var2 = mn1.a;
                        f5 = 8.0f;
                    }
                    b7a.a(f58.z(lu4VarA2, x83Var25, x83Var26, x83Var27, f5), null, i29.c(2062229992, new v21(5, oy4Var41, oy4Var14, oy4Var40), ra3Var3), ra3Var3, 3072, 6);
                    ra3Var3.p(false);
                    return mm7Var2;
                }
            }, ra3Var);
            ed0 ed0Var7 = ed0Var3;
            j(x83Var17, x83Var18, hp0Var12, ic1VarY, zU, lu4VarV, zB, z3, false, x83Var19, x83Var20, x83Var21, x83Var22, z83Var2, (x83) objO90, ij1VarC, ra3Var, 0, 196608, 256);
            ra3Var2 = ra3Var;
            if (!i(qz6Var4) || y31Var == null) {
                ra3Var2.a0(260517553);
                ra3Var2.s();
            } else {
                ra3Var2.a0(258841569);
                boolean zC2 = ra3Var2.c(fFloatValue7) | ra3Var2.c(f4) | ra3Var2.c(fW) | ra3Var2.g(zU);
                Object objO91 = ra3Var2.O();
                if (zC2) {
                    lo8Var = lo8Var2;
                } else {
                    lo8Var = lo8Var2;
                    if (objO91 != lo8Var) {
                        z = zU;
                        ljVar = ljVar2;
                    }
                    qz6Var = (qz6) objO91;
                    ic1 ic1VarY2 = y(ra3Var2);
                    zF = ra3Var2.f(qz6Var);
                    objO = ra3Var2.O();
                    if (zF || objO == lo8Var) {
                        objO = new yu(qz6Var, 23);
                        ra3Var2.k0(objO);
                    }
                    x83 x83Var23 = (x83) objO;
                    lu4 lu4VarC13 = nt6.c(iu4Var, 1.0f);
                    zF2 = ra3Var2.f(qz6Var);
                    objO2 = ra3Var2.O();
                    if (zF2 || objO2 == lo8Var) {
                        objO2 = new yu(qz6Var, 24);
                        ra3Var2.k0(objO2);
                    }
                    x83 x83Var24 = (x83) objO2;
                    zH = ra3Var2.h(hp0Var12) | ra3Var2.f(dc2Var) | ra3Var2.c(fC) | ra3Var2.f(qz6Var);
                    objO3 = ra3Var2.O();
                    if (!zH || objO3 == lo8Var) {
                        final int i23 = 1;
                        hp0Var2 = hp0Var12;
                        objO3 = new x83() { // from class: xp0
                            @Override // defpackage.x83
                            public final Object c() {
                                float f5;
                                int i24 = i23;
                                float f6 = fC;
                                dc2 dc2Var2 = dc2Var;
                                hp0 hp0Var13 = hp0Var2;
                                qz6 qz6Var5 = qz6Var;
                                switch (i24) {
                                    case 0:
                                        f5 = f58.f(hp0Var13, dc2Var2, f6, (rs1) qz6Var5.getValue());
                                        break;
                                    default:
                                        f5 = f58.f(hp0Var13, dc2Var2, f6, (rs1) qz6Var5.getValue());
                                        break;
                                }
                                return Float.valueOf(f5);
                            }
                        };
                        ra3Var2.k0(objO3);
                    } else {
                        hp0Var2 = hp0Var12;
                    }
                    lu4 lu4VarW12 = w(lu4VarC13, x83Var24, (x83) objO3);
                    zF3 = ra3Var2.f(qz6Var2);
                    objO4 = ra3Var2.O();
                    if (zF3 || objO4 == lo8Var) {
                        objO4 = new yu(qz6Var2, 25);
                        ra3Var2.k0(objO4);
                    }
                    lu4 lu4VarC14 = q48.c(lu4VarW12, (x83) objO4);
                    zF4 = ra3Var2.f(r21) | ra3Var2.h(ljVar) | ra3Var2.h(ed0Var7);
                    objO5 = ra3Var2.O();
                    if (zF4 || objO5 == lo8Var) {
                        hg hgVar = new hg(an0Var4, ljVar, ed0Var7, fi5Var5, fi5Var4, 2);
                        ra3Var2.k0(hgVar);
                        objO5 = hgVar;
                    }
                    j(x83Var23, null, hp0Var2, ic1VarY2, z, v(lu4VarC14, (x83) objO5), false, false, false, null, null, null, null, null, null, i29.c(2038930578, new d71(9, qz6Var, y31Var), ra3Var2), ra3Var2, 0, 196608, 32706);
                    ra3Var2 = ra3Var2;
                    ra3Var2.s();
                }
                ljVar = ljVar2;
                z = zU;
                objO91 = a5a.e(new x83() { // from class: bq0
                    @Override // defpackage.x83
                    public final Object c() {
                        an0 an0Var5 = an0Var4;
                        float fE = q58.e(f4, fW, ((Number) ljVar2.e()).floatValue()) + ((Number) an0Var5.d.e()).floatValue() + ((Number) an0Var5.b.e()).floatValue();
                        return new rs1(((Number) an0Var5.a.e()).floatValue(), fE, ((Number) an0Var5.c.e()).floatValue(), fFloatValue7, ((Number) an0Var5.h.e()).floatValue(), ((Number) an0Var5.i.e()).floatValue(), ((Number) an0Var5.g.e()).floatValue(), zU);
                    }
                });
                ra3Var2.k0(objO91);
                qz6Var = (qz6) objO91;
                ic1 ic1VarY3 = y(ra3Var2);
                zF = ra3Var2.f(qz6Var);
                objO = ra3Var2.O();
                if (zF) {
                    objO = new yu(qz6Var, 23);
                    ra3Var2.k0(objO);
                } else {
                    objO = new yu(qz6Var, 23);
                    ra3Var2.k0(objO);
                }
                x83 x83Var25 = (x83) objO;
                lu4 lu4VarC15 = nt6.c(iu4Var, 1.0f);
                zF2 = ra3Var2.f(qz6Var);
                objO2 = ra3Var2.O();
                if (zF2) {
                    objO2 = new yu(qz6Var, 24);
                    ra3Var2.k0(objO2);
                } else {
                    objO2 = new yu(qz6Var, 24);
                    ra3Var2.k0(objO2);
                }
                x83 x83Var26 = (x83) objO2;
                zH = ra3Var2.h(hp0Var12) | ra3Var2.f(dc2Var) | ra3Var2.c(fC) | ra3Var2.f(qz6Var);
                objO3 = ra3Var2.O();
                if (zH) {
                    final int i24 = 1;
                    hp0Var2 = hp0Var12;
                    objO3 = new x83() { // from class: xp0
                        @Override // defpackage.x83
                        public final Object c() {
                            float f5;
                            int i25 = i24;
                            float f6 = fC;
                            dc2 dc2Var2 = dc2Var;
                            hp0 hp0Var13 = hp0Var2;
                            qz6 qz6Var5 = qz6Var;
                            switch (i25) {
                                case 0:
                                    f5 = f58.f(hp0Var13, dc2Var2, f6, (rs1) qz6Var5.getValue());
                                    break;
                                default:
                                    f5 = f58.f(hp0Var13, dc2Var2, f6, (rs1) qz6Var5.getValue());
                                    break;
                            }
                            return Float.valueOf(f5);
                        }
                    };
                    ra3Var2.k0(objO3);
                } else {
                    final int i25 = 1;
                    hp0Var2 = hp0Var12;
                    objO3 = new x83() { // from class: xp0
                        @Override // defpackage.x83
                        public final Object c() {
                            float f5;
                            int i26 = i25;
                            float f6 = fC;
                            dc2 dc2Var2 = dc2Var;
                            hp0 hp0Var13 = hp0Var2;
                            qz6 qz6Var5 = qz6Var;
                            switch (i26) {
                                case 0:
                                    f5 = f58.f(hp0Var13, dc2Var2, f6, (rs1) qz6Var5.getValue());
                                    break;
                                default:
                                    f5 = f58.f(hp0Var13, dc2Var2, f6, (rs1) qz6Var5.getValue());
                                    break;
                            }
                            return Float.valueOf(f5);
                        }
                    };
                    ra3Var2.k0(objO3);
                }
                lu4 lu4VarW13 = w(lu4VarC15, x83Var26, (x83) objO3);
                zF3 = ra3Var2.f(qz6Var2);
                objO4 = ra3Var2.O();
                if (zF3) {
                    objO4 = new yu(qz6Var2, 25);
                    ra3Var2.k0(objO4);
                } else {
                    objO4 = new yu(qz6Var2, 25);
                    ra3Var2.k0(objO4);
                }
                lu4 lu4VarC16 = q48.c(lu4VarW13, (x83) objO4);
                zF4 = ra3Var2.f(r21) | ra3Var2.h(ljVar) | ra3Var2.h(ed0Var7);
                objO5 = ra3Var2.O();
                if (zF4) {
                    hg hgVar2 = new hg(an0Var4, ljVar, ed0Var7, fi5Var5, fi5Var4, 2);
                    ra3Var2.k0(hgVar2);
                    objO5 = hgVar2;
                } else {
                    hg hgVar3 = new hg(an0Var4, ljVar, ed0Var7, fi5Var5, fi5Var4, 2);
                    ra3Var2.k0(hgVar3);
                    objO5 = hgVar3;
                }
                j(x83Var25, null, hp0Var2, ic1VarY3, z, v(lu4VarC16, (x83) objO5), false, false, false, null, null, null, null, null, null, i29.c(2038930578, new d71(9, qz6Var, y31Var), ra3Var2), ra3Var2, 0, 196608, 32706);
                ra3Var2 = ra3Var2;
                ra3Var2.s();
            }
            ra3Var2.r();
        } else {
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.e(new z4(i, 11));
        }
    }

    public static final float d(qz6 qz6Var, dc2 dc2Var, qz6 qz6Var2, g21 g21Var) {
        y31 y31Var;
        k21 k21Var;
        x31 x31Var = null;
        w11 w11Var = g21Var instanceof w11 ? (w11) g21Var : null;
        if (w11Var != null && (y31Var = (y31) df1.e0(w11Var.c)) != null && (k21Var = y31Var.a) != null) {
            x31Var = k21Var.c;
        }
        if (x31Var != x31.j0 || ((xc3) qz6Var.getValue()).w != rr.X) {
            return 0.0f;
        }
        int size = ((List) qz6Var2.getValue()).size();
        s86 s86Var = or.a;
        int iC = xu9.c((size + 2) / 3, 0, 2);
        return dc2Var.C(iC != 0 ? (8.0f * (iC - 1)) + (90.0f * iC) + 10.0f : 0.0f);
    }

    public static final float e(ed0 ed0Var, fi5 fi5Var, an0 an0Var, fi5 fi5Var2) {
        float fB;
        if (ed0Var.c.z != yj0.U) {
            float f = ed0Var.m.i;
            float fI = fi5Var.i() - f;
            if (fI > 1.0f) {
                fB = xu9.b((((Number) an0Var.c.e()).floatValue() - f) / fI, 0.0f, 1.0f);
                float fC = kq5.c(fB, 0.35f, 0.6f, 0.0f, 1.0f);
                return j33.a(fC, 2.0f, 3.0f, fC * fC);
            }
            return 0.0f;
        }
        bn0 bn0Var = ed0Var.g;
        float f2 = bn0Var.f + bn0Var.j;
        float fI2 = (fi5Var2.i() + ed0Var.k.f) - f2;
        if (fI2 > 1.0f) {
            fB = xu9.b(((((Number) an0Var.d.e()).floatValue() + ((Number) an0Var.b.e()).floatValue()) - f2) / fI2, 0.0f, 1.0f);
            float fC2 = kq5.c(fB, 0.35f, 0.6f, 0.0f, 1.0f);
            return j33.a(fC2, 2.0f, 3.0f, fC2 * fC2);
        }
        return 0.0f;
    }

    public static final float f(hp0 hp0Var, dc2 dc2Var, float f, rs1 rs1Var) {
        return (hp0Var.k ? dc2Var.C(rs1Var.g) * 1.0f : 0.0f) + f;
    }

    public static final float g(hp0 hp0Var, dc2 dc2Var, float f, float f2, rs1 rs1Var) {
        return Math.max(hp0Var.k ? dc2Var.C(rs1Var.g) * 1.0f : 0.0f, f) + f2;
    }

    public static xl h(fi5 fi5Var, oy4 oy4Var, ed0 ed0Var, an0 an0Var) {
        return new xl((zz0) oy4Var.getValue(), ed0Var, an0Var, 0.0f);
    }

    public static final boolean i(qz6 qz6Var) {
        return ((Boolean) qz6Var.getValue()).booleanValue();
    }

    /* JADX WARN: Code duplicated, block: B:100:0x014a  */
    /* JADX WARN: Code duplicated, block: B:102:0x014f  */
    /* JADX WARN: Code duplicated, block: B:105:0x015a  */
    /* JADX WARN: Code duplicated, block: B:106:0x015d  */
    /* JADX WARN: Code duplicated, block: B:108:0x0167  */
    /* JADX WARN: Code duplicated, block: B:112:0x0173  */
    /* JADX WARN: Code duplicated, block: B:113:0x0176  */
    /* JADX WARN: Code duplicated, block: B:115:0x0180  */
    /* JADX WARN: Code duplicated, block: B:119:0x018c  */
    /* JADX WARN: Code duplicated, block: B:120:0x0191  */
    /* JADX WARN: Code duplicated, block: B:122:0x0199  */
    /* JADX WARN: Code duplicated, block: B:126:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:130:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:133:0x01c1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:134:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:136:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:138:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:139:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:142:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:144:0x01da  */
    /* JADX WARN: Code duplicated, block: B:147:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:149:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:150:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:152:0x0200  */
    /* JADX WARN: Code duplicated, block: B:154:0x0207  */
    /* JADX WARN: Code duplicated, block: B:156:0x020d  */
    /* JADX WARN: Code duplicated, block: B:157:0x021a  */
    /* JADX WARN: Code duplicated, block: B:159:0x021f  */
    /* JADX WARN: Code duplicated, block: B:161:0x0225  */
    /* JADX WARN: Code duplicated, block: B:163:0x022b  */
    /* JADX WARN: Code duplicated, block: B:164:0x0237  */
    /* JADX WARN: Code duplicated, block: B:166:0x023c  */
    /* JADX WARN: Code duplicated, block: B:168:0x0242  */
    /* JADX WARN: Code duplicated, block: B:170:0x0248  */
    /* JADX WARN: Code duplicated, block: B:171:0x0255  */
    /* JADX WARN: Code duplicated, block: B:173:0x025a  */
    /* JADX WARN: Code duplicated, block: B:175:0x0260  */
    /* JADX WARN: Code duplicated, block: B:177:0x0266  */
    /* JADX WARN: Code duplicated, block: B:178:0x0272  */
    /* JADX WARN: Code duplicated, block: B:180:0x0278  */
    /* JADX WARN: Code duplicated, block: B:183:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:186:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:189:0x02de  */
    /* JADX WARN: Code duplicated, block: B:191:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:193:0x02ee  */
    /* JADX WARN: Code duplicated, block: B:194:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:198:0x035b  */
    /* JADX WARN: Code duplicated, block: B:200:0x0361  */
    /* JADX WARN: Code duplicated, block: B:206:0x038f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:207:0x0391  */
    /* JADX WARN: Code duplicated, block: B:209:0x03a4  */
    /* JADX WARN: Code duplicated, block: B:212:0x0490 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:213:0x0492  */
    /* JADX WARN: Code duplicated, block: B:216:0x04ae  */
    /* JADX WARN: Code duplicated, block: B:218:0x0518 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:219:0x051a  */
    /* JADX WARN: Code duplicated, block: B:222:0x0576 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:223:0x0578  */
    /* JADX WARN: Code duplicated, block: B:225:0x058d  */
    /* JADX WARN: Code duplicated, block: B:228:0x05ef  */
    /* JADX WARN: Code duplicated, block: B:250:0x0656  */
    /* JADX WARN: Code duplicated, block: B:251:0x0665  */
    /* JADX WARN: Code duplicated, block: B:253:0x066b  */
    /* JADX WARN: Code duplicated, block: B:256:0x0677  */
    /* JADX WARN: Code duplicated, block: B:257:0x0688  */
    /* JADX WARN: Code duplicated, block: B:267:0x06b2  */
    /* JADX WARN: Code duplicated, block: B:270:0x06bb  */
    /* JADX WARN: Code duplicated, block: B:271:0x06be  */
    /* JADX WARN: Code duplicated, block: B:274:0x06c6 A[PHI: r12 r57
      0x06c6: PHI (r12v16 x83) = (r12v14 x83), (r12v17 x83) binds: [B:273:0x06c4, B:270:0x06bb] A[DONT_GENERATE, DONT_INLINE]
      0x06c6: PHI (r57v6 boolean) = (r57v4 boolean), (r57v7 boolean) binds: [B:273:0x06c4, B:270:0x06bb] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:275:0x06c8  */
    /* JADX WARN: Code duplicated, block: B:278:0x06d6 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:281:0x06dc  */
    /* JADX WARN: Code duplicated, block: B:302:0x074a  */
    /* JADX WARN: Code duplicated, block: B:305:0x076e  */
    /* JADX WARN: Code duplicated, block: B:308:0x07ac  */
    /* JADX WARN: Code duplicated, block: B:309:0x07b0  */
    /* JADX WARN: Code duplicated, block: B:312:0x07d2  */
    /* JADX WARN: Code duplicated, block: B:313:0x07e8  */
    /* JADX WARN: Code duplicated, block: B:316:0x07fe A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:318:0x0812  */
    /* JADX WARN: Code duplicated, block: B:321:0x0828  */
    /* JADX WARN: Code duplicated, block: B:322:0x082d  */
    /* JADX WARN: Code duplicated, block: B:325:0x0835 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:327:0x083c  */
    /* JADX WARN: Code duplicated, block: B:330:0x086b  */
    /* JADX WARN: Code duplicated, block: B:331:0x086f  */
    /* JADX WARN: Code duplicated, block: B:334:0x0893  */
    /* JADX WARN: Code duplicated, block: B:335:0x08c8  */
    /* JADX WARN: Code duplicated, block: B:338:0x08dc A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:340:0x08e3  */
    /* JADX WARN: Code duplicated, block: B:343:0x08ed  */
    /* JADX WARN: Code duplicated, block: B:344:0x08f4  */
    /* JADX WARN: Code duplicated, block: B:346:0x0913  */
    /* JADX WARN: Code duplicated, block: B:349:0x0932  */
    /* JADX WARN: Code duplicated, block: B:351:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:77:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:79:0x0103  */
    /* JADX WARN: Code duplicated, block: B:81:0x010b  */
    /* JADX WARN: Code duplicated, block: B:82:0x010e  */
    /* JADX WARN: Code duplicated, block: B:86:0x0119  */
    /* JADX WARN: Code duplicated, block: B:87:0x0120  */
    /* JADX WARN: Code duplicated, block: B:89:0x012a  */
    /* JADX WARN: Code duplicated, block: B:90:0x012d  */
    /* JADX WARN: Code duplicated, block: B:94:0x0135  */
    /* JADX WARN: Code duplicated, block: B:96:0x013c  */
    /* JADX WARN: Code duplicated, block: B:98:0x0140  */
    public static final void j(x83 x83Var, x83 x83Var2, final hp0 hp0Var, final ic1 ic1Var, final boolean z, final lu4 lu4Var, boolean z2, boolean z3, boolean z4, x83 x83Var3, x83 x83Var4, x83 x83Var5, x83 x83Var6, z83 z83Var, x83 x83Var7, ij1 ij1Var, ra3 ra3Var, final int i, final int i2, final int i3) {
        int i4;
        x83 x83Var8;
        boolean z5;
        int i5;
        int i6;
        x83 x83Var9;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        boolean z6;
        ra3 ra3Var2;
        x83 x83Var10;
        ij1 ij1Var2;
        final boolean z7;
        final boolean z8;
        final x83 x83Var11;
        final x83 x83Var12;
        final x83 x83Var13;
        final x83 x83Var14;
        final boolean z9;
        final x83 x83Var15;
        final z83 z83Var2;
        final x83 x83Var16;
        m16 m16VarT;
        boolean z10;
        int i21;
        lo8 lo8Var;
        x83 x83Var17;
        x83 x83Var18;
        x83 x83Var19;
        z83 z83Var3;
        x83 x83Var20;
        int i22;
        x83 x83Var21;
        da0 da0Var;
        x83 x83Var22;
        boolean z11;
        w76 w76Var;
        iu4 iu4Var;
        w76 w76Var2;
        Float f;
        fy6 fy6Var;
        lu4 lu4VarB;
        yp2 yp2Var;
        int i23;
        oy4 oy4VarN;
        oy4 oy4VarN2;
        z83 z83Var4;
        oy4 oy4VarN3;
        oy4 oy4VarN4;
        Boolean bool;
        boolean zG;
        Object objO;
        x83 x83Var23;
        lu4 lu4VarB2;
        hp0 hp0Var2;
        iu4 iu4Var2;
        x83 x83Var24;
        boolean z12;
        lu4 lu4VarB3;
        boolean z13;
        e04 e04Var;
        xz2 xz2Var;
        x83 x83Var25;
        lu4 ns0Var;
        lu4 lu4VarB4;
        lu4 lu4VarT;
        x83 x83Var26;
        lu4 lu4VarT2;
        lu4 lu4VarA;
        int i24;
        lo8 lo8Var2;
        n93 n93Var;
        int i25;
        Object objO2;
        sf2 sf2Var;
        boolean zF;
        boolean z14;
        boolean z15;
        boolean zF2;
        Object objO3;
        lu4 lu4VarD;
        boolean zF3;
        Object objO4;
        oy4 oy4VarN5;
        boolean zG2;
        Object objO5;
        oy4 oy4VarN6;
        boolean zF4;
        Object objO6;
        int i26;
        oy4 oy4VarN7;
        boolean zF5;
        Object objO7;
        Object objO8;
        Object objO9;
        Object objO10;
        Object objO11;
        Object objO12;
        Object objO13;
        Float fValueOf = Float.valueOf(1.0f);
        fy6 fy6Var2 = (fy6) ic1Var.V;
        x83Var.getClass();
        hp0Var.getClass();
        w76 w76Var3 = hp0Var.f;
        boolean z16 = hp0Var.j;
        ra3Var.c0(-73294158);
        if ((i & 6) == 0) {
            i4 = (ra3Var.h(x83Var) ? 4 : 2) | i;
        } else {
            i4 = i;
        }
        int i27 = i3 & 2;
        if (i27 != 0) {
            i4 |= 48;
            x83Var8 = x83Var2;
        } else {
            x83Var8 = x83Var2;
            if ((i & 48) == 0) {
                i4 |= ra3Var.h(x83Var8) ? 32 : 16;
            }
        }
        if ((i & 384) == 0) {
            i4 |= (i & 512) == 0 ? ra3Var.f(hp0Var) : ra3Var.h(hp0Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i4 |= ra3Var.f(ic1Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i4 |= ra3Var.g(z) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i4 |= ra3Var.f(lu4Var) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND;
        }
        int i28 = i3 & 64;
        if (i28 != 0) {
            i4 |= 1572864;
            z5 = z2;
        } else {
            z5 = z2;
            if ((i & 1572864) == 0) {
                i4 |= ra3Var.g(z5) ? 1048576 : 524288;
            }
        }
        int i29 = i3 & 128;
        if (i29 == 0) {
            if ((i & 12582912) == 0) {
                i4 |= ra3Var.g(z3) ? 8388608 : 4194304;
            }
            i5 = i4 | 100663296;
            i6 = i3 & 512;
            if (i6 != 0) {
                if ((i & 805306368) == 0) {
                    x83Var9 = x83Var3;
                    if (ra3Var.h(x83Var9)) {
                        i7 = 536870912;
                    } else {
                        i7 = 268435456;
                    }
                    i5 |= i7;
                }
                i8 = i5;
                i9 = i3 & 1024;
                if (i9 != 0) {
                    i11 = i2 | 6;
                } else {
                    if (ra3Var.h(x83Var4)) {
                        i10 = 4;
                    } else {
                        i10 = 2;
                    }
                    i11 = i2 | i10;
                }
                i12 = i3 & 2048;
                if (i12 != 0) {
                    i11 |= 48;
                } else if ((i2 & 48) != 0) {
                    i11 |= ra3Var.h(x83Var5) ? 32 : 16;
                }
                i13 = i11;
                i14 = i3 & 4096;
                if (i14 != 0) {
                    i15 = i13 | 384;
                } else {
                    i15 = i13 | (ra3Var.h(x83Var6) ? 256 : 128);
                }
                i16 = i3 & 8192;
                if (i16 != 0) {
                    i17 = i15 | 3072;
                } else {
                    i17 = i15 | (ra3Var.h(z83Var) ? 2048 : 1024);
                }
                i18 = i3 & 16384;
                if (i18 != 0) {
                    i19 = i17 | 24576;
                } else {
                    i19 = i17 | (ra3Var.h(x83Var7) ? 16384 : 8192);
                }
                i20 = i19;
                if ((i8 & 306783379) == 306783378 || (i20 & 74899) != 74898) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (ra3Var.R(i8 & 1, z6)) {
                    if (i27 != 0) {
                        x83Var8 = null;
                    }
                    if (i28 != 0) {
                        z5 = false;
                    }
                    if (i29 != 0) {
                        z10 = false;
                    } else {
                        z10 = z3;
                    }
                    i21 = 18;
                    lo8Var = wk1.a;
                    if (i6 != 0) {
                        objO13 = ra3Var.O();
                        if (objO13 == lo8Var) {
                            objO13 = new e04(i21);
                            ra3Var.k0(objO13);
                        }
                        x83Var9 = (x83) objO13;
                    }
                    if (i9 != 0) {
                        objO12 = ra3Var.O();
                        if (objO12 == lo8Var) {
                            objO12 = new e04(18);
                            ra3Var.k0(objO12);
                        }
                        x83Var17 = (x83) objO12;
                    } else {
                        z10 = z10;
                        x83Var17 = x83Var4;
                    }
                    if (i12 != 0) {
                        objO11 = ra3Var.O();
                        if (objO11 == lo8Var) {
                            objO11 = new e04(18);
                            ra3Var.k0(objO11);
                        }
                        x83Var18 = (x83) objO11;
                    } else {
                        fy6Var2 = fy6Var2;
                        x83Var18 = x83Var5;
                    }
                    if (i14 != 0) {
                        objO10 = ra3Var.O();
                        if (objO10 == lo8Var) {
                            objO10 = new tj2(7);
                            ra3Var.k0(objO10);
                        }
                        x83Var19 = (x83) objO10;
                    } else {
                        z16 = z16;
                        x83Var19 = x83Var6;
                    }
                    if (i16 != 0) {
                        objO9 = ra3Var.O();
                        if (objO9 == lo8Var) {
                            objO9 = new ri6(22);
                            ra3Var.k0(objO9);
                        }
                        z83Var3 = (z83) objO9;
                    } else {
                        z5 = z5;
                        z83Var3 = z83Var;
                    }
                    if (i18 != 0) {
                        objO8 = ra3Var.O();
                        if (objO8 == lo8Var) {
                            objO8 = new gg1(2);
                            ra3Var.k0(objO8);
                        }
                        x83Var20 = (x83) objO8;
                    } else {
                        x83Var18 = x83Var18;
                        x83Var20 = x83Var7;
                    }
                    int i30 = i8 >> 6;
                    int i31 = (i8 << 6) & 896;
                    int i32 = ((i8 >> 15) & 14) | (i30 & 112) | i31 | ((i8 << 3) & 7168) | (i8 & 57344) | (i30 & 458752);
                    int i33 = i20 << 12;
                    i22 = i32 | (i33 & 3670016) | (i33 & 29360128) | (i33 & 234881024);
                    lu4Var.getClass();
                    x83Var21 = x83Var8;
                    da0Var = (da0) ic1Var.X;
                    x83Var22 = x83Var17;
                    if (z && hp0Var.m) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    lu4 lu4VarC = lu4Var.c(new s01(x83Var));
                    w76Var = w76.Y;
                    iu4Var = iu4.b;
                    if (z16) {
                        ra3Var.a0(-1981119165);
                        if (w76Var3 == w76Var) {
                            w76Var2 = w76Var;
                            i26 = Build.VERSION.SDK_INT >= 33 ? 1600 : 1050;
                            int i34 = (i22 & 896) | 6 | ((i22 >> 3) & 7168);
                            String str = ay6.a;
                            fy6Var2.getClass();
                            oy4VarN7 = a5a.n(x83Var, ra3Var);
                            Boolean boolValueOf = Boolean.valueOf(z);
                            Boolean bool2 = Boolean.TRUE;
                            fy6 fy6Var3 = fy6Var2;
                            Object[] objArr = {fy6Var3, boolValueOf, 650, bool2, Boolean.FALSE, bool2, fValueOf, Integer.valueOf(i26)};
                            f = fValueOf;
                            fy6Var = fy6Var3;
                            zF5 = ra3Var.f(oy4VarN7) | ra3Var.g(false) | ra3Var.f(fy6Var) | ((((i34 & 7168) ^ 3072) <= 2048 && ra3Var.g(z)) || (i34 & 3072) == 2048) | ra3Var.d(650) | ra3Var.g(true) | ra3Var.d(i26) | ra3Var.c(1.0f) | ra3Var.g(true);
                            objO7 = ra3Var.O();
                            if (zF5 || objO7 == lo8Var) {
                                objO7 = new zx6(fy6Var, z, i26, oy4VarN7);
                                ra3Var.k0(objO7);
                            }
                            lu4VarB = h67.b(iu4Var, objArr, (PointerInputEventHandler) objO7);
                            ra3Var.p(false);
                        } else {
                            w76Var2 = w76Var;
                        }
                        int i35 = (i22 & 896) | 6 | ((i22 >> 3) & 7168);
                        String str2 = ay6.a;
                        fy6Var2.getClass();
                        oy4VarN7 = a5a.n(x83Var, ra3Var);
                        Boolean boolValueOf2 = Boolean.valueOf(z);
                        Boolean bool3 = Boolean.TRUE;
                        fy6 fy6Var4 = fy6Var2;
                        Object[] objArr2 = {fy6Var4, boolValueOf2, 650, bool3, Boolean.FALSE, bool3, fValueOf, Integer.valueOf(i26)};
                        f = fValueOf;
                        fy6Var = fy6Var4;
                        zF5 = ra3Var.f(oy4VarN7) | ra3Var.g(false) | ra3Var.f(fy6Var) | ((((i35 & 7168) ^ 3072) <= 2048 && ra3Var.g(z)) || (i35 & 3072) == 2048) | ra3Var.d(650) | ra3Var.g(true) | ra3Var.d(i26) | ra3Var.c(1.0f) | ra3Var.g(true);
                        objO7 = ra3Var.O();
                        if (zF5) {
                            objO7 = new zx6(fy6Var, z, i26, oy4VarN7);
                            ra3Var.k0(objO7);
                        } else {
                            objO7 = new zx6(fy6Var, z, i26, oy4VarN7);
                            ra3Var.k0(objO7);
                        }
                        lu4VarB = h67.b(iu4Var, objArr2, (PointerInputEventHandler) objO7);
                        ra3Var.p(false);
                    } else {
                        w76Var2 = w76Var;
                        f = fValueOf;
                        fy6Var = fy6Var2;
                        ra3Var.a0(-1981108103);
                        ra3Var.p(false);
                        lu4VarB = iu4Var;
                    }
                    lu4 lu4VarC2 = lu4VarC.c(lu4VarB);
                    yp2Var = (yp2) ic1Var.W;
                    i23 = i22 & 896;
                    lu4VarC2.getClass();
                    yp2Var.getClass();
                    oy4VarN = a5a.n(x83Var, ra3Var);
                    oy4VarN2 = a5a.n(x83Var19, ra3Var);
                    z83Var4 = z83Var3;
                    oy4VarN3 = a5a.n(z83Var4, ra3Var);
                    x83 x83Var27 = x83Var20;
                    oy4VarN4 = a5a.n(x83Var27, ra3Var);
                    bool = Boolean.TRUE;
                    Object[] objArr3 = {yp2Var, bool, new ch2(56.0f), new ch2(700.0f), bool, bool, new ch2(4.0f), new ch2(12.0f), new ch2(36.0f)};
                    zG = ra3Var.g(true) | ra3Var.c(56.0f) | ra3Var.c(700.0f) | ra3Var.c(4.0f) | ra3Var.c(12.0f) | ra3Var.c(36.0f) | ra3Var.f(oy4VarN) | ra3Var.f(oy4VarN2) | ra3Var.f(yp2Var) | ra3Var.g(true) | ra3Var.g(true) | ra3Var.f(oy4VarN4) | ra3Var.f(oy4VarN3);
                    objO = ra3Var.O();
                    if (zG || objO == lo8Var) {
                        objO = new sp2(yp2Var, oy4VarN, oy4VarN2, oy4VarN4, oy4VarN3, 0);
                        ra3Var.k0(objO);
                    }
                    lu4 lu4VarB5 = h67.b(lu4VarC2, objArr3, (PointerInputEventHandler) objO);
                    if (z11) {
                        ra3Var.a0(-1981095598);
                        lu4 lu4VarB6 = wr9.b((yp2) ic1Var.W, x83Var, z10, ra3Var, i23 | 6 | ((i22 >> 3) & 57344), 131060);
                        x83Var23 = x83Var;
                        ra3Var2 = ra3Var;
                        String str3 = ba0.a;
                        lu4VarB6.getClass();
                        da0Var.getClass();
                        oy4VarN5 = a5a.n(x83Var23, ra3Var2);
                        Object[] objArr4 = {da0Var, bool, Boolean.FALSE, f, bool};
                        zG2 = ra3Var2.g(true) | ra3Var2.f(oy4VarN5) | ra3Var2.g(true) | ra3Var2.f(da0Var) | ra3Var2.c(1.0f) | ra3Var2.g(false);
                        objO5 = ra3Var2.O();
                        if (zG2 || objO5 == lo8Var) {
                            objO5 = new aa0(0, da0Var, oy4VarN5);
                            ra3Var2.k0(objO5);
                        }
                        lu4 lu4VarB7 = h67.b(lu4VarB6, objArr4, (PointerInputEventHandler) objO5);
                        lu4VarB7.getClass();
                        oy4VarN6 = a5a.n(x83Var23, ra3Var2);
                        zF4 = ra3Var2.f(da0Var) | ra3Var2.f(oy4VarN6) | ra3Var2.c(1.5f) | ra3Var2.c(4.0f) | ra3Var2.c(0.006f) | ra3Var2.c(0.5f) | ra3Var2.c(36.0f) | ra3Var2.c(2.5f) | ra3Var2.c(56.0f) | ra3Var2.c(2.5f);
                        objO6 = ra3Var2.O();
                        if (zF4 || objO6 == lo8Var) {
                            objO6 = new n(18, da0Var, oy4VarN6);
                            ra3Var2.k0(objO6);
                        }
                        lu4VarB2 = j89.b(lu4VarB7, (z83) objO6);
                        ra3Var2.p(false);
                    } else {
                        x83Var23 = x83Var;
                        ra3Var2 = ra3Var;
                        ra3Var2.a0(-1981093546);
                        lu4VarB2 = wr9.b((yp2) ic1Var.W, x83Var23, z10, ra3Var2, i23 | 14155782 | ((i22 >> 3) & 57344), 130964);
                        ra3Var2.p(false);
                    }
                    lu4 lu4VarC3 = lu4VarB5.c(lu4VarB2);
                    long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(0.5f)) << 32) | (((long) Float.floatToRawIntBits(0.5f)) & 4294967295L);
                    lu4VarC3.getClass();
                    x83Var9.getClass();
                    x83 x83Var28 = x83Var9;
                    lu4 lu4VarB8 = j89.b(lu4VarC3, new jq0(x83Var28, x83Var23, jFloatToRawIntBits));
                    if (z16 || w76Var3 != w76Var2 || (i24 = Build.VERSION.SDK_INT) < 33) {
                        hp0Var2 = hp0Var;
                        iu4Var2 = iu4Var;
                        z83Var4 = z83Var4;
                        x83Var24 = x83Var22;
                        z12 = false;
                        ra3Var2.a0(-1716137926);
                        ra3Var2.p(false);
                        lu4VarB3 = iu4Var2;
                    } else {
                        ra3Var2.a0(-1716163376);
                        hp0Var2 = hp0Var;
                        long j = hp0Var2.d;
                        ra3Var2.a0(-1660995884);
                        boolean z17 = (i8 & 896) == 256 || ((i8 & 512) != 0 && ra3Var2.h(hp0Var2));
                        Object objO14 = ra3Var2.O();
                        if (z17) {
                            lo8Var2 = lo8Var;
                        } else {
                            lo8Var2 = lo8Var;
                            if (objO14 == lo8Var2) {
                            }
                            n93Var = (n93) objO14;
                            ra3Var2.p(false);
                            i25 = i31 | 6 | (i33 & 57344);
                            String str4 = uf2.a;
                            fy6Var.getClass();
                            ra3Var2.a0(-1156765659);
                            if (i24 < 33) {
                                ra3Var2.p(false);
                                z12 = false;
                                iu4Var2 = iu4Var;
                                lu4VarB3 = iu4Var2;
                                z83Var4 = z83Var4;
                                x83Var24 = x83Var22;
                            } else {
                                objO2 = ra3Var2.O();
                                if (objO2 == lo8Var2) {
                                    objO2 = new sf2();
                                    ra3Var2.k0(objO2);
                                }
                                sf2Var = (sf2) objO2;
                                if (n93Var == null) {
                                    ra3Var2.a0(744746569);
                                    ra3Var2.p(false);
                                    lu4VarD = iu4Var;
                                    x83Var24 = x83Var22;
                                } else {
                                    ra3Var2.a0(744747444);
                                    zF = ((((i25 & 896) ^ 384) <= 256 && ra3Var2.f(x83Var23)) || (i25 & 384) == 256) | ra3Var2.f(fy6Var);
                                    if (((i25 & 57344) ^ 24576) > 16384) {
                                        x83Var24 = x83Var22;
                                        if (!ra3Var2.f(x83Var24)) {
                                            z14 = zF;
                                        }
                                        z15 = true;
                                        zF2 = z14 | z15 | ra3Var2.f(n93Var);
                                        objO3 = ra3Var2.O();
                                        if (!zF2 || objO3 == lo8Var2) {
                                            objO3 = new n7(x83Var, fy6Var, x83Var24, n93Var, 9);
                                            x83Var23 = x83Var;
                                            ra3Var2.k0(objO3);
                                        } else {
                                            x83Var23 = x83Var;
                                        }
                                        lu4VarD = d79.d(iu4Var, (z83) objO3);
                                        ra3Var2.p(false);
                                    } else {
                                        x83Var24 = x83Var22;
                                    }
                                    z14 = zF;
                                    if ((i25 & 24576) == 16384) {
                                        z15 = true;
                                    } else {
                                        z15 = false;
                                    }
                                    zF2 = z14 | z15 | ra3Var2.f(n93Var);
                                    objO3 = ra3Var2.O();
                                    if (zF2) {
                                        objO3 = new n7(x83Var, fy6Var, x83Var24, n93Var, 9);
                                        x83Var23 = x83Var;
                                        ra3Var2.k0(objO3);
                                    } else {
                                        objO3 = new n7(x83Var, fy6Var, x83Var24, n93Var, 9);
                                        x83Var23 = x83Var;
                                        ra3Var2.k0(objO3);
                                    }
                                    lu4VarD = d79.d(iu4Var, (z83) objO3);
                                    ra3Var2.p(false);
                                }
                                iu4Var2 = iu4Var;
                                zF3 = ra3Var2.f(fy6Var) | ((((i25 & 57344) ^ 24576) <= 16384 && ra3Var2.f(x83Var24)) || (i25 & 24576) == 16384) | ((((i25 & 896) ^ 384) <= 256 && ra3Var2.f(x83Var23)) || (i25 & 384) == 256) | ra3Var2.h(sf2Var) | ra3Var2.e(j);
                                objO4 = ra3Var2.O();
                                if (zF3 || objO4 == lo8Var2) {
                                    objO4 = new tf2(fy6Var, x83Var24, x83Var23, sf2Var, j);
                                    ra3Var2.k0(objO4);
                                }
                                lu4VarB3 = j89.b(lu4VarD, (z83) objO4);
                                z12 = false;
                                ra3Var2.p(false);
                            }
                            ra3Var2.p(z12);
                        }
                        objO14 = new a0(7, hp0Var2);
                        ra3Var2.k0(objO14);
                        n93Var = (n93) objO14;
                        ra3Var2.p(false);
                        i25 = i31 | 6 | (i33 & 57344);
                        String str5 = uf2.a;
                        fy6Var.getClass();
                        ra3Var2.a0(-1156765659);
                        if (i24 < 33) {
                            ra3Var2.p(false);
                            z12 = false;
                            iu4Var2 = iu4Var;
                            lu4VarB3 = iu4Var2;
                            z83Var4 = z83Var4;
                            x83Var24 = x83Var22;
                        } else {
                            objO2 = ra3Var2.O();
                            if (objO2 == lo8Var2) {
                                objO2 = new sf2();
                                ra3Var2.k0(objO2);
                            }
                            sf2Var = (sf2) objO2;
                            if (n93Var == null) {
                                ra3Var2.a0(744746569);
                                ra3Var2.p(false);
                                lu4VarD = iu4Var;
                                x83Var24 = x83Var22;
                            } else {
                                ra3Var2.a0(744747444);
                                zF = ((((i25 & 896) ^ 384) <= 256 && ra3Var2.f(x83Var23)) || (i25 & 384) == 256) | ra3Var2.f(fy6Var);
                                if (((i25 & 57344) ^ 24576) > 16384) {
                                    x83Var24 = x83Var22;
                                    if (!ra3Var2.f(x83Var24)) {
                                        z14 = zF;
                                    }
                                    z15 = true;
                                    zF2 = z14 | z15 | ra3Var2.f(n93Var);
                                    objO3 = ra3Var2.O();
                                    if (zF2) {
                                        objO3 = new n7(x83Var, fy6Var, x83Var24, n93Var, 9);
                                        x83Var23 = x83Var;
                                        ra3Var2.k0(objO3);
                                    } else {
                                        objO3 = new n7(x83Var, fy6Var, x83Var24, n93Var, 9);
                                        x83Var23 = x83Var;
                                        ra3Var2.k0(objO3);
                                    }
                                    lu4VarD = d79.d(iu4Var, (z83) objO3);
                                    ra3Var2.p(false);
                                } else {
                                    x83Var24 = x83Var22;
                                }
                                z14 = zF;
                                if ((i25 & 24576) == 16384) {
                                    z15 = true;
                                } else {
                                    z15 = false;
                                }
                                zF2 = z14 | z15 | ra3Var2.f(n93Var);
                                objO3 = ra3Var2.O();
                                if (zF2) {
                                    objO3 = new n7(x83Var, fy6Var, x83Var24, n93Var, 9);
                                    x83Var23 = x83Var;
                                    ra3Var2.k0(objO3);
                                } else {
                                    objO3 = new n7(x83Var, fy6Var, x83Var24, n93Var, 9);
                                    x83Var23 = x83Var;
                                    ra3Var2.k0(objO3);
                                }
                                lu4VarD = d79.d(iu4Var, (z83) objO3);
                                ra3Var2.p(false);
                            }
                            iu4Var2 = iu4Var;
                            zF3 = ra3Var2.f(fy6Var) | ((((i25 & 57344) ^ 24576) <= 16384 && ra3Var2.f(x83Var24)) || (i25 & 24576) == 16384) | ((((i25 & 896) ^ 384) <= 256 && ra3Var2.f(x83Var23)) || (i25 & 384) == 256) | ra3Var2.h(sf2Var) | ra3Var2.e(j);
                            objO4 = ra3Var2.O();
                            if (zF3) {
                                objO4 = new tf2(fy6Var, x83Var24, x83Var23, sf2Var, j);
                                ra3Var2.k0(objO4);
                            } else {
                                objO4 = new tf2(fy6Var, x83Var24, x83Var23, sf2Var, j);
                                ra3Var2.k0(objO4);
                            }
                            lu4VarB3 = j89.b(lu4VarD, (z83) objO4);
                            z12 = false;
                            ra3Var2.p(false);
                        }
                        ra3Var2.p(z12);
                    }
                    lu4 lu4VarC4 = lu4VarB8.c(lu4VarB3);
                    b30 b30Var = ro3.V;
                    sn4 sn4VarD = o70.d(b30Var, z12);
                    int iHashCode = Long.hashCode(ra3Var2.T);
                    qk5 qk5VarL = ra3Var2.l();
                    lu4 lu4VarD2 = x29.d(ra3Var2, lu4VarC4);
                    qk1.h.getClass();
                    ra3Var2.e0();
                    z13 = ra3Var2.S;
                    e04Var = u64.M0;
                    if (z13) {
                        ra3Var2.k(e04Var);
                    } else {
                        ra3Var2.n0();
                    }
                    xj1 xj1Var = m7a.a0;
                    t58.e(xj1Var, ra3Var2, sn4VarD);
                    xj1 xj1Var2 = m7a.Z;
                    t58.e(xj1Var2, ra3Var2, qk5VarL);
                    Integer numValueOf = Integer.valueOf(iHashCode);
                    xj1 xj1Var3 = m7a.b0;
                    t58.e(xj1Var3, ra3Var2, numValueOf);
                    t58.d(ra3Var2);
                    xj1 xj1Var4 = m7a.Y;
                    t58.e(xj1Var4, ra3Var2, lu4VarD2);
                    if (hp0Var2.k) {
                        ra3Var2.a0(-478345665);
                        o70.a(pt0.c(nt6.c, x83Var23, hp0Var2.e), ra3Var2, 0);
                        ra3Var2.p(false);
                    } else {
                        ra3Var2.a0(-478169802);
                        ra3Var2.p(false);
                    }
                    xz2Var = nt6.c;
                    lu4 lu4VarB9 = pt0.b(xz2Var, x83Var23, hp0Var2.a);
                    if (hp0Var2.l || x83Var21 == null) {
                        x83Var25 = x83Var21;
                        ns0Var = iu4Var2;
                    } else {
                        x83Var23.getClass();
                        x83Var25 = x83Var21;
                        ns0Var = new ns0(x83Var23, x83Var25, new of3());
                    }
                    o70.a(lu4VarB9.c(ns0Var), ra3Var2, 0);
                    lu4 lu4VarV = v(xz2Var, x83Var24);
                    if (hp0Var2.n) {
                        lu4VarB4 = sf3.b(x83Var23);
                    } else {
                        lu4VarB4 = iu4Var2;
                    }
                    lu4 lu4VarC5 = lu4VarV.c(lu4VarB4);
                    if (z16 || z5) {
                        lu4VarT = iu4Var2;
                    } else {
                        lu4VarT = t(hp0Var2, ic1Var, x83Var23);
                    }
                    o70.a(lu4VarC5.c(lu4VarT), ra3Var2, 0);
                    x83Var23.getClass();
                    lu4 lu4VarC6 = xz2Var.c(new ip0(x83Var23));
                    sn4 sn4VarD2 = o70.d(b30Var, false);
                    int iHashCode2 = Long.hashCode(ra3Var2.T);
                    qk5 qk5VarL2 = ra3Var2.l();
                    lu4 lu4VarD3 = x29.d(ra3Var2, lu4VarC6);
                    ra3Var2.e0();
                    if (ra3Var2.S) {
                        ra3Var2.k(e04Var);
                    } else {
                        ra3Var2.n0();
                    }
                    t58.e(xj1Var, ra3Var2, sn4VarD2);
                    t58.e(xj1Var2, ra3Var2, qk5VarL2);
                    hi0.r(iHashCode2, ra3Var2, xj1Var3, ra3Var2);
                    t58.e(xj1Var4, ra3Var2, lu4VarD3);
                    ij1Var2 = ij1Var;
                    ij1Var2.h(t70.a, ra3Var2, 54);
                    ra3Var2.p(true);
                    if (hp0Var2.h) {
                        ra3Var2.a0(-477251892);
                        x83Var26 = x83Var18;
                        lu4 lu4VarV2 = v(xz2Var, x83Var26);
                        long j2 = hp0Var2.b;
                        float f2 = hp0Var2.g;
                        lu4VarV2.getClass();
                        x83Var.getClass();
                        ut0 ut0Var = new ut0(x83Var, j2, f2, x83Var26);
                        x83Var10 = x83Var;
                        o70.a(lu4VarV2.c(ut0Var), ra3Var2, 0);
                        ra3Var2.p(false);
                    } else {
                        x83Var10 = x83Var;
                        x83Var26 = x83Var18;
                        ra3Var2.a0(-476996266);
                        ra3Var2.p(false);
                    }
                    lu4 lu4VarV3 = v(xz2Var, x83Var24);
                    if (z16 || !z5) {
                        lu4VarT2 = iu4Var2;
                    } else {
                        lu4VarT2 = t(hp0Var2, ic1Var, x83Var10);
                    }
                    lu4 lu4VarC7 = lu4VarV3.c(lu4VarT2);
                    if (hp0Var2.i) {
                        lu4VarA = jt0.a(hp0Var2.c, x83Var10);
                    } else {
                        lu4VarA = iu4Var2;
                    }
                    o70.a(lu4VarC7.c(lu4VarA), ra3Var2, 0);
                    ra3Var2.p(true);
                    z8 = true;
                    x83Var11 = x83Var24;
                    x83Var14 = x83Var25;
                    x83Var15 = x83Var19;
                    z9 = z5;
                    z7 = z10;
                    z83Var2 = z83Var4;
                    x83Var16 = x83Var27;
                    x83Var13 = x83Var28;
                    x83Var12 = x83Var26;
                } else {
                    ra3Var2 = ra3Var;
                    x83Var10 = x83Var;
                    ij1Var2 = ij1Var;
                    ra3Var2.U();
                    z7 = z3;
                    z8 = z4;
                    x83Var11 = x83Var4;
                    x83Var12 = x83Var5;
                    x83Var13 = x83Var9;
                    x83Var14 = x83Var8;
                    z9 = z5;
                    x83Var15 = x83Var6;
                    z83Var2 = z83Var;
                    x83Var16 = x83Var7;
                }
                m16VarT = ra3Var2.t();
                if (m16VarT != null) {
                    final ij1 ij1Var3 = ij1Var2;
                    final x83 x83Var29 = x83Var10;
                    m16VarT.d = new n93() { // from class: gq0
                        @Override // defpackage.n93
                        public final Object k(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iJ = hv9.j(i | 1);
                            int iJ2 = hv9.j(i2);
                            f58.j(x83Var29, x83Var14, hp0Var, ic1Var, z, lu4Var, z9, z7, z8, x83Var13, x83Var11, x83Var12, x83Var15, z83Var2, x83Var16, ij1Var3, (ra3) obj, iJ, iJ2, i3);
                            return mm7.a;
                        }
                    };
                }
            }
            i5 = i4 | 905969664;
            x83Var9 = x83Var3;
            i8 = i5;
            i9 = i3 & 1024;
            if (i9 != 0) {
                i11 = i2 | 6;
            } else {
                if (ra3Var.h(x83Var4)) {
                    i10 = 4;
                } else {
                    i10 = 2;
                }
                i11 = i2 | i10;
            }
            i12 = i3 & 2048;
            if (i12 != 0) {
                i11 |= 48;
            } else if ((i2 & 48) != 0) {
                i11 |= ra3Var.h(x83Var5) ? 32 : 16;
            }
            i13 = i11;
            i14 = i3 & 4096;
            if (i14 != 0) {
                i15 = i13 | 384;
            } else {
                i15 = i13 | (ra3Var.h(x83Var6) ? 256 : 128);
            }
            i16 = i3 & 8192;
            if (i16 != 0) {
                i17 = i15 | 3072;
            } else {
                i17 = i15 | (ra3Var.h(z83Var) ? 2048 : 1024);
            }
            i18 = i3 & 16384;
            if (i18 != 0) {
                i19 = i17 | 24576;
            } else {
                i19 = i17 | (ra3Var.h(x83Var7) ? 16384 : 8192);
            }
            i20 = i19;
            if ((i8 & 306783379) == 306783378) {
                z6 = true;
            } else {
                z6 = true;
            }
            if (ra3Var.R(i8 & 1, z6)) {
                if (i27 != 0) {
                    x83Var8 = null;
                }
                if (i28 != 0) {
                    z5 = false;
                }
                if (i29 != 0) {
                    z10 = false;
                } else {
                    z10 = z3;
                }
                i21 = 18;
                lo8Var = wk1.a;
                if (i6 != 0) {
                    objO13 = ra3Var.O();
                    if (objO13 == lo8Var) {
                        objO13 = new e04(i21);
                        ra3Var.k0(objO13);
                    }
                    x83Var9 = (x83) objO13;
                }
                if (i9 != 0) {
                    objO12 = ra3Var.O();
                    if (objO12 == lo8Var) {
                        objO12 = new e04(18);
                        ra3Var.k0(objO12);
                    }
                    x83Var17 = (x83) objO12;
                } else {
                    z10 = z10;
                    x83Var17 = x83Var4;
                }
                if (i12 != 0) {
                    objO11 = ra3Var.O();
                    if (objO11 == lo8Var) {
                        objO11 = new e04(18);
                        ra3Var.k0(objO11);
                    }
                    x83Var18 = (x83) objO11;
                } else {
                    fy6Var2 = fy6Var2;
                    x83Var18 = x83Var5;
                }
                if (i14 != 0) {
                    objO10 = ra3Var.O();
                    if (objO10 == lo8Var) {
                        objO10 = new tj2(7);
                        ra3Var.k0(objO10);
                    }
                    x83Var19 = (x83) objO10;
                } else {
                    z16 = z16;
                    x83Var19 = x83Var6;
                }
                if (i16 != 0) {
                    objO9 = ra3Var.O();
                    if (objO9 == lo8Var) {
                        objO9 = new ri6(22);
                        ra3Var.k0(objO9);
                    }
                    z83Var3 = (z83) objO9;
                } else {
                    z5 = z5;
                    z83Var3 = z83Var;
                }
                if (i18 != 0) {
                    objO8 = ra3Var.O();
                    if (objO8 == lo8Var) {
                        objO8 = new gg1(2);
                        ra3Var.k0(objO8);
                    }
                    x83Var20 = (x83) objO8;
                } else {
                    x83Var18 = x83Var18;
                    x83Var20 = x83Var7;
                }
                int i36 = i8 >> 6;
                int i37 = (i8 << 6) & 896;
                int i38 = ((i8 >> 15) & 14) | (i36 & 112) | i37 | ((i8 << 3) & 7168) | (i8 & 57344) | (i36 & 458752);
                int i39 = i20 << 12;
                i22 = i38 | (i39 & 3670016) | (i39 & 29360128) | (i39 & 234881024);
                lu4Var.getClass();
                x83Var21 = x83Var8;
                da0Var = (da0) ic1Var.X;
                x83Var22 = x83Var17;
                if (z) {
                    z11 = false;
                } else {
                    z11 = false;
                }
                lu4 lu4VarC8 = lu4Var.c(new s01(x83Var));
                w76Var = w76.Y;
                iu4Var = iu4.b;
                if (z16) {
                    ra3Var.a0(-1981119165);
                    if (w76Var3 == w76Var) {
                        w76Var2 = w76Var;
                        if (Build.VERSION.SDK_INT >= 33) {
                        }
                        int i310 = (i22 & 896) | 6 | ((i22 >> 3) & 7168);
                        String str6 = ay6.a;
                        fy6Var2.getClass();
                        oy4VarN7 = a5a.n(x83Var, ra3Var);
                        Boolean boolValueOf3 = Boolean.valueOf(z);
                        Boolean bool4 = Boolean.TRUE;
                        fy6 fy6Var5 = fy6Var2;
                        Object[] objArr5 = {fy6Var5, boolValueOf3, 650, bool4, Boolean.FALSE, bool4, fValueOf, Integer.valueOf(i26)};
                        f = fValueOf;
                        fy6Var = fy6Var5;
                        zF5 = ra3Var.f(oy4VarN7) | ra3Var.g(false) | ra3Var.f(fy6Var) | ((((i310 & 7168) ^ 3072) <= 2048 && ra3Var.g(z)) || (i310 & 3072) == 2048) | ra3Var.d(650) | ra3Var.g(true) | ra3Var.d(i26) | ra3Var.c(1.0f) | ra3Var.g(true);
                        objO7 = ra3Var.O();
                        if (zF5) {
                            objO7 = new zx6(fy6Var, z, i26, oy4VarN7);
                            ra3Var.k0(objO7);
                        } else {
                            objO7 = new zx6(fy6Var, z, i26, oy4VarN7);
                            ra3Var.k0(objO7);
                        }
                        lu4VarB = h67.b(iu4Var, objArr5, (PointerInputEventHandler) objO7);
                        ra3Var.p(false);
                    } else {
                        w76Var2 = w76Var;
                    }
                    int i311 = (i22 & 896) | 6 | ((i22 >> 3) & 7168);
                    String str7 = ay6.a;
                    fy6Var2.getClass();
                    oy4VarN7 = a5a.n(x83Var, ra3Var);
                    Boolean boolValueOf4 = Boolean.valueOf(z);
                    Boolean bool5 = Boolean.TRUE;
                    fy6 fy6Var6 = fy6Var2;
                    Object[] objArr6 = {fy6Var6, boolValueOf4, 650, bool5, Boolean.FALSE, bool5, fValueOf, Integer.valueOf(i26)};
                    f = fValueOf;
                    fy6Var = fy6Var6;
                    zF5 = ra3Var.f(oy4VarN7) | ra3Var.g(false) | ra3Var.f(fy6Var) | ((((i311 & 7168) ^ 3072) <= 2048 && ra3Var.g(z)) || (i311 & 3072) == 2048) | ra3Var.d(650) | ra3Var.g(true) | ra3Var.d(i26) | ra3Var.c(1.0f) | ra3Var.g(true);
                    objO7 = ra3Var.O();
                    if (zF5) {
                        objO7 = new zx6(fy6Var, z, i26, oy4VarN7);
                        ra3Var.k0(objO7);
                    } else {
                        objO7 = new zx6(fy6Var, z, i26, oy4VarN7);
                        ra3Var.k0(objO7);
                    }
                    lu4VarB = h67.b(iu4Var, objArr6, (PointerInputEventHandler) objO7);
                    ra3Var.p(false);
                } else {
                    w76Var2 = w76Var;
                    f = fValueOf;
                    fy6Var = fy6Var2;
                    ra3Var.a0(-1981108103);
                    ra3Var.p(false);
                    lu4VarB = iu4Var;
                }
                lu4 lu4VarC9 = lu4VarC8.c(lu4VarB);
                yp2Var = (yp2) ic1Var.W;
                i23 = i22 & 896;
                lu4VarC9.getClass();
                yp2Var.getClass();
                oy4VarN = a5a.n(x83Var, ra3Var);
                oy4VarN2 = a5a.n(x83Var19, ra3Var);
                z83Var4 = z83Var3;
                oy4VarN3 = a5a.n(z83Var4, ra3Var);
                x83 x83Var210 = x83Var20;
                oy4VarN4 = a5a.n(x83Var210, ra3Var);
                bool = Boolean.TRUE;
                Object[] objArr7 = {yp2Var, bool, new ch2(56.0f), new ch2(700.0f), bool, bool, new ch2(4.0f), new ch2(12.0f), new ch2(36.0f)};
                zG = ra3Var.g(true) | ra3Var.c(56.0f) | ra3Var.c(700.0f) | ra3Var.c(4.0f) | ra3Var.c(12.0f) | ra3Var.c(36.0f) | ra3Var.f(oy4VarN) | ra3Var.f(oy4VarN2) | ra3Var.f(yp2Var) | ra3Var.g(true) | ra3Var.g(true) | ra3Var.f(oy4VarN4) | ra3Var.f(oy4VarN3);
                objO = ra3Var.O();
                if (zG) {
                    objO = new sp2(yp2Var, oy4VarN, oy4VarN2, oy4VarN4, oy4VarN3, 0);
                    ra3Var.k0(objO);
                } else {
                    objO = new sp2(yp2Var, oy4VarN, oy4VarN2, oy4VarN4, oy4VarN3, 0);
                    ra3Var.k0(objO);
                }
                lu4 lu4VarB10 = h67.b(lu4VarC9, objArr7, (PointerInputEventHandler) objO);
                if (z11) {
                    ra3Var.a0(-1981095598);
                    lu4 lu4VarB11 = wr9.b((yp2) ic1Var.W, x83Var, z10, ra3Var, i23 | 6 | ((i22 >> 3) & 57344), 131060);
                    x83Var23 = x83Var;
                    ra3Var2 = ra3Var;
                    String str8 = ba0.a;
                    lu4VarB11.getClass();
                    da0Var.getClass();
                    oy4VarN5 = a5a.n(x83Var23, ra3Var2);
                    Object[] objArr8 = {da0Var, bool, Boolean.FALSE, f, bool};
                    zG2 = ra3Var2.g(true) | ra3Var2.f(oy4VarN5) | ra3Var2.g(true) | ra3Var2.f(da0Var) | ra3Var2.c(1.0f) | ra3Var2.g(false);
                    objO5 = ra3Var2.O();
                    if (zG2) {
                        objO5 = new aa0(0, da0Var, oy4VarN5);
                        ra3Var2.k0(objO5);
                    } else {
                        objO5 = new aa0(0, da0Var, oy4VarN5);
                        ra3Var2.k0(objO5);
                    }
                    lu4 lu4VarB12 = h67.b(lu4VarB11, objArr8, (PointerInputEventHandler) objO5);
                    lu4VarB12.getClass();
                    oy4VarN6 = a5a.n(x83Var23, ra3Var2);
                    zF4 = ra3Var2.f(da0Var) | ra3Var2.f(oy4VarN6) | ra3Var2.c(1.5f) | ra3Var2.c(4.0f) | ra3Var2.c(0.006f) | ra3Var2.c(0.5f) | ra3Var2.c(36.0f) | ra3Var2.c(2.5f) | ra3Var2.c(56.0f) | ra3Var2.c(2.5f);
                    objO6 = ra3Var2.O();
                    if (zF4) {
                        objO6 = new n(18, da0Var, oy4VarN6);
                        ra3Var2.k0(objO6);
                    } else {
                        objO6 = new n(18, da0Var, oy4VarN6);
                        ra3Var2.k0(objO6);
                    }
                    lu4VarB2 = j89.b(lu4VarB12, (z83) objO6);
                    ra3Var2.p(false);
                } else {
                    x83Var23 = x83Var;
                    ra3Var2 = ra3Var;
                    ra3Var2.a0(-1981093546);
                    lu4VarB2 = wr9.b((yp2) ic1Var.W, x83Var23, z10, ra3Var2, i23 | 14155782 | ((i22 >> 3) & 57344), 130964);
                    ra3Var2.p(false);
                }
                lu4 lu4VarC10 = lu4VarB10.c(lu4VarB2);
                long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(0.5f)) << 32) | (((long) Float.floatToRawIntBits(0.5f)) & 4294967295L);
                lu4VarC10.getClass();
                x83Var9.getClass();
                x83 x83Var211 = x83Var9;
                lu4 lu4VarB13 = j89.b(lu4VarC10, new jq0(x83Var211, x83Var23, jFloatToRawIntBits2));
                if (z16) {
                    hp0Var2 = hp0Var;
                    iu4Var2 = iu4Var;
                    z83Var4 = z83Var4;
                    x83Var24 = x83Var22;
                    z12 = false;
                    ra3Var2.a0(-1716137926);
                    ra3Var2.p(false);
                    lu4VarB3 = iu4Var2;
                } else {
                    hp0Var2 = hp0Var;
                    iu4Var2 = iu4Var;
                    z83Var4 = z83Var4;
                    x83Var24 = x83Var22;
                    z12 = false;
                    ra3Var2.a0(-1716137926);
                    ra3Var2.p(false);
                    lu4VarB3 = iu4Var2;
                }
                lu4 lu4VarC11 = lu4VarB13.c(lu4VarB3);
                b30 b30Var2 = ro3.V;
                sn4 sn4VarD3 = o70.d(b30Var2, z12);
                int iHashCode3 = Long.hashCode(ra3Var2.T);
                qk5 qk5VarL3 = ra3Var2.l();
                lu4 lu4VarD4 = x29.d(ra3Var2, lu4VarC11);
                qk1.h.getClass();
                ra3Var2.e0();
                z13 = ra3Var2.S;
                e04Var = u64.M0;
                if (z13) {
                    ra3Var2.k(e04Var);
                } else {
                    ra3Var2.n0();
                }
                xj1 xj1Var5 = m7a.a0;
                t58.e(xj1Var5, ra3Var2, sn4VarD3);
                xj1 xj1Var6 = m7a.Z;
                t58.e(xj1Var6, ra3Var2, qk5VarL3);
                Integer numValueOf2 = Integer.valueOf(iHashCode3);
                xj1 xj1Var7 = m7a.b0;
                t58.e(xj1Var7, ra3Var2, numValueOf2);
                t58.d(ra3Var2);
                xj1 xj1Var8 = m7a.Y;
                t58.e(xj1Var8, ra3Var2, lu4VarD4);
                if (hp0Var2.k) {
                    ra3Var2.a0(-478345665);
                    o70.a(pt0.c(nt6.c, x83Var23, hp0Var2.e), ra3Var2, 0);
                    ra3Var2.p(false);
                } else {
                    ra3Var2.a0(-478169802);
                    ra3Var2.p(false);
                }
                xz2Var = nt6.c;
                lu4 lu4VarB14 = pt0.b(xz2Var, x83Var23, hp0Var2.a);
                if (hp0Var2.l) {
                    x83Var25 = x83Var21;
                    ns0Var = iu4Var2;
                } else {
                    x83Var25 = x83Var21;
                    ns0Var = iu4Var2;
                }
                o70.a(lu4VarB14.c(ns0Var), ra3Var2, 0);
                lu4 lu4VarV4 = v(xz2Var, x83Var24);
                if (hp0Var2.n) {
                    lu4VarB4 = sf3.b(x83Var23);
                } else {
                    lu4VarB4 = iu4Var2;
                }
                lu4 lu4VarC12 = lu4VarV4.c(lu4VarB4);
                if (z16) {
                    lu4VarT = iu4Var2;
                } else {
                    lu4VarT = iu4Var2;
                }
                o70.a(lu4VarC12.c(lu4VarT), ra3Var2, 0);
                x83Var23.getClass();
                lu4 lu4VarC13 = xz2Var.c(new ip0(x83Var23));
                sn4 sn4VarD4 = o70.d(b30Var2, false);
                int iHashCode4 = Long.hashCode(ra3Var2.T);
                qk5 qk5VarL4 = ra3Var2.l();
                lu4 lu4VarD5 = x29.d(ra3Var2, lu4VarC13);
                ra3Var2.e0();
                if (ra3Var2.S) {
                    ra3Var2.k(e04Var);
                } else {
                    ra3Var2.n0();
                }
                t58.e(xj1Var5, ra3Var2, sn4VarD4);
                t58.e(xj1Var6, ra3Var2, qk5VarL4);
                hi0.r(iHashCode4, ra3Var2, xj1Var7, ra3Var2);
                t58.e(xj1Var8, ra3Var2, lu4VarD5);
                ij1Var2 = ij1Var;
                ij1Var2.h(t70.a, ra3Var2, 54);
                ra3Var2.p(true);
                if (hp0Var2.h) {
                    ra3Var2.a0(-477251892);
                    x83Var26 = x83Var18;
                    lu4 lu4VarV5 = v(xz2Var, x83Var26);
                    long j3 = hp0Var2.b;
                    float f3 = hp0Var2.g;
                    lu4VarV5.getClass();
                    x83Var.getClass();
                    ut0 ut0Var2 = new ut0(x83Var, j3, f3, x83Var26);
                    x83Var10 = x83Var;
                    o70.a(lu4VarV5.c(ut0Var2), ra3Var2, 0);
                    ra3Var2.p(false);
                } else {
                    x83Var10 = x83Var;
                    x83Var26 = x83Var18;
                    ra3Var2.a0(-476996266);
                    ra3Var2.p(false);
                }
                lu4 lu4VarV6 = v(xz2Var, x83Var24);
                if (z16) {
                    lu4VarT2 = iu4Var2;
                } else {
                    lu4VarT2 = iu4Var2;
                }
                lu4 lu4VarC14 = lu4VarV6.c(lu4VarT2);
                if (hp0Var2.i) {
                    lu4VarA = jt0.a(hp0Var2.c, x83Var10);
                } else {
                    lu4VarA = iu4Var2;
                }
                o70.a(lu4VarC14.c(lu4VarA), ra3Var2, 0);
                ra3Var2.p(true);
                z8 = true;
                x83Var11 = x83Var24;
                x83Var14 = x83Var25;
                x83Var15 = x83Var19;
                z9 = z5;
                z7 = z10;
                z83Var2 = z83Var4;
                x83Var16 = x83Var210;
                x83Var13 = x83Var211;
                x83Var12 = x83Var26;
            } else {
                ra3Var2 = ra3Var;
                x83Var10 = x83Var;
                ij1Var2 = ij1Var;
                ra3Var2.U();
                z7 = z3;
                z8 = z4;
                x83Var11 = x83Var4;
                x83Var12 = x83Var5;
                x83Var13 = x83Var9;
                x83Var14 = x83Var8;
                z9 = z5;
                x83Var15 = x83Var6;
                z83Var2 = z83Var;
                x83Var16 = x83Var7;
            }
            m16VarT = ra3Var2.t();
            if (m16VarT != null) {
                final ij1 ij1Var4 = ij1Var2;
                final x83 x83Var212 = x83Var10;
                m16VarT.d = new n93() { // from class: gq0
                    @Override // defpackage.n93
                    public final Object k(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iJ = hv9.j(i | 1);
                        int iJ2 = hv9.j(i2);
                        f58.j(x83Var212, x83Var14, hp0Var, ic1Var, z, lu4Var, z9, z7, z8, x83Var13, x83Var11, x83Var12, x83Var15, z83Var2, x83Var16, ij1Var4, (ra3) obj, iJ, iJ2, i3);
                        return mm7.a;
                    }
                };
            }
        }
        i4 |= 12582912;
        i5 = i4 | 100663296;
        i6 = i3 & 512;
        if (i6 != 0) {
            if ((i & 805306368) == 0) {
                x83Var9 = x83Var3;
                if (ra3Var.h(x83Var9)) {
                    i7 = 536870912;
                } else {
                    i7 = 268435456;
                }
                i5 |= i7;
            }
            i8 = i5;
            i9 = i3 & 1024;
            if (i9 != 0) {
                i11 = i2 | 6;
            } else {
                if (ra3Var.h(x83Var4)) {
                    i10 = 4;
                } else {
                    i10 = 2;
                }
                i11 = i2 | i10;
            }
            i12 = i3 & 2048;
            if (i12 != 0) {
                i11 |= 48;
            } else if ((i2 & 48) != 0) {
                i11 |= ra3Var.h(x83Var5) ? 32 : 16;
            }
            i13 = i11;
            i14 = i3 & 4096;
            if (i14 != 0) {
                i15 = i13 | 384;
            } else {
                i15 = i13 | (ra3Var.h(x83Var6) ? 256 : 128);
            }
            i16 = i3 & 8192;
            if (i16 != 0) {
                i17 = i15 | 3072;
            } else {
                i17 = i15 | (ra3Var.h(z83Var) ? 2048 : 1024);
            }
            i18 = i3 & 16384;
            if (i18 != 0) {
                i19 = i17 | 24576;
            } else {
                i19 = i17 | (ra3Var.h(x83Var7) ? 16384 : 8192);
            }
            i20 = i19;
            if ((i8 & 306783379) == 306783378) {
                z6 = true;
            } else {
                z6 = true;
            }
            if (ra3Var.R(i8 & 1, z6)) {
                if (i27 != 0) {
                    x83Var8 = null;
                }
                if (i28 != 0) {
                    z5 = false;
                }
                if (i29 != 0) {
                    z10 = false;
                } else {
                    z10 = z3;
                }
                i21 = 18;
                lo8Var = wk1.a;
                if (i6 != 0) {
                    objO13 = ra3Var.O();
                    if (objO13 == lo8Var) {
                        objO13 = new e04(i21);
                        ra3Var.k0(objO13);
                    }
                    x83Var9 = (x83) objO13;
                }
                if (i9 != 0) {
                    objO12 = ra3Var.O();
                    if (objO12 == lo8Var) {
                        objO12 = new e04(18);
                        ra3Var.k0(objO12);
                    }
                    x83Var17 = (x83) objO12;
                } else {
                    z10 = z10;
                    x83Var17 = x83Var4;
                }
                if (i12 != 0) {
                    objO11 = ra3Var.O();
                    if (objO11 == lo8Var) {
                        objO11 = new e04(18);
                        ra3Var.k0(objO11);
                    }
                    x83Var18 = (x83) objO11;
                } else {
                    fy6Var2 = fy6Var2;
                    x83Var18 = x83Var5;
                }
                if (i14 != 0) {
                    objO10 = ra3Var.O();
                    if (objO10 == lo8Var) {
                        objO10 = new tj2(7);
                        ra3Var.k0(objO10);
                    }
                    x83Var19 = (x83) objO10;
                } else {
                    z16 = z16;
                    x83Var19 = x83Var6;
                }
                if (i16 != 0) {
                    objO9 = ra3Var.O();
                    if (objO9 == lo8Var) {
                        objO9 = new ri6(22);
                        ra3Var.k0(objO9);
                    }
                    z83Var3 = (z83) objO9;
                } else {
                    z5 = z5;
                    z83Var3 = z83Var;
                }
                if (i18 != 0) {
                    objO8 = ra3Var.O();
                    if (objO8 == lo8Var) {
                        objO8 = new gg1(2);
                        ra3Var.k0(objO8);
                    }
                    x83Var20 = (x83) objO8;
                } else {
                    x83Var18 = x83Var18;
                    x83Var20 = x83Var7;
                }
                int i312 = i8 >> 6;
                int i313 = (i8 << 6) & 896;
                int i314 = ((i8 >> 15) & 14) | (i312 & 112) | i313 | ((i8 << 3) & 7168) | (i8 & 57344) | (i312 & 458752);
                int i315 = i20 << 12;
                i22 = i314 | (i315 & 3670016) | (i315 & 29360128) | (i315 & 234881024);
                lu4Var.getClass();
                x83Var21 = x83Var8;
                da0Var = (da0) ic1Var.X;
                x83Var22 = x83Var17;
                if (z) {
                    z11 = false;
                } else {
                    z11 = false;
                }
                lu4 lu4VarC15 = lu4Var.c(new s01(x83Var));
                w76Var = w76.Y;
                iu4Var = iu4.b;
                if (z16) {
                    ra3Var.a0(-1981119165);
                    if (w76Var3 == w76Var) {
                        w76Var2 = w76Var;
                        if (Build.VERSION.SDK_INT >= 33) {
                        }
                        int i316 = (i22 & 896) | 6 | ((i22 >> 3) & 7168);
                        String str9 = ay6.a;
                        fy6Var2.getClass();
                        oy4VarN7 = a5a.n(x83Var, ra3Var);
                        Boolean boolValueOf5 = Boolean.valueOf(z);
                        Boolean bool6 = Boolean.TRUE;
                        fy6 fy6Var7 = fy6Var2;
                        Object[] objArr9 = {fy6Var7, boolValueOf5, 650, bool6, Boolean.FALSE, bool6, fValueOf, Integer.valueOf(i26)};
                        f = fValueOf;
                        fy6Var = fy6Var7;
                        zF5 = ra3Var.f(oy4VarN7) | ra3Var.g(false) | ra3Var.f(fy6Var) | ((((i316 & 7168) ^ 3072) <= 2048 && ra3Var.g(z)) || (i316 & 3072) == 2048) | ra3Var.d(650) | ra3Var.g(true) | ra3Var.d(i26) | ra3Var.c(1.0f) | ra3Var.g(true);
                        objO7 = ra3Var.O();
                        if (zF5) {
                            objO7 = new zx6(fy6Var, z, i26, oy4VarN7);
                            ra3Var.k0(objO7);
                        } else {
                            objO7 = new zx6(fy6Var, z, i26, oy4VarN7);
                            ra3Var.k0(objO7);
                        }
                        lu4VarB = h67.b(iu4Var, objArr9, (PointerInputEventHandler) objO7);
                        ra3Var.p(false);
                    } else {
                        w76Var2 = w76Var;
                    }
                    int i317 = (i22 & 896) | 6 | ((i22 >> 3) & 7168);
                    String str10 = ay6.a;
                    fy6Var2.getClass();
                    oy4VarN7 = a5a.n(x83Var, ra3Var);
                    Boolean boolValueOf6 = Boolean.valueOf(z);
                    Boolean bool7 = Boolean.TRUE;
                    fy6 fy6Var8 = fy6Var2;
                    Object[] objArr10 = {fy6Var8, boolValueOf6, 650, bool7, Boolean.FALSE, bool7, fValueOf, Integer.valueOf(i26)};
                    f = fValueOf;
                    fy6Var = fy6Var8;
                    zF5 = ra3Var.f(oy4VarN7) | ra3Var.g(false) | ra3Var.f(fy6Var) | ((((i317 & 7168) ^ 3072) <= 2048 && ra3Var.g(z)) || (i317 & 3072) == 2048) | ra3Var.d(650) | ra3Var.g(true) | ra3Var.d(i26) | ra3Var.c(1.0f) | ra3Var.g(true);
                    objO7 = ra3Var.O();
                    if (zF5) {
                        objO7 = new zx6(fy6Var, z, i26, oy4VarN7);
                        ra3Var.k0(objO7);
                    } else {
                        objO7 = new zx6(fy6Var, z, i26, oy4VarN7);
                        ra3Var.k0(objO7);
                    }
                    lu4VarB = h67.b(iu4Var, objArr10, (PointerInputEventHandler) objO7);
                    ra3Var.p(false);
                } else {
                    w76Var2 = w76Var;
                    f = fValueOf;
                    fy6Var = fy6Var2;
                    ra3Var.a0(-1981108103);
                    ra3Var.p(false);
                    lu4VarB = iu4Var;
                }
                lu4 lu4VarC16 = lu4VarC15.c(lu4VarB);
                yp2Var = (yp2) ic1Var.W;
                i23 = i22 & 896;
                lu4VarC16.getClass();
                yp2Var.getClass();
                oy4VarN = a5a.n(x83Var, ra3Var);
                oy4VarN2 = a5a.n(x83Var19, ra3Var);
                z83Var4 = z83Var3;
                oy4VarN3 = a5a.n(z83Var4, ra3Var);
                x83 x83Var213 = x83Var20;
                oy4VarN4 = a5a.n(x83Var213, ra3Var);
                bool = Boolean.TRUE;
                Object[] objArr11 = {yp2Var, bool, new ch2(56.0f), new ch2(700.0f), bool, bool, new ch2(4.0f), new ch2(12.0f), new ch2(36.0f)};
                zG = ra3Var.g(true) | ra3Var.c(56.0f) | ra3Var.c(700.0f) | ra3Var.c(4.0f) | ra3Var.c(12.0f) | ra3Var.c(36.0f) | ra3Var.f(oy4VarN) | ra3Var.f(oy4VarN2) | ra3Var.f(yp2Var) | ra3Var.g(true) | ra3Var.g(true) | ra3Var.f(oy4VarN4) | ra3Var.f(oy4VarN3);
                objO = ra3Var.O();
                if (zG) {
                    objO = new sp2(yp2Var, oy4VarN, oy4VarN2, oy4VarN4, oy4VarN3, 0);
                    ra3Var.k0(objO);
                } else {
                    objO = new sp2(yp2Var, oy4VarN, oy4VarN2, oy4VarN4, oy4VarN3, 0);
                    ra3Var.k0(objO);
                }
                lu4 lu4VarB15 = h67.b(lu4VarC16, objArr11, (PointerInputEventHandler) objO);
                if (z11) {
                    ra3Var.a0(-1981095598);
                    lu4 lu4VarB16 = wr9.b((yp2) ic1Var.W, x83Var, z10, ra3Var, i23 | 6 | ((i22 >> 3) & 57344), 131060);
                    x83Var23 = x83Var;
                    ra3Var2 = ra3Var;
                    String str11 = ba0.a;
                    lu4VarB16.getClass();
                    da0Var.getClass();
                    oy4VarN5 = a5a.n(x83Var23, ra3Var2);
                    Object[] objArr12 = {da0Var, bool, Boolean.FALSE, f, bool};
                    zG2 = ra3Var2.g(true) | ra3Var2.f(oy4VarN5) | ra3Var2.g(true) | ra3Var2.f(da0Var) | ra3Var2.c(1.0f) | ra3Var2.g(false);
                    objO5 = ra3Var2.O();
                    if (zG2) {
                        objO5 = new aa0(0, da0Var, oy4VarN5);
                        ra3Var2.k0(objO5);
                    } else {
                        objO5 = new aa0(0, da0Var, oy4VarN5);
                        ra3Var2.k0(objO5);
                    }
                    lu4 lu4VarB17 = h67.b(lu4VarB16, objArr12, (PointerInputEventHandler) objO5);
                    lu4VarB17.getClass();
                    oy4VarN6 = a5a.n(x83Var23, ra3Var2);
                    zF4 = ra3Var2.f(da0Var) | ra3Var2.f(oy4VarN6) | ra3Var2.c(1.5f) | ra3Var2.c(4.0f) | ra3Var2.c(0.006f) | ra3Var2.c(0.5f) | ra3Var2.c(36.0f) | ra3Var2.c(2.5f) | ra3Var2.c(56.0f) | ra3Var2.c(2.5f);
                    objO6 = ra3Var2.O();
                    if (zF4) {
                        objO6 = new n(18, da0Var, oy4VarN6);
                        ra3Var2.k0(objO6);
                    } else {
                        objO6 = new n(18, da0Var, oy4VarN6);
                        ra3Var2.k0(objO6);
                    }
                    lu4VarB2 = j89.b(lu4VarB17, (z83) objO6);
                    ra3Var2.p(false);
                } else {
                    x83Var23 = x83Var;
                    ra3Var2 = ra3Var;
                    ra3Var2.a0(-1981093546);
                    lu4VarB2 = wr9.b((yp2) ic1Var.W, x83Var23, z10, ra3Var2, i23 | 14155782 | ((i22 >> 3) & 57344), 130964);
                    ra3Var2.p(false);
                }
                lu4 lu4VarC17 = lu4VarB15.c(lu4VarB2);
                long jFloatToRawIntBits3 = (((long) Float.floatToRawIntBits(0.5f)) << 32) | (((long) Float.floatToRawIntBits(0.5f)) & 4294967295L);
                lu4VarC17.getClass();
                x83Var9.getClass();
                x83 x83Var214 = x83Var9;
                lu4 lu4VarB18 = j89.b(lu4VarC17, new jq0(x83Var214, x83Var23, jFloatToRawIntBits3));
                if (z16) {
                    hp0Var2 = hp0Var;
                    iu4Var2 = iu4Var;
                    z83Var4 = z83Var4;
                    x83Var24 = x83Var22;
                    z12 = false;
                    ra3Var2.a0(-1716137926);
                    ra3Var2.p(false);
                    lu4VarB3 = iu4Var2;
                } else {
                    hp0Var2 = hp0Var;
                    iu4Var2 = iu4Var;
                    z83Var4 = z83Var4;
                    x83Var24 = x83Var22;
                    z12 = false;
                    ra3Var2.a0(-1716137926);
                    ra3Var2.p(false);
                    lu4VarB3 = iu4Var2;
                }
                lu4 lu4VarC18 = lu4VarB18.c(lu4VarB3);
                b30 b30Var3 = ro3.V;
                sn4 sn4VarD5 = o70.d(b30Var3, z12);
                int iHashCode5 = Long.hashCode(ra3Var2.T);
                qk5 qk5VarL5 = ra3Var2.l();
                lu4 lu4VarD6 = x29.d(ra3Var2, lu4VarC18);
                qk1.h.getClass();
                ra3Var2.e0();
                z13 = ra3Var2.S;
                e04Var = u64.M0;
                if (z13) {
                    ra3Var2.k(e04Var);
                } else {
                    ra3Var2.n0();
                }
                xj1 xj1Var9 = m7a.a0;
                t58.e(xj1Var9, ra3Var2, sn4VarD5);
                xj1 xj1Var10 = m7a.Z;
                t58.e(xj1Var10, ra3Var2, qk5VarL5);
                Integer numValueOf3 = Integer.valueOf(iHashCode5);
                xj1 xj1Var11 = m7a.b0;
                t58.e(xj1Var11, ra3Var2, numValueOf3);
                t58.d(ra3Var2);
                xj1 xj1Var12 = m7a.Y;
                t58.e(xj1Var12, ra3Var2, lu4VarD6);
                if (hp0Var2.k) {
                    ra3Var2.a0(-478345665);
                    o70.a(pt0.c(nt6.c, x83Var23, hp0Var2.e), ra3Var2, 0);
                    ra3Var2.p(false);
                } else {
                    ra3Var2.a0(-478169802);
                    ra3Var2.p(false);
                }
                xz2Var = nt6.c;
                lu4 lu4VarB19 = pt0.b(xz2Var, x83Var23, hp0Var2.a);
                if (hp0Var2.l) {
                    x83Var25 = x83Var21;
                    ns0Var = iu4Var2;
                } else {
                    x83Var25 = x83Var21;
                    ns0Var = iu4Var2;
                }
                o70.a(lu4VarB19.c(ns0Var), ra3Var2, 0);
                lu4 lu4VarV7 = v(xz2Var, x83Var24);
                if (hp0Var2.n) {
                    lu4VarB4 = sf3.b(x83Var23);
                } else {
                    lu4VarB4 = iu4Var2;
                }
                lu4 lu4VarC19 = lu4VarV7.c(lu4VarB4);
                if (z16) {
                    lu4VarT = iu4Var2;
                } else {
                    lu4VarT = iu4Var2;
                }
                o70.a(lu4VarC19.c(lu4VarT), ra3Var2, 0);
                x83Var23.getClass();
                lu4 lu4VarC110 = xz2Var.c(new ip0(x83Var23));
                sn4 sn4VarD6 = o70.d(b30Var3, false);
                int iHashCode6 = Long.hashCode(ra3Var2.T);
                qk5 qk5VarL6 = ra3Var2.l();
                lu4 lu4VarD7 = x29.d(ra3Var2, lu4VarC110);
                ra3Var2.e0();
                if (ra3Var2.S) {
                    ra3Var2.k(e04Var);
                } else {
                    ra3Var2.n0();
                }
                t58.e(xj1Var9, ra3Var2, sn4VarD6);
                t58.e(xj1Var10, ra3Var2, qk5VarL6);
                hi0.r(iHashCode6, ra3Var2, xj1Var11, ra3Var2);
                t58.e(xj1Var12, ra3Var2, lu4VarD7);
                ij1Var2 = ij1Var;
                ij1Var2.h(t70.a, ra3Var2, 54);
                ra3Var2.p(true);
                if (hp0Var2.h) {
                    ra3Var2.a0(-477251892);
                    x83Var26 = x83Var18;
                    lu4 lu4VarV8 = v(xz2Var, x83Var26);
                    long j4 = hp0Var2.b;
                    float f4 = hp0Var2.g;
                    lu4VarV8.getClass();
                    x83Var.getClass();
                    ut0 ut0Var3 = new ut0(x83Var, j4, f4, x83Var26);
                    x83Var10 = x83Var;
                    o70.a(lu4VarV8.c(ut0Var3), ra3Var2, 0);
                    ra3Var2.p(false);
                } else {
                    x83Var10 = x83Var;
                    x83Var26 = x83Var18;
                    ra3Var2.a0(-476996266);
                    ra3Var2.p(false);
                }
                lu4 lu4VarV9 = v(xz2Var, x83Var24);
                if (z16) {
                    lu4VarT2 = iu4Var2;
                } else {
                    lu4VarT2 = iu4Var2;
                }
                lu4 lu4VarC111 = lu4VarV9.c(lu4VarT2);
                if (hp0Var2.i) {
                    lu4VarA = jt0.a(hp0Var2.c, x83Var10);
                } else {
                    lu4VarA = iu4Var2;
                }
                o70.a(lu4VarC111.c(lu4VarA), ra3Var2, 0);
                ra3Var2.p(true);
                z8 = true;
                x83Var11 = x83Var24;
                x83Var14 = x83Var25;
                x83Var15 = x83Var19;
                z9 = z5;
                z7 = z10;
                z83Var2 = z83Var4;
                x83Var16 = x83Var213;
                x83Var13 = x83Var214;
                x83Var12 = x83Var26;
            } else {
                ra3Var2 = ra3Var;
                x83Var10 = x83Var;
                ij1Var2 = ij1Var;
                ra3Var2.U();
                z7 = z3;
                z8 = z4;
                x83Var11 = x83Var4;
                x83Var12 = x83Var5;
                x83Var13 = x83Var9;
                x83Var14 = x83Var8;
                z9 = z5;
                x83Var15 = x83Var6;
                z83Var2 = z83Var;
                x83Var16 = x83Var7;
            }
            m16VarT = ra3Var2.t();
            if (m16VarT != null) {
                final ij1 ij1Var5 = ij1Var2;
                final x83 x83Var215 = x83Var10;
                m16VarT.d = new n93() { // from class: gq0
                    @Override // defpackage.n93
                    public final Object k(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iJ = hv9.j(i | 1);
                        int iJ2 = hv9.j(i2);
                        f58.j(x83Var215, x83Var14, hp0Var, ic1Var, z, lu4Var, z9, z7, z8, x83Var13, x83Var11, x83Var12, x83Var15, z83Var2, x83Var16, ij1Var5, (ra3) obj, iJ, iJ2, i3);
                        return mm7.a;
                    }
                };
            }
        }
        i5 = i4 | 905969664;
        x83Var9 = x83Var3;
        i8 = i5;
        i9 = i3 & 1024;
        if (i9 != 0) {
            i11 = i2 | 6;
        } else {
            if (ra3Var.h(x83Var4)) {
                i10 = 4;
            } else {
                i10 = 2;
            }
            i11 = i2 | i10;
        }
        i12 = i3 & 2048;
        if (i12 != 0) {
            i11 |= 48;
        } else if ((i2 & 48) != 0) {
            i11 |= ra3Var.h(x83Var5) ? 32 : 16;
        }
        i13 = i11;
        i14 = i3 & 4096;
        if (i14 != 0) {
            i15 = i13 | 384;
        } else {
            i15 = i13 | (ra3Var.h(x83Var6) ? 256 : 128);
        }
        i16 = i3 & 8192;
        if (i16 != 0) {
            i17 = i15 | 3072;
        } else {
            i17 = i15 | (ra3Var.h(z83Var) ? 2048 : 1024);
        }
        i18 = i3 & 16384;
        if (i18 != 0) {
            i19 = i17 | 24576;
        } else {
            i19 = i17 | (ra3Var.h(x83Var7) ? 16384 : 8192);
        }
        i20 = i19;
        if ((i8 & 306783379) == 306783378) {
            z6 = true;
        } else {
            z6 = true;
        }
        if (ra3Var.R(i8 & 1, z6)) {
            if (i27 != 0) {
                x83Var8 = null;
            }
            if (i28 != 0) {
                z5 = false;
            }
            if (i29 != 0) {
                z10 = false;
            } else {
                z10 = z3;
            }
            i21 = 18;
            lo8Var = wk1.a;
            if (i6 != 0) {
                objO13 = ra3Var.O();
                if (objO13 == lo8Var) {
                    objO13 = new e04(i21);
                    ra3Var.k0(objO13);
                }
                x83Var9 = (x83) objO13;
            }
            if (i9 != 0) {
                objO12 = ra3Var.O();
                if (objO12 == lo8Var) {
                    objO12 = new e04(18);
                    ra3Var.k0(objO12);
                }
                x83Var17 = (x83) objO12;
            } else {
                z10 = z10;
                x83Var17 = x83Var4;
            }
            if (i12 != 0) {
                objO11 = ra3Var.O();
                if (objO11 == lo8Var) {
                    objO11 = new e04(18);
                    ra3Var.k0(objO11);
                }
                x83Var18 = (x83) objO11;
            } else {
                fy6Var2 = fy6Var2;
                x83Var18 = x83Var5;
            }
            if (i14 != 0) {
                objO10 = ra3Var.O();
                if (objO10 == lo8Var) {
                    objO10 = new tj2(7);
                    ra3Var.k0(objO10);
                }
                x83Var19 = (x83) objO10;
            } else {
                z16 = z16;
                x83Var19 = x83Var6;
            }
            if (i16 != 0) {
                objO9 = ra3Var.O();
                if (objO9 == lo8Var) {
                    objO9 = new ri6(22);
                    ra3Var.k0(objO9);
                }
                z83Var3 = (z83) objO9;
            } else {
                z5 = z5;
                z83Var3 = z83Var;
            }
            if (i18 != 0) {
                objO8 = ra3Var.O();
                if (objO8 == lo8Var) {
                    objO8 = new gg1(2);
                    ra3Var.k0(objO8);
                }
                x83Var20 = (x83) objO8;
            } else {
                x83Var18 = x83Var18;
                x83Var20 = x83Var7;
            }
            int i318 = i8 >> 6;
            int i319 = (i8 << 6) & 896;
            int i3110 = ((i8 >> 15) & 14) | (i318 & 112) | i319 | ((i8 << 3) & 7168) | (i8 & 57344) | (i318 & 458752);
            int i3111 = i20 << 12;
            i22 = i3110 | (i3111 & 3670016) | (i3111 & 29360128) | (i3111 & 234881024);
            lu4Var.getClass();
            x83Var21 = x83Var8;
            da0Var = (da0) ic1Var.X;
            x83Var22 = x83Var17;
            if (z) {
                z11 = false;
            } else {
                z11 = false;
            }
            lu4 lu4VarC112 = lu4Var.c(new s01(x83Var));
            w76Var = w76.Y;
            iu4Var = iu4.b;
            if (z16) {
                ra3Var.a0(-1981119165);
                if (w76Var3 == w76Var) {
                    w76Var2 = w76Var;
                    if (Build.VERSION.SDK_INT >= 33) {
                    }
                    int i3112 = (i22 & 896) | 6 | ((i22 >> 3) & 7168);
                    String str12 = ay6.a;
                    fy6Var2.getClass();
                    oy4VarN7 = a5a.n(x83Var, ra3Var);
                    Boolean boolValueOf7 = Boolean.valueOf(z);
                    Boolean bool8 = Boolean.TRUE;
                    fy6 fy6Var9 = fy6Var2;
                    Object[] objArr13 = {fy6Var9, boolValueOf7, 650, bool8, Boolean.FALSE, bool8, fValueOf, Integer.valueOf(i26)};
                    f = fValueOf;
                    fy6Var = fy6Var9;
                    zF5 = ra3Var.f(oy4VarN7) | ra3Var.g(false) | ra3Var.f(fy6Var) | ((((i3112 & 7168) ^ 3072) <= 2048 && ra3Var.g(z)) || (i3112 & 3072) == 2048) | ra3Var.d(650) | ra3Var.g(true) | ra3Var.d(i26) | ra3Var.c(1.0f) | ra3Var.g(true);
                    objO7 = ra3Var.O();
                    if (zF5) {
                        objO7 = new zx6(fy6Var, z, i26, oy4VarN7);
                        ra3Var.k0(objO7);
                    } else {
                        objO7 = new zx6(fy6Var, z, i26, oy4VarN7);
                        ra3Var.k0(objO7);
                    }
                    lu4VarB = h67.b(iu4Var, objArr13, (PointerInputEventHandler) objO7);
                    ra3Var.p(false);
                } else {
                    w76Var2 = w76Var;
                }
                int i3113 = (i22 & 896) | 6 | ((i22 >> 3) & 7168);
                String str13 = ay6.a;
                fy6Var2.getClass();
                oy4VarN7 = a5a.n(x83Var, ra3Var);
                Boolean boolValueOf8 = Boolean.valueOf(z);
                Boolean bool9 = Boolean.TRUE;
                fy6 fy6Var10 = fy6Var2;
                Object[] objArr14 = {fy6Var10, boolValueOf8, 650, bool9, Boolean.FALSE, bool9, fValueOf, Integer.valueOf(i26)};
                f = fValueOf;
                fy6Var = fy6Var10;
                zF5 = ra3Var.f(oy4VarN7) | ra3Var.g(false) | ra3Var.f(fy6Var) | ((((i3113 & 7168) ^ 3072) <= 2048 && ra3Var.g(z)) || (i3113 & 3072) == 2048) | ra3Var.d(650) | ra3Var.g(true) | ra3Var.d(i26) | ra3Var.c(1.0f) | ra3Var.g(true);
                objO7 = ra3Var.O();
                if (zF5) {
                    objO7 = new zx6(fy6Var, z, i26, oy4VarN7);
                    ra3Var.k0(objO7);
                } else {
                    objO7 = new zx6(fy6Var, z, i26, oy4VarN7);
                    ra3Var.k0(objO7);
                }
                lu4VarB = h67.b(iu4Var, objArr14, (PointerInputEventHandler) objO7);
                ra3Var.p(false);
            } else {
                w76Var2 = w76Var;
                f = fValueOf;
                fy6Var = fy6Var2;
                ra3Var.a0(-1981108103);
                ra3Var.p(false);
                lu4VarB = iu4Var;
            }
            lu4 lu4VarC113 = lu4VarC112.c(lu4VarB);
            yp2Var = (yp2) ic1Var.W;
            i23 = i22 & 896;
            lu4VarC113.getClass();
            yp2Var.getClass();
            oy4VarN = a5a.n(x83Var, ra3Var);
            oy4VarN2 = a5a.n(x83Var19, ra3Var);
            z83Var4 = z83Var3;
            oy4VarN3 = a5a.n(z83Var4, ra3Var);
            x83 x83Var216 = x83Var20;
            oy4VarN4 = a5a.n(x83Var216, ra3Var);
            bool = Boolean.TRUE;
            Object[] objArr15 = {yp2Var, bool, new ch2(56.0f), new ch2(700.0f), bool, bool, new ch2(4.0f), new ch2(12.0f), new ch2(36.0f)};
            zG = ra3Var.g(true) | ra3Var.c(56.0f) | ra3Var.c(700.0f) | ra3Var.c(4.0f) | ra3Var.c(12.0f) | ra3Var.c(36.0f) | ra3Var.f(oy4VarN) | ra3Var.f(oy4VarN2) | ra3Var.f(yp2Var) | ra3Var.g(true) | ra3Var.g(true) | ra3Var.f(oy4VarN4) | ra3Var.f(oy4VarN3);
            objO = ra3Var.O();
            if (zG) {
                objO = new sp2(yp2Var, oy4VarN, oy4VarN2, oy4VarN4, oy4VarN3, 0);
                ra3Var.k0(objO);
            } else {
                objO = new sp2(yp2Var, oy4VarN, oy4VarN2, oy4VarN4, oy4VarN3, 0);
                ra3Var.k0(objO);
            }
            lu4 lu4VarB110 = h67.b(lu4VarC113, objArr15, (PointerInputEventHandler) objO);
            if (z11) {
                ra3Var.a0(-1981095598);
                lu4 lu4VarB111 = wr9.b((yp2) ic1Var.W, x83Var, z10, ra3Var, i23 | 6 | ((i22 >> 3) & 57344), 131060);
                x83Var23 = x83Var;
                ra3Var2 = ra3Var;
                String str14 = ba0.a;
                lu4VarB111.getClass();
                da0Var.getClass();
                oy4VarN5 = a5a.n(x83Var23, ra3Var2);
                Object[] objArr16 = {da0Var, bool, Boolean.FALSE, f, bool};
                zG2 = ra3Var2.g(true) | ra3Var2.f(oy4VarN5) | ra3Var2.g(true) | ra3Var2.f(da0Var) | ra3Var2.c(1.0f) | ra3Var2.g(false);
                objO5 = ra3Var2.O();
                if (zG2) {
                    objO5 = new aa0(0, da0Var, oy4VarN5);
                    ra3Var2.k0(objO5);
                } else {
                    objO5 = new aa0(0, da0Var, oy4VarN5);
                    ra3Var2.k0(objO5);
                }
                lu4 lu4VarB112 = h67.b(lu4VarB111, objArr16, (PointerInputEventHandler) objO5);
                lu4VarB112.getClass();
                oy4VarN6 = a5a.n(x83Var23, ra3Var2);
                zF4 = ra3Var2.f(da0Var) | ra3Var2.f(oy4VarN6) | ra3Var2.c(1.5f) | ra3Var2.c(4.0f) | ra3Var2.c(0.006f) | ra3Var2.c(0.5f) | ra3Var2.c(36.0f) | ra3Var2.c(2.5f) | ra3Var2.c(56.0f) | ra3Var2.c(2.5f);
                objO6 = ra3Var2.O();
                if (zF4) {
                    objO6 = new n(18, da0Var, oy4VarN6);
                    ra3Var2.k0(objO6);
                } else {
                    objO6 = new n(18, da0Var, oy4VarN6);
                    ra3Var2.k0(objO6);
                }
                lu4VarB2 = j89.b(lu4VarB112, (z83) objO6);
                ra3Var2.p(false);
            } else {
                x83Var23 = x83Var;
                ra3Var2 = ra3Var;
                ra3Var2.a0(-1981093546);
                lu4VarB2 = wr9.b((yp2) ic1Var.W, x83Var23, z10, ra3Var2, i23 | 14155782 | ((i22 >> 3) & 57344), 130964);
                ra3Var2.p(false);
            }
            lu4 lu4VarC114 = lu4VarB110.c(lu4VarB2);
            long jFloatToRawIntBits4 = (((long) Float.floatToRawIntBits(0.5f)) << 32) | (((long) Float.floatToRawIntBits(0.5f)) & 4294967295L);
            lu4VarC114.getClass();
            x83Var9.getClass();
            x83 x83Var217 = x83Var9;
            lu4 lu4VarB113 = j89.b(lu4VarC114, new jq0(x83Var217, x83Var23, jFloatToRawIntBits4));
            if (z16) {
                hp0Var2 = hp0Var;
                iu4Var2 = iu4Var;
                z83Var4 = z83Var4;
                x83Var24 = x83Var22;
                z12 = false;
                ra3Var2.a0(-1716137926);
                ra3Var2.p(false);
                lu4VarB3 = iu4Var2;
            } else {
                hp0Var2 = hp0Var;
                iu4Var2 = iu4Var;
                z83Var4 = z83Var4;
                x83Var24 = x83Var22;
                z12 = false;
                ra3Var2.a0(-1716137926);
                ra3Var2.p(false);
                lu4VarB3 = iu4Var2;
            }
            lu4 lu4VarC115 = lu4VarB113.c(lu4VarB3);
            b30 b30Var4 = ro3.V;
            sn4 sn4VarD7 = o70.d(b30Var4, z12);
            int iHashCode7 = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL7 = ra3Var2.l();
            lu4 lu4VarD8 = x29.d(ra3Var2, lu4VarC115);
            qk1.h.getClass();
            ra3Var2.e0();
            z13 = ra3Var2.S;
            e04Var = u64.M0;
            if (z13) {
                ra3Var2.k(e04Var);
            } else {
                ra3Var2.n0();
            }
            xj1 xj1Var13 = m7a.a0;
            t58.e(xj1Var13, ra3Var2, sn4VarD7);
            xj1 xj1Var14 = m7a.Z;
            t58.e(xj1Var14, ra3Var2, qk5VarL7);
            Integer numValueOf4 = Integer.valueOf(iHashCode7);
            xj1 xj1Var15 = m7a.b0;
            t58.e(xj1Var15, ra3Var2, numValueOf4);
            t58.d(ra3Var2);
            xj1 xj1Var16 = m7a.Y;
            t58.e(xj1Var16, ra3Var2, lu4VarD8);
            if (hp0Var2.k) {
                ra3Var2.a0(-478345665);
                o70.a(pt0.c(nt6.c, x83Var23, hp0Var2.e), ra3Var2, 0);
                ra3Var2.p(false);
            } else {
                ra3Var2.a0(-478169802);
                ra3Var2.p(false);
            }
            xz2Var = nt6.c;
            lu4 lu4VarB114 = pt0.b(xz2Var, x83Var23, hp0Var2.a);
            if (hp0Var2.l) {
                x83Var25 = x83Var21;
                ns0Var = iu4Var2;
            } else {
                x83Var25 = x83Var21;
                ns0Var = iu4Var2;
            }
            o70.a(lu4VarB114.c(ns0Var), ra3Var2, 0);
            lu4 lu4VarV10 = v(xz2Var, x83Var24);
            if (hp0Var2.n) {
                lu4VarB4 = sf3.b(x83Var23);
            } else {
                lu4VarB4 = iu4Var2;
            }
            lu4 lu4VarC116 = lu4VarV10.c(lu4VarB4);
            if (z16) {
                lu4VarT = iu4Var2;
            } else {
                lu4VarT = iu4Var2;
            }
            o70.a(lu4VarC116.c(lu4VarT), ra3Var2, 0);
            x83Var23.getClass();
            lu4 lu4VarC117 = xz2Var.c(new ip0(x83Var23));
            sn4 sn4VarD8 = o70.d(b30Var4, false);
            int iHashCode8 = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL8 = ra3Var2.l();
            lu4 lu4VarD9 = x29.d(ra3Var2, lu4VarC117);
            ra3Var2.e0();
            if (ra3Var2.S) {
                ra3Var2.k(e04Var);
            } else {
                ra3Var2.n0();
            }
            t58.e(xj1Var13, ra3Var2, sn4VarD8);
            t58.e(xj1Var14, ra3Var2, qk5VarL8);
            hi0.r(iHashCode8, ra3Var2, xj1Var15, ra3Var2);
            t58.e(xj1Var16, ra3Var2, lu4VarD9);
            ij1Var2 = ij1Var;
            ij1Var2.h(t70.a, ra3Var2, 54);
            ra3Var2.p(true);
            if (hp0Var2.h) {
                ra3Var2.a0(-477251892);
                x83Var26 = x83Var18;
                lu4 lu4VarV11 = v(xz2Var, x83Var26);
                long j5 = hp0Var2.b;
                float f5 = hp0Var2.g;
                lu4VarV11.getClass();
                x83Var.getClass();
                ut0 ut0Var4 = new ut0(x83Var, j5, f5, x83Var26);
                x83Var10 = x83Var;
                o70.a(lu4VarV11.c(ut0Var4), ra3Var2, 0);
                ra3Var2.p(false);
            } else {
                x83Var10 = x83Var;
                x83Var26 = x83Var18;
                ra3Var2.a0(-476996266);
                ra3Var2.p(false);
            }
            lu4 lu4VarV12 = v(xz2Var, x83Var24);
            if (z16) {
                lu4VarT2 = iu4Var2;
            } else {
                lu4VarT2 = iu4Var2;
            }
            lu4 lu4VarC118 = lu4VarV12.c(lu4VarT2);
            if (hp0Var2.i) {
                lu4VarA = jt0.a(hp0Var2.c, x83Var10);
            } else {
                lu4VarA = iu4Var2;
            }
            o70.a(lu4VarC118.c(lu4VarA), ra3Var2, 0);
            ra3Var2.p(true);
            z8 = true;
            x83Var11 = x83Var24;
            x83Var14 = x83Var25;
            x83Var15 = x83Var19;
            z9 = z5;
            z7 = z10;
            z83Var2 = z83Var4;
            x83Var16 = x83Var216;
            x83Var13 = x83Var217;
            x83Var12 = x83Var26;
        } else {
            ra3Var2 = ra3Var;
            x83Var10 = x83Var;
            ij1Var2 = ij1Var;
            ra3Var2.U();
            z7 = z3;
            z8 = z4;
            x83Var11 = x83Var4;
            x83Var12 = x83Var5;
            x83Var13 = x83Var9;
            x83Var14 = x83Var8;
            z9 = z5;
            x83Var15 = x83Var6;
            z83Var2 = z83Var;
            x83Var16 = x83Var7;
        }
        m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            final ij1 ij1Var6 = ij1Var2;
            final x83 x83Var218 = x83Var10;
            m16VarT.d = new n93() { // from class: gq0
                @Override // defpackage.n93
                public final Object k(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iJ = hv9.j(i | 1);
                    int iJ2 = hv9.j(i2);
                    f58.j(x83Var218, x83Var14, hp0Var, ic1Var, z, lu4Var, z9, z7, z8, x83Var13, x83Var11, x83Var12, x83Var15, z83Var2, x83Var16, ij1Var6, (ra3) obj, iJ, iJ2, i3);
                    return mm7.a;
                }
            };
        }
    }

    public static final void k(int i, fr0 fr0Var, ht0 ht0Var, ra3 ra3Var, hs4 hs4Var) {
        int i2;
        fr0Var.getClass();
        ht0Var.getClass();
        ra3Var.c0(1382503862);
        if ((i & 6) == 0) {
            i2 = (ra3Var.f(hs4Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? ra3Var.f(fr0Var) : ra3Var.h(fr0Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= ra3Var.f(ht0Var) ? 256 : 128;
        }
        if (ra3Var.R(i2 & 1, (i2 & 147) != 146)) {
            int iOrdinal = fr0Var.a.c.ordinal();
            if (iOrdinal == 2) {
                ra3Var.a0(1441322390);
                int i3 = i2 >> 3;
                me9.c(fr0Var, ht0Var, ra3Var, (i3 & 112) | fr0.h | (i3 & 14));
                ra3Var.p(false);
            } else if (iOrdinal == 3 || iOrdinal == 4) {
                ra3Var.a0(1441325506);
                int i4 = i2 >> 3;
                hz9.b(fr0Var, ht0Var, ra3Var, (i4 & 112) | fr0.h | (i4 & 14));
                ra3Var.p(false);
            } else if (iOrdinal == 5) {
                ra3Var.a0(1441328184);
                int i5 = i2 >> 3;
                os9.b(fr0Var, ht0Var, ra3Var, (i5 & 112) | fr0.h | (i5 & 14));
                ra3Var.p(false);
            } else if (iOrdinal == 14) {
                ra3Var.a0(1441339192);
                int i6 = i2 >> 3;
                x39.b(fr0Var, ht0Var, ra3Var, (i6 & 112) | fr0.h | (i6 & 14));
                ra3Var.p(false);
            } else if (iOrdinal != 15) {
                switch (iOrdinal) {
                    case 9:
                        ra3Var.a0(1441330207);
                        k58.c(((i2 << 3) & 896) | (i2 & 14) | ((i2 >> 3) & 112) | (fr0.h << 6), fr0Var, ht0Var, ra3Var, hs4Var);
                        ra3Var.p(false);
                        break;
                    case 10:
                        ra3Var.a0(1441332373);
                        int i7 = i2 >> 3;
                        xo8.c(fr0Var, ht0Var, ra3Var, (i7 & 112) | fr0.h | (i7 & 14));
                        ra3Var.p(false);
                        break;
                    case 11:
                        ra3Var.a0(1441334203);
                        w8a.d((i2 & 896) | (i2 & 14) | (fr0.h << 3) | (i2 & 112), fr0Var, ht0Var, ra3Var, hs4Var);
                        ra3Var.p(false);
                        break;
                    default:
                        ra3Var.a0(1441345530);
                        ra3Var.p(false);
                        break;
                }
            } else {
                ra3Var.a0(1441343897);
                int i8 = i2 >> 3;
                iv7.g(fr0Var, ht0Var, ra3Var, (i8 & 112) | fr0.h | (i8 & 14));
                ra3Var.p(false);
            }
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new fd0(hs4Var, fr0Var, ht0Var, i, 1);
        }
    }

    public static final void l(u20 u20Var, k21 k21Var, long j, long j2, lu4 lu4Var, ra3 ra3Var, int i) {
        k21 k21Var2;
        float f;
        lu4 lu4VarN;
        u20Var.getClass();
        boolean z = k21Var.P0;
        ra3Var.c0(128823967);
        long j3 = j2;
        int i2 = i | (ra3Var.f(u20Var) ? 4 : 2) | (ra3Var.h(k21Var) ? 32 : 16) | (ra3Var.e(j) ? 256 : 128) | (ra3Var.e(j3) ? 2048 : 1024) | (ra3Var.f(lu4Var) ? 16384 : 8192);
        if (ra3Var.R(i2 & 1, (i2 & 9363) != 9362)) {
            int i3 = i2 & 14;
            boolean zG = (i3 == 4) | ra3Var.g(z);
            Object objO = ra3Var.O();
            if (zG || objO == wk1.a) {
                pd4 pd4VarG = qz8.g();
                float f2 = u20Var.c;
                if (f2 > 0.0f) {
                    pd4VarG.add(new x91(0, u(f2), "V"));
                }
                float f3 = u20Var.d;
                if (f3 != -0.1f) {
                    if (z) {
                        i07 i07Var = xq7.a;
                        pd4VarG.add(new x91(1, String.valueOf(ln4.i(((f3 * 9.0f) / 5.0f) + 32.0f)), "°F"));
                    } else {
                        pd4VarG.add(new x91(1, String.valueOf(ln4.i(f3)), "°C"));
                    }
                }
                int i4 = u20Var.e;
                if (i4 != Integer.MIN_VALUE && i4 != 0) {
                    String str = i4 < 0 ? "−" : "";
                    double dAbs = ((double) Math.abs(i4)) / 1000000.0d;
                    pd4VarG.add(new x91(2, str.concat(dAbs < 0.995d ? String.format(Locale.ROOT, "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(dAbs)}, 1)) : u(dAbs)), "A"));
                }
                double d = u20Var.f;
                if (d > 0.05d) {
                    pd4VarG.add(new x91(3, u(d), "W"));
                }
                objO = qz8.f(pd4VarG);
                ra3Var.k0(objO);
            }
            List list = (List) objO;
            int size = list.size();
            lu4 lu4VarC = nt6.c(lu4Var, 1.0f);
            int i5 = st6.a;
            lu4 lu4VarE = nt6.e(lu4VarC, 48.0f);
            f96 f96VarA = e96.a(new ls(4.0f, true, new ev2(2)), ro3.e0, ra3Var, 6);
            int iHashCode = Long.hashCode(ra3Var.T);
            qk5 qk5VarL = ra3Var.l();
            lu4 lu4VarD = x29.d(ra3Var, lu4VarE);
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
            boolean zIsEmpty = list.isEmpty();
            iu4 iu4Var = iu4.b;
            if (zIsEmpty) {
                f = 1.0f;
                lu4VarN = g96.b(iu4Var, 1.0f);
            } else {
                f = 1.0f;
                lu4VarN = list.size() >= 3 ? nt6.n(iu4Var, 116.0f) : g96.b(iu4Var, 1.4f);
            }
            float f4 = f;
            lu4 lu4Var2 = lu4VarN;
            int i6 = k21Var.j0;
            float f5 = size == 0 ? 24.0f : 8.0f;
            k21Var2 = k21Var;
            a(u20Var, j, i6, t86.c(24.0f, f5, f5, 24.0f), lu4Var2, ra3Var, i3 | ((i2 >> 3) & 112));
            ra3Var.a0(309317222);
            int i7 = 0;
            for (Object obj : list) {
                int i8 = i7 + 1;
                if (i7 < 0) {
                    qz8.q();
                    throw null;
                }
                x91 x91Var = (x91) obj;
                ra3Var.Y(-426287304, Integer.valueOf(x91Var.a));
                int i9 = k21Var2.j0;
                float f6 = i8 == 0 ? 24.0f : 8.0f;
                float f7 = i8 == size ? 24.0f : 8.0f;
                o(x91Var, j3, i9, t86.c(f6, f7, f7, f6), g96.b(iu4Var, f4), ra3Var, (i2 >> 6) & 112);
                ra3Var.p(false);
                i7 = i8;
                j3 = j2;
            }
            ra3Var.p(false);
            ra3Var.p(true);
        } else {
            k21Var2 = k21Var;
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new w61(u20Var, k21Var2, j, j2, lu4Var, i);
        }
    }

    public static final void m(final kj1 kj1Var, ra3 ra3Var, final int i) {
        m16 m16VarT;
        n93 n93Var;
        kj1Var.getClass();
        ra3Var.c0(-771238217);
        final int i2 = 0;
        final int i3 = 1;
        if (ra3Var.R(i & 1, (i & 3) != 2)) {
            tn4 tn4Var = (tn4) kj1Var.a.getValue();
            if (tn4Var == null) {
                m16VarT = ra3Var.t();
                if (m16VarT == null) {
                    return;
                } else {
                    n93Var = new n93(kj1Var, i, i2) { // from class: dq0
                        public final /* synthetic */ int U;
                        public final /* synthetic */ kj1 V;

                        {
                            this.U = i2;
                        }

                        @Override // defpackage.n93
                        public final Object k(Object obj, Object obj2) {
                            int i4 = this.U;
                            mm7 mm7Var = mm7.a;
                            kj1 kj1Var2 = this.V;
                            ra3 ra3Var2 = (ra3) obj;
                            ((Integer) obj2).getClass();
                            switch (i4) {
                                case 0:
                                    f58.m(kj1Var2, ra3Var2, hv9.j(7));
                                    break;
                                default:
                                    f58.m(kj1Var2, ra3Var2, hv9.j(7));
                                    break;
                            }
                            return mm7Var;
                        }
                    };
                }
            } else {
                boolean zH = ra3Var.h(tn4Var);
                Object objO = ra3Var.O();
                if (zH || objO == wk1.a) {
                    objO = new eq0(tn4Var, i2);
                    ra3Var.k0(objO);
                }
                at9.a(null, (n93) objO, ra3Var, 0, 1);
            }
            m16VarT.d = n93Var;
        }
        ra3Var.U();
        m16VarT = ra3Var.t();
        if (m16VarT != null) {
            n93Var = new n93(kj1Var, i, i3) { // from class: dq0
                public final /* synthetic */ int U;
                public final /* synthetic */ kj1 V;

                {
                    this.U = i3;
                }

                @Override // defpackage.n93
                public final Object k(Object obj, Object obj2) {
                    int i4 = this.U;
                    mm7 mm7Var = mm7.a;
                    kj1 kj1Var2 = this.V;
                    ra3 ra3Var2 = (ra3) obj;
                    ((Integer) obj2).getClass();
                    switch (i4) {
                        case 0:
                            f58.m(kj1Var2, ra3Var2, hv9.j(7));
                            break;
                        default:
                            f58.m(kj1Var2, ra3Var2, hv9.j(7));
                            break;
                    }
                    return mm7Var;
                }
            };
            m16VarT.d = n93Var;
        }
    }

    public static final void n(AppWidgetHostView appWidgetHostView, lu4 lu4Var, AppWidgetManager appWidgetManager, ra3 ra3Var, int i) {
        ra3Var.c0(-724783830);
        int i2 = i | (ra3Var.h(appWidgetHostView) ? 4 : 2) | (ra3Var.f(lu4Var) ? 32 : 16) | (ra3Var.h(appWidgetManager) ? 256 : 128);
        if (ra3Var.R(i2 & 1, (i2 & 147) != 146)) {
            Context context = (Context) ra3Var.j(id.b);
            int i3 = st6.a;
            lu4 lu4VarE = ln8.e(lu4Var, t86.b(16.0f));
            boolean zH = ra3Var.h(context) | ra3Var.h(appWidgetManager) | ra3Var.h(appWidgetHostView);
            Object objO = ra3Var.O();
            int i4 = 6;
            lo8 lo8Var = wk1.a;
            if (zH || objO == lo8Var) {
                objO = new ni(i4, context, appWidgetManager, appWidgetHostView);
                ra3Var.k0(objO);
            }
            lu4 lu4VarC = ld9.c(lu4VarE, (z83) objO);
            boolean zH2 = ra3Var.h(appWidgetHostView);
            Object objO2 = ra3Var.O();
            if (zH2 || objO2 == lo8Var) {
                objO2 = new x(21, appWidgetHostView);
                ra3Var.k0(objO2);
            }
            z83 z83Var = (z83) objO2;
            Object objO3 = ra3Var.O();
            if (objO3 == lo8Var) {
                objO3 = new c60(i4);
                ra3Var.k0(objO3);
            }
            ok4.b(z83Var, lu4VarC, (z83) objO3, ra3Var, 384, 0);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new e8(i, 8, appWidgetHostView, lu4Var, appWidgetManager);
        }
    }

    public static final void o(x91 x91Var, long j, int i, s86 s86Var, lu4 lu4Var, ra3 ra3Var, int i2) {
        int i3;
        ra3 ra3Var2 = ra3Var;
        ra3Var2.c0(-1102559813);
        if ((i2 & 6) == 0) {
            i3 = (ra3Var2.f(x91Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= ra3Var2.e(j) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= ra3Var2.d(i) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= ra3Var2.f(s86Var) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= ra3Var2.f(lu4Var) ? 16384 : 8192;
        }
        if (ra3Var2.R(i3 & 1, (i3 & 9363) != 9362)) {
            lu4 lu4VarK = ze9.k(r48.d(ln8.e(nt6.b(lu4Var, 1.0f), s86Var), ef1.b(0.14f, j), ej9.a), 4.0f, 0.0f, 2);
            sn4 sn4VarD = o70.d(ro3.Z, false);
            int iHashCode = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL = ra3Var2.l();
            lu4 lu4VarD = x29.d(ra3Var2, lu4VarK);
            qk1.h.getClass();
            ra3Var2.e0();
            boolean z = ra3Var2.S;
            e04 e04Var = u64.M0;
            if (z) {
                ra3Var2.k(e04Var);
            } else {
                ra3Var2.n0();
            }
            xj1 xj1Var = m7a.a0;
            t58.e(xj1Var, ra3Var2, sn4VarD);
            xj1 xj1Var2 = m7a.Z;
            t58.e(xj1Var2, ra3Var2, qk5VarL);
            Integer numValueOf = Integer.valueOf(iHashCode);
            xj1 xj1Var3 = m7a.b0;
            t58.e(xj1Var3, ra3Var2, numValueOf);
            t58.d(ra3Var2);
            xj1 xj1Var4 = m7a.Y;
            t58.e(xj1Var4, ra3Var2, lu4VarD);
            hh1 hh1VarA = gh1.a(i18.c, ro3.i0, ra3Var2, 48);
            int iHashCode2 = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL2 = ra3Var2.l();
            lu4 lu4VarD2 = x29.d(ra3Var2, iu4.b);
            ra3Var2.e0();
            if (ra3Var2.S) {
                ra3Var2.k(e04Var);
            } else {
                ra3Var2.n0();
            }
            t58.e(xj1Var, ra3Var2, hh1VarA);
            t58.e(xj1Var2, ra3Var2, qk5VarL2);
            hi0.r(iHashCode2, ra3Var2, xj1Var3, ra3Var2);
            t58.e(xj1Var4, ra3Var2, lu4VarD2);
            i07 i07Var = jn4.a;
            hd7 hd7VarN = ze9.n(((hn4) ra3Var2.j(i07Var)).b.h, i);
            px6 px6Var = hd7VarN.a;
            String str = x91Var.b;
            n63 n63Var = n63.d0;
            long j2 = px6Var.b;
            jaa.a(j2);
            nc7.b(str, null, j, new vv(jaa.g(kd7.c(j2) * 0.7f, 1095216660480L & j2), px6Var.b, jaa.e(0.5d)), 0L, n63Var, null, 0L, null, 0L, 0, false, 1, 0, hd7VarN, ra3Var, ((i3 << 3) & 896) | 1572864, 27648, 106418);
            nc7.b(x91Var.c, null, ef1.b(0.7f, j), null, 0L, null, null, 0L, null, 0L, 0, false, 1, 0, ze9.n(((hn4) ra3Var.j(i07Var)).b.o, i), ra3Var, 0, 24576, 114682);
            ra3Var2 = ra3Var;
            ra3Var2.p(true);
            ra3Var2.p(true);
        } else {
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new u91(x91Var, j, i, s86Var, lu4Var, i2, 1);
        }
    }

    public static final void p(ug5 ug5Var, ly4 ly4Var, z83 z83Var, ra3 ra3Var, int i) {
        ug5 ug5Var2;
        ly4 ly4Var2;
        z83 z83Var2;
        ug5Var.getClass();
        ly4Var.getClass();
        ra3Var.c0(501526526);
        int i2 = (ra3Var.f(ug5Var) ? 4 : 2) | i | (ra3Var.f(ly4Var) ? 32 : 16) | (ra3Var.h(z83Var) ? 256 : 128);
        if (ra3Var.R(i2 & 1, (i2 & 147) != 146)) {
            boolean z = ((i2 & 14) == 4) | ((i2 & 112) == 32) | ((i2 & 896) == 256);
            Object objO = ra3Var.O();
            if (z || objO == wk1.a) {
                ug5Var2 = ug5Var;
                ly4Var2 = ly4Var;
                z83Var2 = z83Var;
                q5 q5Var = new q5(ug5Var2, ly4Var2, z83Var2, (rp1) null, 2);
                ra3Var.k0(q5Var);
                objO = q5Var;
            } else {
                ug5Var2 = ug5Var;
                ly4Var2 = ly4Var;
                z83Var2 = z83Var;
            }
            f79.c((n93) objO, ra3Var, ug5Var2);
        } else {
            ug5Var2 = ug5Var;
            ly4Var2 = ly4Var;
            z83Var2 = z83Var;
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new e8(i, 7, ug5Var2, ly4Var2, z83Var2);
        }
    }

    public static final void q(k21 k21Var, ra3 ra3Var, int i) {
        qx0 qx0Var;
        oy4 oy4Var;
        ra3 ra3Var2;
        cp5 cp5Var;
        k21 k21Var2 = k21Var;
        k21Var2.getClass();
        ra3Var.c0(1798752398);
        int i2 = i | (ra3Var.h(k21Var2) ? 4 : 2);
        int i3 = 0;
        if (ra3Var.R(i2 & 1, (i2 & 3) != 2)) {
            qx0 qx0Var2 = (qx0) ra3Var.j(xq7.b);
            ed0 ed0Var = (ed0) ra3Var.j(xq7.c);
            pg1 pg1Var = (pg1) ra3Var.j(xq7.a);
            boolean zD = j89.d(ra3Var);
            float f = ed0Var.s;
            boolean zE = ra3Var.e(k21Var2.u) | ra3Var.f(pg1Var);
            Object objO = ra3Var.O();
            lo8 lo8Var = wk1.a;
            if (zE || objO == lo8Var) {
                objO = pg1Var.d(Long.valueOf(k21Var2.u));
                ra3Var.k0(objO);
            }
            hf1 hf1Var = (hf1) objO;
            boolean zF = ra3Var.f(hf1Var) | ra3Var.g(zD);
            Object objO2 = ra3Var.O();
            if (zF || objO2 == lo8Var) {
                objO2 = a5a.k(new zn5(hf1Var.c(zD), hf1Var.d(zD), hf1Var.b(zD)));
                ra3Var.k0(objO2);
            }
            oy4 oy4Var2 = (oy4) objO2;
            oy4 oy4VarC = a5a.c(qx0Var2.q0, ra3Var);
            Object objO3 = ra3Var.O();
            if (objO3 == lo8Var) {
                objO3 = a5a.k(null);
                ra3Var.k0(objO3);
            }
            oy4 oy4Var3 = (oy4) objO3;
            Object objO4 = ra3Var.O();
            if (objO4 == lo8Var) {
                objO4 = a5a.k(null);
                ra3Var.k0(objO4);
            }
            oy4 oy4Var4 = (oy4) objO4;
            Object objO5 = ra3Var.O();
            if (objO5 == lo8Var) {
                objO5 = a5a.k(new zn5(((zn5) oy4Var2.getValue()).a, ((zn5) oy4Var2.getValue()).b, ((zn5) oy4Var2.getValue()).c));
                ra3Var.k0(objO5);
            }
            oy4 oy4Var5 = (oy4) objO5;
            Object objO6 = ra3Var.O();
            if (objO6 == lo8Var) {
                objO6 = a5a.k(0);
                ra3Var.k0(objO6);
            }
            oy4 oy4Var6 = (oy4) objO6;
            qz6 qz6VarB = at6.b(((zn5) oy4Var5.getValue()).a, u2a.f(((Number) oy4Var6.getValue()).intValue(), 0, null, 6), null, ra3Var, 0, 12);
            qz6 qz6VarB2 = at6.b(((zn5) oy4Var5.getValue()).b, u2a.f(((Number) oy4Var6.getValue()).intValue(), 0, null, 6), null, ra3Var, 0, 12);
            boolean zH = ra3Var.h(qx0Var2) | ((i2 & 14) == 4 || ra3Var.h(k21Var2)) | ra3Var.f(oy4Var2);
            Object objO7 = ra3Var.O();
            if (zH || objO7 == lo8Var) {
                qx0Var = qx0Var2;
                oy4Var = oy4Var3;
                ra3Var2 = ra3Var;
                dr0 dr0Var = new dr0(qx0Var, k21Var, oy4Var, oy4Var2, oy4Var5, oy4Var4, oy4Var6, null, 0);
                ra3Var2.k0(dr0Var);
                objO7 = dr0Var;
            } else {
                qx0Var = qx0Var2;
                ra3Var2 = ra3Var;
                oy4Var = oy4Var3;
            }
            f79.c((n93) objO7, ra3Var2, qx0Var);
            xz2 xz2Var = nt6.c;
            cp5 cp5Var2 = (cp5) oy4VarC.getValue();
            if (cp5Var2 == null) {
                ra3Var2.a0(2024269448);
                Object objO8 = ra3Var2.O();
                if (objO8 == lo8Var) {
                    objO8 = new ib4(5);
                    ra3Var2.k0(objO8);
                }
                cp5 cp5Var3 = new cp5(0L, 0L, (z83) objO8);
                ra3Var2.p(false);
                cp5Var = cp5Var3;
            } else {
                ra3Var2.a0(2024268704);
                ra3Var2.p(false);
                cp5Var = cp5Var2;
            }
            yp5 yp5Var = (yp5) oy4Var.getValue();
            boolean z = yp5Var != null ? yp5Var.d : false;
            long j = ((ef1) qz6VarB.getValue()).a;
            long j2 = ((ef1) qz6VarB2.getValue()).a;
            g77 g77Var = k21.h1;
            k21Var2 = k21Var;
            be9.c(xz2Var, k21Var2, cp5Var, z, f, j, j2, ra3Var2, ((i2 << 3) & 112) | 582);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new iq0(k21Var2, i, i3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0083  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object r(ed0 ed0Var, kj1 kj1Var, dc2 dc2Var, fi5 fi5Var, fi5 fi5Var2, qz6 qz6Var, qz6 qz6Var2, g21 g21Var, sp1 sp1Var) {
        zq0 zq0Var;
        if (sp1Var instanceof zq0) {
            zq0Var = (zq0) sp1Var;
            int i = zq0Var.b0;
            if ((i & Integer.MIN_VALUE) != 0) {
                zq0Var.b0 = i - Integer.MIN_VALUE;
            } else {
                zq0Var = new zq0(sp1Var);
            }
        } else {
            zq0Var = new zq0(sp1Var);
        }
        Object obj = zq0Var.a0;
        int i2 = zq0Var.b0;
        mm7 mm7Var = mm7.a;
        if (i2 == 0) {
            fy9.e(obj);
            g58.a = true;
            if (g21Var instanceof w11) {
                y31 y31VarG = aba.g(g21Var);
                if (y31VarG != null) {
                    float f = wt6.b(y31VarG.a) ? 0.82f : 1.0f;
                    Context context = ed0Var.a;
                    float fK = xq7.k(context, 32);
                    float fJ = xq7.j(38.0f, context);
                    vd6 vd6Var = ed0Var.c;
                    float fMax = vd6Var.i;
                    float f2 = ed0Var.b.g - vd6Var.g;
                    int iOrdinal = ed0Var.K.ordinal();
                    if (iOrdinal == 0) {
                        fMax = Math.max(fMax, Math.max(f2, fJ));
                    } else if (iOrdinal == 1) {
                        fMax = fK;
                    } else {
                        if (iOrdinal != 2) {
                            ev2.m();
                            return null;
                        }
                        if (fMax < fK) {
                            fMax = fK;
                        }
                    }
                    ed0Var.n = fMax;
                    float f3 = ed0Var.t;
                    float f4 = 2.5f * f3;
                    float fB = xu9.b(f3 * 0.4f, xq7.k(context, 12), fK);
                    ed0Var.o = fB;
                    ed0Var.U = fB;
                    ed0Var.z(ed0Var.n, fB);
                    ch5 ch5VarH = ed0Var.h();
                    float fFloatValue = ((Number) ch5VarH.U).floatValue();
                    float fFloatValue2 = ((Number) ch5VarH.V).floatValue();
                    float f5 = ed0Var.n;
                    if (f5 <= fK) {
                        fK = f5;
                    }
                    float f6 = ((ed0Var.e - fFloatValue) - fFloatValue2) - (fK * 2.0f);
                    xq7.k(context, 16);
                    float f7 = f6 * f;
                    float f8 = f4 * 2.0f;
                    if (f7 < f8) {
                        f7 = f8;
                    }
                    ed0Var.k = ed0Var.x((2.0f * fB) + f4, ed0Var.n + f7 + 0.0f + fB, 12.0f);
                } else {
                    ed0Var.b(d(qz6Var, dc2Var, qz6Var2, g21Var));
                }
            } else if ((g21Var instanceof a21) || (g21Var instanceof z11) || (g21Var instanceof b21) || (g21Var instanceof x11) || (g21Var instanceof v11) || (g21Var instanceof d21)) {
                ij1 ij1Var = new ij1(1108423678, true, new a0(8, g21Var));
                zq0Var.X = ed0Var;
                zq0Var.Y = fi5Var;
                zq0Var.Z = fi5Var2;
                zq0Var.b0 = 1;
                Object objC = ed0Var.c(kj1Var, ij1Var, zq0Var);
                hr1 hr1Var = hr1.U;
                if (objC == hr1Var) {
                    return hr1Var;
                }
            } else {
                if (!(g21Var instanceof e21)) {
                    if (oz3.d(g21Var, y11.a)) {
                        return mm7Var;
                    }
                    ev2.m();
                    return null;
                }
                float f9 = g21Var instanceof c21 ? st6.F : st6.G;
                e21 e21Var = (e21) g21Var;
                ed0Var.d(dc2Var.W(st6.F * e21Var.a()), dc2Var.W(f9 * e21Var.b()));
            }
        } else {
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fi5Var2 = zq0Var.Z;
            fi5Var = zq0Var.Y;
            ed0Var = zq0Var.X;
            fy9.e(obj);
        }
        ed0Var.e();
        fi5Var.k(ed0Var.k.i);
        fi5Var2.k(ed0Var.k.j);
        return mm7Var;
    }

    public static int s(lb0 lb0Var, boolean z) {
        int i = lb0Var.b;
        int i2 = lb0Var.c;
        int i3 = z ? i2 : i;
        if (!z) {
            i = i2;
        }
        byte[][] bArr = lb0Var.a;
        int i4 = 0;
        for (int i5 = 0; i5 < i3; i5++) {
            byte b = -1;
            int i6 = 0;
            for (int i7 = 0; i7 < i; i7++) {
                byte b2 = z ? bArr[i5][i7] : bArr[i7][i5];
                if (b2 == b) {
                    i6++;
                } else {
                    if (i6 >= 5) {
                        i4 += i6 - 2;
                    }
                    i6 = 1;
                    b = b2;
                }
            }
            if (i6 >= 5) {
                i4 = (i6 - 2) + i4;
            }
        }
        return i4;
    }

    public static final lu4 t(hp0 hp0Var, ic1 ic1Var, x83 x83Var) {
        fy6 fy6Var = (fy6) ic1Var.V;
        w76 w76Var = hp0Var.f;
        long j = hp0Var.d;
        int iOrdinal = w76Var.ordinal();
        iu4 iu4Var = iu4.b;
        if (iOrdinal == 0) {
            String str = ay6.a;
            fy6Var.getClass();
            x83Var.getClass();
            return d79.c(iu4Var, new vx6(fy6Var, x83Var, j, 2));
        }
        if (iOrdinal == 1) {
            return ay6.l(j, x83Var, fy6Var);
        }
        if (iOrdinal == 2) {
            String str2 = ay6.a;
            fy6Var.getClass();
            x83Var.getClass();
            return d79.c(iu4Var, new vx6(fy6Var, x83Var, j, 0));
        }
        if (iOrdinal != 3) {
            if (iOrdinal == 4) {
                return Build.VERSION.SDK_INT >= 33 ? iu4Var : ay6.l(j, x83Var, fy6Var);
            }
            ev2.m();
            return null;
        }
        String str3 = ay6.a;
        fy6Var.getClass();
        x83Var.getClass();
        return d79.c(iu4Var, new vx6(fy6Var, x83Var, j, 3));
    }

    public static final String u(double d) {
        return d < 9.95d ? String.format(Locale.ROOT, "%.1f", Arrays.copyOf(new Object[]{Double.valueOf(d)}, 1)) : String.format(Locale.ROOT, "%.0f", Arrays.copyOf(new Object[]{Double.valueOf(d)}, 1));
    }

    public static final lu4 v(lu4 lu4Var, x83 x83Var) {
        lu4Var.getClass();
        x83Var.getClass();
        return j89.b(lu4Var, new cq0(0, x83Var));
    }

    public static final lu4 w(lu4 lu4Var, x83 x83Var, x83 x83Var2) {
        lu4Var.getClass();
        x83Var.getClass();
        x83Var2.getClass();
        return ia9.d(lu4Var, new d71(10, x83Var, x83Var2));
    }

    public static final lu4 x(lu4 lu4Var, ed0 ed0Var, float f, x83 x83Var, x83 x83Var2) {
        return j89.b(lu4Var, new vp0(x83Var, x83Var2, ed0Var, f, new y00()));
    }

    public static final ic1 y(ra3 ra3Var) {
        String str = ay6.a;
        Object objO = ra3Var.O();
        Object obj = wk1.a;
        if (objO == obj) {
            objO = f79.j(ra3Var);
            ra3Var.k0(objO);
        }
        gr1 gr1Var = (gr1) objO;
        boolean zF = ra3Var.f(gr1Var);
        Object objO2 = ra3Var.O();
        if (zF || objO2 == obj) {
            objO2 = new fy6(gr1Var);
            ra3Var.k0(objO2);
        }
        fy6 fy6Var = (fy6) objO2;
        Object objO3 = ra3Var.O();
        if (objO3 == obj) {
            objO3 = new yp2();
            ra3Var.k0(objO3);
        }
        yp2 yp2Var = (yp2) objO3;
        String str2 = ba0.a;
        Object objO4 = ra3Var.O();
        if (objO4 == obj) {
            objO4 = f79.j(ra3Var);
            ra3Var.k0(objO4);
        }
        gr1 gr1Var2 = (gr1) objO4;
        boolean zF2 = ra3Var.f(gr1Var2);
        Object objO5 = ra3Var.O();
        if (zF2 || objO5 == obj) {
            objO5 = new da0(gr1Var2);
            ra3Var.k0(objO5);
        }
        return new ic1(fy6Var, yp2Var, (da0) objO5);
    }

    public static lu4 z(lu4 lu4Var, x83 x83Var, x83 x83Var2, x83 x83Var3, float f) {
        lu4Var.getClass();
        x83Var.getClass();
        x83Var2.getClass();
        x83Var3.getClass();
        return ia9.d(lu4Var, new tp0(x83Var2, x83Var, f, x83Var3, new y00()));
    }
}
