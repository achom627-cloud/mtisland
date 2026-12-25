package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class cf6 extends qb2 implements kl1, l95 {
    public lf6 k0;
    public vd5 l0;
    public boolean m0;
    public v03 n0;
    public nx4 o0;
    public m80 p0;
    public boolean q0;
    public ie r0;
    public kf6 s0;
    public ob2 t0;
    public je u0;
    public ie v0;
    public boolean w0;

    @Override // defpackage.ob2
    public final void E0() {
        boolean zB1 = b1();
        if (this.w0 != zB1) {
            this.w0 = zB1;
            lf6 lf6Var = this.k0;
            vd5 vd5Var = this.l0;
            boolean z = this.q0;
            ie ieVar = z ? this.v0 : this.r0;
            c1(ieVar, this.p0, this.n0, this.o0, vd5Var, lf6Var, z, this.m0);
        }
    }

    @Override // defpackage.ku4
    public final boolean M0() {
        return false;
    }

    @Override // defpackage.ku4
    public final void P0() {
        this.w0 = b1();
        a1();
        if (this.s0 == null) {
            lf6 lf6Var = this.k0;
            ie ieVar = this.q0 ? this.v0 : this.r0;
            kf6 kf6Var = new kf6(ieVar, this.p0, this.n0, this.o0, this.l0, lf6Var, this.m0, this.w0);
            X0(kf6Var);
            this.s0 = kf6Var;
        }
    }

    @Override // defpackage.l95
    public final void Q() {
        je jeVar = (je) d39.b(this, kf5.a);
        if (oz3.d(jeVar, this.u0)) {
            return;
        }
        this.u0 = jeVar;
        this.v0 = null;
        ob2 ob2Var = this.t0;
        if (ob2Var != null) {
            Y0(ob2Var);
        }
        this.t0 = null;
        a1();
        kf6 kf6Var = this.s0;
        if (kf6Var != null) {
            lf6 lf6Var = this.k0;
            vd5 vd5Var = this.l0;
            ie ieVar = this.q0 ? this.v0 : this.r0;
            kf6Var.s1(ieVar, this.p0, this.n0, this.o0, vd5Var, lf6Var, this.m0, this.w0);
        }
    }

    @Override // defpackage.ku4
    public final void Q0() {
        ob2 ob2Var = this.t0;
        if (ob2Var != null) {
            Y0(ob2Var);
        }
    }

    public final void a1() {
        ob2 ob2Var = this.t0;
        if (ob2Var != null) {
            if (((ku4) ob2Var).U.h0) {
                return;
            }
            X0(ob2Var);
            return;
        }
        if (this.q0) {
            b79.a(this, new fa5(14, this));
        }
        ie ieVar = this.q0 ? this.v0 : this.r0;
        if (ieVar != null) {
            g27 g27Var = ieVar.i;
            if (g27Var.U.h0) {
                return;
            }
            X0(g27Var);
            this.t0 = g27Var;
        }
    }

    public final boolean b1() {
        return (this.h0 ? x99.h(this).t0 : d64.U) != d64.V || this.l0 == vd5.U;
    }

    public final void c1(ie ieVar, m80 m80Var, v03 v03Var, nx4 nx4Var, vd5 vd5Var, lf6 lf6Var, boolean z, boolean z2) {
        boolean z3;
        this.k0 = lf6Var;
        this.l0 = vd5Var;
        boolean z4 = true;
        if (this.q0 != z) {
            this.q0 = z;
            z3 = true;
        } else {
            z3 = false;
        }
        if (oz3.d(this.r0, ieVar)) {
            z4 = false;
        } else {
            this.r0 = ieVar;
        }
        if (z3 || (z4 && !z)) {
            ob2 ob2Var = this.t0;
            if (ob2Var != null) {
                Y0(ob2Var);
            }
            this.t0 = null;
            a1();
        }
        this.m0 = z2;
        this.n0 = v03Var;
        this.o0 = nx4Var;
        this.p0 = m80Var;
        boolean zB1 = b1();
        this.w0 = zB1;
        kf6 kf6Var = this.s0;
        if (kf6Var != null) {
            kf6Var.s1(this.q0 ? this.v0 : this.r0, m80Var, v03Var, nx4Var, vd5Var, lf6Var, z2, zB1);
        }
    }
}
