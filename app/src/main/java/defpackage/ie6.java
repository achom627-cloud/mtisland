package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import com.pryshedko.mtisland.R;
import com.pryshedko.mtisland.utils.shizuku.ShadeBlockUserService;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ie6 {
    public static final xy6 a = u2a.e(1.0f, 1500.0f, null, 4);
    public static final xy6 b = u2a.e(1.0f, 1500.0f, null, 4);
    public static final s86 c = t86.b(32.0f);
    public static final float d = 24.0f;
    public static final float e = 4.0f;
    public static final float f = 840.0f;
    public static final float g = 220.0f;
    public static final float h = 80.0f;
    public static final float i = 8.0f;
    public static final List j = qz8.l(Integer.valueOf(R.string.nav_rail_home), Integer.valueOf(R.string.nav_rail_capsule), Integer.valueOf(R.string.nav_rail_settings));

    public static final void a(final lu4 lu4Var, final p67 p67Var, final String str, final boolean z, final long j2, final boolean z2, ra3 ra3Var, final int i2) {
        int i3;
        xj1 xj1Var = m7a.Y;
        xj1 xj1Var2 = m7a.b0;
        xj1 xj1Var3 = m7a.Z;
        xj1 xj1Var4 = m7a.a0;
        ra3Var.c0(712501804);
        if ((i2 & 6) == 0) {
            i3 = (ra3Var.f(lu4Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= (i2 & 64) == 0 ? ra3Var.f(p67Var) : ra3Var.h(p67Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= ra3Var.f(str) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= ra3Var.g(z) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= ra3Var.e(j2) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= ra3Var.g(z2) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND;
        }
        if (ra3Var.R(i3 & 1, (74899 & i3) != 74898)) {
            ij1 ij1VarC = i29.c(-1464684967, new zu(z2, p67Var, j2), ra3Var);
            e04 e04Var = u64.M0;
            if (z) {
                ra3Var.a0(413397164);
                lu4 lu4VarM = ze9.m(nt6.f(lu4Var, 56.0f, Float.NaN), 16.0f, 0.0f, 20.0f, 0.0f, 10);
                f96 f96VarA = e96.a(new ls(12.0f, true, new ev2(2)), ro3.f0, ra3Var, 54);
                int iHashCode = Long.hashCode(ra3Var.T);
                qk5 qk5VarL = ra3Var.l();
                lu4 lu4VarD = x29.d(ra3Var, lu4VarM);
                qk1.h.getClass();
                ra3Var.e0();
                if (ra3Var.S) {
                    ra3Var.k(e04Var);
                } else {
                    ra3Var.n0();
                }
                t58.e(xj1Var4, ra3Var, f96VarA);
                t58.e(xj1Var3, ra3Var, qk5VarL);
                t58.e(xj1Var2, ra3Var, Integer.valueOf(iHashCode));
                t58.d(ra3Var);
                t58.e(xj1Var, ra3Var, lu4VarD);
                ij1VarC.k(ra3Var, 6);
                nc7.b(str, null, j2, null, 0L, null, null, 0L, null, 0L, 2, false, 1, 0, ((hn4) ra3Var.j(jn4.a)).b.m, ra3Var, (i3 >> 6) & 910, 24960, 110586);
                ra3Var.p(true);
                ra3Var.p(false);
            } else {
                ra3Var.a0(413860552);
                lu4 lu4VarJ = ze9.j(nt6.f(lu4Var, 64.0f, Float.NaN), 4.0f, 8.0f);
                hh1 hh1VarA = gh1.a(i18.d, ro3.i0, ra3Var, 54);
                int iHashCode2 = Long.hashCode(ra3Var.T);
                qk5 qk5VarL2 = ra3Var.l();
                lu4 lu4VarD2 = x29.d(ra3Var, lu4VarJ);
                qk1.h.getClass();
                ra3Var.e0();
                if (ra3Var.S) {
                    ra3Var.k(e04Var);
                } else {
                    ra3Var.n0();
                }
                t58.e(xj1Var4, ra3Var, hh1VarA);
                t58.e(xj1Var3, ra3Var, qk5VarL2);
                t58.e(xj1Var2, ra3Var, Integer.valueOf(iHashCode2));
                t58.d(ra3Var);
                t58.e(xj1Var, ra3Var, lu4VarD2);
                ij1VarC.k(ra3Var, 6);
                int i4 = i3 >> 6;
                nc7.b(str, ze9.m(iu4.b, 0.0f, 4.0f, 0.0f, 0.0f, 13), j2, null, 0L, null, null, 0L, new z87(3), 0L, 2, false, 2, 0, ((hn4) ra3Var.j(jn4.a)).b.n, ra3Var, (i4 & 14) | 48 | (i4 & 896), 24960, 109560);
                ra3Var.p(true);
                ra3Var.p(false);
            }
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new n93() { // from class: fe6
                @Override // defpackage.n93
                public final Object k(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    ie6.a(lu4Var, p67Var, str, z, j2, z2, (ra3) obj, hv9.j(i2 | 1));
                    return mm7.a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x017d  */
    public static final void b(je6 je6Var, q05 q05Var, ra3 ra3Var, int i2) {
        je6 je6Var2;
        int i3;
        je6 je6Var3;
        int i4;
        iu4 iu4Var;
        q05 q05Var2;
        List list;
        int i5;
        j05 j05Var;
        ra3 ra3Var2 = ra3Var;
        ra3Var2.c0(542935199);
        int i6 = 16;
        int i7 = i2 | 2 | (ra3Var2.h(q05Var) ? 32 : 16);
        if (ra3Var2.R(i7 & 1, (i7 & 19) != 18)) {
            ra3Var2.W();
            if ((i2 & 1) == 0 || ra3Var2.A()) {
                ju7 ju7VarA = if4.a(ra3Var2);
                if (ju7VarA == null) {
                    ev2.r("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    return;
                } else {
                    i3 = i7 & (-15);
                    je6Var3 = (je6) fz8.c(m26.a(je6.class), ju7VarA, o3a.c(iz8.d(ju7VarA), ra3Var2), iz8.c(ju7VarA), ra3Var2);
                }
            } else {
                ra3Var2.U();
                i3 = i7 & (-15);
                je6Var3 = je6Var;
            }
            ra3Var2.q();
            xz2 xz2Var = nt6.c;
            Object objO = ra3Var2.O();
            lo8 lo8Var = wk1.a;
            if (objO == lo8Var) {
                objO = new jb6(i6);
                ra3Var2.k0(objO);
            }
            lu4 lu4VarB = pk6.b(xz2Var, false, (z83) objO);
            sn4 sn4VarD = o70.d(ro3.V, false);
            int iHashCode = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL = ra3Var2.l();
            lu4 lu4VarD = x29.d(ra3Var2, lu4VarB);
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
            xl4.b(je6Var3.b, q05Var, ra3Var2, i3 & 112);
            Object objO2 = ra3Var2.O();
            if (objO2 == lo8Var) {
                Integer numValueOf2 = Integer.valueOf(R.drawable.ic_main_screen_unselected);
                Integer numValueOf3 = Integer.valueOf(R.drawable.ic_main_screen_selected);
                r67 r67Var = r67.V;
                objO2 = qz8.l(new p67(numValueOf2, null, null, r67Var, null, numValueOf3, null, 470), new p67(Integer.valueOf(R.drawable.ic_tune_screen_unselected), null, null, r67Var, null, Integer.valueOf(R.drawable.ic_tune_screen_selected), null, 470), new p67(Integer.valueOf(R.drawable.ic_settings_screen_unselected), null, null, r67Var, null, Integer.valueOf(R.drawable.ic_settings_screen_selected), null, 470));
                ra3Var2.k0(objO2);
            }
            List list2 = (List) objO2;
            q05 q05VarD = i29.d(new s15[0], ra3Var2);
            uz4 uz4Var = (uz4) a5a.b(pz9.a(q05VarD.b.z), null, null, ra3Var2, 48, 2).getValue();
            String str = (uz4Var == null || (j05Var = uz4Var.V) == null) ? null : (String) j05Var.V.e;
            if (oz3.d(str, "main_menu")) {
                i4 = 0;
            } else if (oz3.d(str, "capsule_settings")) {
                i4 = 1;
            } else if (oz3.d(str, "settings")) {
                i4 = 2;
            } else {
                i4 = 0;
            }
            ju7 ju7VarA2 = if4.a(ra3Var2);
            if (ju7VarA2 == null) {
                ev2.r("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                return;
            }
            String str2 = str;
            al4 al4Var = (al4) fz8.c(m26.a(al4.class), ju7VarA2, o3a.c(iz8.d(ju7VarA2), ra3Var2), iz8.c(ju7VarA2), ra3Var2);
            f96 f96VarA = e96.a(i18.a, ro3.e0, ra3Var2, 0);
            int iHashCode2 = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL2 = ra3Var2.l();
            iu4 iu4Var2 = iu4.b;
            int i8 = i4;
            lu4 lu4VarD2 = x29.d(ra3Var2, iu4Var2);
            ra3Var2.e0();
            if (ra3Var2.S) {
                ra3Var2.k(e04Var);
            } else {
                ra3Var2.n0();
            }
            t58.e(xj1Var, ra3Var2, f96VarA);
            t58.e(xj1Var2, ra3Var2, qk5VarL2);
            hi0.r(iHashCode2, ra3Var2, xj1Var3, ra3Var2);
            t58.e(xj1Var4, ra3Var2, lu4VarD2);
            if (e(ra3Var2)) {
                ra3Var2.a0(1952238781);
                lu4 lu4VarB2 = nt6.b(iu4Var2, 1.0f);
                sn4 sn4VarD2 = o70.d(ro3.Z, false);
                int iHashCode3 = Long.hashCode(ra3Var2.T);
                qk5 qk5VarL3 = ra3Var2.l();
                lu4 lu4VarD3 = x29.d(ra3Var2, lu4VarB2);
                ra3Var2.e0();
                if (ra3Var2.S) {
                    ra3Var2.k(e04Var);
                } else {
                    ra3Var2.n0();
                }
                t58.e(xj1Var, ra3Var2, sn4VarD2);
                t58.e(xj1Var2, ra3Var2, qk5VarL3);
                hi0.r(iHashCode3, ra3Var2, xj1Var3, ra3Var2);
                t58.e(xj1Var4, ra3Var2, lu4VarD3);
                iu4Var = iu4Var2;
                lu4 lu4VarD4 = r48.d(ze9.m(iu4Var2, i, 16.0f, 0.0f, 16.0f, 4), ((hn4) ra3Var2.j(jn4.a)).a.D, c);
                ra3Var2.a0(-433611082);
                float fA0 = ((dc2) ra3Var2.j(ol1.h)).A0((int) (((ab4) ((dy7) ra3Var2.j(ol1.u))).a() >> 32));
                ra3Var2.p(false);
                boolean z2 = ch2.a(fA0, f) >= 0;
                boolean zH = ra3Var2.h(q05VarD);
                Object objO3 = ra3Var2.O();
                if (zH || objO3 == lo8Var) {
                    objO3 = new in(q05VarD, 3);
                    ra3Var2.k0(objO3);
                }
                q05Var2 = q05VarD;
                d(lu4VarD4, i8, list2, j, z2, (z83) objO3, ra3Var, 0);
                i5 = i8;
                list = list2;
                ra3Var2 = ra3Var;
                ra3Var2.p(true);
                ra3Var2.p(false);
            } else {
                iu4Var = iu4Var2;
                q05Var2 = q05VarD;
                list = list2;
                i5 = i8;
                ra3Var2.a0(390709593);
                ra3Var2.p(false);
            }
            x79.h(ra3Var2);
            int i9 = st6.a;
            i07 i07Var = jn4.a;
            ((hn4) ra3Var2.j(i07Var)).a.getClass();
            lu4 lu4VarM = ze9.m(xz2Var, 0.0f, 0.0f, e(ra3Var2) ? 16.0f : 0.0f, 0.0f, 11);
            Object objO4 = ra3Var2.O();
            if (objO4 == lo8Var) {
                objO4 = new jb6(18);
                ra3Var2.k0(objO4);
            }
            z83 z83Var = (z83) objO4;
            Object objO5 = ra3Var2.O();
            if (objO5 == lo8Var) {
                objO5 = new jb6(19);
                ra3Var2.k0(objO5);
            }
            z83 z83Var2 = (z83) objO5;
            Object objO6 = ra3Var2.O();
            if (objO6 == lo8Var) {
                objO6 = new jb6(20);
                ra3Var2.k0(objO6);
            }
            z83 z83Var3 = (z83) objO6;
            Object objO7 = ra3Var2.O();
            if (objO7 == lo8Var) {
                objO7 = new jb6(21);
                ra3Var2.k0(objO7);
            }
            z83 z83Var4 = (z83) objO7;
            boolean zH2 = ra3Var2.h(al4Var) | ra3Var2.h(q05Var);
            Object objO8 = ra3Var2.O();
            if (zH2 || objO8 == lo8Var) {
                objO8 = new qp5(6, al4Var, q05Var);
                ra3Var2.k0(objO8);
            }
            q05 q05Var3 = q05Var2;
            je6 je6Var4 = je6Var3;
            r29.b(q05Var3, "main_menu", lu4VarM, null, z83Var, z83Var2, z83Var3, z83Var4, (z83) objO8, ra3Var, 115015680);
            ra3Var2 = ra3Var;
            ra3Var2.p(true);
            boolean z3 = !oz3.d(str2, "main_menu");
            boolean zH3 = ra3Var2.h(q05Var3);
            Object objO9 = ra3Var2.O();
            if (zH3 || objO9 == lo8Var) {
                objO9 = new ak4(q05Var3, 14);
                ra3Var2.k0(objO9);
            }
            z4a.a(z3, (x83) objO9, ra3Var2, 0);
            if (e(ra3Var2)) {
                ra3Var2.a0(878409181);
                ra3Var2.p(false);
            } else {
                ra3Var2.a0(1136692303);
                lu4 lu4VarA = t70.a.a(nt6.k(ze9.j(iu4Var, 20.0f, x79.h(ra3Var2) + 20.0f), 216.0f, 64.0f), ro3.c0);
                ra4 ra4Var = new ra4(null, null, null, new ef1(((hn4) ra3Var2.j(i07Var)).a.H), new ch2(32.0f), new ch2(8.0f), null, false, 423);
                boolean zH4 = ra3Var2.h(q05Var3);
                Object objO10 = ra3Var2.O();
                if (zH4 || objO10 == lo8Var) {
                    objO10 = new in(q05Var3, 4);
                    ra3Var2.k0(objO10);
                }
                gt9.b(lu4VarA, list, i5, ra4Var, true, false, false, (z83) objO10, ra3Var2, 24576, 96);
                ra3Var2 = ra3Var2;
                ra3Var2.p(false);
            }
            ra3Var2.p(true);
            je6Var2 = je6Var4;
        } else {
            ra3Var2.U();
            je6Var2 = je6Var;
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new ow4(i2, je6Var2, q05Var, 22);
        }
    }

    public static final void c(q05 q05Var, int i2) {
        int i3 = 1;
        String str = "main_menu";
        if (i2 != 0) {
            if (i2 == 1) {
                str = "capsule_settings";
            } else if (i2 == 2) {
                str = "settings";
            }
        }
        j05 j05VarH = q05Var.b.h();
        if (oz3.d(j05VarH != null ? (String) j05VarH.V.e : null, str)) {
            return;
        }
        q05Var.b(str, new in(q05Var, i3));
    }

    public static final void d(lu4 lu4Var, int i2, List list, List list2, boolean z, z83 z83Var, ra3 ra3Var, int i3) {
        ra3 ra3Var2;
        Object obj;
        char c2;
        yl ylVarE;
        int i4 = i2;
        List list3 = list2;
        ra3 ra3Var3 = ra3Var;
        xj1 xj1Var = m7a.Y;
        xj1 xj1Var2 = m7a.b0;
        xj1 xj1Var3 = m7a.Z;
        xj1 xj1Var4 = m7a.a0;
        z20 z20Var = ro3.h0;
        lu4Var.getClass();
        list.getClass();
        list3.getClass();
        z83Var.getClass();
        ra3Var3.c0(1306548233);
        int i5 = i3 | (ra3Var3.f(lu4Var) ? 4 : 2) | (ra3Var3.d(i4) ? 32 : 16) | (ra3Var3.f(list) ? 256 : 128) | (ra3Var3.f(list3) ? 2048 : 1024) | (ra3Var3.g(z) ? 16384 : 8192) | (ra3Var3.h(z83Var) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND);
        if (ra3Var3.R(i5 & 1, (i5 & 74899) != 74898)) {
            dt7 dt7Var = (dt7) ra3Var3.j(xq7.f);
            dc2 dc2Var = (dc2) ra3Var3.j(ol1.h);
            i07 i07Var = jn4.a;
            long j2 = ((hn4) ra3Var3.j(i07Var)).a.s;
            final long j3 = ((hn4) ra3Var3.j(i07Var)).a.a;
            long j4 = ((hn4) ra3Var3.j(i07Var)).a.b;
            final float fC = dc2Var.C(d);
            boolean zD = ra3Var3.d(list.size());
            Object objO = ra3Var3.O();
            x16 x16Var = x16.e;
            lo8 lo8Var = wk1.a;
            if (zD || objO == lo8Var) {
                tw6 tw6Var = new tw6();
                int size = list.size();
                for (int i6 = 0; i6 < size; i6++) {
                    tw6Var.add(x16Var);
                }
                ra3Var3.k0(tw6Var);
                obj = tw6Var;
            } else {
                obj = objO;
            }
            tw6 tw6Var2 = (tw6) obj;
            int i7 = i5 >> 3;
            oy4 oy4VarN = a5a.n(Integer.valueOf(i4), ra3Var3);
            oy4 oy4VarN2 = a5a.n(z83Var, ra3Var);
            Object objO2 = ra3Var3.O();
            if (objO2 == lo8Var) {
                objO2 = j33.h(i4, ra3Var3);
            }
            gi5 gi5Var = (gi5) objO2;
            Object objO3 = ra3Var3.O();
            if (objO3 == lo8Var) {
                objO3 = a5a.k(Boolean.FALSE);
                ra3Var3.k0(objO3);
            }
            oy4 oy4Var = (oy4) objO3;
            Object objO4 = ra3Var3.O();
            if (objO4 == lo8Var) {
                objO4 = j33.g(0.0f, ra3Var3);
            }
            fi5 fi5Var = (fi5) objO4;
            Integer numValueOf = Integer.valueOf(i4);
            Boolean bool = (Boolean) oy4Var.getValue();
            bool.getClass();
            int i8 = i5 & 112;
            boolean z2 = i8 == 32;
            Object objO5 = ra3Var3.O();
            int i9 = i8;
            if (z2 || objO5 == lo8Var) {
                objO5 = new xi5(i4, oy4Var, gi5Var, (rp1) null);
                ra3Var3.k0(objO5);
            }
            f79.d(numValueOf, bool, (n93) objO5, ra3Var3);
            x16 x16Var2 = (x16) df1.I(gi5Var.a(), tw6Var2);
            if (x16Var2 == null) {
                x16Var2 = x16Var;
            }
            float f2 = x16Var2.d;
            float f3 = x16Var2.b;
            float fI = ((Boolean) oy4Var.getValue()).booleanValue() ? fi5Var.i() : f3;
            Object objO6 = ra3Var3.O();
            if (objO6 == lo8Var) {
                objO6 = a5a.k(Boolean.FALSE);
                ra3Var3.k0(objO6);
            }
            oy4 oy4Var2 = (oy4) objO6;
            float f4 = f2 - f3;
            boolean z3 = f4 > 0.0f;
            Boolean boolValueOf = Boolean.valueOf(z3);
            boolean zG = ra3Var3.g(z3);
            Object objO7 = ra3Var3.O();
            if (zG || objO7 == lo8Var) {
                objO7 = new ge6(z3, oy4Var2, null, 0);
                ra3Var3.k0(objO7);
            }
            f79.c((n93) objO7, ra3Var3, boolValueOf);
            if (!((Boolean) oy4Var2.getValue()).booleanValue()) {
                ylVarE = u2a.d();
                c2 = 4;
            } else if (((Boolean) oy4Var.getValue()).booleanValue()) {
                c2 = 4;
                ylVarE = u2a.e(1.0f, 10000.0f, null, 4);
            } else {
                c2 = 4;
                ylVarE = mn1.q;
            }
            final float f5 = fI;
            long j5 = j2;
            int i10 = i7;
            final qz6 qz6VarB = wj.b(f5, ylVarE, "railTop", ra3Var3, 3072, 20);
            final qz6 qz6VarB2 = wj.b(f4, ((Boolean) oy4Var2.getValue()).booleanValue() ? mn1.q : u2a.d(), "railHeight", ra3Var, 3072, 20);
            ra3 ra3Var4 = ra3Var;
            final qz6 qz6VarB3 = wj.b(((Boolean) oy4Var.getValue()).booleanValue() ? 1.0f : 0.0f, null, "railLift", ra3Var4, 3072, 22);
            boolean zC = ra3Var4.c(f5);
            Object objO8 = ra3Var4.O();
            if (zC || objO8 == lo8Var) {
                objO8 = Float.valueOf(((Number) qz6VarB.getValue()).floatValue());
                ra3Var4.k0(objO8);
            }
            final float fFloatValue = ((Number) objO8).floatValue();
            Object objO9 = ra3Var4.O();
            if (objO9 == lo8Var) {
                objO9 = bg.a();
                ra3Var4.k0(objO9);
            }
            zf zfVar = (zf) objO9;
            lu4 lu4VarO = nt6.o(j99.d(ze9.i(lu4Var, 8.0f)), 0.0f, z ? g : h, 1);
            Integer numValueOf2 = Integer.valueOf(list.size());
            tw6 tw6Var3 = tw6Var2;
            boolean zF = ra3Var4.f(tw6Var2) | ra3Var4.h(dt7Var) | ra3Var4.f(oy4VarN) | ra3Var4.f(oy4VarN2);
            Object objO10 = ra3Var4.O();
            if (zF || objO10 == lo8Var) {
                objO10 = new kd3(dt7Var, oy4VarN, tw6Var3, oy4VarN2, gi5Var, fi5Var, oy4Var);
                ra3Var4.k0(objO10);
            }
            lu4 lu4VarA = h67.a(lu4VarO, numValueOf2, (PointerInputEventHandler) objO10);
            sn4 sn4VarD = o70.d(ro3.V, false);
            int iHashCode = Long.hashCode(ra3Var4.T);
            qk5 qk5VarL = ra3Var4.l();
            lu4 lu4VarD = x29.d(ra3Var4, lu4VarA);
            qk1.h.getClass();
            ra3Var4.e0();
            zf zfVar2 = zfVar;
            boolean z4 = ra3Var4.S;
            e04 e04Var = u64.M0;
            if (z4) {
                ra3Var4.k(e04Var);
            } else {
                ra3Var4.n0();
            }
            t58.e(xj1Var4, ra3Var4, sn4VarD);
            t58.e(xj1Var3, ra3Var4, qk5VarL);
            hi0.r(iHashCode, ra3Var4, xj1Var2, ra3Var4);
            t58.e(xj1Var, ra3Var4, lu4VarD);
            ev2 ev2Var = new ev2(2);
            float f6 = e;
            hh1 hh1VarA = gh1.a(new ls(f6, true, ev2Var), z20Var, ra3Var4, 6);
            int iHashCode2 = Long.hashCode(ra3Var4.T);
            qk5 qk5VarL2 = ra3Var4.l();
            iu4 iu4Var = iu4.b;
            lu4 lu4VarD2 = x29.d(ra3Var4, iu4Var);
            ra3Var4.e0();
            z20 z20Var2 = z20Var;
            if (ra3Var4.S) {
                ra3Var4.k(e04Var);
            } else {
                ra3Var4.n0();
            }
            t58.e(xj1Var4, ra3Var4, hh1VarA);
            t58.e(xj1Var3, ra3Var4, qk5VarL2);
            hi0.r(iHashCode2, ra3Var4, xj1Var2, ra3Var4);
            t58.e(xj1Var, ra3Var4, lu4VarD2);
            ra3Var4.a0(-2059950717);
            Iterator it = list.iterator();
            int i11 = 0;
            while (it.hasNext()) {
                Object next = it.next();
                int i12 = i11 + 1;
                if (i11 < 0) {
                    qz8.q();
                    throw null;
                }
                p67 p67Var = (p67) next;
                lu4 lu4VarC = nt6.c(iu4Var, 1.0f);
                boolean zF2 = ra3Var4.f(tw6Var3) | ra3Var4.d(i11);
                Object objO11 = ra3Var4.O();
                if (zF2 || objO11 == lo8Var) {
                    objO11 = new lt1(tw6Var3, i11, 4);
                    ra3Var4.k0(objO11);
                }
                lu4 lu4VarC2 = ed9.c(lu4VarC, (z83) objO11);
                tw6 tw6Var4 = tw6Var3;
                int i13 = i9;
                i9 = i13;
                boolean zD2 = ra3Var4.d(i11) | (i13 == 32) | ((i5 & 458752) == 131072);
                Object objO12 = ra3Var4.O();
                if (zD2 || objO12 == lo8Var) {
                    objO12 = new yz(z83Var, i11, i4, 2);
                    ra3Var4.k0(objO12);
                }
                lu4 lu4VarB = pk6.b(lu4VarC2, true, (z83) objO12);
                String strC = p6a.c(((Number) list2.get(i11)).intValue(), ra3Var4);
                int i14 = i10;
                long j6 = j5;
                a(lu4VarB, p67Var, strC, z, j6, false, ra3Var4, 196672 | (i14 & 7168));
                xj1Var = xj1Var;
                xj1Var2 = xj1Var2;
                xj1Var3 = xj1Var3;
                xj1Var4 = xj1Var4;
                i11 = i12;
                tw6Var3 = tw6Var4;
                i10 = i14;
                i4 = i2;
                zfVar2 = zfVar2;
                j5 = j6;
                f6 = f6;
                e04Var = e04Var;
                it = it;
                z20Var2 = z20Var2;
            }
            xj1 xj1Var5 = xj1Var;
            xj1 xj1Var6 = xj1Var4;
            xj1 xj1Var7 = xj1Var2;
            final zf zfVar3 = zfVar2;
            z20 z20Var3 = z20Var2;
            int i15 = i10;
            xj1 xj1Var8 = xj1Var3;
            e04 e04Var2 = e04Var;
            float f7 = f6;
            ra3Var4.p(false);
            ra3Var4.p(true);
            lu4 lu4VarB2 = t70.a.b(iu4Var);
            Object objO13 = ra3Var4.O();
            if (objO13 == lo8Var) {
                objO13 = new jb6(17);
                ra3Var4.k0(objO13);
            }
            lu4 lu4VarA2 = pk6.a(lu4VarB2, (z83) objO13);
            boolean zF3 = ra3Var4.f(qz6VarB2) | ra3Var4.c(f5) | ra3Var4.c(fFloatValue) | ra3Var4.f(qz6VarB) | ra3Var4.f(qz6VarB3) | ra3Var4.c(fC) | ra3Var4.h(zfVar3) | ra3Var4.e(j3);
            Object objO14 = ra3Var4.O();
            if (zF3 || objO14 == lo8Var) {
                objO14 = new z83() { // from class: ee6
                    @Override // defpackage.z83
                    public final Object n(Object obj2) {
                        w64 w64Var = (w64) obj2;
                        w64Var.getClass();
                        qz6 qz6Var = qz6VarB2;
                        float fFloatValue2 = ((Number) qz6Var.getValue()).floatValue();
                        mm7 mm7Var = mm7.a;
                        if (fFloatValue2 <= 0.0f) {
                            return mm7Var;
                        }
                        float f8 = f5;
                        float f9 = fFloatValue;
                        float f10 = f8 - f9;
                        float fAbs = Math.abs(f10);
                        qz6 qz6Var2 = qz6VarB;
                        float fSin = (float) Math.sin((fAbs < 1.0f ? 1.0f : xu9.b((((Number) qz6Var2.getValue()).floatValue() - f9) / f10, 0.0f, 1.0f)) * 3.1415927f);
                        qz6 qz6Var3 = qz6VarB3;
                        float fFloatValue3 = (1.0f - ((Number) qz6Var3.getValue()).floatValue()) * fSin;
                        float fFloatValue4 = ((((Number) qz6Var3.getValue()).floatValue() * 0.04f) + 1.0f) * (1.0f - ((0.075f * fFloatValue3) * fFloatValue3));
                        cm0 cm0Var = w64Var.U;
                        float fIntBitsToFloat = Float.intBitsToFloat((int) (cm0Var.d() >> 32)) * fFloatValue4;
                        float fFloatValue5 = ((Number) qz6Var.getValue()).floatValue() * fFloatValue4;
                        float fIntBitsToFloat2 = (Float.intBitsToFloat((int) (cm0Var.d() >> 32)) - fIntBitsToFloat) / 2.0f;
                        float fFloatValue6 = ((((Number) qz6Var.getValue()).floatValue() - fFloatValue5) / 2.0f) + ((Number) qz6Var2.getValue()).floatValue();
                        float f11 = fC * fFloatValue4;
                        float f12 = fFloatValue5 / 2.0f;
                        if (f11 > f12) {
                            f11 = f12;
                        }
                        zf zfVar4 = zfVar3;
                        zfVar4.k();
                        zf.c(zfVar4, py9.c(fIntBitsToFloat2, fFloatValue6, fIntBitsToFloat2 + fIntBitsToFloat, fFloatValue6 + fFloatValue5, (((long) Float.floatToRawIntBits(f11)) << 32) | (4294967295L & ((long) Float.floatToRawIntBits(f11)))));
                        lj2.G0(w64Var, zfVar4, j3, 0.0f, null, 60);
                        ic1 ic1Var = cm0Var.V;
                        long jY = ic1Var.y();
                        ic1Var.q().m();
                        try {
                            ((i36) ic1Var.V).E(zfVar4, 1);
                            w64Var.a();
                            return mm7Var;
                        } finally {
                            uq1.r(ic1Var, jY);
                        }
                    }
                };
                ra3Var4.k0(objO14);
            }
            lu4 lu4VarD3 = d79.d(lu4VarA2, (z83) objO14);
            hh1 hh1VarA2 = gh1.a(new ls(f7, true, new ev2(2)), z20Var3, ra3Var4, 6);
            int iHashCode3 = Long.hashCode(ra3Var4.T);
            qk5 qk5VarL3 = ra3Var4.l();
            lu4 lu4VarD4 = x29.d(ra3Var4, lu4VarD3);
            qk1.h.getClass();
            ra3Var4.e0();
            if (ra3Var4.S) {
                ra3Var4.k(e04Var2);
            } else {
                ra3Var4.n0();
            }
            t58.e(xj1Var6, ra3Var4, hh1VarA2);
            t58.e(xj1Var8, ra3Var4, qk5VarL3);
            hi0.r(iHashCode3, ra3Var4, xj1Var7, ra3Var4);
            t58.e(xj1Var5, ra3Var4, lu4VarD4);
            ra3Var4.a0(2143543656);
            int i16 = 0;
            for (Object obj2 : list) {
                int i17 = i16 + 1;
                if (i16 < 0) {
                    qz8.q();
                    throw null;
                }
                a(nt6.c(iu4Var, 1.0f), (p67) obj2, p6a.c(((Number) list2.get(i16)).intValue(), ra3Var4), z, j4, true, ra3Var4, 196678 | (i15 & 7168));
                i16 = i17;
            }
            list3 = list2;
            uq1.s(ra3Var4, false, true, true);
            ra3Var2 = ra3Var4;
        } else {
            ra3Var3.U();
            ra3Var2 = ra3Var3;
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new mk3(lu4Var, i2, list, list3, z, z83Var, i3);
        }
    }

    public static final boolean e(ra3 ra3Var) {
        return ch2.a(((dc2) ra3Var.j(ol1.h)).A0((int) (((ab4) ((dy7) ra3Var.j(ol1.u))).a() >> 32)), 600.0f) >= 0;
    }

    public static final boolean f(mk mkVar) {
        char c2;
        String str = (String) ((uz4) mkVar.d()).V.V.e;
        char c3 = 2;
        if (oz3.d(str, "capsule_settings")) {
            c2 = 1;
        } else {
            c2 = oz3.d(str, "settings") ? (char) 2 : (char) 0;
        }
        String str2 = (String) ((uz4) mkVar.c()).V.V.e;
        if (oz3.d(str2, "capsule_settings")) {
            c3 = 1;
        } else if (!oz3.d(str2, "settings")) {
            c3 = 0;
        }
        return c2 > c3;
    }
}
