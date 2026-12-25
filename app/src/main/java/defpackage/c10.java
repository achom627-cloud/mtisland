package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class c10 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public int Z;
    public final /* synthetic */ lj a0;
    public final /* synthetic */ float b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c10(lj ljVar, float f, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.a0 = ljVar;
        this.b0 = f;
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
            case 2:
                break;
            case 3:
                break;
            case 4:
                break;
        }
        return ((c10) v(rp1Var, gr1Var)).x(mm7Var);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        float f = this.b0;
        lj ljVar = this.a0;
        switch (i) {
            case 0:
                return new c10(ljVar, f, rp1Var, 0);
            case 1:
                return new c10(ljVar, f, rp1Var, 1);
            case 2:
                return new c10(ljVar, f, rp1Var, 2);
            case 3:
                return new c10(ljVar, f, rp1Var, 3);
            case 4:
                return new c10(ljVar, f, rp1Var, 4);
            default:
                return new c10(ljVar, f, rp1Var, 5);
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        lj ljVar = this.a0;
        mm7 mm7Var = mm7.a;
        float f = this.b0;
        hr1 hr1Var = hr1.U;
        switch (i) {
            case 0:
                int i2 = this.Z;
                if (i2 != 0) {
                    if (i2 == 1) {
                        fy9.e(obj);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                Float f2 = new Float(f);
                lj ljVar2 = this.a0;
                lj7 lj7Var = ((Number) ljVar2.e()).floatValue() < f ? pw7.a : pw7.b;
                this.Z = 1;
                return lj.c(ljVar2, f2, lj7Var, null, null, this, 12) == hr1Var ? hr1Var : mm7Var;
            case 1:
                int i3 = this.Z;
                if (i3 == 0) {
                    fy9.e(obj);
                    Float f3 = new Float(1.0f);
                    this.Z = 1;
                    if (ljVar.h(this, f3) != hr1Var) {
                    }
                    return hr1Var;
                }
                if (i3 != 1) {
                    if (i3 == 2) {
                        fy9.e(obj);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                Float f4 = new Float(0.0f);
                lj7 lj7VarF = u2a.f((int) (220.0f / f), 0, nm2.d, 2);
                this.Z = 2;
                if (lj.c(this.a0, f4, lj7VarF, null, null, this, 12) != hr1Var) {
                    return mm7Var;
                }
                return hr1Var;
            case 2:
                int i4 = this.Z;
                if (i4 == 0) {
                    fy9.e(obj);
                    Float f5 = new Float(0.0f);
                    this.Z = 1;
                    if (ljVar.h(this, f5) != hr1Var) {
                    }
                    return hr1Var;
                }
                if (i4 != 1) {
                    if (i4 == 2) {
                        fy9.e(obj);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                Float f6 = new Float(1.0f);
                lj7 lj7VarF2 = u2a.f((int) (1500.0f / f), 0, vz0.a, 2);
                this.Z = 2;
                if (lj.c(this.a0, f6, lj7VarF2, null, null, this, 12) != hr1Var) {
                    return mm7Var;
                }
                return hr1Var;
            case 3:
                int i5 = this.Z;
                if (i5 == 0) {
                    fy9.e(obj);
                    Float f7 = new Float(((Number) ljVar.e()).floatValue() + f);
                    this.Z = 1;
                    return ljVar.h(this, f7) == hr1Var ? hr1Var : mm7Var;
                }
                if (i5 == 1) {
                    fy9.e(obj);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 4:
                int i6 = this.Z;
                if (i6 == 0) {
                    fy9.e(obj);
                    ch2 ch2Var = new ch2(f);
                    this.Z = 1;
                    return lj.c(this.a0, ch2Var, null, null, null, this, 14) == hr1Var ? hr1Var : mm7Var;
                }
                if (i6 == 1) {
                    fy9.e(obj);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                int i7 = this.Z;
                if (i7 == 0) {
                    fy9.e(obj);
                    ch2 ch2Var2 = new ch2(f);
                    this.Z = 1;
                    return lj.c(this.a0, ch2Var2, null, null, null, this, 14) == hr1Var ? hr1Var : mm7Var;
                }
                if (i7 == 1) {
                    fy9.e(obj);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
