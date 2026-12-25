package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ku5 implements rl6 {
    public final String a;
    public final hu5 b;

    public ku5(String str, hu5 hu5Var) {
        hu5Var.getClass();
        this.a = str;
        this.b = hu5Var;
    }

    @Override // defpackage.rl6
    public final int a(String str) {
        str.getClass();
        g();
        throw null;
    }

    @Override // defpackage.rl6
    public final String b() {
        return this.a;
    }

    @Override // defpackage.rl6
    public final c2a c() {
        return this.b;
    }

    @Override // defpackage.rl6
    public final int d() {
        return 0;
    }

    @Override // defpackage.rl6
    public final String e(int i) {
        g();
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ku5)) {
            return false;
        }
        ku5 ku5Var = (ku5) obj;
        return this.a.equals(ku5Var.a) && oz3.d(this.b, ku5Var.b);
    }

    public final void g() {
        throw new IllegalStateException(kq5.q(new StringBuilder("Primitive descriptor "), this.a, " does not have elements"));
    }

    public final int hashCode() {
        return (this.b.hashCode() * 31) + this.a.hashCode();
    }

    @Override // defpackage.rl6
    public final List i(int i) {
        g();
        throw null;
    }

    @Override // defpackage.rl6
    public final rl6 j(int i) {
        g();
        throw null;
    }

    @Override // defpackage.rl6
    public final boolean k(int i) {
        g();
        throw null;
    }

    public final String toString() {
        return "PrimitiveDescriptor(" + this.a + ')';
    }
}
