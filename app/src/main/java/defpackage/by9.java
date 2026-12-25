package defpackage;

import android.hardware.camera2.CaptureRequest;
import android.util.Log;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class by9 {
    public static kt3 a;

    public static final int a(char c) {
        if ('0' <= c && c < ':') {
            return c - '0';
        }
        if ('a' <= c && c < 'g') {
            return c - 'W';
        }
        if ('A' <= c && c < 'G') {
            return c - '7';
        }
        throw new IllegalArgumentException("Unexpected hex digit: " + c);
    }

    public static final kt3 b() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.FavoriteBorder", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarI = j33.i(16.5f, 3.0f);
        bj5VarI.e(-1.74f, 0.0f, -3.41f, 0.81f, -4.5f, 2.09f);
        bj5VarI.d(10.91f, 3.81f, 9.24f, 3.0f, 7.5f, 3.0f);
        bj5VarI.d(4.42f, 3.0f, 2.0f, 5.42f, 2.0f, 8.5f);
        bj5VarI.e(0.0f, 3.78f, 3.4f, 6.86f, 8.55f, 11.54f);
        bj5VarI.h(12.0f, 21.35f);
        bj5VarI.i(1.45f, -1.32f);
        bj5VarI.d(18.6f, 15.36f, 22.0f, 12.28f, 22.0f, 8.5f);
        bj5VarI.d(22.0f, 5.42f, 19.58f, 3.0f, 16.5f, 3.0f);
        kq5.C(bj5VarI, 12.1f, 18.55f, -0.1f, 0.1f);
        bj5VarI.i(-0.1f, -0.1f);
        bj5VarI.d(7.14f, 14.24f, 4.0f, 11.39f, 4.0f, 8.5f);
        bj5VarI.d(4.0f, 6.5f, 5.5f, 5.0f, 7.5f, 5.0f);
        bj5VarI.e(1.54f, 0.0f, 3.04f, 0.99f, 3.57f, 2.36f);
        bj5VarI.g(1.87f);
        bj5VarI.d(13.46f, 5.99f, 14.96f, 5.0f, 16.5f, 5.0f);
        bj5VarI.e(2.0f, 0.0f, 3.5f, 1.5f, 3.5f, 3.5f);
        bj5VarI.e(0.0f, 2.89f, -3.14f, 5.74f, -7.9f, 10.05f);
        bj5VarI.c();
        jt3.a(jt3Var, bj5VarI.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }

    public static final void c(CaptureRequest.Builder builder, Object obj, Object obj2) {
        if (obj == null || !(obj instanceof CaptureRequest.Key)) {
            return;
        }
        try {
            builder.set((CaptureRequest.Key) obj, obj2);
        } catch (IllegalArgumentException e) {
            Log.w("CXCP", "Failed to set [" + ((CaptureRequest.Key) obj).getName() + ": " + obj2 + "] on CaptureRequest.Builder", e);
        }
    }

    public static final void d(CaptureRequest.Builder builder, Map map) {
        map.getClass();
        for (Map.Entry entry : map.entrySet()) {
            c(builder, entry.getKey(), entry.getValue());
        }
    }
}
