package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ek7 implements Comparable {
    public final byte U;

    public /* synthetic */ ek7(byte b) {
        this.U = b;
    }

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(Object obj) {
        return oz3.e(this.U & 255, ((ek7) obj).U & 255);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ek7) {
            return this.U == ((ek7) obj).U;
        }
        return false;
    }

    public final int hashCode() {
        return Byte.hashCode(this.U);
    }

    public final String toString() {
        return String.valueOf(this.U & 255);
    }
}
