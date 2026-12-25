package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class yn8 implements ao8 {
    public final ze8 a;

    public /* synthetic */ yn8(ze8 ze8Var) {
        ze8Var.getClass();
        this.a = ze8Var;
    }

    @Override // defpackage.ao8
    public final ce8 a(de8 de8Var, g84 g84Var) {
        return de8Var.b(this.a, g84Var);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof yn8)) {
            return false;
        }
        return this.a.equals(((yn8) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return this.a.toString();
    }
}
