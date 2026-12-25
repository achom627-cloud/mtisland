package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ll7 extends wl7 {
    public final f00 a;

    public ll7(f00 f00Var) {
        f00Var.getClass();
        this.a = f00Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ll7) && oz3.d(this.a, ((ll7) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "NavigateBackWithBarcode(barcodeScannerResult=" + this.a + ")";
    }
}
