package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class dh2 implements qq1 {
    public final float a;

    public dh2(float f) {
        this.a = f;
    }

    @Override // defpackage.qq1
    public final float a(long j, dc2 dc2Var) {
        return dc2Var.C(this.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof dh2) && ch2.b(this.a, ((dh2) obj).a);
    }

    public final int hashCode() {
        return Float.hashCode(this.a);
    }

    public final String toString() {
        return uq1.j("CornerSize(size = ", this.a, ".dp)");
    }
}
