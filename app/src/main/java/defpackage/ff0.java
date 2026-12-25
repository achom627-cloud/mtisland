package defpackage;

import android.hardware.camera2.CameraExtensionCharacteristics;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ff0 implements dr4, vn7 {
    public final String U;
    public final int V;
    public final CameraExtensionCharacteristics W;
    public final m74 X;

    public ff0(String str, int i, CameraExtensionCharacteristics cameraExtensionCharacteristics) {
        str.getClass();
        this.U = str;
        this.V = i;
        this.W = cameraExtensionCharacteristics;
        new LinkedHashMap();
        new LinkedHashMap();
        new LinkedHashMap();
        ef0 ef0Var = new ef0(this, 0);
        ya4 ya4Var = ya4.U;
        u8a.d(ya4Var, ef0Var);
        u8a.d(ya4Var, new ef0(this, 1));
        this.X = u8a.d(ya4Var, new ef0(this, 2));
        u8a.d(ya4Var, new ef0(this, 3));
    }

    @Override // defpackage.vn7
    public final Object r(pb1 pb1Var) {
        if (pb1Var.equals(m26.a(CameraExtensionCharacteristics.class))) {
            return this.W;
        }
        return null;
    }
}
