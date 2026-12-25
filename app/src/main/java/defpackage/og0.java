package defpackage;

import android.hardware.camera2.CameraCaptureSession;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class og0 implements Runnable {
    public final /* synthetic */ int U;
    public final /* synthetic */ long V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ Object X;

    public /* synthetic */ og0(int i, long j, Object obj, Object obj2) {
        this.U = i;
        this.W = obj;
        this.X = obj2;
        this.V = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.U;
        long j = this.V;
        Object obj = this.X;
        Object obj2 = this.W;
        switch (i) {
            case 0:
                ((bl0) obj2).a.onCaptureSequenceCompleted((CameraCaptureSession) obj, -1, j);
                break;
            default:
                ((k46) obj2).y((z46) obj, j);
                break;
        }
    }
}
