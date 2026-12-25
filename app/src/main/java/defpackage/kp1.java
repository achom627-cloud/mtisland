package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class kp1 implements rl6 {
    public final tl6 a;
    public final pb1 b;
    public final String c;

    public kp1(tl6 tl6Var, pb1 pb1Var) {
        pb1Var.getClass();
        this.a = tl6Var;
        this.b = pb1Var;
        this.c = tl6Var.a + '<' + pb1Var.d() + '>';
    }

    @Override // defpackage.rl6
    public final int a(String str) {
        str.getClass();
        return this.a.a(str);
    }

    @Override // defpackage.rl6
    public final String b() {
        return this.c;
    }

    @Override // defpackage.rl6
    public final c2a c() {
        return this.a.b;
    }

    @Override // defpackage.rl6
    public final int d() {
        return this.a.c;
    }

    @Override // defpackage.rl6
    public final String e(int i) {
        return this.a.e[i];
    }

    public final boolean equals(Object obj) {
        kp1 kp1Var = obj instanceof kp1 ? (kp1) obj : null;
        return kp1Var != null && this.a.equals(kp1Var.a) && oz3.d(kp1Var.b, this.b);
    }

    @Override // defpackage.rl6
    public final boolean f() {
        return false;
    }

    @Override // defpackage.rl6
    public final List getAnnotations() {
        return kr2.U;
    }

    @Override // defpackage.rl6
    public final boolean h() {
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode() + (this.b.hashCode() * 31);
    }

    @Override // defpackage.rl6
    public final List i(int i) {
        return this.a.g[i];
    }

    @Override // defpackage.rl6
    public final rl6 j(int i) {
        return this.a.f[i];
    }

    @Override // defpackage.rl6
    public final boolean k(int i) {
        return this.a.h[i];
    }

    public final String toString() {
        return "ContextDescriptor(kClass: " + this.b + ", original: " + this.a + ')';
    }
}
