package defpackage;

import android.content.Context;
import androidx.compose.ui.tooling.PreviewActivity;
import com.pryshedko.mtisland.R;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ow4 implements n93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;

    public /* synthetic */ ow4(int i, Object obj, Object obj2) {
        this.U = i;
        this.W = obj;
        this.V = obj2;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.U;
        int i2 = 8;
        int i3 = 9;
        lo8 lo8Var = wk1.a;
        e04 e04Var = u64.M0;
        js jsVar = i18.c;
        iu4 iu4Var = iu4.b;
        mm7 mm7Var = mm7.a;
        Object obj3 = this.V;
        Object obj4 = this.W;
        switch (i) {
            case 0:
                ((Integer) obj2).getClass();
                p09.d((ls6) obj4, (z83) obj3, (ra3) obj, hv9.j(1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                p09.g((ks6) obj4, (z83) obj3, (ra3) obj, hv9.j(1));
                break;
            case 2:
                ((Integer) obj2).getClass();
                p09.e((q05) obj4, (bx4) obj3, (ra3) obj, hv9.j(1));
                break;
            case 3:
                ((Integer) obj2).getClass();
                r19.c((ha6) obj4, (ij1) obj3, (ra3) obj, hv9.j(1));
                break;
            case 4:
                a01 a01Var = (a01) obj4;
                ht0 ht0Var = (ht0) obj3;
                ra3 ra3Var = (ra3) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!ra3Var.R(iIntValue & 1, (iIntValue & 3) != 2)) {
                    ra3Var.U();
                } else {
                    if (a01Var.a == iu0.U) {
                        ra3Var.a0(1123182197);
                        x89.a(ht0Var.e, a01Var, null, null, ra3Var, 0, 12);
                    } else {
                        ra3Var.a0(458962596);
                    }
                    ra3Var.p(false);
                }
                break;
            case 5:
                z35 z35Var = (z35) obj4;
                w35 w35Var = (w35) obj3;
                am0 am0Var = (am0) obj;
                tg3 tg3Var = (tg3) obj2;
                u64 u64Var = z35Var.o0;
                if (!u64Var.J()) {
                    z35Var.M0 = true;
                } else {
                    z35Var.J0 = am0Var;
                    z35Var.I0 = tg3Var;
                    ((uc) x64.a(u64Var)).getSnapshotObserver().a.d(z35Var, z35.Q0, w35Var);
                    z35Var.M0 = false;
                }
                break;
            case 6:
                lq5 lq5Var = (lq5) obj;
                ((Float) obj2).floatValue();
                lq5Var.getClass();
                lq5Var.a();
                ((oy4) obj3).setValue(Float.valueOf(xu9.b(Float.intBitsToFloat((int) (lq5Var.c >> 32)) / ((int) (((l67) ((pq5) obj4)).s0 >> 32)), 0.0f, 1.0f)));
                break;
            case 7:
                ((Integer) obj2).getClass();
                rc9.c((x83) obj4, (n93) obj3, (ra3) obj, hv9.j(7));
                break;
            case 8:
                ((Integer) obj2).getClass();
                rc9.k((q05) obj4, (q65) obj3, (ra3) obj, hv9.j(1));
                break;
            case 9:
                String str = (String) obj;
                String str2 = (String) obj2;
                str.getClass();
                str2.getClass();
                j55 j55Var = ((q65) obj4).c;
                long j = ((r45) obj3).a;
                j55Var.getClass();
                t7a.e(j55Var.c, null, null, new h55(j55Var, j, str, str2, (rp1) null), 3);
                break;
            case 10:
                ((Integer) obj2).getClass();
                a69.b((hr0) obj4, (ht0) obj3, (ra3) obj, hv9.j(9));
                break;
            case 11:
                ((Integer) obj2).getClass();
                m69.a((lu4) obj4, (oq3) obj3, (ra3) obj, hv9.j(65));
                break;
            case 12:
                m85 m85Var = (m85) obj4;
                oy4 oy4Var = (oy4) obj3;
                ra3 ra3Var2 = (ra3) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (!ra3Var2.R(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    ra3Var2.U();
                } else {
                    hh1 hh1VarA = gh1.a(jsVar, ro3.i0, ra3Var2, 48);
                    int iHashCode = Long.hashCode(ra3Var2.T);
                    qk5 qk5VarL = ra3Var2.l();
                    lu4 lu4VarD = x29.d(ra3Var2, iu4Var);
                    qk1.h.getClass();
                    ra3Var2.e0();
                    if (ra3Var2.S) {
                        ra3Var2.k(e04Var);
                    } else {
                        ra3Var2.n0();
                    }
                    t58.e(m7a.a0, ra3Var2, hh1VarA);
                    t58.e(m7a.Z, ra3Var2, qk5VarL);
                    t58.e(m7a.b0, ra3Var2, Integer.valueOf(iHashCode));
                    t58.d(ra3Var2);
                    t58.e(m7a.Y, ra3Var2, lu4VarD);
                    int iA = m85Var.k.a();
                    boolean zF = m85Var.f();
                    rt0 rt0Var = (rt0) oy4Var.getValue();
                    boolean z = rt0Var != null ? rt0Var.a : false;
                    boolean zH = ra3Var2.h(m85Var);
                    Object objO = ra3Var2.O();
                    if (zH || objO == lo8Var) {
                        objO = new t21(m85Var, 10);
                        ra3Var2.k0(objO);
                    }
                    x83 x83Var = (x83) objO;
                    boolean zH2 = ra3Var2.h(m85Var) | ra3Var2.f(oy4Var);
                    Object objO2 = ra3Var2.O();
                    if (zH2 || objO2 == lo8Var) {
                        objO2 = new zy2(29, m85Var, oy4Var);
                        ra3Var2.k0(objO2);
                    }
                    x83 x83Var2 = (x83) objO2;
                    boolean zH3 = ra3Var2.h(m85Var);
                    Object objO3 = ra3Var2.O();
                    if (zH3 || objO3 == lo8Var) {
                        objO3 = new t21(m85Var, i2);
                        ra3Var2.k0(objO3);
                    }
                    x83 x83Var3 = (x83) objO3;
                    boolean zH4 = ra3Var2.h(m85Var);
                    Object objO4 = ra3Var2.O();
                    if (zH4 || objO4 == lo8Var) {
                        objO4 = new t21(m85Var, i3);
                        ra3Var2.k0(objO4);
                    }
                    r79.e(iA, zF, z, x83Var, x83Var2, x83Var3, (x83) objO4, ra3Var2, 0);
                    ia9.b(mk5.U, ra3Var2, 6);
                    nq.a(lq.NOTIFICATIONS, null, null, ra3Var2, 6, 6);
                    ra3Var2.p(true);
                }
                break;
            case 13:
                ((Integer) obj2).getClass();
                od9.a((q05) obj4, (zb5) obj3, (ra3) obj, hv9.j(1));
                break;
            case 14:
                ((Integer) obj2).getClass();
                be9.a((c85) obj4, (z83) obj3, (ra3) obj, hv9.j(1));
                break;
            case 15:
                g26 g26Var = (g26) obj4;
                float fFloatValue = ((Float) obj).floatValue();
                ((Float) obj2).getClass();
                g26Var.U += ((q94) obj3).b.a(fFloatValue - g26Var.U);
                break;
            case 16:
                ((Integer) obj2).getClass();
                nh5.a((sy4) obj4, (ij1) obj3, (ra3) obj, hv9.j(49));
                break;
            case 17:
                ((Integer) obj2).getClass();
                we9.a((fp5) obj4, (z83) obj3, (ra3) obj, hv9.j(1));
                break;
            case 18:
                String str3 = (String) obj4;
                String str4 = (String) obj3;
                ra3 ra3Var3 = (ra3) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                int i4 = PreviewActivity.q0;
                if (!ra3Var3.R(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    ra3Var3.U();
                } else {
                    h29.e(str3, str4, ra3Var3, new Object[0]);
                }
                break;
            case 19:
                ((Integer) obj2).getClass();
                zh9.c((ru5) obj4, (lu4) obj3, (ra3) obj, hv9.j(1));
                break;
            case 20:
                ((Integer) obj2).getClass();
                gs9.h((yv5) obj4, (q05) obj3, (ra3) obj, hv9.j(1));
                break;
            case 21:
                ((Integer) obj2).getClass();
                gs9.e((vd6) obj4, (yv5) obj3, (ra3) obj, hv9.j(583));
                break;
            case 22:
                ((Integer) obj2).getClass();
                ie6.b((je6) obj4, (q05) obj3, (ra3) obj, hv9.j(1));
                break;
            case 23:
                g26 g26Var2 = (g26) obj4;
                float fFloatValue2 = ((Float) obj).floatValue();
                ((Float) obj2).getClass();
                float f = g26Var2.U;
                g26Var2.U = ((xe6) obj3).a(fFloatValue2 - f) + f;
                break;
            case 24:
                ((Integer) obj2).getClass();
                b1a.a((wg6) obj4, (q05) obj3, (ra3) obj, hv9.j(1));
                break;
            case 25:
                qz6 qz6Var = (qz6) obj4;
                Context context = (Context) obj3;
                ra3 ra3Var4 = (ra3) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                if (!ra3Var4.R(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    ra3Var4.U();
                } else {
                    hh1 hh1VarA2 = gh1.a(jsVar, ro3.h0, ra3Var4, 0);
                    int iHashCode2 = Long.hashCode(ra3Var4.T);
                    qk5 qk5VarL2 = ra3Var4.l();
                    lu4 lu4VarD2 = x29.d(ra3Var4, iu4Var);
                    qk1.h.getClass();
                    ra3Var4.e0();
                    if (ra3Var4.S) {
                        ra3Var4.k(e04Var);
                    } else {
                        ra3Var4.n0();
                    }
                    t58.e(m7a.a0, ra3Var4, hh1VarA2);
                    t58.e(m7a.Z, ra3Var4, qk5VarL2);
                    t58.e(m7a.b0, ra3Var4, Integer.valueOf(iHashCode2));
                    t58.d(ra3Var4);
                    t58.e(m7a.Y, ra3Var4, lu4VarD2);
                    lu4 lu4VarM = ze9.m(nt6.p(nt6.c(iu4Var, 1.0f), 3), 8.0f, 22.0f, 0.0f, 0.0f, 12);
                    String strC = p6a.c(R.string.dialog_oppo_zte_warning, ra3Var4);
                    i07 i07Var = jn4.a;
                    nc7.b(strC, lu4VarM, ((hn4) ra3Var4.j(i07Var)).a.a, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((hn4) ra3Var4.j(i07Var)).b.h, ra3Var4, 0, 0, 131064);
                    lu4 lu4VarM2 = ze9.m(nt6.f(iu4Var, st6.f, Float.NaN), 0.0f, 14.0f, 0.0f, 0.0f, 13);
                    boolean zBooleanValue = ((Boolean) qz6Var.getValue()).booleanValue();
                    sq1 sq1Var = sq1.Y;
                    Object objO5 = ra3Var4.O();
                    if (objO5 == lo8Var) {
                        objO5 = new gg1(2);
                        ra3Var4.k0(objO5);
                    }
                    x83 x83Var4 = (x83) objO5;
                    boolean zH5 = ra3Var4.h(context);
                    Object objO6 = ra3Var4.O();
                    if (zH5 || objO6 == lo8Var) {
                        objO6 = new v1(context, i3);
                        ra3Var4.k0(objO6);
                    }
                    m2a.d(lu4VarM2, zBooleanValue, false, false, R.drawable.ic_battery_warning, R.string.dialog_xiaomi_battery_message, R.string.dialog_oppo_zte_message_description, sq1Var, x83Var4, (x83) objO6, dx2.AMBER, ra3Var4, 918556032, 48);
                    ra3Var4.p(true);
                }
                break;
            case 26:
                qz6 qz6Var2 = (qz6) obj4;
                wn6 wn6Var = (wn6) obj3;
                ra3 ra3Var5 = (ra3) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                if (!ra3Var5.R(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    ra3Var5.U();
                } else {
                    lu4 lu4VarC = nt6.c(iu4Var, 1.0f);
                    hh1 hh1VarA3 = gh1.a(jsVar, ro3.h0, ra3Var5, 0);
                    int iHashCode3 = Long.hashCode(ra3Var5.T);
                    qk5 qk5VarL3 = ra3Var5.l();
                    lu4 lu4VarD3 = x29.d(ra3Var5, lu4VarC);
                    qk1.h.getClass();
                    ra3Var5.e0();
                    if (ra3Var5.S) {
                        ra3Var5.k(e04Var);
                    } else {
                        ra3Var5.n0();
                    }
                    t58.e(m7a.a0, ra3Var5, hh1VarA3);
                    t58.e(m7a.Z, ra3Var5, qk5VarL3);
                    t58.e(m7a.b0, ra3Var5, Integer.valueOf(iHashCode3));
                    t58.d(ra3Var5);
                    t58.e(m7a.Y, ra3Var5, lu4VarD3);
                    lu4 lu4VarM3 = ze9.m(nt6.p(nt6.c(iu4Var, 1.0f), 3), 8.0f, 22.0f, 0.0f, 0.0f, 12);
                    String strC2 = p6a.c(R.string.helpful_tips_small_title, ra3Var5);
                    i07 i07Var2 = jn4.a;
                    nc7.b(strC2, lu4VarM3, ((hn4) ra3Var5.j(i07Var2)).a.a, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((hn4) ra3Var5.j(i07Var2)).b.h, ra3Var5, 0, 0, 131064);
                    lu4 lu4VarM4 = ze9.m(nt6.f(iu4Var, st6.f, Float.NaN), 0.0f, 14.0f, 0.0f, 0.0f, 13);
                    boolean zBooleanValue2 = ((Boolean) qz6Var2.getValue()).booleanValue();
                    sq1 sq1Var2 = sq1.Y;
                    Object objO7 = ra3Var5.O();
                    if (objO7 == lo8Var) {
                        objO7 = new gg1(2);
                        ra3Var5.k0(objO7);
                    }
                    x83 x83Var5 = (x83) objO7;
                    boolean zH6 = ra3Var5.h(wn6Var);
                    Object objO8 = ra3Var5.O();
                    if (zH6 || objO8 == lo8Var) {
                        objO8 = new pn6(wn6Var, i2);
                        ra3Var5.k0(objO8);
                    }
                    m2a.d(lu4VarM4, zBooleanValue2, false, false, R.drawable.ic_hint_sparkle, R.string.helpful_tips_title, R.string.helpful_tips_description, sq1Var2, x83Var5, (x83) objO8, dx2.CYAN, ra3Var5, 918556032, 48);
                    ra3Var5.p(true);
                }
                break;
            case a85.ANIM_SPEED_LEFT_FIELD_NUMBER /* 27 */:
                ((Integer) obj2).getClass();
                r2a.a((wn6) obj4, (q05) obj3, (ra3) obj, hv9.j(1));
                break;
            case a85.ANIM_SPEED_RIGHT_FIELD_NUMBER /* 28 */:
                ((Integer) obj2).getClass();
                w2a.a((fo6) obj4, (q05) obj3, (ra3) obj, hv9.j(1));
                break;
            default:
                uz4 uz4Var = (uz4) obj4;
                ih1 ih1Var = (ih1) obj3;
                ra3 ra3Var6 = (ra3) obj;
                int iIntValue6 = ((Integer) obj2).intValue();
                if (!ra3Var6.R(iIntValue6 & 1, (iIntValue6 & 3) != 2)) {
                    ra3Var6.U();
                } else {
                    j05 j05Var = uz4Var.V;
                    j05Var.getClass();
                    ((a70) j05Var).Z.s(ih1Var, uz4Var, ra3Var6, 0);
                }
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ ow4(int i, Object obj, Object obj2, int i2) {
        this.U = i2;
        this.W = obj;
        this.V = obj2;
    }
}
