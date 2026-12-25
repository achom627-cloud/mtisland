package defpackage;

import android.hardware.camera2.CameraCharacteristics;
import android.util.Rational;
import android.util.Size;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class k43 implements wo7, wp7 {
    public final bj0 a;
    public final pz6 b;
    public bp7 c;
    public ei1 d;

    public k43(bj0 bj0Var, mr4 mr4Var, pz6 pz6Var, cq7 cq7Var, a18 a18Var) {
        Object next;
        bj0Var.getClass();
        pz6Var.getClass();
        cq7Var.getClass();
        this.a = bj0Var;
        this.b = pz6Var;
        vi0 vi0Var = bj0Var.b;
        CameraCharacteristics.Key key = CameraCharacteristics.CONTROL_MAX_REGIONS_AF;
        key.getClass();
        Object obj = 0;
        if0 if0Var = (if0) vi0Var;
        if0Var.getClass();
        Object objC = if0Var.c(key);
        CameraCharacteristics.Key key2 = CameraCharacteristics.CONTROL_MAX_REGIONS_AE;
        key2.getClass();
        if0Var.getClass();
        Object objC2 = if0Var.c(key2);
        CameraCharacteristics.Key key3 = CameraCharacteristics.CONTROL_MAX_REGIONS_AWB;
        key3.getClass();
        if0Var.getClass();
        Object objC3 = if0Var.c(key3);
        vi0.f.getClass();
        ui0.a(vi0Var);
        CameraCharacteristics.Key key4 = CameraCharacteristics.CONTROL_AE_AVAILABLE_MODES;
        key4.getClass();
        int[] iArr = (int[]) ((if0) vi0Var).c(key4);
        if (iArr != null) {
            ArrayList arrayList = new ArrayList(iArr.length);
            for (int i : iArr) {
                List list = p8.b;
                arrayList.add(l1a.b(i));
            }
        }
        vi0 vi0Var2 = this.a.b;
        CameraCharacteristics.Key key5 = CameraCharacteristics.CONTROL_AF_AVAILABLE_MODES;
        key5.getClass();
        int[] iArr2 = (int[]) ((if0) vi0Var2).c(key5);
        if (iArr2 != null) {
            ArrayList arrayList2 = new ArrayList(iArr2.length);
            for (int i2 : iArr2) {
                Iterator it = q8.b.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (((q8) next).a != i2);
                arrayList2.add((q8) next);
            }
        }
    }

    @Override // defpackage.wp7
    public final void a(LinkedHashSet linkedHashSet) {
        Size sizeC;
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            to7 to7Var = (to7) it.next();
            if ((to7Var instanceof zs5) && (sizeC = ((zs5) to7Var).c()) != null) {
                new Rational(sizeC.getWidth(), sizeC.getHeight());
            }
        }
    }

    @Override // defpackage.wo7
    public final void b(bp7 bp7Var) {
        this.c = bp7Var;
    }

    @Override // defpackage.wo7
    public final void reset() {
        ei1 ei1Var = new ei1();
        bp7 bp7Var = this.c;
        if (bp7Var == null) {
            uq1.v("Camera is not active.", ei1Var);
            return;
        }
        ei1 ei1Var2 = this.d;
        if (ei1Var2 != null) {
            uq1.v("Cancelled by another cancelFocusAndMetering()", ei1Var2);
        }
        this.d = ei1Var;
        pz6 pz6Var = this.b;
        synchronized (pz6Var.d) {
        }
        pz6Var.f();
        c69.d(bp7Var.g(), ei1Var);
    }
}
