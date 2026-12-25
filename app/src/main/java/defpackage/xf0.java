package defpackage;

import android.hardware.camera2.CameraDevice;
import android.util.Log;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class xf0 {
    public final he7 a;
    public final dg0 b;

    public xf0(he7 he7Var, dg0 dg0Var, t66 t66Var) {
        he7Var.getClass();
        dg0Var.getClass();
        t66Var.getClass();
        this.a = he7Var;
        this.b = dg0Var;
    }

    public final void a(nh0 nh0Var, CameraDevice cameraDevice, xb xbVar, qu quVar) {
        quVar.getClass();
        CameraDevice cameraDevice2 = nh0Var != null ? (CameraDevice) nh0Var.r(m26.a(CameraDevice.class)) : null;
        if (cameraDevice2 == null) {
            if (cameraDevice != null) {
                b(cameraDevice, xbVar);
                return;
            }
            return;
        }
        String id = cameraDevice2.getId();
        id.getClass();
        ii0.a(id);
        if (cameraDevice != null && !id.equals(cameraDevice.getId())) {
            StringBuilder sbN = uq1.n("Unwrapped camera device has camera ID ", id, ", but the wrapped camera device has camera ID ");
            sbN.append(cameraDevice.getId());
            sbN.append('!');
            throw new IllegalStateException(sbN.toString().toString());
        }
        nh0Var.getClass();
        quVar.e.remove(nh0Var);
        Log.d("CXCP", "handleQuirksBeforeClosing(" + cameraDevice2 + ')');
        nh0Var.v();
        Object objR = nh0Var.r(m26.a(CameraDevice.class));
        if (objR == null) {
            ev2.r("Required value was null.");
            return;
        }
        nh0Var.R();
        b((CameraDevice) objR, xbVar);
        nh0Var.G();
    }

    public final void b(CameraDevice cameraDevice, xb xbVar) {
        String id = cameraDevice.getId();
        id.getClass();
        Log.d("CXCP", "closeCameraDevice(" + id + ')');
        f26 f26Var = new f26();
        if (((mm7) this.a.b(7000L, new ij(cameraDevice, f26Var, null, 1))) == null) {
            Log.e("CXCP", "Failed to close CameraDevice(" + id + ") after 7000ms. The camera is likely in a bad state.");
        }
        String id2 = cameraDevice.getId();
        id2.getClass();
        ii0.a(id2);
        dg0 dg0Var = this.b;
        dg0Var.getClass();
        dg0Var.b.getClass();
        ui0 ui0Var = vi0.f;
        vi0 vi0VarD = dg0Var.a.d(id2);
        ui0Var.getClass();
        if (ui0.c(vi0VarD) && f26Var.U) {
            Log.d("CXCP", "Waiting for OnClosed from " + ((Object) ii0.b(id2)));
            if (xbVar.q.await(2000L, TimeUnit.MILLISECONDS)) {
                Log.d("CXCP", "Received OnClosed for " + ((Object) ii0.b(id2)));
            } else {
                Log.w("CXCP", "Failed to close " + ((Object) ii0.b(id2)) + " after 2000ms!");
            }
        }
    }
}
