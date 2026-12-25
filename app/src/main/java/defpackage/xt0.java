package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class xt0 extends e67 implements n93 {
    public final /* synthetic */ int Y = 0;
    public int Z;
    public final /* synthetic */ lj a0;
    public final /* synthetic */ oy4 b0;
    public final /* synthetic */ oy4 c0;
    public final /* synthetic */ oy4 d0;
    public final /* synthetic */ boolean e0;
    public final /* synthetic */ oy4 f0;
    public final /* synthetic */ float g0;
    public final /* synthetic */ rz5 h0;
    public final /* synthetic */ float[] i0;
    public final /* synthetic */ rl5 j0;
    public /* synthetic */ Object k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xt0(t13 t13Var, lj ljVar, oy4 oy4Var, oy4 oy4Var2, oy4 oy4Var3, boolean z, oy4 oy4Var4, float f, rz5 rz5Var, float[] fArr, rl5 rl5Var, rp1 rp1Var) {
        super(2, rp1Var);
        this.k0 = t13Var;
        this.a0 = ljVar;
        this.b0 = oy4Var;
        this.c0 = oy4Var2;
        this.d0 = oy4Var3;
        this.e0 = z;
        this.f0 = oy4Var4;
        this.g0 = f;
        this.h0 = rz5Var;
        this.i0 = fArr;
        this.j0 = rl5Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        switch (i) {
            case 0:
                return ((xt0) v((rp1) obj2, (wr0) obj)).x(mm7Var);
            default:
                return ((xt0) v((rp1) obj2, (gr1) obj)).x(mm7Var);
        }
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        switch (this.Y) {
            case 0:
                xt0 xt0Var = new xt0(this.a0, this.b0, this.c0, this.d0, this.e0, this.f0, this.g0, this.h0, this.i0, this.j0, rp1Var);
                xt0Var.k0 = obj;
                return xt0Var;
            default:
                return new xt0((t13) this.k0, this.a0, this.b0, this.c0, this.d0, this.e0, this.f0, this.g0, this.h0, this.i0, this.j0, rp1Var);
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        Object objD;
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        hr1 hr1Var = hr1.U;
        switch (i) {
            case 0:
                wr0 wr0Var = (wr0) this.k0;
                int i2 = this.Z;
                oy4 oy4Var = this.b0;
                try {
                    if (i2 == 0) {
                        fy9.e(obj);
                        if (wr0Var == null || wr0Var.a != xr0.Z) {
                            oy4Var.setValue(Boolean.FALSE);
                            if (((Number) this.a0.e()).floatValue() <= 0.0f) {
                                return mm7Var;
                            }
                            Float f = new Float(0.0f);
                            lj7 lj7VarF = u2a.f(600, 0, vz0.b, 2);
                            this.k0 = null;
                            this.Z = 1;
                            if (lj.c(this.a0, f, lj7VarF, null, null, this, 12) != hr1Var) {
                                return mm7Var;
                            }
                        } else {
                            long j = wr0Var.b;
                            if (j == 16) {
                                j = ((ef1) this.c0.getValue()).a;
                            }
                            this.d0.setValue(vz0.e(j, wr0Var.d));
                            wt0 wt0Var = new wt0(this.e0, vz0.c(2100L, wr0Var.c), this.a0, this.f0, this.g0, this.h0, this.i0, this.j0, this.b0, null);
                            this.k0 = null;
                            this.Z = 2;
                            objD = l69.d(wt0Var, this);
                            if (objD == hr1Var) {
                            }
                        }
                        return hr1Var;
                    }
                    if (i2 == 1) {
                        fy9.e(obj);
                        return mm7Var;
                    }
                    if (i2 != 2) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fy9.e(obj);
                    objD = obj;
                    oy4Var.setValue(Boolean.FALSE);
                    return mm7Var;
                } catch (Throwable th) {
                    oy4Var.setValue(Boolean.FALSE);
                    throw th;
                }
            default:
                int i3 = this.Z;
                if (i3 != 0) {
                    if (i3 == 1) {
                        fy9.e(obj);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                t13 t13Var = (t13) this.k0;
                xt0 xt0Var = new xt0(this.a0, this.b0, this.c0, this.d0, this.e0, this.f0, this.g0, this.h0, this.i0, this.j0, null);
                this.Z = 1;
                return pz9.f(t13Var, xt0Var, this) == hr1Var ? hr1Var : mm7Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xt0(lj ljVar, oy4 oy4Var, oy4 oy4Var2, oy4 oy4Var3, boolean z, oy4 oy4Var4, float f, rz5 rz5Var, float[] fArr, rl5 rl5Var, rp1 rp1Var) {
        super(2, rp1Var);
        this.a0 = ljVar;
        this.b0 = oy4Var;
        this.c0 = oy4Var2;
        this.d0 = oy4Var3;
        this.e0 = z;
        this.f0 = oy4Var4;
        this.g0 = f;
        this.h0 = rz5Var;
        this.i0 = fArr;
        this.j0 = rl5Var;
    }
}
