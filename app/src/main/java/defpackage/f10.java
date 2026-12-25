package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class f10 implements u46 {
    public final t04 U;

    public /* synthetic */ f10(t04 t04Var) {
        this.U = t04Var;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof f10) {
            return this.U.equals(((f10) obj).U);
        }
        return false;
    }

    public final int hashCode() {
        return this.U.hashCode();
    }

    public final String toString() {
        return "BaseRequestDelegate(job=" + this.U + ")";
    }
}
