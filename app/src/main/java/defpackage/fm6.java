package defpackage;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.util.Rational;
import android.util.Size;
import androidx.camera.camera2.compat.quirk.PreviewPixelHDRnetQuirk;
import java.util.ArrayList;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class fm6 extends em6 {
    public static fm6 d(qp7 qp7Var, Size size) {
        if (((el0) qp7Var.c(qp7.E, null)) == null) {
            e83.x((String) qp7Var.c(m87.y, qp7Var.toString()), "Implementation is missing option unpacker for ");
            return null;
        }
        fm6 fm6Var = new fm6();
        size.getClass();
        jm6 jm6Var = (jm6) qp7Var.c(qp7.C, null);
        td5 td5Var = td5.W;
        td5Var.getClass();
        int i = jm6.a().g.c;
        ArrayList arrayList = fm6Var.d;
        ArrayList arrayList2 = fm6Var.c;
        p01 p01Var = fm6Var.b;
        if (jm6Var != null) {
            q01 q01Var = jm6Var.g;
            i = q01Var.c;
            for (CameraDevice.StateCallback stateCallback : jm6Var.c) {
                if (!arrayList2.contains(stateCallback)) {
                    arrayList2.add(stateCallback);
                }
            }
            for (CameraCaptureSession.StateCallback stateCallback2 : jm6Var.d) {
                if (!arrayList.contains(stateCallback2)) {
                    arrayList.add(stateCallback2);
                }
            }
            p01Var.c(q01Var.d);
            td5Var = q01Var.b;
        }
        p01Var.getClass();
        p01Var.d = zx4.g(td5Var);
        if (qp7Var instanceof kt5) {
            Rational rational = qt5.a;
            if (((PreviewPixelHDRnetQuirk) xc2.a().b(PreviewPixelHDRnetQuirk.class)) != null && !oz3.d(qt5.a, new Rational(size.getWidth(), size.getHeight()))) {
                zx4 zx4VarE = zx4.e();
                CaptureRequest.Key key = CaptureRequest.TONEMAP_MODE;
                key.getClass();
                zx4VarE.r(n9a.c(key), 2);
                p01Var.e(new bg0(td5.d(zx4VarE)));
            }
        }
        new bg0(qp7Var);
        Object objC = qp7Var.c(bg0.Z, Integer.valueOf(i));
        objC.getClass();
        p01Var.c = ((Number) objC).intValue();
        CameraDevice.StateCallback stateCallback3 = (CameraDevice.StateCallback) qp7Var.c(bg0.a0, null);
        if (stateCallback3 != null && !arrayList2.contains(stateCallback3)) {
            arrayList2.add(stateCallback3);
        }
        CameraCaptureSession.StateCallback stateCallback4 = (CameraCaptureSession.StateCallback) qp7Var.c(bg0.b0, null);
        if (stateCallback4 != null && !arrayList.contains(stateCallback4)) {
            arrayList.add(stateCallback4);
        }
        CameraCaptureSession.CaptureCallback captureCallback = (CameraCaptureSession.CaptureCallback) qp7Var.c(bg0.c0, null);
        if (captureCallback != null) {
            bl0 bl0Var = new bl0(captureCallback);
            p01Var.d(bl0Var);
            ArrayList arrayList3 = fm6Var.e;
            if (!arrayList3.contains(bl0Var)) {
                arrayList3.add(bl0Var);
            }
        }
        int iV = qp7Var.v();
        if (iV != 0) {
            p01Var.getClass();
            if (iV != 0) {
                ((zx4) p01Var.d).r(qp7.O, Integer.valueOf(iV));
            }
        }
        int iN = qp7Var.n();
        if (iN != 0) {
            p01Var.getClass();
            if (iN != 0) {
                ((zx4) p01Var.d).r(qp7.P, Integer.valueOf(iN));
            }
        }
        zx4 zx4VarE2 = zx4.e();
        fw fwVar = bg0.f0;
        String str = (String) qp7Var.c(fwVar, null);
        if (str != null) {
            zx4VarE2.r(fwVar, str);
        }
        fw fwVar2 = bg0.d0;
        Long l = (Long) qp7Var.c(fwVar2, null);
        if (l != null) {
            zx4VarE2.r(fwVar2, Long.valueOf(l.longValue()));
        }
        p01Var.e(zx4VarE2);
        e11 e11Var = new e11(0);
        qp7Var.k(new d11(0, e11Var, qp7Var));
        p01Var.e(new i36(td5.d(e11Var.V)));
        return fm6Var;
    }

    public final void a(zl1 zl1Var) {
        this.b.e(zl1Var);
    }

    public final void b(db2 db2Var, ul2 ul2Var, int i) {
        kf1 kf1VarA = ex.a(db2Var);
        if (ul2Var == null) {
            b66.d("Null dynamicRange");
            return;
        }
        kf1VarA.Z = ul2Var;
        kf1VarA.X = Integer.valueOf(i);
        this.a.add(kf1VarA.x());
        ((HashSet) this.b.b).add(db2Var);
    }

    public final jm6 c() {
        return new jm6(new ArrayList(this.a), new ArrayList(this.c), new ArrayList(this.d), new ArrayList(this.e), this.b.f(), this.f, this.g, this.h, this.i);
    }
}
