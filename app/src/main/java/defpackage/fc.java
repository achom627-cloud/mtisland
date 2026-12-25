package defpackage;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class fc implements z83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ uc V;

    public /* synthetic */ fc(uc ucVar, int i) {
        this.U = i;
        this.V = ucVar;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        uc ucVar = this.V;
        switch (i) {
            case 0:
                return new eg(ucVar, ucVar.getTextInputService(), (gr1) obj);
            case 1:
                x83 x83Var = (x83) obj;
                Handler handler = ucVar.getHandler();
                if ((handler != null ? handler.getLooper() : null) == Looper.myLooper()) {
                    x83Var.c();
                } else {
                    Handler handler2 = ucVar.getHandler();
                    if (handler2 != null) {
                        handler2.post(new jc(0, x83Var));
                    }
                }
                return mm7Var;
            case 2:
                ((n43) ucVar.getFocusOwner()).g(((v33) obj).a, false);
                return mm7Var;
            case 3:
                return ucVar.getSavedStateRegistry();
            case 4:
                return Boolean.valueOf(ucVar.getScrollCaptureInProgress());
            case 5:
                return ucVar.getInputModeManager();
            case 6:
                return ucVar.getTextInputService();
            case 7:
                return ucVar.getSoftwareKeyboardController();
            case 8:
                return ucVar.getTextToolbar();
            default:
                return ucVar.getPointerIconService();
        }
    }
}
