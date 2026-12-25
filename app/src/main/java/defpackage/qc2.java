package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
final class qc2 extends b10<rc2> {
    public final x83 b;
    public final z83 c;
    public final long d;
    public final long e;
    public final a37 f;
    public final a37 g;
    public final float h;
    public final float i;
    public final float j;
    public final float k;

    public qc2(float f, float f2, float f3, float f4, long j, long j2, x83 x83Var, z83 z83Var, a37 a37Var, a37 a37Var2) {
        this.b = x83Var;
        this.c = z83Var;
        this.d = j;
        this.e = j2;
        this.f = a37Var;
        this.g = a37Var2;
        this.h = f;
        this.i = f2;
        this.j = f3;
        this.k = f4;
    }

    @Override // defpackage.qu4
    public final ku4 d() {
        return new rc2(this.i, this.h, this.j, this.k, this.d, this.e, this.b, this.c, this.f, this.g);
    }

    @Override // defpackage.b10
    public final boolean equals(Object obj) {
        if (!super.equals(obj) || !(obj instanceof qc2)) {
            return false;
        }
        qc2 qc2Var = (qc2) obj;
        return ch2.b(this.i, qc2Var.i) && this.b == qc2Var.b && this.c == qc2Var.c;
    }

    @Override // defpackage.qu4
    public final void g(ku4 ku4Var) {
        rc2 rc2Var = (rc2) ku4Var;
        long j = rc2Var.k0;
        nc0 nc0Var = rc2Var.A0;
        long j2 = this.d;
        if (!ef1.d(j, j2)) {
            rc2Var.k0 = j2;
            df9.h(nc0Var);
        }
        long j3 = rc2Var.l0;
        long j4 = this.e;
        if (!ef1.d(j3, j4)) {
            rc2Var.l0 = j4;
            df9.h(nc0Var);
        }
        a37 a37Var = rc2Var.m0;
        a37 a37Var2 = this.f;
        if (!oz3.d(a37Var, a37Var2)) {
            rc2Var.m0 = a37Var2;
            nc0Var.X0();
        }
        a37 a37Var3 = rc2Var.n0;
        a37 a37Var4 = this.g;
        if (!oz3.d(a37Var3, a37Var4)) {
            rc2Var.n0 = a37Var4;
            nc0Var.X0();
        }
        float f = rc2Var.o0;
        float f2 = this.h;
        if (!ch2.b(f, f2)) {
            rc2Var.o0 = f2;
            nc0Var.X0();
        }
        float f3 = rc2Var.p0;
        float f4 = this.j;
        if (!ch2.b(f3, f4)) {
            rc2Var.p0 = f4;
            rc2Var.b1();
            nc0Var.X0();
        }
        float f5 = rc2Var.q0;
        float f6 = this.k;
        if (!ch2.b(f5, f6)) {
            rc2Var.q0 = f6;
            rc2Var.b1();
            nc0Var.X0();
        }
        float f7 = rc2Var.y0;
        float f8 = this.i;
        if (!ch2.b(f7, f8)) {
            rc2Var.y0 = f8;
            df9.h(nc0Var);
        }
        x83 x83Var = rc2Var.w0;
        z83 z83Var = this.c;
        x83 x83Var2 = this.b;
        if (x83Var == x83Var2 && rc2Var.x0 == z83Var) {
            return;
        }
        rc2Var.w0 = x83Var2;
        rc2Var.x0 = z83Var;
        nc0Var.X0();
    }

    @Override // defpackage.b10
    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + kq5.d(this.i, super.hashCode() * 31, 31)) * 31);
    }
}
