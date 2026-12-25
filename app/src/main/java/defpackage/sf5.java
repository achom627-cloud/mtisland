package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class sf5 implements nb1 {
    public final Class U;

    public sf5(Class cls) {
        this.U = cls;
    }

    @Override // defpackage.nb1
    public final Class b() {
        return this.U;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof sf5) {
            return this.U.equals(((sf5) obj).U);
        }
        return false;
    }

    public final int hashCode() {
        return this.U.hashCode();
    }

    public final String toString() {
        return this.U.toString() + " (Kotlin reflection is not available)";
    }
}
