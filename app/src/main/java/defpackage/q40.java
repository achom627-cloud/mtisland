package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class q40 extends ku4 implements m64, qk6 {
    public z83 i0;

    public q40(z83 z83Var) {
        this.i0 = z83Var;
    }

    @Override // defpackage.ku4
    public final boolean M0() {
        return false;
    }

    @Override // defpackage.m64
    public final un4 e(vn4 vn4Var, nn4 nn4Var, long j) {
        tl5 tl5VarE = nn4Var.e(j);
        return vn4Var.p0(tl5VarE.U, tl5VarE.V, lr2.U, new n(14, tl5VarE, this));
    }

    @Override // defpackage.qk6
    public final boolean j() {
        return false;
    }

    @Override // defpackage.qk6
    public final void m0(zk6 zk6Var) {
        mo6 mo6Var;
        boolean z;
        z35 z35VarF = x99.f(this, 2);
        if (z35VarF.H0) {
            mo6Var = z35VarF.D0;
            z = z35VarF.G0;
        } else {
            v66 v66Var = j89.a;
            if (v66Var == null) {
                j89.a = new v66();
            } else {
                v66Var.a();
            }
            v66 v66Var2 = j89.a;
            v66Var2.getClass();
            v66Var2.n0 = z35VarF.o0.s0;
            v66Var2.l0 = m6a.f(z35VarF.W);
            dw6 dw6VarD = x4a.d();
            z83 z83VarE = dw6VarD != null ? dw6VarD.e() : null;
            dw6 dw6VarE = x4a.e(dw6VarD);
            try {
                this.i0.n(v66Var2);
                x4a.g(dw6VarD, dw6VarE, z83VarE);
                mo6Var = v66Var2.i0;
                z = v66Var2.j0;
            } catch (Throwable th) {
                x4a.g(dw6VarD, dw6VarE, z83VarE);
                throw th;
            }
        }
        if (z) {
            xk6.l(zk6Var, mo6Var);
        }
    }

    public final String toString() {
        return "BlockGraphicsLayerModifier(block=" + this.i0 + ")";
    }
}
