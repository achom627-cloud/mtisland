package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class sr2 {
    public final as2 a;
    public final byte[] b;

    public sr2(as2 as2Var, byte[] bArr) {
        if (as2Var == null) {
            b66.d("encoding is null");
            throw null;
        }
        if (bArr == null) {
            b66.d("bytes is null");
            throw null;
        }
        this.a = as2Var;
        this.b = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sr2)) {
            return false;
        }
        sr2 sr2Var = (sr2) obj;
        if (this.a.equals(sr2Var.a)) {
            return Arrays.equals(this.b, sr2Var.b);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.b) ^ ((this.a.hashCode() ^ 1000003) * 1000003);
    }

    public final String toString() {
        return "EncodedPayload{encoding=" + this.a + ", bytes=[...]}";
    }
}
