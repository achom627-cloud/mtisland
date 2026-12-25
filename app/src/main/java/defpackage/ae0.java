package defpackage;

import com.pryshedko.mtisland.R;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ae0 implements o93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ j6 V;
    public final /* synthetic */ qz6 W;

    public /* synthetic */ ae0(j6 j6Var, qz6 qz6Var, int i) {
        this.U = i;
        this.V = j6Var;
        this.W = qz6Var;
    }

    @Override // defpackage.o93
    public final Object h(Object obj, Object obj2, Object obj3) {
        int i = this.U;
        int i2 = 2;
        mm7 mm7Var = mm7.a;
        lo8 lo8Var = wk1.a;
        qz6 qz6Var = this.W;
        j6 j6Var = this.V;
        int i3 = 1;
        switch (i) {
            case 0:
                ra3 ra3Var = (ra3) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((q74) obj).getClass();
                if (!ra3Var.R(iIntValue & 1, (iIntValue & 17) != 16)) {
                    ra3Var.U();
                } else {
                    boolean zG = ra3Var.g(((y31) qz6Var.getValue()).a.d0);
                    Object objO = ra3Var.O();
                    if (zG || objO == lo8Var) {
                        objO = qz8.k(new tm7(R.string.vibration_settings, -1, ((y31) qz6Var.getValue()).a.d0, true, true, new zd0(j6Var, 3)));
                        ra3Var.k0(objO);
                    }
                    List list = (List) objO;
                    wm8.a(j6Var, ra3Var, 8);
                    boolean zH = ra3Var.h(j6Var);
                    Object objO2 = ra3Var.O();
                    if (zH || objO2 == lo8Var) {
                        objO2 = new yd0(j6Var, 2);
                        ra3Var.k0(objO2);
                    }
                    k58.e(R.string.add_slider_vibration_behaviour, (x83) objO2, list, ra3Var, 0);
                }
                break;
            case 1:
                ra3 ra3Var2 = (ra3) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((q74) obj).getClass();
                if (!ra3Var2.R(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    ra3Var2.U();
                } else {
                    p11 p11Var = ((y31) qz6Var.getValue()).a.W0;
                    boolean zH2 = ra3Var2.h(j6Var);
                    Object objO3 = ra3Var2.O();
                    if (zH2 || objO3 == lo8Var) {
                        objO3 = new zd0(j6Var, i3);
                        ra3Var2.k0(objO3);
                    }
                    fba.a(p11Var, (z83) objO3, ra3Var2, 0);
                }
                break;
            default:
                ra3 ra3Var3 = (ra3) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((q74) obj).getClass();
                if (!ra3Var3.R(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    ra3Var3.U();
                } else {
                    int i4 = ((y31) qz6Var.getValue()).a.j0;
                    boolean zH3 = ra3Var3.h(j6Var);
                    Object objO4 = ra3Var3.O();
                    if (zH3 || objO4 == lo8Var) {
                        objO4 = new zd0(j6Var, i2);
                        ra3Var3.k0(objO4);
                    }
                    zw3.a(i4, (z83) objO4, ra3Var3, 0);
                }
                break;
        }
        return mm7Var;
    }
}
