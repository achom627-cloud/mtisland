package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class u85 implements p34 {
    public final p34 a;
    public final sl6 b;

    public u85(p34 p34Var) {
        this.a = p34Var;
        this.b = new sl6(p34Var.c());
    }

    @Override // defpackage.p34
    public final Object b(v82 v82Var) {
        if (v82Var.e()) {
            return v82Var.a(this.a);
        }
        return null;
    }

    @Override // defpackage.p34
    public final rl6 c() {
        return this.b;
    }

    @Override // defpackage.p34
    public final void d(e27 e27Var, Object obj) {
        if (obj != null) {
            e27Var.s(this.a, obj);
        } else {
            e27Var.p();
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && u85.class == obj.getClass() && this.a.equals(((u85) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
