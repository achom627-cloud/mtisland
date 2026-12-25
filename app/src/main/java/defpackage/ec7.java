package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ec7 {
    public static final ec7 c = new ec7(jaa.f(0), jaa.f(0));
    public final long a;
    public final long b;

    public ec7(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ec7)) {
            return false;
        }
        ec7 ec7Var = (ec7) obj;
        return kd7.a(this.a, ec7Var.a) && kd7.a(this.b, ec7Var.b);
    }

    public final int hashCode() {
        ld7[] ld7VarArr = kd7.b;
        return Long.hashCode(this.b) + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        return j33.o("TextIndent(firstLine=", kd7.f(this.a), ", restLine=", kd7.f(this.b), ")");
    }
}
