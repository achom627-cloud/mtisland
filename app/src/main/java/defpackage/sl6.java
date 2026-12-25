package defpackage;

import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class sl6 implements rl6, xc0 {
    public final rl6 a;
    public final String b;
    public final Set c;

    public sl6(rl6 rl6Var) {
        rl6Var.getClass();
        this.a = rl6Var;
        this.b = rl6Var.b() + '?';
        this.c = hg9.a(rl6Var);
    }

    @Override // defpackage.rl6
    public final int a(String str) {
        str.getClass();
        return this.a.a(str);
    }

    @Override // defpackage.rl6
    public final String b() {
        return this.b;
    }

    @Override // defpackage.rl6
    public final c2a c() {
        return this.a.c();
    }

    @Override // defpackage.rl6
    public final int d() {
        return this.a.d();
    }

    @Override // defpackage.rl6
    public final String e(int i) {
        return this.a.e(i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof sl6) {
            return oz3.d(this.a, ((sl6) obj).a);
        }
        return false;
    }

    @Override // defpackage.rl6
    public final boolean f() {
        return this.a.f();
    }

    @Override // defpackage.xc0
    public final Set g() {
        return this.c;
    }

    @Override // defpackage.rl6
    public final List getAnnotations() {
        return this.a.getAnnotations();
    }

    @Override // defpackage.rl6
    public final boolean h() {
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode() * 31;
    }

    @Override // defpackage.rl6
    public final List i(int i) {
        return this.a.i(i);
    }

    @Override // defpackage.rl6
    public final rl6 j(int i) {
        return this.a.j(i);
    }

    @Override // defpackage.rl6
    public final boolean k(int i) {
        return this.a.k(i);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.a);
        sb.append('?');
        return sb.toString();
    }
}
