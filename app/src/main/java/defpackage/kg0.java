package defpackage;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureFailure;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import android.view.Surface;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class kg0 implements Runnable {
    public final /* synthetic */ int U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ Object X;
    public final /* synthetic */ Object Y;

    public /* synthetic */ kg0(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.U = i;
        this.V = obj;
        this.W = obj2;
        this.X = obj3;
        this.Y = obj4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.U;
        Object obj = this.Y;
        Object obj2 = this.X;
        Object obj3 = this.W;
        Object obj4 = this.V;
        switch (i) {
            case 0:
                ((bl0) obj4).a.onCaptureCompleted((CameraCaptureSession) obj3, (CaptureRequest) obj2, (TotalCaptureResult) obj);
                break;
            case 1:
                ((bl0) obj4).a.onCaptureFailed((CameraCaptureSession) obj3, (CaptureRequest) obj2, (CaptureFailure) obj);
                break;
            default:
                nd7 nd7Var = (nd7) obj4;
                Surface surface = (Surface) obj3;
                le0 le0Var = (le0) obj2;
                t57 t57Var = (t57) obj;
                cba.b("TextureViewImpl", "Safe to release surface.");
                ca2 ca2Var = nd7Var.l;
                if (ca2Var != null) {
                    ca2Var.a();
                    nd7Var.l = null;
                }
                surface.release();
                if (nd7Var.g == le0Var) {
                    nd7Var.g = null;
                }
                if (nd7Var.h == t57Var) {
                    nd7Var.h = null;
                }
                break;
        }
    }
}
