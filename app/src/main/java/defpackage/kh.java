package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.view.ActionMode;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class kh implements z83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ ph V;

    public /* synthetic */ kh(ph phVar, int i) {
        this.U = i;
        this.V = phVar;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        ph phVar = this.V;
        switch (i) {
            case 0:
                x83 x83Var = (x83) obj;
                View view = phVar.a;
                Handler handler = view.getHandler();
                if ((handler != null ? handler.getLooper() : null) == Looper.myLooper()) {
                    x83Var.c();
                } else {
                    Handler handler2 = view.getHandler();
                    if (handler2 != null) {
                        handler2.post(new jc(2, x83Var));
                    }
                }
                return mm7Var;
            case 1:
                ActionMode actionMode = phVar.h;
                if (actionMode != null) {
                    actionMode.invalidate();
                }
                return mm7Var;
            case 2:
                ActionMode actionMode2 = phVar.h;
                if (actionMode2 != null) {
                    actionMode2.invalidateContentRect();
                }
                return mm7Var;
            default:
                phVar.e.e();
                return new j4(3, phVar);
        }
    }
}
