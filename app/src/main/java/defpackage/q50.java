package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class q50 {
    public ye a = null;
    public yb b = null;
    public cm0 c = null;
    public zf d = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q50)) {
            return false;
        }
        q50 q50Var = (q50) obj;
        return oz3.d(this.a, q50Var.a) && oz3.d(this.b, q50Var.b) && oz3.d(this.c, q50Var.c) && oz3.d(this.d, q50Var.d);
    }

    public final int hashCode() {
        ye yeVar = this.a;
        int iHashCode = (yeVar == null ? 0 : yeVar.hashCode()) * 31;
        yb ybVar = this.b;
        int iHashCode2 = (iHashCode + (ybVar == null ? 0 : ybVar.hashCode())) * 31;
        cm0 cm0Var = this.c;
        int iHashCode3 = (iHashCode2 + (cm0Var == null ? 0 : cm0Var.hashCode())) * 31;
        zf zfVar = this.d;
        return iHashCode3 + (zfVar != null ? zfVar.hashCode() : 0);
    }

    public final String toString() {
        return "BorderCache(imageBitmap=" + this.a + ", canvas=" + this.b + ", canvasDrawScope=" + this.c + ", borderPath=" + this.d + ")";
    }
}
