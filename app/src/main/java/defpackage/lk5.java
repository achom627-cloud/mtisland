package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class lk5 implements qq1 {
    public final float a;

    public lk5(float f) {
        this.a = f;
        if (f < 0.0f || f > 100.0f) {
            yv3.a("The percent should be in the range of [0, 100]");
        }
    }

    @Override // defpackage.qq1
    public final float a(long j, dc2 dc2Var) {
        return (this.a / 100.0f) * ht6.d(j);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof lk5) && Float.compare(this.a, ((lk5) obj).a) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.a);
    }

    public final String toString() {
        return uq1.j("CornerSize(size = ", this.a, "%)");
    }
}
