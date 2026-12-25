package defpackage;

import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.os.Build;
import android.util.Log;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ch7 implements wo7 {
    public final pz6 a;
    public bp7 b;
    public final boolean c;
    public bh7 d;
    public final ox4 e;
    public final boolean f;
    public final int g;
    public final ox4 h;
    public ei1 i;
    public ei1 j;

    public ch7(bj0 bj0Var, pz6 pz6Var, cq7 cq7Var) {
        bj0Var.getClass();
        pz6Var.getClass();
        cq7Var.getClass();
        this.a = pz6Var;
        this.c = xy9.c(bj0Var);
        boolean z = false;
        this.e = new ox4(0);
        ui0 ui0Var = vi0.f;
        vi0 vi0Var = bj0Var.b;
        ui0Var.getClass();
        vi0Var.getClass();
        int i = Build.VERSION.SDK_INT;
        int iIntValue = 1;
        if (i >= 35) {
            CameraCharacteristics.Key key = CameraCharacteristics.FLASH_TORCH_STRENGTH_MAX_LEVEL;
            key.getClass();
            Integer num = (Integer) ((if0) vi0Var).c(key);
            if (num != null && num.intValue() > 1) {
                z = true;
            }
        }
        this.f = z;
        if (i >= 35) {
            CameraCharacteristics.Key key2 = CameraCharacteristics.FLASH_TORCH_STRENGTH_DEFAULT_LEVEL;
            key2.getClass();
            Integer num2 = (Integer) ((if0) vi0Var).c(key2);
            if (num2 != null) {
                iIntValue = num2.intValue();
            }
        }
        this.g = iIntValue;
        if (i >= 35) {
            CameraCharacteristics.Key key3 = CameraCharacteristics.FLASH_TORCH_STRENGTH_MAX_LEVEL;
            key3.getClass();
        }
        this.h = new ox4(Integer.valueOf(iIntValue));
    }

    public final ei1 a(int i, boolean z, boolean z2) {
        int i2;
        Object objI;
        pz6 pz6Var = this.a;
        if (cba.f("CXCP", 3)) {
            StringBuilder sb = new StringBuilder("TorchControl#setTorchAsync: torch mode = ");
            sb.append((Object) ("TorchMode(value=" + i + ')'));
            Log.d("CXCP", sb.toString());
        }
        ei1 ei1Var = new ei1();
        if (!z2 && !this.c) {
            ei1Var.y0(new IllegalStateException("No flash unit"));
            return ei1Var;
        }
        bp7 bp7Var = this.b;
        if (bp7Var == null) {
            uq1.v("Camera is not active.", ei1Var);
            return ei1Var;
        }
        c(i);
        ei1 ei1Var2 = this.i;
        if (z) {
            if (ei1Var2 != null) {
                uq1.v("There is a new enableTorch being set", ei1Var2);
            }
            this.i = null;
        } else if (ei1Var2 != null) {
            c69.d(ei1Var, ei1Var2);
        }
        this.i = ei1Var;
        Integer num = i == 0 ? null : 1;
        synchronized (pz6Var.d) {
            pz6Var.k = num;
        }
        pz6Var.f();
        List list = p8.b;
        p8 p8VarB = l1a.b(pz6Var.e());
        if (p8VarB != null) {
            i2 = p8VarB.a;
        } else {
            if (cba.f("CXCP", 5)) {
                Log.w("CXCP", "TorchControl#setTorchAsync: Failed to convert ae mode of value " + pz6Var.e() + " with AeMode.fromIntOrNull, fallback to AeMode.ON");
            }
            i2 = 1;
        }
        if (i == 0) {
            objI = bp7Var.i(i2);
        } else {
            if (i == 1) {
                Integer num2 = (Integer) this.h.c();
                if (num2 != null) {
                    d(num2.intValue());
                }
            } else {
                d(this.g);
            }
            objI = bp7Var.e();
        }
        wa7 wa7Var = new wa7(4);
        objI.getClass();
        ((f14) objI).b0(new ni(11, objI, ei1Var, wa7Var));
        return ei1Var;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001a  */
    @Override // defpackage.wo7
    public final void b(bp7 bp7Var) {
        int i;
        this.b = bp7Var;
        if (this.d != null) {
            Integer num = (Integer) this.e.c();
            if (num != null) {
                i = num.intValue() != 1 ? 0 : 1;
            }
            a(i, false, false);
        }
    }

    public final void c(int i) {
        this.d = new bh7(i);
        int i2 = i != 1 ? 0 : 1;
        boolean zC = saa.c();
        ox4 ox4Var = this.e;
        if (zC) {
            ox4Var.f(Integer.valueOf(i2));
        } else {
            ox4Var.g(Integer.valueOf(i2));
        }
    }

    public final void d(int i) {
        eb2 eb2VarD;
        ei1 ei1Var = new ei1();
        if (Build.VERSION.SDK_INT < 35 || !this.f) {
            ei1Var.y0(new UnsupportedOperationException("Configuring torch strength is not supported on the device."));
            return;
        }
        ei1 ei1Var2 = this.j;
        if (ei1Var2 != null) {
            if (ei1Var2 != null) {
                uq1.v("There is a new torch strength being set", ei1Var2);
            }
            this.j = null;
        }
        this.j = ei1Var;
        ei1Var.b0(new y97(5, this));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(CaptureRequest.FLASH_STRENGTH_LEVEL, Integer.valueOf(i));
        bp7 bp7Var = this.b;
        if (bp7Var == null || (eb2VarD = bp7Var.d(linkedHashMap, zo7.b)) == null) {
            uq1.v("Camera is not active.", ei1Var);
        } else {
            c69.d(eb2VarD, ei1Var);
        }
    }

    @Override // defpackage.wo7
    public final void reset() {
        ei1 ei1Var = this.i;
        if (ei1Var != null) {
            uq1.v("There is a new enableTorch being set", ei1Var);
        }
        this.i = null;
        ei1 ei1Var2 = this.j;
        if (ei1Var2 != null) {
            uq1.v("There is a new torch strength being set", ei1Var2);
        }
        this.j = null;
        if (this.d != null) {
            c(0);
            a(0, true, false);
            this.d = null;
        }
    }
}
