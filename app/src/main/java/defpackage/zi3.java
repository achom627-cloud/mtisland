package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class zi3 implements rl6 {
    public final String a;
    public final rl6 b;
    public final rl6 c;

    public zi3(String str, rl6 rl6Var, rl6 rl6Var2) {
        this.a = str;
        this.b = rl6Var;
        this.c = rl6Var2;
    }

    @Override // defpackage.rl6
    public final int a(String str) {
        str.getClass();
        Integer numU = y27.u(str);
        if (numU != null) {
            return numU.intValue();
        }
        ev2.o(str.concat(" is not a valid map index"));
        return 0;
    }

    @Override // defpackage.rl6
    public final String b() {
        return this.a;
    }

    @Override // defpackage.rl6
    public final c2a c() {
        return c37.d;
    }

    @Override // defpackage.rl6
    public final int d() {
        return 2;
    }

    @Override // defpackage.rl6
    public final String e(int i) {
        return String.valueOf(i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zi3)) {
            return false;
        }
        zi3 zi3Var = (zi3) obj;
        return this.a.equals(zi3Var.a) && this.b.equals(zi3Var.b) && this.c.equals(zi3Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    @Override // defpackage.rl6
    public final List i(int i) {
        if (i >= 0) {
            return kr2.U;
        }
        ev2.g(kq5.q(hi0.o(i, "Illegal index ", ", "), this.a, " expects only non-negative indices"));
        return null;
    }

    @Override // defpackage.rl6
    public final rl6 j(int i) {
        if (i < 0) {
            ev2.g(kq5.q(hi0.o(i, "Illegal index ", ", "), this.a, " expects only non-negative indices"));
            return null;
        }
        int i2 = i % 2;
        if (i2 == 0) {
            return this.b;
        }
        if (i2 == 1) {
            return this.c;
        }
        ev2.r("Unreached");
        return null;
    }

    @Override // defpackage.rl6
    public final boolean k(int i) {
        if (i >= 0) {
            return false;
        }
        ev2.g(kq5.q(hi0.o(i, "Illegal index ", ", "), this.a, " expects only non-negative indices"));
        return false;
    }

    public final String toString() {
        return this.a + '(' + this.b + ", " + this.c + ')';
    }
}
