package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class cr1 extends f0 {
    public static final sv4 W = new sv4(14);
    public final String V;

    public cr1(String str) {
        super(W);
        this.V = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof cr1) && oz3.d(this.V, ((cr1) obj).V);
    }

    public final int hashCode() {
        return this.V.hashCode();
    }

    public final String toString() {
        return "CoroutineName(" + this.V + ')';
    }
}
