package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class nd {
    public final int a;

    public /* synthetic */ nd(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof nd) {
            return this.a == ((nd) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return j33.m(this.a, "AndroidContentDataType(androidAutofillType=", ")");
    }
}
