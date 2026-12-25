package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class cj4 {
    public final ji4 a;
    public final Exception b;

    public cj4(ji4 ji4Var) {
        this.a = ji4Var;
        this.b = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cj4)) {
            return false;
        }
        cj4 cj4Var = (cj4) obj;
        ji4 ji4Var = this.a;
        if (ji4Var != null && ji4Var == cj4Var.a) {
            return true;
        }
        Exception exc = this.b;
        if (exc == null || cj4Var.b == null) {
            return false;
        }
        return exc.toString().equals(exc.toString());
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    public cj4(Exception exc) {
        this.b = exc;
        this.a = null;
    }
}
