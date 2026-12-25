package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class es0 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public float Z;
    public int a0;
    public int b0;
    public /* synthetic */ Object c0;
    public final /* synthetic */ lj d0;
    public final /* synthetic */ lj e0;
    public final /* synthetic */ lj f0;
    public final /* synthetic */ oy4 g0;
    public final /* synthetic */ oy4 h0;
    public final /* synthetic */ boolean i0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ es0(lj ljVar, lj ljVar2, lj ljVar3, oy4 oy4Var, oy4 oy4Var2, boolean z, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.d0 = ljVar;
        this.e0 = ljVar2;
        this.f0 = ljVar3;
        this.g0 = oy4Var;
        this.h0 = oy4Var2;
        this.i0 = z;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        wr0 wr0Var = (wr0) obj;
        rp1 rp1Var = (rp1) obj2;
        switch (i) {
            case 0:
                break;
        }
        return ((es0) v(rp1Var, wr0Var)).x(mm7Var);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        switch (this.Y) {
            case 0:
                es0 es0Var = new es0(this.d0, this.e0, this.f0, this.g0, this.h0, this.i0, rp1Var, 0);
                es0Var.c0 = obj;
                return es0Var;
            default:
                es0 es0Var2 = new es0(this.d0, this.e0, this.f0, this.g0, this.h0, this.i0, rp1Var, 1);
                es0Var2.c0 = obj;
                return es0Var2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:79:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:80:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:81:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:85:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:86:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:87:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.u00
    public final Object x(Object obj) {
        float fC;
        int i;
        Object obj2;
        Float f;
        Float f2;
        ds0 ds0Var;
        float fC2;
        int i2;
        Object obj3;
        Float f3;
        Float f4;
        ds0 ds0Var2;
        int i3 = this.Y;
        lj ljVar = this.f0;
        lj ljVar2 = this.e0;
        oy4 oy4Var = this.h0;
        hr1 hr1Var = hr1.U;
        oy4 oy4Var2 = this.g0;
        lj ljVar3 = this.d0;
        mm7 mm7Var = mm7.a;
        switch (i3) {
            case 0:
                wr0 wr0Var = (wr0) this.c0;
                int i4 = this.b0;
                if (i4 != 0) {
                    if (i4 != 1) {
                        if (i4 == 2) {
                            i = this.a0;
                            fC = this.Z;
                            fy9.e(obj);
                            obj2 = null;
                            f = new Float(0.0f);
                            this.c0 = obj2;
                            this.Z = fC;
                            this.a0 = i;
                            this.b0 = 3;
                            if (ljVar2.h(this, f) == hr1Var) {
                                return hr1Var;
                            }
                            f2 = new Float(0.0f);
                            this.c0 = obj2;
                            this.Z = fC;
                            this.a0 = i;
                            this.b0 = 4;
                            if (ljVar.h(this, f2) == hr1Var) {
                                return hr1Var;
                            }
                        } else if (i4 == 3) {
                            i = this.a0;
                            fC = this.Z;
                            fy9.e(obj);
                            obj2 = null;
                            f2 = new Float(0.0f);
                            this.c0 = obj2;
                            this.Z = fC;
                            this.a0 = i;
                            this.b0 = 4;
                            if (ljVar.h(this, f2) == hr1Var) {
                                return hr1Var;
                            }
                        } else if (i4 == 4) {
                            i = this.a0;
                            fC = this.Z;
                            fy9.e(obj);
                        } else if (i4 != 5) {
                            ev2.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        int i5 = i;
                        float f5 = fC;
                        int[] iArr = hs0.a;
                        oy4Var2.setValue(Boolean.TRUE);
                        ds0Var = new ds0(this.i0, this.e0, f5, this.f0, i5, this.d0, this.g0, null, 0);
                        this.c0 = null;
                        this.Z = f5;
                        this.a0 = i5;
                        this.b0 = 5;
                        if (l69.d(ds0Var, this) == hr1Var) {
                            return hr1Var;
                        }
                    }
                    fy9.e(obj);
                } else {
                    fy9.e(obj);
                    if (wr0Var == null || wr0Var.a != xr0.c0) {
                        int[] iArr2 = hs0.a;
                        if (((Boolean) oy4Var2.getValue()).booleanValue()) {
                            this.c0 = null;
                            this.b0 = 1;
                            if (gs0.z(ljVar3, oy4Var2, 1.0f, this) == hr1Var) {
                                return hr1Var;
                            }
                        }
                    } else {
                        boolean z = wr0Var.d;
                        int[] iArr3 = hs0.a;
                        oy4Var.setValue(Boolean.valueOf(z));
                        fC = vz0.c(2400L, wr0Var.c);
                        i = (int) (2400.0f / fC);
                        Float f6 = new Float(0.0f);
                        obj2 = null;
                        this.c0 = null;
                        this.Z = fC;
                        this.a0 = i;
                        this.b0 = 2;
                        if (ljVar3.h(this, f6) == hr1Var) {
                            return hr1Var;
                        }
                        f = new Float(0.0f);
                        this.c0 = obj2;
                        this.Z = fC;
                        this.a0 = i;
                        this.b0 = 3;
                        if (ljVar2.h(this, f) == hr1Var) {
                            return hr1Var;
                        }
                        f2 = new Float(0.0f);
                        this.c0 = obj2;
                        this.Z = fC;
                        this.a0 = i;
                        this.b0 = 4;
                        if (ljVar.h(this, f2) == hr1Var) {
                            return hr1Var;
                        }
                        int i6 = i;
                        float f7 = fC;
                        int[] iArr4 = hs0.a;
                        oy4Var2.setValue(Boolean.TRUE);
                        ds0Var = new ds0(this.i0, this.e0, f7, this.f0, i6, this.d0, this.g0, null, 0);
                        this.c0 = null;
                        this.Z = f7;
                        this.a0 = i6;
                        this.b0 = 5;
                        if (l69.d(ds0Var, this) == hr1Var) {
                            return hr1Var;
                        }
                    }
                }
                return mm7Var;
            default:
                wr0 wr0Var2 = (wr0) this.c0;
                int i7 = this.b0;
                if (i7 != 0) {
                    if (i7 != 1) {
                        if (i7 == 2) {
                            i2 = this.a0;
                            fC2 = this.Z;
                            fy9.e(obj);
                            obj3 = null;
                            f3 = new Float(0.0f);
                            this.c0 = obj3;
                            this.Z = fC2;
                            this.a0 = i2;
                            this.b0 = 3;
                            if (ljVar2.h(this, f3) == hr1Var) {
                                return hr1Var;
                            }
                            f4 = new Float(0.0f);
                            this.c0 = obj3;
                            this.Z = fC2;
                            this.a0 = i2;
                            this.b0 = 4;
                            if (ljVar.h(this, f4) == hr1Var) {
                                return hr1Var;
                            }
                        } else if (i7 == 3) {
                            i2 = this.a0;
                            fC2 = this.Z;
                            fy9.e(obj);
                            obj3 = null;
                            f4 = new Float(0.0f);
                            this.c0 = obj3;
                            this.Z = fC2;
                            this.a0 = i2;
                            this.b0 = 4;
                            if (ljVar.h(this, f4) == hr1Var) {
                                return hr1Var;
                            }
                        } else if (i7 == 4) {
                            i2 = this.a0;
                            fC2 = this.Z;
                            fy9.e(obj);
                        } else if (i7 != 5) {
                            ev2.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        int i8 = i2;
                        float f8 = fC2;
                        int[] iArr5 = d01.a;
                        oy4Var2.setValue(Boolean.TRUE);
                        ds0Var2 = new ds0(this.i0, this.e0, f8, this.f0, i8, this.d0, this.g0, null, 2);
                        this.c0 = null;
                        this.Z = f8;
                        this.a0 = i8;
                        this.b0 = 5;
                        if (l69.d(ds0Var2, this) == hr1Var) {
                            return hr1Var;
                        }
                    }
                    fy9.e(obj);
                } else {
                    fy9.e(obj);
                    if (wr0Var2 == null || wr0Var2.a != xr0.b0) {
                        int[] iArr6 = d01.a;
                        if (((Boolean) oy4Var2.getValue()).booleanValue()) {
                            this.c0 = null;
                            this.b0 = 1;
                            if (gs0.A(ljVar3, oy4Var2, 1.0f, this) == hr1Var) {
                                return hr1Var;
                            }
                        }
                    } else {
                        boolean z2 = wr0Var2.d;
                        int[] iArr7 = d01.a;
                        oy4Var.setValue(Boolean.valueOf(z2));
                        fC2 = vz0.c(2150L, wr0Var2.c);
                        i2 = (int) (2150.0f / fC2);
                        Float f9 = new Float(0.0f);
                        obj3 = null;
                        this.c0 = null;
                        this.Z = fC2;
                        this.a0 = i2;
                        this.b0 = 2;
                        if (ljVar3.h(this, f9) == hr1Var) {
                            return hr1Var;
                        }
                        f3 = new Float(0.0f);
                        this.c0 = obj3;
                        this.Z = fC2;
                        this.a0 = i2;
                        this.b0 = 3;
                        if (ljVar2.h(this, f3) == hr1Var) {
                            return hr1Var;
                        }
                        f4 = new Float(0.0f);
                        this.c0 = obj3;
                        this.Z = fC2;
                        this.a0 = i2;
                        this.b0 = 4;
                        if (ljVar.h(this, f4) == hr1Var) {
                            return hr1Var;
                        }
                        int i9 = i2;
                        float f10 = fC2;
                        int[] iArr8 = d01.a;
                        oy4Var2.setValue(Boolean.TRUE);
                        ds0Var2 = new ds0(this.i0, this.e0, f10, this.f0, i9, this.d0, this.g0, null, 2);
                        this.c0 = null;
                        this.Z = f10;
                        this.a0 = i9;
                        this.b0 = 5;
                        if (l69.d(ds0Var2, this) == hr1Var) {
                            return hr1Var;
                        }
                    }
                }
                return mm7Var;
        }
    }
}
