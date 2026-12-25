package defpackage;

import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import android.hardware.camera2.params.InputConfiguration;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class xu7 implements nh0 {
    public final tb U;
    public final Object V = new Object();
    public boolean W;

    public xu7(tb tbVar) {
        this.U = tbVar;
    }

    @Override // defpackage.nh0
    public final boolean E(InputConfiguration inputConfiguration, ArrayList arrayList, m11 m11Var) {
        boolean zE;
        m11Var.getClass();
        synchronized (this.V) {
            try {
                if (this.W) {
                    Log.w("CXCP", "createReprocessableCaptureSession failed: Virtual device disconnected");
                    m11Var.a();
                    zE = false;
                } else {
                    zE = this.U.E(inputConfiguration, arrayList, m11Var);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zE;
    }

    @Override // defpackage.nh0
    public final boolean F(List list, m11 m11Var) {
        boolean zF;
        m11Var.getClass();
        synchronized (this.V) {
            try {
                if (this.W) {
                    Log.w("CXCP", "createCaptureSession failed: Virtual device disconnected");
                    m11Var.a();
                    zF = false;
                } else {
                    zF = this.U.F(list, m11Var);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zF;
    }

    @Override // defpackage.nh0
    public final void G() {
        this.U.G();
    }

    @Override // defpackage.nh0
    public final void I(int i) {
        this.U.I(i);
    }

    @Override // defpackage.nh0
    public final void R() {
        this.U.R();
    }

    @Override // defpackage.nh0
    public final boolean V(ux2 ux2Var) {
        boolean zV;
        synchronized (this.V) {
            try {
                if (this.W) {
                    Log.w("CXCP", "createExtensionSession failed: Virtual device disconnected");
                    ux2Var.g.a();
                    zV = false;
                } else {
                    zV = this.U.V(ux2Var);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zV;
    }

    @Override // defpackage.nh0
    public final boolean Z(mm6 mm6Var) {
        boolean Z;
        synchronized (this.V) {
            try {
                if (this.W) {
                    Log.w("CXCP", "createCaptureSession failed: Virtual device disconnected");
                    mm6Var.e.a();
                    Z = false;
                } else {
                    Z = this.U.Z(mm6Var);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return Z;
    }

    @Override // defpackage.nh0
    public final CaptureRequest.Builder b0(int i) {
        CaptureRequest.Builder builderB0;
        synchronized (this.V) {
            try {
                if (this.W) {
                    Log.w("CXCP", "createCaptureRequest failed: Virtual device disconnected");
                    builderB0 = null;
                } else {
                    builderB0 = this.U.b0(i);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return builderB0;
    }

    @Override // defpackage.nh0
    public final boolean g0(ArrayList arrayList, m11 m11Var) {
        boolean zG0;
        m11Var.getClass();
        synchronized (this.V) {
            try {
                if (this.W) {
                    Log.w("CXCP", "createConstrainedHighSpeedCaptureSession failed: Virtual device disconnected");
                    m11Var.a();
                    zG0 = false;
                } else {
                    zG0 = this.U.g0(arrayList, m11Var);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zG0;
    }

    @Override // defpackage.nh0
    public final boolean h(dw3 dw3Var, ArrayList arrayList, m11 m11Var) {
        boolean zH;
        m11Var.getClass();
        synchronized (this.V) {
            try {
                if (this.W) {
                    Log.w("CXCP", "createReprocessableCaptureSessionByConfigurations failed: Virtual device disconnected");
                    m11Var.a();
                    zH = false;
                } else {
                    zH = this.U.h(dw3Var, arrayList, m11Var);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zH;
    }

    @Override // defpackage.nh0
    public final boolean m(ArrayList arrayList, m11 m11Var) {
        boolean zM;
        m11Var.getClass();
        synchronized (this.V) {
            try {
                if (this.W) {
                    Log.w("CXCP", "createCaptureSessionByOutputConfigurations failed: Virtual device disconnected");
                    m11Var.a();
                    zM = false;
                } else {
                    zM = this.U.m(arrayList, m11Var);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zM;
    }

    @Override // defpackage.vn7
    public final Object r(pb1 pb1Var) {
        return this.U.r(pb1Var);
    }

    @Override // defpackage.nh0
    public final String v() {
        return this.U.W;
    }

    @Override // defpackage.nh0
    public final CaptureRequest.Builder z(TotalCaptureResult totalCaptureResult) {
        CaptureRequest.Builder builderZ;
        synchronized (this.V) {
            try {
                if (this.W) {
                    Log.w("CXCP", "createReprocessCaptureRequest failed: Virtual device disconnected");
                    builderZ = null;
                } else {
                    builderZ = this.U.z(totalCaptureResult);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return builderZ;
    }
}
