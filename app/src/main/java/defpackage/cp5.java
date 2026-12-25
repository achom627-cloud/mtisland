package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class cp5 {
    public final long a;
    public final long b;
    public final z83 c;

    public cp5(long j, long j2, z83 z83Var) {
        z83Var.getClass();
        this.a = j;
        this.b = j2;
        this.c = z83Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cp5)) {
            return false;
        }
        cp5 cp5Var = (cp5) obj;
        return this.a == cp5Var.a && this.b == cp5Var.b && oz3.d(this.c, cp5Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + uq1.c(Long.hashCode(this.a) * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sbS = kq5.s(this.a, "PlayerProgress(positionMs=", ", durationMs=");
        sbS.append(this.b);
        sbS.append(", seekToPosition=");
        sbS.append(this.c);
        sbS.append(")");
        return sbS.toString();
    }
}
