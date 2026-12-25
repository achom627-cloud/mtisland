package defpackage;

import android.content.Context;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.params.OutputConfiguration;
import android.hardware.camera2.params.SessionConfiguration;
import android.os.Build;
import android.util.Log;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class re0 {
    public final he7 a;
    public final wf0 b;
    public final cg0 c;
    public final yx5 d;
    public final i86 e;
    public final Object f;
    public final LinkedHashSet g;

    public re0(he7 he7Var, wf0 wf0Var, cg0 cg0Var, yx5 yx5Var, i86 i86Var, Context context) {
        he7Var.getClass();
        wf0Var.getClass();
        cg0Var.getClass();
        yx5Var.getClass();
        this.a = he7Var;
        this.b = wf0Var;
        this.c = cg0Var;
        this.d = yx5Var;
        this.e = i86Var;
        this.f = new Object();
        this.g = new LinkedHashSet();
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:101:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:106:0x0202  */
    /* JADX WARN: Code duplicated, block: B:107:0x020e  */
    /* JADX WARN: Code duplicated, block: B:109:0x0211  */
    /* JADX WARN: Code duplicated, block: B:111:0x021b  */
    /* JADX WARN: Code duplicated, block: B:116:0x01ef A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:118:0x01d1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x012e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:93:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:95:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:98:0x01d7  */
    public final Object a(uh0 uh0Var, sp1 sp1Var) throws Exception {
        qe0 qe0Var;
        SessionConfiguration sessionConfigurationH;
        uh0 uh0Var2;
        t8 t8Var;
        OutputConfiguration outputConfiguration;
        yf0 yf0Var;
        CaptureRequest.Builder builderCreateCaptureRequest;
        Integer num;
        Object key;
        Object value;
        CaptureRequest.Key key2;
        int i;
        uh0 uh0Var3 = uh0Var;
        if (sp1Var instanceof qe0) {
            qe0Var = (qe0) sp1Var;
            int i2 = qe0Var.c0;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                qe0Var.c0 = i2 - Integer.MIN_VALUE;
            } else {
                qe0Var = new qe0(this, sp1Var);
            }
        } else {
            qe0Var = new qe0(this, sp1Var);
        }
        Object objB = qe0Var.a0;
        int i3 = qe0Var.c0;
        wf0 wf0Var = this.b;
        hr1 hr1Var = hr1.U;
        if (i3 == 0) {
            fy9.e(objB);
            if (Build.VERSION.SDK_INT < 35) {
                return new cm1(0);
            }
            String str = uh0Var3.a;
            qe0Var.X = uh0Var3;
            qe0Var.c0 = 1;
            objB = wf0Var.b(str, qe0Var);
            if (objB != hr1Var) {
            }
            return hr1Var;
        }
        if (i3 == 1) {
            uh0Var3 = qe0Var.X;
            fy9.e(objB);
        } else {
            if (i3 != 2) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            SessionConfiguration sessionConfiguration = qe0Var.Z;
            t8Var = qe0Var.Y;
            uh0Var2 = qe0Var.X;
            fy9.e(objB);
            sessionConfigurationH = sessionConfiguration;
        }
        yf0Var = (yf0) objB;
        if (yf0Var != null) {
            int i4 = uh0Var2.f;
            String str2 = yf0Var.b;
            zf0 zf0Var = yf0Var.c;
            try {
                builderCreateCaptureRequest = yf0Var.a.createCaptureRequest(i4);
            } catch (Exception e) {
                if (e instanceof CameraAccessException) {
                    Log.w("CXCP", "Failed to execute call: Camera encountered an error: " + e.getMessage());
                    CameraAccessException cameraAccessException = (CameraAccessException) e;
                    int reason = cameraAccessException.getReason();
                    boolean z = true;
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
                        z = true;
                    } else {
                        i = 3;
                    }
                    zf0Var.a(i, str2, z);
                } else if ((e instanceof IllegalArgumentException) || (e instanceof SecurityException) || (e instanceof UnsupportedOperationException) || (e instanceof NullPointerException)) {
                    Log.w("CXCP", "Failed to execute call: Unexpected exception: " + e.getMessage());
                    zf0Var.a(9, str2, false);
                } else {
                    if (!(e instanceof IllegalStateException)) {
                        throw e;
                    }
                    Log.d("CXCP", "Failed to execute call: Camera may be closed");
                }
                builderCreateCaptureRequest = null;
            }
        } else {
            builderCreateCaptureRequest = null;
        }
        if (builderCreateCaptureRequest != null) {
            for (Map.Entry entry : uh0Var2.g.entrySet()) {
                key = entry.getKey();
                value = entry.getValue();
                if (key instanceof CaptureRequest.Key) {
                    key2 = (CaptureRequest.Key) key;
                } else {
                    key2 = null;
                }
                if (key2 != null) {
                    builderCreateCaptureRequest.set(key2, value);
                }
            }
            CaptureRequest captureRequestBuild = builderCreateCaptureRequest.build();
            captureRequestBuild.getClass();
            sessionConfigurationH.getClass();
            sessionConfigurationH.setSessionParameters(captureRequestBuild);
        }
        if (t8Var != null) {
            num = new Integer(t8Var.a(sessionConfigurationH).U);
        } else {
            num = null;
        }
        return num != null ? new cm1(num.intValue()) : new cm1(0);
        t8 t8Var2 = (t8) objB;
        int i5 = uh0Var3.h;
        String str3 = uh0Var3.a;
        if (i5 == 0) {
            i5 = 0;
        } else if (i5 == 1) {
            i5 = 1;
        } else if (i5 == 2) {
            Log.i("CXCP", "Unsupported session mode: " + ((Object) y9a.d(uh0Var3.h)));
            return new cm1(0);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = uh0Var3.b.iterator();
        while (it.hasNext()) {
            for (re5 re5Var : ((rk0) it.next()).a) {
                int i6 = re5Var.b;
                String str4 = re5Var.c;
                pf pfVarD = ro3.d(null, Integer.valueOf(i6), fa6.c0, re5Var.d, re5Var.e, re5Var.f, re5Var.h, re5Var.a, false, 0, !(str4 == null ? false : str4.equals(str3)) ? str4 : null, 1536);
                if (pfVarD != null && (outputConfiguration = (OutputConfiguration) pfVarD.r(m26.a(OutputConfiguration.class))) != null) {
                    linkedHashSet.add(outputConfiguration);
                }
            }
        }
        sessionConfigurationH = zm.h(i5, df1.m0(linkedHashSet));
        qe0Var.X = uh0Var3;
        qe0Var.Y = t8Var2;
        qe0Var.Z = sessionConfigurationH;
        qe0Var.c0 = 2;
        Object objC = wf0Var.c(str3, qe0Var);
        if (objC != hr1Var) {
            uh0Var2 = uh0Var3;
            t8Var = t8Var2;
            objB = objC;
            yf0Var = (yf0) objB;
            if (yf0Var != null) {
                int i7 = uh0Var2.f;
                String str5 = yf0Var.b;
                zf0 zf0Var2 = yf0Var.c;
                builderCreateCaptureRequest = yf0Var.a.createCaptureRequest(i7);
            } else {
                builderCreateCaptureRequest = null;
            }
            if (builderCreateCaptureRequest != null) {
                while (r2.hasNext()) {
                    key = entry.getKey();
                    value = entry.getValue();
                    if (key instanceof CaptureRequest.Key) {
                        key2 = (CaptureRequest.Key) key;
                    } else {
                        key2 = null;
                    }
                    if (key2 != null) {
                        builderCreateCaptureRequest.set(key2, value);
                    }
                }
                CaptureRequest captureRequestBuild2 = builderCreateCaptureRequest.build();
                captureRequestBuild2.getClass();
                sessionConfigurationH.getClass();
                sessionConfigurationH.setSessionParameters(captureRequestBuild2);
            }
            if (t8Var != null) {
                num = new Integer(t8Var.a(sessionConfigurationH).U);
            } else {
                num = null;
            }
            if (num != null) {
            }
        }
        return hr1Var;
    }
}
