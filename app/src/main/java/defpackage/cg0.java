package defpackage;

import android.content.Context;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraExtensionCharacteristics;
import android.hardware.camera2.CameraManager;
import android.os.Build;
import android.os.SystemClock;
import android.os.Trace;
import android.util.ArrayMap;
import android.util.Log;
import java.util.Arrays;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class cg0 {
    public final Context a;
    public final he7 b;
    public final nk5 c;
    public final fw3 d;
    public final o77 e;
    public final ArrayMap f;
    public final ArrayMap g;
    public final ArrayMap h;

    public cg0(Context context, he7 he7Var, nk5 nk5Var, fw3 fw3Var, o77 o77Var) {
        he7Var.getClass();
        nk5Var.getClass();
        fw3Var.getClass();
        o77Var.getClass();
        this.a = context;
        this.b = he7Var;
        this.c = nk5Var;
        this.d = fw3Var;
        this.e = o77Var;
        this.f = new ArrayMap();
        this.g = new ArrayMap();
        this.h = new ArrayMap();
    }

    public static final ff0 a(cg0 cg0Var, String str, boolean z, int i) {
        String str2;
        cg0Var.e.getClass();
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        try {
            Trace.beginSection(((Object) ii0.b(str)) + "#readCameraExtensionMetadata");
            try {
                Log.d("CXCP", "Loading extension metadata for " + ((Object) ii0.b(str)));
                ff0 ff0Var = new ff0(str, i, cg0Var.e(str));
                long jElapsedRealtimeNanos2 = SystemClock.elapsedRealtimeNanos() - jElapsedRealtimeNanos;
                if (!z) {
                    str2 = "";
                } else {
                    if (!z) {
                        throw new ii1();
                    }
                    str2 = " (redacted)";
                }
                Log.i("CXCP", "Loaded extension metadata for " + ((Object) ii0.b(str)) + " in " + String.format(null, "%.3f ms", Arrays.copyOf(new Object[]{Double.valueOf(jElapsedRealtimeNanos2 / 1000000.0d)}, 1)) + str2);
                Trace.endSection();
                return ff0Var;
            } catch (Throwable th) {
                throw new IllegalStateException("Failed to load extension metadata for " + ((Object) ii0.b(str)) + '!', th);
            }
        } catch (Throwable th2) {
            Trace.endSection();
            throw th2;
        }
    }

    public static final if0 b(cg0 cg0Var, String str, boolean z) {
        Iterable iterableF;
        String str2;
        fw3 fw3Var = cg0Var.d;
        cg0Var.e.getClass();
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        try {
            Trace.beginSection(((Object) ii0.b(str)) + "#readCameraMetadata");
            try {
                Log.d("CXCP", "Loading metadata for " + ((Object) ii0.b(str)));
                Object systemService = cg0Var.a.getSystemService("camera");
                systemService.getClass();
                CameraCharacteristics cameraCharacteristics = ((CameraManager) systemService).getCameraCharacteristics(str);
                cameraCharacteristics.getClass();
                if (Build.VERSION.SDK_INT < 32 || cameraCharacteristics.get(CameraCharacteristics.INFO_DEVICE_STATE_SENSOR_ORIENTATION_MAP) == null) {
                    iterableF = (Set) ((Map) fw3Var.W).get(new ii0(str));
                } else {
                    Set set = (Set) ((Map) fw3Var.W).get(new ii0(str));
                    if (set == null) {
                        set = qr2.U;
                    }
                    iterableF = wm6.f(set, CameraCharacteristics.SENSOR_ORIENTATION);
                }
                if0 if0Var = new if0(str, cameraCharacteristics, cg0Var, iterableF == null ? (Set) fw3Var.V : wm6.e((Set) fw3Var.V, iterableF));
                long jElapsedRealtimeNanos2 = SystemClock.elapsedRealtimeNanos() - jElapsedRealtimeNanos;
                if (!z) {
                    str2 = "";
                } else {
                    if (!z) {
                        throw new ii1();
                    }
                    str2 = " (redacted)";
                }
                Log.i("CXCP", "Loaded metadata for " + ((Object) ii0.b(str)) + " in " + String.format(null, "%.3f ms", Arrays.copyOf(new Object[]{Double.valueOf(jElapsedRealtimeNanos2 / 1000000.0d)}, 1)) + str2);
                Trace.endSection();
                return if0Var;
            } catch (Throwable th) {
                throw new IllegalStateException("Failed to load metadata for " + ((Object) ii0.b(str)) + '!', th);
            }
        } catch (Throwable th2) {
            Trace.endSection();
            throw th2;
        }
    }

    public static final boolean c(cg0 cg0Var) {
        boolean z;
        nk5 nk5Var = cg0Var.c;
        nk5Var.getClass();
        if (oz3.d(Build.FINGERPRINT, "robolectric")) {
            z = true;
        } else {
            if (!nk5Var.b) {
                Trace.beginSection("CXCP#checkCameraPermission");
                if (nk5Var.a.checkSelfPermission("android.permission.CAMERA") == 0) {
                    nk5Var.b = true;
                }
                Trace.endSection();
            }
            z = nk5Var.b;
        }
        return !z;
    }

    public final vi0 d(String str) {
        vi0 vi0VarB;
        str.getClass();
        try {
            Trace.beginSection(((Object) ii0.b(str)) + "#awaitMetadata");
            synchronized (this.f) {
                vi0VarB = (vi0) this.f.get(str);
                if (vi0VarB == null) {
                    if (c(this)) {
                        vi0VarB = b(this, str, true);
                    } else {
                        vi0VarB = b(this, str, false);
                        this.f.put(str, vi0VarB);
                    }
                }
            }
            Trace.endSection();
            return vi0VarB;
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    public final CameraExtensionCharacteristics e(String str) throws CameraAccessException {
        synchronized (this.h) {
            CameraExtensionCharacteristics cameraExtensionCharacteristics = (CameraExtensionCharacteristics) this.h.get(str);
            if (cameraExtensionCharacteristics != null) {
                return cameraExtensionCharacteristics;
            }
            Log.d("CXCP", "Retrieving CameraExtensionCharacteristics for " + ((Object) ii0.b(str)));
            Object systemService = this.a.getSystemService("camera");
            systemService.getClass();
            str.getClass();
            CameraExtensionCharacteristics cameraExtensionCharacteristics2 = ((CameraManager) systemService).getCameraExtensionCharacteristics(str);
            cameraExtensionCharacteristics2.getClass();
            return cameraExtensionCharacteristics2;
        }
    }
}
