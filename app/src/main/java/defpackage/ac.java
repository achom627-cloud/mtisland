package defpackage;

import android.hardware.camera2.CaptureFailure;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ac implements y46 {
    public final CaptureFailure U;
    public final int V;
    public final boolean W;

    public ac(z46 z46Var, CaptureFailure captureFailure) {
        z46Var.getClass();
        this.U = captureFailure;
        captureFailure.getFrameNumber();
        this.V = captureFailure.getReason();
        this.W = captureFailure.wasImageCaptured();
    }

    @Override // defpackage.y46
    public final boolean Q() {
        return this.W;
    }

    @Override // defpackage.y46
    public final int T() {
        return this.V;
    }

    @Override // defpackage.vn7
    public final Object r(pb1 pb1Var) {
        if (pb1Var.equals(m26.a(CaptureFailure.class))) {
            return this.U;
        }
        return null;
    }
}
