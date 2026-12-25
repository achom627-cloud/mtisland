package defpackage;

import android.hardware.camera2.CameraDevice;
import android.os.SystemClock;
import android.os.Trace;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ij extends e67 implements z83 {
    public final /* synthetic */ int Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ij(Object obj, Object obj2, rp1 rp1Var, int i) {
        super(1, rp1Var);
        this.Y = i;
        this.Z = obj;
        this.a0 = obj2;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        rp1 rp1Var = (rp1) obj;
        switch (i) {
            case 0:
                ((ij) u(rp1Var)).x(mm7Var);
                break;
            case 1:
                ((ij) u(rp1Var)).x(mm7Var);
                break;
            case 2:
                ((ij) u(rp1Var)).x(mm7Var);
                break;
            default:
                ((ij) u(rp1Var)).x(mm7Var);
                break;
        }
        return mm7Var;
    }

    @Override // defpackage.u00
    public final rp1 u(rp1 rp1Var) {
        int i = this.Y;
        Object obj = this.a0;
        Object obj2 = this.Z;
        switch (i) {
            case 0:
                return new ij((lj) obj2, obj, rp1Var, 0);
            case 1:
                return new ij((CameraDevice) obj2, (f26) obj, rp1Var, 1);
            case 2:
                return new ij((m11) obj2, (i11) obj, rp1Var, 2);
            default:
                return new ij((m11) obj2, (p01) obj, rp1Var, 3);
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        Object obj2 = this.a0;
        Object obj3 = this.Z;
        switch (i) {
            case 0:
                fy9.e(obj);
                lj ljVar = (lj) obj3;
                lj.a(ljVar);
                Object objD = ljVar.d(obj2);
                ljVar.c.V.setValue(objD);
                ljVar.e.setValue(objD);
                return mm7Var;
            case 1:
                fy9.e(obj);
                CameraDevice cameraDevice = (CameraDevice) obj3;
                if (cameraDevice != null) {
                    Log.i("CXCP", "Closing Camera " + cameraDevice.getId());
                    String str = "CXCP#CameraDevice-" + cameraDevice.getId() + "#close";
                    long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
                    try {
                        Trace.beginSection(str);
                        try {
                            cameraDevice.close();
                        } catch (NullPointerException e) {
                            Log.w("CXCP", "NPE encountered during CameraDevice.close()", e);
                        }
                    } finally {
                        Log.d("CXCP", uq1.l(new Object[]{Double.valueOf(uq1.e(jElapsedRealtimeNanos) / 1000000.0d)}, 1, null, "%.3f ms", uq1.m(str, " - ")));
                    }
                    break;
                }
                ((f26) obj2).U = true;
                return mm7Var;
            case 2:
                fy9.e(obj);
                StringBuilder sb = new StringBuilder();
                m11 m11Var = (m11) obj3;
                sb.append(m11Var);
                sb.append(" CameraCaptureSessionWrapper#close");
                i11 i11Var = (i11) obj2;
                try {
                    Trace.beginSection(sb.toString());
                    Log.d("CXCP", "Closing capture session for " + m11Var);
                    uq1.u(i11Var.a);
                    return mm7Var;
                } finally {
                    Trace.endSection();
                }
            default:
                fy9.e(obj);
                StringBuilder sb2 = new StringBuilder();
                m11 m11Var2 = (m11) obj3;
                sb2.append(m11Var2);
                sb2.append(" stopRepeating");
                p01 p01Var = (p01) obj2;
                try {
                    Trace.beginSection(sb2.toString());
                    p01Var.m();
                    Trace.endSection();
                    try {
                        Trace.beginSection(m11Var2 + " abortCaptures");
                        p01Var.a();
                        return mm7Var;
                    } finally {
                        Trace.endSection();
                    }
                } catch (Throwable th) {
                    Trace.endSection();
                    throw th;
                }
        }
    }
}
