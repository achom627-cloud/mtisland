package defpackage;

import android.view.View;
import android.widget.Magnifier;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class sj4 extends ku4 implements ke3, kj2, qk6, l95 {
    public cq0 i0;
    public ub7 j0;
    public tm9 k0;
    public View l0;
    public dc2 m0;
    public zm4 n0;
    public mc2 p0;
    public tx3 r0;
    public o90 s0;
    public final ji5 o0 = new ji5(null, lo8.Z);
    public long q0 = 9205357640488583168L;

    public sj4(cq0 cq0Var, ub7 ub7Var, tm9 tm9Var) {
        this.i0 = cq0Var;
        this.j0 = ub7Var;
        this.k0 = tm9Var;
    }

    @Override // defpackage.ku4
    public final void P0() {
        Q();
        this.s0 = d58.a(0, null, null, 7);
        t7a.e(L0(), null, jr1.X, new yk3(this, null, 4), 1);
    }

    @Override // defpackage.l95
    public final void Q() {
        b79.a(this, new rj4(this, 0));
    }

    @Override // defpackage.ku4
    public final void Q0() {
        zm4 zm4Var = this.n0;
        if (zm4Var != null) {
            ((Magnifier) zm4Var.U).dismiss();
        }
        this.n0 = null;
    }

    @Override // defpackage.kj2
    public final void T(w64 w64Var) {
        w64Var.a();
        o90 o90Var = this.s0;
        if (o90Var != null) {
            o90Var.c(mm7.a);
        }
    }

    public final long X0() {
        if (this.p0 == null) {
            this.p0 = a5a.e(new rj4(this, 2));
        }
        mc2 mc2Var = this.p0;
        if (mc2Var != null) {
            return ((p95) mc2Var.getValue()).a;
        }
        return 9205357640488583168L;
    }

    public final void Y0() {
        zm4 zm4Var = this.n0;
        if (zm4Var != null) {
            ((Magnifier) zm4Var.U).dismiss();
        }
        View viewD = this.l0;
        if (viewD == null) {
            viewD = z99.d(this);
        }
        this.l0 = viewD;
        dc2 dc2Var = this.m0;
        if (dc2Var == null) {
            dc2Var = x99.h(this).s0;
        }
        this.m0 = dc2Var;
        this.n0 = new zm4(new Magnifier(viewD));
        a1();
    }

    public final void Z0() {
        dc2 dc2Var = this.m0;
        if (dc2Var == null) {
            dc2Var = x99.h(this).s0;
            this.m0 = dc2Var;
        }
        long j = ((p95) this.i0.n(dc2Var)).a;
        if ((j & 9223372034707292159L) == 9205357640488583168L || (X0() & 9223372034707292159L) == 9205357640488583168L) {
            this.q0 = 9205357640488583168L;
            zm4 zm4Var = this.n0;
            if (zm4Var != null) {
                ((Magnifier) zm4Var.U).dismiss();
                return;
            }
            return;
        }
        this.q0 = p95.h(X0(), j);
        if (this.n0 == null) {
            Y0();
        }
        zm4 zm4Var2 = this.n0;
        if (zm4Var2 != null) {
            long j2 = this.q0;
            Magnifier magnifier = (Magnifier) zm4Var2.U;
            if (!Float.isNaN(Float.NaN)) {
                magnifier.setZoom(Float.NaN);
            }
            if ((9205357640488583168L & 9223372034707292159L) != 9205357640488583168L) {
                magnifier.show(Float.intBitsToFloat((int) (j2 >> 32)), Float.intBitsToFloat((int) (j2 & 4294967295L)), Float.intBitsToFloat((int) (9205357640488583168L >> 32)), Float.intBitsToFloat((int) (4294967295L & 9205357640488583168L)));
            } else {
                magnifier.show(Float.intBitsToFloat((int) (j2 >> 32)), Float.intBitsToFloat((int) (4294967295L & j2)));
            }
        }
        a1();
    }

    public final void a1() {
        dc2 dc2Var;
        zm4 zm4Var = this.n0;
        if (zm4Var == null || (dc2Var = this.m0) == null) {
            return;
        }
        long jD = zm4Var.D();
        tx3 tx3Var = this.r0;
        if (tx3Var != null && jD == tx3Var.a) {
            return;
        }
        this.j0.n(new fh2(dc2Var.B(m6a.f(zm4Var.D()))));
        this.r0 = new tx3(zm4Var.D());
    }

    @Override // defpackage.qk6
    public final void m0(zk6 zk6Var) {
        zk6Var.b(tj4.a, new rj4(this, 1));
    }

    @Override // defpackage.ke3
    public final void z(z35 z35Var) {
        this.o0.setValue(z35Var);
    }
}
