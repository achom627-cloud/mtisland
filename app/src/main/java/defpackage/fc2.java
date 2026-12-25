package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class fc2 implements dc2 {
    public final float U;
    public final float V;

    public fc2(float f, float f2) {
        this.U = f;
        this.V = f2;
    }

    @Override // defpackage.dc2
    public final float b() {
        return this.U;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fc2)) {
            return false;
        }
        fc2 fc2Var = (fc2) obj;
        return Float.compare(this.U, fc2Var.U) == 0 && Float.compare(this.V, fc2Var.V) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.V) + (Float.hashCode(this.U) * 31);
    }

    @Override // defpackage.dc2
    public final float o() {
        return this.V;
    }

    public final String toString() {
        return "DensityImpl(density=" + this.U + ", fontScale=" + this.V + ")";
    }
}
