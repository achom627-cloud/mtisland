package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class iy extends x29 {
    public final Object c;
    public final long d;

    public iy(long j, Object obj) {
        this.c = obj;
        this.d = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof iy)) {
            return false;
        }
        iy iyVar = (iy) obj;
        return this.c.equals(iyVar.c) && this.d == iyVar.d;
    }

    public final int hashCode() {
        return Long.hashCode(this.d) + (this.c.hashCode() * 31);
    }

    public final String toString() {
        return "BackHandlerInfo(owner=" + this.c + ", compositeKey=" + this.d + ')';
    }
}
