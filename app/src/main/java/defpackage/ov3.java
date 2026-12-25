package defpackage;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ov3 implements m74, Serializable {
    public final Object U;

    public ov3(Object obj) {
        this.U = obj;
    }

    @Override // defpackage.m74
    public final boolean e() {
        return true;
    }

    @Override // defpackage.m74
    public final Object getValue() {
        return this.U;
    }

    public final String toString() {
        return String.valueOf(this.U);
    }
}
