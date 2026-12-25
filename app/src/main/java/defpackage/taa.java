package defpackage;

import android.content.res.Resources;
import com.pryshedko.mtisland.R;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class taa {
    public static final void a(lu4 lu4Var, String str, long j, long j2, ra3 ra3Var, int i) {
        int i2;
        String str2;
        ra3 ra3Var2;
        ra3Var.c0(1040350884);
        if ((i & 6) == 0) {
            i2 = (ra3Var.f(lu4Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            str2 = str;
            i2 |= ra3Var.f(str2) ? 32 : 16;
        } else {
            str2 = str;
        }
        if ((i & 384) == 0) {
            i2 |= ra3Var.e(j) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= ra3Var.e(j2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= ra3Var.f(null) ? 16384 : 8192;
        }
        if (ra3Var.R(i2 & 1, (i2 & 9363) != 9362)) {
            s86 s86VarA = t86.a(100);
            lu4 lu4VarD = r48.d(ln8.e(nt6.e(lu4Var, 44.0f), s86VarA), j, s86VarA);
            iu4 iu4Var = iu4.b;
            lu4 lu4VarP = nt6.p(lu4VarD.c(iu4Var), 2);
            sn4 sn4VarD = o70.d(ro3.Z, false);
            int iHashCode = Long.hashCode(ra3Var.T);
            qk5 qk5VarL = ra3Var.l();
            lu4 lu4VarD2 = x29.d(ra3Var, lu4VarP);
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
            t58.e(m7a.Y, ra3Var, lu4VarD2);
            int i3 = i2 >> 3;
            int i4 = (i3 & 14) | 48 | (i3 & 896);
            nc7.b(str2, ze9.k(nt6.c(iu4Var, 1.0f), 12.0f, 0.0f, 2), j2, null, 0L, null, null, 0L, new z87(3), 0L, 2, false, 1, 0, ((hn4) ra3Var.j(jn4.a)).b.m, ra3Var, i4, 24960, 109560);
            ra3Var2 = ra3Var;
            ra3Var2.p(true);
        } else {
            ra3Var2 = ra3Var;
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new le7(lu4Var, str, j, j2, i);
        }
    }

    public static final void b(mo6 mo6Var, long j, long j2, ef1 ef1Var, ra3 ra3Var, int i) {
        int i2;
        ra3Var.c0(1167847731);
        if ((i & 6) == 0) {
            i2 = (ra3Var.f(mo6Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ra3Var.e(j) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= ra3Var.e(j2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= ra3Var.f(ef1Var) ? 2048 : 1024;
        }
        if (ra3Var.R(i2 & 1, (i2 & 1171) != 1170)) {
            iu4 iu4Var = iu4.b;
            lu4 lu4VarC = r48.d(ln8.e(nt6.i(iu4Var, 40.0f), mo6Var), j, mo6Var).c(ef1Var != null ? s27.d(iu4Var, 1.5f, ef1Var.a, mo6Var) : iu4Var);
            sn4 sn4VarD = o70.d(ro3.Z, false);
            int iHashCode = Long.hashCode(ra3Var.T);
            qk5 qk5VarL = ra3Var.l();
            lu4 lu4VarD = x29.d(ra3Var, lu4VarC);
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
            uq3.b(r89.b(R.drawable.ic_plus, ra3Var, 0), null, nt6.i(iu4Var, 20.0f), j2, ra3Var, 440 | ((i2 << 3) & 7168), 0);
            ra3Var.p(true);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new le7(mo6Var, j, j2, ef1Var, i);
        }
    }

    public static final void c(q05 q05Var, ne7 ne7Var, ra3 ra3Var, int i) {
        q05 q05Var2;
        q05Var.getClass();
        ra3Var.c0(-1827354656);
        int i2 = (ra3Var.h(q05Var) ? 4 : 2) | i | 16;
        if (ra3Var.R(i2 & 1, (i2 & 19) != 18)) {
            ra3Var.W();
            if ((i & 1) == 0 || ra3Var.A()) {
                ju7 ju7VarA = if4.a(ra3Var);
                if (ju7VarA == null) {
                    ev2.r("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    return;
                }
                ne7Var = (ne7) fz8.c(m26.a(ne7.class), ju7VarA, o3a.c(iz8.d(ju7VarA), ra3Var), iz8.c(ju7VarA), ra3Var);
            } else {
                ra3Var.U();
            }
            int i3 = i2 & (-113);
            ne7 ne7Var2 = ne7Var;
            ra3Var.q();
            oy4 oy4VarC = a5a.c(ne7Var2.i, ra3Var);
            boolean z = ((me7) oy4VarC.getValue()).b;
            boolean z2 = ((me7) oy4VarC.getValue()).a.e != null;
            boolean zH = ra3Var.h(q05Var) | ra3Var.h(ne7Var2);
            Object objO = ra3Var.O();
            if (zH || objO == wk1.a) {
                objO = new je7(q05Var, ne7Var2);
                ra3Var.k0(objO);
            }
            xq7.c((x83) objO, ra3Var, 0);
            xl4.b(ne7Var2.e, q05Var, ra3Var, (i3 << 3) & 112);
            q05Var2 = q05Var;
            y6a.a(i29.c(1422838166, new nu2(z, ne7Var2, oy4VarC, z2, q05Var2), ra3Var), ra3Var, 6);
            ne7Var = ne7Var2;
        } else {
            q05Var2 = q05Var;
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new ds6(i, q05Var2, ne7Var, 8);
        }
    }

    public static final void d(final boolean z, final boolean z2, final long j, final long j2, final long j3, ra3 ra3Var, final int i) {
        e04 e04Var;
        e04 e04Var2;
        ra3 ra3Var2 = ra3Var;
        ra3Var2.c0(-574743706);
        int i2 = i | (ra3Var2.g(z) ? 4 : 2) | (ra3Var2.g(z2) ? 32 : 16) | (ra3Var2.e(j) ? 256 : 128) | (ra3Var2.e(j2) ? 2048 : 1024) | (ra3Var2.e(j3) ? 16384 : 8192);
        if (ra3Var2.R(i2 & 1, (i2 & 9363) != 9362)) {
            ch5 ch5VarC = b49.c(z, z2, ra3Var2);
            String str = (String) ch5VarC.U;
            String str2 = (String) ch5VarC.V;
            z20 z20Var = ro3.h0;
            js jsVar = i18.c;
            hh1 hh1VarA = gh1.a(jsVar, z20Var, ra3Var2, 0);
            int iHashCode = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL = ra3Var2.l();
            iu4 iu4Var = iu4.b;
            lu4 lu4VarD = x29.d(ra3Var2, iu4Var);
            qk1.h.getClass();
            ra3Var2.e0();
            boolean z3 = ra3Var2.S;
            e04 e04Var3 = u64.M0;
            if (z3) {
                ra3Var2.k(e04Var3);
            } else {
                ra3Var2.n0();
            }
            xj1 xj1Var = m7a.a0;
            t58.e(xj1Var, ra3Var2, hh1VarA);
            xj1 xj1Var2 = m7a.Z;
            t58.e(xj1Var2, ra3Var2, qk5VarL);
            Integer numValueOf = Integer.valueOf(iHashCode);
            xj1 xj1Var3 = m7a.b0;
            t58.e(xj1Var3, ra3Var2, numValueOf);
            t58.d(ra3Var2);
            xj1 xj1Var4 = m7a.Y;
            t58.e(xj1Var4, ra3Var2, lu4VarD);
            d99.a(ze9.m(iu4Var, 20.0f, ((ch2) ra3Var2.j(vt5.a)).U, 0.0f, 0.0f, 12), str2, str, false, ra3Var, 0);
            int i3 = st6.a;
            s86 s86VarB = t86.b(32.0f);
            lu4 lu4VarD2 = r48.d(ze9.l(nt6.c(iu4Var, 1.0f), 16.0f, 14.0f, 16.0f, 0.0f), ef1.b, s86VarB);
            float f = st6.t;
            i07 i07Var = jn4.a;
            lu4 lu4VarI = ze9.i(s27.d(lu4VarD2, f, ((hn4) ra3Var.j(i07Var)).a.B, s86VarB), 20.0f);
            hh1 hh1VarA2 = gh1.a(new ls(16.0f, true, new ev2(2)), z20Var, ra3Var, 6);
            int iHashCode2 = Long.hashCode(ra3Var.T);
            qk5 qk5VarL2 = ra3Var.l();
            lu4 lu4VarD3 = x29.d(ra3Var, lu4VarI);
            ra3Var.e0();
            if (ra3Var.S) {
                e04Var = e04Var3;
                ra3Var.k(e04Var);
            } else {
                e04Var = e04Var3;
                ra3Var.n0();
            }
            t58.e(xj1Var, ra3Var, hh1VarA2);
            t58.e(xj1Var2, ra3Var, qk5VarL2);
            hi0.r(iHashCode2, ra3Var, xj1Var3, ra3Var);
            t58.e(xj1Var4, ra3Var, lu4VarD3);
            f96 f96VarA = e96.a(i18.a, ro3.f0, ra3Var, 48);
            int iHashCode3 = Long.hashCode(ra3Var.T);
            qk5 qk5VarL3 = ra3Var.l();
            lu4 lu4VarD4 = x29.d(ra3Var, iu4Var);
            ra3Var.e0();
            if (ra3Var.S) {
                ra3Var.k(e04Var);
            } else {
                ra3Var.n0();
            }
            t58.e(xj1Var, ra3Var, f96VarA);
            t58.e(xj1Var2, ra3Var, qk5VarL3);
            hi0.r(iHashCode3, ra3Var, xj1Var3, ra3Var);
            t58.e(xj1Var4, ra3Var, lu4VarD4);
            lu4 lu4VarB = g96.b(iu4Var, 1.0f);
            hh1 hh1VarA3 = gh1.a(jsVar, z20Var, ra3Var, 0);
            int iHashCode4 = Long.hashCode(ra3Var.T);
            qk5 qk5VarL4 = ra3Var.l();
            lu4 lu4VarD5 = x29.d(ra3Var, lu4VarB);
            ra3Var.e0();
            if (ra3Var.S) {
                ra3Var.k(e04Var);
            } else {
                ra3Var.n0();
            }
            t58.e(xj1Var, ra3Var, hh1VarA3);
            t58.e(xj1Var2, ra3Var, qk5VarL4);
            hi0.r(iHashCode4, ra3Var, xj1Var3, ra3Var);
            t58.e(xj1Var4, ra3Var, lu4VarD5);
            e04 e04Var4 = e04Var;
            nc7.b(p6a.c(R.string.test_notification_title, ra3Var), null, j, null, 0L, null, null, 0L, null, 0L, 2, false, 1, 0, ((hn4) ra3Var.j(i07Var)).b.j, ra3Var, i2 & 896, 24960, 110586);
            String strC = p6a.c(R.string.test_notification_description, ra3Var);
            lu4 lu4VarM = ze9.m(iu4Var, 0.0f, 4.0f, 0.0f, 0.0f, 13);
            hd7 hd7Var = ((hn4) ra3Var.j(i07Var)).b.h;
            int i4 = i2 >> 3;
            int i5 = i4 & 896;
            nc7.b(strC, lu4VarM, j2, null, 0L, n63.a0, null, 0L, null, 0L, 2, false, 3, 0, hd7Var, ra3Var, i5 | 1572864, 24960, 110520);
            ra3Var2 = ra3Var;
            ra3Var2.p(true);
            lu4 lu4VarM2 = ze9.m(iu4Var, 12.0f, 0.0f, 0.0f, 0.0f, 14);
            ls lsVar = new ls(8.0f, true, new ev2(2));
            a30 a30Var = ro3.e0;
            f96 f96VarA2 = e96.a(lsVar, a30Var, ra3Var2, 6);
            int iHashCode5 = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL5 = ra3Var2.l();
            lu4 lu4VarD6 = x29.d(ra3Var2, lu4VarM2);
            ra3Var2.e0();
            if (ra3Var2.S) {
                e04Var2 = e04Var4;
                ra3Var2.k(e04Var2);
            } else {
                e04Var2 = e04Var4;
                ra3Var2.n0();
            }
            t58.e(xj1Var, ra3Var2, f96VarA2);
            t58.e(xj1Var2, ra3Var2, qk5VarL5);
            hi0.r(iHashCode5, ra3Var2, xj1Var3, ra3Var2);
            t58.e(xj1Var4, ra3Var2, lu4VarD6);
            z09 z09Var = en4.a;
            int i6 = i2 >> 6;
            b(n58.g(z09.l(), ra3Var2), j2, j3, null, ra3Var2, (i6 & 112) | 3072 | (i6 & 896));
            b(n58.g(z09.r(), ra3Var2), ef1.b(0.25f, j2), j2, null, ra3Var2, i5 | 3072);
            int i7 = i2 & 7168;
            b(n58.g(z09Var.j(), ra3Var2), ef1.i, j2, new ef1(j2), ra3Var2, i5 | 48 | i7);
            ra3Var2.p(true);
            ra3Var2.p(true);
            f96 f96VarA3 = e96.a(new ls(8.0f, true, new ev2(2)), a30Var, ra3Var2, 6);
            int iHashCode6 = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL6 = ra3Var2.l();
            lu4 lu4VarD7 = x29.d(ra3Var2, iu4Var);
            ra3Var2.e0();
            if (ra3Var2.S) {
                ra3Var2.k(e04Var2);
            } else {
                ra3Var2.n0();
            }
            t58.e(xj1Var, ra3Var2, f96VarA3);
            t58.e(xj1Var2, ra3Var2, qk5VarL6);
            hi0.r(iHashCode6, ra3Var2, xj1Var3, ra3Var2);
            t58.e(xj1Var4, ra3Var2, lu4VarD7);
            a(g96.b(iu4Var, 1.0f), p6a.c(R.string.test_notification_button_2, ra3Var2), j2, j3, ra3Var2, i5 | 24576 | (i4 & 7168));
            a(g96.b(iu4Var, 1.0f), p6a.c(R.string.test_notification_button_1, ra3Var2), ef1.b(0.25f, j2), j2, ra3Var2, i7 | 24576);
            uq1.s(ra3Var2, true, true, true);
        } else {
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new n93(z, z2, j, j2, j3, i) { // from class: ke7
                public final /* synthetic */ boolean U;
                public final /* synthetic */ boolean V;
                public final /* synthetic */ long W;
                public final /* synthetic */ long X;
                public final /* synthetic */ long Y;

                @Override // defpackage.n93
                public final Object k(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iJ = hv9.j(1);
                    taa.d(this.U, this.V, this.W, this.X, this.Y, (ra3) obj, iJ);
                    return mm7.a;
                }
            };
        }
    }

    public static final String e(boolean z, Long l, String str, int i) {
        String str2 = z ? "\u2003\u2002 " : "";
        String strN = "00%";
        if (l != null || (str != null && !r27.G(str))) {
            if (l != null) {
                str = po8.f(l.longValue());
            } else if (str == null || r27.G(str)) {
                str = "00%";
            }
            strN = n(str);
        } else if (i >= 100) {
            strN = "000%";
        }
        return str2.concat(strN);
    }

    public static final boolean f(xr0 xr0Var) {
        xr0Var.getClass();
        return (xr0Var == xr0.U || xr0Var == xr0.b0 || xr0Var == xr0.c0) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x001e A[FALL_THROUGH, RETURN] */
    public static final boolean g(iu0 iu0Var) {
        iu0Var.getClass();
        int iOrdinal = iu0Var.ordinal();
        if (iOrdinal != 1 && iOrdinal != 5 && iOrdinal != 6 && iOrdinal != 7) {
            switch (iOrdinal) {
                default:
                    switch (iOrdinal) {
                        default:
                            switch (iOrdinal) {
                                case 43:
                                case 44:
                                case 45:
                                    break;
                                default:
                                    return false;
                            }
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case 25:
                        case 26:
                        case a85.ANIM_SPEED_LEFT_FIELD_NUMBER /* 27 */:
                        case a85.ANIM_SPEED_RIGHT_FIELD_NUMBER /* 28 */:
                        case 29:
                        case 30:
                        case a85.ICON_ANIMATION_LEFT_FIELD_NUMBER /* 31 */:
                        case a85.ICON_ANIMATION_RIGHT_FIELD_NUMBER /* 32 */:
                        case 33:
                        case 34:
                        case 35:
                            return true;
                    }
                case 10:
                case 11:
                case 12:
                case 13:
                    return true;
            }
        }
        return true;
    }

    public static final boolean h(iu0 iu0Var) {
        iu0Var.getClass();
        int iOrdinal = iu0Var.ordinal();
        if (iOrdinal == 50) {
            return true;
        }
        switch (iOrdinal) {
            case 36:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
                return true;
            default:
                return false;
        }
    }

    public static final boolean i(iu0 iu0Var) {
        iu0Var.getClass();
        return iu0Var == iu0.N0 || iu0Var == iu0.O0 || iu0Var == iu0.Q0;
    }

    public static final e26 j(n93 n93Var, z83 z83Var) {
        f9 f9Var = new f9(n93Var, 3, (byte) 0);
        qj7.f(1, z83Var);
        return new e26(4, f9Var, z83Var);
    }

    public static final String k(dm1 dm1Var, Resources resources, boolean z, String str, String str2, String str3, String str4) {
        resources.getClass();
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        iu0 iu0Var = dm1Var.c;
        Integer num = dm1Var.f;
        return l(iu0Var, num != null ? resources.getString(num.intValue()) : null, z, str, str2, str3, null, str4, 32);
    }

    public static String l(iu0 iu0Var, String str, boolean z, String str2, String str3, String str4, String str5, String str6, int i) {
        if ((i & 2) != 0) {
            z = false;
        }
        if ((i & 4) != 0) {
            str2 = "";
        }
        if ((i & 8) != 0) {
            str3 = "";
        }
        if ((i & 16) != 0) {
            str4 = "";
        }
        if ((i & 32) != 0) {
            str5 = "";
        }
        if ((i & 64) != 0) {
            str6 = "";
        }
        iu0Var.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        str6.getClass();
        switch (iu0Var.ordinal()) {
            case 36:
                return str;
            case 37:
                return z ? "0:00:00" : "00:00";
            case 38:
                return str6.length() == 0 ? "100%" : str6;
            case 39:
                return str4.length() == 0 ? "\u2003\u2002 0:00:00" : str4;
            case 40:
                return str2;
            case 41:
                return str3;
            case 42:
                return str5;
            default:
                return null;
        }
    }

    public static final String m(int i) {
        return xu9.c(i, 0, 100) + "%";
    }

    public static final String n(String str) {
        ArrayList arrayList = new ArrayList(str.length());
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (Character.isDigit(cCharAt)) {
                cCharAt = '0';
            }
            arrayList.add(Character.valueOf(cCharAt));
        }
        return df1.O(arrayList, "", null, null, null, 62);
    }
}
