package defpackage;

import android.hardware.camera2.params.OutputConfiguration;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class pf implements vn7 {
    public final OutputConfiguration U;

    public pf(OutputConfiguration outputConfiguration) {
        this.U = outputConfiguration;
        outputConfiguration.getSurface();
    }

    @Override // defpackage.vn7
    public final Object r(pb1 pb1Var) {
        if (pb1Var.equals(m26.a(OutputConfiguration.class))) {
            return this.U;
        }
        return null;
    }

    public final String toString() {
        return this.U.toString();
    }
}
