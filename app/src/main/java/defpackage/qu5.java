package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class qu5 {
    public final List a;
    public final int b;
    public final ru5 c;

    public qu5(List list, int i, ru5 ru5Var) {
        this.a = list;
        this.b = i;
        this.c = ru5Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qu5)) {
            return false;
        }
        qu5 qu5Var = (qu5) obj;
        return oz3.d(this.a, qu5Var.a) && this.b == qu5Var.b && oz3.d(this.c, qu5Var.c);
    }

    public final int hashCode() {
        int iX = hi0.x(this.b, this.a.hashCode() * 31, 31);
        ru5 ru5Var = this.c;
        return iX + (ru5Var == null ? 0 : ru5Var.hashCode());
    }

    public final String toString() {
        return "ProFeatureData(images=" + this.a + ", txtResourceId=" + this.b + ", video=" + this.c + ")";
    }
}
