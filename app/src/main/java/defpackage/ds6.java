package defpackage;

import android.app.RemoteAction;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.textclassifier.TextClassification;
import com.pryshedko.mtisland.R;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ds6 implements n93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;

    public /* synthetic */ ds6(int i, Object obj, Object obj2) {
        this.U = i;
        this.V = obj;
        this.W = obj2;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        ad7 ad7Var;
        int i;
        int i2 = this.U;
        lo8 lo8Var = wk1.a;
        mm7 mm7Var = mm7.a;
        Object obj3 = this.W;
        Object obj4 = this.V;
        switch (i2) {
            case 0:
                ((Integer) obj2).getClass();
                x3a.c((hr0) obj4, (x83) obj3, (ra3) obj, hv9.j(57));
                break;
            case 1:
                ((Integer) obj2).getClass();
                u5a.d((c17) obj4, (q05) obj3, (ra3) obj, hv9.j(1));
                break;
            case 2:
                ((Integer) obj2).getClass();
                f7a.e((q05) obj4, (b47) obj3, (ra3) obj, hv9.j(1));
                break;
            case 3:
                ((Integer) obj2).getClass();
                ((wd1) obj4).m((Drawable) obj3, (ra3) obj, hv9.j(49));
                break;
            case 4:
                o93 o93Var = (o93) obj4;
                ta7 ta7Var = (ta7) obj3;
                ra3 ra3Var = (ra3) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!ra3Var.R(iIntValue & 1, (iIntValue & 3) != 2)) {
                    ra3Var.U();
                } else {
                    o93Var.h(ta7Var, ra3Var, 6);
                }
                break;
            case 5:
                rb7 rb7Var = (rb7) obj4;
                gr1 gr1Var = (gr1) obj3;
                n97 n97Var = (n97) obj;
                Context context = (Context) obj2;
                boolean zJ = rb7Var.j();
                nm nmVarM = rb7Var.m();
                l97 l97Var = null;
                String str = nmVarM != null ? nmVarM.V : null;
                ad7 ad7Var2 = rb7Var.v;
                if (ad7Var2 != null) {
                    long j = ad7Var2.a;
                    s95 s95Var = rb7Var.b;
                    ad7Var = new ad7(faa.a(s95Var.l((int) (j >> 32)), s95Var.l((int) (j & 4294967295L))));
                } else {
                    ad7Var = null;
                }
                hm5 hm5Var = rb7Var.i;
                u45 u45Var = new u45(16, rb7Var, gr1Var, context);
                i07 i07Var = im5.a;
                if (str == null || ad7Var == null || hm5Var == null || !(hm5Var instanceof hm5)) {
                    u45Var.n(n97Var);
                    if (str != null && ad7Var != null) {
                        as9.a(n97Var, context, zJ, str, ad7Var.a);
                    }
                } else {
                    long j2 = ad7Var.a;
                    Object obj5 = hm5Var.h;
                    ez4 ez4Var = hm5Var.e;
                    if (ez4Var.f()) {
                        l97 l97Var2 = (l97) hm5Var.g.getValue();
                        if (l97Var2 == null || !ad7.b(j2, l97Var2.b) || !oz3.d(str, l97Var2.a)) {
                            l97Var2 = null;
                        }
                        ez4Var.g(null);
                        l97Var = l97Var2;
                    }
                    if (l97Var == null) {
                        u45Var.n(n97Var);
                    } else {
                        ArrayList arrayList = l97Var.d;
                        TextClassification textClassification = l97Var.c;
                        if (textClassification.getActions().isEmpty()) {
                            i = 0;
                            if ((textClassification.getIcon() != null || !TextUtils.isEmpty(textClassification.getLabel())) && (textClassification.getIntent() != null || textClassification.getOnClickListener() != null)) {
                                n97Var.a.a(new da7(obj5, textClassification, -1, textClassification.getIcon()));
                            }
                        } else {
                            i = 0;
                            n97Var.a.a(new da7(obj5, textClassification, 0, (Drawable) arrayList.get(0)));
                        }
                        u45Var.n(n97Var);
                        List<RemoteAction> actions = textClassification.getActions();
                        int size = actions.size();
                        while (i < size) {
                            actions.get(i);
                            if (i > 0) {
                                n97Var.a.a(new da7(obj5, textClassification, i, (Drawable) arrayList.get(i)));
                            }
                            i++;
                        }
                    }
                    as9.a(n97Var, context, zJ, str, ad7Var.a);
                }
                break;
            case 6:
                ((Integer) obj2).getClass();
                nc7.a((hd7) obj4, (ij1) obj3, (ra3) obj, hv9.j(1));
                break;
            case 7:
                ((Integer) obj2).getClass();
                vd7.b((td7) obj4, (x83) obj3, (ra3) obj, hv9.j(1));
                break;
            case 8:
                ((Integer) obj2).getClass();
                taa.c((q05) obj4, (ne7) obj3, (ra3) obj, hv9.j(1));
                break;
            case 9:
                ((Integer) obj2).getClass();
                cu1.g((uf7) obj4, (q05) obj3, (ra3) obj, hv9.j(1));
                break;
            case 10:
                oy4 oy4Var = (oy4) obj4;
                n93 n93Var = (n93) obj3;
                ra3 ra3Var2 = (ra3) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (!ra3Var2.R(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    ra3Var2.U();
                } else {
                    Object objO = ra3Var2.O();
                    if (objO == lo8Var) {
                        objO = new sh(oy4Var, 26);
                        ra3Var2.k0(objO);
                    }
                    lu4 lu4VarC = ed9.c(iu4.b, (z83) objO);
                    sn4 sn4VarD = o70.d(ro3.V, false);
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
                    t58.e(m7a.a0, ra3Var2, sn4VarD);
                    t58.e(m7a.Z, ra3Var2, qk5VarL);
                    t58.e(m7a.b0, ra3Var2, Integer.valueOf(iHashCode));
                    t58.d(ra3Var2);
                    t58.e(m7a.Y, ra3Var2, lu4VarD);
                    n93Var.k(ra3Var2, 0);
                    ra3Var2.p(true);
                }
                break;
            case 11:
                ((Integer) obj2).getClass();
                dh7.a((qx0) obj4, (z83) obj3, (ra3) obj, hv9.j(9));
                break;
            case 12:
                ((Integer) obj2).getClass();
                k58.d((pm7) obj4, (lu4) obj3, (ra3) obj, hv9.j(9));
                break;
            case 13:
                pu5 pu5Var = (pu5) obj4;
                fg1 fg1Var = (fg1) obj3;
                ra3 ra3Var3 = (ra3) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                if (!ra3Var3.R(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    ra3Var3.U();
                } else {
                    nc7.b(p6a.c(pu5Var.b, ra3Var3), null, fg1Var.a, null, 0L, null, null, 0L, null, 0L, 2, false, 2, 0, ((hn4) ra3Var3.j(jn4.a)).b.n, ra3Var3, 0, 24960, 110586);
                }
                break;
            case 14:
                ((Integer) obj2).getClass();
                cn7.e((en7) obj4, (q05) obj3, (ra3) obj, hv9.j(1));
                break;
            default:
                xc3 xc3Var = (xc3) obj4;
                qc3 qc3Var = (qc3) obj3;
                ra3 ra3Var4 = (ra3) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                if (!ra3Var4.R(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    ra3Var4.U();
                } else {
                    Object objO2 = ra3Var4.O();
                    if (objO2 == lo8Var) {
                        objO2 = lb9.f(new p1(qc3Var, 19), false);
                        ra3Var4.k0(objO2);
                    }
                    n04 n04Var = (n04) objO2;
                    int i3 = xc3Var.n;
                    boolean zD = ra3Var4.d(i3);
                    Object objO3 = ra3Var4.O();
                    if (zD || objO3 == lo8Var) {
                        objO3 = Integer.valueOf(i3 != 1 ? i3 != 2 ? R.string.app_settings_app_theme_follow_system : R.string.app_settings_app_theme_night : R.string.app_settings_app_theme_day);
                        ra3Var4.k0(objO3);
                    }
                    int iIntValue5 = ((Number) objO3).intValue();
                    boolean zD2 = ra3Var4.d(i3) | ra3Var4.g(xc3Var.l) | ra3Var4.g(xc3Var.m);
                    Object objO4 = ra3Var4.O();
                    if (zD2 || objO4 == lo8Var) {
                        pd4 pd4VarG = qz8.g();
                        pd4VarG.add(new tm7(R.string.gesture_settings_auto_close_on_tap, -1, xc3Var.l, false, true, new p1(qc3Var, 20)));
                        pd4VarG.add(new tm7(R.string.gesture_settings_swipe_up_close, -1, xc3Var.m, true, true, new p1(qc3Var, 21)));
                        pd4VarG.add(new rm7(R.string.widget_theme, R.string.gesture_settings_theme_description, n04Var, 0, xc3Var.n, iIntValue5));
                        objO4 = qz8.f(pd4VarG);
                        ra3Var4.k0(objO4);
                    }
                    List list = (List) objO4;
                    boolean zH = ra3Var4.h(qc3Var);
                    Object objO5 = ra3Var4.O();
                    if (zH || objO5 == lo8Var) {
                        objO5 = new qr(qc3Var, 12);
                        ra3Var4.k0(objO5);
                    }
                    k58.e(R.string.gesture_settings_title, (x83) objO5, list, ra3Var4, 0);
                }
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ ds6(int i, Object obj, Object obj2, int i2) {
        this.U = i2;
        this.V = obj;
        this.W = obj2;
    }
}
