package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class eh6 {
    public final int a;
    public final int b;
    public final List c;
    public final int d;

    public eh6(int i, int i2, int i3, List list) {
        list.getClass();
        this.a = i;
        this.b = i2;
        this.c = list;
        this.d = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof eh6)) {
            return false;
        }
        eh6 eh6Var = (eh6) obj;
        return this.a == eh6Var.a && this.b == eh6Var.b && oz3.d(this.c, eh6Var.c) && this.d == eh6Var.d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + uq1.d(this.c, hi0.x(this.b, Integer.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sbN = hi0.n(this.a, this.b, "SelectMenuSettings(titleName=", ", defaultItemId=", ", items=");
        sbN.append(this.c);
        sbN.append(", modeKeyName=");
        sbN.append(this.d);
        sbN.append(")");
        return sbN.toString();
    }
}
