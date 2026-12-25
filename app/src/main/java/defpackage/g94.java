package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class g94 extends ku4 implements qk6 {
    public x83 i0;
    public a94 j0;
    public vd5 k0;
    public boolean l0;
    public le6 m0;
    public final e94 n0 = new e94(this, 0);
    public e94 o0;

    public g94(x83 x83Var, a94 a94Var, vd5 vd5Var, boolean z) {
        this.i0 = x83Var;
        this.j0 = a94Var;
        this.k0 = vd5Var;
        this.l0 = z;
        X0();
    }

    @Override // defpackage.ku4
    public final boolean M0() {
        return false;
    }

    public final void X0() {
        this.m0 = new le6(new f94(this, 0), new f94(this, 1));
        this.o0 = this.l0 ? new e94(this, 1) : null;
    }

    @Override // defpackage.qk6
    public final void m0(zk6 zk6Var) {
        xk6.n(zk6Var);
        zk6Var.b(wk6.P, this.n0);
        vd5 vd5Var = this.k0;
        le6 le6Var = this.m0;
        if (vd5Var == vd5.U) {
            if (le6Var == null) {
                oz3.i("scrollAxisRange");
                throw null;
            }
            yk6 yk6Var = wk6.w;
            o34 o34Var = xk6.a[13];
            yk6Var.getClass();
            zk6Var.b(yk6Var, le6Var);
        } else {
            if (le6Var == null) {
                oz3.i("scrollAxisRange");
                throw null;
            }
            yk6 yk6Var2 = wk6.v;
            o34 o34Var2 = xk6.a[12];
            yk6Var2.getClass();
            zk6Var.b(yk6Var2, le6Var);
        }
        e94 e94Var = this.o0;
        if (e94Var != null) {
            zk6Var.b(mk6.f, new l1(null, e94Var));
        }
        zk6Var.b(mk6.C, new l1(null, new wv5(21, new f94(this, 2))));
        ve1 ve1VarD = this.j0.d();
        yk6 yk6Var3 = wk6.f;
        o34 o34Var3 = xk6.a[24];
        yk6Var3.getClass();
        zk6Var.b(yk6Var3, ve1VarD);
    }
}
