package defpackage;

import com.pryshedko.mtisland.R;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class q55 implements o93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ oy4 V;

    public /* synthetic */ q55(oy4 oy4Var, int i) {
        this.U = i;
        this.V = oy4Var;
    }

    @Override // defpackage.o93
    public final Object h(Object obj, Object obj2, Object obj3) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        lo8 lo8Var = wk1.a;
        oy4 oy4Var = this.V;
        switch (i) {
            case 0:
                ra3 ra3Var = (ra3) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((nl) obj).getClass();
                if (!ra3Var.R(iIntValue & 1, (iIntValue & 17) != 16)) {
                    ra3Var.U();
                } else {
                    Object objO = ra3Var.O();
                    if (objO == lo8Var) {
                        objO = new l84(oy4Var, 11);
                        ra3Var.k0(objO);
                    }
                    p49.a((x83) objO, ra3Var, 54);
                }
                break;
            default:
                q74 q74Var = (q74) obj;
                ra3 ra3Var2 = (ra3) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                q74Var.getClass();
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= ra3Var2.f(q74Var) ? 4 : 2;
                }
                if (!ra3Var2.R(1 & iIntValue2, (iIntValue2 & 19) != 18)) {
                    ra3Var2.U();
                } else {
                    lu4 lu4VarM = ze9.m(nt6.f(q74.b(q74Var, iu4.b), st6.f, Float.NaN), 0.0f, 14.0f, 0.0f, 0.0f, 13);
                    sq1 sq1Var = sq1.V;
                    Object objO2 = ra3Var2.O();
                    if (objO2 == lo8Var) {
                        objO2 = new gg1(2);
                        ra3Var2.k0(objO2);
                    }
                    x83 x83Var = (x83) objO2;
                    Object objO3 = ra3Var2.O();
                    if (objO3 == lo8Var) {
                        objO3 = new l84(oy4Var, 25);
                        ra3Var2.k0(objO3);
                    }
                    m2a.d(lu4VarM, false, false, false, R.drawable.ic_doc, R.string.app_settings_app_licenses, -1, sq1Var, x83Var, (x83) objO3, dx2.SLATE, ra3Var2, 920128944, 54);
                }
                break;
        }
        return mm7Var;
    }
}
