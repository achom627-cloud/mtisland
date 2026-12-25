package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class k67 implements dc2, rp1 {
    public final /* synthetic */ l67 U;
    public final wl0 V;
    public wl0 W;
    public eq5 X = eq5.V;
    public final gr2 Y = gr2.U;
    public final /* synthetic */ l67 Z;

    public k67(l67 l67Var, wl0 wl0Var) {
        this.Z = l67Var;
        this.U = l67Var;
        this.V = wl0Var;
    }

    public static /* synthetic */ Object e(k67 k67Var, rp1 rp1Var) {
        return k67Var.c(eq5.V, rp1Var);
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
        return this.U.b() * f;
    }

    @Override // defpackage.dc2
    public final float F0(float f) {
        return f / this.U.b();
    }

    @Override // defpackage.dc2
    public final float P(long j) {
        return this.U.P(j);
    }

    @Override // defpackage.dc2
    public final int W(float f) {
        return this.U.W(f);
    }

    @Override // defpackage.dc2
    public final float b() {
        return this.U.b();
    }

    public final Object c(eq5 eq5Var, rp1 rp1Var) {
        wl0 wl0Var = new wl0(1, o6a.c(rp1Var));
        wl0Var.x();
        this.X = eq5Var;
        this.W = wl0Var;
        return wl0Var.v();
    }

    public final long g() {
        l67 l67Var = this.Z;
        long jG0 = l67Var.g0(x99.h(l67Var).u0.g());
        long j = l67Var.s0;
        return (((long) Float.floatToRawIntBits(Math.max(0.0f, Float.intBitsToFloat((int) (jG0 >> 32)) - ((int) (j >> 32))) / 2.0f)) << 32) | (((long) Float.floatToRawIntBits(Math.max(0.0f, Float.intBitsToFloat((int) (jG0 & 4294967295L)) - ((int) (j & 4294967295L))) / 2.0f)) & 4294967295L);
    }

    @Override // defpackage.dc2
    public final long g0(long j) {
        return this.U.g0(j);
    }

    @Override // defpackage.rp1
    public final xq1 i() {
        return this.Y;
    }

    @Override // defpackage.rp1
    public final void j(Object obj) {
        l67 l67Var = this.Z;
        synchronized (l67Var.p0) {
            l67Var.o0.m(this);
        }
        this.V.j(obj);
    }

    public final yt7 k() {
        return x99.h(this.Z).u0;
    }

    @Override // defpackage.dc2
    public final float k0(long j) {
        return this.U.k0(j);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [n93] */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.lang.Object, k67] */
    /* JADX WARN: Type inference failed for: r9v1, types: [t04] */
    /* JADX WARN: Type inference failed for: r9v4, types: [t04] */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference failed for: r9v9 */
    public final Object m(long j, n93 n93Var, u00 u00Var) {
        i67 i67Var;
        wl0 wl0Var;
        if (u00Var instanceof i67) {
            i67Var = (i67) u00Var;
            int i = i67Var.a0;
            if ((i & Integer.MIN_VALUE) != 0) {
                i67Var.a0 = i - Integer.MIN_VALUE;
            } else {
                i67Var = new i67(this, u00Var);
            }
        } else {
            i67Var = new i67(this, u00Var);
        }
        Object objK = i67Var.Y;
        int i2 = i67Var.a0;
        try {
            if (i2 == 0) {
                fy9.e(objK);
                if (j <= 0 && (wl0Var = this.W) != null) {
                    wl0Var.j(new g66(new fq5(j)));
                }
                dz6 dz6VarE = t7a.e(this.Z.L0(), null, null, new k8(j, (Object) this, (rp1) null, 5), 3);
                i67Var.X = dz6VarE;
                i67Var.a0 = 1;
                objK = n93Var.k(this, i67Var);
                hr1 hr1Var = hr1.U;
                this = dz6VarE;
                if (objK == hr1Var) {
                    return hr1Var;
                }
            } else {
                if (i2 != 1) {
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                dz6 dz6Var = i67Var.X;
                fy9.e(objK);
                this = dz6Var;
            }
            this.m(tl0.V);
            return objK;
        } catch (Throwable th) {
            this.m(tl0.V);
            throw th;
        }
    }

    @Override // defpackage.dc2
    public final float o() {
        return this.U.o();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object r(long j, n93 n93Var, u00 u00Var) {
        j67 j67Var;
        if (u00Var instanceof j67) {
            j67Var = (j67) u00Var;
            int i = j67Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                j67Var.Z = i - Integer.MIN_VALUE;
            } else {
                j67Var = new j67(this, u00Var);
            }
        } else {
            j67Var = new j67(this, u00Var);
        }
        Object obj = j67Var.X;
        int i2 = j67Var.Z;
        try {
            if (i2 != 0) {
                if (i2 == 1) {
                    fy9.e(obj);
                    return obj;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fy9.e(obj);
            j67Var.Z = 1;
            Object objM = m(j, n93Var, j67Var);
            Object obj2 = hr1.U;
            return objM == obj2 ? obj2 : objM;
        } catch (fq5 unused) {
            return null;
        }
    }

    @Override // defpackage.dc2
    public final long s0(float f) {
        return this.U.s0(f);
    }
}
