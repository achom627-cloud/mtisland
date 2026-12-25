package defpackage;

import android.view.View;
import androidx.appcompat.view.menu.ActionMenuItemView;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class e3 extends y63 {
    public final /* synthetic */ int d0 = 0;
    public final /* synthetic */ View e0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e3(ActionMenuItemView actionMenuItemView) {
        super(actionMenuItemView);
        this.e0 = actionMenuItemView;
    }

    @Override // defpackage.y63
    public final yr6 b() {
        g3 g3Var;
        int i = this.d0;
        View view = this.e0;
        switch (i) {
            case 0:
                f3 f3Var = ((ActionMenuItemView) view).i0;
                if (f3Var == null || (g3Var = ((h3) f3Var).a.n0) == null) {
                    return null;
                }
                return g3Var.a();
            default:
                g3 g3Var2 = ((i3) view).a0.m0;
                if (g3Var2 == null) {
                    return null;
                }
                return g3Var2.a();
        }
    }

    @Override // defpackage.y63
    public final boolean c() {
        yr6 yr6VarB;
        int i = this.d0;
        View view = this.e0;
        switch (i) {
            case 0:
                ActionMenuItemView actionMenuItemView = (ActionMenuItemView) view;
                vp4 vp4Var = actionMenuItemView.g0;
                return vp4Var != null && vp4Var.a(actionMenuItemView.d0) && (yr6VarB = b()) != null && yr6VarB.a();
            default:
                ((i3) view).a0.l();
                return true;
        }
    }

    @Override // defpackage.y63
    public boolean d() {
        switch (this.d0) {
            case 1:
                j3 j3Var = ((i3) this.e0).a0;
                if (j3Var.o0 != null) {
                    return false;
                }
                j3Var.c();
                return true;
            default:
                return super.d();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e3(i3 i3Var, i3 i3Var2) {
        super(i3Var2);
        this.e0 = i3Var;
    }
}
