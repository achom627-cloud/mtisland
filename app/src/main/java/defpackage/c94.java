package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class c94 implements a94 {
    public final mc2 a;
    public final /* synthetic */ v94 b;
    public final /* synthetic */ boolean c;

    public c94(v94 v94Var, boolean z) {
        this.b = v94Var;
        this.c = z;
        this.a = a5a.e(new fj2(v94Var, 4));
    }

    @Override // defpackage.a94
    public final int a() {
        v94 v94Var = this.b;
        return (int) (v94Var.j().p == vd5.U ? v94Var.j().i() & 4294967295L : v94Var.j().i() >> 32);
    }

    @Override // defpackage.a94
    public final float b() {
        v94 v94Var = this.b;
        return (v94Var.h() * 500) + v94Var.i();
    }

    @Override // defpackage.a94
    public final Object c(int i, e10 e10Var) {
        e26 e26Var = v94.y;
        Object objL = this.b.l(i, 0, e10Var);
        return objL == hr1.U ? objL : mm7.a;
    }

    @Override // defpackage.a94
    public final ve1 d() {
        boolean z = this.c;
        mc2 mc2Var = this.a;
        return z ? new ve1(((Number) mc2Var.getValue()).intValue(), 1) : new ve1(1, ((Number) mc2Var.getValue()).intValue());
    }

    @Override // defpackage.a94
    public final int e() {
        v94 v94Var = this.b;
        return (-v94Var.j().m) + v94Var.j().q;
    }

    @Override // defpackage.a94
    public final float f() {
        v94 v94Var = this.b;
        int iH = v94Var.h();
        int i = v94Var.i();
        return v94Var.c() ? (iH * 500) + i + 100.0f : (iH * 500) + i;
    }
}
