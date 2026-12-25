package defpackage;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraExtensionSession;
import android.hardware.camera2.CaptureRequest;
import android.os.Build;
import android.util.Log;
import android.view.Surface;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class vb implements yg0, vn7, AutoCloseable {
    public final nh0 U;
    public final CameraExtensionSession V;
    public final zf0 W;
    public final Executor X;
    public final nu Y;
    public final HashMap Z;

    public vb(tb tbVar, CameraExtensionSession cameraExtensionSession, zf0 zf0Var, xj3 xj3Var) {
        tbVar.getClass();
        zf0Var.getClass();
        xj3Var.getClass();
        this.U = tbVar;
        this.V = cameraExtensionSession;
        this.W = zf0Var;
        this.X = xj3Var;
        lu luVar = si0.a;
        luVar.getClass();
        lu.b.incrementAndGet(luVar);
        nu nuVar = new nu();
        nuVar.a = 0L;
        this.Y = nuVar;
        this.Z = new HashMap();
    }

    @Override // defpackage.yg0
    public final Integer A(ArrayList arrayList, nf0 nf0Var) {
        arrayList.getClass();
        if (arrayList.size() == 1) {
            return o((CaptureRequest) df1.d0(arrayList), nf0Var);
        }
        ev2.r("CameraExtensionSession does not support setRepeatingBurst for more than oneCaptureRequest");
        return null;
    }

    @Override // defpackage.yg0
    public final boolean B(List list) {
        Log.w("CXCP", "CameraExtensionSession does not support finalizeOutputConfigurations()");
        return false;
    }

    @Override // defpackage.yg0
    public final boolean C() throws Exception {
        mm7 mm7Var;
        String strV = this.U.v();
        try {
            this.V.stopRepeating();
            mm7Var = mm7.a;
        } catch (Exception e) {
            boolean z = e instanceof CameraAccessException;
            zf0 zf0Var = this.W;
            if (z) {
                Log.w("CXCP", "Failed to execute call: Camera encountered an error: " + e.getMessage());
                CameraAccessException cameraAccessException = (CameraAccessException) e;
                int reason = cameraAccessException.getReason();
                int i = 3;
                if (reason != 1) {
                    if (reason == 2) {
                        i = 6;
                    } else if (reason == 3) {
                        i = 0;
                    } else if (reason == 4) {
                        i = 1;
                    } else if (reason != 5) {
                        Log.w("CXCP", "Unexpected CameraAccessException: " + cameraAccessException);
                        i = 11;
                    } else {
                        i = 2;
                    }
                }
                zf0Var.a(i, strV, true);
            } else if ((e instanceof IllegalArgumentException) || (e instanceof SecurityException) || (e instanceof UnsupportedOperationException) || (e instanceof NullPointerException)) {
                Log.w("CXCP", "Failed to execute call: Unexpected exception: " + e.getMessage());
                zf0Var.a(9, strV, false);
            } else {
                if (!(e instanceof IllegalStateException)) {
                    throw e;
                }
                Log.d("CXCP", "Failed to execute call: Camera may be closed");
            }
            mm7Var = null;
        }
        return mm7Var != null;
    }

    @Override // java.lang.AutoCloseable
    public final void close() throws CameraAccessException {
        this.V.close();
    }

    @Override // defpackage.yg0
    public final boolean e0() {
        return false;
    }

    @Override // defpackage.yg0
    public final Surface getInputSurface() {
        return null;
    }

    @Override // defpackage.yg0
    public final Integer j0(CaptureRequest captureRequest, nf0 nf0Var) throws Exception {
        captureRequest.getClass();
        String strV = this.U.v();
        try {
            int i = Build.VERSION.SDK_INT;
            Executor executor = this.X;
            CameraExtensionSession cameraExtensionSession = this.V;
            return Integer.valueOf(i >= 33 ? cameraExtensionSession.capture(captureRequest, executor, new ub(this, nf0Var)) : cameraExtensionSession.capture(captureRequest, executor, new ub(this, nf0Var, new LinkedHashMap())));
        } catch (Exception e) {
            boolean z = e instanceof CameraAccessException;
            int i2 = 0;
            zf0 zf0Var = this.W;
            if (!z) {
                if (!(e instanceof IllegalArgumentException) && !(e instanceof SecurityException) && !(e instanceof UnsupportedOperationException) && !(e instanceof NullPointerException)) {
                    if (!(e instanceof IllegalStateException)) {
                        throw e;
                    }
                    Log.d("CXCP", "Failed to execute call: Camera may be closed");
                    return null;
                }
                Log.w("CXCP", "Failed to execute call: Unexpected exception: " + e.getMessage());
                zf0Var.a(9, strV, false);
                return null;
            }
            Log.w("CXCP", "Failed to execute call: Camera encountered an error: " + e.getMessage());
            CameraAccessException cameraAccessException = (CameraAccessException) e;
            int reason = cameraAccessException.getReason();
            if (reason == 1) {
                i2 = 3;
            } else if (reason == 2) {
                i2 = 6;
            } else if (reason != 3) {
                if (reason == 4) {
                    i2 = 1;
                } else if (reason != 5) {
                    Log.w("CXCP", "Unexpected CameraAccessException: " + cameraAccessException);
                    i2 = 11;
                } else {
                    i2 = 2;
                }
            }
            zf0Var.a(i2, strV, true);
            return null;
        }
    }

    @Override // defpackage.yg0
    public final Integer o(CaptureRequest captureRequest, nf0 nf0Var) throws Exception {
        captureRequest.getClass();
        String strV = this.U.v();
        try {
            int i = Build.VERSION.SDK_INT;
            Executor executor = this.X;
            CameraExtensionSession cameraExtensionSession = this.V;
            return Integer.valueOf(i >= 33 ? cameraExtensionSession.setRepeatingRequest(captureRequest, executor, new ub(this, nf0Var)) : cameraExtensionSession.setRepeatingRequest(captureRequest, executor, new ub(this, nf0Var, new LinkedHashMap())));
        } catch (Exception e) {
            boolean z = e instanceof CameraAccessException;
            int i2 = 0;
            zf0 zf0Var = this.W;
            if (!z) {
                if (!(e instanceof IllegalArgumentException) && !(e instanceof SecurityException) && !(e instanceof UnsupportedOperationException) && !(e instanceof NullPointerException)) {
                    if (!(e instanceof IllegalStateException)) {
                        throw e;
                    }
                    Log.d("CXCP", "Failed to execute call: Camera may be closed");
                    return null;
                }
                Log.w("CXCP", "Failed to execute call: Unexpected exception: " + e.getMessage());
                zf0Var.a(9, strV, false);
                return null;
            }
            Log.w("CXCP", "Failed to execute call: Camera encountered an error: " + e.getMessage());
            CameraAccessException cameraAccessException = (CameraAccessException) e;
            int reason = cameraAccessException.getReason();
            if (reason == 1) {
                i2 = 3;
            } else if (reason == 2) {
                i2 = 6;
            } else if (reason != 3) {
                if (reason == 4) {
                    i2 = 1;
                } else if (reason != 5) {
                    Log.w("CXCP", "Unexpected CameraAccessException: " + cameraAccessException);
                    i2 = 11;
                } else {
                    i2 = 2;
                }
            }
            zf0Var.a(i2, strV, true);
            return null;
        }
    }

    @Override // defpackage.yg0
    public final Integer q(ArrayList arrayList, nf0 nf0Var) throws Exception {
        arrayList.getClass();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            j0((CaptureRequest) obj, nf0Var);
        }
        return null;
    }

    @Override // defpackage.yg0
    public final nh0 q0() {
        return this.U;
    }

    @Override // defpackage.vn7
    public final Object r(pb1 pb1Var) {
        if (pb1Var.equals(m26.a(CameraExtensionSession.class))) {
            return this.V;
        }
        return null;
    }
}
