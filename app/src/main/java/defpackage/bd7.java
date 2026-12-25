package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class bd7 {
    public final long a;
    public final long b;

    public bd7(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bd7)) {
            return false;
        }
        bd7 bd7Var = (bd7) obj;
        return ef1.d(this.a, bd7Var.a) && ef1.d(this.b, bd7Var.b);
    }

    public final int hashCode() {
        int i = ef1.k;
        return Long.hashCode(this.b) + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        return j33.o("SelectionColors(selectionHandleColor=", ef1.j(this.a), ", selectionBackgroundColor=", ef1.j(this.b), ")");
    }
}
