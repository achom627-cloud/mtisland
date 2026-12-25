package defpackage;

import android.hardware.camera2.CaptureRequest;
import androidx.camera.camera2.compat.quirk.CaptureIntentPreviewQuirk;
import androidx.camera.camera2.compat.quirk.ImageCaptureFailedForVideoSnapshotQuirk;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class h33 implements y87 {
    public final boolean U;
    public final boolean V;

    public h33(cz5 cz5Var) {
        cz5Var.getClass();
        ArrayList arrayListC = cz5Var.c(CaptureIntentPreviewQuirk.class);
        int size = arrayListC.size();
        boolean z = false;
        int i = 0;
        while (i < size) {
            Object obj = arrayListC.get(i);
            i++;
            if (((CaptureIntentPreviewQuirk) obj).a()) {
                z = true;
                break;
            }
        }
        this.U = z;
        this.V = cz5Var.a(ImageCaptureFailedForVideoSnapshotQuirk.class);
    }

    @Override // defpackage.y87
    public Map b(c56 c56Var) {
        if (c56Var != null && c56Var.a == 3 && this.U) {
            Map mapSingletonMap = Collections.singletonMap(CaptureRequest.CONTROL_CAPTURE_INTENT, 1);
            mapSingletonMap.getClass();
            return mapSingletonMap;
        }
        if (c56Var == null || c56Var.a != 4 || !this.V) {
            return lr2.U;
        }
        Map mapSingletonMap2 = Collections.singletonMap(CaptureRequest.CONTROL_CAPTURE_INTENT, 2);
        mapSingletonMap2.getClass();
        return mapSingletonMap2;
    }

    public h33(boolean z, boolean z2) {
        this.U = z;
        this.V = z2;
    }
}
