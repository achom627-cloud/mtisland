package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class fm extends hm {
    public float a;
    public float b;
    public float c;

    public fm(float f, float f2, float f3) {
        this.a = f;
        this.b = f2;
        this.c = f3;
    }

    @Override // defpackage.hm
    public final float a(int i) {
        if (i == 0) {
            return this.a;
        }
        if (i == 1) {
            return this.b;
        }
        if (i != 2) {
            return 0.0f;
        }
        return this.c;
    }

    @Override // defpackage.hm
    public final int b() {
        return 3;
    }

    @Override // defpackage.hm
    public final hm c() {
        return new fm(0.0f, 0.0f, 0.0f);
    }

    @Override // defpackage.hm
    public final void d() {
        this.a = 0.0f;
        this.b = 0.0f;
        this.c = 0.0f;
    }

    @Override // defpackage.hm
    public final void e(int i, float f) {
        if (i == 0) {
            this.a = f;
        } else if (i == 1) {
            this.b = f;
        } else {
            if (i != 2) {
                return;
            }
            this.c = f;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof fm)) {
            return false;
        }
        fm fmVar = (fm) obj;
        return fmVar.a == this.a && fmVar.b == this.b && fmVar.c == this.c;
    }

    public final int hashCode() {
        return Float.hashCode(this.c) + kq5.d(this.b, Float.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        float f = this.a;
        float f2 = this.b;
        float f3 = this.c;
        StringBuilder sbP = hi0.p("AnimationVector3D: v1 = ", f, ", v2 = ", f2, ", v3 = ");
        sbP.append(f3);
        return sbP.toString();
    }
}
