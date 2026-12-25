package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class st0 extends e67 implements n93 {
    public long Y;
    public float Z;
    public int a0;
    public /* synthetic */ Object b0;
    public final /* synthetic */ lj c0;
    public final /* synthetic */ boolean d0;
    public final /* synthetic */ oy4 e0;
    public final /* synthetic */ oy4 f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public st0(lj ljVar, boolean z, oy4 oy4Var, oy4 oy4Var2, rp1 rp1Var) {
        super(2, rp1Var);
        this.c0 = ljVar;
        this.d0 = z;
        this.e0 = oy4Var;
        this.f0 = oy4Var2;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        return ((st0) v((rp1) obj2, (wr0) obj)).x(mm7.a);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        st0 st0Var = new st0(this.c0, this.d0, this.e0, this.f0, rp1Var);
        st0Var.b0 = obj;
        return st0Var;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0031 A[PHI: r0 r1
      0x0031: PHI (r0v38 float) = (r0v36 float), (r0v43 float) binds: [B:38:0x00fa, B:9:0x002a] A[DONT_GENERATE, DONT_INLINE]
      0x0031: PHI (r1v8 long) = (r1v6 long), (r1v11 long) binds: [B:38:0x00fa, B:9:0x002a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:25:0x0085  */
    /* JADX WARN: Code duplicated, block: B:28:0x008e  */
    /* JADX WARN: Code duplicated, block: B:32:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:36:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:41:0x0100  */
    /* JADX WARN: Code duplicated, block: B:44:0x012b  */
    /* JADX WARN: Code duplicated, block: B:46:0x0130  */
    /* JADX WARN: Code duplicated, block: B:55:0x0185 A[RETURN] */
    @Override // defpackage.u00
    public final Object x(Object obj) {
        long j;
        float fC;
        Float f;
        xy6 xy6VarE;
        float f2;
        long j2;
        float f3;
        long j3;
        Float f4;
        lj7 lj7VarF;
        float f5;
        long j4;
        Float f6;
        lj7 lj7VarF2;
        wr0 wr0Var = (wr0) this.b0;
        int i = this.a0;
        mm7 mm7Var = mm7.a;
        boolean z = this.d0;
        hr1 hr1Var = hr1.U;
        switch (i) {
            case 0:
                fy9.e(obj);
                lj ljVar = this.c0;
                if (wr0Var == null || wr0Var.a != xr0.e0) {
                    if (((Number) ljVar.e()).floatValue() > 0.0f) {
                        Float f7 = new Float(0.0f);
                        lj7 lj7VarF3 = u2a.f(300, 0, vz0.b, 2);
                        this.b0 = null;
                        this.a0 = 1;
                        if (lj.c(this.c0, f7, lj7VarF3, null, null, this, 12) == hr1Var) {
                        }
                    }
                    return mm7Var;
                }
                if (((Number) ljVar.e()).floatValue() > 0.05f) {
                    Float f8 = new Float(0.0f);
                    lj7 lj7VarF4 = u2a.f(140, 0, vz0.b, 2);
                    this.b0 = wr0Var;
                    this.a0 = 2;
                    if (lj.c(this.c0, f8, lj7VarF4, null, null, this, 12) != hr1Var) {
                        j = wr0Var.b;
                        if (j == 16) {
                            ns1 ns1Var = tt0.a;
                            j = ((ef1) this.e0.getValue()).a;
                        }
                        long j5 = vz0.e(j, wr0Var.d).a;
                        ns1 ns1Var2 = tt0.a;
                        this.f0.setValue(new ef1(j5));
                        fC = vz0.c(2150L, wr0Var.c);
                        f = new Float(1.0f);
                        xy6VarE = u2a.e(z ? 1.0f : 0.55f, 260.0f * fC * fC, null, 4);
                        this.b0 = null;
                        this.Y = 2150L;
                        this.Z = fC;
                        this.a0 = 3;
                        if (lj.c(this.c0, f, xy6VarE, null, null, this, 12) != hr1Var) {
                            f2 = fC;
                            j2 = 2150;
                            this.b0 = null;
                            this.Y = j2;
                            this.Z = f2;
                            this.a0 = 4;
                            if (u99.b((long) (1100.0f / f2), this) != hr1Var) {
                                f3 = f2;
                                j3 = j2;
                                if (z) {
                                    f6 = new Float(0.0f);
                                    lj7VarF2 = u2a.f((int) (460.0f / f3), 0, tt0.a, 2);
                                    this.b0 = null;
                                    this.Y = j3;
                                    this.Z = f3;
                                    this.a0 = 6;
                                    if (lj.c(this.c0, f6, lj7VarF2, null, null, this, 12) == hr1Var) {
                                        return mm7Var;
                                    }
                                } else {
                                    f4 = new Float(1.14f);
                                    lj7VarF = u2a.f((int) (170.0f / f3), 0, tt0.b, 2);
                                    this.b0 = null;
                                    this.Y = j3;
                                    this.Z = f3;
                                    this.a0 = 5;
                                    if (lj.c(this.c0, f4, lj7VarF, null, null, this, 12) != hr1Var) {
                                        f5 = f3;
                                        j4 = j3;
                                        f3 = f5;
                                        j3 = j4;
                                        f6 = new Float(0.0f);
                                        lj7VarF2 = u2a.f((int) (460.0f / f3), 0, tt0.a, 2);
                                        this.b0 = null;
                                        this.Y = j3;
                                        this.Z = f3;
                                        this.a0 = 6;
                                        if (lj.c(this.c0, f6, lj7VarF2, null, null, this, 12) == hr1Var) {
                                            return mm7Var;
                                        }
                                    }
                                }
                            }
                        }
                    }
                } else {
                    j = wr0Var.b;
                    if (j == 16) {
                        ns1 ns1Var3 = tt0.a;
                        j = ((ef1) this.e0.getValue()).a;
                    }
                    long j6 = vz0.e(j, wr0Var.d).a;
                    ns1 ns1Var4 = tt0.a;
                    this.f0.setValue(new ef1(j6));
                    fC = vz0.c(2150L, wr0Var.c);
                    f = new Float(1.0f);
                    xy6VarE = u2a.e(z ? 1.0f : 0.55f, 260.0f * fC * fC, null, 4);
                    this.b0 = null;
                    this.Y = 2150L;
                    this.Z = fC;
                    this.a0 = 3;
                    if (lj.c(this.c0, f, xy6VarE, null, null, this, 12) != hr1Var) {
                        f2 = fC;
                        j2 = 2150;
                        this.b0 = null;
                        this.Y = j2;
                        this.Z = f2;
                        this.a0 = 4;
                        if (u99.b((long) (1100.0f / f2), this) != hr1Var) {
                            f3 = f2;
                            j3 = j2;
                            if (z) {
                                f4 = new Float(1.14f);
                                lj7VarF = u2a.f((int) (170.0f / f3), 0, tt0.b, 2);
                                this.b0 = null;
                                this.Y = j3;
                                this.Z = f3;
                                this.a0 = 5;
                                if (lj.c(this.c0, f4, lj7VarF, null, null, this, 12) != hr1Var) {
                                    f5 = f3;
                                    j4 = j3;
                                    f3 = f5;
                                    j3 = j4;
                                    f6 = new Float(0.0f);
                                    lj7VarF2 = u2a.f((int) (460.0f / f3), 0, tt0.a, 2);
                                    this.b0 = null;
                                    this.Y = j3;
                                    this.Z = f3;
                                    this.a0 = 6;
                                    if (lj.c(this.c0, f6, lj7VarF2, null, null, this, 12) == hr1Var) {
                                        return mm7Var;
                                    }
                                }
                            } else {
                                f6 = new Float(0.0f);
                                lj7VarF2 = u2a.f((int) (460.0f / f3), 0, tt0.a, 2);
                                this.b0 = null;
                                this.Y = j3;
                                this.Z = f3;
                                this.a0 = 6;
                                if (lj.c(this.c0, f6, lj7VarF2, null, null, this, 12) == hr1Var) {
                                    return mm7Var;
                                }
                            }
                        }
                    }
                }
                return hr1Var;
            case 1:
                fy9.e(obj);
                return mm7Var;
            case 2:
                fy9.e(obj);
                j = wr0Var.b;
                if (j == 16) {
                    ns1 ns1Var5 = tt0.a;
                    j = ((ef1) this.e0.getValue()).a;
                }
                long j7 = vz0.e(j, wr0Var.d).a;
                ns1 ns1Var6 = tt0.a;
                this.f0.setValue(new ef1(j7));
                fC = vz0.c(2150L, wr0Var.c);
                f = new Float(1.0f);
                xy6VarE = u2a.e(z ? 1.0f : 0.55f, 260.0f * fC * fC, null, 4);
                this.b0 = null;
                this.Y = 2150L;
                this.Z = fC;
                this.a0 = 3;
                if (lj.c(this.c0, f, xy6VarE, null, null, this, 12) != hr1Var) {
                    f2 = fC;
                    j2 = 2150;
                    this.b0 = null;
                    this.Y = j2;
                    this.Z = f2;
                    this.a0 = 4;
                    if (u99.b((long) (1100.0f / f2), this) != hr1Var) {
                        f3 = f2;
                        j3 = j2;
                        if (z) {
                            f4 = new Float(1.14f);
                            lj7VarF = u2a.f((int) (170.0f / f3), 0, tt0.b, 2);
                            this.b0 = null;
                            this.Y = j3;
                            this.Z = f3;
                            this.a0 = 5;
                            if (lj.c(this.c0, f4, lj7VarF, null, null, this, 12) != hr1Var) {
                                f5 = f3;
                                j4 = j3;
                                f3 = f5;
                                j3 = j4;
                                f6 = new Float(0.0f);
                                lj7VarF2 = u2a.f((int) (460.0f / f3), 0, tt0.a, 2);
                                this.b0 = null;
                                this.Y = j3;
                                this.Z = f3;
                                this.a0 = 6;
                                if (lj.c(this.c0, f6, lj7VarF2, null, null, this, 12) == hr1Var) {
                                    return mm7Var;
                                }
                            }
                        } else {
                            f6 = new Float(0.0f);
                            lj7VarF2 = u2a.f((int) (460.0f / f3), 0, tt0.a, 2);
                            this.b0 = null;
                            this.Y = j3;
                            this.Z = f3;
                            this.a0 = 6;
                            if (lj.c(this.c0, f6, lj7VarF2, null, null, this, 12) == hr1Var) {
                                return mm7Var;
                            }
                        }
                    }
                }
                return hr1Var;
            case 3:
                f2 = this.Z;
                j2 = this.Y;
                fy9.e(obj);
                this.b0 = null;
                this.Y = j2;
                this.Z = f2;
                this.a0 = 4;
                if (u99.b((long) (1100.0f / f2), this) != hr1Var) {
                    f3 = f2;
                    j3 = j2;
                    if (z) {
                        f4 = new Float(1.14f);
                        lj7VarF = u2a.f((int) (170.0f / f3), 0, tt0.b, 2);
                        this.b0 = null;
                        this.Y = j3;
                        this.Z = f3;
                        this.a0 = 5;
                        if (lj.c(this.c0, f4, lj7VarF, null, null, this, 12) != hr1Var) {
                            f5 = f3;
                            j4 = j3;
                            f3 = f5;
                            j3 = j4;
                            f6 = new Float(0.0f);
                            lj7VarF2 = u2a.f((int) (460.0f / f3), 0, tt0.a, 2);
                            this.b0 = null;
                            this.Y = j3;
                            this.Z = f3;
                            this.a0 = 6;
                            if (lj.c(this.c0, f6, lj7VarF2, null, null, this, 12) == hr1Var) {
                                return mm7Var;
                            }
                        }
                    } else {
                        f6 = new Float(0.0f);
                        lj7VarF2 = u2a.f((int) (460.0f / f3), 0, tt0.a, 2);
                        this.b0 = null;
                        this.Y = j3;
                        this.Z = f3;
                        this.a0 = 6;
                        if (lj.c(this.c0, f6, lj7VarF2, null, null, this, 12) == hr1Var) {
                            return mm7Var;
                        }
                    }
                }
                return hr1Var;
            case 4:
                f2 = this.Z;
                j2 = this.Y;
                fy9.e(obj);
                f3 = f2;
                j3 = j2;
                if (z) {
                    f4 = new Float(1.14f);
                    lj7VarF = u2a.f((int) (170.0f / f3), 0, tt0.b, 2);
                    this.b0 = null;
                    this.Y = j3;
                    this.Z = f3;
                    this.a0 = 5;
                    if (lj.c(this.c0, f4, lj7VarF, null, null, this, 12) != hr1Var) {
                        f5 = f3;
                        j4 = j3;
                        f3 = f5;
                        j3 = j4;
                        f6 = new Float(0.0f);
                        lj7VarF2 = u2a.f((int) (460.0f / f3), 0, tt0.a, 2);
                        this.b0 = null;
                        this.Y = j3;
                        this.Z = f3;
                        this.a0 = 6;
                        if (lj.c(this.c0, f6, lj7VarF2, null, null, this, 12) == hr1Var) {
                            return mm7Var;
                        }
                    }
                } else {
                    f6 = new Float(0.0f);
                    lj7VarF2 = u2a.f((int) (460.0f / f3), 0, tt0.a, 2);
                    this.b0 = null;
                    this.Y = j3;
                    this.Z = f3;
                    this.a0 = 6;
                    if (lj.c(this.c0, f6, lj7VarF2, null, null, this, 12) == hr1Var) {
                        return mm7Var;
                    }
                }
                return hr1Var;
            case 5:
                f5 = this.Z;
                j4 = this.Y;
                fy9.e(obj);
                f3 = f5;
                j3 = j4;
                f6 = new Float(0.0f);
                lj7VarF2 = u2a.f((int) (460.0f / f3), 0, tt0.a, 2);
                this.b0 = null;
                this.Y = j3;
                this.Z = f3;
                this.a0 = 6;
                if (lj.c(this.c0, f6, lj7VarF2, null, null, this, 12) == hr1Var) {
                    return hr1Var;
                }
                return mm7Var;
            case 6:
                fy9.e(obj);
                return mm7Var;
            default:
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
