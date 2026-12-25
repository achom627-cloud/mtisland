package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class aw3 extends ch4 {
    @Override // defpackage.ch4
    public final void V0() {
        gh4 gh4Var = this.o0.o0.A0.q;
        gh4Var.getClass();
        gh4Var.C0();
    }

    @Override // defpackage.nn4
    public final int X(int i) {
        ds1 ds1VarT = this.o0.o0.t();
        sn4 sn4VarN = ds1VarT.N();
        u64 u64Var = (u64) ds1VarT.V;
        return sn4VarN.i((z35) u64Var.z0.e, u64Var.l(), i);
    }

    @Override // defpackage.nn4
    public final int c0(int i) {
        ds1 ds1VarT = this.o0.o0.t();
        sn4 sn4VarN = ds1VarT.N();
        u64 u64Var = (u64) ds1VarT.V;
        return sn4VarN.b((z35) u64Var.z0.e, u64Var.l(), i);
    }

    @Override // defpackage.nn4
    public final tl5 e(long j) {
        u0(j);
        z35 z35Var = this.o0;
        ty4 ty4VarZ = z35Var.o0.z();
        Object[] objArr = ty4VarZ.U;
        int i = ty4VarZ.W;
        for (int i2 = 0; i2 < i; i2++) {
            gh4 gh4Var = ((u64) objArr[i2]).A0.q;
            gh4Var.getClass();
            gh4Var.d0 = s64.W;
        }
        u64 u64Var = z35Var.o0;
        ch4.U0(this, u64Var.q0.f(this, u64Var.l(), j));
        return this;
    }

    @Override // defpackage.nn4
    public final int e0(int i) {
        ds1 ds1VarT = this.o0.o0.t();
        sn4 sn4VarN = ds1VarT.N();
        u64 u64Var = (u64) ds1VarT.V;
        return sn4VarN.g((z35) u64Var.z0.e, u64Var.l(), i);
    }

    @Override // defpackage.nn4
    public final int g(int i) {
        ds1 ds1VarT = this.o0.o0.t();
        sn4 sn4VarN = ds1VarT.N();
        u64 u64Var = (u64) ds1VarT.V;
        return sn4VarN.a((z35) u64Var.z0.e, u64Var.l(), i);
    }

    @Override // defpackage.ah4
    public final int w0(p9 p9Var) {
        gh4 gh4Var = this.o0.o0.A0.q;
        gh4Var.getClass();
        v64 v64Var = gh4Var.m0;
        if (!gh4Var.e0) {
            y64 y64Var = gh4Var.Z;
            if (y64Var.d == q64.V) {
                v64Var.f = true;
                if (v64Var.b) {
                    y64Var.f = true;
                    y64Var.g = true;
                }
            } else {
                v64Var.g = true;
            }
        }
        aw3 aw3Var = gh4Var.r().X0;
        Boolean boolValueOf = aw3Var != null ? Boolean.valueOf(aw3Var.i0) : null;
        aw3 aw3Var2 = gh4Var.r().X0;
        if (aw3Var2 != null) {
            aw3Var2.i0 = true;
        }
        gh4Var.t();
        aw3 aw3Var3 = gh4Var.r().X0;
        if (aw3Var3 != null) {
            aw3Var3.i0 = boolValueOf != null ? boolValueOf.booleanValue() : false;
        }
        Integer num = (Integer) v64Var.i.get(p9Var);
        int iIntValue = num != null ? num.intValue() : Integer.MIN_VALUE;
        this.t0.g(iIntValue, p9Var);
        return iIntValue;
    }
}
