package defpackage;

import android.view.KeyEvent;
import android.view.ViewTreeObserver;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class q20 implements z83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ Object X;

    public /* synthetic */ q20(int i, Object obj, Object obj2, Object obj3) {
        this.U = i;
        this.V = obj;
        this.W = obj2;
        this.X = obj3;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        int i = this.U;
        Object obj2 = this.X;
        Object obj3 = this.W;
        Object obj4 = this.V;
        switch (i) {
            case 0:
                KeyEvent keyEvent = ((x34) obj).a;
                oy4 oy4Var = (oy4) obj3;
                xg7 xg7Var = (xg7) obj4;
                if (!xg7Var.b()) {
                    oy4Var.setValue(Boolean.FALSE);
                } else if (e7a.d(keyEvent) == 2 && v34.a(k7a.a(keyEvent.getKeyCode()), v34.u)) {
                    ((oy4) obj2).setValue(Boolean.FALSE);
                    xg7Var.a();
                    return Boolean.TRUE;
                }
                return Boolean.FALSE;
            case 1:
                oi7 oi7Var = (oi7) obj;
                jh2 jh2Var = (jh2) oi7Var;
                if (!((ee) ((uc) x99.i((jh2) obj3)).m20getDragAndDropManager()).b.contains(jh2Var) || !ie9.d(jh2Var, me9.d((i86) obj2))) {
                    return ni7.U;
                }
                ((j26) obj4).U = oi7Var;
                return ni7.W;
            default:
                i16 i16Var = (i16) obj4;
                ViewTreeObserver viewTreeObserver = (ViewTreeObserver) obj3;
                pu7 pu7Var = (pu7) obj2;
                if (viewTreeObserver.isAlive()) {
                    viewTreeObserver.removeOnPreDrawListener(pu7Var);
                } else {
                    i16Var.b.getViewTreeObserver().removeOnPreDrawListener(pu7Var);
                }
                return mm7.a;
        }
    }
}
