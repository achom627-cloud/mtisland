package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
final class ey5 extends qu4 {
    public final float b;

    public ey5(float f) {
        this.b = f;
    }

    @Override // defpackage.qu4
    public final ku4 d() {
        return new fy5(this.b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ey5) && Float.compare(this.b, ((ey5) obj).b) == 0;
    }

    @Override // defpackage.qu4
    public final void g(ku4 ku4Var) {
        fy5 fy5Var = (fy5) ku4Var;
        fy5Var.getClass();
        float f = fy5Var.i0;
        float f2 = this.b;
        if (f == f2) {
            return;
        }
        fy5Var.i0 = f2;
        k8a.d(fy5Var, fy5Var.m0);
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + hi0.x(2800, Float.hashCode(this.b) * 31, 31);
    }

    public final String toString() {
        return uq1.j("PulseGlowShaderElement(progress=", this.b, ", pulseSpeed=2800, animateAutonomously=true)");
    }
}
