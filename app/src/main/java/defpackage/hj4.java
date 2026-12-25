package defpackage;

import android.hardware.camera2.CameraCharacteristics;
import android.util.Log;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class hj4 implements wo7 {
    public final pz6 a;
    public final cq7 b;
    public bp7 c;
    public final boolean d;
    public boolean e;
    public final ox4 f;
    public final AtomicInteger g;
    public ei1 h;
    public eb2 i;

    public hj4(vi0 vi0Var, pz6 pz6Var, cq7 cq7Var, yh1 yh1Var) {
        pz6Var.getClass();
        cq7Var.getClass();
        yh1Var.getClass();
        this.a = pz6Var;
        this.b = cq7Var;
        boolean z = false;
        if (vi0Var != null) {
            vi0.f.getClass();
            CameraCharacteristics.Key key = CameraCharacteristics.CONTROL_AE_AVAILABLE_MODES;
            key.getClass();
            int[] iArr = (int[]) ((if0) vi0Var).c(key);
            if (iArr == null ? false : bt.e(iArr, 6)) {
                z = true;
            }
        }
        this.d = z;
        this.f = new ox4(-1);
        this.g = new AtomicInteger(-1);
        if (z) {
            yh1Var.a(new gj4(this), cq7Var.d);
        }
    }

    public final void a(List list) {
        if (this.d) {
            if (list.isEmpty()) {
                this.i = z19.a(Boolean.FALSE);
            } else {
                this.i = t7a.b(this.b.e, null, new bb1(this, list, null, 17), 3);
            }
        }
    }

    @Override // defpackage.wo7
    public final void b(bp7 bp7Var) {
        this.c = bp7Var;
        if (this.e) {
            if (bp7Var != null) {
                d(true, false);
            } else {
                c(this.f, 0);
            }
        }
    }

    public final void c(ox4 ox4Var, int i) {
        if (this.g.getAndSet(i) != i) {
            if (saa.c()) {
                ox4Var.f(Integer.valueOf(i));
            } else {
                ox4Var.g(Integer.valueOf(i));
            }
        }
    }

    public final ei1 d(boolean z, boolean z2) {
        if (cba.f("CXCP", 3)) {
            Log.d("CXCP", "LowLightBoostControl#setLowLightBoostAsync: lowLightBoost = " + z);
        }
        ei1 ei1Var = new ei1();
        if (this.d) {
            t7a.e(this.b.e, null, null, new js1((rp1) null, this, ei1Var, z, z2), 3);
            return ei1Var;
        }
        ei1Var.y0(new IllegalStateException("Low Light Boost is not supported!"));
        return ei1Var;
    }

    @Override // defpackage.wo7
    public final void reset() {
        ei1 ei1Var = this.h;
        if (ei1Var != null) {
            uq1.v("There is a new enableLowLightBoost being set", ei1Var);
        }
        this.h = null;
        d(false, true);
    }
}
