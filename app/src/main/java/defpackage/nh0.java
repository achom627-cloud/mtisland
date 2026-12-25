package defpackage;

import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import android.hardware.camera2.params.InputConfiguration;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public interface nh0 extends vn7 {
    boolean E(InputConfiguration inputConfiguration, ArrayList arrayList, m11 m11Var);

    boolean F(List list, m11 m11Var);

    void G();

    void I(int i);

    void R();

    boolean V(ux2 ux2Var);

    boolean Z(mm6 mm6Var);

    CaptureRequest.Builder b0(int i);

    boolean g0(ArrayList arrayList, m11 m11Var);

    boolean h(dw3 dw3Var, ArrayList arrayList, m11 m11Var);

    boolean m(ArrayList arrayList, m11 m11Var);

    String v();

    CaptureRequest.Builder z(TotalCaptureResult totalCaptureResult);
}
