package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class i11 {
    public final yg0 a;
    public final p01 b;
    public final pf0 c;

    public i11(yg0 yg0Var, p01 p01Var, pf0 pf0Var) {
        yg0Var.getClass();
        this.a = yg0Var;
        this.b = p01Var;
        this.c = pf0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof i11) {
            i11 i11Var = (i11) obj;
            return oz3.d(this.a, i11Var.a) && this.b == i11Var.b && this.c == i11Var.c;
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "ConfiguredCameraCaptureSession(session=" + this.a + ", processor=" + this.b + ", captureSequenceProcessor=" + this.c + ')';
    }
}
