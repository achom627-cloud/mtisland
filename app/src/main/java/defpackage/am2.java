package defpackage;

import android.hardware.camera2.params.DynamicRangeProfiles;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class am2 implements yl2 {
    public static final i86 a = new i86(24, new am2());
    public static final Set b = wm6.g(ul2.d);

    @Override // defpackage.yl2
    public final Set a(ul2 ul2Var) {
        ul2Var.getClass();
        bj9.b("DynamicRange is not supported: " + ul2Var, ul2.d.equals(ul2Var));
        return b;
    }

    @Override // defpackage.yl2
    public final DynamicRangeProfiles b() {
        return null;
    }

    @Override // defpackage.yl2
    public final Set c() {
        return b;
    }
}
