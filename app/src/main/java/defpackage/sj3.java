package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class sj3 extends ku4 implements kl1, m64, l95 {
    public hd7 i0;
    public int j0;
    public int k0;
    public boolean l0;
    public int m0;
    public int n0;
    public hd7 o0;
    public bk7 p0;

    @Override // defpackage.ob2
    public final void E0() {
        this.o0 = haa.c(this.i0, x99.h(this).t0);
        this.l0 = true;
        k8a.b(this);
    }

    @Override // defpackage.m64
    public final int I(ah4 ah4Var, nn4 nn4Var, int i) {
        Y0(ah4Var);
        int i2 = this.m0;
        if (i2 == this.n0) {
            return i2;
        }
        int iE0 = nn4Var.e0(i);
        int i3 = this.m0;
        int i4 = this.n0;
        if (iE0 < i3) {
            iE0 = i3;
        }
        return iE0 > i4 ? i4 : iE0;
    }

    @Override // defpackage.ku4
    public final boolean M0() {
        return false;
    }

    @Override // defpackage.ku4
    public final void P0() {
        m53 m53Var = (m53) d39.b(this, ol1.k);
        this.o0 = haa.c(this.i0, x99.h(this).t0);
        n53 n53Var = Z0().a.f;
        n63 n63Var = Z0().a.c;
        if (n63Var == null) {
            n63Var = n63.a0;
        }
        j63 j63Var = Z0().a.d;
        int i = j63Var != null ? j63Var.a : 0;
        k63 k63Var = Z0().a.e;
        this.p0 = ((o53) m53Var).b(n53Var, n63Var, i, k63Var != null ? k63Var.a : 65535);
        b79.a(this, new rj3(this, 0));
        this.l0 = true;
    }

    @Override // defpackage.l95
    public final void Q() {
        if (this.p0 != null) {
            b79.a(this, new rj3(this, 1));
        }
        this.l0 = true;
        k8a.b(this);
    }

    @Override // defpackage.ku4
    public final void Q0() {
        this.o0 = null;
        this.p0 = null;
        this.l0 = false;
    }

    public final void X0(vn4 vn4Var, hd7 hd7Var, m53 m53Var) {
        qc7 qc7Var = pa7.b(hd7Var, vn4Var, m53Var, 3, true).d;
        float fH = qc7Var.h(0);
        float fH2 = qc7Var.h(1);
        float fH3 = qc7Var.h(2);
        this.m0 = i3a.a(fH, fH2, fH3, this.j0, 1);
        this.n0 = i3a.a(fH, fH2, fH3, this.k0, Integer.MAX_VALUE);
    }

    public final void Y0(ah4 ah4Var) {
        if (this.l0) {
            X0(ah4Var, Z0(), (m53) d39.b(this, ol1.k));
            this.l0 = false;
        }
        int i = this.m0;
        this.m0 = i >= 0 ? i : 0;
        int i2 = this.n0;
        if (i2 == -1) {
            i2 = Integer.MAX_VALUE;
        }
        this.n0 = i2;
    }

    public final hd7 Z0() {
        hd7 hd7Var = this.o0;
        if (hd7Var != null) {
            return hd7Var;
        }
        throw j33.d("Resolved style is not set.");
    }

    @Override // defpackage.ob2, defpackage.oq5
    public final void a() {
        this.l0 = true;
        k8a.b(this);
    }

    @Override // defpackage.m64
    public final un4 e(vn4 vn4Var, nn4 nn4Var, long j) {
        if (this.l0) {
            X0(vn4Var, Z0(), (m53) d39.b(this, ol1.k));
            this.l0 = false;
        }
        int i = this.m0;
        int iC = i != -1 ? xu9.c(i, in1.i(j), in1.g(j)) : in1.i(j);
        int i2 = this.n0;
        tl5 tl5VarE = nn4Var.e(in1.a(j, 0, 0, iC, i2 != -1 ? xu9.c(i2, in1.i(j), in1.g(j)) : in1.g(j), 3));
        return vn4Var.p0(tl5VarE.U, tl5VarE.V, lr2.U, new d0(tl5VarE, 6));
    }

    @Override // defpackage.m64
    public final int r(ah4 ah4Var, nn4 nn4Var, int i) {
        Y0(ah4Var);
        int i2 = this.m0;
        int i3 = this.n0;
        if (i2 == i3) {
            return i3;
        }
        int iG = nn4Var.g(i);
        int i4 = this.m0;
        int i5 = this.n0;
        if (iG < i4) {
            iG = i4;
        }
        return iG > i5 ? i5 : iG;
    }
}
