package defpackage;

import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ui0 {
    public static final /* synthetic */ ui0 a = new ui0();
    public static final int[] b;

    static {
        HashMap map = cr4.c;
        tg8.a(m26.a(tk0.class), "androidx.camera.camera2.pipe.scalar.streamConfigurationMap");
        tg8.a(m26.a(wi0.class), "androidx.camera.camera2.pipe.scalar.multiResolutionStreamConfigurationMap");
        tg8.a(m26.a(zg0.class), "androidx.camera.camera2.pipe.request.availableColorSpaceProfilesMap");
        b = new int[0];
    }

    public static boolean a(vi0 vi0Var) {
        vi0Var.getClass();
        CameraCharacteristics.Key key = CameraCharacteristics.LENS_INFO_MINIMUM_FOCUS_DISTANCE;
        key.getClass();
        if0 if0Var = (if0) vi0Var;
        Float f = (Float) if0Var.c(key);
        if (f == null) {
            CameraCharacteristics.Key key2 = CameraCharacteristics.CONTROL_AF_AVAILABLE_MODES;
            key2.getClass();
            int[] iArr = (int[]) if0Var.c(key2);
            if (iArr == null) {
                return false;
            }
            if (!bt.e(iArr, 1) && !bt.e(iArr, 2) && !bt.e(iArr, 4) && !bt.e(iArr, 3)) {
                return false;
            }
        } else if (f.floatValue() <= 0.0f) {
            return false;
        }
        return true;
    }

    public static boolean b(vi0 vi0Var) {
        vi0Var.getClass();
        if (Build.VERSION.SDK_INT < 33) {
            return false;
        }
        vi0.f.getClass();
        CameraCharacteristics.Key key = CameraCharacteristics.CONTROL_AVAILABLE_VIDEO_STABILIZATION_MODES;
        key.getClass();
        int[] iArr = (int[]) ((if0) vi0Var).c(key);
        if (iArr == null) {
            iArr = b;
        }
        return bt.e(iArr, 2);
    }

    public static boolean c(vi0 vi0Var) {
        vi0Var.getClass();
        CameraCharacteristics.Key key = CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL;
        key.getClass();
        Integer num = (Integer) ((if0) vi0Var).c(key);
        return num != null && num.intValue() == 2;
    }
}
