package defpackage;

import android.app.RemoteInput;
import android.content.Context;
import com.pryshedko.mtisland.AppActivity;
import com.pryshedko.mtisland.R;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class fn implements n93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ boolean V;
    public final /* synthetic */ Object W;

    public /* synthetic */ fn(AppActivity appActivity, boolean z) {
        this.U = 0;
        this.W = appActivity;
        this.V = z;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        er3 er3Var;
        p11 p11Var;
        h21 h21Var;
        int i = this.U;
        lo8 lo8Var = wk1.a;
        boolean z = this.V;
        mm7 mm7Var = mm7.a;
        Object obj3 = this.W;
        switch (i) {
            case 0:
                AppActivity appActivity = (AppActivity) obj3;
                ra3 ra3Var = (ra3) obj;
                int iIntValue = ((Integer) obj2).intValue();
                int i2 = AppActivity.z0;
                if (!ra3Var.R(iIntValue & 1, (iIntValue & 3) != 2)) {
                    ra3Var.U();
                } else {
                    oy4 oy4VarC = a5a.c(appActivity.x().h, ra3Var);
                    Context context = (Context) ra3Var.j(id.b);
                    oy4 oy4VarB = a5a.b(appActivity.x().b.b(), 0, null, ra3Var, 48, 2);
                    oy4 oy4VarB2 = a5a.b(appActivity.x().b.a(), 0, null, ra3Var, 48, 2);
                    Object objO = ra3Var.O();
                    if (objO == lo8Var) {
                        objO = a5a.k(Boolean.FALSE);
                        ra3Var.k0(objO);
                    }
                    oy4 oy4Var = (oy4) objO;
                    Object objO2 = ra3Var.O();
                    if (objO2 == lo8Var) {
                        objO2 = a5a.k(Boolean.FALSE);
                        ra3Var.k0(objO2);
                    }
                    oy4 oy4Var2 = (oy4) objO2;
                    Object objO3 = ra3Var.O();
                    if (objO3 == lo8Var) {
                        objO3 = new sh(oy4Var, 1);
                        ra3Var.k0(objO3);
                    }
                    y2a.b(context, (z83) objO3, ra3Var, 48);
                    oy4 oy4VarC2 = a5a.c(appActivity.x().f.k, ra3Var);
                    oy4 oy4VarC3 = a5a.c(appActivity.x().j, ra3Var);
                    oy4 oy4VarC4 = a5a.c(appActivity.x().k, ra3Var);
                    oy4 oy4VarC5 = a5a.c(appActivity.x().i, ra3Var);
                    oy4 oy4VarC6 = a5a.c(appActivity.x().l, ra3Var);
                    gx5 gx5VarA = xq7.a.a(oy4VarC2.getValue());
                    ql1 ql1Var = dj6.a;
                    Map map = (Map) oy4VarC4.getValue();
                    xj4 xj4VarX = appActivity.x();
                    boolean zH = ra3Var.h(xj4VarX);
                    Object objO4 = ra3Var.O();
                    if (zH || objO4 == lo8Var) {
                        objO4 = new mn(2, xj4VarX, xj4.class, "setSelectViewMode", "setSelectViewMode(Ljava/lang/String;Lcom/pryshedko/mtisland/ui/composables/app/content/cards/addcards/selectitem/SelectViewMode;)V", 0, 0, 0);
                        ra3Var.k0(objO4);
                    }
                    e39.b(new gx5[]{gx5VarA, ql1Var.a(new vj6(map, (n93) ((y93) objO4))), dj6.b.a(Boolean.valueOf(oz3.d(oy4VarC5.getValue(), Boolean.TRUE))), nq.a.a(oy4VarC6.getValue())}, i29.c(1105017326, new jn(oy4VarB, oy4VarB2, appActivity, oy4Var, oy4Var2, oy4VarC3, oy4VarC, context, this.V), ra3Var), ra3Var, 48);
                }
                break;
            case 1:
                ((Integer) obj2).getClass();
                k58.f((zm5) obj3, z, (ra3) obj, hv9.j(1));
                break;
            case 2:
                ((Integer) obj2).getClass();
                u59.c((rb7) obj3, z, (ra3) obj, hv9.j(1));
                break;
            case 3:
                qh3 qh3Var = (qh3) obj3;
                ra3 ra3Var2 = (ra3) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (!ra3Var2.R(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    ra3Var2.U();
                } else {
                    hh1 hh1VarA = gh1.a(i18.c, ro3.h0, ra3Var2, 0);
                    int iHashCode = Long.hashCode(ra3Var2.T);
                    qk5 qk5VarL = ra3Var2.l();
                    iu4 iu4Var = iu4.b;
                    lu4 lu4VarD = x29.d(ra3Var2, iu4Var);
                    qk1.h.getClass();
                    ra3Var2.e0();
                    boolean z2 = ra3Var2.S;
                    e04 e04Var = u64.M0;
                    if (z2) {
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
                    lu4 lu4VarJ = ze9.j(nt6.p(nt6.f(iu4Var, et1.d, Float.NaN), 2), et1.c + 4.0f, 10.0f);
                    String strC = p6a.c(R.string.profile_settings_dialog_title, ra3Var2);
                    hd7 hd7VarA = et1.a(ra3Var2);
                    i07 i07Var = jn4.a;
                    nc7.b(strC, lu4VarJ, ((hn4) ra3Var2.j(i07Var)).a.q, null, 0L, null, null, 0L, new z87(5), 0L, 2, false, 2, 0, hd7VarA, ra3Var2, 0, 24960, 109560);
                    final int i3 = z ? R.drawable.example_collapsed_night : R.drawable.example_collapsed_day;
                    final int i4 = z ? R.drawable.example_mini_night : R.drawable.example_mini_day;
                    final int i5 = z ? R.drawable.example_expanded_night : R.drawable.example_expanded_day;
                    k74 k74Var = new k74(1.0f, false);
                    z20 z20Var = ro3.i0;
                    boolean zD = ra3Var2.d(i3) | ra3Var2.d(i4) | ra3Var2.d(i5);
                    Object objO5 = ra3Var2.O();
                    if (zD || objO5 == lo8Var) {
                        objO5 = new z83() { // from class: ph3
                            @Override // defpackage.z83
                            public final Object n(Object obj4) {
                                j94 j94Var = (j94) obj4;
                                j94Var.getClass();
                                j94.g(j94Var, null, new ij1(1449606879, true, new mh3(i3, 1)), 3);
                                j94.g(j94Var, null, new ij1(-655401208, true, new wj1(13)), 3);
                                j94.g(j94Var, null, new ij1(-1485050201, true, new mh3(i4, 2)), 3);
                                j94.g(j94Var, null, new ij1(1980268102, true, new wj1(14)), 3);
                                j94.g(j94Var, null, new ij1(1150619109, true, new mh3(i5, 3)), 3);
                                j94.g(j94Var, null, new ij1(320970116, true, new wj1(12)), 3);
                                return mm7.a;
                            }
                        };
                        ra3Var2.k0(objO5);
                    }
                    s8a.a(k74Var, null, null, null, z20Var, null, false, null, (z83) objO5, ra3Var2, 196608, 478);
                    lu4 lu4VarD2 = r48.d(ln8.e(nt6.f(nt6.c(ze9.i(iu4Var, et1.b), 1.0f), st6.E, Float.NaN), t86.a(100)), ((hn4) ra3Var2.j(i07Var)).a.a, ej9.a);
                    boolean zH2 = ra3Var2.h(qh3Var);
                    Object objO6 = ra3Var2.O();
                    if (zH2 || objO6 == lo8Var) {
                        objO6 = new nh3(qh3Var, 1);
                        ra3Var2.k0(objO6);
                    }
                    lu4 lu4VarB = u58.b(lu4VarD2, false, null, null, (x83) objO6, 15);
                    sn4 sn4VarD = o70.d(ro3.V, false);
                    int iHashCode2 = Long.hashCode(ra3Var2.T);
                    qk5 qk5VarL2 = ra3Var2.l();
                    lu4 lu4VarD3 = x29.d(ra3Var2, lu4VarB);
                    ra3Var2.e0();
                    if (ra3Var2.S) {
                        ra3Var2.k(e04Var);
                    } else {
                        ra3Var2.n0();
                    }
                    t58.e(xj1Var, ra3Var2, sn4VarD);
                    t58.e(xj1Var2, ra3Var2, qk5VarL2);
                    hi0.r(iHashCode2, ra3Var2, xj1Var3, ra3Var2);
                    t58.e(xj1Var4, ra3Var2, lu4VarD3);
                    nc7.b(p6a.c(R.string.dialog_guide_close_button, ra3Var2), t70.a.a(iu4Var, ro3.Z), ((hn4) ra3Var2.j(i07Var)).a.b, null, 0L, null, null, 0L, new z87(3), 0L, 0, false, 0, 0, ((hn4) ra3Var2.j(i07Var)).b.m, ra3Var2, 0, 0, 130040);
                    ra3Var2.p(true);
                    ra3Var2.p(true);
                }
                break;
            case 4:
                q05 q05Var = (q05) obj3;
                ra3 ra3Var3 = (ra3) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                if (!ra3Var3.R(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    ra3Var3.U();
                } else {
                    dx2 dx2Var = dx2.BLUE;
                    long jC = dx2Var.c(z);
                    long jA = dx2Var.a(z);
                    boolean zH3 = ra3Var3.h(q05Var);
                    Object objO7 = ra3Var3.O();
                    if (zH3 || objO7 == lo8Var) {
                        objO7 = new u5(q05Var, 29);
                        ra3Var3.k0(objO7);
                    }
                    lk4.b(jC, jA, (x83) objO7, ra3Var3, 0);
                }
                break;
            case 5:
                u10 u10Var = (u10) obj3;
                long jLongValue = ((Long) obj).longValue();
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                if (!z) {
                    u10Var.getClass();
                    xq7.I(u10Var, new o10(u10Var, jLongValue, zBooleanValue, null, 2));
                } else {
                    u10Var.getClass();
                    xq7.I(u10Var, new o10(u10Var, jLongValue, zBooleanValue, null, 1));
                }
                break;
            default:
                qz6 qz6Var = (qz6) obj3;
                ra3 ra3Var4 = (ra3) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                if (!ra3Var4.R(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    ra3Var4.U();
                } else {
                    String strC2 = p6a.c(R.string.test_notification_title, ra3Var4);
                    String strC3 = p6a.c(R.string.test_notification_description, ra3Var4);
                    String strC4 = p6a.c(R.string.test_notification_button_1, ra3Var4);
                    String strC5 = p6a.c(R.string.test_notification_button_2, ra3Var4);
                    j26 j26Var = new j26();
                    Object objO8 = ra3Var4.O();
                    if (objO8 == lo8Var) {
                        us6 us6Var = new us6(null, strC2, strC3, qz8.l(new a75(strC4, null, null), new a75(strC5, null, new RemoteInput.Builder("reply_key").setLabel("Введите ответ").setChoices(new String[]{"Да", "Нет"}).setAllowFreeFormInput(true).build())), 982399);
                        ra3Var4.k0(us6Var);
                        objO8 = us6Var;
                    }
                    j26Var.U = (us6) objO8;
                    rt0 rt0Var = (rt0) qz6Var.getValue();
                    long j = rt0Var != null ? rt0Var.h : 0L;
                    rt0 rt0Var2 = (rt0) qz6Var.getValue();
                    if (rt0Var2 == null || (er3Var = rt0Var2.g) == null) {
                        er3Var = er3.W;
                    }
                    er3 er3Var2 = er3Var;
                    rt0 rt0Var3 = (rt0) qz6Var.getValue();
                    if (rt0Var3 == null || (p11Var = rt0Var3.i) == null) {
                        p11Var = p11.U;
                    }
                    p11 p11Var2 = p11Var;
                    rt0 rt0Var4 = (rt0) qz6Var.getValue();
                    boolean z3 = rt0Var4 != null ? rt0Var4.j : true;
                    rt0 rt0Var5 = (rt0) qz6Var.getValue();
                    int i6 = rt0Var5 != null ? rt0Var5.k : 0;
                    rt0 rt0Var6 = (rt0) qz6Var.getValue();
                    if (rt0Var6 == null || (h21Var = rt0Var6.l) == null) {
                        h21Var = h21.V;
                    }
                    us6 us6Var2 = (us6) j26Var.U;
                    hc hcVar = new hc(11, j26Var);
                    Object objO9 = ra3Var4.O();
                    if (objO9 == lo8Var) {
                        objO9 = new gg1(2);
                        ra3Var4.k0(objO9);
                    }
                    uc9.c(this.V, false, j, er3Var2, p11Var2, z3, i6, h21Var, us6Var2, 20.0f, 20.0f, hcVar, (x83) objO9, ra3Var4, 939524144, 390);
                }
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ fn(Object obj, boolean z, int i, int i2) {
        this.U = i2;
        this.W = obj;
        this.V = z;
    }

    public /* synthetic */ fn(boolean z, Object obj, int i) {
        this.U = i;
        this.V = z;
        this.W = obj;
    }
}
