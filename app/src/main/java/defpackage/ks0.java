package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ks0 extends e67 implements n93 {
    public float Y;
    public long Z;
    public int a0;
    public /* synthetic */ Object b0;
    public final /* synthetic */ lj c0;
    public final /* synthetic */ lj d0;
    public final /* synthetic */ lj e0;
    public final /* synthetic */ boolean f0;
    public final /* synthetic */ oy4 g0;
    public final /* synthetic */ oy4 h0;
    public final /* synthetic */ oy4 i0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ks0(lj ljVar, lj ljVar2, lj ljVar3, boolean z, oy4 oy4Var, oy4 oy4Var2, oy4 oy4Var3, rp1 rp1Var) {
        super(2, rp1Var);
        this.c0 = ljVar;
        this.d0 = ljVar2;
        this.e0 = ljVar3;
        this.f0 = z;
        this.g0 = oy4Var;
        this.h0 = oy4Var2;
        this.i0 = oy4Var3;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        return ((ks0) v((rp1) obj2, (wr0) obj)).x(mm7.a);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        ks0 ks0Var = new ks0(this.c0, this.d0, this.e0, this.f0, this.g0, this.h0, this.i0, rp1Var);
        ks0Var.b0 = obj;
        return ks0Var;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x003d A[PHI: r0
      0x003d: PHI (r0v14 float) = (r0v12 float), (r0v20 float) binds: [B:34:0x00c1, B:11:0x0038] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:33:0x00af A[PHI: r0
      0x00af: PHI (r0v12 float) = (r0v10 float), (r0v13 float) binds: [B:31:0x00ab, B:13:0x0040] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:38:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:41:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:42:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:45:0x0107  */
    /* JADX WARN: Code duplicated, block: B:49:0x012d A[PHI: r0 r2
      0x012d: PHI (r0v26 long) = (r0v23 long), (r0v29 long) binds: [B:47:0x012a, B:8:0x0026] A[DONT_GENERATE, DONT_INLINE]
      0x012d: PHI (r2v5 float) = (r2v4 float), (r2v6 float) binds: [B:47:0x012a, B:8:0x0026] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:59:0x0165 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:60:0x0166 A[RETURN] */
    @Override // defpackage.u00
    public final Object x(Object obj) {
        float fC;
        Float f;
        Float f2;
        float f3;
        lj ljVar;
        Float f4;
        lj7 lj7VarF;
        float f5;
        Float f6;
        float f7;
        long j;
        js0 js0Var;
        float f8;
        wr0 wr0Var = (wr0) this.b0;
        int i = this.a0;
        mm7 mm7Var = mm7.a;
        lj ljVar2 = this.c0;
        boolean z = this.f0;
        lj ljVar3 = this.d0;
        oy4 oy4Var = this.g0;
        hr1 hr1Var = hr1.U;
        switch (i) {
            case 0:
                fy9.e(obj);
                if (wr0Var == null || wr0Var.a != xr0.a0) {
                    if (((Boolean) oy4Var.getValue()).booleanValue()) {
                        Float f9 = new Float(0.0f);
                        this.b0 = null;
                        this.a0 = 1;
                        if (ljVar2.h(this, f9) != hr1Var) {
                            this.b0 = null;
                            this.a0 = 2;
                            if (ms0.z(z, ljVar3, oy4Var, 1.0f, this) == hr1Var) {
                            }
                        }
                    }
                    return mm7Var;
                }
                long j2 = wr0Var.b;
                if (j2 == 16) {
                    j2 = ((ef1) this.h0.getValue()).a;
                }
                this.i0.setValue(new ef1(j2));
                fC = vz0.c(1600L, wr0Var.c);
                Float f10 = new Float(0.0f);
                this.b0 = null;
                this.Y = fC;
                this.a0 = 3;
                if (ljVar3.h(this, f10) != hr1Var) {
                    f = new Float(0.0f);
                    this.b0 = null;
                    this.Y = fC;
                    this.a0 = 4;
                    if (ljVar2.h(this, f) != hr1Var) {
                        f2 = new Float(0.0f);
                        this.b0 = null;
                        this.Y = fC;
                        this.a0 = 5;
                        if (this.e0.h(this, f2) != hr1Var) {
                            f3 = fC;
                            oy4Var.setValue(Boolean.TRUE);
                            ljVar = this.e0;
                            if (z) {
                                f6 = new Float(1.0f);
                                this.b0 = null;
                                this.Y = f3;
                                this.a0 = 6;
                                if (ljVar.h(this, f6) != hr1Var) {
                                    f7 = f3;
                                    f5 = f7;
                                    j = (long) (700.0f / f5);
                                    js0Var = new js0(j, this.c0, f5, (rp1) null);
                                    f8 = f5;
                                    this.b0 = null;
                                    this.Y = f8;
                                    this.Z = j;
                                    this.a0 = 8;
                                    if (l69.d(js0Var, this) != hr1Var) {
                                        this.b0 = null;
                                        this.Y = f8;
                                        this.Z = j;
                                        this.a0 = 9;
                                        if (ms0.z(z, ljVar3, oy4Var, f8, this) != hr1Var) {
                                            return mm7Var;
                                        }
                                    }
                                }
                            } else {
                                f4 = new Float(1.0f);
                                lj7VarF = u2a.f((int) (450.0f / f3), 0, nm2.d, 2);
                                this.b0 = null;
                                this.Y = f3;
                                this.a0 = 7;
                                if (lj.c(ljVar, f4, lj7VarF, null, null, this, 12) != hr1Var) {
                                    f5 = f3;
                                    j = (long) (700.0f / f5);
                                    js0Var = new js0(j, this.c0, f5, (rp1) null);
                                    f8 = f5;
                                    this.b0 = null;
                                    this.Y = f8;
                                    this.Z = j;
                                    this.a0 = 8;
                                    if (l69.d(js0Var, this) != hr1Var) {
                                        this.b0 = null;
                                        this.Y = f8;
                                        this.Z = j;
                                        this.a0 = 9;
                                        if (ms0.z(z, ljVar3, oy4Var, f8, this) != hr1Var) {
                                            return mm7Var;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                return hr1Var;
            case 1:
                fy9.e(obj);
                this.b0 = null;
                this.a0 = 2;
                if (ms0.z(z, ljVar3, oy4Var, 1.0f, this) == hr1Var) {
                    return hr1Var;
                }
                return mm7Var;
            case 2:
                fy9.e(obj);
                return mm7Var;
            case 3:
                fC = this.Y;
                fy9.e(obj);
                f = new Float(0.0f);
                this.b0 = null;
                this.Y = fC;
                this.a0 = 4;
                if (ljVar2.h(this, f) != hr1Var) {
                    f2 = new Float(0.0f);
                    this.b0 = null;
                    this.Y = fC;
                    this.a0 = 5;
                    if (this.e0.h(this, f2) != hr1Var) {
                        f3 = fC;
                        oy4Var.setValue(Boolean.TRUE);
                        ljVar = this.e0;
                        if (z) {
                            f6 = new Float(1.0f);
                            this.b0 = null;
                            this.Y = f3;
                            this.a0 = 6;
                            if (ljVar.h(this, f6) != hr1Var) {
                                f7 = f3;
                                f5 = f7;
                                j = (long) (700.0f / f5);
                                js0Var = new js0(j, this.c0, f5, (rp1) null);
                                f8 = f5;
                                this.b0 = null;
                                this.Y = f8;
                                this.Z = j;
                                this.a0 = 8;
                                if (l69.d(js0Var, this) != hr1Var) {
                                    this.b0 = null;
                                    this.Y = f8;
                                    this.Z = j;
                                    this.a0 = 9;
                                    if (ms0.z(z, ljVar3, oy4Var, f8, this) != hr1Var) {
                                        return mm7Var;
                                    }
                                }
                            }
                        } else {
                            f4 = new Float(1.0f);
                            lj7VarF = u2a.f((int) (450.0f / f3), 0, nm2.d, 2);
                            this.b0 = null;
                            this.Y = f3;
                            this.a0 = 7;
                            if (lj.c(ljVar, f4, lj7VarF, null, null, this, 12) != hr1Var) {
                                f5 = f3;
                                j = (long) (700.0f / f5);
                                js0Var = new js0(j, this.c0, f5, (rp1) null);
                                f8 = f5;
                                this.b0 = null;
                                this.Y = f8;
                                this.Z = j;
                                this.a0 = 8;
                                if (l69.d(js0Var, this) != hr1Var) {
                                    this.b0 = null;
                                    this.Y = f8;
                                    this.Z = j;
                                    this.a0 = 9;
                                    if (ms0.z(z, ljVar3, oy4Var, f8, this) != hr1Var) {
                                        return mm7Var;
                                    }
                                }
                            }
                        }
                    }
                }
                return hr1Var;
            case 4:
                fC = this.Y;
                fy9.e(obj);
                f2 = new Float(0.0f);
                this.b0 = null;
                this.Y = fC;
                this.a0 = 5;
                if (this.e0.h(this, f2) != hr1Var) {
                    f3 = fC;
                    oy4Var.setValue(Boolean.TRUE);
                    ljVar = this.e0;
                    if (z) {
                        f6 = new Float(1.0f);
                        this.b0 = null;
                        this.Y = f3;
                        this.a0 = 6;
                        if (ljVar.h(this, f6) != hr1Var) {
                            f7 = f3;
                            f5 = f7;
                            j = (long) (700.0f / f5);
                            js0Var = new js0(j, this.c0, f5, (rp1) null);
                            f8 = f5;
                            this.b0 = null;
                            this.Y = f8;
                            this.Z = j;
                            this.a0 = 8;
                            if (l69.d(js0Var, this) != hr1Var) {
                                this.b0 = null;
                                this.Y = f8;
                                this.Z = j;
                                this.a0 = 9;
                                if (ms0.z(z, ljVar3, oy4Var, f8, this) != hr1Var) {
                                    return mm7Var;
                                }
                            }
                        }
                    } else {
                        f4 = new Float(1.0f);
                        lj7VarF = u2a.f((int) (450.0f / f3), 0, nm2.d, 2);
                        this.b0 = null;
                        this.Y = f3;
                        this.a0 = 7;
                        if (lj.c(ljVar, f4, lj7VarF, null, null, this, 12) != hr1Var) {
                            f5 = f3;
                            j = (long) (700.0f / f5);
                            js0Var = new js0(j, this.c0, f5, (rp1) null);
                            f8 = f5;
                            this.b0 = null;
                            this.Y = f8;
                            this.Z = j;
                            this.a0 = 8;
                            if (l69.d(js0Var, this) != hr1Var) {
                                this.b0 = null;
                                this.Y = f8;
                                this.Z = j;
                                this.a0 = 9;
                                if (ms0.z(z, ljVar3, oy4Var, f8, this) != hr1Var) {
                                    return mm7Var;
                                }
                            }
                        }
                    }
                }
                return hr1Var;
            case 5:
                fC = this.Y;
                fy9.e(obj);
                f3 = fC;
                oy4Var.setValue(Boolean.TRUE);
                ljVar = this.e0;
                if (z) {
                    f6 = new Float(1.0f);
                    this.b0 = null;
                    this.Y = f3;
                    this.a0 = 6;
                    if (ljVar.h(this, f6) != hr1Var) {
                        f7 = f3;
                        f5 = f7;
                        j = (long) (700.0f / f5);
                        js0Var = new js0(j, this.c0, f5, (rp1) null);
                        f8 = f5;
                        this.b0 = null;
                        this.Y = f8;
                        this.Z = j;
                        this.a0 = 8;
                        if (l69.d(js0Var, this) != hr1Var) {
                            this.b0 = null;
                            this.Y = f8;
                            this.Z = j;
                            this.a0 = 9;
                            if (ms0.z(z, ljVar3, oy4Var, f8, this) != hr1Var) {
                                return mm7Var;
                            }
                        }
                    }
                } else {
                    f4 = new Float(1.0f);
                    lj7VarF = u2a.f((int) (450.0f / f3), 0, nm2.d, 2);
                    this.b0 = null;
                    this.Y = f3;
                    this.a0 = 7;
                    if (lj.c(ljVar, f4, lj7VarF, null, null, this, 12) != hr1Var) {
                        f5 = f3;
                        j = (long) (700.0f / f5);
                        js0Var = new js0(j, this.c0, f5, (rp1) null);
                        f8 = f5;
                        this.b0 = null;
                        this.Y = f8;
                        this.Z = j;
                        this.a0 = 8;
                        if (l69.d(js0Var, this) != hr1Var) {
                            this.b0 = null;
                            this.Y = f8;
                            this.Z = j;
                            this.a0 = 9;
                            if (ms0.z(z, ljVar3, oy4Var, f8, this) != hr1Var) {
                                return mm7Var;
                            }
                        }
                    }
                }
                return hr1Var;
            case 6:
            case 7:
                f7 = this.Y;
                fy9.e(obj);
                f5 = f7;
                j = (long) (700.0f / f5);
                js0Var = new js0(j, this.c0, f5, (rp1) null);
                f8 = f5;
                this.b0 = null;
                this.Y = f8;
                this.Z = j;
                this.a0 = 8;
                if (l69.d(js0Var, this) != hr1Var) {
                    this.b0 = null;
                    this.Y = f8;
                    this.Z = j;
                    this.a0 = 9;
                    if (ms0.z(z, ljVar3, oy4Var, f8, this) != hr1Var) {
                        return mm7Var;
                    }
                }
                return hr1Var;
            case 8:
                j = this.Z;
                f8 = this.Y;
                fy9.e(obj);
                this.b0 = null;
                this.Y = f8;
                this.Z = j;
                this.a0 = 9;
                if (ms0.z(z, ljVar3, oy4Var, f8, this) != hr1Var) {
                    return hr1Var;
                }
                return mm7Var;
            case 9:
                fy9.e(obj);
                return mm7Var;
            default:
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
