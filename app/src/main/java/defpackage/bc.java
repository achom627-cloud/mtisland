package defpackage;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraConstrainedHighSpeedCaptureSession;
import android.os.Handler;
import android.util.Log;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class bc extends CameraCaptureSession.StateCallback {
    public final tb a;
    public final m11 b;
    public final zf0 c;
    public final fw3 d;
    public final Handler e;
    public final ou f;
    public final ou g;

    public bc(tb tbVar, m11 m11Var, rm6 rm6Var, zf0 zf0Var, fw3 fw3Var, Handler handler) {
        m11Var.getClass();
        zf0Var.getClass();
        handler.getClass();
        this.a = tbVar;
        this.b = m11Var;
        this.c = zf0Var;
        this.d = fw3Var;
        this.e = handler;
        this.f = f4a.c(rm6Var);
        this.g = f4a.c(null);
    }

    public final yg0 a(CameraCaptureSession cameraCaptureSession, zf0 zf0Var) {
        yg0 yg0Var = (yg0) this.g.a;
        if (yg0Var != null) {
            return yg0Var;
        }
        Handler handler = this.e;
        boolean z = cameraCaptureSession instanceof CameraConstrainedHighSpeedCaptureSession;
        tb tbVar = this.a;
        yg0 sbVar = z ? new sb(tbVar, (CameraConstrainedHighSpeedCaptureSession) cameraCaptureSession, zf0Var, handler) : new rb(tbVar, cameraCaptureSession, zf0Var, handler);
        if (this.g.a(null, sbVar)) {
            return sbVar;
        }
        Object obj = this.g.a;
        obj.getClass();
        return (yg0) obj;
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public final void onActive(CameraCaptureSession cameraCaptureSession) {
        cameraCaptureSession.getClass();
        a(cameraCaptureSession, this.c);
        m11 m11Var = this.b;
        a(cameraCaptureSession, this.c);
        m11Var.getClass();
        Log.d("CXCP", m11Var + " Active");
        fw3 fw3Var = this.d;
        if (fw3Var != null) {
            this.a.W.getClass();
            Iterator it = ((List) ((ou) fw3Var.W).a).iterator();
            while (it.hasNext()) {
                ((CameraCaptureSession.StateCallback) it.next()).onActive((x26) fw3Var.V);
            }
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public final void onCaptureQueueEmpty(CameraCaptureSession cameraCaptureSession) {
        cameraCaptureSession.getClass();
        a(cameraCaptureSession, this.c);
        m11 m11Var = this.b;
        a(cameraCaptureSession, this.c);
        m11Var.getClass();
        Log.d("CXCP", m11Var + " CaptureQueueEmpty");
        fw3 fw3Var = this.d;
        if (fw3Var != null) {
            this.a.W.getClass();
            x26 x26Var = (x26) fw3Var.V;
            ou ouVar = (ou) fw3Var.W;
            x26Var.getClass();
            ouVar.getClass();
            Iterator it = ((List) ouVar.a).iterator();
            while (it.hasNext()) {
                ((CameraCaptureSession.StateCallback) it.next()).onCaptureQueueEmpty(x26Var);
            }
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public final void onClosed(CameraCaptureSession cameraCaptureSession) throws Exception {
        cameraCaptureSession.getClass();
        zf0 zf0Var = this.c;
        a(cameraCaptureSession, zf0Var);
        yg0 yg0VarA = a(cameraCaptureSession, zf0Var);
        m11 m11Var = this.b;
        m11Var.i(yg0VarA);
        ou ouVar = this.f;
        ouVar.getClass();
        rm6 rm6Var = (rm6) ou.b.getAndSet(ouVar, null);
        if (rm6Var != null) {
            rm6Var.a();
        }
        m11Var.a();
        fw3 fw3Var = this.d;
        if (fw3Var != null) {
            fw3Var.q(this.a.W);
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public final void onConfigureFailed(CameraCaptureSession cameraCaptureSession) throws Exception {
        cameraCaptureSession.getClass();
        yg0 yg0VarA = a(cameraCaptureSession, this.c);
        m11 m11Var = this.b;
        m11Var.j(yg0VarA);
        ou ouVar = this.f;
        ouVar.getClass();
        rm6 rm6Var = (rm6) ou.b.getAndSet(ouVar, null);
        if (rm6Var != null) {
            rm6Var.a();
        }
        m11Var.a();
        fw3 fw3Var = this.d;
        if (fw3Var != null) {
            fw3Var.r(this.a.W);
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public final void onConfigured(CameraCaptureSession cameraCaptureSession) {
        cameraCaptureSession.getClass();
        this.b.k(a(cameraCaptureSession, this.c));
        ou ouVar = this.f;
        ouVar.getClass();
        rm6 rm6Var = (rm6) ou.b.getAndSet(ouVar, null);
        if (rm6Var != null) {
            rm6Var.a();
        }
        fw3 fw3Var = this.d;
        if (fw3Var != null) {
            fw3Var.t(this.a.W);
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public final void onReady(CameraCaptureSession cameraCaptureSession) {
        cameraCaptureSession.getClass();
        a(cameraCaptureSession, this.c);
        m11 m11Var = this.b;
        a(cameraCaptureSession, this.c);
        m11Var.getClass();
        Log.d("CXCP", m11Var + " Ready");
        fw3 fw3Var = this.d;
        if (fw3Var != null) {
            this.a.W.getClass();
            Iterator it = ((List) ((ou) fw3Var.W).a).iterator();
            while (it.hasNext()) {
                ((CameraCaptureSession.StateCallback) it.next()).onReady((x26) fw3Var.V);
            }
        }
    }
}
