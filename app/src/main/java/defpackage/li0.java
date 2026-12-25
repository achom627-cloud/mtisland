package defpackage;

import android.graphics.Rect;
import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import android.util.Log;
import android.util.Size;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class li0 implements mi0, vn7 {
    public final bj0 U;
    public final v2 V;
    public final bk0 W;
    public final pg0 X;
    public final tj0 Y;
    public final n17 Z;
    public final g77 a0;
    public final g77 b0;

    public li0(bj0 bj0Var, v2 v2Var, bk0 bk0Var, hh0 hh0Var, pg0 pg0Var, k43 k43Var, tj0 tj0Var, yr2 yr2Var, n17 n17Var, mz3 mz3Var, e26 e26Var) {
        String str;
        bj0Var.getClass();
        v2Var.getClass();
        bk0Var.getClass();
        hh0Var.getClass();
        pg0Var.getClass();
        k43Var.getClass();
        tj0Var.getClass();
        yr2Var.getClass();
        n17Var.getClass();
        mz3Var.getClass();
        e26Var.getClass();
        this.U = bj0Var;
        this.V = v2Var;
        this.W = bk0Var;
        this.X = pg0Var;
        this.Y = tj0Var;
        this.Z = n17Var;
        vi0 vi0Var = bj0Var.b;
        CameraCharacteristics.Key key = CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL;
        key.getClass();
        if0 if0Var = (if0) vi0Var;
        if0Var.getClass();
        Object objC = if0Var.c(key);
        Integer num = (Integer) (objC != null ? objC : -1);
        final int i = 1;
        if (num.intValue() == 2) {
            str = "INFO_SUPPORTED_HARDWARE_LEVEL_LEGACY";
        } else if (num.intValue() == 4) {
            str = "INFO_SUPPORTED_HARDWARE_LEVEL_EXTERNAL";
        } else if (num.intValue() == 0) {
            str = "INFO_SUPPORTED_HARDWARE_LEVEL_LIMITED";
        } else if (num.intValue() == 1) {
            str = "INFO_SUPPORTED_HARDWARE_LEVEL_FULL";
        } else if (num.intValue() == 3) {
            str = "INFO_SUPPORTED_HARDWARE_LEVEL_3";
        } else {
            str = "Unknown value: " + num;
        }
        if (cba.f("CXCP", 4)) {
            Log.i("CXCP", "Device Level: ".concat(str));
        }
        final int i2 = 0;
        this.a0 = new g77(new x83(this) { // from class: ki0
            public final /* synthetic */ li0 V;

            {
                this.V = this;
            }

            @Override // defpackage.x83
            public final Object c() {
                int i3 = i2;
                li0 li0Var = this.V;
                switch (i3) {
                    case 0:
                        ui0 ui0Var = vi0.f;
                        vi0 vi0Var2 = li0Var.U.b;
                        ui0Var.getClass();
                        return Boolean.valueOf(ui0.c(vi0Var2));
                    default:
                        bj0 bj0Var2 = li0Var.U;
                        bj0Var2.getClass();
                        gf0 gf0Var = new gf0();
                        String str2 = bj0Var2.a.b;
                        return gf0Var;
                }
            }
        });
        this.b0 = new g77(new x83(this) { // from class: ki0
            public final /* synthetic */ li0 V;

            {
                this.V = this;
            }

            @Override // defpackage.x83
            public final Object c() {
                int i3 = i;
                li0 li0Var = this.V;
                switch (i3) {
                    case 0:
                        ui0 ui0Var = vi0.f;
                        vi0 vi0Var2 = li0Var.U.b;
                        ui0Var.getClass();
                        return Boolean.valueOf(ui0.c(vi0Var2));
                    default:
                        bj0 bj0Var2 = li0Var.U;
                        bj0Var2.getClass();
                        gf0 gf0Var = new gf0();
                        String str2 = bj0Var2.a.b;
                        return gf0Var;
                }
            }
        });
    }

    @Override // defpackage.mi0
    public final Set D() {
        Integer[] numArrZ = this.Z.c.z();
        return numArrZ != null ? bt.K(numArrZ) : qr2.U;
    }

    @Override // defpackage.mi0
    public final boolean H() {
        ui0 ui0Var = vi0.f;
        vi0 vi0Var = this.U.b;
        ui0Var.getClass();
        return ui0.b(vi0Var);
    }

    @Override // defpackage.mi0
    public final void J(qg0 qg0Var) {
        qg0Var.getClass();
        pg0 pg0Var = this.X;
        pg0Var.getClass();
        synchronized (pg0Var.U) {
            pg0Var.U.remove(qg0Var);
            pg0Var.W = xl4.j(pg0Var.U);
        }
    }

    @Override // defpackage.mi0
    public final pe4 c() {
        return this.W.c;
    }

    @Override // defpackage.mi0
    public final int d() {
        return k(0);
    }

    @Override // defpackage.mi0
    public final int e() {
        vi0 vi0Var = this.U.b;
        CameraCharacteristics.Key key = CameraCharacteristics.LENS_FACING;
        key.getClass();
        Object objC = ((if0) vi0Var).c(key);
        objC.getClass();
        int iIntValue = ((Number) objC).intValue();
        if (iIntValue == 0) {
            return 0;
        }
        int i = 1;
        if (iIntValue != 1) {
            i = 2;
            if (iIntValue != 2) {
                if (!cba.f("CXCP", 5)) {
                    return -1;
                }
                Log.w("CXCP", "Unrecognized lens facing: " + iIntValue + '!');
                return -1;
            }
        }
        return i;
    }

    @Override // defpackage.mi0
    public final boolean f() {
        vi0 vi0Var = this.U.b;
        CameraCharacteristics.Key key = CameraCharacteristics.CONTROL_AVAILABLE_VIDEO_STABILIZATION_MODES;
        key.getClass();
        int[] iArr = (int[]) ((if0) vi0Var).c(key);
        return iArr != null && bt.e(iArr, 1);
    }

    @Override // defpackage.mi0
    public final String i() {
        return this.V.b;
    }

    @Override // defpackage.mi0
    public final String j() {
        return ((Boolean) this.a0.getValue()).booleanValue() ? "androidx.camera.camera2.legacy" : "androidx.camera.camera2";
    }

    @Override // defpackage.mi0
    public final int k(int i) {
        vi0 vi0Var = this.U.b;
        CameraCharacteristics.Key key = CameraCharacteristics.SENSOR_ORIENTATION;
        key.getClass();
        Object objC = ((if0) vi0Var).c(key);
        objC.getClass();
        return caa.b(caa.d(i), ((Number) objC).intValue(), 1 == e());
    }

    @Override // defpackage.mi0
    public final Object l() {
        Object objR = ((if0) this.U.b).r(m26.a(CameraCharacteristics.class));
        objR.getClass();
        return (CameraCharacteristics) objR;
    }

    @Override // defpackage.vn7
    public final Object r(pb1 pb1Var) {
        if (pb1Var.equals(m26.a(gf0.class))) {
            gf0 gf0Var = (gf0) this.b0.getValue();
            gf0Var.getClass();
            return gf0Var;
        }
        boolean zEquals = pb1Var.equals(m26.a(bj0.class));
        bj0 bj0Var = this.U;
        if (zEquals) {
            bj0Var.getClass();
            return bj0Var;
        }
        if (!pb1Var.equals(m26.a(vi0.class))) {
            return ((if0) bj0Var.b).r(pb1Var);
        }
        vi0 vi0Var = bj0Var.b;
        vi0Var.getClass();
        return vi0Var;
    }

    @Override // defpackage.mi0
    public final void s(Executor executor, tt5 tt5Var) {
        executor.getClass();
        this.X.a(tt5Var, executor);
    }

    @Override // defpackage.mi0
    public final cz5 t() {
        return this.Y.a();
    }

    public final String toString() {
        return "CameraInfoAdapter<" + this.V + ".cameraId>";
    }

    @Override // defpackage.mi0
    public final List u(int i) {
        Size[] sizeArrA = this.Z.a(i);
        return sizeArrA != null ? bt.I(sizeArrA) : kr2.U;
    }

    @Override // defpackage.mi0
    public final Rect w() {
        vi0 vi0Var = this.U.b;
        CameraCharacteristics.Key key = CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE;
        key.getClass();
        Rect rect = (Rect) ((if0) vi0Var).c(key);
        if ("robolectric".equals(Build.FINGERPRINT) && rect == null) {
            return new Rect(0, 0, 4000, 3000);
        }
        rect.getClass();
        return rect;
    }

    @Override // defpackage.mi0
    public final Set x() {
        vi0 vi0Var = this.U.b;
        CameraCharacteristics.Key key = CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES;
        key.getClass();
        int[] iArr = (int[]) ((if0) vi0Var).c(key);
        return iArr != null ? bt.J(iArr) : qr2.U;
    }
}
