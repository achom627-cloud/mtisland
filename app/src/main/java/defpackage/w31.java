package defpackage;

import com.pryshedko.mtisland.R;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class w31 implements o93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ b8 V;
    public final /* synthetic */ qz6 W;

    public /* synthetic */ w31(b8 b8Var, qz6 qz6Var, int i) {
        this.U = i;
        this.V = b8Var;
        this.W = qz6Var;
    }

    @Override // defpackage.o93
    public final Object h(Object obj, Object obj2, Object obj3) {
        int i = this.U;
        int i2 = 5;
        mm7 mm7Var = mm7.a;
        lo8 lo8Var = wk1.a;
        qz6 qz6Var = this.W;
        b8 b8Var = this.V;
        switch (i) {
            case 0:
                ra3 ra3Var = (ra3) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((q74) obj).getClass();
                if (!ra3Var.R(iIntValue & 1, (iIntValue & 17) != 16)) {
                    ra3Var.U();
                } else {
                    p11 p11Var = ((y31) qz6Var.getValue()).a.W0;
                    boolean zH = ra3Var.h(b8Var);
                    Object objO = ra3Var.O();
                    if (zH || objO == lo8Var) {
                        objO = new u31(b8Var, 4);
                        ra3Var.k0(objO);
                    }
                    fba.a(p11Var, (z83) objO, ra3Var, 0);
                }
                break;
            case 1:
                ra3 ra3Var2 = (ra3) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((q74) obj).getClass();
                if (!ra3Var2.R(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    ra3Var2.U();
                } else {
                    int i3 = ((y31) qz6Var.getValue()).a.j0;
                    boolean zH2 = ra3Var2.h(b8Var);
                    Object objO2 = ra3Var2.O();
                    if (zH2 || objO2 == lo8Var) {
                        objO2 = new u31(b8Var, i2);
                        ra3Var2.k0(objO2);
                    }
                    zw3.a(i3, (z83) objO2, ra3Var2, 0);
                }
                break;
            default:
                ra3 ra3Var3 = (ra3) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((q74) obj).getClass();
                if (!ra3Var3.R(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    ra3Var3.U();
                } else {
                    boolean zG = ra3Var3.g(((y31) qz6Var.getValue()).a.d0);
                    Object objO3 = ra3Var3.O();
                    int i4 = 8;
                    if (zG || objO3 == lo8Var) {
                        pd4 pd4VarG = qz8.g();
                        pd4VarG.add(new tm7(R.string.vibration_settings, -1, ((y31) qz6Var.getValue()).a.d0, true, true, new u31(b8Var, i4)));
                        objO3 = qz8.f(pd4VarG);
                        ra3Var3.k0(objO3);
                    }
                    List list = (List) objO3;
                    wm8.a(b8Var, ra3Var3, 8);
                    boolean zH3 = ra3Var3.h(b8Var);
                    Object objO4 = ra3Var3.O();
                    if (zH3 || objO4 == lo8Var) {
                        objO4 = new t31(b8Var, i2);
                        ra3Var3.k0(objO4);
                    }
                    k58.e(R.string.add_slider_vibration_behaviour, (x83) objO4, list, ra3Var3, 0);
                }
                break;
        }
        return mm7Var;
    }
}
