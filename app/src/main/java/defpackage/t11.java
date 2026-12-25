package defpackage;

import com.pryshedko.mtisland.R;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class t11 implements o93 {
    public final /* synthetic */ int U = 1;
    public final /* synthetic */ n6 V;
    public final /* synthetic */ qz6 W;

    public /* synthetic */ t11(n6 n6Var, qz6 qz6Var) {
        this.V = n6Var;
        this.W = qz6Var;
    }

    @Override // defpackage.o93
    public final Object h(Object obj, Object obj2, Object obj3) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        lo8 lo8Var = wk1.a;
        qz6 qz6Var = this.W;
        n6 n6Var = this.V;
        int i2 = 0;
        switch (i) {
            case 0:
                ra3 ra3Var = (ra3) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((q74) obj).getClass();
                if (!ra3Var.R(iIntValue & 1, (iIntValue & 17) != 16)) {
                    ra3Var.U();
                } else {
                    int i3 = ((y31) qz6Var.getValue()).a.j0;
                    boolean zH = ra3Var.h(n6Var);
                    Object objO = ra3Var.O();
                    if (zH || objO == lo8Var) {
                        objO = new r11(n6Var, i2);
                        ra3Var.k0(objO);
                    }
                    zw3.a(i3, (z83) objO, ra3Var, 0);
                }
                break;
            default:
                ra3 ra3Var2 = (ra3) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((q74) obj).getClass();
                if (!ra3Var2.R(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    ra3Var2.U();
                } else {
                    boolean zG = ra3Var2.g(((y31) qz6Var.getValue()).a.d0) | ra3Var2.g(((y31) qz6Var.getValue()).a.P0);
                    Object objO2 = ra3Var2.O();
                    if (zG || objO2 == lo8Var) {
                        pd4 pd4VarG = qz8.g();
                        pd4VarG.add(new tm7(R.string.vibration_settings, -1, ((y31) qz6Var.getValue()).a.d0, true, true, new r11(n6Var, 3)));
                        pd4VarG.add(new tm7(R.string.battery_use_fahrenheit, -1, ((y31) qz6Var.getValue()).a.P0, false, true, new r11(n6Var, 4)));
                        objO2 = qz8.f(pd4VarG);
                        ra3Var2.k0(objO2);
                    }
                    List list = (List) objO2;
                    wm8.a(n6Var, ra3Var2, 8);
                    boolean zH2 = ra3Var2.h(n6Var);
                    Object objO3 = ra3Var2.O();
                    if (zH2 || objO3 == lo8Var) {
                        objO3 = new q11(n6Var, 6);
                        ra3Var2.k0(objO3);
                    }
                    k58.e(R.string.add_slider_vibration_behaviour, (x83) objO3, list, ra3Var2, 0);
                }
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ t11(qz6 qz6Var, n6 n6Var) {
        this.W = qz6Var;
        this.V = n6Var;
    }
}
