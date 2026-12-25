package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class re implements em5 {
    public final int U;

    public re(int i) {
        this.U = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof re) && this.U == ((re) obj).U;
    }

    public final int hashCode() {
        return Integer.hashCode(this.U);
    }

    public final String toString() {
        return j33.m(this.U, "AndroidFontResolveInterceptor(fontWeightAdjustment=", ")");
    }
}
