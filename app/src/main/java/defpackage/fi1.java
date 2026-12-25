package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class fi1 {
    public final Object a;
    public final rl0 b;
    public final o93 c;
    public final Object d;
    public final Throwable e;

    public /* synthetic */ fi1(Object obj, rl0 rl0Var, o93 o93Var, Throwable th, int i) {
        this(obj, (i & 2) != 0 ? null : rl0Var, (i & 4) != 0 ? null : o93Var, (Object) null, (i & 16) != 0 ? null : th);
    }

    public static fi1 a(fi1 fi1Var, rl0 rl0Var, Throwable th, int i) {
        Object obj = fi1Var.a;
        if ((i & 2) != 0) {
            rl0Var = fi1Var.b;
        }
        rl0 rl0Var2 = rl0Var;
        o93 o93Var = fi1Var.c;
        Object obj2 = fi1Var.d;
        if ((i & 16) != 0) {
            th = fi1Var.e;
        }
        return new fi1(obj, rl0Var2, o93Var, obj2, th);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fi1)) {
            return false;
        }
        fi1 fi1Var = (fi1) obj;
        return oz3.d(this.a, fi1Var.a) && oz3.d(this.b, fi1Var.b) && oz3.d(this.c, fi1Var.c) && oz3.d(this.d, fi1Var.d) && oz3.d(this.e, fi1Var.e);
    }

    public final int hashCode() {
        Object obj = this.a;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        rl0 rl0Var = this.b;
        int iHashCode2 = (iHashCode + (rl0Var == null ? 0 : rl0Var.hashCode())) * 31;
        o93 o93Var = this.c;
        int iHashCode3 = (iHashCode2 + (o93Var == null ? 0 : o93Var.hashCode())) * 31;
        Object obj2 = this.d;
        int iHashCode4 = (iHashCode3 + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Throwable th = this.e;
        return iHashCode4 + (th != null ? th.hashCode() : 0);
    }

    public final String toString() {
        return "CompletedContinuation(result=" + this.a + ", cancelHandler=" + this.b + ", onCancellation=" + this.c + ", idempotentResume=" + this.d + ", cancelCause=" + this.e + ')';
    }

    public fi1(Object obj, rl0 rl0Var, o93 o93Var, Object obj2, Throwable th) {
        this.a = obj;
        this.b = rl0Var;
        this.c = o93Var;
        this.d = obj2;
        this.e = th;
    }
}
