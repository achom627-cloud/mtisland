package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class sa3 implements fl1 {
    public final cl1 U;

    public sa3(cl1 cl1Var) {
        this.U = cl1Var;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof sa3) {
            return this.U.equals(((sa3) obj).U);
        }
        return false;
    }

    public final int hashCode() {
        return this.U.hashCode() * 31;
    }
}
