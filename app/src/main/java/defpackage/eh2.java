package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class eh2 {
    public final long a;

    public /* synthetic */ eh2(long j) {
        this.a = j;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof eh2) {
            return this.a == ((eh2) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        long j = this.a;
        return j != 9205357640488583168L ? j33.o("(", ch2.c(Float.intBitsToFloat((int) (j >> 32))), ", ", ch2.c(Float.intBitsToFloat((int) (4294967295L & j))), ")") : "DpOffset.Unspecified";
    }
}
