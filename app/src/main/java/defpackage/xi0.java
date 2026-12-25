package defpackage;

import android.hardware.camera2.CameraDevice;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class xi0 {
    public final CameraDevice.StateCallback a;
    public final fw3 b;
    public final uk2 c;

    public xi0(CameraDevice.StateCallback stateCallback, fw3 fw3Var, uk2 uk2Var) {
        this.a = stateCallback;
        this.b = fw3Var;
        this.c = uk2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xi0)) {
            return false;
        }
        xi0 xi0Var = (xi0) obj;
        return oz3.d(this.a, xi0Var.a) && oz3.d(this.b, xi0Var.b) && oz3.d(this.c, xi0Var.c);
    }

    public final int hashCode() {
        CameraDevice.StateCallback stateCallback = this.a;
        int iHashCode = (stateCallback == null ? 0 : stateCallback.hashCode()) * 31;
        fw3 fw3Var = this.b;
        int iHashCode2 = (iHashCode + (fw3Var == null ? 0 : fw3Var.hashCode())) * 31;
        uk2 uk2Var = this.c;
        return iHashCode2 + (uk2Var != null ? Long.hashCode(uk2Var.a) : 0);
    }

    public final String toString() {
        return "CameraInteropConfig(cameraDeviceStateCallback=" + this.a + ", cameraCaptureSessionListener=" + this.b + ", cameraOpenRetryMaxTimeoutNs=" + this.c + ')';
    }
}
