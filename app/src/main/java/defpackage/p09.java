package defpackage;

import android.view.View;
import com.pryshedko.mtisland.R;
import com.pryshedko.mtisland.utils.shizuku.ShadeBlockUserService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class p09 {
    public static final ij1 a = new ij1(283941542, false, new lj1(19));
    public static final ij1 b = new ij1(1203826714, false, new lj1(20));
    public static kt3 c;

    public static final void a(final List list, final boolean z, final boolean z2, final boolean z3, final x83 x83Var, z83 z83Var, z83 z83Var2, final boolean z4, final x83 x83Var2, ra3 ra3Var, final int i) {
        z83 z83Var3;
        ra3 ra3Var2;
        z83 z83Var4;
        ra3Var.c0(-1846901633);
        int i2 = i | (ra3Var.f(list) ? 4 : 2) | (ra3Var.g(z) ? 32 : 16) | (ra3Var.g(z2) ? 256 : 128) | (ra3Var.g(z3) ? 2048 : 1024) | (ra3Var.h(x83Var) ? 16384 : 8192) | (ra3Var.h(z83Var) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND) | (ra3Var.h(z83Var2) ? 1048576 : 524288) | (ra3Var.g(z4) ? 8388608 : 4194304) | (ra3Var.h(x83Var2) ? 67108864 : 33554432);
        if (ra3Var.R(i2 & 1, (38347923 & i2) != 38347922)) {
            String strC = p6a.c(R.string.multiple_cards_gesture_link_hint, ra3Var);
            if (list.isEmpty()) {
                ra3Var.a0(-1050953213);
                ra3Var.p(false);
            } else {
                ra3Var.a0(-1050952562);
                ArrayList arrayList = new ArrayList(ye1.r(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ch5 ch5Var = (ch5) it.next();
                    arrayList.add(p6a.d(R.string.multiple_cards_gesture_assignment, new Object[]{p6a.c(i70.f((j21) ch5Var.U), ra3Var), p6a.c(((pv4) ch5Var.V).W, ra3Var)}, ra3Var));
                }
                strC = df1.O(arrayList, ", ", null, null, null, 62) + "\n" + strC;
                ra3Var.p(false);
            }
            z83Var4 = z83Var;
            z83Var3 = z83Var2;
            ra3Var2 = ra3Var;
            List listL = qz8.l(new sm7(R.string.multiple_cards_gesture_item, -1, x83Var, strC, null, null, 112), new qm7(x83Var2, z4), new tm7(R.string.multiple_cards_compact_title, R.string.multiple_cards_compact_description, z83Var4, z, false), new tm7(R.string.multiple_cards_small_title, R.string.multiple_cards_small_description, z2, false, z3, z83Var3));
            boolean z5 = ((i2 & 7168) == 2048) | ((458752 & i2) == 131072) | ((3670016 & i2) == 1048576);
            Object objO = ra3Var2.O();
            if (z5 || objO == wk1.a) {
                objO = new lq0(z83Var4, z3, z83Var3, 4);
                ra3Var2.k0(objO);
            }
            k58.e(R.string.add_slider_vibration_behaviour, (x83) objO, listL, ra3Var2, 512);
        } else {
            z83Var3 = z83Var2;
            ra3Var2 = ra3Var;
            z83Var4 = z83Var;
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            final z83 z83Var5 = z83Var3;
            final z83 z83Var6 = z83Var4;
            m16VarT.d = new n93(list, z, z2, z3, x83Var, z83Var6, z83Var5, z4, x83Var2, i) { // from class: pw4
                public final /* synthetic */ List U;
                public final /* synthetic */ boolean V;
                public final /* synthetic */ boolean W;
                public final /* synthetic */ boolean X;
                public final /* synthetic */ x83 Y;
                public final /* synthetic */ z83 Z;
                public final /* synthetic */ z83 a0;
                public final /* synthetic */ boolean b0;
                public final /* synthetic */ x83 c0;

                @Override // defpackage.n93
                public final Object k(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iJ = hv9.j(1);
                    p09.a(this.U, this.V, this.W, this.X, this.Y, this.Z, this.a0, this.b0, this.c0, (ra3) obj, iJ);
                    return mm7.a;
                }
            };
        }
    }

    public static final void b(int i, boolean z, z83 z83Var, ra3 ra3Var, int i2) {
        ra3Var.c0(-1242486192);
        int i3 = (ra3Var.d(i) ? 4 : 2) | i2 | (ra3Var.g(z) ? 32 : 16) | (ra3Var.h(z83Var) ? 256 : 128);
        if (ra3Var.R(i3 & 1, (i3 & 147) != 146)) {
            boolean z2 = (i3 & 112) == 32;
            Object objO = ra3Var.O();
            lo8 lo8Var = wk1.a;
            if (z2 || objO == lo8Var) {
                Integer numValueOf = Integer.valueOf(z ? R.drawable.ic_side_card_left : R.drawable.ic_side_card_right);
                Integer numValueOf2 = Integer.valueOf(R.string.multiple_cards_count_one);
                r67 r67Var = r67.U;
                objO = qz8.l(new p67(numValueOf, numValueOf2, null, r67Var, null, null, null, 500), new p67(Integer.valueOf(R.drawable.ic_both_circles), Integer.valueOf(R.string.multiple_cards_count_two), null, r67Var, null, null, null, 500));
                ra3Var.k0(objO);
            }
            List list = (List) objO;
            int iC = xu9.c(i - 1, 0, qz8.i(list));
            int iC2 = xu9.c(1, 0, list.size() - 1);
            boolean z3 = (i3 & 896) == 256;
            Object objO2 = ra3Var.O();
            if (z3 || objO2 == lo8Var) {
                objO2 = new xd4(4, z83Var);
                ra3Var.k0(objO2);
            }
            f(R.string.multiple_cards_count_title, list, iC, iC2, (z83) objO2, ra3Var, 0);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new xi3(i, i2, z83Var, z);
        }
    }

    public static final void c(boolean z, z83 z83Var, ra3 ra3Var, int i) {
        ra3Var.c0(-650261509);
        int i2 = 2;
        int i3 = (ra3Var.g(z) ? 4 : 2) | i | (ra3Var.h(z83Var) ? 32 : 16);
        if (ra3Var.R(i3 & 1, (i3 & 19) != 18)) {
            Object objO = ra3Var.O();
            lo8 lo8Var = wk1.a;
            if (objO == lo8Var) {
                Integer numValueOf = Integer.valueOf(R.drawable.ic_side_card_left);
                Integer numValueOf2 = Integer.valueOf(R.string.multiple_cards_side_left);
                r67 r67Var = r67.U;
                objO = qz8.l(new p67(numValueOf, numValueOf2, null, r67Var, null, null, null, 500), new p67(Integer.valueOf(R.drawable.ic_side_card_right), Integer.valueOf(R.string.multiple_cards_side_right), null, r67Var, null, null, null, 500));
                ra3Var.k0(objO);
            }
            List list = (List) objO;
            int i4 = !z ? 1 : 0;
            boolean z2 = (i3 & 112) == 32;
            Object objO2 = ra3Var.O();
            if (z2 || objO2 == lo8Var) {
                objO2 = new xd4(5, z83Var);
                ra3Var.k0(objO2);
            }
            f(R.string.multiple_cards_side_title, list, i4, 1, (z83) objO2, ra3Var, 3072);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new xo0(i, i2, z83Var, z);
        }
    }

    public static final void d(ls6 ls6Var, z83 z83Var, ra3 ra3Var, int i) {
        ra3Var.c0(-1867523300);
        int i2 = (ra3Var.d(ls6Var.ordinal()) ? 4 : 2) | i | (ra3Var.h(z83Var) ? 32 : 16);
        if (ra3Var.R(i2 & 1, (i2 & 19) != 18)) {
            Object objO = ra3Var.O();
            lo8 lo8Var = wk1.a;
            if (objO == lo8Var) {
                Integer numValueOf = Integer.valueOf(R.drawable.ic_both_circles);
                Integer numValueOf2 = Integer.valueOf(R.string.multiple_cards_mode_circles);
                r67 r67Var = r67.U;
                objO = qz8.l(new p67(numValueOf, numValueOf2, null, r67Var, null, null, null, 500), new p67(Integer.valueOf(R.drawable.ic_side_arcs), Integer.valueOf(R.string.multiple_cards_mode_arcs), null, r67Var, null, null, null, 500));
                ra3Var.k0(objO);
            }
            List list = (List) objO;
            int iOrdinal = ls6Var.ordinal();
            boolean z = (i2 & 112) == 32;
            Object objO2 = ra3Var.O();
            if (z || objO2 == lo8Var) {
                objO2 = new xd4(1, z83Var);
                ra3Var.k0(objO2);
            }
            f(R.string.multiple_cards_mode_title, list, iOrdinal, 0, (z83) objO2, ra3Var, 0);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new ow4(i, ls6Var, z83Var, 0);
        }
    }

    public static final void e(q05 q05Var, bx4 bx4Var, ra3 ra3Var, int i) {
        final bx4 bx4Var2;
        final q05 q05Var2 = q05Var;
        ra3Var.c0(-171253820);
        int i2 = (ra3Var.h(q05Var2) ? 4 : 2) | i | 16;
        if (ra3Var.R(i2 & 1, (i2 & 19) != 18)) {
            ra3Var.W();
            if ((i & 1) == 0 || ra3Var.A()) {
                ju7 ju7VarA = if4.a(ra3Var);
                if (ju7VarA == null) {
                    ev2.r("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    return;
                }
                bx4Var2 = (bx4) fz8.c(m26.a(bx4.class), ju7VarA, o3a.c(iz8.d(ju7VarA), ra3Var), iz8.c(ju7VarA), ra3Var);
            } else {
                ra3Var.U();
                bx4Var2 = bx4Var;
            }
            ra3Var.q();
            final oy4 oy4VarC = a5a.c(bx4Var2.d, ra3Var);
            final oy4 oy4VarC2 = a5a.c(bx4Var2.e, ra3Var);
            final oy4 oy4VarC3 = a5a.c(bx4Var2.f, ra3Var);
            final oy4 oy4VarC4 = a5a.c(bx4Var2.k, ra3Var);
            final oy4 oy4VarC5 = a5a.c(bx4Var2.g, ra3Var);
            final oy4 oy4VarC6 = a5a.c(bx4Var2.h, ra3Var);
            final oy4 oy4VarC7 = a5a.c(bx4Var2.i, ra3Var);
            final oy4 oy4VarC8 = a5a.c(bx4Var2.j, ra3Var);
            final oy4 oy4VarC9 = a5a.c(bx4Var2.l, ra3Var);
            Object objO = ra3Var.O();
            lo8 lo8Var = wk1.a;
            if (objO == lo8Var) {
                objO = a5a.k(Boolean.FALSE);
                ra3Var.k0(objO);
            }
            oy4 oy4Var = (oy4) objO;
            Object objO2 = ra3Var.O();
            if (objO2 == lo8Var) {
                objO2 = f79.j(ra3Var);
                ra3Var.k0(objO2);
            }
            gr1 gr1Var = (gr1) objO2;
            boolean zH = ra3Var.h(gr1Var) | ra3Var.h(bx4Var2);
            Object objO3 = ra3Var.O();
            if (zH || objO3 == lo8Var) {
                objO3 = new e5(22, oy4Var, (Object) gr1Var, (Object) bx4Var2);
                ra3Var.k0(objO3);
            }
            x83 x83Var = (x83) objO3;
            if (((Boolean) oy4Var.getValue()).booleanValue()) {
                ra3Var.a0(599786926);
                zm4 zm4Var = new zm4(Integer.valueOf(R.string.multiple_cards_swipe_replace_description));
                Object objO4 = ra3Var.O();
                if (objO4 == lo8Var) {
                    objO4 = new l84(oy4Var, 8);
                    ra3Var.k0(objO4);
                }
                x83 x83Var2 = (x83) objO4;
                boolean zH2 = ra3Var.h(bx4Var2);
                Object objO5 = ra3Var.O();
                if (zH2 || objO5 == lo8Var) {
                    objO5 = new nz2(23, bx4Var2);
                    ra3Var.k0(objO5);
                }
                a4a.a(zm4Var, x83Var2, (x83) objO5, ra3Var, 48);
                ra3Var.p(false);
            } else {
                x83Var = x83Var;
                ra3Var.a0(600140574);
                ra3Var.p(false);
            }
            q05Var2 = q05Var;
            final x83 x83Var3 = x83Var;
            g69.b(i29.c(-358309364, new o93() { // from class: rw4
                @Override // defpackage.o93
                public final Object h(Object obj, Object obj2, Object obj3) {
                    final ih1 ih1Var = (ih1) obj;
                    ra3 ra3Var2 = (ra3) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    ih1Var.getClass();
                    if ((iIntValue & 6) == 0) {
                        iIntValue |= ra3Var2.f(ih1Var) ? 4 : 2;
                    }
                    if (ra3Var2.R(iIntValue & 1, (iIntValue & 19) != 18)) {
                        iu4 iu4Var = iu4.b;
                        lu4 lu4VarC = nt6.c(iu4Var, 1.0f);
                        int i3 = st6.a;
                        lu4 lu4VarE = nt6.e(lu4VarC, 56.0f);
                        f96 f96VarA = e96.a(i18.a, ro3.f0, ra3Var2, 48);
                        int iHashCode = Long.hashCode(ra3Var2.T);
                        qk5 qk5VarL = ra3Var2.l();
                        lu4 lu4VarD = x29.d(ra3Var2, lu4VarE);
                        qk1.h.getClass();
                        ra3Var2.e0();
                        if (ra3Var2.S) {
                            ra3Var2.k(u64.M0);
                        } else {
                            ra3Var2.n0();
                        }
                        t58.e(m7a.a0, ra3Var2, f96VarA);
                        t58.e(m7a.Z, ra3Var2, qk5VarL);
                        t58.e(m7a.b0, ra3Var2, Integer.valueOf(iHashCode));
                        t58.d(ra3Var2);
                        t58.e(m7a.Y, ra3Var2, lu4VarD);
                        lu4 lu4VarF = j33.f(ze9.m(iu4Var, 24.0f, 0.0f, 0.0f, 0.0f, 14));
                        final q05 q05Var3 = q05Var2;
                        boolean zH3 = ra3Var2.h(q05Var3);
                        Object objO6 = ra3Var2.O();
                        if (zH3 || objO6 == wk1.a) {
                            objO6 = new ak4(q05Var3, 6);
                            ra3Var2.k0(objO6);
                        }
                        kk8.a(lu4VarF, R.drawable.ic_arrow_back, (x83) objO6, ra3Var2, 0);
                        lu4 lu4VarP = nt6.p(ze9.m(nt6.b(nt6.c(iu4Var, 1.0f).c(new k74(1.0f, true)), 1.0f), 20.0f, 0.0f, 16.0f, 0.0f, 10), 2);
                        String strC = p6a.c(R.string.dynamic_cards_multiple_title, ra3Var2);
                        i07 i07Var = jn4.a;
                        nc7.b(strC, lu4VarP, ((hn4) ra3Var2.j(i07Var)).a.q, null, 0L, n63.d0, null, 0L, null, 0L, 2, false, 2, 0, ((hn4) ra3Var2.j(i07Var)).b.g, ra3Var2, 1572864, 24960, 110520);
                        ra3Var2.p(true);
                        final Boolean bool = (Boolean) oy4VarC.getValue();
                        boolean z = bool != null;
                        final x83 x83Var4 = x83Var3;
                        final bx4 bx4Var3 = bx4Var2;
                        final qz6 qz6Var = oy4VarC2;
                        final qz6 qz6Var2 = oy4VarC3;
                        final qz6 qz6Var3 = oy4VarC6;
                        final qz6 qz6Var4 = oy4VarC7;
                        final qz6 qz6Var5 = oy4VarC4;
                        final qz6 qz6Var6 = oy4VarC5;
                        final qz6 qz6Var7 = oy4VarC8;
                        final qz6 qz6Var8 = oy4VarC9;
                        i69.a(z, 0, i29.c(1309058394, new n93() { // from class: sw4
                            @Override // defpackage.n93
                            public final Object k(Object obj4, Object obj5) {
                                ra3 ra3Var3 = (ra3) obj4;
                                int iIntValue2 = ((Integer) obj5).intValue();
                                boolean zR = ra3Var3.R(iIntValue2 & 1, (iIntValue2 & 3) != 2);
                                mm7 mm7Var = mm7.a;
                                if (!zR) {
                                    ra3Var3.U();
                                    return mm7Var;
                                }
                                final Boolean bool2 = bool;
                                if (bool2 == null) {
                                    return mm7Var;
                                }
                                lu4 lu4VarO = x79.o(nt6.c, st6.d / 2.0f);
                                wf5 wf5VarD = ze9.d(0.0f, 0.0f, 0.0f, x79.h(ra3Var3) + 22.0f, 7);
                                boolean zF = ra3Var3.f(bool2);
                                final bx4 bx4Var4 = bx4Var3;
                                boolean zH4 = zF | ra3Var3.h(bx4Var4);
                                final qz6 qz6Var9 = qz6Var;
                                boolean zF2 = zH4 | ra3Var3.f(qz6Var9);
                                final ih1 ih1Var2 = ih1Var;
                                boolean zF3 = zF2 | ra3Var3.f(ih1Var2);
                                final qz6 qz6Var10 = qz6Var2;
                                boolean zF4 = zF3 | ra3Var3.f(qz6Var10);
                                final qz6 qz6Var11 = qz6Var3;
                                boolean zF5 = zF4 | ra3Var3.f(qz6Var11);
                                final qz6 qz6Var12 = qz6Var4;
                                boolean zF6 = zF5 | ra3Var3.f(qz6Var12);
                                final qz6 qz6Var13 = qz6Var5;
                                boolean zF7 = zF6 | ra3Var3.f(qz6Var13);
                                final qz6 qz6Var14 = qz6Var6;
                                boolean zF8 = zF7 | ra3Var3.f(qz6Var14);
                                final qz6 qz6Var15 = qz6Var7;
                                boolean zF9 = zF8 | ra3Var3.f(qz6Var15);
                                final q05 q05Var4 = q05Var3;
                                boolean zH5 = zF9 | ra3Var3.h(q05Var4);
                                final qz6 qz6Var16 = qz6Var8;
                                boolean zF10 = zH5 | ra3Var3.f(qz6Var16);
                                final x83 x83Var5 = x83Var4;
                                boolean zF11 = zF10 | ra3Var3.f(x83Var5);
                                Object objO7 = ra3Var3.O();
                                if (zF11 || objO7 == wk1.a) {
                                    z83 z83Var = new z83() { // from class: tw4
                                        @Override // defpackage.z83
                                        public final Object n(Object obj6) {
                                            j94 j94Var = (j94) obj6;
                                            j94Var.getClass();
                                            Boolean bool3 = bool2;
                                            bx4 bx4Var5 = bx4Var4;
                                            j94.g(j94Var, "enabled", new ij1(2050531951, true, new d71(25, bool3, bx4Var5)), 2);
                                            qz6 qz6Var17 = qz6Var9;
                                            j94.g(j94Var, "mode", new ij1(2068926310, true, new d71(26, bx4Var5, qz6Var17)), 2);
                                            j94.g(j94Var, "circles", new ij1(1590963111, true, new g7(ih1Var2, qz6Var17, bx4Var5, qz6Var10, qz6Var11, qz6Var12, 8)), 2);
                                            j94.g(j94Var, "behaviour", new ij1(1112999912, true, new kl2(q05Var4, bx4Var5, x83Var5, qz6Var13, qz6Var14, qz6Var15, qz6Var17, qz6Var16)), 2);
                                            return mm7.a;
                                        }
                                    };
                                    ra3Var3.k0(z83Var);
                                    objO7 = z83Var;
                                }
                                s8a.a(lu4VarO, null, wf5VarD, null, null, null, false, null, (z83) objO7, ra3Var3, 0, 506);
                                return mm7Var;
                            }
                        }, ra3Var2), ra3Var2, 384);
                    } else {
                        ra3Var2.U();
                    }
                    return mm7.a;
                }
            }, ra3Var), ra3Var, 6);
        } else {
            ra3Var.U();
            bx4Var2 = bx4Var;
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new ow4(i, q05Var2, bx4Var2, 2);
        }
    }

    public static final void f(int i, List list, int i2, int i3, z83 z83Var, ra3 ra3Var, int i4) {
        boolean z;
        ra3Var.c0(-953089226);
        int i5 = (ra3Var.d(i) ? 4 : 2) | i4 | (ra3Var.f(list) ? 32 : 16) | (ra3Var.d(i2) ? 256 : 128);
        if ((i4 & 3072) == 0) {
            i5 |= ra3Var.d(i3) ? 2048 : 1024;
        }
        int i6 = i5 | (ra3Var.h(z83Var) ? 16384 : 8192);
        if (ra3Var.R(i6 & 1, (i6 & 9363) != 9362)) {
            iu4 iu4Var = iu4.b;
            lu4 lu4VarP = nt6.p(nt6.c(iu4Var, 1.0f), 3);
            hh1 hh1VarA = gh1.a(i18.c, ro3.h0, ra3Var, 0);
            int iHashCode = Long.hashCode(ra3Var.T);
            qk5 qk5VarL = ra3Var.l();
            lu4 lu4VarD = x29.d(ra3Var, lu4VarP);
            qk1.h.getClass();
            ra3Var.e0();
            if (ra3Var.S) {
                ra3Var.k(u64.M0);
            } else {
                ra3Var.n0();
            }
            t58.e(m7a.a0, ra3Var, hh1VarA);
            t58.e(m7a.Z, ra3Var, qk5VarL);
            t58.e(m7a.b0, ra3Var, Integer.valueOf(iHashCode));
            t58.d(ra3Var);
            t58.e(m7a.Y, ra3Var, lu4VarD);
            lu4 lu4VarM = ze9.m(iu4Var, 0.0f, 22.0f, 0.0f, 0.0f, 13);
            boolean z2 = i2 != i3;
            int i7 = i6 & 57344;
            boolean z3 = ((i6 & 7168) == 2048) | (i7 == 16384);
            Object objO = ra3Var.O();
            lo8 lo8Var = wk1.a;
            if (z3 || objO == lo8Var) {
                z = false;
                objO = new qw4(i3, 0, z83Var);
                ra3Var.k0(objO);
            } else {
                z = false;
            }
            wf7.a(lu4VarM, i, hi0.q(z2, R.string.edit_screen_btn_reset, (x83) objO, z), null, null, ra3Var, (i6 << 3) & 112, 24);
            ra3Var.Y(-1742368128, list);
            lu4 lu4VarC = nt6.c(ze9.l(iu4Var, 16.0f, 14.0f, 16.0f, 0.0f), 1.0f);
            int i8 = st6.a;
            lu4 lu4VarE = nt6.e(lu4VarC, 56.0f);
            ra4 ra4VarC = s7a.c(1, ra3Var, false);
            boolean z4 = i7 == 16384;
            Object objO2 = ra3Var.O();
            if (z4 || objO2 == lo8Var) {
                objO2 = new xd4(3, z83Var);
                ra3Var.k0(objO2);
            }
            gt9.b(lu4VarE, list, i2, ra4VarC, false, false, false, (z83) objO2, ra3Var, i6 & 1008, 112);
            ra3Var.p(false);
            ra3Var.p(true);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new wd4(i, list, i2, i3, z83Var, i4);
        }
    }

    public static final void g(ks6 ks6Var, z83 z83Var, ra3 ra3Var, int i) {
        ra3Var.c0(-168622113);
        int i2 = (ra3Var.d(ks6Var.ordinal()) ? 4 : 2) | i | (ra3Var.h(z83Var) ? 32 : 16);
        if (ra3Var.R(i2 & 1, (i2 & 19) != 18)) {
            Object objO = ra3Var.O();
            lo8 lo8Var = wk1.a;
            if (objO == lo8Var) {
                Integer numValueOf = Integer.valueOf(R.drawable.ic_switch_main_multiple);
                Integer numValueOf2 = Integer.valueOf(R.string.multiple_cards_tap_swap);
                r67 r67Var = r67.U;
                objO = qz8.l(new p67(numValueOf, numValueOf2, null, r67Var, null, null, null, 500), new p67(Integer.valueOf(R.drawable.ic_side_card_open), Integer.valueOf(R.string.multiple_cards_tap_open), null, r67Var, null, null, null, 500));
                ra3Var.k0(objO);
            }
            List list = (List) objO;
            int iOrdinal = ks6Var.ordinal();
            boolean z = (i2 & 112) == 32;
            Object objO2 = ra3Var.O();
            if (z || objO2 == lo8Var) {
                objO2 = new xd4(2, z83Var);
                ra3Var.k0(objO2);
            }
            f(R.string.multiple_cards_tap_title, list, iOrdinal, 0, (z83) objO2, ra3Var, 0);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new ow4(i, ks6Var, z83Var, 1);
        }
    }

    public static final kt3 h() {
        kt3 kt3Var = c;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.ColorLens", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarI = j33.i(12.0f, 3.0f);
        bj5VarI.e(-4.97f, 0.0f, -9.0f, 4.03f, -9.0f, 9.0f);
        bj5VarI.m(4.03f, 9.0f, 9.0f, 9.0f);
        bj5VarI.e(0.83f, 0.0f, 1.5f, -0.67f, 1.5f, -1.5f);
        bj5VarI.e(0.0f, -0.39f, -0.15f, -0.74f, -0.39f, -1.01f);
        bj5VarI.e(-0.23f, -0.26f, -0.38f, -0.61f, -0.38f, -0.99f);
        bj5VarI.e(0.0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f);
        bj5VarI.h(16.0f, 16.0f);
        bj5VarI.e(2.76f, 0.0f, 5.0f, -2.24f, 5.0f, -5.0f);
        bj5VarI.e(0.0f, -4.42f, -4.03f, -8.0f, -9.0f, -8.0f);
        bj5VarI.c();
        bj5VarI.j(6.5f, 12.0f);
        bj5VarI.e(-0.83f, 0.0f, -1.5f, -0.67f, -1.5f, -1.5f);
        bj5VarI.l(5.67f, 9.0f, 6.5f, 9.0f);
        bj5VarI.l(8.0f, 9.67f, 8.0f, 10.5f);
        bj5VarI.l(7.33f, 12.0f, 6.5f, 12.0f);
        bj5VarI.c();
        bj5VarI.j(9.5f, 8.0f);
        bj5VarI.d(8.67f, 8.0f, 8.0f, 7.33f, 8.0f, 6.5f);
        bj5VarI.l(8.67f, 5.0f, 9.5f, 5.0f);
        bj5VarI.m(1.5f, 0.67f, 1.5f, 1.5f);
        bj5VarI.l(10.33f, 8.0f, 9.5f, 8.0f);
        bj5VarI.c();
        bj5VarI.j(14.5f, 8.0f);
        bj5VarI.e(-0.83f, 0.0f, -1.5f, -0.67f, -1.5f, -1.5f);
        bj5VarI.l(13.67f, 5.0f, 14.5f, 5.0f);
        bj5VarI.m(1.5f, 0.67f, 1.5f, 1.5f);
        bj5VarI.l(15.33f, 8.0f, 14.5f, 8.0f);
        bj5VarI.c();
        bj5VarI.j(17.5f, 12.0f);
        bj5VarI.e(-0.83f, 0.0f, -1.5f, -0.67f, -1.5f, -1.5f);
        bj5VarI.l(16.67f, 9.0f, 17.5f, 9.0f);
        bj5VarI.m(1.5f, 0.67f, 1.5f, 1.5f);
        bj5VarI.m(-0.67f, 1.5f, -1.5f, 1.5f);
        bj5VarI.c();
        jt3.a(jt3Var, bj5VarI.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        c = kt3VarB;
        return kt3VarB;
    }

    public static final tu7 i(View view) {
        tu7 tu7Var;
        Object tag = view.getTag(R.id.coil3_request_manager);
        tu7 tu7Var2 = tag instanceof tu7 ? (tu7) tag : null;
        if (tu7Var2 != null) {
            return tu7Var2;
        }
        synchronized (view) {
            try {
                Object tag2 = view.getTag(R.id.coil3_request_manager);
                tu7Var = tag2 instanceof tu7 ? (tu7) tag2 : null;
                if (tu7Var == null) {
                    tu7Var = new tu7();
                    view.addOnAttachStateChangeListener(tu7Var);
                    view.setTag(R.id.coil3_request_manager, tu7Var);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return tu7Var;
    }
}
