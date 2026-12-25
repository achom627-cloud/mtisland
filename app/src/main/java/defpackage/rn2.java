package defpackage;

import com.pryshedko.mtisland.R;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class rn2 implements o93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ float W;
    public final /* synthetic */ Object X;

    public /* synthetic */ rn2(Object obj, float f, Object obj2, int i) {
        this.U = i;
        this.V = obj;
        this.W = f;
        this.X = obj2;
    }

    @Override // defpackage.o93
    public final Object h(Object obj, Object obj2, Object obj3) {
        int i = this.U;
        lo8 lo8Var = wk1.a;
        iu4 iu4Var = iu4.b;
        mm7 mm7Var = mm7.a;
        Object obj4 = this.X;
        Object obj5 = this.V;
        switch (i) {
            case 0:
                qz6 qz6Var = (qz6) obj5;
                tn2 tn2Var = (tn2) obj4;
                ra3 ra3Var = (ra3) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((q74) obj).getClass();
                if (!ra3Var.R(iIntValue & 1, (iIntValue & 17) != 16)) {
                    ra3Var.U();
                } else {
                    lu4 lu4VarP = nt6.p(nt6.c(ze9.m(iu4.b, 0.0f, 200.0f, 0.0f, 0.0f, 13), 1.0f), 3);
                    float fIntValue = ((Number) qz6Var.getValue()).intValue();
                    boolean zH = ra3Var.h(tn2Var);
                    Object objO = ra3Var.O();
                    if (zH || objO == lo8Var) {
                        objO = new on2(tn2Var, 0);
                        ra3Var.k0(objO);
                    }
                    z83 z83Var = (z83) objO;
                    Object objO2 = ra3Var.O();
                    if (objO2 == lo8Var) {
                        objO2 = new gg1(2);
                        ra3Var.k0(objO2);
                    }
                    q4a.b(lu4VarP, R.string.edit_screen_x_position, R.drawable.ic_move_left, R.drawable.ic_move_right, fIntValue, 0.0f, this.W, R.string.edit_screen_btn_reset, false, z83Var, (x83) objO2, ra3Var, 100859910, 6);
                }
                break;
            case 1:
                qz6 qz6Var2 = (qz6) obj5;
                tn2 tn2Var2 = (tn2) obj4;
                ra3 ra3Var2 = (ra3) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((q74) obj).getClass();
                if (!ra3Var2.R(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    ra3Var2.U();
                } else {
                    lu4 lu4VarP2 = nt6.p(nt6.c(iu4Var, 1.0f), 3);
                    float fIntValue2 = ((Number) qz6Var2.getValue()).intValue();
                    boolean zH2 = ra3Var2.h(tn2Var2);
                    Object objO3 = ra3Var2.O();
                    if (zH2 || objO3 == lo8Var) {
                        objO3 = new on2(tn2Var2, 2);
                        ra3Var2.k0(objO3);
                    }
                    z83 z83Var2 = (z83) objO3;
                    Object objO4 = ra3Var2.O();
                    if (objO4 == lo8Var) {
                        objO4 = new gg1(2);
                        ra3Var2.k0(objO4);
                    }
                    q4a.b(lu4VarP2, R.string.edit_screen_y_position, R.drawable.ic_move_up, R.drawable.ic_move_down, fIntValue2, 0.0f, this.W, R.string.edit_screen_btn_reset, false, z83Var2, (x83) objO4, ra3Var2, 100859910, 6);
                }
                break;
            default:
                pm7 pm7Var = (pm7) obj5;
                mo6 mo6Var = (mo6) obj4;
                ra3 ra3Var3 = (ra3) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((nl) obj).getClass();
                if (!ra3Var3.R(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    ra3Var3.U();
                } else {
                    k58.d(pm7Var, ln8.e(ze9.l(iu4Var, 16.0f, this.W, 16.0f, 0.0f), mo6Var), ra3Var3, 8);
                }
                break;
        }
        return mm7Var;
    }
}
