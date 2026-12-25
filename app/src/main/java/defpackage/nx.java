package defpackage;

import android.util.Base64;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class nx {
    public final String a;
    public final byte[] b;
    public final mu5 c;

    public nx(String str, byte[] bArr, mu5 mu5Var) {
        this.a = str;
        this.b = bArr;
        this.c = mu5Var;
    }

    public static ic1 a() {
        ic1 ic1Var = new ic1(7, false);
        ic1Var.X = mu5.U;
        return ic1Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof nx) {
            nx nxVar = (nx) obj;
            if (this.a.equals(nxVar.a)) {
                if (Arrays.equals(this.b, nxVar instanceof nx ? nxVar.b : nxVar.b) && this.c.equals(nxVar.c)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode() ^ ((((this.a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.b)) * 1000003);
    }

    public final String toString() {
        byte[] bArr = this.b;
        String strEncodeToString = bArr == null ? "" : Base64.encodeToString(bArr, 2);
        StringBuilder sb = new StringBuilder("TransportContext(");
        sb.append(this.a);
        sb.append(", ");
        sb.append(this.c);
        sb.append(", ");
        return kq5.q(sb, strEncodeToString, ")");
    }
}
