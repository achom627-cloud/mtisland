package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class v85 {
    public final int a;
    public final Integer b;
    public final d c;

    public v85(int i, Integer num, d dVar) {
        dVar.getClass();
        this.a = i;
        this.b = num;
        this.c = dVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v85)) {
            return false;
        }
        v85 v85Var = (v85) obj;
        return this.a == v85Var.a && oz3.d(this.b, v85Var.b) && this.c == v85Var.c;
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.a) * 31;
        Integer num = this.b;
        return this.c.hashCode() + ((iHashCode + (num == null ? 0 : num.hashCode())) * 31);
    }

    public final String toString() {
        return "NumberCapsuleState(number=" + this.a + ", character=" + this.b + ", direction=" + this.c + ")";
    }
}
