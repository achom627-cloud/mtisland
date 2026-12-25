package defpackage;

import com.pryshedko.mtisland.R;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class sv5 implements o93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ List V;
    public final /* synthetic */ vd6 W;
    public final /* synthetic */ yv5 X;

    public /* synthetic */ sv5(List list, vd6 vd6Var, yv5 yv5Var, int i) {
        this.U = i;
        this.V = list;
        this.W = vd6Var;
        this.X = yv5Var;
    }

    @Override // defpackage.o93
    public final Object h(Object obj, Object obj2, Object obj3) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        lo8 lo8Var = wk1.a;
        yv5 yv5Var = this.X;
        vd6 vd6Var = this.W;
        switch (i) {
            case 0:
                ra3 ra3Var = (ra3) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((nl) obj).getClass();
                if (!ra3Var.R(iIntValue & 1, (iIntValue & 17) != 16)) {
                    ra3Var.U();
                } else {
                    vr4 vr4Var = vr4.W;
                    vr4 vr4Var2 = vr4.V;
                    vr4 vr4Var3 = vr4.U;
                    List listL = qz8.l(vr4Var2, vr4Var3, vr4Var);
                    vr4 vr4Var4 = vd6Var.n;
                    boolean zH = ra3Var.h(yv5Var);
                    Object objO = ra3Var.O();
                    if (zH || objO == lo8Var) {
                        objO = new ov5(yv5Var, 12);
                        ra3Var.k0(objO);
                    }
                    gs9.b(R.string.mini_capsule_alignment, this.V, listL, vr4Var4, vr4Var3, true, (z83) objO, ra3Var, 221568);
                }
                break;
            default:
                ra3 ra3Var2 = (ra3) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((nl) obj).getClass();
                if (!ra3Var2.R(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    ra3Var2.U();
                } else {
                    mt0 mt0Var = mt0.V;
                    mt0 mt0Var2 = mt0.U;
                    List listL2 = qz8.l(mt0Var2, mt0Var);
                    mt0 mt0Var3 = vd6Var.r;
                    boolean zH2 = ra3Var2.h(yv5Var);
                    Object objO2 = ra3Var2.O();
                    if (zH2 || objO2 == lo8Var) {
                        objO2 = new ov5(yv5Var, 10);
                        ra3Var2.k0(objO2);
                    }
                    gs9.b(R.string.profile_settings_capsule_mode, this.V, listL2, mt0Var3, mt0Var2, false, (z83) objO2, ra3Var2, 221568);
                }
                break;
        }
        return mm7Var;
    }
}
