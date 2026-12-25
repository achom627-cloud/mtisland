package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ds0 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public int Z;
    public /* synthetic */ Object a0;
    public final /* synthetic */ boolean b0;
    public final /* synthetic */ lj c0;
    public final /* synthetic */ float d0;
    public final /* synthetic */ lj e0;
    public final /* synthetic */ int f0;
    public final /* synthetic */ lj g0;
    public final /* synthetic */ oy4 h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ds0(boolean z, lj ljVar, float f, lj ljVar2, int i, lj ljVar3, oy4 oy4Var, rp1 rp1Var, int i2) {
        super(2, rp1Var);
        this.Y = i2;
        this.b0 = z;
        this.c0 = ljVar;
        this.d0 = f;
        this.e0 = ljVar2;
        this.f0 = i;
        this.g0 = ljVar3;
        this.h0 = oy4Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        gr1 gr1Var = (gr1) obj;
        rp1 rp1Var = (rp1) obj2;
        switch (i) {
            case 0:
                break;
            case 1:
                break;
        }
        return ((ds0) v(rp1Var, gr1Var)).x(mm7Var);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        switch (this.Y) {
            case 0:
                ds0 ds0Var = new ds0(this.b0, this.c0, this.d0, this.e0, this.f0, this.g0, this.h0, rp1Var, 0);
                ds0Var.a0 = obj;
                return ds0Var;
            case 1:
                ds0 ds0Var2 = new ds0(this.b0, this.c0, this.d0, this.e0, this.f0, this.g0, this.h0, rp1Var, 1);
                ds0Var2.a0 = obj;
                return ds0Var2;
            default:
                ds0 ds0Var3 = new ds0(this.b0, this.c0, this.d0, this.e0, this.f0, this.g0, this.h0, rp1Var, 2);
                ds0Var3.a0 = obj;
                return ds0Var3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:73:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:79:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i;
        Object obj2;
        int i2 = this.Y;
        mm7 mm7Var = mm7.a;
        oy4 oy4Var = this.h0;
        lj ljVar = this.g0;
        int i3 = this.f0;
        lj ljVar2 = this.e0;
        boolean z = this.b0;
        hr1 hr1Var = hr1.U;
        float f = this.d0;
        switch (i2) {
            case 0:
                gr1 gr1Var = (gr1) this.a0;
                int i4 = this.Z;
                if (i4 == 0) {
                    fy9.e(obj);
                    if (z) {
                        i = 0;
                    } else {
                        i = 0;
                        t7a.e(gr1Var, null, null, new cs0(ljVar2, i3, null, 0), 3);
                    }
                    Float f2 = new Float(1.0f);
                    lj7 lj7VarF = u2a.f((int) (800.0f / f), i, hs0.c, 2);
                    this.a0 = null;
                    this.Z = 1;
                    if (lj.c(this.c0, f2, lj7VarF, null, null, this, 12) != hr1Var) {
                    }
                    return hr1Var;
                }
                if (i4 == 1) {
                    fy9.e(obj);
                } else {
                    if (i4 != 2) {
                        if (i4 == 3) {
                            fy9.e(obj);
                            return mm7Var;
                        }
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fy9.e(obj);
                }
                this.a0 = null;
                this.Z = 3;
                if (gs0.z(ljVar, oy4Var, f, this) != hr1Var) {
                    return mm7Var;
                }
                return hr1Var;
                this.a0 = null;
                this.Z = 2;
                if (u99.b((long) (800.0f / f), this) != hr1Var) {
                    this.a0 = null;
                    this.Z = 3;
                    if (gs0.z(ljVar, oy4Var, f, this) != hr1Var) {
                        return mm7Var;
                    }
                }
                return hr1Var;
            case 1:
                gr1 gr1Var2 = (gr1) this.a0;
                int i5 = this.Z;
                if (i5 == 0) {
                    fy9.e(obj);
                    if (!z) {
                        t7a.e(gr1Var2, null, null, new cs0(ljVar2, i3, null, 1), 3);
                    }
                    Float f3 = new Float(1.0f);
                    lj7 lj7VarF2 = u2a.f((int) (600.0f / f), 0, ws0.a, 2);
                    this.a0 = null;
                    this.Z = 1;
                    if (lj.c(this.c0, f3, lj7VarF2, null, null, this, 12) != hr1Var) {
                    }
                    return hr1Var;
                }
                if (i5 == 1) {
                    fy9.e(obj);
                } else {
                    if (i5 != 2) {
                        if (i5 == 3) {
                            fy9.e(obj);
                            return mm7Var;
                        }
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fy9.e(obj);
                }
                this.a0 = null;
                this.Z = 3;
                if (vs0.z(ljVar, oy4Var, f, this) != hr1Var) {
                    return mm7Var;
                }
                return hr1Var;
                this.a0 = null;
                this.Z = 2;
                if (u99.b((long) (750.0f / f), this) != hr1Var) {
                    this.a0 = null;
                    this.Z = 3;
                    if (vs0.z(ljVar, oy4Var, f, this) != hr1Var) {
                        return mm7Var;
                    }
                }
                return hr1Var;
            default:
                gr1 gr1Var3 = (gr1) this.a0;
                int i6 = this.Z;
                if (i6 == 0) {
                    fy9.e(obj);
                    if (!z) {
                        t7a.e(gr1Var3, null, null, new cs0(ljVar2, i3, null, 2), 3);
                    }
                    Float f4 = new Float(1.0f);
                    lj7 lj7VarF3 = u2a.f((int) (600.0f / f), 0, d01.c, 2);
                    this.a0 = null;
                    this.Z = 1;
                    obj2 = null;
                    if (lj.c(this.c0, f4, lj7VarF3, null, null, this, 12) != hr1Var) {
                    }
                    return hr1Var;
                }
                if (i6 == 1) {
                    fy9.e(obj);
                    obj2 = null;
                } else {
                    if (i6 != 2) {
                        if (i6 == 3) {
                            fy9.e(obj);
                            return mm7Var;
                        }
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fy9.e(obj);
                    obj2 = null;
                }
                this.a0 = obj2;
                this.Z = 3;
                if (gs0.A(ljVar, oy4Var, f, this) != hr1Var) {
                    return mm7Var;
                }
                return hr1Var;
                this.a0 = obj2;
                this.Z = 2;
                if (u99.b((long) (900.0f / f), this) != hr1Var) {
                    this.a0 = obj2;
                    this.Z = 3;
                    if (gs0.A(ljVar, oy4Var, f, this) != hr1Var) {
                        return mm7Var;
                    }
                }
                return hr1Var;
        }
    }
}
