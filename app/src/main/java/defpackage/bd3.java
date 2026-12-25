package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class bd3 {
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    public bd3(int i, int i2, int i3, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public final ix7 a() {
        int i = this.a;
        Integer numValueOf = Integer.valueOf(i);
        if (i <= 0) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return new ix7(numValueOf.intValue(), this.d);
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bd3)) {
            return false;
        }
        bd3 bd3Var = (bd3) obj;
        return this.a == bd3Var.a && this.b == bd3Var.b && this.c == bd3Var.c && this.d == bd3Var.d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + hi0.x(this.c, hi0.x(this.b, Integer.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sbN = hi0.n(this.a, this.b, "GestureWidgetViewSettings(widgetId=", ", widgetWidthSize=", ", widgetHeightSize=");
        sbN.append(this.c);
        sbN.append(", widgetTheme=");
        sbN.append(this.d);
        sbN.append(")");
        return sbN.toString();
    }
}
