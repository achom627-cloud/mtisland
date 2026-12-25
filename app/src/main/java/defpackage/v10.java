package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class v10 {
    public final float a;

    public final boolean equals(Object obj) {
        if (obj instanceof v10) {
            return Float.compare(this.a, ((v10) obj).a) == 0;
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.a);
    }

    public final String toString() {
        return uq1.j("BaselineShift(multiplier=", this.a, ")");
    }
}
