package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class rl1 implements hr7 {
    public final z83 a;

    public rl1(z83 z83Var) {
        this.a = z83Var;
    }

    @Override // defpackage.hr7
    public final Object a(qk5 qk5Var) {
        return this.a.n(qk5Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof rl1) && oz3.d(this.a, ((rl1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "ComputedValueHolder(compute=" + this.a + ")";
    }
}
