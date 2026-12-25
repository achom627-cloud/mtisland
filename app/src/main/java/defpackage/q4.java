package defpackage;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class q4 implements x93, Serializable {
    public final Object U;
    public final Class V;
    public final String W;
    public final String X;
    public final boolean Y = false;
    public final int Z;
    public final int a0;

    public q4(int i, int i2, Class cls, Object obj, String str, String str2) {
        this.U = obj;
        this.V = cls;
        this.W = str;
        this.X = str2;
        this.Z = i;
        this.a0 = i2 >> 1;
    }

    @Override // defpackage.x93
    public final int e() {
        return this.Z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q4)) {
            return false;
        }
        q4 q4Var = (q4) obj;
        return this.Y == q4Var.Y && this.Z == q4Var.Z && this.a0 == q4Var.a0 && oz3.d(this.U, q4Var.U) && this.V.equals(q4Var.V) && this.W.equals(q4Var.W) && this.X.equals(q4Var.X);
    }

    public final int hashCode() {
        Object obj = this.U;
        return ((((kq5.f(kq5.f((this.V.hashCode() + ((obj != null ? obj.hashCode() : 0) * 31)) * 31, 31, this.W), 31, this.X) + (this.Y ? 1231 : 1237)) * 31) + this.Z) * 31) + this.a0;
    }

    public final String toString() {
        m26.a.getClass();
        return n26.a(this);
    }
}
