package defpackage;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraExtensionSession;
import android.hardware.camera2.CaptureFailure;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.os.Build;
import android.view.Surface;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class pg0 implements k46 {
    public final LinkedHashMap U = new LinkedHashMap();
    public final g77 V = new g77(new e4(19));
    public volatile Map W = lr2.U;

    public static int c(z46 z46Var) {
        u77 u77Var = (u77) z46Var.b(v77.a);
        Object obj = u77Var != null ? u77Var.a.get("CAPTURE_CONFIG_ID_KEY") : null;
        Integer num = obj instanceof Integer ? (Integer) obj : null;
        if (num != null) {
            return num.intValue();
        }
        return -1;
    }

    @Override // defpackage.k46
    public final void E(z46 z46Var) {
        z46Var.getClass();
        for (Map.Entry entry : this.W.entrySet()) {
            qg0 qg0Var = (qg0) entry.getKey();
            Executor executor = (Executor) entry.getValue();
            if (qg0Var instanceof bl0) {
                CameraCaptureSession cameraCaptureSession = (CameraCaptureSession) z46Var.r(m26.a(CameraCaptureSession.class));
                CaptureRequest captureRequest = (CaptureRequest) z46Var.r(m26.a(CaptureRequest.class));
                if (cameraCaptureSession != null && captureRequest != null) {
                    executor.execute(new kd(4, (bl0) qg0Var, cameraCaptureSession));
                }
            } else {
                executor.execute(new jg0(qg0Var, this, z46Var, 1));
            }
        }
    }

    @Override // defpackage.k46
    public final void F(z46 z46Var, long j, long j2) {
        z46Var.getClass();
        for (Map.Entry entry : this.W.entrySet()) {
            qg0 qg0Var = (qg0) entry.getKey();
            Executor executor = (Executor) entry.getValue();
            if (qg0Var instanceof bl0) {
                CameraCaptureSession cameraCaptureSessionB = b(z46Var);
                CaptureRequest captureRequest = (CaptureRequest) z46Var.r(m26.a(CaptureRequest.class));
                if (cameraCaptureSessionB != null && captureRequest != null) {
                    executor.execute(new ig0((bl0) qg0Var, cameraCaptureSessionB, captureRequest, j2, j, 0));
                }
            } else {
                executor.execute(new jg0(qg0Var, this, z46Var, 0));
            }
        }
    }

    @Override // defpackage.k46
    public final void G(z46 z46Var, long j, te teVar) {
        z46Var.getClass();
        for (Map.Entry entry : this.W.entrySet()) {
            qg0 qg0Var = (qg0) entry.getKey();
            Executor executor = (Executor) entry.getValue();
            if (qg0Var instanceof bl0) {
                CameraCaptureSession cameraCaptureSession = (CameraCaptureSession) z46Var.r(m26.a(CameraCaptureSession.class));
                CaptureRequest captureRequest = (CaptureRequest) z46Var.r(m26.a(CaptureRequest.class));
                CaptureResult captureResult = (CaptureResult) teVar.r(m26.a(CaptureResult.class));
                if (cameraCaptureSession != null && captureRequest != null && captureResult != null) {
                    executor.execute(new lg0((bl0) qg0Var, cameraCaptureSession, captureRequest, captureResult, 1));
                }
            }
        }
    }

    @Override // defpackage.k46
    public final void I(z46 z46Var, long j, y46 y46Var) {
        for (Map.Entry entry : this.W.entrySet()) {
            qg0 qg0Var = (qg0) entry.getKey();
            Executor executor = (Executor) entry.getValue();
            if (qg0Var instanceof bl0) {
                CameraCaptureSession cameraCaptureSessionB = b(z46Var);
                CaptureRequest captureRequest = (CaptureRequest) z46Var.r(m26.a(CaptureRequest.class));
                CaptureFailure captureFailure = (CaptureFailure) y46Var.r(m26.a(CaptureFailure.class));
                if (cameraCaptureSessionB != null && captureRequest != null && captureFailure != null) {
                    executor.execute(new kg0((bl0) qg0Var, cameraCaptureSessionB, captureRequest, captureFailure, 1));
                }
            } else {
                executor.execute(new k(qg0Var, this, z46Var, new lo8(12), 3));
            }
        }
    }

    @Override // defpackage.k46
    public final void Q(z46 z46Var, long j, se seVar) {
        for (Map.Entry entry : this.W.entrySet()) {
            qg0 qg0Var = (qg0) entry.getKey();
            Executor executor = (Executor) entry.getValue();
            if (qg0Var instanceof bl0) {
                CameraCaptureSession cameraCaptureSessionB = b(z46Var);
                CaptureRequest captureRequest = (CaptureRequest) z46Var.r(m26.a(CaptureRequest.class));
                TotalCaptureResult totalCaptureResult = (TotalCaptureResult) seVar.r(m26.a(TotalCaptureResult.class));
                if (cameraCaptureSessionB != null && captureRequest != null && totalCaptureResult != null) {
                    executor.execute(new kg0((bl0) qg0Var, cameraCaptureSessionB, captureRequest, totalCaptureResult, 0));
                }
            } else {
                executor.execute(new k(qg0Var, this, z46Var, new se(z46Var, seVar), 2));
            }
        }
    }

    @Override // defpackage.k46
    public final void R(m46 m46Var) {
        m46Var.getClass();
        for (Map.Entry entry : this.W.entrySet()) {
            qg0 qg0Var = (qg0) entry.getKey();
            Executor executor = (Executor) entry.getValue();
            Object obj = m46Var.c.get(v77.a);
            u77 u77Var = obj instanceof u77 ? (u77) obj : null;
            Object obj2 = u77Var != null ? u77Var.a.get("CAPTURE_CONFIG_ID_KEY") : null;
            Integer num = obj2 instanceof Integer ? (Integer) obj2 : null;
            executor.execute(new yh(qg0Var, num != null ? num.intValue() : -1, 2));
        }
    }

    public final void a(qg0 qg0Var, Executor executor) {
        qg0Var.getClass();
        executor.getClass();
        if (this.W.containsKey(qg0Var)) {
            throw new IllegalStateException((qg0Var + " was already registered!").toString());
        }
        synchronized (this.U) {
            this.U.put(qg0Var, executor);
            this.W = xl4.j(this.U);
        }
    }

    public final CameraCaptureSession b(z46 z46Var) {
        CameraCaptureSession cameraCaptureSession = (CameraCaptureSession) z46Var.r(m26.a(CameraCaptureSession.class));
        if (cameraCaptureSession != null) {
            return cameraCaptureSession;
        }
        if (((CameraExtensionSession) z46Var.r(m26.a(CameraExtensionSession.class))) != null) {
            return (CameraCaptureSession) this.V.getValue();
        }
        return null;
    }

    @Override // defpackage.k46
    public final void g(z46 z46Var, int i) {
        z46Var.getClass();
        for (Map.Entry entry : this.W.entrySet()) {
            qg0 qg0Var = (qg0) entry.getKey();
            Executor executor = (Executor) entry.getValue();
            if (qg0Var instanceof bl0) {
                CameraCaptureSession cameraCaptureSession = (CameraCaptureSession) z46Var.r(m26.a(CameraCaptureSession.class));
                CaptureRequest captureRequest = (CaptureRequest) z46Var.r(m26.a(CaptureRequest.class));
                CaptureResult captureResult = (CaptureResult) z46Var.r(m26.a(CaptureResult.class));
                if (cameraCaptureSession != null && captureRequest != null && captureResult != null) {
                    executor.execute(new lg0((bl0) qg0Var, cameraCaptureSession, captureRequest, captureResult, 0));
                }
            } else {
                executor.execute(new mg0(qg0Var, this, z46Var, i));
            }
        }
    }

    @Override // defpackage.k46
    public final void m(z46 z46Var, final long j, int i, int i2) {
        for (Map.Entry entry : this.W.entrySet()) {
            qg0 qg0Var = (qg0) entry.getKey();
            Executor executor = (Executor) entry.getValue();
            if (qg0Var instanceof bl0) {
                final CameraCaptureSession cameraCaptureSession = (CameraCaptureSession) z46Var.r(m26.a(CameraCaptureSession.class));
                final CaptureRequest captureRequest = (CaptureRequest) z46Var.r(m26.a(CaptureRequest.class));
                final Surface surface = (Surface) z46Var.U().get(new u17(i));
                if (cameraCaptureSession != null && captureRequest != null && surface != null) {
                    final bl0 bl0Var = (bl0) qg0Var;
                    executor.execute(new Runnable() { // from class: ng0
                        @Override // java.lang.Runnable
                        public final void run() {
                            bl0Var.a.onCaptureBufferLost(cameraCaptureSession, captureRequest, surface, j);
                        }
                    });
                }
            }
        }
    }

    @Override // defpackage.k46
    public final void r(z46 z46Var, long j, long j2) {
        z46Var.getClass();
        if (Build.VERSION.SDK_INT < 34) {
            return;
        }
        for (Map.Entry entry : this.W.entrySet()) {
            qg0 qg0Var = (qg0) entry.getKey();
            Executor executor = (Executor) entry.getValue();
            if (qg0Var instanceof bl0) {
                CameraCaptureSession cameraCaptureSession = (CameraCaptureSession) z46Var.r(m26.a(CameraCaptureSession.class));
                CaptureRequest captureRequest = (CaptureRequest) z46Var.r(m26.a(CaptureRequest.class));
                if (cameraCaptureSession != null && captureRequest != null) {
                    executor.execute(new ig0((bl0) qg0Var, cameraCaptureSession, captureRequest, j2, j, 1));
                }
            }
        }
    }

    @Override // defpackage.k46
    public final void y(z46 z46Var, long j) {
        z46Var.getClass();
        for (Map.Entry entry : this.W.entrySet()) {
            qg0 qg0Var = (qg0) entry.getKey();
            Executor executor = (Executor) entry.getValue();
            if (qg0Var instanceof bl0) {
                CameraCaptureSession cameraCaptureSessionB = b(z46Var);
                CaptureRequest captureRequest = (CaptureRequest) z46Var.r(m26.a(CaptureRequest.class));
                if (cameraCaptureSessionB != null && captureRequest != null) {
                    executor.execute(new og0(0, j, (bl0) qg0Var, cameraCaptureSessionB));
                }
            }
        }
    }
}
