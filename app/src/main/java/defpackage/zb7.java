package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class zb7 extends ku4 implements kl1, m64 {
    public final hd7 i0;
    public bk7 j0;
    public xb7 k0;

    public zb7(hd7 hd7Var) {
        this.i0 = hd7Var;
    }

    @Override // defpackage.ob2
    public final void E0() {
        xb7 xb7Var = this.k0;
        if (xb7Var != null) {
            xb7.a(xb7Var, x99.h(this).t0, null, null, 30);
        }
        k8a.b(this);
    }

    @Override // defpackage.ku4
    public final boolean M0() {
        return false;
    }

    @Override // defpackage.ku4
    public final void P0() {
        hd7 hd7VarC = haa.c(this.i0, x99.h(this).t0);
        m53 m53Var = (m53) d39.b(this, ol1.k);
        X0(hd7VarC, m53Var);
        d64 d64Var = x99.h(this).t0;
        dc2 dc2Var = x99.h(this).s0;
        bk7 bk7Var = this.j0;
        if (bk7Var == null) {
            throw j33.d("Font resolution state is not set.");
        }
        this.k0 = new xb7(d64Var, dc2Var, m53Var, hd7VarC, bk7Var.getValue());
    }

    @Override // defpackage.ku4
    public final void Q0() {
        this.j0 = null;
        this.k0 = null;
    }

    public final void X0(hd7 hd7Var, m53 m53Var) {
        px6 px6Var = hd7Var.a;
        n53 n53Var = px6Var.f;
        n63 n63Var = px6Var.c;
        if (n63Var == null) {
            n63Var = n63.a0;
        }
        j63 j63Var = px6Var.d;
        int i = j63Var != null ? j63Var.a : 0;
        k63 k63Var = px6Var.e;
        this.j0 = ((o53) m53Var).b(n53Var, n63Var, i, k63Var != null ? k63Var.a : 65535);
        k8a.b(this);
    }

    @Override // defpackage.ob2, defpackage.oq5
    public final void a() {
        xb7 xb7Var = this.k0;
        if (xb7Var != null) {
            xb7.a(xb7Var, null, x99.h(this).s0, null, 29);
        }
        k8a.b(this);
    }

    @Override // defpackage.m64
    public final un4 e(vn4 vn4Var, nn4 nn4Var, long j) {
        xb7 xb7Var = this.k0;
        if (xb7Var == null) {
            throw j33.d("Min size state is not set.");
        }
        ji5 ji5Var = xb7Var.f;
        bk7 bk7Var = this.j0;
        if (bk7Var == null) {
            throw j33.d("Font resolution state is not set.");
        }
        Object value = bk7Var.getValue();
        if (!oz3.d(value, xb7Var.e)) {
            xb7Var.e = value;
            ji5Var.setValue(Boolean.TRUE);
        }
        if (((Boolean) ji5Var.getValue()).booleanValue()) {
            xb7Var.g = pa7.a(xb7Var.d, xb7Var.b, xb7Var.c);
            ji5Var.setValue(Boolean.FALSE);
        }
        long j2 = xb7Var.g;
        tl5 tl5VarE = nn4Var.e(jn1.e(j, jn1.b((int) (j2 >> 32), 0, (int) (j2 & 4294967295L), 0, 10)));
        return vn4Var.p0(tl5VarE.U, tl5VarE.V, lr2.U, new d0(tl5VarE, 24));
    }
}
