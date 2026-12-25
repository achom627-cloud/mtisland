package defpackage;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraManager;
import android.os.Trace;
import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class oh0 {
    public final hg0 a;

    public oh0(hg0 hg0Var) {
        hg0Var.getClass();
        this.a = hg0Var;
    }

    public static ArrayList a(oh0 oh0Var) {
        ArrayList arrayListD;
        wf0 wf0Var = oh0Var.d().b;
        synchronized (wf0Var.f) {
            arrayListD = wf0Var.g;
        }
        if (arrayListD == null) {
            arrayListD = wf0Var.d();
        }
        if (arrayListD == null) {
            Log.w("CXCP", "Failed to load cameraIds from " + ((Object) gg0.a("CXCP-Camera2")));
        }
        return arrayListD;
    }

    public static vi0 b(oh0 oh0Var, String str) {
        oh0Var.getClass();
        str.getClass();
        return oh0Var.d().c.d(str);
    }

    public static Set c(oh0 oh0Var) {
        wf0 wf0Var = oh0Var.d().b;
        synchronized (wf0Var.f) {
        }
        CameraManager cameraManager = (CameraManager) wf0Var.a.get();
        try {
            cameraManager.getClass();
            Set<Set<String>> concurrentCameraIds = cameraManager.getConcurrentCameraIds();
            concurrentCameraIds.getClass();
            Log.d("CXCP", "Loaded ConcurrentCameraIdsSet " + concurrentCameraIds);
            Set<Set<String>> set = concurrentCameraIds;
            ArrayList arrayList = new ArrayList(ye1.r(set, 10));
            Iterator<T> it = set.iterator();
            while (it.hasNext()) {
                Set<String> set2 = (Set) it.next();
                ArrayList arrayList2 = new ArrayList(ye1.r(set2, 10));
                for (String str : set2) {
                    ii0.a(str);
                    arrayList2.add(new ii0(str));
                }
                arrayList.add(df1.r0(arrayList2));
            }
            return df1.r0(arrayList);
        } catch (CameraAccessException e) {
            Log.w("CXCP", "Failed to query CameraManager#getConcurrentStreamingCameraIds", e);
            return null;
        }
    }

    public final re0 d() {
        hg0 hg0Var = this.a;
        try {
            Trace.beginSection("getCameraBackend");
            hg0Var.d.getClass();
            re0 re0VarA = hg0Var.a("CXCP-Camera2");
            if (re0VarA != null) {
                Trace.endSection();
                return re0VarA;
            }
            throw new IllegalStateException(("Failed to load CameraBackend " + ((Object) gg0.a("CXCP-Camera2"))).toString());
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }
}
