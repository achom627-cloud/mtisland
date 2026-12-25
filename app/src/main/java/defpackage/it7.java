package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
final class it7 extends qu4 {
    public final float b;
    public final int c;

    public it7(int i, float f) {
        this.b = f;
        this.c = i;
    }

    @Override // defpackage.qu4
    public final ku4 d() {
        return new kt7(this.c, this.b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof it7)) {
            return false;
        }
        it7 it7Var = (it7) obj;
        return Float.compare(this.b, it7Var.b) == 0 && this.c == it7Var.c;
    }

    @Override // defpackage.qu4
    public final void g(ku4 ku4Var) {
        kt7 kt7Var = (kt7) ku4Var;
        kt7Var.getClass();
        float f = kt7Var.i0;
        float f2 = this.b;
        if (f != f2) {
            kt7Var.i0 = f2;
            k8a.d(kt7Var, kt7Var.p0);
        }
        int i = kt7Var.j0;
        int i2 = this.c;
        if (i != i2) {
            kt7Var.j0 = i2;
            kt7Var.X0();
        }
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + hi0.x(6000, kq5.g(Float.hashCode(this.b) * 31, 31, true), 31);
    }

    public final String toString() {
        return "ViceShaderElement(progress=" + this.b + ", animateAutonomously=true, periodMs=6000, restartKey=" + this.c + ")";
    }
}
