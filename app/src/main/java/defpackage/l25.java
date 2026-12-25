package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class l25 {
    public final long a;
    public final long b;
    public final List c;
    public final List d;

    public l25(long j, long j2, List list, List list2) {
        this.a = j;
        this.b = j2;
        this.c = list;
        this.d = list2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l25)) {
            return false;
        }
        l25 l25Var = (l25) obj;
        return this.a == l25Var.a && this.b == l25Var.b && this.c.equals(l25Var.c) && this.d.equals(l25Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + uq1.d(this.c, uq1.c(Long.hashCode(this.a) * 31, 31, this.b), 31);
    }

    public final String toString() {
        StringBuilder sbS = kq5.s(this.a, "NetSpeed(downBps=", ", upBps=");
        sbS.append(this.b);
        sbS.append(", downHistory=");
        sbS.append(this.c);
        sbS.append(", upHistory=");
        sbS.append(this.d);
        sbS.append(")");
        return sbS.toString();
    }
}
