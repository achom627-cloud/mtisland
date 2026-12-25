package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class p91 implements Iterable, h34 {
    public final char U;
    public final char V;
    public final int W = 1;

    static {
        new p91((char) 1, (char) 0);
    }

    public p91(char c, char c2) {
        this.U = c;
        this.V = (char) ws9.d(c, c2, 1);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof p91)) {
            return false;
        }
        char c = this.U;
        char c2 = this.V;
        if (c > c2) {
            p91 p91Var = (p91) obj;
            if (p91Var.U > p91Var.V) {
                return true;
            }
        }
        p91 p91Var2 = (p91) obj;
        return c == p91Var2.U && c2 == p91Var2.V;
    }

    public final int hashCode() {
        char c = this.U;
        char c2 = this.V;
        if (c > c2) {
            return -1;
        }
        return (c * 31) + c2;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new o91(this.U, this.V, this.W);
    }

    public final String toString() {
        return this.U + ".." + this.V;
    }
}
