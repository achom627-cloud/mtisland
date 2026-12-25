package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class dd4 implements g63 {
    public final float a;

    public dd4(float f) {
        this.a = f;
    }

    @Override // defpackage.g63
    public final float a(float f) {
        return f / this.a;
    }

    @Override // defpackage.g63
    public final float b(float f) {
        return f * this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof dd4) && Float.compare(this.a, ((dd4) obj).a) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.a);
    }

    public final String toString() {
        return uq1.j("LinearFontScaleConverter(fontScale=", this.a, ")");
    }
}
