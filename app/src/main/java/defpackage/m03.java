package defpackage;

import android.hardware.camera2.CameraManager;
import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class m03 extends CameraManager.TorchCallback {
    public final /* synthetic */ String a;
    public final /* synthetic */ n03 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ cv5 d;

    public m03(String str, n03 n03Var, int i, cv5 cv5Var) {
        this.a = str;
        this.b = n03Var;
        this.c = i;
        this.d = cv5Var;
    }

    @Override // android.hardware.camera2.CameraManager.TorchCallback
    public final void onTorchModeChanged(String str, boolean z) {
        str.getClass();
        if (str.equals(this.a)) {
            this.b.d = z ? -1 : 0;
            int i = Build.VERSION.SDK_INT;
            int i2 = this.c;
            n03 n03Var = this.b;
            if (i >= 33) {
                jn2.A(i2, n03Var, this.d, z ? i2 : 0, Boolean.valueOf(z));
            } else {
                jn2.A(i2, n03Var, this.d, 0, Boolean.valueOf(z));
            }
        }
    }

    @Override // android.hardware.camera2.CameraManager.TorchCallback
    public final void onTorchModeUnavailable(String str) {
        str.getClass();
        if (str.equals(this.a)) {
            this.d.c(Float.valueOf(0.0f));
        }
    }

    @Override // android.hardware.camera2.CameraManager.TorchCallback
    public final void onTorchStrengthLevelChanged(String str, int i) {
        str.getClass();
        if (str.equals(this.a)) {
            this.b.d = i;
            jn2.A(this.c, this.b, this.d, i, null);
        }
    }
}
