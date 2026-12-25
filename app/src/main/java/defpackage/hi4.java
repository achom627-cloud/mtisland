package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class hi4 extends ii4 {
    public final float a;

    public hi4(float f) {
        this.a = f;
    }

    @Override // defpackage.ii4
    public final float a(ji4 ji4Var) {
        ji4Var.getClass();
        return this.a;
    }

    @Override // defpackage.ii4
    public final float b(ji4 ji4Var) {
        ji4Var.getClass();
        return 0.0f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof hi4) {
            return Float.compare(0.0f, 0.0f) == 0 && Float.compare(this.a, ((hi4) obj).a) == 0;
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.a) + (Float.hashCode(0.0f) * 31);
    }

    public final String toString() {
        return uq1.j("Progress(min=0.0, max=", this.a, ")");
    }
}
