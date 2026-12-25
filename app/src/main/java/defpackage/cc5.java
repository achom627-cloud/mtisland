package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class cc5 {
    public final xb a;
    public final ph0 b;

    public cc5(xb xbVar, ph0 ph0Var, int i) {
        xbVar = (i & 1) != 0 ? null : xbVar;
        ph0Var = (i & 2) != 0 ? null : ph0Var;
        this.a = xbVar;
        this.b = ph0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cc5)) {
            return false;
        }
        cc5 cc5Var = (cc5) obj;
        return oz3.d(this.a, cc5Var.a) && oz3.d(this.b, cc5Var.b);
    }

    public final int hashCode() {
        xb xbVar = this.a;
        int iHashCode = (xbVar == null ? 0 : xbVar.hashCode()) * 31;
        ph0 ph0Var = this.b;
        return iHashCode + (ph0Var != null ? Integer.hashCode(ph0Var.a) : 0);
    }

    public final String toString() {
        return "OpenCameraResult(cameraState=" + this.a + ", errorCode=" + this.b + ')';
    }
}
