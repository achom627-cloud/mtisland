package androidx.camera.camera2;

import defpackage.ag0;
import defpackage.fw;
import defpackage.nl0;
import defpackage.ol0;
import defpackage.rf0;
import defpackage.sf0;
import defpackage.td5;
import defpackage.th0;
import defpackage.zx4;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class Camera2Config$DefaultProvider implements nl0 {
    @Override // defpackage.nl0
    public ol0 getCameraXConfig() {
        th0 th0Var = new th0();
        ag0 ag0Var = new ag0(1);
        fw fwVar = ol0.V;
        zx4 zx4Var = ag0Var.V;
        zx4Var.r(fwVar, th0Var);
        zx4Var.r(ol0.W, new rf0());
        zx4Var.r(ol0.X, new sf0());
        zx4Var.r(ol0.f0, Boolean.TRUE);
        return new ol0(td5.d(zx4Var));
    }
}
