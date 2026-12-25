package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class y31 {
    public static final int c;
    public final k21 a;
    public final List b;

    static {
        g77 g77Var = k21.h1;
        c = 8;
    }

    public /* synthetic */ y31(k21 k21Var, int i) {
        if ((i & 1) != 0) {
            k21Var = new k21(0, null, null, null, null, null, null, -1, -1, -1, 32767);
        }
        this(k21Var, kr2.U);
    }

    public static y31 a(y31 y31Var) {
        k21 k21Var = y31Var.a;
        List list = y31Var.b;
        y31Var.getClass();
        k21Var.getClass();
        list.getClass();
        return new y31(k21Var, list);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y31)) {
            return false;
        }
        y31 y31Var = (y31) obj;
        return oz3.d(this.a, y31Var.a) && oz3.d(this.b, y31Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "CardWithShortcuts(card=" + this.a + ", shortcuts=" + this.b + ")";
    }

    public y31(k21 k21Var, List list) {
        k21Var.getClass();
        this.a = k21Var;
        this.b = list;
    }
}
