package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class sw5 extends ee0 implements o34 {
    public final boolean a0;

    public sw5(Object obj, Class cls, String str, String str2, int i) {
        super(obj, cls, str, str2, (i & 1) == 1);
        this.a0 = false;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof sw5) {
            sw5 sw5Var = (sw5) obj;
            return f().equals(sw5Var.f()) && this.X.equals(sw5Var.X) && this.Y.equals(sw5Var.Y) && oz3.d(this.V, sw5Var.V);
        }
        if (obj instanceof o34) {
            return obj.equals(i());
        }
        return false;
    }

    public final int hashCode() {
        return this.Y.hashCode() + kq5.f(f().hashCode() * 31, 31, this.X);
    }

    public final f34 i() {
        if (this.a0) {
            return this;
        }
        f34 f34Var = this.U;
        if (f34Var != null) {
            return f34Var;
        }
        f34 f34VarB = b();
        this.U = f34VarB;
        return f34VarB;
    }

    public final String toString() {
        f34 f34VarI = i();
        return f34VarI != this ? f34VarI.toString() : kq5.q(new StringBuilder("property "), this.X, " (Kotlin reflection is not available)");
    }
}
