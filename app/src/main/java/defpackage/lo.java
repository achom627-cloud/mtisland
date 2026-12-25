package defpackage;

import android.view.Window;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class lo implements eo1, lq4 {
    public final /* synthetic */ vo U;

    public /* synthetic */ lo(vo voVar) {
        this.U = voVar;
    }

    @Override // defpackage.lq4
    public boolean C(wp4 wp4Var) {
        Window.Callback callback;
        if (wp4Var != wp4Var.k()) {
            return true;
        }
        vo voVar = this.U;
        if (!voVar.y0 || (callback = voVar.f0.getCallback()) == null || voVar.J0) {
            return true;
        }
        callback.onMenuOpened(108, wp4Var);
        return true;
    }

    @Override // defpackage.lq4
    public void g(wp4 wp4Var, boolean z) {
        uo uoVar;
        wp4 wp4VarK = wp4Var.k();
        int i = 0;
        boolean z2 = wp4VarK != wp4Var;
        if (z2) {
            wp4Var = wp4VarK;
        }
        vo voVar = this.U;
        uo[] uoVarArr = voVar.E0;
        int length = uoVarArr != null ? uoVarArr.length : 0;
        while (true) {
            if (i < length) {
                uoVar = uoVarArr[i];
                if (uoVar != null && uoVar.h == wp4Var) {
                    break;
                } else {
                    i++;
                }
            } else {
                uoVar = null;
                break;
            }
        }
        if (uoVar != null) {
            if (!z2) {
                voVar.w(uoVar, z);
            } else {
                voVar.u(uoVar.a, uoVar, wp4VarK);
                voVar.w(uoVar, true);
            }
        }
    }
}
