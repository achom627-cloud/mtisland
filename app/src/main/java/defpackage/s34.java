package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class s34 {
    public static final s34 c = new s34(null, null);
    public final u34 a;
    public final q34 b;

    public s34(u34 u34Var, sj7 sj7Var) {
        String str;
        this.a = u34Var;
        this.b = sj7Var;
        if ((u34Var == null) == (sj7Var == null)) {
            return;
        }
        if (u34Var == null) {
            str = "Star projection must have no type specified.";
        } else {
            str = "The projection variance " + u34Var + " requires type to be specified.";
        }
        ev2.g(str);
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s34)) {
            return false;
        }
        s34 s34Var = (s34) obj;
        return this.a == s34Var.a && oz3.d(this.b, s34Var.b);
    }

    public final int hashCode() {
        u34 u34Var = this.a;
        int iHashCode = (u34Var == null ? 0 : u34Var.hashCode()) * 31;
        q34 q34Var = this.b;
        return iHashCode + (q34Var != null ? q34Var.hashCode() : 0);
    }

    public final String toString() {
        u34 u34Var = this.a;
        int i = u34Var == null ? -1 : r34.a[u34Var.ordinal()];
        if (i == -1) {
            return "*";
        }
        q34 q34Var = this.b;
        if (i == 1) {
            return String.valueOf(q34Var);
        }
        if (i == 2) {
            return "in " + q34Var;
        }
        if (i != 3) {
            ev2.m();
            return null;
        }
        return "out " + q34Var;
    }
}
