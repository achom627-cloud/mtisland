package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class pf7 {
    public final int a;
    public final long b;
    public final long c;

    public pf7(int i, long j, long j2) {
        this.a = i;
        this.b = j;
        this.c = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pf7)) {
            return false;
        }
        pf7 pf7Var = (pf7) obj;
        return this.a == pf7Var.a && ef1.d(this.b, pf7Var.b) && ef1.d(this.c, pf7Var.c);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.a) * 31;
        int i = ef1.k;
        return Long.hashCode(this.c) + uq1.c(iHashCode, 31, this.b);
    }

    public final String toString() {
        String strJ = ef1.j(this.b);
        String strJ2 = ef1.j(this.c);
        StringBuilder sb = new StringBuilder("TipIcon(resourceId=");
        sb.append(this.a);
        sb.append(", tintColor=");
        sb.append(strJ);
        sb.append(", backgroundColor=");
        return kq5.q(sb, strJ2, ")");
    }
}
