package defpackage;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class lg0 implements Runnable {
    public final /* synthetic */ int U;
    public final /* synthetic */ bl0 V;
    public final /* synthetic */ CameraCaptureSession W;
    public final /* synthetic */ CaptureRequest X;
    public final /* synthetic */ CaptureResult Y;

    public /* synthetic */ lg0(bl0 bl0Var, CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, CaptureResult captureResult, int i) {
        this.U = i;
        this.V = bl0Var;
        this.W = cameraCaptureSession;
        this.X = captureRequest;
        this.Y = captureResult;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.U;
        CaptureResult captureResult = this.Y;
        CaptureRequest captureRequest = this.X;
        CameraCaptureSession cameraCaptureSession = this.W;
        bl0 bl0Var = this.V;
        switch (i) {
            case 0:
                bl0Var.a.onCaptureProgressed(cameraCaptureSession, captureRequest, captureResult);
                break;
            default:
                bl0Var.a.onCaptureProgressed(cameraCaptureSession, captureRequest, captureResult);
                break;
        }
    }
}
