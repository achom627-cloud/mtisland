package defpackage;

import android.content.Context;
import android.content.res.Configuration;
import android.text.InputFilter;
import com.pryshedko.mtisland.R;
import com.pryshedko.mtisland.utils.shizuku.ShadeBlockUserService;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class gs9 {
    public static final void a(int i, z83 z83Var, ra3 ra3Var, int i2) {
        z83Var.getClass();
        ra3Var.c0(735827037);
        int i3 = (ra3Var.d(i) ? 4 : 2) | i2 | (ra3Var.h(z83Var) ? 32 : 16);
        if (ra3Var.R(i3 & 1, (i3 & 19) != 18)) {
            Object objO = ra3Var.O();
            lo8 lo8Var = wk1.a;
            if (objO == lo8Var) {
                r67 r67Var = r67.V;
                objO = qz8.l(new p67(null, null, null, r67Var, null, null, 71, 439), new p67(null, null, null, r67Var, null, null, 73, 439), new p67(null, null, null, r67Var, null, null, 72, 439));
                ra3Var.k0(objO);
            }
            List list = (List) objO;
            lu4 lu4VarC = nt6.c(ze9.l(iu4.b, 16.0f, 14.0f, 16.0f, 0.0f), 1.0f);
            int i4 = st6.a;
            lu4 lu4VarE = nt6.e(lu4VarC, 56.0f);
            ra4 ra4Var = new ra4(null, null, null, null, null, new ch2(8.0f), null, false, 447);
            boolean z = (i3 & 112) == 32;
            Object objO2 = ra3Var.O();
            if (z || objO2 == lo8Var) {
                objO2 = new xd4(9, z83Var);
                ra3Var.k0(objO2);
            }
            gt9.b(lu4VarE, list, i, ra4Var, false, false, false, (z83) objO2, ra3Var, (i3 << 6) & 896, 112);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new y21(i, i2, 3, z83Var);
        }
    }

    public static final void b(int i, List list, List list2, Object obj, Object obj2, boolean z, z83 z83Var, ra3 ra3Var, int i2) {
        List list3;
        ra3 ra3Var2 = ra3Var;
        ra3Var2.c0(1164124635);
        int i3 = i2 | (ra3Var2.d(i) ? 4 : 2) | (ra3Var2.f(list) ? 32 : 16) | (ra3Var2.f(obj) ? 2048 : 1024) | 1572864 | (ra3Var2.h(z83Var) ? 8388608 : 4194304);
        if (ra3Var2.R(i3 & 1, (4793491 & i3) != 4793490)) {
            iu4 iu4Var = iu4.b;
            lu4 lu4VarC = nt6.c(iu4Var, 1.0f);
            hh1 hh1VarA = gh1.a(i18.c, ro3.h0, ra3Var2, 0);
            int iHashCode = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL = ra3Var2.l();
            lu4 lu4VarD = x29.d(ra3Var2, lu4VarC);
            qk1.h.getClass();
            ra3Var2.e0();
            if (ra3Var2.S) {
                ra3Var2.k(u64.M0);
            } else {
                ra3Var2.n0();
            }
            t58.e(m7a.a0, ra3Var2, hh1VarA);
            t58.e(m7a.Z, ra3Var2, qk5VarL);
            t58.e(m7a.b0, ra3Var2, Integer.valueOf(iHashCode));
            t58.d(ra3Var2);
            t58.e(m7a.Y, ra3Var2, lu4VarD);
            lu4 lu4VarM = ze9.m(iu4Var, 0.0f, 22.0f, 0.0f, 0.0f, 13);
            boolean z2 = !oz3.d(obj, obj2);
            int i4 = 29360128 & i3;
            boolean z3 = i4 == 8388608;
            Object objO = ra3Var2.O();
            lo8 lo8Var = wk1.a;
            if (z3 || objO == lo8Var) {
                objO = new op5(z83Var, obj2, 1);
                ra3Var2.k0(objO);
            }
            boolean z4 = false;
            wf7.a(lu4VarM, i, hi0.q(z2, R.string.edit_screen_btn_reset, (x83) objO, false), null, null, ra3Var2, ((i3 << 3) & 112) | 3072, 16);
            lu4 lu4VarC2 = nt6.c(ze9.l(iu4Var, 16.0f, 14.0f, 16.0f, 0.0f), 1.0f);
            int i5 = st6.a;
            lu4 lu4VarE = nt6.e(lu4VarC2, z ? 72.0f : 56.0f);
            int iIndexOf = list2.indexOf(obj);
            int i6 = iIndexOf < 0 ? 0 : iIndexOf;
            ra4 ra4VarC = s7a.c(0, ra3Var2, z);
            if (i4 == 8388608) {
                z4 = true;
            }
            Object objO2 = ra3Var2.O();
            if (z4 || objO2 == lo8Var) {
                list3 = list2;
                objO2 = new or0(z83Var, list3, 5);
                ra3Var2.k0(objO2);
            } else {
                list3 = list2;
            }
            gt9.b(lu4VarE, list, i6, ra4VarC, false, false, false, (z83) objO2, ra3Var, i3 & 112, 112);
            ra3Var2 = ra3Var;
            ra3Var2.p(true);
        } else {
            list3 = list2;
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new k20(i, list, list3, obj, obj2, z, z83Var, i2);
        }
    }

    public static final void c(vd6 vd6Var, yv5 yv5Var, q05 q05Var, ra3 ra3Var, int i) {
        vd6 vd6Var2;
        Object obj;
        boolean z;
        ra3 ra3Var2 = ra3Var;
        ra3Var2.c0(1612177000);
        int i2 = i | (ra3Var2.h(vd6Var) ? 32 : 16) | (ra3Var2.h(yv5Var) ? 256 : 128) | (ra3Var2.h(q05Var) ? 2048 : 1024);
        int i3 = 1;
        int i4 = 0;
        if (ra3Var2.R(i2 & 1, (i2 & 1171) != 1170)) {
            int i5 = i2 >> 3;
            int i6 = i5 & 14;
            int i7 = 8 | i6;
            boolean zN = n(vd6Var, ra3Var2);
            te1 te1Var = vd6Var.u;
            lo8 lo8Var = wk1.a;
            if (zN) {
                ra3Var2.a0(2041029777);
                boolean z2 = vd6Var.x;
                boolean z3 = ((sd6) ra3Var2.j(xq7.d)).n == de6.U;
                boolean z4 = vd6Var.y;
                boolean zG = ra3Var2.g(z2) | ra3Var2.g(z3) | ra3Var2.g(z4);
                Object objO = ra3Var2.O();
                if (zG || objO == lo8Var) {
                    boolean z5 = z3;
                    tm7 tm7Var = new tm7(R.string.profile_landscape_at_camera_title, R.string.profile_landscape_at_camera_description, z2, z5, true, new ov5(yv5Var, i4));
                    z = z5;
                    objO = qz8.l(tm7Var, new tm7(R.string.profile_landscape_vertical_swipes_title, R.string.profile_landscape_vertical_swipes_description, z4, false, z2, new ov5(yv5Var, i3)));
                    ra3Var2.k0(objO);
                } else {
                    z = z3;
                }
                List list = (List) objO;
                boolean zG2 = ((i2 & 896) == 256 || ra3Var2.h(yv5Var)) | ra3Var2.g(z);
                Object objO2 = ra3Var2.O();
                if (zG2 || objO2 == lo8Var) {
                    objO2 = new pv5(yv5Var, z, i4);
                    ra3Var2.k0(objO2);
                }
                k58.e(R.string.profile_settings_landscape, (x83) objO2, list, ra3Var2, 0);
                ra3Var2.p(false);
            } else {
                ra3Var2.a0(2042360762);
                ra3Var2.p(false);
            }
            if (m(vd6Var, ra3Var2, i7)) {
                ra3Var2.a0(2042802202);
                ra3Var2.p(false);
            } else {
                ra3Var2.a0(-1181038754);
                List list2 = rc6.b;
                String str = vd6Var.a;
                str.getClass();
                f(vd6Var, yv5Var, q05Var, R.string.profile_camera_cutout_title, R.drawable.ic_resize, R.string.profile_settings_size_and_position, R.string.profile_settings_size_and_position_description, "edit_capsule_params/".concat(str), ra3Var, i6 | 72 | (i5 & 112) | (i5 & 896));
                ra3Var2 = ra3Var;
                ra3Var2.p(false);
            }
            Object objO3 = ra3Var2.O();
            if (objO3 == lo8Var) {
                Integer numValueOf = Integer.valueOf(R.drawable.ic_collapsed_size_cutout);
                Integer numValueOf2 = Integer.valueOf(R.string.collapsed_size_cutout);
                r67 r67Var = r67.U;
                objO3 = qz8.l(new p67(numValueOf, numValueOf2, null, r67Var, null, null, null, 500), new p67(Integer.valueOf(R.drawable.ic_collapsed_size_dot), Integer.valueOf(R.string.collapsed_size_dot), null, r67Var, null, null, null, 500), new p67(Integer.valueOf(R.drawable.ic_collapsed_size_none), Integer.valueOf(R.string.collapsed_size_none), null, r67Var, null, null, null, 500));
                ra3Var2.k0(objO3);
            }
            List list3 = (List) objO3;
            te1 te1Var2 = te1.W;
            te1 te1Var3 = te1.X;
            te1 te1Var4 = te1.Y;
            List listL = qz8.l(te1Var2, te1Var3, te1Var4);
            te1 te1Var5 = vd6Var2.u;
            boolean z6 = (i2 & 896) == 256 || ra3Var2.h(obj);
            Object objO4 = ra3Var2.O();
            if (z6 || objO4 == lo8Var) {
                objO4 = new ov5(yv5Var, 2);
                ra3Var2.k0(objO4);
            }
            b(R.string.collapsed_size_title, list3, listL, te1Var5, te1Var2, true, (z83) objO4, ra3Var, 221568);
            boolean z7 = te1Var != te1Var4;
            ij1 ij1VarC = i29.c(581048740, new qv5(vd6Var2, obj, i4), ra3Var);
            ih1 ih1Var = ih1.a;
            o58.a(ih1Var, z7, null, ij1VarC, ra3Var, 3078);
            o58.a(ih1Var, te1Var == te1Var2 && vd6Var2.j > 0.0f, null, i29.c(1498361485, new qv5(vd6Var, obj, i3), ra3Var), ra3Var, 3078);
        } else {
            vd6Var2 = vd6Var;
            obj = yv5Var;
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new rv5(vd6Var2, obj, q05Var, i, 0);
        }
    }

    public static final void d(vd6 vd6Var, yv5 yv5Var, q05 q05Var, ra3 ra3Var, int i) {
        ra3 ra3Var2 = ra3Var;
        ra3Var2.c0(1800213706);
        int i2 = i | (ra3Var2.h(vd6Var) ? 32 : 16) | (ra3Var2.h(yv5Var) ? 256 : 128) | (ra3Var2.h(q05Var) ? 2048 : 1024);
        int i3 = 1;
        if (ra3Var2.R(i2 & 1, (i2 & 1171) != 1170)) {
            dc2 dc2Var = (dc2) ra3Var2.j(ol1.h);
            Object objO = ra3Var2.O();
            lo8 lo8Var = wk1.a;
            if (objO == lo8Var) {
                Integer numValueOf = Integer.valueOf(R.drawable.ic_island_mode_0);
                Integer numValueOf2 = Integer.valueOf(R.string.profile_capsule_mode_short_0);
                r67 r67Var = r67.U;
                objO = qz8.l(new p67(numValueOf, numValueOf2, null, r67Var, null, null, null, 500), new p67(Integer.valueOf(R.drawable.ic_island_mode_1), Integer.valueOf(R.string.profile_capsule_mode_short_1), null, r67Var, null, null, null, 500));
                ra3Var2.k0(objO);
            }
            int i4 = i2 >> 3;
            int i5 = i4 & 14;
            boolean zM = m(vd6Var, ra3Var2, 8 | i5);
            ij1 ij1VarC = i29.c(-449805810, new sv5((List) objO, vd6Var, yv5Var, i3), ra3Var2);
            ih1 ih1Var = ih1.a;
            o58.a(ih1Var, !zM, null, ij1VarC, ra3Var2, 3078);
            o58.a(ih1Var, !zM && ch2.a(dc2Var.A0(vd6Var.c), 600.0f) > 0, null, i29.c(965258245, new qv5(vd6Var, yv5Var, 4), ra3Var2), ra3Var2, 3078);
            List list = sc6.b;
            String str = vd6Var.a;
            str.getClass();
            f(vd6Var, yv5Var, q05Var, R.string.title_other, R.drawable.ic_capsule_expanded_radius, R.string.profile_settings_corner_radius, R.string.profile_settings_corner_radius_description, "edit_capsule_corner_radius/".concat(str), ra3Var, i5 | 72 | (i4 & 112) | (i4 & 896));
            ra3Var2 = ra3Var;
            boolean z = vd6Var.t;
            boolean zG = ra3Var2.g(z);
            Object objO2 = ra3Var2.O();
            if (zG || objO2 == lo8Var) {
                objO2 = qz8.k(new tm7(R.string.profile_tap_outside_closes_title, R.string.profile_tap_outside_closes_description, z, false, true, new ov5(yv5Var, 6)));
                ra3Var2.k0(objO2);
            }
            List list2 = (List) objO2;
            if ((i2 & 896) != 256 && !ra3Var2.h(yv5Var)) {
                i3 = 0;
            }
            Object objO3 = ra3Var2.O();
            if (i3 != 0 || objO3 == lo8Var) {
                objO3 = new mv5(yv5Var, 2);
                ra3Var2.k0(objO3);
            }
            k58.e(R.string.settings_capsule_behavior, (x83) objO3, list2, ra3Var2, 0);
        } else {
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new rv5(vd6Var, yv5Var, q05Var, i, 2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:55:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:56:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:59:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:60:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:66:0x0203  */
    /* JADX WARN: Code duplicated, block: B:73:0x0234  */
    /* JADX WARN: Code duplicated, block: B:77:0x0242  */
    public static final void e(vd6 vd6Var, yv5 yv5Var, ra3 ra3Var, int i) {
        lo8 lo8Var;
        boolean z;
        boolean z2;
        boolean z3;
        boolean zG;
        Object objO;
        boolean z4;
        boolean z5;
        boolean zG2;
        Object objO2;
        ra3 ra3Var2 = ra3Var;
        ra3Var2.c0(1784866783);
        int i2 = (ra3Var2.h(vd6Var) ? 32 : 16) | i | (ra3Var2.h(yv5Var) ? 256 : 128);
        int i3 = 0;
        if (ra3Var2.R(i2 & 1, (i2 & 147) != 146)) {
            sd6 sd6Var = (sd6) ra3Var2.j(xq7.d);
            Object objO3 = ra3Var2.O();
            r67 r67Var = r67.U;
            lo8 lo8Var2 = wk1.a;
            if (objO3 == lo8Var2) {
                objO3 = qz8.l(new p67(Integer.valueOf(R.drawable.ic_capsule_direction_left), Integer.valueOf(R.string.mini_capsule_alignment_left), null, r67Var, null, null, null, 500), new p67(Integer.valueOf(R.drawable.ic_capsule_direction_center), Integer.valueOf(R.string.mini_capsule_alignment_center), null, r67Var, null, null, null, 500), new p67(Integer.valueOf(R.drawable.ic_capsule_direction_right), Integer.valueOf(R.string.mini_capsule_alignment_right), null, r67Var, null, null, null, 500));
                ra3Var2.k0(objO3);
            }
            List list = (List) objO3;
            Object objO4 = ra3Var2.O();
            if (objO4 == lo8Var2) {
                objO4 = qz8.l(new p67(Integer.valueOf(R.drawable.ic_mini_shape_round), Integer.valueOf(R.string.profile_mini_shape_round), null, r67Var, null, null, null, 500), new p67(Integer.valueOf(R.drawable.ic_mini_shape_squircle), Integer.valueOf(R.string.profile_mini_shape_squircle), null, r67Var, null, null, null, 500));
                ra3Var2.k0(objO4);
            }
            List list2 = (List) objO4;
            Boolean bool = Boolean.FALSE;
            List listL = qz8.l(bool, Boolean.TRUE);
            Boolean boolValueOf = Boolean.valueOf(vd6Var.w);
            int i4 = i2 & 896;
            boolean z6 = i4 == 256 || ra3Var2.h(yv5Var);
            Object objO5 = ra3Var2.O();
            int i5 = 3;
            if (z6 || objO5 == lo8Var2) {
                objO5 = new ov5(yv5Var, i5);
                ra3Var2.k0(objO5);
            }
            b(R.string.profile_mini_shape_title, list2, listL, boolValueOf, bool, false, (z83) objO5, ra3Var, 221568);
            boolean zM = m(vd6Var, ra3Var, ((i2 >> 3) & 14) | 8);
            ij1 ij1VarC = i29.c(831905315, new sv5(list, vd6Var, yv5Var, i3), ra3Var);
            ih1 ih1Var = ih1.a;
            o58.a(ih1Var, !zM, null, ij1VarC, ra3Var, 3078);
            o58.a(ih1Var, !zM && vd6Var.n == vr4.U, null, i29.c(1775396826, new qv5(vd6Var, yv5Var, 2), ra3Var), ra3Var, 3078);
            float f = vd6Var.o;
            boolean z7 = i4 == 256 || ra3Var.h(yv5Var);
            Object objO6 = ra3Var.O();
            if (z7) {
                lo8Var = lo8Var2;
            } else {
                lo8Var = lo8Var2;
                if (objO6 == lo8Var) {
                }
                lo8 lo8Var3 = lo8Var;
                k(R.string.mini_capsule_scale_title, f, 1.0f, 1.0f, 2.0f, 0.05f, (z83) objO6, ra3Var, 224640);
                ra3Var2 = ra3Var;
                if (vd6Var.o > 1.0f) {
                    z = true;
                } else {
                    z = false;
                }
                o58.a(ih1Var, z, null, i29.c(-47790437, new qv5(vd6Var, yv5Var, i5), ra3Var2), ra3Var2, 3078);
                z2 = vd6Var.q;
                if (sd6Var.n == de6.W) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                zG = ra3Var2.g(z2) | ra3Var2.g(z3);
                objO = ra3Var2.O();
                if (!zG || objO == lo8Var3) {
                    boolean z8 = z3;
                    tm7 tm7Var = new tm7(R.string.mini_capsule_fade_animation_enabled_title, R.string.mini_capsule_fade_animation_enabled_description, z2, z8, true, new ov5(yv5Var, 5));
                    z4 = z8;
                    objO = qz8.k(tm7Var);
                    ra3Var2.k0(objO);
                } else {
                    z4 = z3;
                }
                List list3 = (List) objO;
                if (i4 != 256 || ra3Var2.h(yv5Var)) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                zG2 = z5 | ra3Var2.g(z4);
                objO2 = ra3Var2.O();
                if (zG2 || objO2 == lo8Var3) {
                    objO2 = new pv5(yv5Var, z4, 1);
                    ra3Var2.k0(objO2);
                }
                k58.e(R.string.title_other, (x83) objO2, list3, ra3Var2, 0);
            }
            objO6 = new ov5(yv5Var, 4);
            ra3Var.k0(objO6);
            lo8 lo8Var4 = lo8Var;
            k(R.string.mini_capsule_scale_title, f, 1.0f, 1.0f, 2.0f, 0.05f, (z83) objO6, ra3Var, 224640);
            ra3Var2 = ra3Var;
            if (vd6Var.o > 1.0f) {
                z = true;
            } else {
                z = false;
            }
            o58.a(ih1Var, z, null, i29.c(-47790437, new qv5(vd6Var, yv5Var, i5), ra3Var2), ra3Var2, 3078);
            z2 = vd6Var.q;
            if (sd6Var.n == de6.W) {
                z3 = true;
            } else {
                z3 = false;
            }
            zG = ra3Var2.g(z2) | ra3Var2.g(z3);
            objO = ra3Var2.O();
            if (zG) {
                boolean z9 = z3;
                tm7 tm7Var2 = new tm7(R.string.mini_capsule_fade_animation_enabled_title, R.string.mini_capsule_fade_animation_enabled_description, z2, z9, true, new ov5(yv5Var, 5));
                z4 = z9;
                objO = qz8.k(tm7Var2);
                ra3Var2.k0(objO);
            } else {
                boolean z10 = z3;
                tm7 tm7Var3 = new tm7(R.string.mini_capsule_fade_animation_enabled_title, R.string.mini_capsule_fade_animation_enabled_description, z2, z10, true, new ov5(yv5Var, 5));
                z4 = z10;
                objO = qz8.k(tm7Var3);
                ra3Var2.k0(objO);
            }
            List list4 = (List) objO;
            if (i4 != 256) {
                z5 = true;
            } else {
                z5 = true;
            }
            zG2 = z5 | ra3Var2.g(z4);
            objO2 = ra3Var2.O();
            if (zG2) {
                objO2 = new pv5(yv5Var, z4, 1);
                ra3Var2.k0(objO2);
            } else {
                objO2 = new pv5(yv5Var, z4, 1);
                ra3Var2.k0(objO2);
            }
            k58.e(R.string.title_other, (x83) objO2, list4, ra3Var2, 0);
        } else {
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new ow4(i, vd6Var, yv5Var, 21);
        }
    }

    public static final void f(final vd6 vd6Var, final yv5 yv5Var, final q05 q05Var, final int i, final int i2, final int i3, final int i4, final String str, ra3 ra3Var, final int i5) {
        int i6;
        Object obj;
        ra3Var.c0(-42289030);
        if ((i5 & 6) == 0) {
            i6 = ((i5 & 8) == 0 ? ra3Var.f(vd6Var) : ra3Var.h(vd6Var) ? 4 : 2) | i5;
        } else {
            i6 = i5;
        }
        if ((i5 & 48) == 0) {
            i6 |= (i5 & 64) == 0 ? ra3Var.f(yv5Var) : ra3Var.h(yv5Var) ? 32 : 16;
        }
        if ((i5 & 384) == 0) {
            i6 |= ra3Var.h(q05Var) ? 256 : 128;
        }
        if ((i5 & 3072) == 0) {
            i6 |= ra3Var.d(i) ? 2048 : 1024;
        }
        if ((i5 & 24576) == 0) {
            i6 |= ra3Var.d(i2) ? 16384 : 8192;
        }
        if ((196608 & i5) == 0) {
            i6 |= ra3Var.d(i3) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND;
        }
        if ((1572864 & i5) == 0) {
            i6 |= ra3Var.d(i4) ? 1048576 : 524288;
        }
        if ((12582912 & i5) == 0) {
            obj = str;
            i6 |= ra3Var.f(obj) ? 8388608 : 4194304;
        } else {
            obj = str;
        }
        int i7 = i6;
        if (ra3Var.R(i7 & 1, (i7 & 4793491) != 4793490)) {
            sd6 sd6Var = (sd6) ra3Var.j(xq7.d);
            dt7 dt7Var = (dt7) ra3Var.j(xq7.f);
            boolean zH = ra3Var.h(sd6Var) | ((i7 & 14) == 4 || ((i7 & 8) != 0 && ra3Var.h(vd6Var))) | ((i7 & 112) == 32 || ((i7 & 64) != 0 && ra3Var.h(yv5Var))) | ra3Var.h(q05Var) | ((i7 & 29360128) == 8388608) | ra3Var.h(dt7Var);
            Object objO = ra3Var.O();
            lo8 lo8Var = wk1.a;
            if (zH || objO == lo8Var) {
                in0 in0Var = new in0(sd6Var, vd6Var, yv5Var, q05Var, obj, dt7Var, 1);
                ra3Var.k0(in0Var);
                objO = in0Var;
            }
            List listK = qz8.k(new sm7(i3, i4, (x83) objO, null, Integer.valueOf(i2), null, 104));
            Object objO2 = ra3Var.O();
            if (objO2 == lo8Var) {
                objO2 = new gg1(2);
                ra3Var.k0(objO2);
            }
            k58.e(i, (x83) objO2, listK, ra3Var, ((i7 >> 9) & 14) | 560);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new n93() { // from class: uv5
                @Override // defpackage.n93
                public final Object k(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    gs9.f(vd6Var, yv5Var, q05Var, i, i2, i3, i4, str, (ra3) obj2, hv9.j(i5 | 1));
                    return mm7.a;
                }
            };
        }
    }

    public static final void g(int i, ra3 ra3Var, boolean z) {
        ra3 ra3Var2 = ra3Var;
        ra3Var2.c0(-1725504259);
        int i2 = i | (ra3Var.g(z) ? 4 : 2);
        if (ra3Var2.R(i2 & 1, (i2 & 3) != 2)) {
            iu4 iu4Var = iu4.b;
            lu4 lu4VarE = ln8.e(nt6.c(ze9.l(iu4Var, 16.0f, 14.0f, 16.0f, 0.0f), 1.0f), sq1.Y.U);
            i07 i07Var = jn4.a;
            lu4 lu4VarJ = ze9.j(r48.d(lu4VarE, ((hn4) ra3Var2.j(i07Var)).a.D, ej9.a), 22.0f, 22.0f);
            hh1 hh1VarA = gh1.a(i18.c, ro3.i0, ra3Var2, 48);
            int iHashCode = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL = ra3Var2.l();
            lu4 lu4VarD = x29.d(ra3Var2, lu4VarJ);
            qk1.h.getClass();
            ra3Var2.e0();
            if (ra3Var2.S) {
                ra3Var2.k(u64.M0);
            } else {
                ra3Var2.n0();
            }
            t58.e(m7a.a0, ra3Var2, hh1VarA);
            t58.e(m7a.Z, ra3Var2, qk5VarL);
            t58.e(m7a.b0, ra3Var2, Integer.valueOf(iHashCode));
            t58.d(ra3Var2);
            t58.e(m7a.Y, ra3Var2, lu4VarD);
            i(i2 & 14, ra3Var2, z);
            nc7.b(p6a.c(R.string.profile_not_on_screen_message, ra3Var2), ze9.m(iu4Var, 0.0f, 22.0f, 0.0f, 0.0f, 13), ((hn4) ra3Var2.j(i07Var)).a.q, null, 0L, null, null, 0L, new z87(3), 0L, 0, false, 0, 0, ((hn4) ra3Var2.j(i07Var)).b.k, ra3Var, 0, 0, 130040);
            ra3Var2 = ra3Var;
            ra3Var2.p(true);
        } else {
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new io2(i, 6, z);
        }
    }

    public static final void h(yv5 yv5Var, q05 q05Var, ra3 ra3Var, int i) {
        yv5 yv5Var2;
        int i2;
        final q05 q05Var2 = q05Var;
        ra3Var.c0(1504054104);
        int i3 = i | 2 | (ra3Var.h(q05Var2) ? 32 : 16);
        if (ra3Var.R(i3 & 1, (i3 & 19) != 18)) {
            ra3Var.W();
            if ((i & 1) == 0 || ra3Var.A()) {
                ju7 ju7VarA = if4.a(ra3Var);
                if (ju7VarA == null) {
                    ev2.r("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    return;
                } else {
                    yv5Var2 = (yv5) fz8.c(m26.a(yv5.class), ju7VarA, o3a.c(iz8.d(ju7VarA), ra3Var), iz8.c(ju7VarA), ra3Var);
                    i2 = i3 & (-15);
                }
            } else {
                ra3Var.U();
                i2 = i3 & (-15);
                yv5Var2 = yv5Var;
            }
            ra3Var.q();
            xl4.b(yv5Var2.i, q05Var2, ra3Var, i2 & 112);
            oy4 oy4VarC = a5a.c(yv5Var2.d, ra3Var);
            final oy4 oy4VarC2 = a5a.c(yv5Var2.e, ra3Var);
            final oy4 oy4VarC3 = a5a.c(yv5Var2.f, ra3Var);
            final oy4 oy4VarC4 = a5a.c(yv5Var2.g, ra3Var);
            final boolean zBooleanValue = ((Boolean) ra3Var.j(xq7.g)).booleanValue();
            Object[] objArr = new Object[0];
            Object objO = ra3Var.O();
            Object obj = wk1.a;
            if (objO == obj) {
                objO = new ba5(15);
                ra3Var.k0(objO);
            }
            final gi5 gi5Var = (gi5) iw9.c(objArr, (x83) objO, ra3Var, 48);
            Object objO2 = ra3Var.O();
            if (objO2 == obj) {
                objO2 = new rt5(0, false, false, false);
                ra3Var.k0(objO2);
            }
            final rt5 rt5Var = (rt5) objO2;
            Float fValueOf = Float.valueOf(0.0f);
            wc7 wc7VarC = caa.c(ra3Var);
            hd7 hd7Var = ((hn4) ra3Var.j(jn4.a)).b.h;
            dc2 dc2Var = (dc2) ra3Var.j(ol1.h);
            boolean zF = ra3Var.f(wc7VarC) | ra3Var.f(hd7Var) | ra3Var.f(dc2Var);
            Object objO3 = ra3Var.O();
            if (zF || objO3 == obj) {
                objO3 = Float.valueOf(((int) (wc7.a(wc7VarC, "00", f9a.i(hd7Var, dc2Var.s0(100.0f)), 1, 0L, 996).c >> 32)) / 100.0f);
                ra3Var.k0(objO3);
            }
            final ch5 ch5Var = new ch5(fValueOf, Float.valueOf(((Number) objO3).floatValue()));
            final vd6 vd6Var = (vd6) oy4VarC.getValue();
            q05Var2 = q05Var;
            final yv5 yv5Var3 = yv5Var2;
            g69.b(i29.c(1050952608, new o93() { // from class: nv5
                @Override // defpackage.o93
                public final Object h(Object obj2, Object obj3, Object obj4) {
                    ra3 ra3Var2 = (ra3) obj3;
                    int iIntValue = ((Integer) obj4).intValue();
                    ((ih1) obj2).getClass();
                    if (ra3Var2.R(iIntValue & 1, (iIntValue & 17) != 16)) {
                        xz2 xz2Var = nt6.c;
                        vd6 vd6Var2 = vd6Var;
                        boolean z = vd6Var2 != null;
                        q05 q05Var3 = q05Var2;
                        yv5 yv5Var4 = yv5Var3;
                        gf5.e(xz2Var, z, null, i29.c(-1781726912, new rv5(q05Var3, vd6Var2, yv5Var4), ra3Var2), i29.c(-1703605823, new tv5(vd6Var2, gi5Var, yv5Var4, q05Var3, zBooleanValue, rt5Var, ch5Var, oy4VarC3, oy4VarC2, oy4VarC4), ra3Var2), ra3Var2, 27654, 4);
                    } else {
                        ra3Var2.U();
                    }
                    return mm7.a;
                }
            }, ra3Var), ra3Var, 6);
        } else {
            ra3Var.U();
            yv5Var2 = yv5Var;
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new ow4(i, yv5Var2, q05Var2, 20);
        }
    }

    public static final void i(int i, ra3 ra3Var, boolean z) {
        ra3 ra3Var2;
        ra3Var.c0(-558863764);
        int i2 = (ra3Var.g(z) ? 4 : 2) | i;
        if (ra3Var.R(i2 & 1, (i2 & 3) != 2)) {
            float fFloatValue = ((Configuration) ra3Var.j(id.a)).orientation == 2 ? -90.0f : 0.0f;
            float f = z ? -90.0f : 0.0f;
            lo8 lo8Var = wk1.a;
            if (fFloatValue == f) {
                ra3Var.a0(-197155952);
                ra3Var.p(false);
                ra3Var2 = ra3Var;
            } else {
                ra3Var.a0(-1816833176);
                lv3 lv3VarD = q5a.d("rotateHint", ra3Var, 0);
                boolean zC = ra3Var.c(fFloatValue) | ra3Var.c(f);
                Object objO = ra3Var.O();
                if (zC || objO == lo8Var) {
                    objO = new tj1(fFloatValue, f, 3);
                    ra3Var.k0(objO);
                }
                q44 q44Var = new q44();
                ((z83) objO).n(q44Var);
                ra3Var2 = ra3Var;
                fFloatValue = ((Number) q5a.a(lv3VarD, fFloatValue, fFloatValue, u2a.b(new r44(q44Var), null, 0L, 6), "rotateHintAngle", ra3Var2, 28680, 0).W.getValue()).floatValue();
                ra3Var2.p(false);
            }
            i07 i07Var = jn4.a;
            long j = ((hn4) ra3Var2.j(i07Var)).a.a;
            lu4 lu4VarD = r48.d(nt6.i(iu4.b, 72.0f), ((hn4) ra3Var2.j(i07Var)).a.h, sq1.Z.U);
            boolean zC2 = ra3Var2.c(fFloatValue) | ra3Var2.e(j);
            Object objO2 = ra3Var2.O();
            if (zC2 || objO2 == lo8Var) {
                objO2 = new n41(fFloatValue, j, 10);
                ra3Var2.k0(objO2);
            }
            naa.a(lu4VarD, (z83) objO2, ra3Var2, 0);
        } else {
            ra3Var2 = ra3Var;
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new io2(i, 7, z);
        }
    }

    /* JADX WARN: Code duplicated, block: B:124:0x0363  */
    /* JADX WARN: Code duplicated, block: B:131:0x0375 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:135:0x0381 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:138:0x03a2  */
    /* JADX WARN: Code duplicated, block: B:141:0x0419  */
    /* JADX WARN: Code duplicated, block: B:142:0x041d  */
    /* JADX WARN: Code duplicated, block: B:168:0x0507  */
    /* JADX WARN: Code duplicated, block: B:171:0x050d  */
    /* JADX WARN: Code duplicated, block: B:172:0x051b  */
    /* JADX WARN: Code duplicated, block: B:176:0x058f  */
    /* JADX WARN: Code duplicated, block: B:177:0x0595  */
    /* JADX WARN: Code duplicated, block: B:180:0x05c5  */
    /* JADX WARN: Code duplicated, block: B:210:0x06d3  */
    /* JADX WARN: Code duplicated, block: B:213:0x06d8  */
    /* JADX WARN: Code duplicated, block: B:214:0x06e0  */
    /* JADX WARN: Code duplicated, block: B:218:0x073b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:219:0x073d  */
    /* JADX WARN: Code duplicated, block: B:222:0x0755 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:223:0x0757  */
    /* JADX WARN: Code duplicated, block: B:226:0x0777  */
    /* JADX WARN: Code duplicated, block: B:228:0x0783  */
    /* JADX WARN: Code duplicated, block: B:229:0x07a0  */
    /* JADX WARN: Code duplicated, block: B:231:0x07d6  */
    /* JADX WARN: Code duplicated, block: B:233:0x07f7  */
    /* JADX WARN: Code duplicated, block: B:234:0x0801  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v1, types: [ra3] */
    /* JADX WARN: Type inference failed for: r12v10 */
    /* JADX WARN: Type inference failed for: r12v22, types: [ra3] */
    /* JADX WARN: Type inference failed for: r12v23 */
    /* JADX WARN: Type inference failed for: r12v24 */
    /* JADX WARN: Type inference failed for: r12v25 */
    /* JADX WARN: Type inference failed for: r12v26 */
    /* JADX WARN: Type inference failed for: r12v27 */
    /* JADX WARN: Type inference failed for: r12v28 */
    /* JADX WARN: Type inference failed for: r12v6, types: [ra3] */
    /* JADX WARN: Type inference failed for: r12v7, types: [ra3] */
    /* JADX WARN: Type inference failed for: r20v1 */
    /* JADX WARN: Type inference failed for: r3v16, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v17, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v19, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v35 */
    /* JADX WARN: Type inference failed for: r3v36 */
    /* JADX WARN: Type inference failed for: r3v37 */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v20, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r8v24 */
    public static final void j(final qx0 qx0Var, lu4 lu4Var, final y31 y31Var, ra3 ra3Var, int i) {
        ?? r12;
        Object obj;
        boolean z;
        ?? r13;
        xj1 xj1Var;
        ck5 ck5Var;
        t70 t70Var;
        xj1 xj1Var2;
        long j;
        long j2;
        xj1 xj1Var3;
        xj1 xj1Var4;
        b30 b30Var;
        y31 y31Var2;
        boolean z2;
        boolean z3;
        Object objO;
        int i2;
        ?? r8;
        Object obj2;
        pq3 pq3Var;
        iu4 iu4Var;
        zf zfVar;
        e04 e04Var;
        boolean zH;
        Object obj3;
        boolean zH2;
        Object obj4;
        lu4 lu4VarB;
        ?? r3;
        long j3;
        ye yeVar;
        ?? r4;
        ye yeVar2;
        char c;
        ?? r5;
        y31 y31Var3;
        boolean z4;
        boolean z5;
        Object objO2;
        lo8 lo8Var;
        int i3;
        lo8 lo8Var2;
        xj1 xj1Var5;
        Object obj5;
        e04 e04Var2;
        String str;
        zg5 zg5VarB;
        qx0 qx0Var2;
        boolean z6;
        int i4;
        boolean z7;
        Object obj6;
        final mr6 mr6Var;
        ra3 ra3Var2 = ra3Var;
        xj1 xj1Var6 = m7a.Y;
        xj1 xj1Var7 = m7a.b0;
        xj1 xj1Var8 = m7a.Z;
        xj1 xj1Var9 = m7a.a0;
        b30 b30Var2 = ro3.V;
        b30 b30Var3 = ro3.Z;
        qx0Var.getClass();
        lu4Var.getClass();
        y31Var.getClass();
        List<mr6> list = y31Var.b;
        k21 k21Var = y31Var.a;
        ra3Var2.c0(-672505186);
        int i5 = (i & 6) == 0 ? ((i & 8) == 0 ? ra3Var2.f(qx0Var) : ra3Var2.h(qx0Var) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i5 |= ra3Var2.f(lu4Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i5 |= (i & 512) == 0 ? ra3Var2.f(y31Var) : ra3Var2.h(y31Var) ? 256 : 128;
        }
        if (ra3Var2.R(i5 & 1, (i5 & 147) != 146)) {
            pg1 pg1Var = (pg1) ra3Var2.j(xq7.a);
            dt7 dt7Var = (dt7) ra3Var2.j(xq7.f);
            dk5 dk5Var = (dk5) ra3Var2.j(xq7.e);
            Context context = (Context) ra3Var2.j(id.b);
            dc2 dc2Var = (dc2) ra3Var2.j(ol1.h);
            int i6 = i5;
            oy4 oy4VarC = a5a.c(qx0Var.P, ra3Var2);
            boolean zD = j89.d(ra3Var2);
            final dt7 dt7Var2 = dt7Var;
            Object objO3 = ra3Var2.O();
            lo8 lo8Var3 = wk1.a;
            Object obj7 = objO3;
            if (objO3 == lo8Var3) {
                ji5 ji5VarK = a5a.k(new ch2(0.0f));
                ra3Var2.k0(ji5VarK);
                obj7 = ji5VarK;
            }
            oy4 oy4Var = (oy4) obj7;
            float fC = dc2Var.C(st6.m);
            boolean zD2 = ra3Var2.d(k21Var.q.ordinal()) | ra3Var2.c(fC);
            Object objO4 = ra3Var2.O();
            Object obj8 = objO4;
            if (zD2 || objO4 == lo8Var3) {
                er3 er3Var = k21Var.q;
                int i7 = ln4.i(fC);
                dk5Var.getClass();
                zf zfVarA = dk5.a(er3Var, i7);
                ra3Var2.k0(zfVarA);
                obj8 = zfVarA;
            }
            zf zfVar2 = (zf) obj8;
            boolean zE = ra3Var2.e(k21Var.r) | ra3Var2.g(k21Var.s);
            Object objO5 = ra3Var2.O();
            if (zE || objO5 == lo8Var3) {
                if1 if1VarB = pg1Var.b(Boolean.valueOf(k21Var.s), Long.valueOf(k21Var.r));
                ra3Var2.k0(if1VarB);
                obj = if1VarB;
            } else {
                obj = objO5;
            }
            if1 if1Var = (if1) obj;
            jr3 jr3Var = k21Var.o;
            long jB = if1Var.b(zD);
            long jC = if1Var.c(zD);
            long j4 = sh9.b(context).p;
            long j5 = jC;
            long j6 = sh9.b(context).q;
            long j7 = j4;
            jr3 jr3Var2 = jr3Var;
            qz6 qz6VarB = wj.b((k21Var.p + 100.0f) / 100.0f, u2a.f(250, 0, nm2.a, 2), "shortcutScale", ra3Var, 3072, 20);
            Object objO6 = ra3Var.O();
            Object obj9 = objO6;
            if (objO6 == lo8Var3) {
                ck5 ck5Var2 = new ck5(zfVar2);
                ra3Var.k0(ck5Var2);
                obj9 = ck5Var2;
            }
            ck5 ck5Var3 = (ck5) obj9;
            jr3 jr3Var3 = k21Var.o;
            jr3 jr3Var4 = jr3.V;
            boolean z8 = jr3Var3 == jr3Var4;
            pq3 pq3Var2 = k21Var.d1;
            if (z8) {
                j7 = j5;
            }
            if (z8) {
                j6 = jB;
            }
            boolean zH3 = ra3Var.h(context);
            Object objO7 = ra3Var.O();
            int i8 = 5;
            Object obj10 = objO7;
            if (zH3 || objO7 == lo8Var3) {
                mz mzVar = new mz(oy4Var, context, i8);
                ra3Var.k0(mzVar);
                obj10 = mzVar;
            }
            lu4 lu4VarC = ld9.c(lu4Var, (z83) obj10);
            sn4 sn4VarD = o70.d(b30Var2, false);
            int iHashCode = Long.hashCode(ra3Var.T);
            qk5 qk5VarL = ra3Var.l();
            lu4 lu4VarD = x29.d(ra3Var, lu4VarC);
            qk1.h.getClass();
            ra3Var.e0();
            boolean z9 = ra3Var.S;
            zf zfVar3 = zfVar2;
            e04 e04Var3 = u64.M0;
            if (z9) {
                ra3Var.k(e04Var3);
            } else {
                ra3Var.n0();
            }
            t58.e(xj1Var9, ra3Var, sn4VarD);
            t58.e(xj1Var8, ra3Var, qk5VarL);
            xj1 xj1Var10 = xj1Var7;
            hi0.r(iHashCode, ra3Var, xj1Var10, ra3Var);
            xj1 xj1Var11 = xj1Var6;
            t58.e(xj1Var11, ra3Var, lu4VarD);
            iu4 iu4Var2 = iu4.b;
            lu4 lu4VarC2 = nt6.c(nt6.e(iu4Var2, 48.0f), 1.0f);
            iu4 iu4Var3 = iu4Var2;
            t70 t70Var2 = t70.a;
            jr3 jr3Var5 = jr3Var4;
            lu4 lu4VarA = t70Var2.a(lu4VarC2, b30Var3);
            b30 b30Var4 = b30Var2;
            f96 f96VarA = e96.a(list.size() > 2 ? i18.f : i18.e, ro3.e0, ra3Var, 0);
            int iHashCode2 = Long.hashCode(ra3Var.T);
            qk5 qk5VarL2 = ra3Var.l();
            lu4 lu4VarD2 = x29.d(ra3Var, lu4VarA);
            ra3Var.e0();
            if (ra3Var.S) {
                ra3Var.k(e04Var3);
            } else {
                ra3Var.n0();
            }
            t58.e(xj1Var9, ra3Var, f96VarA);
            t58.e(xj1Var8, ra3Var, qk5VarL2);
            hi0.r(iHashCode2, ra3Var, xj1Var10, ra3Var);
            t58.e(xj1Var11, ra3Var, lu4VarD2);
            b30 b30Var5 = b30Var3;
            t70 t70Var3 = t70Var2;
            ck5 ck5Var4 = ck5Var3;
            long j8 = j7;
            qz6 qz6VarB2 = wj.b(list.size() == 6 ? 0.8f : 1.0f, null, null, ra3Var, 0, 30);
            ra3 ra3Var3 = ra3Var;
            ra3Var3.a0(-521598809);
            ?? r14 = ra3Var3;
            for (final mr6 mr6Var2 : list) {
                int iOrdinal = mr6Var2.d.ordinal();
                if (iOrdinal != 0) {
                    il3 il3Var = ej9.a;
                    if (iOrdinal == 1) {
                        ck5 ck5Var5 = ck5Var4;
                        t70 t70Var4 = t70Var3;
                        pq3 pq3Var3 = pq3Var2;
                        xj1 xj1Var12 = xj1Var10;
                        e04 e04Var4 = e04Var3;
                        lo8 lo8Var4 = lo8Var3;
                        zf zfVar4 = zfVar3;
                        iu4 iu4Var4 = iu4Var3;
                        int i9 = i6;
                        jr3 jr3Var6 = jr3Var5;
                        long j9 = j5;
                        xj1 xj1Var13 = xj1Var8;
                        xj1 xj1Var14 = xj1Var9;
                        xj1 xj1Var15 = xj1Var11;
                        final dt7 dt7Var3 = dt7Var2;
                        long j10 = jB;
                        r14.a0(100528880);
                        boolean zH4 = ((i9 & 14) == 4 || ((i9 & 8) != 0 && r14.h(qx0Var))) | r14.h(dt7Var3) | r14.h(mr6Var2);
                        if ((i9 & 896) != 256) {
                            if ((i9 & 512) != 0) {
                                y31Var3 = y31Var;
                                if (r14.h(y31Var3)) {
                                }
                                z5 = zH4 | z4;
                                objO2 = r14.O();
                                if (z5) {
                                    lo8Var = lo8Var4;
                                } else {
                                    lo8Var = lo8Var4;
                                    if (objO2 != lo8Var) {
                                        xj1Var5 = xj1Var14;
                                        i3 = i9;
                                        lo8Var2 = lo8Var;
                                        obj5 = objO2;
                                    }
                                    lu4 lu4VarL = x79.l((x83) obj5);
                                    float fFloatValue = ((Number) qz6VarB2.getValue()).floatValue();
                                    lu4 lu4VarF = j33.f(r48.d(ln8.e(nt6.i(g0a.b(lu4VarL, fFloatValue, fFloatValue), st6.m).c(qq3.a(pq3Var3, iu4Var4, 0)), new ck5(zfVar4)), j8, il3Var));
                                    sn4 sn4VarD2 = o70.d(b30Var4, false);
                                    int iHashCode3 = Long.hashCode(ra3Var.T);
                                    qk5 qk5VarL3 = ra3Var.l();
                                    lu4 lu4VarD3 = x29.d(ra3Var, lu4VarF);
                                    qk1.h.getClass();
                                    ra3Var.e0();
                                    if (ra3Var.S) {
                                        e04Var2 = e04Var4;
                                        ra3Var.k(e04Var2);
                                    } else {
                                        e04Var2 = e04Var4;
                                        ra3Var.n0();
                                    }
                                    t58.e(xj1Var5, ra3Var, sn4VarD2);
                                    t58.e(xj1Var13, ra3Var, qk5VarL3);
                                    hi0.r(iHashCode3, ra3Var, xj1Var12, ra3Var);
                                    t58.e(xj1Var15, ra3Var, lu4VarD3);
                                    lu4 lu4VarA2 = t70Var4.a(iu4Var4, b30Var5);
                                    float fFloatValue2 = ((Number) qz6VarB.getValue()).floatValue();
                                    lu4 lu4VarQ = nt6.q(g0a.b(lu4VarA2, fFloatValue2, fFloatValue2), 3);
                                    str = mr6Var2.l;
                                    if (str == null) {
                                        str = "";
                                    }
                                    b30Var4 = b30Var4;
                                    zfVar = zfVar4;
                                    ck5Var = ck5Var5;
                                    pq3Var = pq3Var3;
                                    xj1Var = xj1Var13;
                                    j = j10;
                                    t70Var = t70Var4;
                                    long j11 = j6;
                                    xj1Var3 = xj1Var5;
                                    b30Var = b30Var5;
                                    nc7.b(str, lu4VarQ, j11, null, 0L, null, null, 0L, null, 0L, 0, false, 1, 0, ((hn4) ra3Var.j(jn4.a)).b.h, ra3Var, 0, 24576, 114680);
                                    j2 = j11;
                                    r14 = ra3Var;
                                    r14.p(true);
                                    r14.p(false);
                                    dt7Var2 = dt7Var3;
                                    e04Var = e04Var2;
                                    jr3Var2 = jr3Var2;
                                    xj1Var4 = xj1Var15;
                                    jr3Var5 = jr3Var6;
                                    j3 = j9;
                                    i6 = i3;
                                    iu4Var = iu4Var4;
                                    lo8Var3 = lo8Var2;
                                    xj1Var2 = xj1Var12;
                                }
                                final int i10 = 1;
                                xj1Var5 = xj1Var14;
                                i3 = i9;
                                lo8Var2 = lo8Var;
                                final y31 y31Var4 = y31Var3;
                                obj5 = new x83() { // from class: or6
                                    @Override // defpackage.x83
                                    public final Object c() {
                                        int i11 = i10;
                                        mm7 mm7Var = mm7.a;
                                        et7 et7Var = et7.W;
                                        qx0 qx0Var3 = qx0Var;
                                        y31 y31Var5 = y31Var4;
                                        mr6 mr6Var3 = mr6Var2;
                                        dt7 dt7Var4 = dt7Var3;
                                        switch (i11) {
                                            case 0:
                                                dt7Var4.i(et7Var);
                                                tm0 tm0VarB = mr6Var3.b();
                                                if (tm0VarB != null) {
                                                    qx0Var3.b(tm0VarB);
                                                }
                                                if (y31Var5.a.t) {
                                                    qx0Var3.o();
                                                }
                                                break;
                                            case 1:
                                                dt7Var4.i(et7Var);
                                                tm0 tm0VarB2 = mr6Var3.b();
                                                if (tm0VarB2 != null) {
                                                    qx0Var3.b(tm0VarB2);
                                                }
                                                if (y31Var5.a.t) {
                                                    qx0Var3.o();
                                                }
                                                break;
                                            default:
                                                dt7Var4.i(et7Var);
                                                tm0 tm0VarB3 = mr6Var3.b();
                                                if (tm0VarB3 != null) {
                                                    qx0Var3.b(tm0VarB3);
                                                }
                                                if (y31Var5.a.t) {
                                                    qx0Var3.o();
                                                }
                                                break;
                                        }
                                        return mm7Var;
                                    }
                                };
                                r14.k0(obj5);
                                lu4 lu4VarL2 = x79.l((x83) obj5);
                                float fFloatValue3 = ((Number) qz6VarB2.getValue()).floatValue();
                                lu4 lu4VarF2 = j33.f(r48.d(ln8.e(nt6.i(g0a.b(lu4VarL2, fFloatValue3, fFloatValue3), st6.m).c(qq3.a(pq3Var3, iu4Var4, 0)), new ck5(zfVar4)), j8, il3Var));
                                sn4 sn4VarD3 = o70.d(b30Var4, false);
                                int iHashCode4 = Long.hashCode(ra3Var.T);
                                qk5 qk5VarL4 = ra3Var.l();
                                lu4 lu4VarD4 = x29.d(ra3Var, lu4VarF2);
                                qk1.h.getClass();
                                ra3Var.e0();
                                if (ra3Var.S) {
                                    e04Var2 = e04Var4;
                                    ra3Var.k(e04Var2);
                                } else {
                                    e04Var2 = e04Var4;
                                    ra3Var.n0();
                                }
                                t58.e(xj1Var5, ra3Var, sn4VarD3);
                                t58.e(xj1Var13, ra3Var, qk5VarL4);
                                hi0.r(iHashCode4, ra3Var, xj1Var12, ra3Var);
                                t58.e(xj1Var15, ra3Var, lu4VarD4);
                                lu4 lu4VarA3 = t70Var4.a(iu4Var4, b30Var5);
                                float fFloatValue4 = ((Number) qz6VarB.getValue()).floatValue();
                                lu4 lu4VarQ2 = nt6.q(g0a.b(lu4VarA3, fFloatValue4, fFloatValue4), 3);
                                str = mr6Var2.l;
                                if (str == null) {
                                    str = "";
                                }
                                b30Var4 = b30Var4;
                                zfVar = zfVar4;
                                ck5Var = ck5Var5;
                                pq3Var = pq3Var3;
                                xj1Var = xj1Var13;
                                j = j10;
                                t70Var = t70Var4;
                                long j12 = j6;
                                xj1Var3 = xj1Var5;
                                b30Var = b30Var5;
                                nc7.b(str, lu4VarQ2, j12, null, 0L, null, null, 0L, null, 0L, 0, false, 1, 0, ((hn4) ra3Var.j(jn4.a)).b.h, ra3Var, 0, 24576, 114680);
                                j2 = j12;
                                r14 = ra3Var;
                                r14.p(true);
                                r14.p(false);
                                dt7Var2 = dt7Var3;
                                e04Var = e04Var2;
                                jr3Var2 = jr3Var2;
                                xj1Var4 = xj1Var15;
                                jr3Var5 = jr3Var6;
                                j3 = j9;
                                i6 = i3;
                                iu4Var = iu4Var4;
                                lo8Var3 = lo8Var2;
                                xj1Var2 = xj1Var12;
                            } else {
                                y31Var3 = y31Var;
                            }
                            z4 = false;
                            z5 = zH4 | z4;
                            objO2 = r14.O();
                            if (z5) {
                                lo8Var = lo8Var4;
                                if (objO2 != lo8Var) {
                                    xj1Var5 = xj1Var14;
                                    i3 = i9;
                                    lo8Var2 = lo8Var;
                                    obj5 = objO2;
                                }
                                lu4 lu4VarL3 = x79.l((x83) obj5);
                                float fFloatValue5 = ((Number) qz6VarB2.getValue()).floatValue();
                                lu4 lu4VarF3 = j33.f(r48.d(ln8.e(nt6.i(g0a.b(lu4VarL3, fFloatValue5, fFloatValue5), st6.m).c(qq3.a(pq3Var3, iu4Var4, 0)), new ck5(zfVar4)), j8, il3Var));
                                sn4 sn4VarD4 = o70.d(b30Var4, false);
                                int iHashCode5 = Long.hashCode(ra3Var.T);
                                qk5 qk5VarL5 = ra3Var.l();
                                lu4 lu4VarD5 = x29.d(ra3Var, lu4VarF3);
                                qk1.h.getClass();
                                ra3Var.e0();
                                if (ra3Var.S) {
                                    e04Var2 = e04Var4;
                                    ra3Var.k(e04Var2);
                                } else {
                                    e04Var2 = e04Var4;
                                    ra3Var.n0();
                                }
                                t58.e(xj1Var5, ra3Var, sn4VarD4);
                                t58.e(xj1Var13, ra3Var, qk5VarL5);
                                hi0.r(iHashCode5, ra3Var, xj1Var12, ra3Var);
                                t58.e(xj1Var15, ra3Var, lu4VarD5);
                                lu4 lu4VarA4 = t70Var4.a(iu4Var4, b30Var5);
                                float fFloatValue6 = ((Number) qz6VarB.getValue()).floatValue();
                                lu4 lu4VarQ3 = nt6.q(g0a.b(lu4VarA4, fFloatValue6, fFloatValue6), 3);
                                str = mr6Var2.l;
                                if (str == null) {
                                    str = "";
                                }
                                b30Var4 = b30Var4;
                                zfVar = zfVar4;
                                ck5Var = ck5Var5;
                                pq3Var = pq3Var3;
                                xj1Var = xj1Var13;
                                j = j10;
                                t70Var = t70Var4;
                                long j13 = j6;
                                xj1Var3 = xj1Var5;
                                b30Var = b30Var5;
                                nc7.b(str, lu4VarQ3, j13, null, 0L, null, null, 0L, null, 0L, 0, false, 1, 0, ((hn4) ra3Var.j(jn4.a)).b.h, ra3Var, 0, 24576, 114680);
                                j2 = j13;
                                r14 = ra3Var;
                                r14.p(true);
                                r14.p(false);
                                dt7Var2 = dt7Var3;
                                e04Var = e04Var2;
                                jr3Var2 = jr3Var2;
                                xj1Var4 = xj1Var15;
                                jr3Var5 = jr3Var6;
                                j3 = j9;
                                i6 = i3;
                                iu4Var = iu4Var4;
                                lo8Var3 = lo8Var2;
                                xj1Var2 = xj1Var12;
                            } else {
                                lo8Var = lo8Var4;
                            }
                            final int i11 = 1;
                            xj1Var5 = xj1Var14;
                            i3 = i9;
                            lo8Var2 = lo8Var;
                            final y31 y31Var5 = y31Var3;
                            obj5 = new x83() { // from class: or6
                                @Override // defpackage.x83
                                public final Object c() {
                                    int i12 = i11;
                                    mm7 mm7Var = mm7.a;
                                    et7 et7Var = et7.W;
                                    qx0 qx0Var3 = qx0Var;
                                    y31 y31Var6 = y31Var5;
                                    mr6 mr6Var3 = mr6Var2;
                                    dt7 dt7Var4 = dt7Var3;
                                    switch (i12) {
                                        case 0:
                                            dt7Var4.i(et7Var);
                                            tm0 tm0VarB = mr6Var3.b();
                                            if (tm0VarB != null) {
                                                qx0Var3.b(tm0VarB);
                                            }
                                            if (y31Var6.a.t) {
                                                qx0Var3.o();
                                            }
                                            break;
                                        case 1:
                                            dt7Var4.i(et7Var);
                                            tm0 tm0VarB2 = mr6Var3.b();
                                            if (tm0VarB2 != null) {
                                                qx0Var3.b(tm0VarB2);
                                            }
                                            if (y31Var6.a.t) {
                                                qx0Var3.o();
                                            }
                                            break;
                                        default:
                                            dt7Var4.i(et7Var);
                                            tm0 tm0VarB3 = mr6Var3.b();
                                            if (tm0VarB3 != null) {
                                                qx0Var3.b(tm0VarB3);
                                            }
                                            if (y31Var6.a.t) {
                                                qx0Var3.o();
                                            }
                                            break;
                                    }
                                    return mm7Var;
                                }
                            };
                            r14.k0(obj5);
                            lu4 lu4VarL4 = x79.l((x83) obj5);
                            float fFloatValue7 = ((Number) qz6VarB2.getValue()).floatValue();
                            lu4 lu4VarF4 = j33.f(r48.d(ln8.e(nt6.i(g0a.b(lu4VarL4, fFloatValue7, fFloatValue7), st6.m).c(qq3.a(pq3Var3, iu4Var4, 0)), new ck5(zfVar4)), j8, il3Var));
                            sn4 sn4VarD5 = o70.d(b30Var4, false);
                            int iHashCode6 = Long.hashCode(ra3Var.T);
                            qk5 qk5VarL6 = ra3Var.l();
                            lu4 lu4VarD6 = x29.d(ra3Var, lu4VarF4);
                            qk1.h.getClass();
                            ra3Var.e0();
                            if (ra3Var.S) {
                                e04Var2 = e04Var4;
                                ra3Var.k(e04Var2);
                            } else {
                                e04Var2 = e04Var4;
                                ra3Var.n0();
                            }
                            t58.e(xj1Var5, ra3Var, sn4VarD5);
                            t58.e(xj1Var13, ra3Var, qk5VarL6);
                            hi0.r(iHashCode6, ra3Var, xj1Var12, ra3Var);
                            t58.e(xj1Var15, ra3Var, lu4VarD6);
                            lu4 lu4VarA5 = t70Var4.a(iu4Var4, b30Var5);
                            float fFloatValue8 = ((Number) qz6VarB.getValue()).floatValue();
                            lu4 lu4VarQ4 = nt6.q(g0a.b(lu4VarA5, fFloatValue8, fFloatValue8), 3);
                            str = mr6Var2.l;
                            if (str == null) {
                                str = "";
                            }
                            b30Var4 = b30Var4;
                            zfVar = zfVar4;
                            ck5Var = ck5Var5;
                            pq3Var = pq3Var3;
                            xj1Var = xj1Var13;
                            j = j10;
                            t70Var = t70Var4;
                            long j14 = j6;
                            xj1Var3 = xj1Var5;
                            b30Var = b30Var5;
                            nc7.b(str, lu4VarQ4, j14, null, 0L, null, null, 0L, null, 0L, 0, false, 1, 0, ((hn4) ra3Var.j(jn4.a)).b.h, ra3Var, 0, 24576, 114680);
                            j2 = j14;
                            r14 = ra3Var;
                            r14.p(true);
                            r14.p(false);
                            dt7Var2 = dt7Var3;
                            e04Var = e04Var2;
                            jr3Var2 = jr3Var2;
                            xj1Var4 = xj1Var15;
                            jr3Var5 = jr3Var6;
                            j3 = j9;
                            i6 = i3;
                            iu4Var = iu4Var4;
                            lo8Var3 = lo8Var2;
                            xj1Var2 = xj1Var12;
                        } else {
                            y31Var3 = y31Var;
                        }
                        z4 = true;
                        z5 = zH4 | z4;
                        objO2 = r14.O();
                        if (z5) {
                            lo8Var = lo8Var4;
                            if (objO2 != lo8Var) {
                                xj1Var5 = xj1Var14;
                                i3 = i9;
                                lo8Var2 = lo8Var;
                                obj5 = objO2;
                            }
                            lu4 lu4VarL5 = x79.l((x83) obj5);
                            float fFloatValue9 = ((Number) qz6VarB2.getValue()).floatValue();
                            lu4 lu4VarF5 = j33.f(r48.d(ln8.e(nt6.i(g0a.b(lu4VarL5, fFloatValue9, fFloatValue9), st6.m).c(qq3.a(pq3Var3, iu4Var4, 0)), new ck5(zfVar4)), j8, il3Var));
                            sn4 sn4VarD6 = o70.d(b30Var4, false);
                            int iHashCode7 = Long.hashCode(ra3Var.T);
                            qk5 qk5VarL7 = ra3Var.l();
                            lu4 lu4VarD7 = x29.d(ra3Var, lu4VarF5);
                            qk1.h.getClass();
                            ra3Var.e0();
                            if (ra3Var.S) {
                                e04Var2 = e04Var4;
                                ra3Var.k(e04Var2);
                            } else {
                                e04Var2 = e04Var4;
                                ra3Var.n0();
                            }
                            t58.e(xj1Var5, ra3Var, sn4VarD6);
                            t58.e(xj1Var13, ra3Var, qk5VarL7);
                            hi0.r(iHashCode7, ra3Var, xj1Var12, ra3Var);
                            t58.e(xj1Var15, ra3Var, lu4VarD7);
                            lu4 lu4VarA6 = t70Var4.a(iu4Var4, b30Var5);
                            float fFloatValue10 = ((Number) qz6VarB.getValue()).floatValue();
                            lu4 lu4VarQ5 = nt6.q(g0a.b(lu4VarA6, fFloatValue10, fFloatValue10), 3);
                            str = mr6Var2.l;
                            if (str == null) {
                                str = "";
                            }
                            b30Var4 = b30Var4;
                            zfVar = zfVar4;
                            ck5Var = ck5Var5;
                            pq3Var = pq3Var3;
                            xj1Var = xj1Var13;
                            j = j10;
                            t70Var = t70Var4;
                            long j15 = j6;
                            xj1Var3 = xj1Var5;
                            b30Var = b30Var5;
                            nc7.b(str, lu4VarQ5, j15, null, 0L, null, null, 0L, null, 0L, 0, false, 1, 0, ((hn4) ra3Var.j(jn4.a)).b.h, ra3Var, 0, 24576, 114680);
                            j2 = j15;
                            r14 = ra3Var;
                            r14.p(true);
                            r14.p(false);
                            dt7Var2 = dt7Var3;
                            e04Var = e04Var2;
                            jr3Var2 = jr3Var2;
                            xj1Var4 = xj1Var15;
                            jr3Var5 = jr3Var6;
                            j3 = j9;
                            i6 = i3;
                            iu4Var = iu4Var4;
                            lo8Var3 = lo8Var2;
                            xj1Var2 = xj1Var12;
                        } else {
                            lo8Var = lo8Var4;
                        }
                        final int i12 = 1;
                        xj1Var5 = xj1Var14;
                        i3 = i9;
                        lo8Var2 = lo8Var;
                        final y31 y31Var6 = y31Var3;
                        obj5 = new x83() { // from class: or6
                            @Override // defpackage.x83
                            public final Object c() {
                                int i13 = i12;
                                mm7 mm7Var = mm7.a;
                                et7 et7Var = et7.W;
                                qx0 qx0Var3 = qx0Var;
                                y31 y31Var7 = y31Var6;
                                mr6 mr6Var3 = mr6Var2;
                                dt7 dt7Var4 = dt7Var3;
                                switch (i13) {
                                    case 0:
                                        dt7Var4.i(et7Var);
                                        tm0 tm0VarB = mr6Var3.b();
                                        if (tm0VarB != null) {
                                            qx0Var3.b(tm0VarB);
                                        }
                                        if (y31Var7.a.t) {
                                            qx0Var3.o();
                                        }
                                        break;
                                    case 1:
                                        dt7Var4.i(et7Var);
                                        tm0 tm0VarB2 = mr6Var3.b();
                                        if (tm0VarB2 != null) {
                                            qx0Var3.b(tm0VarB2);
                                        }
                                        if (y31Var7.a.t) {
                                            qx0Var3.o();
                                        }
                                        break;
                                    default:
                                        dt7Var4.i(et7Var);
                                        tm0 tm0VarB3 = mr6Var3.b();
                                        if (tm0VarB3 != null) {
                                            qx0Var3.b(tm0VarB3);
                                        }
                                        if (y31Var7.a.t) {
                                            qx0Var3.o();
                                        }
                                        break;
                                }
                                return mm7Var;
                            }
                        };
                        r14.k0(obj5);
                        lu4 lu4VarL6 = x79.l((x83) obj5);
                        float fFloatValue11 = ((Number) qz6VarB2.getValue()).floatValue();
                        lu4 lu4VarF6 = j33.f(r48.d(ln8.e(nt6.i(g0a.b(lu4VarL6, fFloatValue11, fFloatValue11), st6.m).c(qq3.a(pq3Var3, iu4Var4, 0)), new ck5(zfVar4)), j8, il3Var));
                        sn4 sn4VarD7 = o70.d(b30Var4, false);
                        int iHashCode8 = Long.hashCode(ra3Var.T);
                        qk5 qk5VarL8 = ra3Var.l();
                        lu4 lu4VarD8 = x29.d(ra3Var, lu4VarF6);
                        qk1.h.getClass();
                        ra3Var.e0();
                        if (ra3Var.S) {
                            e04Var2 = e04Var4;
                            ra3Var.k(e04Var2);
                        } else {
                            e04Var2 = e04Var4;
                            ra3Var.n0();
                        }
                        t58.e(xj1Var5, ra3Var, sn4VarD7);
                        t58.e(xj1Var13, ra3Var, qk5VarL8);
                        hi0.r(iHashCode8, ra3Var, xj1Var12, ra3Var);
                        t58.e(xj1Var15, ra3Var, lu4VarD8);
                        lu4 lu4VarA7 = t70Var4.a(iu4Var4, b30Var5);
                        float fFloatValue12 = ((Number) qz6VarB.getValue()).floatValue();
                        lu4 lu4VarQ6 = nt6.q(g0a.b(lu4VarA7, fFloatValue12, fFloatValue12), 3);
                        str = mr6Var2.l;
                        if (str == null) {
                            str = "";
                        }
                        b30Var4 = b30Var4;
                        zfVar = zfVar4;
                        ck5Var = ck5Var5;
                        pq3Var = pq3Var3;
                        xj1Var = xj1Var13;
                        j = j10;
                        t70Var = t70Var4;
                        long j16 = j6;
                        xj1Var3 = xj1Var5;
                        b30Var = b30Var5;
                        nc7.b(str, lu4VarQ6, j16, null, 0L, null, null, 0L, null, 0L, 0, false, 1, 0, ((hn4) ra3Var.j(jn4.a)).b.h, ra3Var, 0, 24576, 114680);
                        j2 = j16;
                        r14 = ra3Var;
                        r14.p(true);
                        r14.p(false);
                        dt7Var2 = dt7Var3;
                        e04Var = e04Var2;
                        jr3Var2 = jr3Var2;
                        xj1Var4 = xj1Var15;
                        jr3Var5 = jr3Var6;
                        j3 = j9;
                        i6 = i3;
                        iu4Var = iu4Var4;
                        lo8Var3 = lo8Var2;
                        xj1Var2 = xj1Var12;
                    } else if (iOrdinal != 2) {
                        r14.a0(103978033);
                        r14.p(false);
                        xj1Var = xj1Var8;
                        ck5Var = ck5Var4;
                        t70Var = t70Var3;
                        pq3Var = pq3Var2;
                        xj1Var2 = xj1Var10;
                        lo8Var3 = lo8Var3;
                        zfVar = zfVar3;
                        iu4Var = iu4Var3;
                        j = jB;
                        j3 = j5;
                        j2 = j6;
                        xj1Var3 = xj1Var9;
                        xj1Var4 = xj1Var11;
                        e04Var = e04Var3;
                        b30Var = b30Var5;
                    } else {
                        r14.a0(102033899);
                        boolean zF = r14.f(mr6Var2.s);
                        Object objO8 = r14.O();
                        Object obj11 = objO8;
                        if (zF || objO8 == lo8Var3) {
                            List list2 = xm4.a;
                            wm4 wm4VarA = xm4.a(mr6Var2.s);
                            r14.k0(wm4VarA);
                            obj11 = wm4VarA;
                        }
                        wm4 wm4Var = (wm4) obj11;
                        if (wm4Var instanceof vm4) {
                            r14.a0(-1105079765);
                            vm4 vm4Var = (vm4) wm4Var;
                            zg5VarB = do8.d(mr6Var2.t == 0 ? vm4Var.a : vm4Var.b, r14);
                            r14.p(false);
                        } else {
                            if (!(wm4Var instanceof um4)) {
                                throw j33.c(-1105082153, r14, false);
                            }
                            r14.a0(102434915);
                            zg5VarB = r89.b(mr6Var2.t == 0 ? ((um4) wm4Var).a : ((um4) wm4Var).b, r14, 0);
                            r14.p(false);
                        }
                        xj1 xj1Var16 = xj1Var9;
                        final dt7 dt7Var4 = dt7Var2;
                        boolean zH5 = r14.h(dt7Var4) | r14.h(mr6Var2);
                        if ((i6 & 14) != 4) {
                            if ((i6 & 8) != 0) {
                                qx0Var2 = qx0Var;
                                if (r14.h(qx0Var2)) {
                                }
                                boolean z10 = zH5 | z6;
                                i4 = i6;
                                xj1 xj1Var17 = xj1Var8;
                                zg5 zg5Var = zg5VarB;
                                z7 = z10 | ((i4 & 896) != 256 || ((i4 & 512) != 0 && r14.h(y31Var)));
                                Object objO9 = r14.O();
                                if (!z7 || objO9 == lo8Var3) {
                                    final int i13 = 2;
                                    final qx0 qx0Var3 = qx0Var2;
                                    mr6Var = mr6Var2;
                                    i6 = i4;
                                    obj6 = new x83() { // from class: or6
                                        @Override // defpackage.x83
                                        public final Object c() {
                                            int i14 = i13;
                                            mm7 mm7Var = mm7.a;
                                            et7 et7Var = et7.W;
                                            qx0 qx0Var4 = qx0Var3;
                                            y31 y31Var7 = y31Var;
                                            mr6 mr6Var3 = mr6Var;
                                            dt7 dt7Var5 = dt7Var4;
                                            switch (i14) {
                                                case 0:
                                                    dt7Var5.i(et7Var);
                                                    tm0 tm0VarB = mr6Var3.b();
                                                    if (tm0VarB != null) {
                                                        qx0Var4.b(tm0VarB);
                                                    }
                                                    if (y31Var7.a.t) {
                                                        qx0Var4.o();
                                                    }
                                                    break;
                                                case 1:
                                                    dt7Var5.i(et7Var);
                                                    tm0 tm0VarB2 = mr6Var3.b();
                                                    if (tm0VarB2 != null) {
                                                        qx0Var4.b(tm0VarB2);
                                                    }
                                                    if (y31Var7.a.t) {
                                                        qx0Var4.o();
                                                    }
                                                    break;
                                                default:
                                                    dt7Var5.i(et7Var);
                                                    tm0 tm0VarB3 = mr6Var3.b();
                                                    if (tm0VarB3 != null) {
                                                        qx0Var4.b(tm0VarB3);
                                                    }
                                                    if (y31Var7.a.t) {
                                                        qx0Var4.o();
                                                    }
                                                    break;
                                            }
                                            return mm7Var;
                                        }
                                    };
                                    r14.k0(obj6);
                                } else {
                                    obj6 = objO9;
                                    mr6Var = mr6Var2;
                                    i6 = i4;
                                }
                                lu4 lu4VarL7 = x79.l((x83) obj6);
                                float fFloatValue13 = ((Number) qz6VarB2.getValue()).floatValue();
                                lu4 lu4VarF7 = j33.f(r48.d(ln8.e(nt6.i(g0a.b(lu4VarL7, fFloatValue13, fFloatValue13), st6.m).c(qq3.a(pq3Var2, iu4Var3, 0)), ck5Var4), j5, il3Var));
                                sn4 sn4VarD8 = o70.d(b30Var5, false);
                                long j17 = j5;
                                int iHashCode9 = Long.hashCode(r14.T);
                                qk5 qk5VarL9 = r14.l();
                                lu4 lu4VarD9 = x29.d(r14, lu4VarF7);
                                qk1.h.getClass();
                                r14.e0();
                                if (r14.S) {
                                    r14.k(e04Var3);
                                } else {
                                    r14.n0();
                                }
                                t58.e(xj1Var16, r14, sn4VarD8);
                                t58.e(xj1Var17, r14, qk5VarL9);
                                hi0.r(iHashCode9, r14, xj1Var10, r14);
                                xj1 xj1Var18 = xj1Var11;
                                t58.e(xj1Var18, r14, lu4VarD9);
                                long j18 = jB;
                                uq3.b(zg5Var, mr6Var.s, nt6.i(iu4Var3, ((Number) qz6VarB.getValue()).floatValue() * 24.0f), j18, r14, 8, 0);
                                r14.p(true);
                                r14.p(false);
                                dt7Var2 = dt7Var4;
                                pq3Var = pq3Var2;
                                xj1Var = xj1Var17;
                                j = j18;
                                iu4Var = iu4Var3;
                                ck5Var = ck5Var4;
                                xj1Var4 = xj1Var18;
                                j2 = j6;
                                e04Var = e04Var3;
                                jr3Var5 = jr3Var5;
                                t70Var = t70Var3;
                                j3 = j17;
                                xj1Var3 = xj1Var16;
                                zfVar = zfVar3;
                                b30Var = b30Var5;
                                xj1Var2 = xj1Var10;
                            } else {
                                qx0Var2 = qx0Var;
                            }
                            z6 = false;
                            boolean z11 = zH5 | z6;
                            i4 = i6;
                            xj1 xj1Var19 = xj1Var8;
                            zg5 zg5Var2 = zg5VarB;
                            z7 = z11 | ((i4 & 896) != 256 || ((i4 & 512) != 0 && r14.h(y31Var)));
                            Object objO10 = r14.O();
                            if (z7) {
                                final int i14 = 2;
                                final qx0 qx0Var4 = qx0Var2;
                                mr6Var = mr6Var2;
                                i6 = i4;
                                obj6 = new x83() { // from class: or6
                                    @Override // defpackage.x83
                                    public final Object c() {
                                        int i15 = i14;
                                        mm7 mm7Var = mm7.a;
                                        et7 et7Var = et7.W;
                                        qx0 qx0Var5 = qx0Var4;
                                        y31 y31Var7 = y31Var;
                                        mr6 mr6Var3 = mr6Var;
                                        dt7 dt7Var5 = dt7Var4;
                                        switch (i15) {
                                            case 0:
                                                dt7Var5.i(et7Var);
                                                tm0 tm0VarB = mr6Var3.b();
                                                if (tm0VarB != null) {
                                                    qx0Var5.b(tm0VarB);
                                                }
                                                if (y31Var7.a.t) {
                                                    qx0Var5.o();
                                                }
                                                break;
                                            case 1:
                                                dt7Var5.i(et7Var);
                                                tm0 tm0VarB2 = mr6Var3.b();
                                                if (tm0VarB2 != null) {
                                                    qx0Var5.b(tm0VarB2);
                                                }
                                                if (y31Var7.a.t) {
                                                    qx0Var5.o();
                                                }
                                                break;
                                            default:
                                                dt7Var5.i(et7Var);
                                                tm0 tm0VarB3 = mr6Var3.b();
                                                if (tm0VarB3 != null) {
                                                    qx0Var5.b(tm0VarB3);
                                                }
                                                if (y31Var7.a.t) {
                                                    qx0Var5.o();
                                                }
                                                break;
                                        }
                                        return mm7Var;
                                    }
                                };
                                r14.k0(obj6);
                            } else {
                                final int i15 = 2;
                                final qx0 qx0Var5 = qx0Var2;
                                mr6Var = mr6Var2;
                                i6 = i4;
                                obj6 = new x83() { // from class: or6
                                    @Override // defpackage.x83
                                    public final Object c() {
                                        int i16 = i15;
                                        mm7 mm7Var = mm7.a;
                                        et7 et7Var = et7.W;
                                        qx0 qx0Var6 = qx0Var5;
                                        y31 y31Var7 = y31Var;
                                        mr6 mr6Var3 = mr6Var;
                                        dt7 dt7Var5 = dt7Var4;
                                        switch (i16) {
                                            case 0:
                                                dt7Var5.i(et7Var);
                                                tm0 tm0VarB = mr6Var3.b();
                                                if (tm0VarB != null) {
                                                    qx0Var6.b(tm0VarB);
                                                }
                                                if (y31Var7.a.t) {
                                                    qx0Var6.o();
                                                }
                                                break;
                                            case 1:
                                                dt7Var5.i(et7Var);
                                                tm0 tm0VarB2 = mr6Var3.b();
                                                if (tm0VarB2 != null) {
                                                    qx0Var6.b(tm0VarB2);
                                                }
                                                if (y31Var7.a.t) {
                                                    qx0Var6.o();
                                                }
                                                break;
                                            default:
                                                dt7Var5.i(et7Var);
                                                tm0 tm0VarB3 = mr6Var3.b();
                                                if (tm0VarB3 != null) {
                                                    qx0Var6.b(tm0VarB3);
                                                }
                                                if (y31Var7.a.t) {
                                                    qx0Var6.o();
                                                }
                                                break;
                                        }
                                        return mm7Var;
                                    }
                                };
                                r14.k0(obj6);
                            }
                            lu4 lu4VarL8 = x79.l((x83) obj6);
                            float fFloatValue14 = ((Number) qz6VarB2.getValue()).floatValue();
                            lu4 lu4VarF8 = j33.f(r48.d(ln8.e(nt6.i(g0a.b(lu4VarL8, fFloatValue14, fFloatValue14), st6.m).c(qq3.a(pq3Var2, iu4Var3, 0)), ck5Var4), j5, il3Var));
                            sn4 sn4VarD9 = o70.d(b30Var5, false);
                            long j19 = j5;
                            int iHashCode10 = Long.hashCode(r14.T);
                            qk5 qk5VarL10 = r14.l();
                            lu4 lu4VarD10 = x29.d(r14, lu4VarF8);
                            qk1.h.getClass();
                            r14.e0();
                            if (r14.S) {
                                r14.k(e04Var3);
                            } else {
                                r14.n0();
                            }
                            t58.e(xj1Var16, r14, sn4VarD9);
                            t58.e(xj1Var19, r14, qk5VarL10);
                            hi0.r(iHashCode10, r14, xj1Var10, r14);
                            xj1 xj1Var110 = xj1Var11;
                            t58.e(xj1Var110, r14, lu4VarD10);
                            long j110 = jB;
                            uq3.b(zg5Var2, mr6Var.s, nt6.i(iu4Var3, ((Number) qz6VarB.getValue()).floatValue() * 24.0f), j110, r14, 8, 0);
                            r14.p(true);
                            r14.p(false);
                            dt7Var2 = dt7Var4;
                            pq3Var = pq3Var2;
                            xj1Var = xj1Var19;
                            j = j110;
                            iu4Var = iu4Var3;
                            ck5Var = ck5Var4;
                            xj1Var4 = xj1Var110;
                            j2 = j6;
                            e04Var = e04Var3;
                            jr3Var5 = jr3Var5;
                            t70Var = t70Var3;
                            j3 = j19;
                            xj1Var3 = xj1Var16;
                            zfVar = zfVar3;
                            b30Var = b30Var5;
                            xj1Var2 = xj1Var10;
                        } else {
                            qx0Var2 = qx0Var;
                        }
                        z6 = true;
                        boolean z12 = zH5 | z6;
                        i4 = i6;
                        xj1 xj1Var111 = xj1Var8;
                        zg5 zg5Var3 = zg5VarB;
                        z7 = z12 | ((i4 & 896) != 256 || ((i4 & 512) != 0 && r14.h(y31Var)));
                        Object objO11 = r14.O();
                        if (z7) {
                            final int i16 = 2;
                            final qx0 qx0Var6 = qx0Var2;
                            mr6Var = mr6Var2;
                            i6 = i4;
                            obj6 = new x83() { // from class: or6
                                @Override // defpackage.x83
                                public final Object c() {
                                    int i17 = i16;
                                    mm7 mm7Var = mm7.a;
                                    et7 et7Var = et7.W;
                                    qx0 qx0Var7 = qx0Var6;
                                    y31 y31Var7 = y31Var;
                                    mr6 mr6Var3 = mr6Var;
                                    dt7 dt7Var5 = dt7Var4;
                                    switch (i17) {
                                        case 0:
                                            dt7Var5.i(et7Var);
                                            tm0 tm0VarB = mr6Var3.b();
                                            if (tm0VarB != null) {
                                                qx0Var7.b(tm0VarB);
                                            }
                                            if (y31Var7.a.t) {
                                                qx0Var7.o();
                                            }
                                            break;
                                        case 1:
                                            dt7Var5.i(et7Var);
                                            tm0 tm0VarB2 = mr6Var3.b();
                                            if (tm0VarB2 != null) {
                                                qx0Var7.b(tm0VarB2);
                                            }
                                            if (y31Var7.a.t) {
                                                qx0Var7.o();
                                            }
                                            break;
                                        default:
                                            dt7Var5.i(et7Var);
                                            tm0 tm0VarB3 = mr6Var3.b();
                                            if (tm0VarB3 != null) {
                                                qx0Var7.b(tm0VarB3);
                                            }
                                            if (y31Var7.a.t) {
                                                qx0Var7.o();
                                            }
                                            break;
                                    }
                                    return mm7Var;
                                }
                            };
                            r14.k0(obj6);
                        } else {
                            final int i17 = 2;
                            final qx0 qx0Var7 = qx0Var2;
                            mr6Var = mr6Var2;
                            i6 = i4;
                            obj6 = new x83() { // from class: or6
                                @Override // defpackage.x83
                                public final Object c() {
                                    int i18 = i17;
                                    mm7 mm7Var = mm7.a;
                                    et7 et7Var = et7.W;
                                    qx0 qx0Var8 = qx0Var7;
                                    y31 y31Var7 = y31Var;
                                    mr6 mr6Var3 = mr6Var;
                                    dt7 dt7Var5 = dt7Var4;
                                    switch (i18) {
                                        case 0:
                                            dt7Var5.i(et7Var);
                                            tm0 tm0VarB = mr6Var3.b();
                                            if (tm0VarB != null) {
                                                qx0Var8.b(tm0VarB);
                                            }
                                            if (y31Var7.a.t) {
                                                qx0Var8.o();
                                            }
                                            break;
                                        case 1:
                                            dt7Var5.i(et7Var);
                                            tm0 tm0VarB2 = mr6Var3.b();
                                            if (tm0VarB2 != null) {
                                                qx0Var8.b(tm0VarB2);
                                            }
                                            if (y31Var7.a.t) {
                                                qx0Var8.o();
                                            }
                                            break;
                                        default:
                                            dt7Var5.i(et7Var);
                                            tm0 tm0VarB3 = mr6Var3.b();
                                            if (tm0VarB3 != null) {
                                                qx0Var8.b(tm0VarB3);
                                            }
                                            if (y31Var7.a.t) {
                                                qx0Var8.o();
                                            }
                                            break;
                                    }
                                    return mm7Var;
                                }
                            };
                            r14.k0(obj6);
                        }
                        lu4 lu4VarL9 = x79.l((x83) obj6);
                        float fFloatValue15 = ((Number) qz6VarB2.getValue()).floatValue();
                        lu4 lu4VarF9 = j33.f(r48.d(ln8.e(nt6.i(g0a.b(lu4VarL9, fFloatValue15, fFloatValue15), st6.m).c(qq3.a(pq3Var2, iu4Var3, 0)), ck5Var4), j5, il3Var));
                        sn4 sn4VarD10 = o70.d(b30Var5, false);
                        long j111 = j5;
                        int iHashCode11 = Long.hashCode(r14.T);
                        qk5 qk5VarL11 = r14.l();
                        lu4 lu4VarD11 = x29.d(r14, lu4VarF9);
                        qk1.h.getClass();
                        r14.e0();
                        if (r14.S) {
                            r14.k(e04Var3);
                        } else {
                            r14.n0();
                        }
                        t58.e(xj1Var16, r14, sn4VarD10);
                        t58.e(xj1Var111, r14, qk5VarL11);
                        hi0.r(iHashCode11, r14, xj1Var10, r14);
                        xj1 xj1Var112 = xj1Var11;
                        t58.e(xj1Var112, r14, lu4VarD11);
                        long j112 = jB;
                        uq3.b(zg5Var3, mr6Var.s, nt6.i(iu4Var3, ((Number) qz6VarB.getValue()).floatValue() * 24.0f), j112, r14, 8, 0);
                        r14.p(true);
                        r14.p(false);
                        dt7Var2 = dt7Var4;
                        pq3Var = pq3Var2;
                        xj1Var = xj1Var111;
                        j = j112;
                        iu4Var = iu4Var3;
                        ck5Var = ck5Var4;
                        xj1Var4 = xj1Var112;
                        j2 = j6;
                        e04Var = e04Var3;
                        jr3Var5 = jr3Var5;
                        t70Var = t70Var3;
                        j3 = j111;
                        xj1Var3 = xj1Var16;
                        zfVar = zfVar3;
                        b30Var = b30Var5;
                        xj1Var2 = xj1Var10;
                    }
                } else {
                    xj1Var = xj1Var8;
                    ck5Var = ck5Var4;
                    t70Var = t70Var3;
                    pq3 pq3Var4 = pq3Var2;
                    xj1Var2 = xj1Var10;
                    e04 e04Var5 = e04Var3;
                    lo8 lo8Var5 = lo8Var3;
                    jr3Var2 = jr3Var2;
                    zf zfVar5 = zfVar3;
                    iu4 iu4Var5 = iu4Var3;
                    int i18 = i6;
                    j = jB;
                    long j20 = j5;
                    j2 = j6;
                    xj1Var3 = xj1Var9;
                    xj1Var4 = xj1Var11;
                    dt7Var2 = dt7Var2;
                    b30Var = b30Var5;
                    r14.a0(98243591);
                    jr3Var5 = jr3Var5;
                    boolean z13 = jr3Var2 == jr3Var5 && mr6Var2.x != null;
                    boolean zH6 = r14.h(dt7Var2) | r14.h(mr6Var2) | ((i18 & 14) == 4 || ((i18 & 8) != 0 && r14.h(qx0Var)));
                    if ((i18 & 896) != 256) {
                        if ((i18 & 512) != 0) {
                            y31Var2 = y31Var;
                            if (r14.h(y31Var2)) {
                            }
                            z3 = zH6 | z2;
                            objO = r14.O();
                            if (z3) {
                                lo8Var3 = lo8Var5;
                            } else {
                                lo8Var3 = lo8Var5;
                                if (objO != lo8Var3) {
                                    r8 = 0;
                                    i2 = 1;
                                    obj2 = objO;
                                }
                                lu4 lu4VarL10 = x79.l((x83) obj2);
                                float fFloatValue16 = ((Number) qz6VarB2.getValue()).floatValue();
                                lu4 lu4VarF10 = j33.f(nt6.i(g0a.b(lu4VarL10, fFloatValue16, fFloatValue16), st6.m));
                                pq3Var = pq3Var4;
                                iu4Var = iu4Var5;
                                lu4 lu4VarC3 = lu4VarF10.c(qq3.a(pq3Var, iu4Var, r8));
                                zfVar = zfVar5;
                                i6 = i18;
                                e04Var = e04Var5;
                                zH = r14.h(zfVar) | r14.e(j20);
                                Object objO12 = r14.O();
                                obj3 = objO12;
                                if (zH || objO12 == lo8Var3) {
                                    i82 i82Var = new i82(zfVar, j20, i2);
                                    r14.k0(i82Var);
                                    obj3 = i82Var;
                                }
                                lu4 lu4VarD12 = d79.d(lu4VarC3, (z83) obj3);
                                zH2 = r14.h(mr6Var2);
                                Object objO13 = r14.O();
                                obj4 = objO13;
                                if (zH2 || objO13 == lo8Var3) {
                                    wv5 wv5Var = new wv5(25, mr6Var2);
                                    r14.k0(wv5Var);
                                    obj4 = wv5Var;
                                }
                                lu4 lu4VarB2 = pk6.b(lu4VarD12, r8, (z83) obj4);
                                float fFloatValue17 = ((Number) qz6VarB.getValue()).floatValue();
                                lu4VarB = g0a.b(lu4VarB2, fFloatValue17, fFloatValue17);
                                if (z13) {
                                    r14.a0(99656416);
                                    yeVar2 = mr6Var2.x;
                                    if (yeVar2 == null) {
                                        r14.a0(99656415);
                                        r14.p(r8);
                                        r5 = r8;
                                        j3 = j20;
                                        c = 5;
                                    } else {
                                        r14.a0(99656416);
                                        c = 5;
                                        o40 o40Var = new o40(5, j);
                                        boolean z14 = r8 == true ? 1 : 0;
                                        j3 = j20;
                                        e5a.c(yeVar2, null, lu4VarB, null, o40Var, r14, 48, 184);
                                        r14.p(z14);
                                        r5 = z14;
                                    }
                                    r14.p(r5);
                                    r4 = r5;
                                } else {
                                    dt7Var2 = dt7Var2;
                                    pq3Var = pq3Var;
                                    zfVar = zfVar;
                                    jr3Var2 = jr3Var2;
                                    r3 = r8;
                                    lo8Var3 = lo8Var3;
                                    j3 = j20;
                                    e04Var = e04Var;
                                    xj1Var2 = xj1Var2;
                                    r14.a0(100108365);
                                    yeVar = mr6Var2.w;
                                    if (yeVar == null) {
                                        r14.a0(100108364);
                                        r14.p(r3);
                                    } else {
                                        r14.a0(100108365);
                                        e5a.c(yeVar, mr6Var2.c, lu4VarB, null, null, r14, 0, 248);
                                        r14.p(r3);
                                    }
                                    r14.p(r3);
                                    r4 = r3;
                                }
                                r14.p(r4);
                            }
                            final int i19 = 0;
                            final y31 y31Var7 = y31Var2;
                            i2 = 1;
                            r8 = 0;
                            x83 x83Var = new x83() { // from class: or6
                                @Override // defpackage.x83
                                public final Object c() {
                                    int i110 = i19;
                                    mm7 mm7Var = mm7.a;
                                    et7 et7Var = et7.W;
                                    qx0 qx0Var8 = qx0Var;
                                    y31 y31Var8 = y31Var7;
                                    mr6 mr6Var3 = mr6Var2;
                                    dt7 dt7Var5 = dt7Var2;
                                    switch (i110) {
                                        case 0:
                                            dt7Var5.i(et7Var);
                                            tm0 tm0VarB = mr6Var3.b();
                                            if (tm0VarB != null) {
                                                qx0Var8.b(tm0VarB);
                                            }
                                            if (y31Var8.a.t) {
                                                qx0Var8.o();
                                            }
                                            break;
                                        case 1:
                                            dt7Var5.i(et7Var);
                                            tm0 tm0VarB2 = mr6Var3.b();
                                            if (tm0VarB2 != null) {
                                                qx0Var8.b(tm0VarB2);
                                            }
                                            if (y31Var8.a.t) {
                                                qx0Var8.o();
                                            }
                                            break;
                                        default:
                                            dt7Var5.i(et7Var);
                                            tm0 tm0VarB3 = mr6Var3.b();
                                            if (tm0VarB3 != null) {
                                                qx0Var8.b(tm0VarB3);
                                            }
                                            if (y31Var8.a.t) {
                                                qx0Var8.o();
                                            }
                                            break;
                                    }
                                    return mm7Var;
                                }
                            };
                            r14.k0(x83Var);
                            obj2 = x83Var;
                            lu4 lu4VarL11 = x79.l((x83) obj2);
                            float fFloatValue18 = ((Number) qz6VarB2.getValue()).floatValue();
                            lu4 lu4VarF11 = j33.f(nt6.i(g0a.b(lu4VarL11, fFloatValue18, fFloatValue18), st6.m));
                            pq3Var = pq3Var4;
                            iu4Var = iu4Var5;
                            lu4 lu4VarC4 = lu4VarF11.c(qq3.a(pq3Var, iu4Var, r8));
                            zfVar = zfVar5;
                            i6 = i18;
                            e04Var = e04Var5;
                            zH = r14.h(zfVar) | r14.e(j20);
                            Object objO14 = r14.O();
                            obj3 = objO14;
                            if (zH) {
                                i82 i82Var2 = new i82(zfVar, j20, i2);
                                r14.k0(i82Var2);
                                obj3 = i82Var2;
                            } else {
                                i82 i82Var3 = new i82(zfVar, j20, i2);
                                r14.k0(i82Var3);
                                obj3 = i82Var3;
                            }
                            lu4 lu4VarD13 = d79.d(lu4VarC4, (z83) obj3);
                            zH2 = r14.h(mr6Var2);
                            Object objO15 = r14.O();
                            obj4 = objO15;
                            if (zH2) {
                                wv5 wv5Var2 = new wv5(25, mr6Var2);
                                r14.k0(wv5Var2);
                                obj4 = wv5Var2;
                            } else {
                                wv5 wv5Var3 = new wv5(25, mr6Var2);
                                r14.k0(wv5Var3);
                                obj4 = wv5Var3;
                            }
                            lu4 lu4VarB3 = pk6.b(lu4VarD13, r8, (z83) obj4);
                            float fFloatValue19 = ((Number) qz6VarB.getValue()).floatValue();
                            lu4VarB = g0a.b(lu4VarB3, fFloatValue19, fFloatValue19);
                            if (z13) {
                                r14.a0(99656416);
                                yeVar2 = mr6Var2.x;
                                if (yeVar2 == null) {
                                    r14.a0(99656415);
                                    r14.p(r8);
                                    r5 = r8;
                                    j3 = j20;
                                    c = 5;
                                } else {
                                    r14.a0(99656416);
                                    c = 5;
                                    o40 o40Var2 = new o40(5, j);
                                    boolean z15 = r8 == true ? 1 : 0;
                                    j3 = j20;
                                    e5a.c(yeVar2, null, lu4VarB, null, o40Var2, r14, 48, 184);
                                    r14.p(z15);
                                    r5 = z15;
                                }
                                r14.p(r5);
                                r4 = r5;
                            } else {
                                dt7Var2 = dt7Var2;
                                pq3Var = pq3Var;
                                zfVar = zfVar;
                                jr3Var2 = jr3Var2;
                                r3 = r8;
                                lo8Var3 = lo8Var3;
                                j3 = j20;
                                e04Var = e04Var;
                                xj1Var2 = xj1Var2;
                                r14.a0(100108365);
                                yeVar = mr6Var2.w;
                                if (yeVar == null) {
                                    r14.a0(100108364);
                                    r14.p(r3);
                                } else {
                                    r14.a0(100108365);
                                    e5a.c(yeVar, mr6Var2.c, lu4VarB, null, null, r14, 0, 248);
                                    r14.p(r3);
                                }
                                r14.p(r3);
                                r4 = r3;
                            }
                            r14.p(r4);
                        } else {
                            y31Var2 = y31Var;
                        }
                        z2 = false;
                        z3 = zH6 | z2;
                        objO = r14.O();
                        if (z3) {
                            lo8Var3 = lo8Var5;
                            if (objO != lo8Var3) {
                                r8 = 0;
                                i2 = 1;
                                obj2 = objO;
                            }
                            lu4 lu4VarL12 = x79.l((x83) obj2);
                            float fFloatValue110 = ((Number) qz6VarB2.getValue()).floatValue();
                            lu4 lu4VarF12 = j33.f(nt6.i(g0a.b(lu4VarL12, fFloatValue110, fFloatValue110), st6.m));
                            pq3Var = pq3Var4;
                            iu4Var = iu4Var5;
                            lu4 lu4VarC5 = lu4VarF12.c(qq3.a(pq3Var, iu4Var, r8));
                            zfVar = zfVar5;
                            i6 = i18;
                            e04Var = e04Var5;
                            zH = r14.h(zfVar) | r14.e(j20);
                            Object objO16 = r14.O();
                            obj3 = objO16;
                            if (zH) {
                                i82 i82Var4 = new i82(zfVar, j20, i2);
                                r14.k0(i82Var4);
                                obj3 = i82Var4;
                            } else {
                                i82 i82Var5 = new i82(zfVar, j20, i2);
                                r14.k0(i82Var5);
                                obj3 = i82Var5;
                            }
                            lu4 lu4VarD14 = d79.d(lu4VarC5, (z83) obj3);
                            zH2 = r14.h(mr6Var2);
                            Object objO17 = r14.O();
                            obj4 = objO17;
                            if (zH2) {
                                wv5 wv5Var4 = new wv5(25, mr6Var2);
                                r14.k0(wv5Var4);
                                obj4 = wv5Var4;
                            } else {
                                wv5 wv5Var5 = new wv5(25, mr6Var2);
                                r14.k0(wv5Var5);
                                obj4 = wv5Var5;
                            }
                            lu4 lu4VarB4 = pk6.b(lu4VarD14, r8, (z83) obj4);
                            float fFloatValue111 = ((Number) qz6VarB.getValue()).floatValue();
                            lu4VarB = g0a.b(lu4VarB4, fFloatValue111, fFloatValue111);
                            if (z13) {
                                r14.a0(99656416);
                                yeVar2 = mr6Var2.x;
                                if (yeVar2 == null) {
                                    r14.a0(99656415);
                                    r14.p(r8);
                                    r5 = r8;
                                    j3 = j20;
                                    c = 5;
                                } else {
                                    r14.a0(99656416);
                                    c = 5;
                                    o40 o40Var3 = new o40(5, j);
                                    boolean z16 = r8 == true ? 1 : 0;
                                    j3 = j20;
                                    e5a.c(yeVar2, null, lu4VarB, null, o40Var3, r14, 48, 184);
                                    r14.p(z16);
                                    r5 = z16;
                                }
                                r14.p(r5);
                                r4 = r5;
                            } else {
                                dt7Var2 = dt7Var2;
                                pq3Var = pq3Var;
                                zfVar = zfVar;
                                jr3Var2 = jr3Var2;
                                r3 = r8;
                                lo8Var3 = lo8Var3;
                                j3 = j20;
                                e04Var = e04Var;
                                xj1Var2 = xj1Var2;
                                r14.a0(100108365);
                                yeVar = mr6Var2.w;
                                if (yeVar == null) {
                                    r14.a0(100108364);
                                    r14.p(r3);
                                } else {
                                    r14.a0(100108365);
                                    e5a.c(yeVar, mr6Var2.c, lu4VarB, null, null, r14, 0, 248);
                                    r14.p(r3);
                                }
                                r14.p(r3);
                                r4 = r3;
                            }
                            r14.p(r4);
                        } else {
                            lo8Var3 = lo8Var5;
                        }
                        final int i110 = 0;
                        final y31 y31Var8 = y31Var2;
                        i2 = 1;
                        r8 = 0;
                        x83 x83Var2 = new x83() { // from class: or6
                            @Override // defpackage.x83
                            public final Object c() {
                                int i111 = i110;
                                mm7 mm7Var = mm7.a;
                                et7 et7Var = et7.W;
                                qx0 qx0Var8 = qx0Var;
                                y31 y31Var9 = y31Var8;
                                mr6 mr6Var3 = mr6Var2;
                                dt7 dt7Var5 = dt7Var2;
                                switch (i111) {
                                    case 0:
                                        dt7Var5.i(et7Var);
                                        tm0 tm0VarB = mr6Var3.b();
                                        if (tm0VarB != null) {
                                            qx0Var8.b(tm0VarB);
                                        }
                                        if (y31Var9.a.t) {
                                            qx0Var8.o();
                                        }
                                        break;
                                    case 1:
                                        dt7Var5.i(et7Var);
                                        tm0 tm0VarB2 = mr6Var3.b();
                                        if (tm0VarB2 != null) {
                                            qx0Var8.b(tm0VarB2);
                                        }
                                        if (y31Var9.a.t) {
                                            qx0Var8.o();
                                        }
                                        break;
                                    default:
                                        dt7Var5.i(et7Var);
                                        tm0 tm0VarB3 = mr6Var3.b();
                                        if (tm0VarB3 != null) {
                                            qx0Var8.b(tm0VarB3);
                                        }
                                        if (y31Var9.a.t) {
                                            qx0Var8.o();
                                        }
                                        break;
                                }
                                return mm7Var;
                            }
                        };
                        r14.k0(x83Var2);
                        obj2 = x83Var2;
                        lu4 lu4VarL13 = x79.l((x83) obj2);
                        float fFloatValue112 = ((Number) qz6VarB2.getValue()).floatValue();
                        lu4 lu4VarF13 = j33.f(nt6.i(g0a.b(lu4VarL13, fFloatValue112, fFloatValue112), st6.m));
                        pq3Var = pq3Var4;
                        iu4Var = iu4Var5;
                        lu4 lu4VarC6 = lu4VarF13.c(qq3.a(pq3Var, iu4Var, r8));
                        zfVar = zfVar5;
                        i6 = i18;
                        e04Var = e04Var5;
                        zH = r14.h(zfVar) | r14.e(j20);
                        Object objO18 = r14.O();
                        obj3 = objO18;
                        if (zH) {
                            i82 i82Var6 = new i82(zfVar, j20, i2);
                            r14.k0(i82Var6);
                            obj3 = i82Var6;
                        } else {
                            i82 i82Var7 = new i82(zfVar, j20, i2);
                            r14.k0(i82Var7);
                            obj3 = i82Var7;
                        }
                        lu4 lu4VarD15 = d79.d(lu4VarC6, (z83) obj3);
                        zH2 = r14.h(mr6Var2);
                        Object objO19 = r14.O();
                        obj4 = objO19;
                        if (zH2) {
                            wv5 wv5Var6 = new wv5(25, mr6Var2);
                            r14.k0(wv5Var6);
                            obj4 = wv5Var6;
                        } else {
                            wv5 wv5Var7 = new wv5(25, mr6Var2);
                            r14.k0(wv5Var7);
                            obj4 = wv5Var7;
                        }
                        lu4 lu4VarB5 = pk6.b(lu4VarD15, r8, (z83) obj4);
                        float fFloatValue113 = ((Number) qz6VarB.getValue()).floatValue();
                        lu4VarB = g0a.b(lu4VarB5, fFloatValue113, fFloatValue113);
                        if (z13) {
                            r14.a0(99656416);
                            yeVar2 = mr6Var2.x;
                            if (yeVar2 == null) {
                                r14.a0(99656415);
                                r14.p(r8);
                                r5 = r8;
                                j3 = j20;
                                c = 5;
                            } else {
                                r14.a0(99656416);
                                c = 5;
                                o40 o40Var4 = new o40(5, j);
                                boolean z17 = r8 == true ? 1 : 0;
                                j3 = j20;
                                e5a.c(yeVar2, null, lu4VarB, null, o40Var4, r14, 48, 184);
                                r14.p(z17);
                                r5 = z17;
                            }
                            r14.p(r5);
                            r4 = r5;
                        } else {
                            dt7Var2 = dt7Var2;
                            pq3Var = pq3Var;
                            zfVar = zfVar;
                            jr3Var2 = jr3Var2;
                            r3 = r8;
                            lo8Var3 = lo8Var3;
                            j3 = j20;
                            e04Var = e04Var;
                            xj1Var2 = xj1Var2;
                            r14.a0(100108365);
                            yeVar = mr6Var2.w;
                            if (yeVar == null) {
                                r14.a0(100108364);
                                r14.p(r3);
                            } else {
                                r14.a0(100108365);
                                e5a.c(yeVar, mr6Var2.c, lu4VarB, null, null, r14, 0, 248);
                                r14.p(r3);
                            }
                            r14.p(r3);
                            r4 = r3;
                        }
                        r14.p(r4);
                    } else {
                        y31Var2 = y31Var;
                    }
                    z2 = true;
                    z3 = zH6 | z2;
                    objO = r14.O();
                    if (z3) {
                        lo8Var3 = lo8Var5;
                        if (objO != lo8Var3) {
                            r8 = 0;
                            i2 = 1;
                            obj2 = objO;
                        }
                        lu4 lu4VarL14 = x79.l((x83) obj2);
                        float fFloatValue114 = ((Number) qz6VarB2.getValue()).floatValue();
                        lu4 lu4VarF14 = j33.f(nt6.i(g0a.b(lu4VarL14, fFloatValue114, fFloatValue114), st6.m));
                        pq3Var = pq3Var4;
                        iu4Var = iu4Var5;
                        lu4 lu4VarC7 = lu4VarF14.c(qq3.a(pq3Var, iu4Var, r8));
                        zfVar = zfVar5;
                        i6 = i18;
                        e04Var = e04Var5;
                        zH = r14.h(zfVar) | r14.e(j20);
                        Object objO110 = r14.O();
                        obj3 = objO110;
                        if (zH) {
                            i82 i82Var8 = new i82(zfVar, j20, i2);
                            r14.k0(i82Var8);
                            obj3 = i82Var8;
                        } else {
                            i82 i82Var9 = new i82(zfVar, j20, i2);
                            r14.k0(i82Var9);
                            obj3 = i82Var9;
                        }
                        lu4 lu4VarD16 = d79.d(lu4VarC7, (z83) obj3);
                        zH2 = r14.h(mr6Var2);
                        Object objO111 = r14.O();
                        obj4 = objO111;
                        if (zH2) {
                            wv5 wv5Var8 = new wv5(25, mr6Var2);
                            r14.k0(wv5Var8);
                            obj4 = wv5Var8;
                        } else {
                            wv5 wv5Var9 = new wv5(25, mr6Var2);
                            r14.k0(wv5Var9);
                            obj4 = wv5Var9;
                        }
                        lu4 lu4VarB6 = pk6.b(lu4VarD16, r8, (z83) obj4);
                        float fFloatValue115 = ((Number) qz6VarB.getValue()).floatValue();
                        lu4VarB = g0a.b(lu4VarB6, fFloatValue115, fFloatValue115);
                        if (z13) {
                            r14.a0(99656416);
                            yeVar2 = mr6Var2.x;
                            if (yeVar2 == null) {
                                r14.a0(99656415);
                                r14.p(r8);
                                r5 = r8;
                                j3 = j20;
                                c = 5;
                            } else {
                                r14.a0(99656416);
                                c = 5;
                                o40 o40Var5 = new o40(5, j);
                                boolean z18 = r8 == true ? 1 : 0;
                                j3 = j20;
                                e5a.c(yeVar2, null, lu4VarB, null, o40Var5, r14, 48, 184);
                                r14.p(z18);
                                r5 = z18;
                            }
                            r14.p(r5);
                            r4 = r5;
                        } else {
                            dt7Var2 = dt7Var2;
                            pq3Var = pq3Var;
                            zfVar = zfVar;
                            jr3Var2 = jr3Var2;
                            r3 = r8;
                            lo8Var3 = lo8Var3;
                            j3 = j20;
                            e04Var = e04Var;
                            xj1Var2 = xj1Var2;
                            r14.a0(100108365);
                            yeVar = mr6Var2.w;
                            if (yeVar == null) {
                                r14.a0(100108364);
                                r14.p(r3);
                            } else {
                                r14.a0(100108365);
                                e5a.c(yeVar, mr6Var2.c, lu4VarB, null, null, r14, 0, 248);
                                r14.p(r3);
                            }
                            r14.p(r3);
                            r4 = r3;
                        }
                        r14.p(r4);
                    } else {
                        lo8Var3 = lo8Var5;
                    }
                    final int i111 = 0;
                    final y31 y31Var9 = y31Var2;
                    i2 = 1;
                    r8 = 0;
                    x83 x83Var3 = new x83() { // from class: or6
                        @Override // defpackage.x83
                        public final Object c() {
                            int i112 = i111;
                            mm7 mm7Var = mm7.a;
                            et7 et7Var = et7.W;
                            qx0 qx0Var8 = qx0Var;
                            y31 y31Var10 = y31Var9;
                            mr6 mr6Var3 = mr6Var2;
                            dt7 dt7Var5 = dt7Var2;
                            switch (i112) {
                                case 0:
                                    dt7Var5.i(et7Var);
                                    tm0 tm0VarB = mr6Var3.b();
                                    if (tm0VarB != null) {
                                        qx0Var8.b(tm0VarB);
                                    }
                                    if (y31Var10.a.t) {
                                        qx0Var8.o();
                                    }
                                    break;
                                case 1:
                                    dt7Var5.i(et7Var);
                                    tm0 tm0VarB2 = mr6Var3.b();
                                    if (tm0VarB2 != null) {
                                        qx0Var8.b(tm0VarB2);
                                    }
                                    if (y31Var10.a.t) {
                                        qx0Var8.o();
                                    }
                                    break;
                                default:
                                    dt7Var5.i(et7Var);
                                    tm0 tm0VarB3 = mr6Var3.b();
                                    if (tm0VarB3 != null) {
                                        qx0Var8.b(tm0VarB3);
                                    }
                                    if (y31Var10.a.t) {
                                        qx0Var8.o();
                                    }
                                    break;
                            }
                            return mm7Var;
                        }
                    };
                    r14.k0(x83Var3);
                    obj2 = x83Var3;
                    lu4 lu4VarL15 = x79.l((x83) obj2);
                    float fFloatValue116 = ((Number) qz6VarB2.getValue()).floatValue();
                    lu4 lu4VarF15 = j33.f(nt6.i(g0a.b(lu4VarL15, fFloatValue116, fFloatValue116), st6.m));
                    pq3Var = pq3Var4;
                    iu4Var = iu4Var5;
                    lu4 lu4VarC8 = lu4VarF15.c(qq3.a(pq3Var, iu4Var, r8));
                    zfVar = zfVar5;
                    i6 = i18;
                    e04Var = e04Var5;
                    zH = r14.h(zfVar) | r14.e(j20);
                    Object objO112 = r14.O();
                    obj3 = objO112;
                    if (zH) {
                        i82 i82Var10 = new i82(zfVar, j20, i2);
                        r14.k0(i82Var10);
                        obj3 = i82Var10;
                    } else {
                        i82 i82Var11 = new i82(zfVar, j20, i2);
                        r14.k0(i82Var11);
                        obj3 = i82Var11;
                    }
                    lu4 lu4VarD17 = d79.d(lu4VarC8, (z83) obj3);
                    zH2 = r14.h(mr6Var2);
                    Object objO113 = r14.O();
                    obj4 = objO113;
                    if (zH2) {
                        wv5 wv5Var10 = new wv5(25, mr6Var2);
                        r14.k0(wv5Var10);
                        obj4 = wv5Var10;
                    } else {
                        wv5 wv5Var11 = new wv5(25, mr6Var2);
                        r14.k0(wv5Var11);
                        obj4 = wv5Var11;
                    }
                    lu4 lu4VarB7 = pk6.b(lu4VarD17, r8, (z83) obj4);
                    float fFloatValue117 = ((Number) qz6VarB.getValue()).floatValue();
                    lu4VarB = g0a.b(lu4VarB7, fFloatValue117, fFloatValue117);
                    if (z13) {
                        r14.a0(99656416);
                        yeVar2 = mr6Var2.x;
                        if (yeVar2 == null) {
                            r14.a0(99656415);
                            r14.p(r8);
                            r5 = r8;
                            j3 = j20;
                            c = 5;
                        } else {
                            r14.a0(99656416);
                            c = 5;
                            o40 o40Var6 = new o40(5, j);
                            boolean z19 = r8 == true ? 1 : 0;
                            j3 = j20;
                            e5a.c(yeVar2, null, lu4VarB, null, o40Var6, r14, 48, 184);
                            r14.p(z19);
                            r5 = z19;
                        }
                        r14.p(r5);
                        r4 = r5;
                    } else {
                        dt7Var2 = dt7Var2;
                        pq3Var = pq3Var;
                        zfVar = zfVar;
                        jr3Var2 = jr3Var2;
                        r3 = r8;
                        lo8Var3 = lo8Var3;
                        j3 = j20;
                        e04Var = e04Var;
                        xj1Var2 = xj1Var2;
                        r14.a0(100108365);
                        yeVar = mr6Var2.w;
                        if (yeVar == null) {
                            r14.a0(100108364);
                            r14.p(r3);
                        } else {
                            r14.a0(100108365);
                            e5a.c(yeVar, mr6Var2.c, lu4VarB, null, null, r14, 0, 248);
                            r14.p(r3);
                        }
                        r14.p(r3);
                        r4 = r3;
                    }
                    r14.p(r4);
                }
                e04Var3 = e04Var;
                iu4Var3 = iu4Var;
                j5 = j3;
                xj1Var11 = xj1Var4;
                lo8Var3 = lo8Var3;
                xj1Var9 = xj1Var3;
                b30Var5 = b30Var;
                t70Var3 = t70Var;
                zfVar3 = zfVar;
                ck5Var4 = ck5Var;
                pq3Var2 = pq3Var;
                xj1Var10 = xj1Var2;
                j6 = j2;
                xj1Var8 = xj1Var;
                jB = j;
                r14 = r14;
            }
            xj1 xj1Var20 = xj1Var8;
            xj1 xj1Var21 = xj1Var9;
            xj1 xj1Var22 = xj1Var10;
            xj1 xj1Var23 = xj1Var11;
            e04 e04Var6 = e04Var3;
            iu4 iu4Var6 = iu4Var3;
            b30 b30Var6 = b30Var5;
            long j21 = jB;
            long j22 = j5;
            r14.p(false);
            r14.p(true);
            if (((Boolean) oy4VarC.getValue()).booleanValue()) {
                r14.a0(1725071263);
                lu4 lu4VarM = ze9.m(nt6.c, 0.0f, ((ch2) oy4Var.getValue()).U, 0.0f, 0.0f, 13);
                sn4 sn4VarD11 = o70.d(b30Var6, false);
                int iHashCode12 = Long.hashCode(r14.T);
                qk5 qk5VarL12 = r14.l();
                lu4 lu4VarD18 = x29.d(r14, lu4VarM);
                qk1.h.getClass();
                r14.e0();
                if (r14.S) {
                    r14.k(e04Var6);
                } else {
                    r14.n0();
                }
                t58.e(xj1Var21, r14, sn4VarD11);
                t58.e(xj1Var20, r14, qk5VarL12);
                hi0.r(iHashCode12, r14, xj1Var22, r14);
                t58.e(xj1Var23, r14, lu4VarD18);
                String strC = p6a.c(R.string.shortcut_unlock_device, r14);
                lu4 lu4VarQ7 = nt6.q(iu4Var6, 3);
                float f = gn1.a;
                nc7.b(strC, ze9.j(r48.d(s1a.a(lu4VarQ7, 0.5f), j22, t86.a(100)), st6.A / 2.0f, 4.0f), j21, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((hn4) r14.j(jn4.a)).b.n, ra3Var, 0, 0, 131064);
                ra3 ra3Var4 = ra3Var;
                z = true;
                ra3Var4.p(true);
                ra3Var4.p(false);
                r13 = ra3Var4;
            } else {
                z = true;
                r14.a0(1938315626);
                r14.p(false);
                r13 = r14;
            }
            r13.p(z);
            r12 = r13;
        } else {
            ra3Var2.U();
            r12 = ra3Var2;
        }
        m16 m16VarT = r12.t();
        if (m16VarT != null) {
            m16VarT.d = new pz(qx0Var, lu4Var, y31Var, i, 1);
        }
    }

    public static final void k(final int i, final float f, final float f2, final float f3, final float f4, final float f5, final z83 z83Var, ra3 ra3Var, final int i2) {
        ra3Var.c0(187994466);
        int i3 = 4;
        int i4 = i2 | (ra3Var.d(i) ? 4 : 2) | (ra3Var.c(f) ? 32 : 16) | (ra3Var.h(z83Var) ? 1048576 : 524288);
        if (ra3Var.R(i4 & 1, (599187 & i4) != 599186)) {
            dt7 dt7Var = (dt7) ra3Var.j(xq7.f);
            String str = ln4.i(100.0f * f) + "%";
            boolean zH = ((i4 & 112) == 32) | ra3Var.h(dt7Var) | ((3670016 & i4) == 1048576);
            Object objO = ra3Var.O();
            if (zH || objO == wk1.a) {
                objO = new sd(f, dt7Var, z83Var, i3);
                ra3Var.k0(objO);
            }
            e0a.d(null, i, f, f2, f3, f4, f5, str, (z83) objO, ra3Var, (i4 << 3) & 4194288, 1);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new n93(i, f, f2, f3, f4, f5, z83Var, i2) { // from class: vv5
                public final /* synthetic */ int U;
                public final /* synthetic */ float V;
                public final /* synthetic */ float W;
                public final /* synthetic */ float X;
                public final /* synthetic */ float Y;
                public final /* synthetic */ float Z;
                public final /* synthetic */ z83 a0;

                @Override // defpackage.n93
                public final Object k(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iJ = hv9.j(224641);
                    gs9.k(this.U, this.V, this.W, this.X, this.Y, this.Z, this.a0, (ra3) obj, iJ);
                    return mm7.a;
                }
            };
        }
    }

    public static final boolean m(vd6 vd6Var, ra3 ra3Var, int i) {
        if (!vd6Var.x) {
            ra3Var.a0(-511354732);
            ra3Var.p(false);
            return false;
        }
        ra3Var.a0(-1263421343);
        boolean zN = n(vd6Var, ra3Var);
        ra3Var.p(false);
        return zN;
    }

    public static final boolean n(vd6 vd6Var, ra3 ra3Var) {
        if (vd6Var.e != qd6.V) {
            ra3Var.a0(1201041672);
            ra3Var.p(false);
            return false;
        }
        ra3Var.a0(1285669229);
        boolean z = ((sd6) ra3Var.j(xq7.d)).n != de6.W;
        ra3Var.p(false);
        return z;
    }

    public abstract InputFilter[] l(InputFilter[] inputFilterArr);

    public abstract void o(boolean z);

    public abstract void p(boolean z);
}
