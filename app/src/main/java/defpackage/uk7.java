package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class uk7 implements Comparable {
    public final long U;

    public /* synthetic */ uk7(long j) {
        this.U = j;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return oz3.f(this.U ^ Long.MIN_VALUE, ((uk7) obj).U ^ Long.MIN_VALUE);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof uk7) {
            return this.U == ((uk7) obj).U;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.U);
    }

    public final String toString() {
        return o58.r(10, this.U);
    }
}
