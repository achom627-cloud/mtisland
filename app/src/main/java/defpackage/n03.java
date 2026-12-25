package defpackage;

import android.content.Context;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraManager;
import android.os.Build;
import android.util.Log;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class n03 {
    public final CameraManager a;
    public float b;
    public final ConcurrentHashMap c;
    public volatile int d;
    public volatile String e;

    public n03(Context context) {
        Object systemService = context.getSystemService("camera");
        systemService.getClass();
        this.a = (CameraManager) systemService;
        this.c = new ConcurrentHashMap();
        this.d = -1;
    }

    public final void a(float f) {
        String strB = b();
        if (strB == null) {
            return;
        }
        try {
            if (f <= 0.0f) {
                if (this.d != 0) {
                    this.a.setTorchMode(strB, false);
                }
                this.d = 0;
                return;
            }
            if (Build.VERSION.SDK_INT < 33) {
                this.a.setTorchMode(strB, true);
                return;
            }
            ConcurrentHashMap concurrentHashMap = this.c;
            Object objValueOf = concurrentHashMap.get(strB);
            if (objValueOf == null) {
                Integer num = (Integer) this.a.getCameraCharacteristics(strB).get(CameraCharacteristics.FLASH_INFO_STRENGTH_MAXIMUM_LEVEL);
                objValueOf = Integer.valueOf(num != null ? num.intValue() : 1);
                Object objPutIfAbsent = concurrentHashMap.putIfAbsent(strB, objValueOf);
                if (objPutIfAbsent != null) {
                    objValueOf = objPutIfAbsent;
                }
            }
            Integer num2 = (Integer) objValueOf;
            if (num2.intValue() <= 1) {
                this.a.setTorchMode(strB, true);
                return;
            }
            int iC = xu9.c(ln4.i(num2.intValue() * xu9.b(f, 0.0f, 1.0f)), 1, num2.intValue());
            if (iC != this.d) {
                this.a.turnOnTorchWithStrengthLevel(strB, iC);
            }
            this.d = iC;
        } catch (Exception e) {
            Log.e("Flashlight", "Torch error", e);
            try {
                this.a.setTorchMode(strB, f > 0.0f);
            } catch (Exception unused) {
            }
        }
    }

    public final String b() {
        String str;
        String str2 = this.e;
        if (str2 != null) {
            return str2;
        }
        CameraManager cameraManager = this.a;
        i07 i07Var = xq7.a;
        cameraManager.getClass();
        try {
            String[] cameraIdList = cameraManager.getCameraIdList();
            cameraIdList.getClass();
            int length = cameraIdList.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    str = null;
                    break;
                }
                str = cameraIdList[i];
                CameraCharacteristics cameraCharacteristics = cameraManager.getCameraCharacteristics(str);
                cameraCharacteristics.getClass();
                Object obj = cameraCharacteristics.get(CameraCharacteristics.FLASH_INFO_AVAILABLE);
                obj.getClass();
                if (((Boolean) obj).booleanValue()) {
                    break;
                }
                i++;
            }
        } catch (Exception unused) {
        }
        if (str == null) {
            return null;
        }
        this.e = str;
        return str;
    }
}
