package defpackage;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ig implements z83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ nr5 V;

    public /* synthetic */ ig(nr5 nr5Var, int i) {
        this.U = i;
        this.V = nr5Var;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        nr5 nr5Var = this.V;
        switch (i) {
            case 0:
                c64 c64VarM = ((c64) obj).m();
                c64VarM.getClass();
                nr5Var.q(c64VarM);
                break;
            case 1:
                nr5Var.m13setPopupContentSizefhxjrPA((tx3) obj);
                nr5Var.r();
                break;
            default:
                x83 x83Var = (x83) obj;
                Handler handler = nr5Var.getHandler();
                if ((handler != null ? handler.getLooper() : null) != Looper.myLooper()) {
                    Handler handler2 = nr5Var.getHandler();
                    if (handler2 != null) {
                        handler2.post(new jc(6, x83Var));
                    }
                } else {
                    x83Var.c();
                }
                break;
        }
        return mm7Var;
    }
}
