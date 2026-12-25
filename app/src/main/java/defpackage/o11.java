package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class o11 {
    public final long a;
    public final long b;
    public final w50 c;

    public o11(long j, long j2, w50 w50Var) {
        this.a = j;
        this.b = j2;
        this.c = w50Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o11)) {
            return false;
        }
        o11 o11Var = (o11) obj;
        return ef1.d(this.a, o11Var.a) && ef1.d(this.b, o11Var.b) && oz3.d(this.c, o11Var.c);
    }

    public final int hashCode() {
        int i = ef1.k;
        int iC = uq1.c(Long.hashCode(this.a) * 31, 31, this.b);
        w50 w50Var = this.c;
        return iC + (w50Var == null ? 0 : w50Var.hashCode());
    }

    public final String toString() {
        StringBuilder sbO = uq1.o("CardButtonLook(background=", ef1.j(this.a), ", content=", ef1.j(this.b), ", border=");
        sbO.append(this.c);
        sbO.append(")");
        return sbO.toString();
    }
}
