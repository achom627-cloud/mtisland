package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class dk0 extends zj0 {
    public final ph0 a;

    public dk0(ph0 ph0Var) {
        this.a = ph0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof dk0) && oz3.d(this.a, ((dk0) obj).a);
    }

    public final int hashCode() {
        ph0 ph0Var = this.a;
        if (ph0Var == null) {
            return 0;
        }
        return Integer.hashCode(ph0Var.a);
    }

    public final String toString() {
        return "CameraStateClosing(cameraErrorCode=" + this.a + ')';
    }
}
