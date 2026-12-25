package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ss5 implements dc2 {
    public final /* synthetic */ dc2 U;
    public boolean V;
    public boolean W;
    public final ez4 X = new ez4();

    public ss5(dc2 dc2Var) {
        this.U = dc2Var;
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
    public final float P(long j) {
        return this.U.P(j);
    }

    @Override // defpackage.dc2
    public final int W(float f) {
        return this.U.W(f);
    }

    public final void a() {
        this.W = true;
        ez4 ez4Var = this.X;
        if (ez4Var.e()) {
            ez4Var.g(null);
        }
    }

    @Override // defpackage.dc2
    public final float b() {
        return this.U.b();
    }

    public final void c() {
        this.V = true;
        ez4 ez4Var = this.X;
        if (ez4Var.e()) {
            ez4Var.g(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(sp1 sp1Var) {
        qs5 qs5Var;
        if (sp1Var instanceof qs5) {
            qs5Var = (qs5) sp1Var;
            int i = qs5Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                qs5Var.Z = i - Integer.MIN_VALUE;
            } else {
                qs5Var = new qs5(this, sp1Var);
            }
        } else {
            qs5Var = new qs5(this, sp1Var);
        }
        Object obj = qs5Var.X;
        int i2 = qs5Var.Z;
        if (i2 == 0) {
            fy9.e(obj);
            qs5Var.Z = 1;
            Object objH = this.X.h(qs5Var);
            hr1 hr1Var = hr1.U;
            if (objH == hr1Var) {
                return hr1Var;
            }
        } else {
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fy9.e(obj);
        }
        this.V = false;
        this.W = false;
        return mm7.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object g(sp1 sp1Var) {
        rs5 rs5Var;
        if (sp1Var instanceof rs5) {
            rs5Var = (rs5) sp1Var;
            int i = rs5Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                rs5Var.Z = i - Integer.MIN_VALUE;
            } else {
                rs5Var = new rs5(this, sp1Var);
            }
        } else {
            rs5Var = new rs5(this, sp1Var);
        }
        Object obj = rs5Var.X;
        int i2 = rs5Var.Z;
        ez4 ez4Var = this.X;
        if (i2 == 0) {
            fy9.e(obj);
            if (!this.V && !this.W) {
                rs5Var.Z = 1;
                Object objH = ez4Var.h(rs5Var);
                hr1 hr1Var = hr1.U;
                if (objH == hr1Var) {
                    return hr1Var;
                }
            }
            return Boolean.valueOf(this.V);
        }
        if (i2 != 1) {
            ev2.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        fy9.e(obj);
        ez4Var.g(null);
        return Boolean.valueOf(this.V);
    }

    @Override // defpackage.dc2
    public final long g0(long j) {
        return this.U.g0(j);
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
}
