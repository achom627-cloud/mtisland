package defpackage;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class bg0 extends i36 {
    public static final fw Z;
    public static final fw a0;
    public static final fw b0;
    public static final fw c0;
    public static final fw d0;
    public static final fw e0;
    public static final fw f0;

    static {
        Class cls = Integer.TYPE;
        cls.getClass();
        Z = new fw("camera2.captureRequest.templateType", cls, null);
        a0 = new fw("camera2.cameraDevice.stateCallback", CameraDevice.StateCallback.class, null);
        b0 = new fw("camera2.cameraCaptureSession.stateCallback", CameraCaptureSession.StateCallback.class, null);
        c0 = new fw("camera2.cameraCaptureSession.captureCallback", CameraCaptureSession.CaptureCallback.class, null);
        Class cls2 = Long.TYPE;
        cls2.getClass();
        d0 = new fw("camera2.cameraCaptureSession.streamUseCase", cls2, null);
        e0 = new fw("camera2.cameraCaptureSession.streamUseHint", cls2, null);
        f0 = new fw("camera2.cameraCaptureSession.physicalCameraId", String.class, null);
    }
}
