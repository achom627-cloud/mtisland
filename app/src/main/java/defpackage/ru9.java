package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ru9 {
    public final ou9 a;
    public final Integer b;

    public /* synthetic */ ru9(i58 i58Var) {
        this.a = (ou9) i58Var.U;
        this.b = (Integer) i58Var.V;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ru9)) {
            return false;
        }
        ru9 ru9Var = (ru9) obj;
        return u69.c(this.a, ru9Var.a) && u69.c(this.b, ru9Var.b) && u69.c(null, null) && u69.c(null, null);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, null});
    }
}
