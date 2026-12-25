package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class pj7 {
    public final pb1 a;
    public final boolean b;
    public final q34 c;

    public pj7(pb1 pb1Var, boolean z, q34 q34Var) {
        this.a = pb1Var;
        this.b = z;
        this.c = q34Var;
        if (z || q34Var == null || !q34Var.b()) {
            return;
        }
        b66.m("TypeInfo for nullable kotlinType ", q34Var, " must have isNullable set to true");
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pj7)) {
            return false;
        }
        pj7 pj7Var = (pj7) obj;
        q34 q34Var = pj7Var.c;
        if (this.b != pj7Var.b) {
            return false;
        }
        q34 q34Var2 = this.c;
        return (q34Var2 == null && q34Var == null) ? this.a.equals(pj7Var.a) : oz3.d(q34Var2, q34Var);
    }

    public final int hashCode() {
        q34 q34Var = this.c;
        return Boolean.hashCode(this.b) + ((q34Var != null ? q34Var.hashCode() : this.a.hashCode()) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TypeInfo(");
        Object obj = this.c;
        if (obj == null) {
            obj = this.a;
        }
        sb.append(obj);
        sb.append(')');
        return sb.toString();
    }
}
