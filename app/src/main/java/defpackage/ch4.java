package defpackage;

import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ch4 extends ah4 implements nn4 {
    public final z35 o0;
    public LinkedHashMap q0;
    public un4 s0;
    public final ux4 t0;
    public long p0 = 0;
    public final dh4 r0 = new dh4(this);

    public ch4(z35 z35Var) {
        this.o0 = z35Var;
        ux4 ux4Var = z85.a;
        this.t0 = new ux4();
    }

    public static final void U0(ch4 ch4Var, un4 un4Var) {
        LinkedHashMap linkedHashMap;
        if (un4Var != null) {
            ch4Var.q0((((long) un4Var.b()) & 4294967295L) | (((long) un4Var.c()) << 32));
        } else {
            ch4Var.q0(0L);
        }
        if (!oz3.d(ch4Var.s0, un4Var) && un4Var != null && ((((linkedHashMap = ch4Var.q0) != null && !linkedHashMap.isEmpty()) || !un4Var.a().isEmpty()) && !oz3.d(un4Var.a(), ch4Var.q0))) {
            gh4 gh4Var = ch4Var.o0.o0.A0.q;
            gh4Var.getClass();
            gh4Var.m0.f();
            LinkedHashMap linkedHashMap2 = ch4Var.q0;
            if (linkedHashMap2 == null) {
                linkedHashMap2 = new LinkedHashMap();
                ch4Var.q0 = linkedHashMap2;
            }
            linkedHashMap2.clear();
            linkedHashMap2.putAll(un4Var.a());
        }
        ch4Var.s0 = un4Var;
    }

    @Override // defpackage.ah4
    public final ah4 B0() {
        z35 z35Var = this.o0.p0;
        if (z35Var != null) {
            return z35Var.d1();
        }
        return null;
    }

    @Override // defpackage.ah4
    public final c64 C0() {
        return this.r0;
    }

    @Override // defpackage.ah4
    public final boolean E0() {
        return this.s0 != null;
    }

    @Override // defpackage.ah4
    public final u64 L0() {
        return this.o0.o0;
    }

    @Override // defpackage.ah4
    public final un4 M0() {
        un4 un4Var = this.s0;
        if (un4Var != null) {
            return un4Var;
        }
        throw uq1.f("LookaheadDelegate has not been measured yet when measureResult is requested.");
    }

    @Override // defpackage.ah4
    public final ah4 N0() {
        z35 z35Var = this.o0.q0;
        if (z35Var != null) {
            return z35Var.d1();
        }
        return null;
    }

    @Override // defpackage.ah4
    public final long O0() {
        return this.p0;
    }

    @Override // defpackage.ah4
    public final void S0() {
        n0(this.p0, 0.0f, null);
    }

    public void V0() {
        M0().d();
    }

    public final void W0(long j) {
        if (!lx3.b(this.p0, j)) {
            this.p0 = j;
            z35 z35Var = this.o0;
            gh4 gh4Var = z35Var.o0.A0.q;
            if (gh4Var != null) {
                gh4Var.z0();
            }
            ah4.Q0(z35Var);
        }
        if (this.i0) {
            return;
        }
        z0(M0());
    }

    public final long X0(ch4 ch4Var, boolean z) {
        long jD = 0;
        while (!this.equals(ch4Var)) {
            if (!this.f0 || !z) {
                jD = lx3.d(jD, this.p0);
            }
            z35 z35Var = this.o0.q0;
            z35Var.getClass();
            this = z35Var.d1();
            this.getClass();
        }
        return jD;
    }

    @Override // defpackage.dc2
    public final float b() {
        return this.o0.b();
    }

    @Override // defpackage.fz3
    public final d64 getLayoutDirection() {
        return this.o0.o0.t0;
    }

    @Override // defpackage.tl5, defpackage.nn4
    public final Object l() {
        return this.o0.l();
    }

    @Override // defpackage.tl5
    public final void n0(long j, float f, z83 z83Var) {
        W0(j);
        if (this.h0) {
            return;
        }
        V0();
    }

    @Override // defpackage.dc2
    public final float o() {
        return this.o0.o();
    }

    @Override // defpackage.ah4, defpackage.fz3
    public final boolean v() {
        return true;
    }
}
