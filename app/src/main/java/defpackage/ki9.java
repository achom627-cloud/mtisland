package defpackage;

import android.appwidget.AppWidgetProviderInfo;
import android.content.Context;
import com.pryshedko.mtisland.R;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ki9 {
    public static final byte[] a = {112, 114, 111, 0};
    public static final byte[] b = {112, 114, 109, 0};
    public static kt3 c;

    public static final void a(tn2 tn2Var, q05 q05Var, ra3 ra3Var, int i) {
        final tn2 tn2Var2;
        int i2;
        vr4 vr4Var;
        mt0 mt0Var;
        bx2 bx2Var;
        ra3Var.c0(-1394716674);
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
                    tn2Var2 = (tn2) fz8.c(m26.a(tn2.class), ju7VarA, o3a.c(iz8.d(ju7VarA), ra3Var), iz8.c(ju7VarA), ra3Var);
                }
            } else {
                ra3Var.U();
                i2 = i3 & (-15);
                tn2Var2 = tn2Var;
            }
            ra3Var.q();
            xl4.b(tn2Var2.d, q05Var, ra3Var, i2 & 112);
            final sd6 sd6Var = (sd6) ra3Var.j(xq7.d);
            final oy4 oy4VarC = a5a.c(tn2Var2.f, ra3Var);
            oy4 oy4VarC2 = a5a.c(tn2Var2.e, ra3Var);
            vd6 vd6Var = (vd6) oy4VarC2.getValue();
            final qz6 qz6VarC = wj.c(vd6Var != null ? vd6Var.h : 0, null, ra3Var, 14);
            vd6 vd6Var2 = (vd6) oy4VarC2.getValue();
            final qz6 qz6VarC2 = wj.c(vd6Var2 != null ? vd6Var2.i : 0, null, ra3Var, 14);
            vd6 vd6Var3 = (vd6) oy4VarC2.getValue();
            final qz6 qz6VarC3 = wj.c(vd6Var3 != null ? vd6Var3.f : 0, null, ra3Var, 14);
            vd6 vd6Var4 = (vd6) oy4VarC2.getValue();
            final qz6 qz6VarC4 = wj.c(vd6Var4 != null ? vd6Var4.g : 0, null, ra3Var, 14);
            vd6 vd6Var5 = (vd6) oy4VarC2.getValue();
            final Boolean boolValueOf = vd6Var5 != null ? Boolean.valueOf(vd6Var5.l) : null;
            vd6 vd6Var6 = (vd6) oy4VarC2.getValue();
            final qz6 qz6VarC5 = wj.c(vd6Var6 != null ? vd6Var6.m : 0, null, ra3Var, 14);
            vd6 vd6Var7 = (vd6) oy4VarC2.getValue();
            if (vd6Var7 == null || (vr4Var = vd6Var7.n) == null) {
                vr4Var = vr4.U;
            }
            final vr4 vr4Var2 = vr4Var;
            vd6 vd6Var8 = (vd6) oy4VarC2.getValue();
            if (vd6Var8 == null || (mt0Var = vd6Var8.r) == null) {
                mt0Var = mt0.U;
            }
            final mt0 mt0Var2 = mt0Var;
            vd6 vd6Var9 = (vd6) oy4VarC2.getValue();
            if (vd6Var9 == null || (bx2Var = vd6Var9.s) == null) {
                bx2Var = bx2.U;
            }
            final bx2 bx2Var2 = bx2Var;
            float f = sd6Var.e;
            vd6 vd6Var10 = (vd6) oy4VarC2.getValue();
            final float f2 = f - (vd6Var10 != null ? vd6Var10.h : 0.0f);
            float f3 = sd6Var.g;
            final float f4 = f3 * 2.0f;
            final float f5 = f3 / 5.0f;
            final float f6 = sd6Var.e / 3.0f;
            final float f7 = f3 * 2.2f;
            g69.a(i29.c(-1676085476, new o93() { // from class: mn2
                @Override // defpackage.o93
                public final Object h(Object obj, Object obj2, Object obj3) {
                    ra3 ra3Var2 = (ra3) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    ((s70) obj).getClass();
                    int i4 = 1;
                    if (ra3Var2.R(iIntValue & 1, (iIntValue & 17) != 16)) {
                        hh1 hh1VarA = gh1.a(i18.c, ro3.h0, ra3Var2, 0);
                        int iHashCode = Long.hashCode(ra3Var2.T);
                        qk5 qk5VarL = ra3Var2.l();
                        iu4 iu4Var = iu4.b;
                        lu4 lu4VarD = x29.d(ra3Var2, iu4Var);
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
                        t58.e(xj1Var, ra3Var2, hh1VarA);
                        xj1 xj1Var2 = m7a.Z;
                        t58.e(xj1Var2, ra3Var2, qk5VarL);
                        Integer numValueOf = Integer.valueOf(iHashCode);
                        xj1 xj1Var3 = m7a.b0;
                        t58.e(xj1Var3, ra3Var2, numValueOf);
                        t58.d(ra3Var2);
                        xj1 xj1Var4 = m7a.Y;
                        t58.e(xj1Var4, ra3Var2, lu4VarD);
                        int i5 = st6.a;
                        lu4 lu4VarE = nt6.e(iu4Var, 56.0f);
                        f96 f96VarA = e96.a(i18.a, ro3.f0, ra3Var2, 48);
                        int iHashCode2 = Long.hashCode(ra3Var2.T);
                        qk5 qk5VarL2 = ra3Var2.l();
                        lu4 lu4VarD2 = x29.d(ra3Var2, lu4VarE);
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
                        boolean zBooleanValue = ((Boolean) oy4VarC.getValue()).booleanValue();
                        final tn2 tn2Var3 = tn2Var2;
                        lo8 lo8Var = wk1.a;
                        if (zBooleanValue) {
                            ra3Var2.a0(-1652472928);
                            lu4 lu4VarF = j33.f(ze9.m(iu4Var, 24.0f, 0.0f, 0.0f, 0.0f, 14));
                            boolean zH = ra3Var2.h(tn2Var3);
                            Object objO = ra3Var2.O();
                            if (zH || objO == lo8Var) {
                                objO = new pn2(tn2Var3, i4);
                                ra3Var2.k0(objO);
                            }
                            kk8.a(lu4VarF, R.drawable.ic_arrow_back, (x83) objO, ra3Var2, 0);
                            ra3Var2.p(false);
                        } else {
                            ra3Var2.a0(313294668);
                            ra3Var2.p(false);
                        }
                        lu4 lu4VarP = nt6.p(ze9.m(nt6.e(nt6.c(iu4Var, 1.0f), 56.0f), 20.0f, 0.0f, 0.0f, 0.0f, 14), 2);
                        String strC = p6a.c(R.string.settings_capsule_debugging_title, ra3Var2);
                        i07 i07Var = jn4.a;
                        nc7.b(strC, lu4VarP, ((hn4) ra3Var2.j(i07Var)).a.q, null, 0L, n63.d0, null, 0L, null, 0L, 0, false, 0, 0, ((hn4) ra3Var2.j(i07Var)).b.g, ra3Var2, 1572864, 0, 131000);
                        ra3Var2.p(true);
                        lu4 lu4VarE2 = x79.e(nt6.c, 14.0f, 0.0f, 0.0f, ra3Var2, 14);
                        wf5 wf5VarD = ze9.d(0.0f, 0.0f, 0.0f, 98.0f + sd6Var.j, 7);
                        final qz6 qz6Var = qz6VarC3;
                        boolean zF = ra3Var2.f(qz6Var);
                        final float f8 = f2;
                        boolean zC = zF | ra3Var2.c(f8) | ra3Var2.h(tn2Var3);
                        final qz6 qz6Var2 = qz6VarC4;
                        boolean zF2 = zC | ra3Var2.f(qz6Var2);
                        final float f9 = f4;
                        boolean zC2 = zF2 | ra3Var2.c(f9);
                        final qz6 qz6Var3 = qz6VarC;
                        boolean zF3 = zC2 | ra3Var2.f(qz6Var3);
                        final float f10 = f5;
                        boolean zC3 = zF3 | ra3Var2.c(f10);
                        final float f11 = f6;
                        boolean zC4 = zC3 | ra3Var2.c(f11);
                        final qz6 qz6Var4 = qz6VarC2;
                        boolean zF4 = zC4 | ra3Var2.f(qz6Var4);
                        final float f12 = f5;
                        boolean zC5 = zF4 | ra3Var2.c(f12);
                        final float f13 = f7;
                        boolean zC6 = zC5 | ra3Var2.c(f13);
                        final vr4 vr4Var3 = vr4Var2;
                        boolean zD = ra3Var2.d(vr4Var3.ordinal()) | zC6;
                        final mt0 mt0Var3 = mt0Var2;
                        boolean zD2 = zD | ra3Var2.d(mt0Var3.ordinal());
                        final bx2 bx2Var3 = bx2Var2;
                        boolean zD3 = zD2 | ra3Var2.d(bx2Var3.ordinal());
                        final Boolean bool = boolValueOf;
                        boolean zF5 = zD3 | ra3Var2.f(bool);
                        final qz6 qz6Var5 = qz6VarC5;
                        boolean zF6 = zF5 | ra3Var2.f(qz6Var5);
                        Object objO2 = ra3Var2.O();
                        if (zF6 || objO2 == lo8Var) {
                            z83 z83Var = new z83() { // from class: qn2
                                @Override // defpackage.z83
                                public final Object n(Object obj4) {
                                    j94 j94Var = (j94) obj4;
                                    j94Var.getClass();
                                    qz6 qz6Var6 = qz6Var;
                                    float f14 = f8;
                                    final tn2 tn2Var4 = tn2Var3;
                                    j94.g(j94Var, null, new ij1(509324007, true, new rn2(qz6Var6, f14, tn2Var4, 0)), 3);
                                    j94.g(j94Var, null, new ij1(1591922846, true, new rn2(qz6Var2, f9, tn2Var4, 1)), 3);
                                    final int i6 = 1;
                                    final qz6 qz6Var7 = qz6Var3;
                                    final float f15 = f10;
                                    final float f16 = f11;
                                    j94.g(j94Var, null, new ij1(1004460575, true, new o93() { // from class: nn2
                                        @Override // defpackage.o93
                                        public final Object h(Object obj5, Object obj6, Object obj7) {
                                            int i7 = i6;
                                            mm7 mm7Var = mm7.a;
                                            iu4 iu4Var2 = iu4.b;
                                            lo8 lo8Var2 = wk1.a;
                                            tn2 tn2Var5 = tn2Var4;
                                            qz6 qz6Var8 = qz6Var7;
                                            int i8 = 3;
                                            switch (i7) {
                                                case 0:
                                                    ra3 ra3Var3 = (ra3) obj6;
                                                    int iIntValue2 = ((Integer) obj7).intValue();
                                                    ((q74) obj5).getClass();
                                                    if (!ra3Var3.R(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                                                        ra3Var3.U();
                                                    } else {
                                                        lu4 lu4VarP2 = nt6.p(nt6.c(iu4Var2, 1.0f), 3);
                                                        float fIntValue = ((Number) qz6Var8.getValue()).intValue();
                                                        boolean zH2 = ra3Var3.h(tn2Var5);
                                                        Object objO3 = ra3Var3.O();
                                                        if (zH2 || objO3 == lo8Var2) {
                                                            objO3 = new on2(tn2Var5, 7);
                                                            ra3Var3.k0(objO3);
                                                        }
                                                        z83 z83Var2 = (z83) objO3;
                                                        Object objO4 = ra3Var3.O();
                                                        if (objO4 == lo8Var2) {
                                                            objO4 = new gg1(2);
                                                            ra3Var3.k0(objO4);
                                                        }
                                                        q4a.b(lu4VarP2, R.string.profile_settings_card_radius, R.drawable.ic_collapse_vertical, R.drawable.ic_expand_vertical, fIntValue, f15, f16, R.string.edit_screen_btn_reset, false, z83Var2, (x83) objO4, ra3Var3, 100663302, 6);
                                                    }
                                                    break;
                                                case 1:
                                                    ra3 ra3Var4 = (ra3) obj6;
                                                    int iIntValue3 = ((Integer) obj7).intValue();
                                                    ((q74) obj5).getClass();
                                                    if (!ra3Var4.R(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                                                        ra3Var4.U();
                                                    } else {
                                                        lu4 lu4VarP3 = nt6.p(nt6.c(iu4Var2, 1.0f), 3);
                                                        float fIntValue2 = ((Number) qz6Var8.getValue()).intValue();
                                                        boolean zH3 = ra3Var4.h(tn2Var5);
                                                        Object objO5 = ra3Var4.O();
                                                        if (zH3 || objO5 == lo8Var2) {
                                                            objO5 = new on2(tn2Var5, 5);
                                                            ra3Var4.k0(objO5);
                                                        }
                                                        z83 z83Var3 = (z83) objO5;
                                                        Object objO6 = ra3Var4.O();
                                                        if (objO6 == lo8Var2) {
                                                            objO6 = new gg1(2);
                                                            ra3Var4.k0(objO6);
                                                        }
                                                        q4a.b(lu4VarP3, R.string.edit_screen_width, R.drawable.ic_collapse_horizontal, R.drawable.ic_expand_horizontal, fIntValue2, f15, f16, R.string.edit_screen_btn_reset, false, z83Var3, (x83) objO6, ra3Var4, 100663302, 6);
                                                    }
                                                    break;
                                                default:
                                                    ra3 ra3Var5 = (ra3) obj6;
                                                    int iIntValue4 = ((Integer) obj7).intValue();
                                                    ((q74) obj5).getClass();
                                                    if (!ra3Var5.R(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                                                        ra3Var5.U();
                                                    } else {
                                                        lu4 lu4VarP4 = nt6.p(nt6.c(iu4Var2, 1.0f), 3);
                                                        float fIntValue3 = ((Number) qz6Var8.getValue()).intValue();
                                                        boolean zH4 = ra3Var5.h(tn2Var5);
                                                        Object objO7 = ra3Var5.O();
                                                        if (zH4 || objO7 == lo8Var2) {
                                                            objO7 = new on2(tn2Var5, i8);
                                                            ra3Var5.k0(objO7);
                                                        }
                                                        z83 z83Var4 = (z83) objO7;
                                                        Object objO8 = ra3Var5.O();
                                                        if (objO8 == lo8Var2) {
                                                            objO8 = new gg1(2);
                                                            ra3Var5.k0(objO8);
                                                        }
                                                        q4a.b(lu4VarP4, R.string.edit_screen_height, R.drawable.ic_collapse_vertical, R.drawable.ic_expand_vertical, fIntValue3, f15, f16, R.string.edit_screen_btn_reset, false, z83Var4, (x83) objO8, ra3Var5, 100663302, 6);
                                                    }
                                                    break;
                                            }
                                            return mm7Var;
                                        }
                                    }), 3);
                                    final int i7 = 2;
                                    final qz6 qz6Var8 = qz6Var4;
                                    final float f17 = f12;
                                    final float f18 = f13;
                                    j94.g(j94Var, null, new ij1(416998304, true, new o93() { // from class: nn2
                                        @Override // defpackage.o93
                                        public final Object h(Object obj5, Object obj6, Object obj7) {
                                            int i8 = i7;
                                            mm7 mm7Var = mm7.a;
                                            iu4 iu4Var2 = iu4.b;
                                            lo8 lo8Var2 = wk1.a;
                                            tn2 tn2Var5 = tn2Var4;
                                            qz6 qz6Var9 = qz6Var8;
                                            int i9 = 3;
                                            switch (i8) {
                                                case 0:
                                                    ra3 ra3Var3 = (ra3) obj6;
                                                    int iIntValue2 = ((Integer) obj7).intValue();
                                                    ((q74) obj5).getClass();
                                                    if (!ra3Var3.R(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                                                        ra3Var3.U();
                                                    } else {
                                                        lu4 lu4VarP2 = nt6.p(nt6.c(iu4Var2, 1.0f), 3);
                                                        float fIntValue = ((Number) qz6Var9.getValue()).intValue();
                                                        boolean zH2 = ra3Var3.h(tn2Var5);
                                                        Object objO3 = ra3Var3.O();
                                                        if (zH2 || objO3 == lo8Var2) {
                                                            objO3 = new on2(tn2Var5, 7);
                                                            ra3Var3.k0(objO3);
                                                        }
                                                        z83 z83Var2 = (z83) objO3;
                                                        Object objO4 = ra3Var3.O();
                                                        if (objO4 == lo8Var2) {
                                                            objO4 = new gg1(2);
                                                            ra3Var3.k0(objO4);
                                                        }
                                                        q4a.b(lu4VarP2, R.string.profile_settings_card_radius, R.drawable.ic_collapse_vertical, R.drawable.ic_expand_vertical, fIntValue, f17, f18, R.string.edit_screen_btn_reset, false, z83Var2, (x83) objO4, ra3Var3, 100663302, 6);
                                                    }
                                                    break;
                                                case 1:
                                                    ra3 ra3Var4 = (ra3) obj6;
                                                    int iIntValue3 = ((Integer) obj7).intValue();
                                                    ((q74) obj5).getClass();
                                                    if (!ra3Var4.R(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                                                        ra3Var4.U();
                                                    } else {
                                                        lu4 lu4VarP3 = nt6.p(nt6.c(iu4Var2, 1.0f), 3);
                                                        float fIntValue2 = ((Number) qz6Var9.getValue()).intValue();
                                                        boolean zH3 = ra3Var4.h(tn2Var5);
                                                        Object objO5 = ra3Var4.O();
                                                        if (zH3 || objO5 == lo8Var2) {
                                                            objO5 = new on2(tn2Var5, 5);
                                                            ra3Var4.k0(objO5);
                                                        }
                                                        z83 z83Var3 = (z83) objO5;
                                                        Object objO6 = ra3Var4.O();
                                                        if (objO6 == lo8Var2) {
                                                            objO6 = new gg1(2);
                                                            ra3Var4.k0(objO6);
                                                        }
                                                        q4a.b(lu4VarP3, R.string.edit_screen_width, R.drawable.ic_collapse_horizontal, R.drawable.ic_expand_horizontal, fIntValue2, f17, f18, R.string.edit_screen_btn_reset, false, z83Var3, (x83) objO6, ra3Var4, 100663302, 6);
                                                    }
                                                    break;
                                                default:
                                                    ra3 ra3Var5 = (ra3) obj6;
                                                    int iIntValue4 = ((Integer) obj7).intValue();
                                                    ((q74) obj5).getClass();
                                                    if (!ra3Var5.R(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                                                        ra3Var5.U();
                                                    } else {
                                                        lu4 lu4VarP4 = nt6.p(nt6.c(iu4Var2, 1.0f), 3);
                                                        float fIntValue3 = ((Number) qz6Var9.getValue()).intValue();
                                                        boolean zH4 = ra3Var5.h(tn2Var5);
                                                        Object objO7 = ra3Var5.O();
                                                        if (zH4 || objO7 == lo8Var2) {
                                                            objO7 = new on2(tn2Var5, i9);
                                                            ra3Var5.k0(objO7);
                                                        }
                                                        z83 z83Var4 = (z83) objO7;
                                                        Object objO8 = ra3Var5.O();
                                                        if (objO8 == lo8Var2) {
                                                            objO8 = new gg1(2);
                                                            ra3Var5.k0(objO8);
                                                        }
                                                        q4a.b(lu4VarP4, R.string.edit_screen_height, R.drawable.ic_collapse_vertical, R.drawable.ic_expand_vertical, fIntValue3, f17, f18, R.string.edit_screen_btn_reset, false, z83Var4, (x83) objO8, ra3Var5, 100663302, 6);
                                                    }
                                                    break;
                                            }
                                            return mm7Var;
                                        }
                                    }), 3);
                                    j94.g(j94Var, null, new ij1(-170463967, true, new d71(19, vr4Var3, tn2Var4)), 3);
                                    j94.g(j94Var, null, new ij1(-757926238, true, new d71(20, mt0Var3, tn2Var4)), 3);
                                    j94.g(j94Var, null, new ij1(-1345388509, true, new d71(17, bx2Var3, tn2Var4)), 3);
                                    j94.g(j94Var, null, new ij1(-1932850780, true, new d71(18, bool, tn2Var4)), 3);
                                    final int i8 = 0;
                                    final qz6 qz6Var9 = qz6Var5;
                                    j94.g(j94Var, null, new ij1(1774654245, true, new o93() { // from class: nn2
                                        @Override // defpackage.o93
                                        public final Object h(Object obj5, Object obj6, Object obj7) {
                                            int i9 = i8;
                                            mm7 mm7Var = mm7.a;
                                            iu4 iu4Var2 = iu4.b;
                                            lo8 lo8Var2 = wk1.a;
                                            tn2 tn2Var5 = tn2Var4;
                                            qz6 qz6Var10 = qz6Var9;
                                            int i10 = 3;
                                            switch (i9) {
                                                case 0:
                                                    ra3 ra3Var3 = (ra3) obj6;
                                                    int iIntValue2 = ((Integer) obj7).intValue();
                                                    ((q74) obj5).getClass();
                                                    if (!ra3Var3.R(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                                                        ra3Var3.U();
                                                    } else {
                                                        lu4 lu4VarP2 = nt6.p(nt6.c(iu4Var2, 1.0f), 3);
                                                        float fIntValue = ((Number) qz6Var10.getValue()).intValue();
                                                        boolean zH2 = ra3Var3.h(tn2Var5);
                                                        Object objO3 = ra3Var3.O();
                                                        if (zH2 || objO3 == lo8Var2) {
                                                            objO3 = new on2(tn2Var5, 7);
                                                            ra3Var3.k0(objO3);
                                                        }
                                                        z83 z83Var2 = (z83) objO3;
                                                        Object objO4 = ra3Var3.O();
                                                        if (objO4 == lo8Var2) {
                                                            objO4 = new gg1(2);
                                                            ra3Var3.k0(objO4);
                                                        }
                                                        q4a.b(lu4VarP2, R.string.profile_settings_card_radius, R.drawable.ic_collapse_vertical, R.drawable.ic_expand_vertical, fIntValue, f17, f18, R.string.edit_screen_btn_reset, false, z83Var2, (x83) objO4, ra3Var3, 100663302, 6);
                                                    }
                                                    break;
                                                case 1:
                                                    ra3 ra3Var4 = (ra3) obj6;
                                                    int iIntValue3 = ((Integer) obj7).intValue();
                                                    ((q74) obj5).getClass();
                                                    if (!ra3Var4.R(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                                                        ra3Var4.U();
                                                    } else {
                                                        lu4 lu4VarP3 = nt6.p(nt6.c(iu4Var2, 1.0f), 3);
                                                        float fIntValue2 = ((Number) qz6Var10.getValue()).intValue();
                                                        boolean zH3 = ra3Var4.h(tn2Var5);
                                                        Object objO5 = ra3Var4.O();
                                                        if (zH3 || objO5 == lo8Var2) {
                                                            objO5 = new on2(tn2Var5, 5);
                                                            ra3Var4.k0(objO5);
                                                        }
                                                        z83 z83Var3 = (z83) objO5;
                                                        Object objO6 = ra3Var4.O();
                                                        if (objO6 == lo8Var2) {
                                                            objO6 = new gg1(2);
                                                            ra3Var4.k0(objO6);
                                                        }
                                                        q4a.b(lu4VarP3, R.string.edit_screen_width, R.drawable.ic_collapse_horizontal, R.drawable.ic_expand_horizontal, fIntValue2, f17, f18, R.string.edit_screen_btn_reset, false, z83Var3, (x83) objO6, ra3Var4, 100663302, 6);
                                                    }
                                                    break;
                                                default:
                                                    ra3 ra3Var5 = (ra3) obj6;
                                                    int iIntValue4 = ((Integer) obj7).intValue();
                                                    ((q74) obj5).getClass();
                                                    if (!ra3Var5.R(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                                                        ra3Var5.U();
                                                    } else {
                                                        lu4 lu4VarP4 = nt6.p(nt6.c(iu4Var2, 1.0f), 3);
                                                        float fIntValue3 = ((Number) qz6Var10.getValue()).intValue();
                                                        boolean zH4 = ra3Var5.h(tn2Var5);
                                                        Object objO7 = ra3Var5.O();
                                                        if (zH4 || objO7 == lo8Var2) {
                                                            objO7 = new on2(tn2Var5, i10);
                                                            ra3Var5.k0(objO7);
                                                        }
                                                        z83 z83Var4 = (z83) objO7;
                                                        Object objO8 = ra3Var5.O();
                                                        if (objO8 == lo8Var2) {
                                                            objO8 = new gg1(2);
                                                            ra3Var5.k0(objO8);
                                                        }
                                                        q4a.b(lu4VarP4, R.string.edit_screen_height, R.drawable.ic_collapse_vertical, R.drawable.ic_expand_vertical, fIntValue3, f17, f18, R.string.edit_screen_btn_reset, false, z83Var4, (x83) objO8, ra3Var5, 100663302, 6);
                                                    }
                                                    break;
                                            }
                                            return mm7Var;
                                        }
                                    }), 3);
                                    return mm7.a;
                                }
                            };
                            ra3Var2.k0(z83Var);
                            objO2 = z83Var;
                        }
                        s8a.a(lu4VarE2, null, wf5VarD, null, null, null, false, null, (z83) objO2, ra3Var2, 0, 506);
                        ra3Var2.p(true);
                    } else {
                        ra3Var2.U();
                    }
                    return mm7.a;
                }
            }, ra3Var), ra3Var, 6);
        } else {
            ra3Var.U();
            tn2Var2 = tn2Var;
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new vo0(i, tn2Var2, q05Var, 27);
        }
    }

    public static final boolean b(AppWidgetProviderInfo appWidgetProviderInfo) {
        return (appWidgetProviderInfo.resizeMode & 2) != 0;
    }

    public static byte[] c(zc2[] zc2VarArr, byte[] bArr) throws IOException {
        int i = 0;
        int length = 0;
        for (zc2 zc2Var : zc2VarArr) {
            length += ((((zc2Var.g * 2) + 7) & (-8)) / 8) + (zc2Var.e * 2) + d(zc2Var.a, zc2Var.b, bArr).getBytes(StandardCharsets.UTF_8).length + 16 + zc2Var.f;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(length);
        if (Arrays.equals(bArr, ni9.c)) {
            int length2 = zc2VarArr.length;
            while (i < length2) {
                zc2 zc2Var2 = zc2VarArr[i];
                q(byteArrayOutputStream, zc2Var2, d(zc2Var2.a, zc2Var2.b, bArr));
                p(byteArrayOutputStream, zc2Var2);
                i++;
            }
        } else {
            for (zc2 zc2Var3 : zc2VarArr) {
                q(byteArrayOutputStream, zc2Var3, d(zc2Var3.a, zc2Var3.b, bArr));
            }
            int length3 = zc2VarArr.length;
            while (i < length3) {
                p(byteArrayOutputStream, zc2VarArr[i]);
                i++;
            }
        }
        if (byteArrayOutputStream.size() == length) {
            return byteArrayOutputStream.toByteArray();
        }
        throw new IllegalStateException("The bytes saved do not match expectation. actual=" + byteArrayOutputStream.size() + " expected=" + length);
    }

    public static String d(String str, String str2, byte[] bArr) {
        byte[] bArr2 = ni9.e;
        boolean zEquals = Arrays.equals(bArr, bArr2);
        byte[] bArr3 = ni9.d;
        Object obj = (zEquals || Arrays.equals(bArr, bArr3)) ? ":" : "!";
        if (str.length() <= 0) {
            if ("!".equals(obj)) {
                return str2.replace(":", "!");
            }
            if (":".equals(obj)) {
                return str2.replace("!", ":");
            }
        } else {
            if (str2.equals("classes.dex")) {
                return str;
            }
            if (str2.contains("!") || str2.contains(":")) {
                if ("!".equals(obj)) {
                    return str2.replace(":", "!");
                }
                if (":".equals(obj)) {
                    return str2.replace("!", ":");
                }
            } else if (!str2.endsWith(".apk")) {
                StringBuilder sb = new StringBuilder();
                sb.append(str);
                return kq5.q(sb, (Arrays.equals(bArr, bArr2) || Arrays.equals(bArr, bArr3)) ? ":" : "!", str2);
            }
        }
        return str2;
    }

    public static final ch5 e(AppWidgetProviderInfo appWidgetProviderInfo, Context context) {
        int iH = xq7.h(st6.F, context);
        int iH2 = xq7.h(st6.G, context);
        int iCeil = (int) Math.ceil(appWidgetProviderInfo.minWidth / iH);
        if (iCeil < 1) {
            iCeil = 1;
        }
        int iCeil2 = (int) Math.ceil(appWidgetProviderInfo.minHeight / iH2);
        return new ch5(Integer.valueOf(iCeil), Integer.valueOf(iCeil2 >= 1 ? iCeil2 : 1));
    }

    public static final ch5 f(AppWidgetProviderInfo appWidgetProviderInfo, Context context) {
        int i;
        int i2;
        int iH = xq7.h(st6.F, context);
        int iH2 = xq7.h(st6.G, context);
        if ((appWidgetProviderInfo.resizeMode & 1) == 0 || (i = appWidgetProviderInfo.maxResizeWidth) <= 0) {
            i = android.R.attr.maxWidth;
        }
        if (!b(appWidgetProviderInfo) || (i2 = appWidgetProviderInfo.maxResizeHeight) <= 0) {
            i2 = android.R.attr.maxHeight;
        }
        int iCeil = (int) Math.ceil(i / iH);
        if (iCeil < 1) {
            iCeil = 1;
        }
        if (iCeil > 5) {
            iCeil = 5;
        }
        int iCeil2 = (int) Math.ceil(i2 / iH2);
        int i3 = iCeil2 >= 1 ? iCeil2 : 1;
        return new ch5(Integer.valueOf(iCeil), Integer.valueOf(i3 <= 5 ? i3 : 5));
    }

    public static final ch5 g(AppWidgetProviderInfo appWidgetProviderInfo, Context context) {
        int i;
        int i2;
        int iH = xq7.h(st6.F, context);
        int iH2 = xq7.h(st6.G, context);
        if ((appWidgetProviderInfo.resizeMode & 1) == 0 || (i = appWidgetProviderInfo.minResizeWidth) <= 0) {
            i = appWidgetProviderInfo.minWidth;
        }
        if (!b(appWidgetProviderInfo) || (i2 = appWidgetProviderInfo.minResizeHeight) <= 0) {
            i2 = appWidgetProviderInfo.minHeight;
        }
        int iCeil = (int) Math.ceil(i / iH);
        if (iCeil < 1) {
            iCeil = 1;
        }
        int iCeil2 = (int) Math.ceil(i2 / iH2);
        return new ch5(Integer.valueOf(iCeil), Integer.valueOf(iCeil2 >= 1 ? iCeil2 : 1));
    }

    public static final kt3 h() {
        kt3 kt3Var = c;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.PowerSettingsNew", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5Var = new bj5(0);
        bj5Var.j(13.0f, 3.0f);
        bj5Var.g(-2.0f);
        bj5Var.o(10.0f);
        bj5Var.g(2.0f);
        hi0.z(bj5Var, 13.0f, 3.0f, 17.83f, 5.17f);
        bj5Var.i(-1.42f, 1.42f);
        bj5Var.d(17.99f, 7.86f, 19.0f, 9.81f, 19.0f, 12.0f);
        bj5Var.e(0.0f, 3.87f, -3.13f, 7.0f, -7.0f, 7.0f);
        bj5Var.m(-7.0f, -3.13f, -7.0f, -7.0f);
        bj5Var.e(0.0f, -2.19f, 1.01f, -4.14f, 2.58f, -5.42f);
        bj5Var.h(6.17f, 5.17f);
        bj5Var.d(4.23f, 6.82f, 3.0f, 9.26f, 3.0f, 12.0f);
        bj5Var.e(0.0f, 4.97f, 4.03f, 9.0f, 9.0f, 9.0f);
        bj5Var.m(9.0f, -4.03f, 9.0f, -9.0f);
        bj5Var.e(0.0f, -2.74f, -1.23f, -5.18f, -3.17f, -6.83f);
        bj5Var.c();
        jt3.a(jt3Var, bj5Var.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        c = kt3VarB;
        return kt3VarB;
    }

    public static int[] i(ByteArrayInputStream byteArrayInputStream, int i) {
        int[] iArr = new int[i];
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            i2 += (int) ms9.i(byteArrayInputStream, 2);
            iArr[i3] = i2;
        }
        return iArr;
    }

    public static zc2[] j(FileInputStream fileInputStream, byte[] bArr, byte[] bArr2, zc2[] zc2VarArr) throws IOException {
        byte[] bArr3 = ni9.f;
        if (!Arrays.equals(bArr, bArr3)) {
            if (!Arrays.equals(bArr, ni9.g)) {
                ev2.r("Unsupported meta version");
                return null;
            }
            int i = (int) ms9.i(fileInputStream, 2);
            byte[] bArrH = ms9.h(fileInputStream, (int) ms9.i(fileInputStream, 4), (int) ms9.i(fileInputStream, 4));
            if (fileInputStream.read() > 0) {
                ev2.r("Content found after the end of file");
                return null;
            }
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrH);
            try {
                zc2[] zc2VarArrL = l(byteArrayInputStream, bArr2, i, zc2VarArr);
                byteArrayInputStream.close();
                return zc2VarArrL;
            } catch (Throwable th) {
                try {
                    byteArrayInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        if (Arrays.equals(ni9.a, bArr2)) {
            ev2.r("Requires new Baseline Profile Metadata. Please rebuild the APK with Android Gradle Plugin 7.2 Canary 7 or higher");
            return null;
        }
        if (!Arrays.equals(bArr, bArr3)) {
            ev2.r("Unsupported meta version");
            return null;
        }
        int i2 = (int) ms9.i(fileInputStream, 1);
        byte[] bArrH2 = ms9.h(fileInputStream, (int) ms9.i(fileInputStream, 4), (int) ms9.i(fileInputStream, 4));
        if (fileInputStream.read() > 0) {
            ev2.r("Content found after the end of file");
            return null;
        }
        ByteArrayInputStream byteArrayInputStream2 = new ByteArrayInputStream(bArrH2);
        try {
            zc2[] zc2VarArrK = k(byteArrayInputStream2, i2, zc2VarArr);
            byteArrayInputStream2.close();
            return zc2VarArrK;
        } catch (Throwable th3) {
            try {
                byteArrayInputStream2.close();
            } catch (Throwable th4) {
                th3.addSuppressed(th4);
            }
            throw th3;
        }
    }

    public static zc2[] k(ByteArrayInputStream byteArrayInputStream, int i, zc2[] zc2VarArr) {
        if (byteArrayInputStream.available() == 0) {
            return new zc2[0];
        }
        if (i != zc2VarArr.length) {
            ev2.r("Mismatched number of dex files found in metadata");
            return null;
        }
        String[] strArr = new String[i];
        int[] iArr = new int[i];
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = (int) ms9.i(byteArrayInputStream, 2);
            iArr[i2] = (int) ms9.i(byteArrayInputStream, 2);
            strArr[i2] = new String(ms9.g(byteArrayInputStream, i3), StandardCharsets.UTF_8);
        }
        for (int i4 = 0; i4 < i; i4++) {
            zc2 zc2Var = zc2VarArr[i4];
            if (!zc2Var.b.equals(strArr[i4])) {
                ev2.r("Order of dexfiles in metadata did not match baseline");
                return null;
            }
            int i5 = iArr[i4];
            zc2Var.e = i5;
            zc2Var.h = i(byteArrayInputStream, i5);
        }
        return zc2VarArr;
    }

    public static zc2[] l(ByteArrayInputStream byteArrayInputStream, byte[] bArr, int i, zc2[] zc2VarArr) throws IOException {
        zc2 zc2Var;
        if (byteArrayInputStream.available() == 0) {
            return new zc2[0];
        }
        if (i != zc2VarArr.length) {
            ev2.r("Mismatched number of dex files found in metadata");
            return null;
        }
        for (int i2 = 0; i2 < i; i2++) {
            ms9.i(byteArrayInputStream, 2);
            String str = new String(ms9.g(byteArrayInputStream, (int) ms9.i(byteArrayInputStream, 2)), StandardCharsets.UTF_8);
            long jI = ms9.i(byteArrayInputStream, 4);
            int i3 = (int) ms9.i(byteArrayInputStream, 2);
            if (zc2VarArr.length <= 0) {
                zc2Var = null;
                break;
            }
            int iIndexOf = str.indexOf("!");
            if (iIndexOf < 0) {
                iIndexOf = str.indexOf(":");
            }
            String strSubstring = iIndexOf > 0 ? str.substring(iIndexOf + 1) : str;
            int i4 = 0;
            while (true) {
                if (i4 >= zc2VarArr.length) {
                    zc2Var = null;
                    break;
                }
                if (zc2VarArr[i4].b.equals(strSubstring)) {
                    zc2Var = zc2VarArr[i4];
                    break;
                }
                i4++;
            }
            if (zc2Var == null) {
                ev2.r("Missing profile key: ".concat(str));
                return null;
            }
            zc2Var.d = jI;
            int[] iArrI = i(byteArrayInputStream, i3);
            if (Arrays.equals(bArr, ni9.e)) {
                zc2Var.e = i3;
                zc2Var.h = iArrI;
            }
        }
        return zc2VarArr;
    }

    public static zc2[] m(FileInputStream fileInputStream, byte[] bArr, String str) throws IOException {
        if (!Arrays.equals(bArr, ni9.b)) {
            ev2.r("Unsupported version");
            return null;
        }
        int i = (int) ms9.i(fileInputStream, 1);
        byte[] bArrH = ms9.h(fileInputStream, (int) ms9.i(fileInputStream, 4), (int) ms9.i(fileInputStream, 4));
        if (fileInputStream.read() > 0) {
            ev2.r("Content found after the end of file");
            return null;
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrH);
        try {
            zc2[] zc2VarArrN = n(byteArrayInputStream, str, i);
            byteArrayInputStream.close();
            return zc2VarArrN;
        } catch (Throwable th) {
            try {
                byteArrayInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static zc2[] n(ByteArrayInputStream byteArrayInputStream, String str, int i) throws IOException {
        int i2 = 0;
        if (byteArrayInputStream.available() == 0) {
            return new zc2[0];
        }
        zc2[] zc2VarArr = new zc2[i];
        for (int i3 = 0; i3 < i; i3++) {
            int i4 = (int) ms9.i(byteArrayInputStream, 2);
            int i5 = (int) ms9.i(byteArrayInputStream, 2);
            zc2VarArr[i3] = new zc2(str, new String(ms9.g(byteArrayInputStream, i4), StandardCharsets.UTF_8), ms9.i(byteArrayInputStream, 4), i5, (int) ms9.i(byteArrayInputStream, 4), (int) ms9.i(byteArrayInputStream, 4), new int[i5], new TreeMap());
        }
        int i6 = 0;
        while (i6 < i) {
            zc2 zc2Var = zc2VarArr[i6];
            int iAvailable = byteArrayInputStream.available();
            int i7 = zc2Var.f;
            int i8 = zc2Var.g;
            TreeMap treeMap = zc2Var.i;
            int i9 = iAvailable - i7;
            int i10 = i2;
            while (byteArrayInputStream.available() > i9) {
                i10 += (int) ms9.i(byteArrayInputStream, 2);
                treeMap.put(Integer.valueOf(i10), 1);
                int i11 = (int) ms9.i(byteArrayInputStream, 2);
                while (i11 > 0) {
                    ms9.i(byteArrayInputStream, 2);
                    int i12 = (int) ms9.i(byteArrayInputStream, 1);
                    if (i12 != 6 && i12 != 7) {
                        while (i12 > 0) {
                            ms9.i(byteArrayInputStream, 1);
                            int i13 = i2;
                            int i14 = i6;
                            for (int i15 = (int) ms9.i(byteArrayInputStream, 1); i15 > 0; i15--) {
                                ms9.i(byteArrayInputStream, 2);
                            }
                            i12--;
                            i2 = i13;
                            i6 = i14;
                        }
                    }
                    i11--;
                    i2 = i2;
                    i6 = i6;
                }
            }
            int i16 = i2;
            int i17 = i6;
            if (byteArrayInputStream.available() != i9) {
                ev2.r("Read too much data during profile line parse");
                return null;
            }
            zc2Var.h = i(byteArrayInputStream, zc2Var.e);
            BitSet bitSetValueOf = BitSet.valueOf(ms9.g(byteArrayInputStream, (((i8 * 2) + 7) & (-8)) / 8));
            for (int i18 = i16; i18 < i8; i18++) {
                int i19 = bitSetValueOf.get(i18) ? 2 : i16;
                if (bitSetValueOf.get(i18 + i8)) {
                    i19 |= 4;
                }
                if (i19 != 0) {
                    Integer numValueOf = (Integer) treeMap.get(Integer.valueOf(i18));
                    if (numValueOf == null) {
                        numValueOf = Integer.valueOf(i16);
                    }
                    treeMap.put(Integer.valueOf(i18), Integer.valueOf(i19 | numValueOf.intValue()));
                }
            }
            i6 = i17 + 1;
            i2 = i16;
        }
        return zc2VarArr;
    }

    public static boolean o(ByteArrayOutputStream byteArrayOutputStream, byte[] bArr, zc2[] zc2VarArr) throws IOException {
        long j;
        ArrayList arrayList;
        int length;
        byte[] bArr2 = ni9.a;
        int i = 0;
        if (!Arrays.equals(bArr, bArr2)) {
            byte[] bArr3 = ni9.b;
            if (Arrays.equals(bArr, bArr3)) {
                byte[] bArrC = c(zc2VarArr, bArr3);
                ms9.k(byteArrayOutputStream, zc2VarArr.length, 1);
                ms9.k(byteArrayOutputStream, bArrC.length, 4);
                byte[] bArrE = ms9.e(bArrC);
                ms9.k(byteArrayOutputStream, bArrE.length, 4);
                byteArrayOutputStream.write(bArrE);
                return true;
            }
            byte[] bArr4 = ni9.d;
            if (Arrays.equals(bArr, bArr4)) {
                ms9.k(byteArrayOutputStream, zc2VarArr.length, 1);
                for (zc2 zc2Var : zc2VarArr) {
                    int size = zc2Var.i.size() * 4;
                    String strD = d(zc2Var.a, zc2Var.b, bArr4);
                    Charset charset = StandardCharsets.UTF_8;
                    ms9.l(byteArrayOutputStream, strD.getBytes(charset).length);
                    ms9.l(byteArrayOutputStream, zc2Var.h.length);
                    ms9.k(byteArrayOutputStream, size, 4);
                    ms9.k(byteArrayOutputStream, zc2Var.c, 4);
                    byteArrayOutputStream.write(strD.getBytes(charset));
                    Iterator it = zc2Var.i.keySet().iterator();
                    while (it.hasNext()) {
                        ms9.l(byteArrayOutputStream, ((Integer) it.next()).intValue());
                        ms9.l(byteArrayOutputStream, 0);
                    }
                    for (int i2 : zc2Var.h) {
                        ms9.l(byteArrayOutputStream, i2);
                    }
                }
                return true;
            }
            byte[] bArr5 = ni9.c;
            if (Arrays.equals(bArr, bArr5)) {
                byte[] bArrC2 = c(zc2VarArr, bArr5);
                ms9.k(byteArrayOutputStream, zc2VarArr.length, 1);
                ms9.k(byteArrayOutputStream, bArrC2.length, 4);
                byte[] bArrE2 = ms9.e(bArrC2);
                ms9.k(byteArrayOutputStream, bArrE2.length, 4);
                byteArrayOutputStream.write(bArrE2);
                return true;
            }
            byte[] bArr6 = ni9.e;
            if (!Arrays.equals(bArr, bArr6)) {
                return false;
            }
            ms9.l(byteArrayOutputStream, zc2VarArr.length);
            for (zc2 zc2Var2 : zc2VarArr) {
                String str = zc2Var2.a;
                TreeMap treeMap = zc2Var2.i;
                String strD2 = d(str, zc2Var2.b, bArr6);
                Charset charset2 = StandardCharsets.UTF_8;
                ms9.l(byteArrayOutputStream, strD2.getBytes(charset2).length);
                ms9.l(byteArrayOutputStream, treeMap.size());
                ms9.l(byteArrayOutputStream, zc2Var2.h.length);
                ms9.k(byteArrayOutputStream, zc2Var2.c, 4);
                byteArrayOutputStream.write(strD2.getBytes(charset2));
                Iterator it2 = treeMap.keySet().iterator();
                while (it2.hasNext()) {
                    ms9.l(byteArrayOutputStream, ((Integer) it2.next()).intValue());
                }
                for (int i3 : zc2Var2.h) {
                    ms9.l(byteArrayOutputStream, i3);
                }
            }
            return true;
        }
        ArrayList arrayList2 = new ArrayList(3);
        ArrayList arrayList3 = new ArrayList(3);
        ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
        try {
            ms9.l(byteArrayOutputStream2, zc2VarArr.length);
            int i4 = 2;
            int i5 = 2;
            for (zc2 zc2Var3 : zc2VarArr) {
                ms9.k(byteArrayOutputStream2, zc2Var3.c, 4);
                ms9.k(byteArrayOutputStream2, zc2Var3.d, 4);
                ms9.k(byteArrayOutputStream2, zc2Var3.g, 4);
                String strD3 = d(zc2Var3.a, zc2Var3.b, bArr2);
                Charset charset3 = StandardCharsets.UTF_8;
                int length2 = strD3.getBytes(charset3).length;
                ms9.l(byteArrayOutputStream2, length2);
                i5 = i5 + 14 + length2;
                byteArrayOutputStream2.write(strD3.getBytes(charset3));
            }
            byte[] byteArray = byteArrayOutputStream2.toByteArray();
            if (i5 != byteArray.length) {
                throw new IllegalStateException("Expected size " + i5 + ", does not match actual size " + byteArray.length);
            }
            k08 k08Var = new k08(1, false, byteArray);
            byteArrayOutputStream2.close();
            arrayList2.add(k08Var);
            ByteArrayOutputStream byteArrayOutputStream3 = new ByteArrayOutputStream();
            int i6 = 0;
            int i7 = 0;
            while (i6 < zc2VarArr.length) {
                try {
                    zc2 zc2Var4 = zc2VarArr[i6];
                    ms9.l(byteArrayOutputStream3, i6);
                    ms9.l(byteArrayOutputStream3, zc2Var4.e);
                    i7 = i7 + 4 + (zc2Var4.e * i4);
                    int[] iArr = zc2Var4.h;
                    int length3 = iArr.length;
                    int i8 = i;
                    while (i < length3) {
                        int i9 = iArr[i];
                        ms9.l(byteArrayOutputStream3, i9 - i8);
                        i++;
                        i4 = i4;
                        i8 = i9;
                    }
                    i6++;
                    i = 0;
                } catch (Throwable th) {
                    try {
                        byteArrayOutputStream3.close();
                        throw th;
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                        throw th;
                    }
                }
            }
            int i10 = i4;
            byte[] byteArray2 = byteArrayOutputStream3.toByteArray();
            if (i7 != byteArray2.length) {
                throw new IllegalStateException("Expected size " + i7 + ", does not match actual size " + byteArray2.length);
            }
            k08 k08Var2 = new k08(3, true, byteArray2);
            byteArrayOutputStream3.close();
            arrayList2.add(k08Var2);
            ByteArrayOutputStream byteArrayOutputStream4 = new ByteArrayOutputStream();
            int i11 = 0;
            int i12 = 0;
            while (i11 < zc2VarArr.length) {
                try {
                    zc2 zc2Var5 = zc2VarArr[i11];
                    Iterator it3 = zc2Var5.i.entrySet().iterator();
                    int iIntValue = 0;
                    while (it3.hasNext()) {
                        iIntValue |= ((Integer) ((Map.Entry) it3.next()).getValue()).intValue();
                    }
                    ByteArrayOutputStream byteArrayOutputStream5 = new ByteArrayOutputStream();
                    try {
                        r(byteArrayOutputStream5, iIntValue, zc2Var5);
                        byte[] byteArray3 = byteArrayOutputStream5.toByteArray();
                        byteArrayOutputStream5.close();
                        ByteArrayOutputStream byteArrayOutputStream6 = new ByteArrayOutputStream();
                        try {
                            s(byteArrayOutputStream6, zc2Var5);
                            byte[] byteArray4 = byteArrayOutputStream6.toByteArray();
                            byteArrayOutputStream6.close();
                            ms9.l(byteArrayOutputStream4, i11);
                            int length4 = byteArray3.length + 2 + byteArray4.length;
                            int i13 = i12 + 6;
                            ArrayList arrayList4 = arrayList3;
                            ms9.k(byteArrayOutputStream4, length4, 4);
                            ms9.l(byteArrayOutputStream4, iIntValue);
                            byteArrayOutputStream4.write(byteArray3);
                            byteArrayOutputStream4.write(byteArray4);
                            i12 = i13 + length4;
                            i11++;
                            arrayList3 = arrayList4;
                        } catch (Throwable th3) {
                            try {
                                byteArrayOutputStream6.close();
                                throw th3;
                            } catch (Throwable th4) {
                                th3.addSuppressed(th4);
                                throw th3;
                            }
                        }
                    } catch (Throwable th5) {
                        try {
                            byteArrayOutputStream5.close();
                            throw th5;
                        } catch (Throwable th6) {
                            th5.addSuppressed(th6);
                            throw th5;
                        }
                    }
                } catch (Throwable th7) {
                    try {
                        byteArrayOutputStream4.close();
                        throw th7;
                    } catch (Throwable th8) {
                        th7.addSuppressed(th8);
                        throw th7;
                    }
                }
            }
            ArrayList arrayList5 = arrayList3;
            byte[] byteArray5 = byteArrayOutputStream4.toByteArray();
            if (i12 != byteArray5.length) {
                throw new IllegalStateException("Expected size " + i12 + ", does not match actual size " + byteArray5.length);
            }
            k08 k08Var3 = new k08(4, true, byteArray5);
            byteArrayOutputStream4.close();
            arrayList2.add(k08Var3);
            long size2 = 12 + ((long) (arrayList2.size() * 16));
            ms9.k(byteArrayOutputStream, arrayList2.size(), 4);
            int i14 = 0;
            while (i14 < arrayList2.size()) {
                k08 k08Var4 = (k08) arrayList2.get(i14);
                int i15 = k08Var4.a;
                byte[] bArr7 = k08Var4.b;
                int i16 = i10;
                if (i15 == 1) {
                    j = 0;
                } else if (i15 == i16) {
                    j = 1;
                } else if (i15 == 3) {
                    j = 2;
                } else if (i15 == 4) {
                    j = 3;
                } else {
                    if (i15 != 5) {
                        throw null;
                    }
                    j = 4;
                }
                ms9.k(byteArrayOutputStream, j, 4);
                ms9.k(byteArrayOutputStream, size2, 4);
                if (k08Var4.c) {
                    long length5 = bArr7.length;
                    byte[] bArrE3 = ms9.e(bArr7);
                    arrayList = arrayList5;
                    arrayList.add(bArrE3);
                    ms9.k(byteArrayOutputStream, bArrE3.length, 4);
                    ms9.k(byteArrayOutputStream, length5, 4);
                    length = bArrE3.length;
                } else {
                    arrayList = arrayList5;
                    arrayList.add(bArr7);
                    ms9.k(byteArrayOutputStream, bArr7.length, 4);
                    ms9.k(byteArrayOutputStream, 0L, 4);
                    length = bArr7.length;
                }
                size2 += (long) length;
                i14++;
                arrayList5 = arrayList;
                i10 = i16;
            }
            ArrayList arrayList6 = arrayList5;
            for (int i17 = 0; i17 < arrayList6.size(); i17++) {
                byteArrayOutputStream.write((byte[]) arrayList6.get(i17));
            }
            return true;
        } catch (Throwable th9) {
            try {
                byteArrayOutputStream2.close();
                throw th9;
            } catch (Throwable th10) {
                th9.addSuppressed(th10);
                throw th9;
            }
        }
    }

    public static void p(ByteArrayOutputStream byteArrayOutputStream, zc2 zc2Var) throws IOException {
        s(byteArrayOutputStream, zc2Var);
        int i = zc2Var.g;
        int[] iArr = zc2Var.h;
        int length = iArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            int i4 = iArr[i2];
            ms9.l(byteArrayOutputStream, i4 - i3);
            i2++;
            i3 = i4;
        }
        byte[] bArr = new byte[(((i * 2) + 7) & (-8)) / 8];
        for (Map.Entry entry : zc2Var.i.entrySet()) {
            int iIntValue = ((Integer) entry.getKey()).intValue();
            int iIntValue2 = ((Integer) entry.getValue()).intValue();
            if ((iIntValue2 & 2) != 0) {
                int i5 = iIntValue / 8;
                bArr[i5] = (byte) (bArr[i5] | (1 << (iIntValue % 8)));
            }
            if ((iIntValue2 & 4) != 0) {
                int i6 = iIntValue + i;
                int i7 = i6 / 8;
                bArr[i7] = (byte) ((1 << (i6 % 8)) | bArr[i7]);
            }
        }
        byteArrayOutputStream.write(bArr);
    }

    public static void q(ByteArrayOutputStream byteArrayOutputStream, zc2 zc2Var, String str) throws IOException {
        Charset charset = StandardCharsets.UTF_8;
        ms9.l(byteArrayOutputStream, str.getBytes(charset).length);
        ms9.l(byteArrayOutputStream, zc2Var.e);
        ms9.k(byteArrayOutputStream, zc2Var.f, 4);
        ms9.k(byteArrayOutputStream, zc2Var.c, 4);
        ms9.k(byteArrayOutputStream, zc2Var.g, 4);
        byteArrayOutputStream.write(str.getBytes(charset));
    }

    public static void r(ByteArrayOutputStream byteArrayOutputStream, int i, zc2 zc2Var) throws IOException {
        int i2 = zc2Var.g;
        byte[] bArr = new byte[(((Integer.bitCount(i & (-2)) * i2) + 7) & (-8)) / 8];
        for (Map.Entry entry : zc2Var.i.entrySet()) {
            int iIntValue = ((Integer) entry.getKey()).intValue();
            int iIntValue2 = ((Integer) entry.getValue()).intValue();
            int i3 = 0;
            for (int i4 = 1; i4 <= 4; i4 <<= 1) {
                if (i4 != 1 && (i4 & i) != 0) {
                    if ((i4 & iIntValue2) == i4) {
                        int i5 = (i3 * i2) + iIntValue;
                        int i6 = i5 / 8;
                        bArr[i6] = (byte) ((1 << (i5 % 8)) | bArr[i6]);
                    }
                    i3++;
                }
            }
        }
        byteArrayOutputStream.write(bArr);
    }

    public static void s(ByteArrayOutputStream byteArrayOutputStream, zc2 zc2Var) throws IOException {
        int i = 0;
        for (Map.Entry entry : zc2Var.i.entrySet()) {
            int iIntValue = ((Integer) entry.getKey()).intValue();
            if ((((Integer) entry.getValue()).intValue() & 1) != 0) {
                ms9.l(byteArrayOutputStream, iIntValue - i);
                ms9.l(byteArrayOutputStream, 0);
                i = iIntValue;
            }
        }
    }
}
