package defpackage;

import com.pryshedko.mtisland.R;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f31 implements n93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ gi5 V;

    public /* synthetic */ f31(gi5 gi5Var, int i) {
        this.U = i;
        this.V = gi5Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.U;
        lo8 lo8Var = wk1.a;
        mm7 mm7Var = mm7.a;
        gi5 gi5Var = this.V;
        ra3 ra3Var = (ra3) obj;
        int iIntValue = ((Integer) obj2).intValue();
        switch (i) {
            case 0:
                if (!ra3Var.R(iIntValue & 1, (iIntValue & 3) != 2)) {
                    ra3Var.U();
                } else {
                    int iA = gi5Var.a();
                    boolean zF = ra3Var.f(gi5Var);
                    Object objO = ra3Var.O();
                    if (zF || objO == lo8Var) {
                        objO = new g31(gi5Var, 0);
                        ra3Var.k0(objO);
                    }
                    o58.e(iA, (z83) objO, ra3Var, 6);
                }
                break;
            case 1:
                if (!ra3Var.R(iIntValue & 1, (iIntValue & 3) != 2)) {
                    ra3Var.U();
                } else {
                    int iA2 = gi5Var.a();
                    boolean zF2 = ra3Var.f(gi5Var);
                    Object objO2 = ra3Var.O();
                    if (zF2 || objO2 == lo8Var) {
                        objO2 = new g31(gi5Var, 1);
                        ra3Var.k0(objO2);
                    }
                    w48.e(iA2, (z83) objO2, ra3Var, 0);
                }
                break;
            case 2:
                if (!ra3Var.R(iIntValue & 1, (iIntValue & 3) != 2)) {
                    ra3Var.U();
                } else {
                    int iA3 = gi5Var.a();
                    vt5.c(iA3 != 1 ? iA3 != 2 ? R.string.profile_settings_collapsed_title : R.string.profile_settings_expanded_title : R.string.profile_settings_mini_title, ra3Var, 0);
                }
                break;
            case 3:
                if (!ra3Var.R(iIntValue & 1, (iIntValue & 3) != 2)) {
                    ra3Var.U();
                } else {
                    int iA4 = gi5Var.a();
                    boolean zF3 = ra3Var.f(gi5Var);
                    Object objO3 = ra3Var.O();
                    if (zF3 || objO3 == lo8Var) {
                        objO3 = new g31(gi5Var, 4);
                        ra3Var.k0(objO3);
                    }
                    gs9.a(iA4, (z83) objO3, ra3Var, 0);
                }
                break;
            default:
                if (!ra3Var.R(iIntValue & 1, (iIntValue & 3) != 2)) {
                    ra3Var.U();
                } else {
                    int iA5 = gi5Var.a();
                    boolean zF4 = ra3Var.f(gi5Var);
                    Object objO4 = ra3Var.O();
                    if (zF4 || objO4 == lo8Var) {
                        objO4 = new g31(gi5Var, 5);
                        ra3Var.k0(objO4);
                    }
                    gs9.a(iA5, (z83) objO4, ra3Var, 0);
                }
                break;
        }
        return mm7Var;
    }
}
