package defpackage;

import android.hardware.camera2.CameraManager;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class se0 extends CameraManager.AvailabilityCallback {
    public final /* synthetic */ cv5 a;

    public se0(cv5 cv5Var) {
        this.a = cv5Var;
    }

    @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
    public final void onCameraAvailable(String str) {
        str.getClass();
        ii0.a(str);
        e58.x(this.a, new ii0(str));
    }
}
