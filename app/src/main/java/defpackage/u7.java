package defpackage;

import com.pryshedko.mtisland.R;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class u7 implements n93 {
    public final /* synthetic */ int U = 0;
    public final /* synthetic */ w7 V;
    public final /* synthetic */ oy4 W;
    public final /* synthetic */ qz6 X;

    public /* synthetic */ u7(w7 w7Var, oy4 oy4Var, oy4 oy4Var2) {
        this.V = w7Var;
        this.W = oy4Var;
        this.X = oy4Var2;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        lo8 lo8Var = wk1.a;
        qz6 qz6Var = this.X;
        oy4 oy4Var = this.W;
        w7 w7Var = this.V;
        switch (i) {
            case 0:
                ra3 ra3Var = (ra3) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!ra3Var.R(iIntValue & 1, (iIntValue & 3) != 2)) {
                    ra3Var.U();
                } else {
                    boolean z = ((n31) oy4Var.getValue()).a;
                    boolean z2 = ((n31) oy4Var.getValue()).b;
                    boolean z3 = ((y31) qz6Var.getValue()).a.K;
                    boolean zH = ra3Var.h(w7Var);
                    Object objO = ra3Var.O();
                    if (zH || objO == lo8Var) {
                        objO = new k7(w7Var, 12);
                        ra3Var.k0(objO);
                    }
                    x83 x83Var = (x83) objO;
                    boolean zH2 = ra3Var.h(w7Var);
                    Object objO2 = ra3Var.O();
                    if (zH2 || objO2 == lo8Var) {
                        objO2 = new k7(w7Var, 1);
                        ra3Var.k0(objO2);
                    }
                    x83 x83Var2 = (x83) objO2;
                    Object objO3 = ra3Var.O();
                    if (objO3 == lo8Var) {
                        objO3 = new gg1(2);
                        ra3Var.k0(objO3);
                    }
                    x83 x83Var3 = (x83) objO3;
                    boolean zH3 = ra3Var.h(w7Var);
                    Object objO4 = ra3Var.O();
                    if (zH3 || objO4 == lo8Var) {
                        objO4 = new k7(w7Var, 2);
                        ra3Var.k0(objO4);
                    }
                    x83 x83Var4 = (x83) objO4;
                    boolean zH4 = ra3Var.h(w7Var);
                    Object objO5 = ra3Var.O();
                    if (zH4 || objO5 == lo8Var) {
                        objO5 = new k7(w7Var, 3);
                        ra3Var.k0(objO5);
                    }
                    r79.a(z, z2, R.string.add_slider_title, z3, false, true, x83Var, x83Var2, x83Var3, x83Var4, (x83) objO5, ra3Var, 807100416, 0);
                }
                break;
            default:
                ra3 ra3Var2 = (ra3) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (!ra3Var2.R(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    ra3Var2.U();
                } else {
                    boolean z4 = ((y31) oy4Var.getValue()).a.w0;
                    boolean zBooleanValue = z4 ? true : ((Boolean) qz6Var.getValue()).booleanValue();
                    boolean zH5 = ra3Var2.h(w7Var);
                    Object objO6 = ra3Var2.O();
                    if (zH5 || objO6 == lo8Var) {
                        objO6 = new r7(w7Var, 22);
                        ra3Var2.k0(objO6);
                    }
                    v1a.a(R.string.use_custom_settings, zBooleanValue, z4, (z83) objO6, ra3Var2, 0);
                }
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ u7(oy4 oy4Var, qz6 qz6Var, w7 w7Var) {
        this.W = oy4Var;
        this.X = qz6Var;
        this.V = w7Var;
    }
}
