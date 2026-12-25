package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class dw6 {
    public hw6 a;
    public long b;
    public boolean c;
    public int d;

    public dw6(long j, hw6 hw6Var) {
        int iA;
        int iNumberOfTrailingZeros;
        this.a = hw6Var;
        this.b = j;
        ri6 ri6Var = iw6.a;
        if (j != 0) {
            hw6 hw6VarD = d();
            long j2 = hw6VarD.W;
            long[] jArr = hw6VarD.X;
            if (jArr != null) {
                j = jArr[0];
            } else {
                long j3 = hw6VarD.V;
                if (j3 != 0) {
                    iNumberOfTrailingZeros = Long.numberOfTrailingZeros(j3);
                } else {
                    long j4 = hw6VarD.U;
                    if (j4 != 0) {
                        j2 += 64;
                        iNumberOfTrailingZeros = Long.numberOfTrailingZeros(j4);
                    }
                }
                j = ((long) iNumberOfTrailingZeros) + j2;
            }
            synchronized (iw6.c) {
                iA = iw6.f.a(j);
            }
        } else {
            iA = -1;
        }
        this.d = iA;
    }

    public static void q(dw6 dw6Var) {
        iw6.b.U(dw6Var);
    }

    public final void a() {
        synchronized (iw6.c) {
            b();
            p();
        }
    }

    public void b() {
        iw6.d = iw6.d.c(g());
    }

    public abstract void c();

    public hw6 d() {
        return this.a;
    }

    public abstract z83 e();

    public abstract boolean f();

    public long g() {
        return this.b;
    }

    public int h() {
        return 0;
    }

    public abstract z83 i();

    public final dw6 j() {
        uu4 uu4Var = iw6.b;
        dw6 dw6Var = (dw6) uu4Var.A();
        uu4Var.U(this);
        return dw6Var;
    }

    public abstract void k();

    public abstract void l();

    public abstract void m();

    public abstract void n(zz6 zz6Var);

    public final void o() {
        int i = this.d;
        if (i >= 0) {
            iw6.u(i);
            this.d = -1;
        }
    }

    public void p() {
        o();
    }

    public void r(hw6 hw6Var) {
        this.a = hw6Var;
    }

    public void s(long j) {
        this.b = j;
    }

    public void t(int i) {
        throw new IllegalStateException("Updating write count is not supported for this snapshot");
    }

    public abstract dw6 u(z83 z83Var);
}
