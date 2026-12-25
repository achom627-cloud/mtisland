package defpackage;

import com.pryshedko.mtisland.R;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class jn6 implements o93 {
    public final /* synthetic */ int U = 1;
    public final /* synthetic */ q05 V;
    public final /* synthetic */ qz6 W;
    public final /* synthetic */ oy4 X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ qz6 Z;
    public final /* synthetic */ Object a0;
    public final /* synthetic */ Object b0;

    public /* synthetic */ jn6(q05 q05Var, oy4 oy4Var, vi3 vi3Var, oy4 oy4Var2, oy4 oy4Var3, oy4 oy4Var4, oy4 oy4Var5) {
        this.V = q05Var;
        this.W = oy4Var;
        this.Y = vi3Var;
        this.Z = oy4Var2;
        this.a0 = oy4Var3;
        this.b0 = oy4Var4;
        this.X = oy4Var5;
    }

    @Override // defpackage.o93
    public final Object h(Object obj, Object obj2, Object obj3) {
        int i;
        int i2 = this.U;
        mm7 mm7Var = mm7.a;
        e04 e04Var = u64.M0;
        Object obj4 = this.b0;
        Object obj5 = this.a0;
        Object obj6 = this.Y;
        switch (i2) {
            case 0:
                u10 u10Var = (u10) obj5;
                oy4 oy4Var = (oy4) obj6;
                List list = (List) obj4;
                oy4 oy4Var2 = (oy4) this.Z;
                s70 s70Var = (s70) obj;
                ra3 ra3Var = (ra3) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                s70Var.getClass();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= ra3Var.f(s70Var) ? 4 : 2;
                }
                int i3 = iIntValue;
                if (!ra3Var.R(i3 & 1, (i3 & 19) != 18)) {
                    ra3Var.U();
                } else {
                    xz2 xz2Var = nt6.c;
                    hh1 hh1VarA = gh1.a(i18.c, ro3.h0, ra3Var, 0);
                    int iHashCode = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL = ra3Var.l();
                    lu4 lu4VarD = x29.d(ra3Var, xz2Var);
                    qk1.h.getClass();
                    ra3Var.e0();
                    if (ra3Var.S) {
                        ra3Var.k(e04Var);
                    } else {
                        ra3Var.n0();
                    }
                    t58.e(m7a.a0, ra3Var, hh1VarA);
                    t58.e(m7a.Z, ra3Var, qk5VarL);
                    t58.e(m7a.b0, ra3Var, Integer.valueOf(iHashCode));
                    t58.d(ra3Var);
                    t58.e(m7a.Y, ra3Var, lu4VarD);
                    qz6 qz6Var = this.W;
                    switch (((y31) qz6Var.getValue()).a.c.ordinal()) {
                        case 0:
                            i = R.string.add_shortcut_title;
                            break;
                        case 1:
                            i = R.string.add_slider_title;
                            break;
                        case 2:
                            i = R.string.add_player_title;
                            break;
                        case 3:
                            i = R.string.main_flashlightC_control_title;
                            break;
                        case 4:
                            i = R.string.main_volume_control_title;
                            break;
                        case 5:
                            i = R.string.card_progress_title;
                            break;
                        case 6:
                            i = R.string.add_barcode_title;
                            break;
                        case 7:
                        case 8:
                        case 12:
                        case 13:
                        default:
                            i = R.string.edit_card_title;
                            break;
                        case 9:
                            i = R.string.card_type_charging_indication;
                            break;
                        case 10:
                            i = R.string.card_type_timer;
                            break;
                        case 11:
                            i = R.string.card_type_call;
                            break;
                        case 14:
                            i = R.string.card_type_net_speed;
                            break;
                        case 15:
                            i = R.string.voice_note_card_title;
                            break;
                    }
                    k74 k74Var = new k74(1.0f, true);
                    oy4 oy4Var3 = this.X;
                    boolean z = ((Number) oy4Var3.getValue()).intValue() != 2;
                    lu4 lu4VarG = gf5.g(((y31) qz6Var.getValue()).a.K, ra3Var);
                    q05 q05Var = this.V;
                    gf5.e(k74Var, z, lu4VarG, i29.c(-1904851443, new j20(i, u10Var, q05Var, oy4Var3, oy4Var, qz6Var), ra3Var), i29.c(-96577684, new ud0(2, oy4Var3, list), ra3Var), ra3Var, 27648, 0);
                    ra3Var.p(true);
                    cs9.a(s70Var, i29.c(1576483946, new z65(oy4Var2, u10Var, list, q05Var, oy4Var3), ra3Var), ra3Var, (i3 & 14) | 48);
                }
                break;
            default:
                vi3 vi3Var = (vi3) obj6;
                qz6 qz6Var2 = (qz6) obj5;
                qz6 qz6Var3 = (qz6) obj4;
                ih1 ih1Var = (ih1) obj;
                ra3 ra3Var2 = (ra3) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ih1Var.getClass();
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= ra3Var2.f(ih1Var) ? 4 : 2;
                }
                if (!ra3Var2.R(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                    ra3Var2.U();
                } else {
                    iu4 iu4Var = iu4.b;
                    lu4 lu4VarC = nt6.c(iu4Var, 1.0f);
                    int i4 = st6.a;
                    lu4 lu4VarE = nt6.e(lu4VarC, 56.0f);
                    f96 f96VarA = e96.a(i18.a, ro3.f0, ra3Var2, 48);
                    int iHashCode2 = Long.hashCode(ra3Var2.T);
                    qk5 qk5VarL2 = ra3Var2.l();
                    lu4 lu4VarD2 = x29.d(ra3Var2, lu4VarE);
                    qk1.h.getClass();
                    ra3Var2.e0();
                    if (ra3Var2.S) {
                        ra3Var2.k(e04Var);
                    } else {
                        ra3Var2.n0();
                    }
                    t58.e(m7a.a0, ra3Var2, f96VarA);
                    t58.e(m7a.Z, ra3Var2, qk5VarL2);
                    t58.e(m7a.b0, ra3Var2, Integer.valueOf(iHashCode2));
                    t58.d(ra3Var2);
                    t58.e(m7a.Y, ra3Var2, lu4VarD2);
                    lu4 lu4VarF = j33.f(ze9.m(iu4Var, 24.0f, 0.0f, 0.0f, 0.0f, 14));
                    q05 q05Var2 = this.V;
                    boolean zH = ra3Var2.h(q05Var2);
                    Object objO = ra3Var2.O();
                    if (zH || objO == wk1.a) {
                        objO = new u5(q05Var2, 25);
                        ra3Var2.k0(objO);
                    }
                    kk8.a(lu4VarF, R.drawable.ic_arrow_back, (x83) objO, ra3Var2, 0);
                    lu4 lu4VarP = nt6.p(ze9.m(nt6.b(nt6.c(iu4Var, 1.0f).c(new k74(1.0f, true)), 1.0f), 20.0f, 0.0f, 16.0f, 0.0f, 10), 2);
                    String strC = p6a.c(R.string.vibration_settings, ra3Var2);
                    i07 i07Var = jn4.a;
                    nc7.b(strC, lu4VarP, ((hn4) ra3Var2.j(i07Var)).a.q, null, 0L, n63.d0, null, 0L, null, 0L, 2, false, 2, 0, ((hn4) ra3Var2.j(i07Var)).b.g, ra3Var2, 1572864, 24960, 110520);
                    ra3Var2.p(true);
                    pi3 pi3Var = (pi3) this.W.getValue();
                    i69.a(pi3Var != null, 0, i29.c(1197343504, new si3(ih1Var, pi3Var, vi3Var, this.X, this.Z, qz6Var2, qz6Var3), ra3Var2), ra3Var2, 384);
                }
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ jn6(qz6 qz6Var, oy4 oy4Var, u10 u10Var, q05 q05Var, oy4 oy4Var2, List list, oy4 oy4Var3) {
        this.W = qz6Var;
        this.X = oy4Var;
        this.a0 = u10Var;
        this.V = q05Var;
        this.Y = oy4Var2;
        this.b0 = list;
        this.Z = oy4Var3;
    }
}
