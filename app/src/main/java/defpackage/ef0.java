package defpackage;

import android.os.Build;
import android.os.Trace;
import android.util.Log;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ef0 implements x83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ ff0 V;

    public /* synthetic */ ef0(ff0 ff0Var, int i) {
        this.U = i;
        this.V = ff0Var;
    }

    @Override // defpackage.x83
    public final Object c() {
        Set setR0;
        Set setR1;
        int i = this.U;
        qr2 qr2Var = qr2.U;
        boolean z = false;
        ff0 ff0Var = this.V;
        switch (i) {
            case 0:
                String str = ((Object) ii0.b(ff0Var.U)) + "#availableCaptureRequestKeys";
                try {
                    try {
                        Trace.beginSection(str);
                        if (Build.VERSION.SDK_INT >= 33) {
                            Set availableCaptureRequestKeys = ff0Var.W.getAvailableCaptureRequestKeys(ff0Var.V);
                            availableCaptureRequestKeys.getClass();
                            setR0 = df1.r0(availableCaptureRequestKeys);
                            break;
                        } else {
                            setR0 = qr2Var;
                        }
                        return setR0;
                    } catch (Throwable th) {
                        Log.w("CXCP", "Failed to get " + str + "! Caching {} and ignoring exception.", th);
                        return qr2Var;
                    }
                } finally {
                    Trace.endSection();
                }
            case 1:
                String str2 = ((Object) ii0.b(ff0Var.U)) + "#availableCaptureResultKeys";
                try {
                    try {
                        Trace.beginSection(str2);
                        if (Build.VERSION.SDK_INT >= 33) {
                            Set availableCaptureResultKeys = ff0Var.W.getAvailableCaptureResultKeys(ff0Var.V);
                            availableCaptureResultKeys.getClass();
                            setR1 = df1.r0(availableCaptureResultKeys);
                            break;
                        } else {
                            setR1 = qr2Var;
                        }
                        return setR1;
                    } catch (Throwable th2) {
                        Log.w("CXCP", "Failed to get " + str2 + "! Caching {} and ignoring exception.", th2);
                        return qr2Var;
                    }
                } finally {
                    Trace.endSection();
                }
            case 2:
                String str3 = ((Object) ii0.b(ff0Var.U)) + "#isPostviewSupported";
                try {
                    try {
                        Trace.beginSection(str3);
                        boolean zIsPostviewAvailable = Build.VERSION.SDK_INT >= 34 ? ff0Var.W.isPostviewAvailable(ff0Var.V) : false;
                        Trace.endSection();
                        z = zIsPostviewAvailable;
                        break;
                    } catch (Throwable th3) {
                        Log.w("CXCP", "Failed to get " + str3 + "! Caching false and ignoring exception.", th3);
                    }
                    return Boolean.valueOf(z);
                } catch (Throwable th4) {
                    Trace.endSection();
                    throw th4;
                }
            default:
                String str4 = ((Object) ii0.b(ff0Var.U)) + "#isCaptureProgressSupported";
                try {
                    try {
                        Trace.beginSection(str4);
                        boolean zIsCaptureProcessProgressAvailable = Build.VERSION.SDK_INT >= 34 ? ff0Var.W.isCaptureProcessProgressAvailable(ff0Var.V) : false;
                        Trace.endSection();
                        z = zIsCaptureProcessProgressAvailable;
                        break;
                    } catch (Throwable th5) {
                        Log.w("CXCP", "Failed to get " + str4 + "! Caching false and ignoring exception.", th5);
                    }
                    return Boolean.valueOf(z);
                } catch (Throwable th6) {
                    Trace.endSection();
                    throw th6;
                }
        }
    }
}
