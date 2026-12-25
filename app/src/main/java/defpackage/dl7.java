package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class dl7 implements Comparable {
    public final short U;

    public /* synthetic */ dl7(short s) {
        this.U = s;
    }

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(Object obj) {
        return oz3.e(this.U & 65535, ((dl7) obj).U & 65535);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof dl7) {
            return this.U == ((dl7) obj).U;
        }
        return false;
    }

    public final int hashCode() {
        return Short.hashCode(this.U);
    }

    public final String toString() {
        return String.valueOf(this.U & 65535);
    }
}
