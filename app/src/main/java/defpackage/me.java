package defpackage;

import android.hardware.camera2.CameraExtensionSession;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class me extends CameraExtensionSession.StateCallback {
    public final tb a;
    public final vx2 b;
    public final zf0 c;
    public final fw3 d;
    public final xj3 e;
    public final ou f;
    public final ou g;

    public me(tb tbVar, vx2 vx2Var, rm6 rm6Var, zf0 zf0Var, fw3 fw3Var, xj3 xj3Var) {
        zf0Var.getClass();
        this.a = tbVar;
        this.b = vx2Var;
        this.c = zf0Var;
        this.d = fw3Var;
        this.e = xj3Var;
        this.f = f4a.c(rm6Var);
        this.g = f4a.c(null);
    }

    public final vb a(CameraExtensionSession cameraExtensionSession, zf0 zf0Var) {
        vb vbVar = (vb) this.g.a;
        if (vbVar != null) {
            return vbVar;
        }
        vb vbVar2 = new vb(this.a, cameraExtensionSession, zf0Var, this.e);
        if (this.g.a(null, vbVar2)) {
            return vbVar2;
        }
        Object obj = this.g.a;
        obj.getClass();
        return (vb) obj;
    }

    @Override // android.hardware.camera2.CameraExtensionSession.StateCallback
    public final void onClosed(CameraExtensionSession cameraExtensionSession) throws Exception {
        cameraExtensionSession.getClass();
        zf0 zf0Var = this.c;
        a(cameraExtensionSession, zf0Var);
        vb vbVarA = a(cameraExtensionSession, zf0Var);
        vx2 vx2Var = this.b;
        vx2Var.getClass();
        vx2Var.a.i(vbVarA);
        ou ouVar = this.f;
        ouVar.getClass();
        rm6 rm6Var = (rm6) ou.b.getAndSet(ouVar, null);
        if (rm6Var != null) {
            rm6Var.a();
        }
        vx2Var.a();
        fw3 fw3Var = this.d;
        if (fw3Var != null) {
            fw3Var.q(this.a.W);
        }
    }

    @Override // android.hardware.camera2.CameraExtensionSession.StateCallback
    public final void onConfigureFailed(CameraExtensionSession cameraExtensionSession) throws Exception {
        cameraExtensionSession.getClass();
        vb vbVarA = a(cameraExtensionSession, this.c);
        vx2 vx2Var = this.b;
        vx2Var.getClass();
        vx2Var.a.j(vbVarA);
        ou ouVar = this.f;
        ouVar.getClass();
        rm6 rm6Var = (rm6) ou.b.getAndSet(ouVar, null);
        if (rm6Var != null) {
            rm6Var.a();
        }
        vx2Var.a();
        fw3 fw3Var = this.d;
        if (fw3Var != null) {
            fw3Var.r(this.a.W);
        }
    }

    @Override // android.hardware.camera2.CameraExtensionSession.StateCallback
    public final void onConfigured(CameraExtensionSession cameraExtensionSession) {
        cameraExtensionSession.getClass();
        vb vbVarA = a(cameraExtensionSession, this.c);
        vx2 vx2Var = this.b;
        vx2Var.getClass();
        vx2Var.a.k(vbVarA);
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
}
