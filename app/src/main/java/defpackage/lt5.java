package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class lt5 {
    public final mt5 a;
    public final er0 b;

    public lt5(mt5 mt5Var, er0 er0Var) {
        this.a = mt5Var;
        this.b = er0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lt5)) {
            return false;
        }
        lt5 lt5Var = (lt5) obj;
        return this.a.equals(lt5Var.a) && oz3.d(this.b, lt5Var.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        er0 er0Var = this.b;
        return iHashCode + (er0Var == null ? 0 : er0Var.hashCode());
    }

    public final String toString() {
        return "PreviewMiniFrame(geometry=" + this.a + ", content=" + this.b + ")";
    }
}
