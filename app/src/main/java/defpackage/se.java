package defpackage;

import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.os.Trace;
import android.util.ArrayMap;
import android.util.Log;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class se implements vn7, wg0 {
    public final /* synthetic */ int U = 0;
    public final Object V;
    public final vn7 W;

    public se(TotalCaptureResult totalCaptureResult, String str, z46 z46Var) {
        str.getClass();
        z46Var.getClass();
        this.V = totalCaptureResult;
        this.W = new te(totalCaptureResult, str);
        try {
            Trace.beginSection("physicalCaptureResults");
            Map<String, TotalCaptureResult> physicalCameraTotalResults = totalCaptureResult.getPhysicalCameraTotalResults();
            physicalCameraTotalResults.getClass();
            if (!physicalCameraTotalResults.isEmpty()) {
                ArrayMap arrayMap = new ArrayMap(physicalCameraTotalResults.size());
                for (Map.Entry<String, TotalCaptureResult> entry : physicalCameraTotalResults.entrySet()) {
                    String key = entry.getKey();
                    ii0.a(key);
                    arrayMap.put(new ii0(key), new te(entry.getValue(), key));
                }
            }
            Trace.endSection();
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    @Override // defpackage.wg0
    public u77 a() {
        return (u77) ((z46) this.V).a(v77.a, u77.b);
    }

    @Override // defpackage.wg0
    public int b() {
        te teVarI = ((se) this.W).i();
        CaptureResult.Key key = CaptureResult.FLASH_STATE;
        key.getClass();
        teVarI.getClass();
        CaptureResult captureResult = teVarI.U;
        Integer num = (Integer) captureResult.get(key);
        int i = 2;
        if ((num == null || num.intValue() != 0) && (num == null || num.intValue() != 1)) {
            if (num != null && num.intValue() == 2) {
                return 3;
            }
            i = 4;
            if ((num == null || num.intValue() != 3) && (num == null || num.intValue() != 4)) {
                if (num != null && cba.f("CXCP", 3)) {
                    Log.d("CXCP", "Unknown flash state (" + num.intValue() + ") for " + ((Object) h83.a(captureResult.getFrameNumber())) + '!');
                }
                return 1;
            }
        }
        return i;
    }

    @Override // defpackage.wg0
    public long c() {
        te teVarI = ((se) this.W).i();
        CaptureResult.Key key = CaptureResult.SENSOR_TIMESTAMP;
        key.getClass();
        teVarI.getClass();
        Object obj = teVarI.U.get(key);
        return ((Number) (obj != null ? obj : -1L)).longValue();
    }

    @Override // defpackage.wg0
    public tg0 d() {
        te teVarI = ((se) this.W).i();
        CaptureResult.Key key = CaptureResult.CONTROL_AE_STATE;
        key.getClass();
        teVarI.getClass();
        CaptureResult captureResult = teVarI.U;
        Integer num = (Integer) captureResult.get(key);
        if (num != null && num.intValue() == 0) {
            return tg0.V;
        }
        if ((num != null && num.intValue() == 1) || (num != null && num.intValue() == 5)) {
            return tg0.W;
        }
        if (num != null && num.intValue() == 4) {
            return tg0.X;
        }
        if (num != null && num.intValue() == 2) {
            return tg0.Y;
        }
        if (num != null && num.intValue() == 3) {
            return tg0.Z;
        }
        tg0 tg0Var = tg0.U;
        if (num != null && cba.f("CXCP", 3)) {
            Log.d("CXCP", "Unknown AE state (" + num.intValue() + ") for " + ((Object) h83.a(captureResult.getFrameNumber())) + '!');
        }
        return tg0Var;
    }

    @Override // defpackage.wg0
    public vg0 e() {
        te teVarI = ((se) this.W).i();
        CaptureResult.Key key = CaptureResult.CONTROL_AWB_STATE;
        key.getClass();
        teVarI.getClass();
        CaptureResult captureResult = teVarI.U;
        Integer num = (Integer) captureResult.get(key);
        if (num != null && num.intValue() == 0) {
            return vg0.V;
        }
        if (num != null && num.intValue() == 1) {
            return vg0.W;
        }
        if (num != null && num.intValue() == 2) {
            return vg0.X;
        }
        if (num != null && num.intValue() == 3) {
            return vg0.Y;
        }
        vg0 vg0Var = vg0.U;
        if (num != null && cba.f("CXCP", 3)) {
            Log.d("CXCP", "Unknown AWB state (" + num.intValue() + ") for " + ((Object) h83.a(captureResult.getFrameNumber())) + '!');
        }
        return vg0Var;
    }

    @Override // defpackage.wg0
    public ug0 f() {
        te teVarI = ((se) this.W).i();
        CaptureResult.Key key = CaptureResult.CONTROL_AF_STATE;
        key.getClass();
        teVarI.getClass();
        CaptureResult captureResult = teVarI.U;
        Integer num = (Integer) captureResult.get(key);
        if (num != null && num.intValue() == 0) {
            return ug0.V;
        }
        if ((num != null && num.intValue() == 3) || (num != null && num.intValue() == 1)) {
            return ug0.W;
        }
        if (num != null && num.intValue() == 4) {
            return ug0.Z;
        }
        if (num != null && num.intValue() == 5) {
            return ug0.a0;
        }
        if (num != null && num.intValue() == 2) {
            return ug0.X;
        }
        if (num != null && num.intValue() == 6) {
            return ug0.Y;
        }
        ug0 ug0Var = ug0.U;
        if (num != null && cba.f("CXCP", 3)) {
            Log.d("CXCP", "Unknown AF state (" + num.intValue() + ") for " + ((Object) h83.a(captureResult.getFrameNumber())) + '!');
        }
        return ug0Var;
    }

    public te i() {
        return (te) this.W;
    }

    @Override // defpackage.vn7
    public final Object r(pb1 pb1Var) {
        switch (this.U) {
            case 0:
                TotalCaptureResult totalCaptureResult = (TotalCaptureResult) this.V;
                if (pb1Var.equals(m26.a(CaptureResult.class)) || pb1Var.equals(m26.a(TotalCaptureResult.class))) {
                    return totalCaptureResult;
                }
                return null;
            default:
                boolean zEquals = pb1Var.equals(m26.a(se.class));
                se seVar = (se) this.W;
                return zEquals ? seVar : seVar.r(pb1Var);
        }
    }

    public String toString() {
        switch (this.U) {
            case 0:
                StringBuilder sb = new StringBuilder("FrameInfo(camera: ");
                te teVar = (te) this.W;
                sb.append((Object) ii0.b(teVar.V));
                sb.append(", frameNumber: ");
                sb.append(teVar.U.getFrameNumber());
                sb.append(')');
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public se(z46 z46Var, se seVar) {
        z46Var.getClass();
        this.V = z46Var;
        this.W = seVar;
    }
}
