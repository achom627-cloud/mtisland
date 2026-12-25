package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class pk7 implements Comparable {
    public final int U;

    public /* synthetic */ pk7(int i) {
        this.U = i;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return oz3.e(this.U ^ Integer.MIN_VALUE, ((pk7) obj).U ^ Integer.MIN_VALUE);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof pk7) {
            return this.U == ((pk7) obj).U;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.U);
    }

    public final String toString() {
        return String.valueOf(((long) this.U) & 4294967295L);
    }
}
