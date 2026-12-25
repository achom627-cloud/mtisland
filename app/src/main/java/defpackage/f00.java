package defpackage;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class f00 implements Serializable {
    public final String U;
    public final h00 V;

    public f00(String str, h00 h00Var) {
        this.U = str;
        this.V = h00Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f00)) {
            return false;
        }
        f00 f00Var = (f00) obj;
        return this.U.equals(f00Var.U) && this.V == f00Var.V;
    }

    public final int hashCode() {
        return this.V.hashCode() + (this.U.hashCode() * 31);
    }

    public final String toString() {
        return "BarcodeScannerResult(barcodeValue=" + this.U + ", barcodeType=" + this.V + ")";
    }
}
