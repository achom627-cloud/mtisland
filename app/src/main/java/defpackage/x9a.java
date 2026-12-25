package defpackage;

import android.hardware.camera2.CameraAccessException;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class x9a {
    public static kt3 a;

    public static final void a(cu7 cu7Var, e26 e26Var, ic4 ic4Var) {
        e26Var.getClass();
        ic4Var.getClass();
        sa6 sa6Var = (sa6) cu7Var.c("androidx.lifecycle.savedstate.vm.tag");
        if (sa6Var == null || sa6Var.W) {
            return;
        }
        sa6Var.g(ic4Var, e26Var);
        sb4 sb4Var = ic4Var.h;
        if (sb4Var == sb4.V || sb4Var.compareTo(sb4.X) >= 0) {
            e26Var.t();
        } else {
            ic4Var.a(new t92(ic4Var, e26Var));
        }
    }

    public static int b(Exception exc) {
        if (!(exc instanceof CameraAccessException)) {
            if (exc instanceof IllegalArgumentException) {
                return 7;
            }
            if (exc instanceof SecurityException) {
                return 8;
            }
            Log.w("CXCP", "Unexpected throwable: " + exc);
            return 11;
        }
        CameraAccessException cameraAccessException = (CameraAccessException) exc;
        int reason = cameraAccessException.getReason();
        if (reason == 1) {
            return 3;
        }
        if (reason == 2) {
            return 6;
        }
        if (reason == 3) {
            return 0;
        }
        if (reason == 4) {
            return 1;
        }
        if (reason == 5) {
            return 2;
        }
        Log.w("CXCP", "Unexpected CameraAccessException: " + cameraAccessException);
        return 11;
    }

    public static final kt3 c() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.TextFields", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5Var = new bj5(0);
        bj5Var.j(2.5f, 4.0f);
        bj5Var.o(3.0f);
        bj5Var.g(5.0f);
        bj5Var.o(12.0f);
        uq1.C(bj5Var, 3.0f, 10.5f, 7.0f, 5.0f);
        bj5Var.h(15.5f, 4.0f);
        bj5Var.g(-13.0f);
        bj5Var.c();
        hi0.B(bj5Var, 21.5f, 9.0f, -9.0f, 3.0f);
        bj5Var.g(3.0f);
        bj5Var.o(7.0f);
        bj5Var.g(3.0f);
        bj5Var.o(-7.0f);
        bj5Var.g(3.0f);
        bj5Var.h(21.5f, 9.0f);
        bj5Var.c();
        jt3.a(jt3Var, bj5Var.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }
}
