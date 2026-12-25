package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class w11 implements g21 {
    public final j21 a;
    public final int b;
    public final List c;
    public final y31 d;

    static {
        int i = y31.c;
    }

    public w11(j21 j21Var, int i, List list, y31 y31Var) {
        j21Var.getClass();
        this.a = j21Var;
        this.b = i;
        this.c = list;
        this.d = y31Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w11)) {
            return false;
        }
        w11 w11Var = (w11) obj;
        return this.a == w11Var.a && this.b == w11Var.b && this.c.equals(w11Var.c) && oz3.d(this.d, w11Var.d);
    }

    public final int hashCode() {
        int iD = uq1.d(this.c, hi0.x(this.b, this.a.hashCode() * 31, 31), 31);
        y31 y31Var = this.d;
        return iD + (y31Var == null ? 0 : y31Var.hashCode());
    }

    public final String toString() {
        return "CARD(gesture=" + this.a + ", initialPosition=" + this.b + ", cards=" + this.c + ", playerCard=" + this.d + ")";
    }
}
