package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class fa extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public int Z;
    public /* synthetic */ float a0;
    public final /* synthetic */ Object b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fa(Object obj, float f, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.b0 = obj;
        this.a0 = f;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        switch (i) {
            case 0:
                return ((fa) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case 1:
                return ((fa) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case 2:
                return ((fa) v((rp1) obj2, Float.valueOf(((Number) obj).floatValue()))).x(mm7Var);
            case 3:
                return ((fa) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            default:
                return ((fa) v((rp1) obj2, (gr1) obj)).x(mm7Var);
        }
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        Object obj2 = this.b0;
        switch (i) {
            case 0:
                return new fa((fb) obj2, this.a0, rp1Var, 0);
            case 1:
                return new fa((xx0) obj2, this.a0, rp1Var, 1);
            case 2:
                fa faVar = new fa((lk1) obj2, rp1Var);
                faVar.a0 = ((Number) obj).floatValue();
                return faVar;
            case 3:
                return new fa((pc2) obj2, this.a0, rp1Var, 3);
            default:
                return new fa((jo2) obj2, this.a0, rp1Var, 4);
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        Object objK;
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        hr1 hr1Var = hr1.U;
        Object obj2 = this.b0;
        switch (i) {
            case 0:
                int i2 = this.Z;
                if (i2 == 0) {
                    fy9.e(obj);
                    float f = this.a0;
                    this.Z = 1;
                    return ((fb) obj2).i(f, this) == hr1Var ? hr1Var : mm7Var;
                }
                if (i2 == 1) {
                    fy9.e(obj);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 1:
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
                sy1 sy1Var = ((xx0) obj2).b;
                float f2 = this.a0;
                this.Z = 1;
                return sy1Var.v(f2, this) == hr1Var ? hr1Var : mm7Var;
            case 2:
                sk6 sk6Var = ((lk1) obj2).a;
                int i4 = this.Z;
                if (i4 == 0) {
                    fy9.e(obj);
                    float f3 = this.a0;
                    Object objG = sk6Var.d.U.g(mk6.e);
                    n93 n93Var = (n93) (objG != null ? objG : null);
                    if (n93Var == null) {
                        throw uq1.f("Required value was null.");
                    }
                    p95 p95Var = new p95((((long) Float.floatToRawIntBits(f3)) & 4294967295L) | (((long) Float.floatToRawIntBits(0.0f)) << 32));
                    this.Z = 1;
                    objK = n93Var.k(p95Var, this);
                    if (objK == hr1Var) {
                        return hr1Var;
                    }
                } else {
                    if (i4 != 1) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fy9.e(obj);
                    objK = obj;
                }
                return new Float(Float.intBitsToFloat((int) (((p95) objK).a & 4294967295L)));
            case 3:
                float f4 = this.a0;
                pc2 pc2Var = (pc2) obj2;
                int i5 = this.Z;
                if (i5 == 0) {
                    fy9.e(obj);
                    lj ljVar = pc2Var.A0;
                    if (ljVar == null) {
                        return mm7Var;
                    }
                    Float f5 = new Float(f4);
                    lj7 lj7Var = ((Number) ljVar.e()).floatValue() < f4 ? pw7.a : pw7.b;
                    r00 r00Var = new r00(pc2Var, 2);
                    this.Z = 1;
                    if (lj.c(ljVar, f5, lj7Var, null, r00Var, this, 4) == hr1Var) {
                        return hr1Var;
                    }
                } else {
                    if (i5 != 1) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fy9.e(obj);
                }
                if (f4 != 0.0f) {
                    return mm7Var;
                }
                dz6 dz6Var = pc2Var.v0;
                if (dz6Var != null) {
                    dz6Var.m(null);
                }
                pc2Var.v0 = null;
                pc2Var.u0 = null;
                return mm7Var;
            default:
                jo2 jo2Var = (jo2) obj2;
                int i6 = this.Z;
                if (i6 != 0) {
                    if (i6 == 1) {
                        fy9.e(obj);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                vd6 vd6Var = (vd6) jo2Var.e.U.getValue();
                if (vd6Var == null) {
                    return mm7Var;
                }
                float f6 = this.a0;
                c82 c82Var = jo2Var.b;
                vd6 vd6VarB = vd6.b(vd6Var, null, false, 0, 0, null, 0, 0, 0, 0, 0.0f, 0.0f, true, ln4.i(f6), null, 0.0f, null, false, null, null, false, null, null, false, false, false, null, null, 134211583);
                this.Z = 1;
                return c82Var.e(vd6VarB, this) == hr1Var ? hr1Var : mm7Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fa(lk1 lk1Var, rp1 rp1Var) {
        super(2, rp1Var);
        this.Y = 2;
        this.b0 = lk1Var;
    }
}
