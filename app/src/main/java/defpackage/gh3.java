package defpackage;

import com.pryshedko.mtisland.R;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class gh3 implements p93 {
    public final /* synthetic */ List U;
    public final /* synthetic */ List V;
    public final /* synthetic */ vw6 W;

    public gh3(List list, List list2, vw6 vw6Var) {
        this.U = list;
        this.V = list2;
        this.W = vw6Var;
    }

    @Override // defpackage.p93
    public final Object s(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        sq1 sq1Var;
        yk2 yk2Var;
        q74 q74Var = (q74) obj;
        int iIntValue = ((Number) obj2).intValue();
        ra3 ra3Var = (ra3) obj3;
        int iIntValue2 = ((Number) obj4).intValue();
        if ((iIntValue2 & 6) == 0) {
            i = (ra3Var.f(q74Var) ? 4 : 2) | iIntValue2;
        } else {
            i = iIntValue2;
        }
        if ((iIntValue2 & 48) == 0) {
            i |= ra3Var.d(iIntValue) ? 32 : 16;
        }
        if (ra3Var.R(i & 1, (i & 147) != 146)) {
            k21 k21Var = (k21) this.U.get(iIntValue);
            ra3Var.a0(-1849050007);
            List list = this.V;
            if (list.size() == 1) {
                sq1Var = sq1.Y;
            } else if (iIntValue == 0) {
                sq1Var = sq1.V;
            } else {
                sq1Var = iIntValue == list.size() - 1 ? sq1.X : sq1.W;
            }
            sq1 sq1Var2 = sq1Var;
            x31 x31Var = k21Var.c;
            x31Var.getClass();
            int iOrdinal = x31Var.ordinal();
            if (iOrdinal == 2) {
                yk2Var = new yk2(R.drawable.ic_player, R.string.main_player_control_title, dx2.BURGUNDY);
            } else if (iOrdinal == 3) {
                yk2Var = new yk2(R.drawable.ic_flashlight_on, R.string.main_flashlightC_control_title, dx2.GREY);
            } else if (iOrdinal == 4) {
                yk2Var = new yk2(R.drawable.ic_volume_outline, R.string.main_volume_control_title, dx2.PURPLE);
            } else if (iOrdinal == 5) {
                yk2Var = new yk2(R.drawable.ic_download, R.string.card_progress_title, dx2.ORANGE);
            } else if (iOrdinal == 14) {
                yk2Var = new yk2(R.drawable.ic_net_speed, R.string.card_type_net_speed, dx2.TEAL);
            } else if (iOrdinal != 15) {
                switch (iOrdinal) {
                    case 9:
                        yk2Var = new yk2(R.drawable.ic_charging_2, R.string.card_type_charging_indication, dx2.GREEN);
                        break;
                    case 10:
                        yk2Var = new yk2(R.drawable.ic_timer, R.string.card_type_timer, dx2.BLUE);
                        break;
                    case 11:
                        yk2Var = new yk2(R.drawable.ic_make_call, R.string.card_type_call, dx2.STEEL);
                        break;
                    default:
                        yk2Var = new yk2(R.drawable.ic_player, R.string.main_player_control_title, dx2.GREY);
                        break;
                }
            } else {
                yk2Var = new yk2(R.drawable.ic_note_voice, R.string.voice_note_card_title, dx2.CORAL);
            }
            Long lValueOf = Long.valueOf(k21Var.a);
            vw6 vw6Var = this.W;
            boolean zD = oz3.d(vw6Var.get(lValueOf), Boolean.TRUE);
            boolean zH = ra3Var.h(k21Var);
            Object objO = ra3Var.O();
            if (zH || objO == wk1.a) {
                objO = new i5(17, vw6Var, k21Var);
                ra3Var.k0(objO);
            }
            k2a.a(yk2Var.a, yk2Var.c, yk2Var.b, zD, sq1Var2, (z83) objO, ra3Var, 0);
            ra3Var.p(false);
        } else {
            ra3Var.U();
        }
        return mm7.a;
    }
}
