package defpackage;

import com.pryshedko.mtisland.R;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class qv5 implements o93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ vd6 V;
    public final /* synthetic */ yv5 W;

    public /* synthetic */ qv5(vd6 vd6Var, yv5 yv5Var, int i) {
        this.U = i;
        this.V = vd6Var;
        this.W = yv5Var;
    }

    @Override // defpackage.o93
    public final Object h(Object obj, Object obj2, Object obj3) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        lo8 lo8Var = wk1.a;
        yv5 yv5Var = this.W;
        vd6 vd6Var = this.V;
        switch (i) {
            case 0:
                ra3 ra3Var = (ra3) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((nl) obj).getClass();
                if (!ra3Var.R(iIntValue & 1, (iIntValue & 17) != 16)) {
                    ra3Var.U();
                } else {
                    float f = vd6Var.j;
                    boolean zH = ra3Var.h(yv5Var);
                    Object objO = ra3Var.O();
                    if (zH || objO == lo8Var) {
                        objO = new ov5(yv5Var, 9);
                        ra3Var.k0(objO);
                    }
                    gs9.k(R.string.collapsed_capsule_alpha_title, f, 0.0f, 0.0f, 1.0f, 0.2f, (z83) objO, ra3Var, 224640);
                }
                break;
            case 1:
                ra3 ra3Var2 = (ra3) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                Float fValueOf = Float.valueOf(0.0f);
                ((nl) obj).getClass();
                if (!ra3Var2.R(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    ra3Var2.U();
                } else {
                    Object objO2 = ra3Var2.O();
                    if (objO2 == lo8Var) {
                        Integer numValueOf = Integer.valueOf(R.drawable.ic_border_width_filled);
                        Integer numValueOf2 = Integer.valueOf(R.string.collapsed_capsule_border_filled);
                        r67 r67Var = r67.U;
                        objO2 = qz8.l(new p67(numValueOf, numValueOf2, null, r67Var, null, null, null, 500), new p67(Integer.valueOf(R.drawable.ic_border_width_1_dp), Integer.valueOf(R.string.collapsed_capsule_border_1dp), null, r67Var, null, null, null, 500), new p67(Integer.valueOf(R.drawable.ic_border_width_2_dp), Integer.valueOf(R.string.collapsed_capsule_border_2dp), null, r67Var, null, null, null, 500), new p67(Integer.valueOf(R.drawable.ic_border_width_3_dp), Integer.valueOf(R.string.collapsed_capsule_border_3dp), null, r67Var, null, null, null, 500));
                        ra3Var2.k0(objO2);
                    }
                    List list = (List) objO2;
                    List listL = qz8.l(fValueOf, Float.valueOf(1.0f), Float.valueOf(2.0f), Float.valueOf(3.0f));
                    Float fValueOf2 = Float.valueOf(vd6Var.k);
                    boolean zH2 = ra3Var2.h(yv5Var);
                    Object objO3 = ra3Var2.O();
                    if (zH2 || objO3 == lo8Var) {
                        objO3 = new ov5(yv5Var, 7);
                        ra3Var2.k0(objO3);
                    }
                    gs9.b(R.string.collapsed_capsule_border, list, listL, fValueOf2, fValueOf, true, (z83) objO3, ra3Var2, 221568);
                }
                break;
            case 2:
                ra3 ra3Var3 = (ra3) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((nl) obj).getClass();
                if (!ra3Var3.R(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    ra3Var3.U();
                } else {
                    Object objO4 = ra3Var3.O();
                    if (objO4 == lo8Var) {
                        Integer numValueOf3 = Integer.valueOf(R.drawable.ic_mini_sides_balance_none);
                        Integer numValueOf4 = Integer.valueOf(R.string.mini_sides_balance_none);
                        r67 r67Var2 = r67.U;
                        objO4 = qz8.l(new p67(numValueOf3, numValueOf4, null, r67Var2, null, null, null, 500), new p67(Integer.valueOf(R.drawable.ic_mini_sides_balance_moderate), Integer.valueOf(R.string.mini_sides_balance_moderate), null, r67Var2, null, null, null, 500), new p67(Integer.valueOf(R.drawable.ic_mini_sides_balance_equal), Integer.valueOf(R.string.mini_sides_balance_equal), null, r67Var2, null, null, null, 500));
                        ra3Var3.k0(objO4);
                    }
                    List list2 = (List) objO4;
                    is4 is4Var = is4.EQUAL;
                    is4 is4Var2 = is4.NONE;
                    is4 is4Var3 = is4.MODERATE;
                    List listL2 = qz8.l(is4Var2, is4Var3, is4Var);
                    is4 is4Var4 = vd6Var.v;
                    boolean zH3 = ra3Var3.h(yv5Var);
                    Object objO5 = ra3Var3.O();
                    if (zH3 || objO5 == lo8Var) {
                        objO5 = new ov5(yv5Var, 11);
                        ra3Var3.k0(objO5);
                    }
                    gs9.b(R.string.mini_sides_balance_title, list2, listL2, is4Var4, is4Var3, true, (z83) objO5, ra3Var3, 221568);
                }
                break;
            case 3:
                ra3 ra3Var4 = (ra3) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                ((nl) obj).getClass();
                if (!ra3Var4.R(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                    ra3Var4.U();
                } else {
                    Object objO6 = ra3Var4.O();
                    if (objO6 == lo8Var) {
                        Integer numValueOf5 = Integer.valueOf(R.drawable.ic_mini_alignment_top);
                        Integer numValueOf6 = Integer.valueOf(R.string.mini_capsule_scale_alignment_top);
                        r67 r67Var3 = r67.U;
                        objO6 = qz8.l(new p67(numValueOf5, numValueOf6, null, r67Var3, null, null, null, 500), new p67(Integer.valueOf(R.drawable.ic_mini_alignment_center), Integer.valueOf(R.string.mini_capsule_scale_alignment_center), null, r67Var3, null, null, null, 500), new p67(Integer.valueOf(R.drawable.ic_mini_alignment_bottom), Integer.valueOf(R.string.mini_capsule_scale_alignment_bottom), null, r67Var3, null, null, null, 500));
                        ra3Var4.k0(objO6);
                    }
                    List list3 = (List) objO6;
                    lt0 lt0Var = lt0.W;
                    lt0 lt0Var2 = lt0.V;
                    lt0 lt0Var3 = lt0.U;
                    List listL3 = qz8.l(lt0Var2, lt0Var3, lt0Var);
                    lt0 lt0Var4 = vd6Var.p;
                    boolean zH4 = ra3Var4.h(yv5Var);
                    Object objO7 = ra3Var4.O();
                    if (zH4 || objO7 == lo8Var) {
                        objO7 = new ov5(yv5Var, 8);
                        ra3Var4.k0(objO7);
                    }
                    gs9.b(R.string.mini_capsule_scale_alignment, list3, listL3, lt0Var4, lt0Var3, true, (z83) objO7, ra3Var4, 221568);
                }
                break;
            default:
                ra3 ra3Var5 = (ra3) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                ((nl) obj).getClass();
                if (!ra3Var5.R(iIntValue5 & 1, (iIntValue5 & 17) != 16)) {
                    ra3Var5.U();
                } else {
                    Object objO8 = ra3Var5.O();
                    if (objO8 == lo8Var) {
                        Integer numValueOf7 = Integer.valueOf(R.drawable.ic_width_mode_full);
                        Integer numValueOf8 = Integer.valueOf(R.string.profile_settings_capsule_width_mode_full);
                        r67 r67Var4 = r67.U;
                        objO8 = qz8.l(new p67(numValueOf7, numValueOf8, null, r67Var4, null, null, null, 500), new p67(Integer.valueOf(R.drawable.ic_width_mode_content), Integer.valueOf(R.string.profile_settings_capsule_width_mode_content), null, r67Var4, null, null, null, 500));
                        ra3Var5.k0(objO8);
                    }
                    List list4 = (List) objO8;
                    bx2 bx2Var = bx2.V;
                    bx2 bx2Var2 = bx2.U;
                    List listL4 = qz8.l(bx2Var2, bx2Var);
                    bx2 bx2Var3 = vd6Var.s;
                    boolean zH5 = ra3Var5.h(yv5Var);
                    Object objO9 = ra3Var5.O();
                    if (zH5 || objO9 == lo8Var) {
                        objO9 = new ov5(yv5Var, 13);
                        ra3Var5.k0(objO9);
                    }
                    gs9.b(R.string.profile_settings_width_mode_title, list4, listL4, bx2Var3, bx2Var2, false, (z83) objO9, ra3Var5, 221568);
                }
                break;
        }
        return mm7Var;
    }
}
