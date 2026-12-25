package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public class mx3 implements Iterable, h34 {
    public final int U;
    public final int V;
    public final int W;

    public mx3(int i, int i2, int i3) {
        if (i3 == 0) {
            ev2.o("Step must be non-zero.");
            throw null;
        }
        if (i3 == Integer.MIN_VALUE) {
            ev2.o("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
            throw null;
        }
        this.U = i;
        this.V = ws9.d(i, i2, i3);
        this.W = i3;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof mx3)) {
            return false;
        }
        if (isEmpty() && ((mx3) obj).isEmpty()) {
            return true;
        }
        mx3 mx3Var = (mx3) obj;
        return this.U == mx3Var.U && this.V == mx3Var.V && this.W == mx3Var.W;
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (((this.U * 31) + this.V) * 31) + this.W;
    }

    public boolean isEmpty() {
        int i = this.V;
        int i2 = this.W;
        int i3 = this.U;
        if (i2 > 0) {
            return i3 > i;
        }
        return i3 < i;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new nx3(this.U, this.V, this.W);
    }

    public String toString() {
        StringBuilder sb;
        int i = this.V;
        int i2 = this.W;
        int i3 = this.U;
        if (i2 > 0) {
            sb = new StringBuilder();
            sb.append(i3);
            sb.append("..");
            sb.append(i);
            sb.append(" step ");
            sb.append(i2);
        } else {
            sb = new StringBuilder();
            sb.append(i3);
            sb.append(" downTo ");
            sb.append(i);
            sb.append(" step ");
            sb.append(-i2);
        }
        return sb.toString();
    }
}
