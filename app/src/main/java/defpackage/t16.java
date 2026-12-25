package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class t16 implements yr {
    public final kx4 U = new kx4();
    public final yx4 V = new yx4();
    public final Object W;

    public t16(Object obj) {
        this.W = obj;
    }

    public final void a(il7 il7Var, ev1 ev1Var) {
        Exception exc;
        kx4 kx4Var = this.U;
        int i = kx4Var.b;
        yx4 yx4Var = new yx4();
        int i2 = 0;
        int i3 = 0;
        while (true) {
            yx4 yx4Var2 = this.V;
            if (i2 >= i) {
                if (i3 != yx4Var2.b) {
                    al1.a("Applier operation size mismatch");
                }
                yx4Var2.d();
                kx4Var.b = 0;
                il7Var.g();
                return;
            }
            int i4 = i2 + 1;
            try {
                try {
                    switch (kx4Var.c(i2)) {
                        case 0:
                            il7Var.n();
                            i2 = i4;
                            break;
                        case 1:
                            int i5 = i3 + 1;
                            il7Var.d(yx4Var2.g(i3));
                            i3 = i5;
                            i2 = i4;
                            break;
                        case 2:
                            int i6 = i2 + 2;
                            i2 += 3;
                            il7Var.j(kx4Var.c(i4), kx4Var.c(i6));
                            break;
                        case 3:
                            int i7 = i2 + 2;
                            try {
                                int i8 = i2 + 3;
                                try {
                                    i2 += 4;
                                    il7Var.h(kx4Var.c(i4), kx4Var.c(i7), kx4Var.c(i8));
                                } catch (Exception e) {
                                    exc = e;
                                    i2 = i8;
                                }
                            } catch (Exception e2) {
                                exc = e2;
                                i2 = i7;
                            }
                            break;
                        case 4:
                            il7Var.a();
                            i2 = i4;
                            break;
                        case 5:
                            i2 += 2;
                            int i9 = i3 + 1;
                            il7Var.c(kx4Var.c(i4), yx4Var2.g(i3));
                            i3 = i9;
                            break;
                        case 6:
                            i2 += 2;
                            try {
                                kx4Var.c(i4);
                                int i10 = i3 + 1;
                                i3 = i10;
                            } catch (Exception e3) {
                                exc = e3;
                            }
                            break;
                        case 7:
                            int i11 = i3 + 1;
                            Object objG = yx4Var2.g(i3);
                            objG.getClass();
                            qj7.f(2, objG);
                            i3 += 2;
                            il7Var.m((n93) objG, yx4Var2.g(i11));
                            i2 = i4;
                            break;
                        case 8:
                            Object obj = il7Var.W;
                            if (obj instanceof fk1) {
                                fk1 fk1Var = (fk1) obj;
                                if (((ty4) ev1Var.f).m(fk1Var)) {
                                    fk1Var.g();
                                }
                            }
                            yx4Var.a(obj);
                            il7Var.e();
                            i2 = i4;
                            break;
                        default:
                            i2 = i4;
                            break;
                    }
                } catch (Exception e4) {
                    exc = e4;
                    i2 = i4;
                }
            } catch (Throwable th) {
                il7Var.g();
                throw th;
            }
            exc = e3;
            throw new hk1(yx4Var2, yx4Var, kx4Var, i2 - 1, exc);
        }
    }

    @Override // defpackage.yr
    public final void c(int i, Object obj) {
        kx4 kx4Var = this.U;
        kx4Var.a(5);
        kx4Var.a(i);
        this.V.a(obj);
    }

    @Override // defpackage.yr
    public final void d(Object obj) {
        this.U.a(1);
        this.V.a(obj);
    }

    @Override // defpackage.yr
    public final void e() {
        this.U.a(8);
    }

    @Override // defpackage.yr
    public final void f(int i, Object obj) {
        kx4 kx4Var = this.U;
        kx4Var.a(6);
        kx4Var.a(i);
        this.V.a(obj);
    }

    @Override // defpackage.yr
    public final void h(int i, int i2, int i3) {
        kx4 kx4Var = this.U;
        kx4Var.a(3);
        kx4Var.a(i);
        kx4Var.a(i2);
        kx4Var.a(i3);
    }

    @Override // defpackage.yr
    public final Object i() {
        return this.W;
    }

    @Override // defpackage.yr
    public final void j(int i, int i2) {
        kx4 kx4Var = this.U;
        kx4Var.a(2);
        kx4Var.a(i);
        kx4Var.a(i2);
    }

    @Override // defpackage.yr
    public final void m(n93 n93Var, Object obj) {
        this.U.a(7);
        yx4 yx4Var = this.V;
        yx4Var.a(n93Var);
        yx4Var.a(obj);
    }

    @Override // defpackage.yr
    public final void n() {
        this.U.a(0);
    }
}
