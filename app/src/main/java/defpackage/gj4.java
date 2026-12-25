package defpackage;

import android.hardware.camera2.CaptureResult;
import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class gj4 implements k46 {
    public final /* synthetic */ hj4 U;

    public gj4(hj4 hj4Var) {
        this.U = hj4Var;
    }

    @Override // defpackage.k46
    public final void h(z46 z46Var, long j, se seVar) {
        if (Build.VERSION.SDK_INT >= 35) {
            hj4 hj4Var = this.U;
            if (hj4Var.c == null || !hj4Var.e) {
                return;
            }
            te teVar = (te) seVar.W;
            CaptureResult.Key key = CaptureResult.CONTROL_LOW_LIGHT_BOOST_STATE;
            key.getClass();
            teVar.getClass();
            Integer num = (Integer) teVar.U.get(key);
            if (num != null) {
                hj4Var.c(hj4Var.f, num.intValue() != 1 ? 0 : 1);
            }
        }
    }
}
