package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
final class nc2 extends q00<pc2> {
    public final x83 b;
    public final long c;
    public final long d;
    public final a37 e;
    public final a37 f;
    public final float g;
    public final z83 h;
    public final float i;
    public final float j;

    public nc2(float f, float f2, float f3, long j, long j2, x83 x83Var, z83 z83Var, a37 a37Var, a37 a37Var2) {
        this.b = x83Var;
        this.c = j;
        this.d = j2;
        this.e = a37Var;
        this.f = a37Var2;
        this.g = f;
        this.h = z83Var;
        this.i = f2;
        this.j = f3;
    }

    @Override // defpackage.qu4
    public final ku4 d() {
        return new pc2(this.g, this.i, this.j, this.c, this.d, this.b, this.h, this.e, this.f);
    }

    @Override // defpackage.q00
    public final boolean equals(Object obj) {
        if (!super.equals(obj) || !(obj instanceof nc2)) {
            return false;
        }
        nc2 nc2Var = (nc2) obj;
        return this.b == nc2Var.b && this.h == nc2Var.h;
    }

    @Override // defpackage.qu4
    public final void g(ku4 ku4Var) {
        pc2 pc2Var = (pc2) ku4Var;
        long j = pc2Var.k0;
        nc0 nc0Var = pc2Var.C0;
        long j2 = this.c;
        if (!ef1.d(j, j2)) {
            pc2Var.k0 = j2;
            df9.h(nc0Var);
        }
        long j3 = pc2Var.l0;
        long j4 = this.d;
        if (!ef1.d(j3, j4)) {
            pc2Var.l0 = j4;
            df9.h(nc0Var);
        }
        a37 a37Var = pc2Var.m0;
        a37 a37Var2 = this.e;
        if (!oz3.d(a37Var, a37Var2)) {
            pc2Var.m0 = a37Var2;
            nc0Var.X0();
        }
        a37 a37Var3 = pc2Var.n0;
        a37 a37Var4 = this.f;
        if (!oz3.d(a37Var3, a37Var4)) {
            pc2Var.n0 = a37Var4;
            nc0Var.X0();
        }
        float f = pc2Var.o0;
        float f2 = this.g;
        if (!ch2.b(f, f2)) {
            pc2Var.o0 = f2;
            nc0Var.X0();
        }
        float f3 = pc2Var.p0;
        float f4 = this.i;
        if (!ch2.b(f3, f4)) {
            pc2Var.p0 = f4;
            pc2Var.a1();
        }
        float f5 = pc2Var.q0;
        float f6 = this.j;
        if (!ch2.b(f5, f6)) {
            pc2Var.q0 = f6;
            pc2Var.a1();
        }
        x83 x83Var = pc2Var.x0;
        z83 z83Var = this.h;
        x83 x83Var2 = this.b;
        if (x83Var == x83Var2 && pc2Var.y0 == z83Var) {
            return;
        }
        pc2Var.x0 = x83Var2;
        pc2Var.y0 = z83Var;
        nc0Var.X0();
    }

    @Override // defpackage.q00
    public final int hashCode() {
        return this.h.hashCode() + ((this.b.hashCode() + (super.hashCode() * 31)) * 31);
    }
}
