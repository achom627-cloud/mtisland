package defpackage;

import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import android.util.Log;
import android.util.Range;
import androidx.camera.camera2.compat.quirk.CaptureIntentPreviewQuirk;
import androidx.camera.camera2.compat.quirk.ControlZoomRatioRangeAssertionErrorQuirk;
import androidx.camera.camera2.compat.quirk.ImageCaptureFailedForVideoSnapshotQuirk;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class bv1 {
    public final hx5 A;
    public final hx5 B;
    public final hx5 C;
    public final hx5 D;
    public final hx5 E;
    public final hx5 F;
    public final hx5 G;
    public final hx5 H;
    public final hx5 I;
    public final v2 a;
    public final e26 b;
    public final av1 c;
    public final hx5 d;
    public final hx5 e;
    public final hx5 f;
    public final hx5 g;
    public final hx5 h;
    public final hx5 i;
    public final hx5 j;
    public final hx5 k;
    public final hx5 l;
    public final hx5 m;
    public final hx5 n;
    public final hx5 o;
    public final hx5 p;
    public final hx5 q;
    public final hx5 r;
    public final hx5 s;
    public final hx5 t;
    public final hx5 u;
    public final hx5 v;
    public final hx5 w;
    public final hx5 x;
    public final hx5 y;
    public final pb2 z = new pb2();

    public bv1(av1 av1Var, v2 v2Var, e26 e26Var) {
        this.c = av1Var;
        this.a = v2Var;
        this.b = e26Var;
        this.d = hi0.g(av1Var, this, 4);
        this.e = hi0.g(av1Var, this, 3);
        this.f = hi0.g(av1Var, this, 2);
        this.g = hi0.g(av1Var, this, 9);
        this.h = hi0.g(av1Var, this, 10);
        this.i = hi0.g(av1Var, this, 8);
        this.j = hi0.g(av1Var, this, 7);
        this.k = hi0.g(av1Var, this, 11);
        this.l = hi0.g(av1Var, this, 6);
        this.m = hi0.g(av1Var, this, 12);
        this.n = hi0.g(av1Var, this, 5);
        this.o = hi0.g(av1Var, this, 14);
        this.p = hi0.g(av1Var, this, 13);
        this.q = hi0.g(av1Var, this, 16);
        this.r = hi0.g(av1Var, this, 15);
        this.s = hi0.g(av1Var, this, 17);
        this.t = hi0.g(av1Var, this, 18);
        this.u = hi0.g(av1Var, this, 19);
        this.v = hi0.g(av1Var, this, 20);
        this.w = hi0.g(av1Var, this, 22);
        this.x = hi0.g(av1Var, this, 21);
        this.y = hi0.g(av1Var, this, 23);
        this.A = hi0.g(av1Var, this, 25);
        this.B = hi0.g(av1Var, this, 26);
        this.C = hi0.g(av1Var, this, 28);
        this.D = hi0.g(av1Var, this, 27);
        this.E = hi0.g(av1Var, this, 29);
        this.F = hi0.g(av1Var, this, 24);
        this.G = hi0.g(av1Var, this, 30);
        this.H = hi0.g(av1Var, this, 1);
        this.I = hi0.g(av1Var, this, 31);
        pb2.a(this.z, ng2.a(new vu1(0, av1Var, this, 2)));
    }

    public final y87 a() {
        tj0 tj0Var = (tj0) this.j.get();
        tj0Var.getClass();
        cz5 cz5VarA = tj0Var.a();
        cz5VarA.getClass();
        ArrayList arrayListC = cz5VarA.c(CaptureIntentPreviewQuirk.class);
        int size = arrayListC.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListC.get(i);
            i++;
            if (((CaptureIntentPreviewQuirk) obj).a()) {
                return new h33(cz5VarA);
            }
        }
        if (!cz5VarA.a(ImageCaptureFailedForVideoSnapshotQuirk.class)) {
            return cn2.a0;
        }
        return new h33(cz5VarA);
    }

    public final a18 b() {
        Range range;
        Float f;
        bj0 bj0Var = (bj0) this.e.get();
        bj0Var.getClass();
        vi0 vi0Var = bj0Var.b;
        int i = 5;
        if ("robolectric".equals(Build.FINGERPRINT)) {
            List<CameraCharacteristics.Key> list = r35.U;
            if (list == null || !list.isEmpty()) {
                for (CameraCharacteristics.Key key : list) {
                    if (cba.f("CXCP", 5)) {
                        Log.w("CXCP", "Failed to read " + key + " for zoom features.");
                    }
                    key.getClass();
                    if (((if0) vi0Var).c(key) == null) {
                        return new r35();
                    }
                }
            }
        } else {
            Float fValueOf = Float.valueOf(1.0f);
            vi0Var.getClass();
            try {
                CameraCharacteristics.Key key2 = CameraCharacteristics.CONTROL_ZOOM_RATIO_RANGE;
                key2.getClass();
                Range range2 = (Range) ((if0) vi0Var).c(key2);
                if (range2 == null) {
                    if (cba.f("CXCP", 5)) {
                        Log.w("CXCP", "Failed to read CONTROL_ZOOM_RATIO_RANGE for " + ((Object) ii0.b(((if0) vi0Var).U)) + '!');
                    }
                    range = new Range(fValueOf, fValueOf);
                } else {
                    Object lower = range2.getLower();
                    lower.getClass();
                    float fFloatValue = ((Number) lower).floatValue();
                    if (Math.abs(fFloatValue) >= ((double) Math.ulp(Math.abs(fFloatValue))) * 2.0d && ((Number) range2.getLower()).floatValue() >= 0.0f) {
                        f = (Float) range2.getLower();
                    } else {
                        if (cba.f("CXCP", 5)) {
                            Log.w("CXCP", "Invalid lower zoom range detected: " + range2.getLower());
                        }
                        f = fValueOf;
                    }
                    Object upper = range2.getUpper();
                    upper.getClass();
                    float fFloatValue2 = ((Number) upper).floatValue();
                    if (Math.abs(fFloatValue2) >= ((double) Math.ulp(Math.abs(fFloatValue2))) * 2.0d && ((Number) range2.getUpper()).floatValue() >= 0.0f) {
                        fValueOf = (Float) range2.getUpper();
                    } else if (cba.f("CXCP", 5)) {
                        Log.w("CXCP", "Invalid upper zoom range detected: " + range2.getUpper());
                    }
                    range = new Range(f, fValueOf);
                }
            } catch (AssertionError e) {
                if (xc2.a().b(ControlZoomRatioRangeAssertionErrorQuirk.class) != null) {
                    if (cba.f("CXCP", 3)) {
                        Log.d("CXCP", "Device is known to throw an exception while retrieving the value for CameraCharacteristics.CONTROL_ZOOM_RATIO_RANGE. CONTROL_ZOOM_RATIO_RANGE is not supported. [Manufacturer: " + Build.MANUFACTURER + ", Model: " + Build.MODEL + ", API Level: " + Build.VERSION.SDK_INT + "].");
                    }
                } else if (cba.f("CXCP", 6)) {
                    Log.e("CXCP", "Exception thrown while retrieving the value for CameraCharacteristics.CONTROL_ZOOM_RATIO_RANGE on devices not known to throw exceptions during this operation. Please file an issue at https://issuetracker.google.com/issues/new?component=618491&template=1257717 with this error message [Manufacturer: " + Build.MANUFACTURER + ", Model: " + Build.MODEL + ", API Level: " + Build.VERSION.SDK_INT + "]. CONTROL_ZOOM_RATIO_RANGE is not available.", e);
                }
                if (cba.f("CXCP", 5)) {
                    Log.w("CXCP", "AssertionError: failed to get CameraCharacteristics.CONTROL_ZOOM_RATIO_RANGE", e);
                }
                range = null;
            }
            if (range != null) {
                return new fw3(i, bj0Var, range);
            }
        }
        return new ds1(bj0Var);
    }
}
