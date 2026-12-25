package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class b94 implements a94 {
    public final /* synthetic */ ug5 a;
    public final /* synthetic */ boolean b;

    public b94(ug5 ug5Var, boolean z) {
        this.a = ug5Var;
        this.b = z;
    }

    @Override // defpackage.a94
    public final int a() {
        ug5 ug5Var = this.a;
        return (int) (ug5Var.l().e == vd5.U ? ug5Var.l().i() & 4294967295L : ug5Var.l().i() >> 32);
    }

    @Override // defpackage.a94
    public final float b() {
        return l89.c(this.a);
    }

    @Override // defpackage.a94
    public final Object c(int i, e10 e10Var) {
        Object objS = ug5.s(this.a, i, e10Var);
        return objS == hr1.U ? objS : mm7.a;
    }

    @Override // defpackage.a94
    public final ve1 d() {
        boolean z = this.b;
        ug5 ug5Var = this.a;
        return z ? new ve1(ug5Var.m(), 1) : new ve1(1, ug5Var.m());
    }

    @Override // defpackage.a94
    public final int e() {
        ug5 ug5Var = this.a;
        return (-ug5Var.l().f) + ug5Var.l().d;
    }

    @Override // defpackage.a94
    public final float f() {
        ug5 ug5Var = this.a;
        return wg5.a(ug5Var.l(), ug5Var.m());
    }
}
