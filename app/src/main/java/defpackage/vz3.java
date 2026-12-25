package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class vz3 implements vn4, fz3 {
    public final /* synthetic */ fz3 U;
    public final d64 V;

    public vz3(fz3 fz3Var, d64 d64Var) {
        this.U = fz3Var;
        this.V = d64Var;
    }

    @Override // defpackage.dc2
    public final long A(float f) {
        return this.U.A(f);
    }

    @Override // defpackage.dc2
    public final float A0(int i) {
        return this.U.A0(i);
    }

    @Override // defpackage.dc2
    public final long B(long j) {
        return this.U.B(j);
    }

    @Override // defpackage.dc2
    public final float C(float f) {
        return this.U.C(f);
    }

    @Override // defpackage.dc2
    public final float F0(float f) {
        return this.U.F0(f);
    }

    @Override // defpackage.dc2
    public final int N(long j) {
        return this.U.N(j);
    }

    @Override // defpackage.dc2
    public final float P(long j) {
        return this.U.P(j);
    }

    @Override // defpackage.vn4
    public final un4 U(int i, int i2, Map map, z83 z83Var, z83 z83Var2) {
        if (i < 0) {
            i = 0;
        }
        if (i2 < 0) {
            i2 = 0;
        }
        if ((i & (-16777216)) != 0 || ((-16777216) & i2) != 0) {
            vv3.b("Size(" + i + " x " + i2 + ") is out of range. Each dimension must be between 0 and 16777215.");
        }
        return new uz3(i, i2, map, z83Var);
    }

    @Override // defpackage.dc2
    public final int W(float f) {
        return this.U.W(f);
    }

    @Override // defpackage.dc2
    public final float b() {
        return this.U.b();
    }

    @Override // defpackage.dc2
    public final long g0(long j) {
        return this.U.g0(j);
    }

    @Override // defpackage.fz3
    public final d64 getLayoutDirection() {
        return this.V;
    }

    @Override // defpackage.dc2
    public final float k0(long j) {
        return this.U.k0(j);
    }

    @Override // defpackage.dc2
    public final float o() {
        return this.U.o();
    }

    @Override // defpackage.dc2
    public final long s0(float f) {
        return this.U.s0(f);
    }

    @Override // defpackage.fz3
    public final boolean v() {
        return this.U.v();
    }
}
