package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ox3 extends mx3 {
    public static final ox3 X = new ox3(1, 0, 1);

    @Override // defpackage.mx3
    public final boolean equals(Object obj) {
        if (!(obj instanceof ox3)) {
            return false;
        }
        if (isEmpty() && ((ox3) obj).isEmpty()) {
            return true;
        }
        ox3 ox3Var = (ox3) obj;
        return this.U == ox3Var.U && this.V == ox3Var.V;
    }

    @Override // defpackage.mx3
    public final int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (this.U * 31) + this.V;
    }

    @Override // defpackage.mx3
    public final boolean isEmpty() {
        return this.U > this.V;
    }

    @Override // defpackage.mx3
    public final String toString() {
        return this.U + ".." + this.V;
    }
}
