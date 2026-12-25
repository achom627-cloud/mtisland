package defpackage;

import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import android.util.Log;
import androidx.camera.camera2.compat.quirk.FlashAvailabilityBufferUnderflowQuirk;
import java.nio.BufferUnderflowException;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class xy9 {
    public static kt3 a;
    public static kt3 b;

    public static final kt3 a() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.AccessTime", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarI = j33.i(11.99f, 2.0f);
        bj5VarI.d(6.47f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
        bj5VarI.m(4.47f, 10.0f, 9.99f, 10.0f);
        bj5VarI.d(17.52f, 22.0f, 22.0f, 17.52f, 22.0f, 12.0f);
        bj5VarI.l(17.52f, 2.0f, 11.99f, 2.0f);
        bj5VarI.c();
        bj5VarI.j(12.0f, 20.0f);
        bj5VarI.e(-4.42f, 0.0f, -8.0f, -3.58f, -8.0f, -8.0f);
        bj5VarI.m(3.58f, -8.0f, 8.0f, -8.0f);
        bj5VarI.m(8.0f, 3.58f, 8.0f, 8.0f);
        bj5VarI.m(-3.58f, 8.0f, -8.0f, 8.0f);
        hi0.y(bj5VarI, 12.5f, 7.0f, 11.0f, 7.0f);
        bj5VarI.o(6.0f);
        bj5VarI.i(5.25f, 3.15f);
        j33.t(bj5VarI, 0.75f, -1.23f, -4.5f, -2.67f);
        jt3.a(jt3Var, bj5VarI.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }

    public static final kt3 b() {
        kt3 kt3Var = b;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.RuleFolder", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5Var = new bj5(0);
        bj5Var.j(20.0f, 6.0f);
        bj5Var.g(-8.0f);
        bj5Var.i(-1.41f, -1.41f);
        bj5Var.d(10.21f, 4.21f, 9.7f, 4.0f, 9.17f, 4.0f);
        bj5Var.f(4.0f);
        bj5Var.d(2.9f, 4.0f, 2.01f, 4.9f, 2.01f, 6.0f);
        bj5Var.h(2.0f, 18.0f);
        bj5Var.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        bj5Var.g(16.0f);
        bj5Var.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        bj5Var.n(8.0f);
        bj5Var.d(22.0f, 6.9f, 21.1f, 6.0f, 20.0f, 6.0f);
        kq5.C(bj5Var, 7.12f, 15.29f, -1.41f, -1.41f);
        bj5Var.e(-0.39f, -0.39f, -0.39f, -1.02f, 0.0f, -1.41f);
        bj5Var.i(0.0f, 0.0f);
        bj5Var.e(0.39f, -0.39f, 1.02f, -0.39f, 1.41f, 0.0f);
        bj5Var.i(0.71f, 0.71f);
        bj5Var.i(2.83f, -2.83f);
        bj5Var.e(0.39f, -0.39f, 1.02f, -0.39f, 1.41f, 0.0f);
        bj5Var.i(0.0f, 0.0f);
        bj5Var.e(0.39f, 0.39f, 0.39f, 1.02f, 0.0f, 1.41f);
        bj5Var.i(-3.54f, 3.54f);
        bj5Var.d(8.14f, 15.68f, 7.51f, 15.68f, 7.12f, 15.29f);
        kq5.C(bj5Var, 17.41f, 13.0f, 0.88f, 0.88f);
        bj5Var.e(0.39f, 0.39f, 0.39f, 1.02f, 0.0f, 1.41f);
        bj5Var.i(0.0f, 0.0f);
        bj5Var.e(-0.39f, 0.39f, -1.02f, 0.39f, -1.41f, 0.0f);
        bj5Var.h(16.0f, 14.41f);
        bj5Var.i(-0.88f, 0.88f);
        bj5Var.e(-0.39f, 0.39f, -1.02f, 0.39f, -1.41f, 0.0f);
        bj5Var.i(0.0f, 0.0f);
        bj5Var.e(-0.39f, -0.39f, -0.39f, -1.02f, 0.0f, -1.41f);
        bj5Var.h(14.59f, 13.0f);
        bj5Var.i(-0.88f, -0.88f);
        bj5Var.e(-0.39f, -0.39f, -0.39f, -1.02f, 0.0f, -1.41f);
        bj5Var.i(0.0f, 0.0f);
        bj5Var.e(0.39f, -0.39f, 1.02f, -0.39f, 1.41f, 0.0f);
        bj5Var.h(16.0f, 11.59f);
        bj5Var.i(0.88f, -0.88f);
        bj5Var.e(0.39f, -0.39f, 1.02f, -0.39f, 1.41f, 0.0f);
        bj5Var.i(0.0f, 0.0f);
        bj5Var.e(0.39f, 0.39f, 0.39f, 1.02f, 0.0f, 1.41f);
        bj5Var.h(17.41f, 13.0f);
        bj5Var.c();
        jt3.a(jt3Var, bj5Var.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        b = kt3VarB;
        return kt3VarB;
    }

    public static boolean c(bj0 bj0Var) {
        Boolean bool;
        bj0Var.getClass();
        try {
            vi0 vi0Var = bj0Var.b;
            CameraCharacteristics.Key key = CameraCharacteristics.FLASH_INFO_AVAILABLE;
            key.getClass();
            bool = (Boolean) ((if0) vi0Var).c(key);
        } catch (BufferUnderflowException e) {
            if (xc2.a().b(FlashAvailabilityBufferUnderflowQuirk.class) != null) {
                if (cba.f("CXCP", 3)) {
                    Log.d("CXCP", "Device is known to throw an exception while checking flash availability. Flash is not available. [Manufacturer: " + Build.MANUFACTURER + ", Model: " + Build.MODEL + ", API Level: " + Build.VERSION.SDK_INT + "].");
                }
            } else if (cba.f("CXCP", 6)) {
                Log.e("CXCP", "Exception thrown while checking for flash availability on device not known to throw exceptions during this check. Please file an issue at https://issuetracker.google.com/issues/new?component=618491&template=1257717 with this error message [Manufacturer: " + Build.MANUFACTURER + ", Model: " + Build.MODEL + ", API Level: " + Build.VERSION.SDK_INT + "]. Flash is not available.", e);
            }
            bool = Boolean.FALSE;
        }
        if (bool == null && cba.f("CXCP", 5)) {
            Log.w("CXCP", "Characteristics did not contain key FLASH_INFO_AVAILABLE. Flash is not available.");
        }
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }
}
