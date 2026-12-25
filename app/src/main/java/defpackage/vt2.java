package defpackage;

import android.hardware.camera2.CaptureRequest;
import android.util.Range;
import android.util.Rational;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class vt2 implements wo7 {
    public final xt2 a;
    public yt2 b;
    public bp7 c;

    public vt2(xt2 xt2Var) {
        xt2Var.getClass();
        this.a = xt2Var;
        this.b = new yt2(xt2Var.d, 0, xt2Var.c, xt2Var.e);
    }

    public final ei1 a(boolean z) {
        xt2 xt2Var = this.a;
        boolean z2 = xt2Var.d;
        Range range = xt2Var.c;
        if (!z2) {
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException("ExposureCompensation is not supported");
            ei1 ei1Var = new ei1();
            ei1Var.y0(illegalArgumentException);
            return ei1Var;
        }
        if (!range.contains(0)) {
            IllegalArgumentException illegalArgumentException2 = new IllegalArgumentException("Requested ExposureCompensation 0 is not within valid range [" + range.getUpper() + " .. " + range.getLower() + ']');
            ei1 ei1Var2 = new ei1();
            ei1Var2.y0(illegalArgumentException2);
            return ei1Var2;
        }
        bp7 bp7Var = this.c;
        if (bp7Var == null) {
            k30 k30Var = new k30("Camera is not active.");
            ei1 ei1Var3 = xt2Var.f;
            if (ei1Var3 != null) {
                ei1Var3.y0(k30Var);
            }
            ei1 ei1Var4 = new ei1();
            ei1Var4.y0(k30Var);
            return ei1Var4;
        }
        yt2 yt2Var = this.b;
        boolean z3 = yt2Var.a;
        Range range2 = yt2Var.c;
        Rational rational = yt2Var.d;
        range2.getClass();
        rational.getClass();
        this.b = new yt2(z3, 0, range2, rational);
        yh1 yh1Var = xt2Var.b;
        ei1 ei1Var5 = new ei1();
        ei1 ei1Var6 = xt2Var.f;
        if (ei1Var6 != null) {
            if (z) {
                uq1.v("Cancelled by another setExposureCompensationIndex()", ei1Var6);
            } else {
                c69.d(ei1Var5, ei1Var6);
            }
        }
        xt2Var.f = ei1Var5;
        wt2 wt2Var = xt2Var.g;
        if (wt2Var != null) {
            yh1Var.b(wt2Var);
            xt2Var.g = null;
        }
        Map mapSingletonMap = Collections.singletonMap(CaptureRequest.CONTROL_AE_EXPOSURE_COMPENSATION, 0);
        mapSingletonMap.getClass();
        bp7Var.d(mapSingletonMap, zo7.b);
        wt2 wt2Var2 = new wt2(ei1Var5);
        yh1Var.a(wt2Var2, xt2Var.a.d);
        ei1Var5.b0(new s61(19, xt2Var, wt2Var2));
        xt2Var.g = wt2Var2;
        return ei1Var5;
    }

    @Override // defpackage.wo7
    public final void b(bp7 bp7Var) {
        this.c = bp7Var;
        a(false);
    }

    @Override // defpackage.wo7
    public final void reset() {
        yt2 yt2Var = this.b;
        boolean z = yt2Var.a;
        Range range = yt2Var.c;
        Rational rational = yt2Var.d;
        range.getClass();
        rational.getClass();
        this.b = new yt2(z, 0, range, rational);
        a(true);
    }
}
