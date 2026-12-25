package defpackage;

import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.hardware.camera2.params.SessionConfiguration;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class t8 {
    public final /* synthetic */ int a = 1;
    public final Object b;

    public t8(CameraManager cameraManager, String str) {
        this.b = cameraManager.getCameraDeviceSetup(str);
    }

    public final ko6 a(SessionConfiguration sessionConfiguration) {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj2 = arrayList.get(i2);
                    i2++;
                    ko6 ko6VarA = ((t8) obj2).a(sessionConfiguration);
                    if (ko6VarA.U != 0) {
                        return ko6VarA;
                    }
                }
                return new ko6(0);
            default:
                int i3 = ((CameraDevice.CameraDeviceSetup) obj).isSessionConfigurationSupported(sessionConfiguration) ? 1 : 2;
                String property = System.getProperty("ro.build.date.utc");
                if (property != null) {
                    try {
                        Long.parseLong(property);
                        break;
                    } catch (NumberFormatException unused) {
                    }
                }
                return new ko6(i3);
        }
    }

    public t8(ArrayList arrayList) {
        this.b = arrayList;
    }
}
