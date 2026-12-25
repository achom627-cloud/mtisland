package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class gc2 implements dc2 {
    public final float U;
    public final float V;
    public final g63 W;

    public gc2(float f, float f2, g63 g63Var) {
        this.U = f;
        this.V = f2;
        this.W = g63Var;
    }

    @Override // defpackage.dc2
    public final long A(float f) {
        return jaa.g(this.W.a(f), 4294967296L);
    }

    @Override // defpackage.dc2
    public final float P(long j) {
        if (ld7.a(kd7.b(j), 4294967296L)) {
            return this.W.b(kd7.c(j));
        }
        ev2.r("Only Sp can convert to Px");
        return 0.0f;
    }

    @Override // defpackage.dc2
    public final float b() {
        return this.U;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gc2)) {
            return false;
        }
        gc2 gc2Var = (gc2) obj;
        return Float.compare(this.U, gc2Var.U) == 0 && Float.compare(this.V, gc2Var.V) == 0 && this.W.equals(gc2Var.W);
    }

    public final int hashCode() {
        return this.W.hashCode() + kq5.d(this.V, Float.hashCode(this.U) * 31, 31);
    }

    @Override // defpackage.dc2
    public final float o() {
        return this.V;
    }

    public final String toString() {
        StringBuilder sbP = hi0.p("DensityWithConverter(density=", this.U, ", fontScale=", this.V, ", converter=");
        sbP.append(this.W);
        sbP.append(")");
        return sbP.toString();
    }
}
