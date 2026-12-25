package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class f09 {
    public final aw9 a;
    public final Boolean b;
    public final t5a c;
    public final vu8 d;
    public final vu8 e;

    public /* synthetic */ f09(kf1 kf1Var) {
        this.a = (aw9) kf1Var.V;
        this.b = (Boolean) kf1Var.W;
        this.c = (t5a) kf1Var.X;
        this.d = (vu8) kf1Var.Y;
        this.e = (vu8) kf1Var.Z;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof f09)) {
            return false;
        }
        f09 f09Var = (f09) obj;
        return u69.c(this.a, f09Var.a) && u69.c(null, null) && u69.c(this.b, f09Var.b) && u69.c(null, null) && u69.c(this.c, f09Var.c) && u69.c(this.d, f09Var.d) && u69.c(this.e, f09Var.e);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, null, this.b, null, this.c, this.d, this.e});
    }
}
