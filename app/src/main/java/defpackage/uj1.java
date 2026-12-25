package defpackage;

import com.pryshedko.mtisland.R;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class uj1 implements o93 {
    public final /* synthetic */ int U;

    public /* synthetic */ uj1(int i) {
        this.U = i;
    }

    @Override // defpackage.o93
    public final Object h(Object obj, Object obj2, Object obj3) {
        int i = this.U;
        iu4 iu4Var = iu4.b;
        mm7 mm7Var = mm7.a;
        switch (i) {
            case 0:
                ra3 ra3Var = (ra3) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((nl) obj).getClass();
                if (!ra3Var.R(iIntValue & 1, (iIntValue & 17) != 16)) {
                    ra3Var.U();
                } else {
                    lu4 lu4VarJ = ze9.j(nt6.c(iu4Var, 1.0f), 16.0f, 44.0f);
                    String strC = p6a.c(R.string.settings_tab_empty, ra3Var);
                    i07 i07Var = jn4.a;
                    nc7.b(strC, lu4VarJ, ((hn4) ra3Var.j(i07Var)).a.f, null, 0L, null, null, 0L, new z87(3), 0L, 0, false, 0, 0, ((hn4) ra3Var.j(i07Var)).b.k, ra3Var, 0, 0, 130040);
                }
                break;
            case 1:
                ra3 ra3Var2 = (ra3) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((q74) obj).getClass();
                if (!ra3Var2.R(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    ra3Var2.U();
                } else {
                    wf7.a(ze9.m(iu4.b, 0.0f, 22.0f, 0.0f, 0.0f, 13), R.string.gesture_multiple_cards_action, kr2.U, null, null, ra3Var2, 384, 24);
                }
                break;
            case 2:
                ra3 ra3Var3 = (ra3) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((q74) obj).getClass();
                if (!ra3Var3.R(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    ra3Var3.U();
                } else {
                    lu4 lu4VarM = ze9.m(nt6.c(iu4Var, 1.0f), 32.0f, 8.0f, 32.0f, 0.0f, 8);
                    String strC2 = p6a.c(R.string.gesture_multiple_cards_condition, ra3Var3);
                    i07 i07Var2 = jn4.a;
                    nc7.b(strC2, lu4VarM, ((hn4) ra3Var3.j(i07Var2)).a.s, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, hd7.a(((hn4) ra3Var3.j(i07Var2)).b.k, 0L, jaa.f(14), null, null, 0L, 0L, null, null, 0, 16777213), ra3Var3, 0, 0, 131064);
                }
                break;
            case 3:
                ga4 ga4Var = (ga4) obj;
                ra3 ra3Var4 = (ra3) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                ga4Var.getClass();
                if ((iIntValue4 & 6) == 0) {
                    iIntValue4 |= ra3Var4.f(ga4Var) ? 4 : 2;
                }
                if (!ra3Var4.R(iIntValue4 & 1, (iIntValue4 & 19) != 18)) {
                    ra3Var4.U();
                } else {
                    nq.a(lq.NOTES_GESTURES, ga4.a(ga4Var), ze9.d(0.0f, 16.0f, 0.0f, 0.0f, 13), ra3Var4, 6, 0);
                }
                break;
            case 4:
                ga4 ga4Var2 = (ga4) obj;
                ra3 ra3Var5 = (ra3) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                ga4Var2.getClass();
                if ((iIntValue5 & 6) == 0) {
                    iIntValue5 |= ra3Var5.f(ga4Var2) ? 4 : 2;
                }
                if (!ra3Var5.R(iIntValue5 & 1, (iIntValue5 & 19) != 18)) {
                    ra3Var5.U();
                } else {
                    u49.a(ga4.a(ga4Var2), R.string.notes_tab_title, 0.0f, ra3Var5, 384);
                }
                break;
            case 5:
                ga4 ga4Var3 = (ga4) obj;
                ra3 ra3Var6 = (ra3) obj2;
                int iIntValue6 = ((Integer) obj3).intValue();
                ga4Var3.getClass();
                if ((iIntValue6 & 6) == 0) {
                    iIntValue6 |= ra3Var6.f(ga4Var3) ? 4 : 2;
                }
                if (!ra3Var6.R(iIntValue6 & 1, (iIntValue6 & 19) != 18)) {
                    ra3Var6.U();
                } else {
                    u49.a(ga4.a(ga4Var3), R.string.notes_section_voice, 0.0f, ra3Var6, 384);
                }
                break;
            case 6:
                ga4 ga4Var4 = (ga4) obj;
                ra3 ra3Var7 = (ra3) obj2;
                int iIntValue7 = ((Integer) obj3).intValue();
                ga4Var4.getClass();
                if ((iIntValue7 & 6) == 0) {
                    iIntValue7 |= ra3Var7.f(ga4Var4) ? 4 : 2;
                }
                if (!ra3Var7.R(iIntValue7 & 1, (iIntValue7 & 19) != 18)) {
                    ra3Var7.U();
                } else {
                    u49.a(ga4.a(ga4Var4), R.string.notes_section_text, 0.0f, ra3Var7, 384);
                }
                break;
            case 7:
                ra3 ra3Var8 = (ra3) obj2;
                int iIntValue8 = ((Integer) obj3).intValue();
                ((g96) obj).getClass();
                if (!ra3Var8.R(iIntValue8 & 1, (iIntValue8 & 17) != 16)) {
                    ra3Var8.U();
                } else {
                    nc7.b(p6a.c(R.string.dialog_dismis, ra3Var8), null, 0L, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, ra3Var8, 0, 0, 262142);
                }
                break;
            case 8:
                ra3 ra3Var9 = (ra3) obj2;
                int iIntValue9 = ((Integer) obj3).intValue();
                ((g96) obj).getClass();
                if (!ra3Var9.R(iIntValue9 & 1, (iIntValue9 & 17) != 16)) {
                    ra3Var9.U();
                } else {
                    nc7.b(p6a.c(R.string.quick_note_save, ra3Var9), null, 0L, null, 0L, null, null, 0L, null, 0L, 2, false, 1, 0, null, ra3Var9, 0, 24960, 241662);
                }
                break;
            case 9:
                ra3 ra3Var10 = (ra3) obj2;
                int iIntValue10 = ((Integer) obj3).intValue();
                ((g96) obj).getClass();
                if (!ra3Var10.R(iIntValue10 & 1, (iIntValue10 & 17) != 16)) {
                    ra3Var10.U();
                } else {
                    nc7.b(p6a.c(R.string.dialog_card_type_discard, ra3Var10), null, 0L, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, ra3Var10, 0, 0, 262142);
                }
                break;
            case 10:
                ra3 ra3Var11 = (ra3) obj2;
                int iIntValue11 = ((Integer) obj3).intValue();
                ((g96) obj).getClass();
                if (!ra3Var11.R(iIntValue11 & 1, (iIntValue11 & 17) != 16)) {
                    ra3Var11.U();
                } else {
                    nc7.b(p6a.c(R.string.accessibility_go_to_settings, ra3Var11), null, 0L, null, 0L, null, null, 0L, null, 0L, 2, false, 1, 0, null, ra3Var11, 0, 24960, 241662);
                }
                break;
            case 11:
                ra3 ra3Var12 = (ra3) obj2;
                int iIntValue12 = ((Integer) obj3).intValue();
                ((g96) obj).getClass();
                if (!ra3Var12.R(iIntValue12 & 1, (iIntValue12 & 17) != 16)) {
                    ra3Var12.U();
                } else {
                    nc7.b(p6a.c(R.string.dialog_dismis, ra3Var12), null, 0L, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, ra3Var12, 0, 0, 262142);
                }
                break;
            case 12:
                ra3 ra3Var13 = (ra3) obj2;
                int iIntValue13 = ((Integer) obj3).intValue();
                ((g96) obj).getClass();
                if (!ra3Var13.R(iIntValue13 & 1, (iIntValue13 & 17) != 16)) {
                    ra3Var13.U();
                } else {
                    nc7.b(p6a.c(R.string.palette_control_delete, ra3Var13), null, 0L, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, ra3Var13, 0, 0, 262142);
                }
                break;
            case 13:
                ra3 ra3Var14 = (ra3) obj2;
                int iIntValue14 = ((Integer) obj3).intValue();
                ((g96) obj).getClass();
                if (!ra3Var14.R(iIntValue14 & 1, (iIntValue14 & 17) != 16)) {
                    ra3Var14.U();
                } else {
                    nc7.b(p6a.c(R.string.dialog_confirm, ra3Var14), null, 0L, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, ra3Var14, 0, 0, 262142);
                }
                break;
            case 14:
                ra3 ra3Var15 = (ra3) obj2;
                int iIntValue15 = ((Integer) obj3).intValue();
                ((g96) obj).getClass();
                if (!ra3Var15.R(iIntValue15 & 1, (iIntValue15 & 17) != 16)) {
                    ra3Var15.U();
                } else {
                    zg5 zg5VarB = r89.b(R.drawable.ic_crown_2, ra3Var15, 0);
                    iu4 iu4Var2 = iu4.b;
                    uq3.b(zg5VarB, null, nt6.i(iu4Var2, 18.0f), 0L, ra3Var15, 440, 8);
                    nc7.b(p6a.c(R.string.player_template_random, ra3Var15), ze9.m(iu4Var2, 8.0f, 0.0f, 0.0f, 0.0f, 14), 0L, null, 0L, null, null, 0L, null, 0L, 0, false, 1, 0, null, ra3Var15, 48, 27648, 237564);
                }
                break;
            case 15:
                ra3 ra3Var16 = (ra3) obj2;
                int iIntValue16 = ((Integer) obj3).intValue();
                ((g96) obj).getClass();
                if (!ra3Var16.R(iIntValue16 & 1, (iIntValue16 & 17) != 16)) {
                    ra3Var16.U();
                } else {
                    nc7.b(p6a.c(R.string.dialog_dismis, ra3Var16), null, 0L, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((hn4) ra3Var16.j(jn4.a)).b.m, ra3Var16, 0, 0, 131070);
                }
                break;
            case 16:
                ra3 ra3Var17 = (ra3) obj2;
                int iIntValue17 = ((Integer) obj3).intValue();
                ((g96) obj).getClass();
                if (!ra3Var17.R(iIntValue17 & 1, (iIntValue17 & 17) != 16)) {
                    ra3Var17.U();
                } else {
                    nc7.b(p6a.c(R.string.quick_note_save, ra3Var17), null, 0L, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((hn4) ra3Var17.j(jn4.a)).b.m, ra3Var17, 0, 0, 131070);
                }
                break;
            case 17:
                ra3 ra3Var18 = (ra3) obj2;
                int iIntValue18 = ((Integer) obj3).intValue();
                ((g96) obj).getClass();
                if (!ra3Var18.R(iIntValue18 & 1, (iIntValue18 & 17) != 16)) {
                    ra3Var18.U();
                } else {
                    nc7.b(p6a.c(R.string.dialog_dismis, ra3Var18), null, 0L, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, ra3Var18, 0, 0, 262142);
                }
                break;
            case 18:
                ra3 ra3Var19 = (ra3) obj2;
                int iIntValue19 = ((Integer) obj3).intValue();
                ((g96) obj).getClass();
                if (!ra3Var19.R(iIntValue19 & 1, (iIntValue19 & 17) != 16)) {
                    ra3Var19.U();
                } else {
                    nc7.b(p6a.c(R.string.backup_restore_button, ra3Var19), null, 0L, null, 0L, null, null, 0L, null, 0L, 2, false, 1, 0, null, ra3Var19, 0, 24960, 241662);
                }
                break;
            case 19:
                ra3 ra3Var20 = (ra3) obj2;
                int iIntValue20 = ((Integer) obj3).intValue();
                ((q74) obj).getClass();
                if (!ra3Var20.R(iIntValue20 & 1, (iIntValue20 & 17) != 16)) {
                    ra3Var20.U();
                } else {
                    wf7.a(ze9.m(iu4.b, 0.0f, 22.0f, 0.0f, 0.0f, 13), R.string.gesture_setting_swipe_direction, kr2.U, null, null, ra3Var20, 384, 24);
                }
                break;
            case 20:
                ra3 ra3Var21 = (ra3) obj2;
                int iIntValue21 = ((Integer) obj3).intValue();
                ((q74) obj).getClass();
                if (!ra3Var21.R(iIntValue21 & 1, (iIntValue21 & 17) != 16)) {
                    ra3Var21.U();
                } else {
                    wf7.a(ze9.m(iu4.b, 0.0f, 22.0f, 0.0f, 0.0f, 13), R.string.gesture_intensity, kr2.U, null, null, ra3Var21, 384, 24);
                }
                break;
            case 21:
                ra3 ra3Var22 = (ra3) obj2;
                int iIntValue22 = ((Integer) obj3).intValue();
                ((g96) obj).getClass();
                if (!ra3Var22.R(iIntValue22 & 1, (iIntValue22 & 17) != 16)) {
                    ra3Var22.U();
                } else {
                    nc7.b(p6a.c(R.string.dialog_confirm, ra3Var22), null, 0L, null, 0L, null, null, 0L, null, 0L, 2, false, 1, 0, null, ra3Var22, 0, 24960, 241662);
                }
                break;
            case 22:
                ra3 ra3Var23 = (ra3) obj2;
                int iIntValue23 = ((Integer) obj3).intValue();
                ((q74) obj).getClass();
                if (!ra3Var23.R(iIntValue23 & 1, (iIntValue23 & 17) != 16)) {
                    ra3Var23.U();
                } else {
                    lu4 lu4VarM2 = ze9.m(nt6.p(nt6.c(iu4Var, 1.0f), 3), 8.0f, 22.0f, 0.0f, 0.0f, 12);
                    String strC3 = p6a.c(R.string.app_settings_title_support, ra3Var23);
                    i07 i07Var3 = jn4.a;
                    nc7.b(strC3, lu4VarM2, ((hn4) ra3Var23.j(i07Var3)).a.a, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((hn4) ra3Var23.j(i07Var3)).b.h, ra3Var23, 0, 0, 131064);
                }
                break;
            case 23:
                ra3 ra3Var24 = (ra3) obj2;
                int iIntValue24 = ((Integer) obj3).intValue();
                ((q74) obj).getClass();
                if (!ra3Var24.R(iIntValue24 & 1, (iIntValue24 & 17) != 16)) {
                    ra3Var24.U();
                } else {
                    lu4 lu4VarM3 = ze9.m(nt6.p(nt6.c(iu4Var, 1.0f), 3), 8.0f, 22.0f, 0.0f, 0.0f, 12);
                    String strC4 = p6a.c(R.string.app_settings_title_other_apps, ra3Var24);
                    i07 i07Var4 = jn4.a;
                    nc7.b(strC4, lu4VarM3, ((hn4) ra3Var24.j(i07Var4)).a.a, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((hn4) ra3Var24.j(i07Var4)).b.h, ra3Var24, 0, 0, 131064);
                }
                break;
            case 24:
                ra3 ra3Var25 = (ra3) obj2;
                int iIntValue25 = ((Integer) obj3).intValue();
                ((q74) obj).getClass();
                if (!ra3Var25.R(iIntValue25 & 1, (iIntValue25 & 17) != 16)) {
                    ra3Var25.U();
                } else {
                    lu4 lu4VarM4 = ze9.m(nt6.p(nt6.c(iu4Var, 1.0f), 3), 8.0f, 22.0f, 0.0f, 0.0f, 12);
                    String strC5 = p6a.c(R.string.app_settings_title_licenses_and_policy, ra3Var25);
                    i07 i07Var5 = jn4.a;
                    nc7.b(strC5, lu4VarM4, ((hn4) ra3Var25.j(i07Var5)).a.a, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((hn4) ra3Var25.j(i07Var5)).b.h, ra3Var25, 0, 0, 131064);
                }
                break;
            case 25:
                ra3 ra3Var26 = (ra3) obj2;
                int iIntValue26 = ((Integer) obj3).intValue();
                ((q74) obj).getClass();
                if (!ra3Var26.R(iIntValue26 & 1, (iIntValue26 & 17) != 16)) {
                    ra3Var26.U();
                } else {
                    lu4 lu4VarC = nt6.c(ze9.m(iu4.b, 16.0f, 16.0f, 16.0f, 0.0f, 8), 1.0f);
                    i07 i07Var6 = jn4.a;
                    nc7.b(p6a.c(R.string.shade_block_info, ra3Var26), ze9.i(r48.d(lu4VarC, ((hn4) ra3Var26.j(i07Var6)).a.D, sq1.Y.U), 16.0f), ((hn4) ra3Var26.j(i07Var6)).a.q, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, hd7.a(((hn4) ra3Var26.j(i07Var6)).b.j, 0L, 0L, null, null, 0L, 0L, null, null, vc4.c, 10485759), ra3Var26, 0, 0, 131064);
                }
                break;
            case 26:
                ra3 ra3Var27 = (ra3) obj2;
                int iIntValue27 = ((Integer) obj3).intValue();
                ((g96) obj).getClass();
                if (!ra3Var27.R(iIntValue27 & 1, (iIntValue27 & 17) != 16)) {
                    ra3Var27.U();
                } else {
                    nc7.b(p6a.c(R.string.dialog_confirm, ra3Var27), null, 0L, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, ra3Var27, 0, 0, 262142);
                }
                break;
            case a85.ANIM_SPEED_LEFT_FIELD_NUMBER /* 27 */:
                ra3 ra3Var28 = (ra3) obj2;
                int iIntValue28 = ((Integer) obj3).intValue();
                ((g96) obj).getClass();
                if (!ra3Var28.R(iIntValue28 & 1, (iIntValue28 & 17) != 16)) {
                    ra3Var28.U();
                } else {
                    nc7.b(p6a.c(R.string.dialog_dismis, ra3Var28), null, 0L, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, ra3Var28, 0, 0, 262142);
                }
                break;
            case a85.ANIM_SPEED_RIGHT_FIELD_NUMBER /* 28 */:
                ra3 ra3Var29 = (ra3) obj2;
                int iIntValue29 = ((Integer) obj3).intValue();
                ((g96) obj).getClass();
                if (!ra3Var29.R(iIntValue29 & 1, (iIntValue29 & 17) != 16)) {
                    ra3Var29.U();
                } else {
                    nc7.b(p6a.c(R.string.dialog_dismis, ra3Var29), null, 0L, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, ra3Var29, 0, 0, 262142);
                }
                break;
            default:
                ra3 ra3Var30 = (ra3) obj2;
                int iIntValue30 = ((Integer) obj3).intValue();
                ((g96) obj).getClass();
                if (!ra3Var30.R(iIntValue30 & 1, (iIntValue30 & 17) != 16)) {
                    ra3Var30.U();
                } else {
                    nc7.b(p6a.c(R.string.dialog_confirm, ra3Var30), null, 0L, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, ra3Var30, 0, 0, 262142);
                }
                break;
        }
        return mm7Var;
    }
}
