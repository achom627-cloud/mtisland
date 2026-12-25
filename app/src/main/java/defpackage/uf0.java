package defpackage;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.util.Log;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class uf0 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public final /* synthetic */ String Z;
    public final /* synthetic */ wf0 a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ uf0(String str, wf0 wf0Var, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.Z = str;
        this.a0 = wf0Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        gr1 gr1Var = (gr1) obj;
        rp1 rp1Var = (rp1) obj2;
        switch (i) {
            case 0:
                break;
        }
        return ((uf0) v(rp1Var, gr1Var)).x(mm7Var);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        wf0 wf0Var = this.a0;
        String str = this.Z;
        switch (i) {
            case 0:
                return new uf0(str, wf0Var, rp1Var, 0);
            default:
                return new uf0(str, wf0Var, rp1Var, 1);
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) throws Exception {
        int i;
        Boolean boolValueOf;
        int i2;
        CameraDevice.CameraDeviceSetup cameraDeviceSetup;
        int i3;
        int i4 = this.Y;
        wf0 wf0Var = this.a0;
        String str = this.Z;
        switch (i4) {
            case 0:
                fy9.e(obj);
                Log.d("CXCP", "Initializing CameraDeviceSetupCompat for " + ((Object) ii0.b(str)));
                zf0 zf0Var = wf0Var.c;
                try {
                    mh0 mh0Var = (mh0) wf0Var.l.getValue();
                    mh0Var.getClass();
                    ArrayList arrayList = new ArrayList();
                    df0 df0Var = mh0Var.a;
                    if (df0Var != null) {
                        arrayList.add(new t8(df0Var.a, str));
                    }
                    df0 df0Var2 = mh0Var.b;
                    if (df0Var2 != null) {
                        try {
                            arrayList.add(new t8(df0Var2.a, str));
                            break;
                        } catch (UnsupportedOperationException unused) {
                        }
                    }
                    return new t8(arrayList);
                } catch (Exception e) {
                    if (e instanceof CameraAccessException) {
                        Log.w("CXCP", "Failed to execute call: Camera encountered an error: " + e.getMessage());
                        CameraAccessException cameraAccessException = (CameraAccessException) e;
                        int reason = cameraAccessException.getReason();
                        if (reason == 1) {
                            i = 3;
                        } else if (reason == 2) {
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
                        zf0Var.a(i, str, true);
                    } else if ((e instanceof IllegalArgumentException) || (e instanceof SecurityException) || (e instanceof UnsupportedOperationException) || (e instanceof NullPointerException)) {
                        Log.w("CXCP", "Failed to execute call: Unexpected exception: " + e.getMessage());
                        zf0Var.a(9, str, false);
                    } else {
                        if (!(e instanceof IllegalStateException)) {
                            throw e;
                        }
                        Log.d("CXCP", "Failed to execute call: Camera may be closed");
                    }
                    return null;
                }
            default:
                fy9.e(obj);
                ix5 ix5Var = wf0Var.a;
                zf0 zf0Var2 = wf0Var.c;
                try {
                    boolValueOf = Boolean.valueOf(((CameraManager) ix5Var.get()).isCameraDeviceSetupSupported(str));
                    break;
                } catch (Exception e2) {
                    if (e2 instanceof CameraAccessException) {
                        Log.w("CXCP", "Failed to execute call: Camera encountered an error: " + e2.getMessage());
                        CameraAccessException cameraAccessException2 = (CameraAccessException) e2;
                        int reason2 = cameraAccessException2.getReason();
                        if (reason2 == 1) {
                            i2 = 3;
                        } else if (reason2 == 2) {
                            i2 = 6;
                        } else if (reason2 == 3) {
                            i2 = 0;
                        } else if (reason2 == 4) {
                            i2 = 1;
                        } else if (reason2 != 5) {
                            Log.w("CXCP", "Unexpected CameraAccessException: " + cameraAccessException2);
                            i2 = 11;
                        } else {
                            i2 = 2;
                        }
                        zf0Var2.a(i2, str, true);
                    } else if ((e2 instanceof IllegalArgumentException) || (e2 instanceof SecurityException) || (e2 instanceof UnsupportedOperationException) || (e2 instanceof NullPointerException)) {
                        Log.w("CXCP", "Failed to execute call: Unexpected exception: " + e2.getMessage());
                        zf0Var2.a(9, str, false);
                    } else {
                        if (!(e2 instanceof IllegalStateException)) {
                            throw e2;
                        }
                        Log.d("CXCP", "Failed to execute call: Camera may be closed");
                    }
                    boolValueOf = null;
                }
                if (oz3.d(boolValueOf, Boolean.TRUE)) {
                    Log.d("CXCP", "Initializing CameraDeviceSetup for " + ((Object) ii0.b(str)));
                    try {
                        cameraDeviceSetup = ((CameraManager) ix5Var.get()).getCameraDeviceSetup(str);
                    } catch (Exception e3) {
                        if (e3 instanceof CameraAccessException) {
                            Log.w("CXCP", "Failed to execute call: Camera encountered an error: " + e3.getMessage());
                            CameraAccessException cameraAccessException3 = (CameraAccessException) e3;
                            int reason3 = cameraAccessException3.getReason();
                            if (reason3 == 1) {
                                i3 = 3;
                            } else if (reason3 == 2) {
                                i3 = 6;
                            } else if (reason3 == 3) {
                                i3 = 0;
                            } else if (reason3 == 4) {
                                i3 = 1;
                            } else if (reason3 != 5) {
                                Log.w("CXCP", "Unexpected CameraAccessException: " + cameraAccessException3);
                                i3 = 11;
                            } else {
                                i3 = 2;
                            }
                            zf0Var2.a(i3, str, true);
                        } else if ((e3 instanceof IllegalArgumentException) || (e3 instanceof SecurityException) || (e3 instanceof UnsupportedOperationException) || (e3 instanceof NullPointerException)) {
                            Log.w("CXCP", "Failed to execute call: Unexpected exception: " + e3.getMessage());
                            zf0Var2.a(9, str, false);
                        } else {
                            if (!(e3 instanceof IllegalStateException)) {
                                throw e3;
                            }
                            Log.d("CXCP", "Failed to execute call: Camera may be closed");
                        }
                        cameraDeviceSetup = null;
                    }
                    if (cameraDeviceSetup != null) {
                        return new yf0(cameraDeviceSetup, str, zf0Var2);
                    }
                    break;
                }
                return null;
        }
    }
}
