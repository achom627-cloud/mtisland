package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class tz0 extends e67 implements n93 {
    public final /* synthetic */ int Y = 0;
    public int Z;
    public final /* synthetic */ lj a0;
    public final /* synthetic */ oy4 b0;
    public final /* synthetic */ oy4 c0;
    public final /* synthetic */ oy4 d0;
    public final /* synthetic */ boolean e0;
    public final /* synthetic */ oy4 f0;
    public final /* synthetic */ lj g0;
    public final /* synthetic */ float h0;
    public final /* synthetic */ rz5 i0;
    public final /* synthetic */ float[] j0;
    public final /* synthetic */ ri5 k0;
    public /* synthetic */ Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tz0(t13 t13Var, lj ljVar, oy4 oy4Var, oy4 oy4Var2, oy4 oy4Var3, boolean z, oy4 oy4Var4, lj ljVar2, float f, rz5 rz5Var, float[] fArr, ri5 ri5Var, rp1 rp1Var) {
        super(2, rp1Var);
        this.l0 = t13Var;
        this.a0 = ljVar;
        this.b0 = oy4Var;
        this.c0 = oy4Var2;
        this.d0 = oy4Var3;
        this.e0 = z;
        this.f0 = oy4Var4;
        this.g0 = ljVar2;
        this.h0 = f;
        this.i0 = rz5Var;
        this.j0 = fArr;
        this.k0 = ri5Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        switch (i) {
            case 0:
                return ((tz0) v((rp1) obj2, (wr0) obj)).x(mm7Var);
            default:
                return ((tz0) v((rp1) obj2, (gr1) obj)).x(mm7Var);
        }
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        switch (this.Y) {
            case 0:
                tz0 tz0Var = new tz0(this.a0, this.b0, this.c0, this.d0, this.e0, this.f0, this.g0, this.h0, this.i0, this.j0, this.k0, rp1Var);
                tz0Var.l0 = obj;
                return tz0Var;
            default:
                return new tz0((t13) this.l0, this.a0, this.b0, this.c0, this.d0, this.e0, this.f0, this.g0, this.h0, this.i0, this.j0, this.k0, rp1Var);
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
                wr0 wr0Var = (wr0) this.l0;
                int i2 = this.Z;
                oy4 oy4Var = this.b0;
                try {
                    if (i2 == 0) {
                        fy9.e(obj);
                        if (wr0Var == null || wr0Var.a != xr0.V) {
                            ns1 ns1Var = vz0.a;
                            oy4Var.setValue(Boolean.FALSE);
                            if (((Number) this.a0.e()).floatValue() <= 0.0f) {
                                return mm7Var;
                            }
                            Float f = new Float(0.0f);
                            lj7 lj7VarF = u2a.f(600, 0, vz0.b, 2);
                            this.l0 = null;
                            this.Z = 1;
                            if (lj.c(this.a0, f, lj7VarF, null, null, this, 12) != hr1Var) {
                                return mm7Var;
                            }
                        } else {
                            long j = wr0Var.b;
                            if (j == 16) {
                                ns1 ns1Var2 = vz0.a;
                                j = ((ef1) this.c0.getValue()).a;
                            }
                            this.d0.setValue(vz0.e(j, wr0Var.d));
                            sz0 sz0Var = new sz0(this.e0, vz0.c(2100L, wr0Var.c), this.a0, this.f0, this.g0, this.h0, this.i0, this.j0, this.k0, this.b0, null);
                            this.l0 = null;
                            this.Z = 2;
                            objD = l69.d(sz0Var, this);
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
                    ns1 ns1Var3 = vz0.a;
                    oy4Var.setValue(Boolean.FALSE);
                    return mm7Var;
                } catch (Throwable th) {
                    ns1 ns1Var4 = vz0.a;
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
                t13 t13Var = (t13) this.l0;
                tz0 tz0Var = new tz0(this.a0, this.b0, this.c0, this.d0, this.e0, this.f0, this.g0, this.h0, this.i0, this.j0, this.k0, null);
                this.Z = 1;
                return pz9.f(t13Var, tz0Var, this) == hr1Var ? hr1Var : mm7Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tz0(lj ljVar, oy4 oy4Var, oy4 oy4Var2, oy4 oy4Var3, boolean z, oy4 oy4Var4, lj ljVar2, float f, rz5 rz5Var, float[] fArr, ri5 ri5Var, rp1 rp1Var) {
        super(2, rp1Var);
        this.a0 = ljVar;
        this.b0 = oy4Var;
        this.c0 = oy4Var2;
        this.d0 = oy4Var3;
        this.e0 = z;
        this.f0 = oy4Var4;
        this.g0 = ljVar2;
        this.h0 = f;
        this.i0 = rz5Var;
        this.j0 = fArr;
        this.k0 = ri5Var;
    }
}
