package defpackage;

import android.hardware.camera2.CaptureRequest;
import androidx.camera.camera2.compat.quirk.ImageCapturePixelHDRPlusQuirk;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class fl0 extends dl0 {
    public static final fl0 b = new fl0();

    @Override // defpackage.dl0
    public final void a(qp7 qp7Var, p01 p01Var) {
        qp7Var.getClass();
        super.a(qp7Var, p01Var);
        if (!(qp7Var instanceof fs3)) {
            ev2.o("config is not ImageCaptureConfig");
            return;
        }
        zx4 zx4VarE = zx4.e();
        fs3 fs3Var = (fs3) qp7Var;
        if (((ImageCapturePixelHDRPlusQuirk) xc2.a().b(ImageCapturePixelHDRPlusQuirk.class)) != null) {
            fw fwVar = fs3.V;
            if (fs3Var.a(fwVar)) {
                int iIntValue = ((Integer) fs3Var.h(fwVar)).intValue();
                if (iIntValue == 0) {
                    CaptureRequest.Key key = CaptureRequest.CONTROL_ENABLE_ZSL;
                    key.getClass();
                    zx4VarE.r(n9a.c(key), Boolean.TRUE);
                } else if (iIntValue == 1) {
                    CaptureRequest.Key key2 = CaptureRequest.CONTROL_ENABLE_ZSL;
                    key2.getClass();
                    zx4VarE.r(n9a.c(key2), Boolean.FALSE);
                }
            }
        }
        p01Var.e(new bg0(td5.d(zx4VarE)));
    }
}
