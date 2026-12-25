package defpackage;

import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class te implements dr4, vn7 {
    public final CaptureResult U;
    public final String V;

    public te(CaptureResult captureResult, String str) {
        captureResult.getClass();
        str.getClass();
        this.U = captureResult;
        this.V = str;
    }

    @Override // defpackage.vn7
    public final Object r(pb1 pb1Var) {
        boolean zEquals = pb1Var.equals(m26.a(CaptureResult.class));
        CaptureResult captureResult = this.U;
        if (zEquals) {
            captureResult.getClass();
            return captureResult;
        }
        if (!pb1Var.equals(m26.a(TotalCaptureResult.class)) || captureResult == null) {
            return null;
        }
        return captureResult;
    }

    public final String toString() {
        return "FrameMetadata(camera: " + ((Object) ii0.b(this.V)) + ", frameNumber: " + this.U.getFrameNumber() + ')';
    }
}
