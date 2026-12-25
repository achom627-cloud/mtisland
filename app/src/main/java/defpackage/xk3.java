package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
final class xk3 extends qu4 {
    public final float b;

    public xk3(float f) {
        this.b = f;
    }

    @Override // defpackage.qu4
    public final ku4 d() {
        return new zk3(this.b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof xk3) && Float.compare(this.b, ((xk3) obj).b) == 0;
    }

    @Override // defpackage.qu4
    public final void g(ku4 ku4Var) {
        zk3 zk3Var = (zk3) ku4Var;
        zk3Var.getClass();
        float f = zk3Var.i0;
        float f2 = this.b;
        if (f == f2) {
            return;
        }
        zk3Var.i0 = f2;
        k8a.d(zk3Var, zk3Var.m0);
    }

    public final int hashCode() {
        return Integer.hashCode(3300) + kq5.g(Float.hashCode(this.b) * 31, 31, true);
    }

    public final String toString() {
        return uq1.j("HologramShaderElement(progress=", this.b, ", animateAutonomously=true, periodMs=3300)");
    }
}
