package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class yd4 implements rl6 {
    public final rl6 a;

    public yd4(rl6 rl6Var) {
        this.a = rl6Var;
    }

    @Override // defpackage.rl6
    public final int a(String str) {
        str.getClass();
        Integer numU = y27.u(str);
        if (numU != null) {
            return numU.intValue();
        }
        ev2.o(str.concat(" is not a valid list index"));
        return 0;
    }

    @Override // defpackage.rl6
    public final c2a c() {
        return c37.c;
    }

    @Override // defpackage.rl6
    public final int d() {
        return 1;
    }

    @Override // defpackage.rl6
    public final String e(int i) {
        return String.valueOf(i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yd4)) {
            return false;
        }
        yd4 yd4Var = (yd4) obj;
        return oz3.d(this.a, yd4Var.a) && oz3.d(b(), yd4Var.b());
    }

    public final int hashCode() {
        return b().hashCode() + (this.a.hashCode() * 31);
    }

    @Override // defpackage.rl6
    public final List i(int i) {
        if (i >= 0) {
            return kr2.U;
        }
        e83.q(hi0.o(i, "Illegal index ", ", "), b(), " expects only non-negative indices");
        return null;
    }

    @Override // defpackage.rl6
    public final rl6 j(int i) {
        if (i >= 0) {
            return this.a;
        }
        e83.q(hi0.o(i, "Illegal index ", ", "), b(), " expects only non-negative indices");
        return null;
    }

    @Override // defpackage.rl6
    public final boolean k(int i) {
        if (i >= 0) {
            return false;
        }
        e83.q(hi0.o(i, "Illegal index ", ", "), b(), " expects only non-negative indices");
        return false;
    }

    public final String toString() {
        return b() + '(' + this.a + ')';
    }
}
