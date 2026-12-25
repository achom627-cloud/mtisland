package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class uu3 extends qb2 implements kl1 {
    public boolean k0;
    public boolean l0;
    public nx4 m0;
    public float n0 = 2.0f;
    public float o0 = 1.0f;
    public boolean p0;
    public dz6 q0;
    public ma7 r0;
    public lj s0;
    public mo6 t0;
    public final lj u0;
    public final nc0 v0;

    public uu3(boolean z, boolean z2, nx4 nx4Var, ma7 ma7Var, mo6 mo6Var) {
        this.k0 = z;
        this.l0 = z2;
        this.m0 = nx4Var;
        this.r0 = ma7Var;
        this.t0 = mo6Var;
        this.u0 = new lj(new ch2((this.p0 && z) ? 2.0f : 1.0f), hv9.c, null, 12);
        nc0 nc0Var = new nc0(new oc0(), new ip1(28, this));
        X0(nc0Var);
        this.v0 = nc0Var;
    }

    public static final Object a1(uu3 uu3Var, e67 e67Var) throws Throwable {
        uu3Var.p0 = false;
        uu3Var.m0.a.a(new gr(11, new ArrayList(), uu3Var), e67Var);
        return hr1.U;
    }

    @Override // defpackage.ku4
    public final boolean M0() {
        return false;
    }

    @Override // defpackage.ku4
    public final void P0() {
        long j;
        this.q0 = t7a.e(L0(), null, null, new tu3(this, null, 2), 3);
        if (this.s0 == null) {
            ma7 ma7VarS = this.r0;
            if (ma7VarS == null) {
                ma7VarS = cn2.s(((hn4) d39.b(this, jn4.a)).a, (bd7) d39.b(this, cd7.a));
            }
            boolean z = this.k0;
            boolean z2 = this.l0;
            boolean z3 = this.p0;
            if (!z) {
                j = ma7VarS.n;
            } else if (z2) {
                j = ma7VarS.o;
            } else {
                j = z3 ? ma7VarS.l : ma7VarS.m;
            }
            this.s0 = new lj(new ef1(j), new oj7(yj.d0, new tk(1, ef1.g(j))), null, 12);
        }
    }

    public final void b1() {
        rp1 rp1Var = null;
        t7a.e(L0(), null, null, new tu3(this, rp1Var, 0), 3);
        t7a.e(L0(), null, null, new tu3(this, rp1Var, 1), 3);
    }
}
