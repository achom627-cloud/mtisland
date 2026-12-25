package defpackage;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraExtensionSession;
import android.hardware.camera2.CaptureRequest;
import android.util.ArrayMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class eg0 implements z46 {
    public final yg0 U;
    public final CaptureRequest V;
    public final Map W;
    public final Map X;
    public final Map Y;
    public final ArrayMap Z;
    public final boolean a0;
    public final m46 b0;
    public final long c0;

    public eg0(yg0 yg0Var, CaptureRequest captureRequest, Map map, Map map2, Map map3, ArrayMap arrayMap, boolean z, m46 m46Var, long j) {
        yg0Var.getClass();
        captureRequest.getClass();
        map.getClass();
        map2.getClass();
        map3.getClass();
        this.U = yg0Var;
        this.V = captureRequest;
        this.W = map;
        this.X = map2;
        this.Y = map3;
        this.Z = arrayMap;
        this.a0 = z;
        this.b0 = m46Var;
        this.c0 = j;
    }

    @Override // defpackage.z46
    public final Map U() {
        return this.Z;
    }

    @Override // defpackage.dr4
    public final Object a(cr4 cr4Var, u77 u77Var) {
        cr4Var.getClass();
        Object objB = b(cr4Var);
        return objB == null ? u77Var : objB;
    }

    @Override // defpackage.dr4
    public final Object b(cr4 cr4Var) {
        Map map = this.b0.c;
        cr4Var.getClass();
        Map map2 = this.Y;
        if (map2.containsKey(cr4Var)) {
            return map2.get(cr4Var);
        }
        if (map.containsKey(cr4Var)) {
            return map.get(cr4Var);
        }
        Map map3 = this.X;
        return map3.containsKey(cr4Var) ? map3.get(cr4Var) : this.W.get(cr4Var);
    }

    @Override // defpackage.z46
    public final boolean d0() {
        return this.a0;
    }

    @Override // defpackage.z46
    public final m46 g() {
        return this.b0;
    }

    @Override // defpackage.vn7
    public final Object r(pb1 pb1Var) {
        Object objR;
        if (pb1Var.equals(m26.a(CaptureRequest.class))) {
            CaptureRequest captureRequest = this.V;
            captureRequest.getClass();
            return captureRequest;
        }
        boolean zEquals = pb1Var.equals(m26.a(CameraCaptureSession.class));
        yg0 yg0Var = this.U;
        if (zEquals) {
            Object objR2 = yg0Var.r(m26.a(CameraCaptureSession.class));
            if (objR2 == null) {
                return null;
            }
            return objR2;
        }
        if (!pb1Var.equals(m26.a(CameraExtensionSession.class)) || (objR = yg0Var.r(m26.a(CameraExtensionSession.class))) == null) {
            return null;
        }
        return objR;
    }

    @Override // defpackage.z46
    public final long y() {
        return this.c0;
    }
}
