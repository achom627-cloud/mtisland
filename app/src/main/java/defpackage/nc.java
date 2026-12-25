package defpackage;

import android.graphics.Rect;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class nc extends ku4 implements b80, qk6, b44, m64, oi7 {
    public final x i0 = new x(6, this);
    public final /* synthetic */ uc j0;

    public nc(uc ucVar) {
        this.j0 = ucVar;
    }

    @Override // defpackage.b80
    public final Object C0(z35 z35Var, p3 p3Var, sp1 sp1Var) {
        long jT = z35Var.T(0L);
        x16 x16Var = (x16) p3Var.c();
        x16 x16VarJ = x16Var != null ? x16Var.j(jT) : null;
        if (x16VarJ != null) {
            this.j0.requestRectangleOnScreen(new Rect((int) x16VarJ.a, (int) x16VarJ.b, (int) x16VarJ.c, (int) x16VarJ.d), false);
        }
        return mm7.a;
    }

    @Override // defpackage.b44
    public final boolean b0(KeyEvent keyEvent) {
        v33 v33Var;
        int[] iArr = h43.a;
        long jC = e7a.c(keyEvent);
        if (v34.a(jC, v34.b)) {
            v33Var = new v33(2);
        } else if (v34.a(jC, v34.c)) {
            v33Var = new v33(1);
        } else if (v34.a(jC, v34.p)) {
            v33Var = new v33(keyEvent.isShiftPressed() ? 2 : 1);
        } else if (v34.a(jC, v34.g)) {
            v33Var = new v33(4);
        } else if (v34.a(jC, v34.f)) {
            v33Var = new v33(3);
        } else if (v34.a(jC, v34.d) || v34.a(jC, v34.C)) {
            v33Var = new v33(5);
        } else if (v34.a(jC, v34.e) || v34.a(jC, v34.D)) {
            v33Var = new v33(6);
        } else if (v34.a(jC, v34.h) || v34.a(jC, v34.r) || v34.a(jC, v34.E)) {
            v33Var = new v33(7);
        } else {
            v33Var = (v34.a(jC, v34.a) || v34.a(jC, v34.u)) ? new v33(8) : null;
        }
        if (v33Var != null) {
            int i = v33Var.a;
            if (e7a.d(keyEvent) == 2) {
                uc ucVar = this.j0;
                b53 b53VarF = ((n43) ucVar.getFocusOwner()).f();
                if (b53VarF != null && b53VarF.i0 && ucVar.t(i)) {
                    ucVar.getPlayNavigationSoundEffect$ui().k(v33Var, Boolean.valueOf(keyEvent.getRepeatCount() > 0));
                    return true;
                }
                Boolean boolE = ((n43) ucVar.getFocusOwner()).e(i, ucVar.getEmbeddedViewFocusRect(), new x(5, v33Var));
                if (boolE == null) {
                    return true;
                }
                if (boolE.booleanValue()) {
                    ucVar.getPlayNavigationSoundEffect$ui().k(v33Var, Boolean.valueOf(keyEvent.getRepeatCount() > 0));
                    return true;
                }
                if (i != 1 && i != 2) {
                    return false;
                }
                Integer numC = h43.c(i);
                int iIntValue = numC != null ? numC.intValue() : 2;
                FocusFinder focusFinder = FocusFinder.getInstance();
                View rootView = ucVar.getRootView();
                rootView.getClass();
                View viewFindNextFocus = focusFinder.findNextFocus((ViewGroup) rootView, ucVar.getView(), iIntValue);
                if (viewFindNextFocus == null || viewFindNextFocus.equals(ucVar)) {
                    return ((n43) ucVar.getFocusOwner()).h(i);
                }
            }
        }
        return false;
    }

    @Override // defpackage.m64
    public final un4 e(vn4 vn4Var, nn4 nn4Var, long j) {
        tl5 tl5VarE = nn4Var.e(j);
        return vn4Var.U(tl5VarE.U, tl5VarE.V, lr2.U, this.i0, new d0(tl5VarE, 1));
    }

    @Override // defpackage.b44
    public final boolean m(KeyEvent keyEvent) {
        return false;
    }

    @Override // defpackage.oi7
    public final Object t() {
        return "androidx.compose.ui.layout.WindowInsetsRulers";
    }

    @Override // defpackage.qk6
    public final void m0(zk6 zk6Var) {
    }
}
