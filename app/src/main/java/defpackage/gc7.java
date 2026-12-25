package defpackage;

import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.view.inputmethod.BaseInputConnection;
import androidx.camera.camera2.compat.quirk.UltraWideFlashCaptureUnderexposureQuirk;
import com.pryshedko.mtisland.widget.WidgetPickerActivity;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class gc7 implements x83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ Object V;

    public /* synthetic */ gc7(int i, Object obj) {
        this.U = i;
        this.V = obj;
    }

    @Override // defpackage.x83
    public final Object c() {
        Object value;
        int i = this.U;
        boolean z = true;
        rp1 rp1Var = null;
        mm7 mm7Var = mm7.a;
        Object obj = this.V;
        switch (i) {
            case 0:
                return new BaseInputConnection(((ic7) obj).a, false);
            case 1:
                gd7 gd7Var = (gd7) obj;
                gd7Var.s0 = null;
                o1a.c(gd7Var);
                k8a.b(gd7Var);
                df9.h(gd7Var);
                return Boolean.TRUE;
            case 2:
                return (Executor) ((yd7) obj).c();
            case 3:
                ne7 ne7Var = (ne7) obj;
                tz6 tz6Var = ne7Var.h;
                do {
                    value = tz6Var.getValue();
                } while (!tz6Var.j(value, me7.a((me7) value, ne7Var.g, false, false, 14)));
                ne7Var.e();
                return mm7Var;
            case 4:
                ((vf7) obj).c.c();
                return mm7Var;
            case 5:
                ag7 ag7Var = (ag7) obj;
                ag7Var.H0.n(Boolean.valueOf(!ag7Var.G0));
                return mm7Var;
            case 6:
                return Boolean.valueOf(((tj0) ((zm4) obj).U).a().a(UltraWideFlashCaptureUnderexposureQuirk.class));
            case 7:
                ((cs7) obj).c0.setValue(mm7Var);
                return mm7Var;
            case 8:
                int i2 = WidgetPickerActivity.A0;
                rx7 rx7VarX = ((WidgetPickerActivity) obj).x();
                xq7.I(rx7VarX, new o5(rx7VarX, z, rp1Var, 17));
                return mm7Var;
            case 9:
                return ((tx7) obj).a.getPackageManager();
            case 10:
                ((vx7) obj).a.c();
                return mm7Var;
            case 11:
                ((wx7) obj).a.c();
                return mm7Var;
            default:
                vi0 vi0Var = ((g18) obj).a;
                CameraCharacteristics.Key key = CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP;
                key.getClass();
                Object objC = ((if0) vi0Var).c(key);
                if (objC != null) {
                    return (StreamConfigurationMap) objC;
                }
                ev2.r("Required value was null.");
                return null;
        }
    }
}
