package defpackage;

import android.view.View;
import android.view.accessibility.AccessibilityEvent;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class vc implements z83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ bd V;

    public /* synthetic */ vc(bd bdVar, int i) {
        this.U = i;
        this.V = bdVar;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        int i = this.U;
        bd bdVar = this.V;
        switch (i) {
            case 0:
                View view = bdVar.X;
                return Boolean.valueOf(view.getParent().requestSendAccessibilityEvent(view, (AccessibilityEvent) obj));
            default:
                we6 we6Var = (we6) obj;
                if (we6Var.V.contains(we6Var)) {
                    qf5 snapshotObserver = bdVar.X.getSnapshotObserver();
                    snapshotObserver.a.d(we6Var, bdVar.G0, new p3(5, we6Var, bdVar));
                }
                return mm7.a;
        }
    }
}
