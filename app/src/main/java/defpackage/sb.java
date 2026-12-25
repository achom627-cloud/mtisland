package defpackage;

import android.hardware.camera2.CameraConstrainedHighSpeedCaptureSession;
import android.os.Handler;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class sb extends rb {
    public final CameraConstrainedHighSpeedCaptureSession Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sb(tb tbVar, CameraConstrainedHighSpeedCaptureSession cameraConstrainedHighSpeedCaptureSession, zf0 zf0Var, Handler handler) {
        super(tbVar, cameraConstrainedHighSpeedCaptureSession, zf0Var, handler);
        tbVar.getClass();
        zf0Var.getClass();
        handler.getClass();
        this.Y = cameraConstrainedHighSpeedCaptureSession;
    }

    @Override // defpackage.rb, defpackage.vn7
    public final Object r(pb1 pb1Var) {
        return pb1Var.equals(m26.a(CameraConstrainedHighSpeedCaptureSession.class)) ? this.Y : super.r(pb1Var);
    }
}
