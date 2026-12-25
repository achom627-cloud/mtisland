package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class yn1 {
    public final int a;
    public final long b;
    public final zn1 c;
    public final zm4 d;

    public yn1(int i, long j, zn1 zn1Var, zm4 zm4Var) {
        this.a = i;
        this.b = j;
        this.c = zn1Var;
        this.d = zm4Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yn1)) {
            return false;
        }
        yn1 yn1Var = (yn1) obj;
        return this.a == yn1Var.a && this.b == yn1Var.b && this.c == yn1Var.c && oz3.d(this.d, yn1Var.d);
    }

    public final int hashCode() {
        int iHashCode = (this.c.hashCode() + uq1.c(Integer.hashCode(this.a) * 31, 31, this.b)) * 31;
        zm4 zm4Var = this.d;
        return iHashCode + (zm4Var == null ? 0 : zm4Var.hashCode());
    }

    public final String toString() {
        return "ContentCaptureEvent(id=" + this.a + ", timestamp=" + this.b + ", type=" + this.c + ", structureCompat=" + this.d + ")";
    }
}
