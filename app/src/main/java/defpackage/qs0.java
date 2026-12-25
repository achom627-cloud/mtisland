package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
final class qs0 extends qu4 {
    public final x83 b;

    public qs0(x83 x83Var) {
        x83Var.getClass();
        this.b = x83Var;
    }

    @Override // defpackage.qu4
    public final ku4 d() {
        x83 x83Var = this.b;
        x83Var.getClass();
        rs0 rs0Var = new rs0();
        rs0Var.i0 = x83Var;
        rs0Var.j0 = 0.05f;
        rs0Var.k0 = 0.01f;
        rs0Var.l0 = 1;
        rs0Var.m0 = 0.2f;
        rs0Var.n0 = sf3.a(1, 7);
        rs0Var.o0 = sf3.a(2, 13);
        return rs0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof qs0) && oz3.d(this.b, ((qs0) obj).b) && Float.compare(0.05f, 0.05f) == 0 && Float.compare(0.2f, 0.2f) == 0 && Float.compare(0.01f, 0.01f) == 0;
    }

    @Override // defpackage.qu4
    public final void g(ku4 ku4Var) {
        rs0 rs0Var = (rs0) ku4Var;
        rs0Var.getClass();
        x83 x83Var = this.b;
        x83Var.getClass();
        rs0Var.i0 = x83Var;
        rs0Var.j0 = 0.05f;
        rs0Var.k0 = 0.01f;
        if (1 == rs0Var.l0 && 0.2f == rs0Var.m0) {
            return;
        }
        rs0Var.l0 = 1;
        rs0Var.m0 = 0.2f;
        rs0Var.n0 = sf3.a(1, 7);
        rs0Var.o0 = sf3.a(2, 13);
    }

    public final int hashCode() {
        return Float.hashCode(0.01f) + kq5.d(0.2f, hi0.x(1, kq5.d(0.05f, this.b.hashCode() * 31, 31), 31), 31);
    }

    public final String toString() {
        return "CapsuleGrainElement(shape=" + this.b + ", intensity=0.05, grainPx=1, contrast=0.2, coarseIntensity=0.01)";
    }
}
