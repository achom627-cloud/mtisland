package defpackage;

import android.hardware.camera2.CameraManager;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class jf0 extends CameraManager.AvailabilityCallback {
    public final /* synthetic */ int a = 0;
    public final /* synthetic */ cv5 b;
    public final /* synthetic */ Object c;

    public jf0(cv5 cv5Var, kf0 kf0Var) {
        this.b = cv5Var;
        this.c = kf0Var;
    }

    @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
    public void onCameraAccessPrioritiesChanged() {
        switch (this.a) {
            case 0:
                Log.d("CXCP", "Camera access priorities have changed");
                if (e58.x(this.b, nk0.a) instanceof b91) {
                    Log.w("CXCP", "Failed to emit CameraPrioritiesChanged");
                }
                break;
            default:
                super.onCameraAccessPrioritiesChanged();
                break;
        }
    }

    @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
    public final void onCameraAvailable(String str) {
        int i = this.a;
        cv5 cv5Var = this.b;
        Object obj = this.c;
        str.getClass();
        switch (i) {
            case 0:
                if (str.equals(((kf0) obj).V)) {
                    Log.d("CXCP", "Camera " + str + " has become available");
                    ii0.a(str);
                    if (e58.x(cv5Var, new mk0(str)) instanceof b91) {
                        Log.w("CXCP", "Failed to emit CameraAvailable(" + str + ')');
                    }
                    break;
                }
                break;
            default:
                wf0.a((wf0) obj, cv5Var, str, true);
                break;
        }
    }

    @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
    public final void onCameraUnavailable(String str) {
        int i = this.a;
        cv5 cv5Var = this.b;
        Object obj = this.c;
        str.getClass();
        switch (i) {
            case 0:
                if (str.equals(((kf0) obj).V)) {
                    Log.d("CXCP", "Camera " + str + " has become unavailable");
                    ii0.a(str);
                    if (e58.x(cv5Var, new ok0(str)) instanceof b91) {
                        Log.w("CXCP", "Failed to emit CameraUnavailable(" + str + ')');
                    }
                    break;
                }
                break;
            default:
                wf0.a((wf0) obj, cv5Var, str, false);
                break;
        }
    }

    public jf0(wf0 wf0Var, cv5 cv5Var) {
        this.c = wf0Var;
        this.b = cv5Var;
    }
}
