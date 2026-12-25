package defpackage;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ig0 implements Runnable {
    public final /* synthetic */ int U;
    public final /* synthetic */ bl0 V;
    public final /* synthetic */ CameraCaptureSession W;
    public final /* synthetic */ CaptureRequest X;
    public final /* synthetic */ long Y;
    public final /* synthetic */ long Z;

    public /* synthetic */ ig0(bl0 bl0Var, CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, long j, long j2, int i) {
        this.U = i;
        this.V = bl0Var;
        this.W = cameraCaptureSession;
        this.X = captureRequest;
        this.Y = j;
        this.Z = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.U;
        bl0 bl0Var = this.V;
        switch (i) {
            case 0:
                bl0Var.a.onCaptureStarted(this.W, this.X, this.Y, this.Z);
                break;
            default:
                bl0Var.a.onReadoutStarted(this.W, this.X, this.Y, this.Z);
                break;
        }
    }
}
