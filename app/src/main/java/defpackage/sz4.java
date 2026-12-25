package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class sz4 {
    public final f15 a;
    public final boolean b;
    public final Object c;

    public sz4(f15 f15Var, Object obj, boolean z) {
        if (z && obj == null) {
            b66.m("Argument with type ", f15Var.b(), " has null value but is not nullable.");
            throw null;
        }
        this.a = f15Var;
        this.c = obj;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || sz4.class != obj.getClass()) {
            return false;
        }
        sz4 sz4Var = (sz4) obj;
        if (this.b != sz4Var.b || !this.a.equals(sz4Var.a)) {
            return false;
        }
        Object obj2 = sz4Var.c;
        Object obj3 = this.c;
        if (obj3 != null) {
            return obj3.equals(obj2);
        }
        return obj2 == null;
    }

    public final int hashCode() {
        int iHashCode = ((this.a.hashCode() * 961) + (this.b ? 1 : 0)) * 31;
        Object obj = this.c;
        return iHashCode + (obj != null ? obj.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(m26.a(sz4.class).d());
        sb.append(" Type: " + this.a);
        sb.append(" Nullable: false");
        if (this.b) {
            sb.append(" DefaultValue: " + this.c);
        }
        return sb.toString();
    }
}
