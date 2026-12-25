package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class dm extends hm {
    public float a;

    public dm(float f) {
        this.a = f;
    }

    @Override // defpackage.hm
    public final float a(int i) {
        if (i == 0) {
            return this.a;
        }
        return 0.0f;
    }

    @Override // defpackage.hm
    public final int b() {
        return 1;
    }

    @Override // defpackage.hm
    public final hm c() {
        return new dm(0.0f);
    }

    @Override // defpackage.hm
    public final void d() {
        this.a = 0.0f;
    }

    @Override // defpackage.hm
    public final void e(int i, float f) {
        if (i == 0) {
            this.a = f;
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof dm) && ((dm) obj).a == this.a;
    }

    public final int hashCode() {
        return Float.hashCode(this.a);
    }

    public final String toString() {
        return "AnimationVector1D: value = " + this.a;
    }
}
