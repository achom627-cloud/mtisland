package defpackage;

import android.hardware.camera2.CaptureResult;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class wt2 implements k46 {
    public final /* synthetic */ ei1 U;

    public wt2(ei1 ei1Var) {
        this.U = ei1Var;
    }

    @Override // defpackage.k46
    public final void Q(z46 z46Var, long j, se seVar) {
        te teVar = (te) seVar.W;
        CaptureResult.Key key = CaptureResult.CONTROL_AE_STATE;
        key.getClass();
        teVar.getClass();
        Integer num = (Integer) teVar.U.get(key);
        CaptureResult.Key key2 = CaptureResult.CONTROL_AE_EXPOSURE_COMPENSATION;
        key2.getClass();
        teVar.getClass();
        Integer num2 = (Integer) teVar.U.get(key2);
        ei1 ei1Var = this.U;
        if (num == null || num2 == null) {
            if (num2 == null || num2.intValue() != 0) {
                return;
            }
            ei1Var.e0(0);
            return;
        }
        int iIntValue = num.intValue();
        if ((iIntValue == 2 || iIntValue == 3 || iIntValue == 4) && num2.intValue() == 0) {
            ei1Var.e0(0);
        }
    }
}
