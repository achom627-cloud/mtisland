package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class b77 extends e67 implements n93 {
    public int Y;
    public final /* synthetic */ boolean Z;
    public final /* synthetic */ boolean a0;
    public final /* synthetic */ lj b0;
    public final /* synthetic */ boolean c0;
    public final /* synthetic */ oy4 d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b77(boolean z, boolean z2, lj ljVar, boolean z3, oy4 oy4Var, rp1 rp1Var) {
        super(2, rp1Var);
        this.Z = z;
        this.a0 = z2;
        this.b0 = ljVar;
        this.c0 = z3;
        this.d0 = oy4Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        return ((b77) v((rp1) obj2, (gr1) obj)).x(mm7.a);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        return new b77(this.Z, this.a0, this.b0, this.c0, this.d0, rp1Var);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00b9 A[RETURN] */
    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        if (i != 0) {
            if (i == 1) {
                fy9.e(obj);
                return mm7Var;
            }
            if (i == 2) {
                fy9.e(obj);
                return mm7Var;
            }
            if (i == 3) {
                fy9.e(obj);
                return mm7Var;
            }
            ev2.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        fy9.e(obj);
        ji4 ji4Var = (ji4) this.d0.getValue();
        if (ji4Var != null) {
            float fB = ji4Var.b();
            lj ljVar = this.b0;
            hr1 hr1Var = hr1.U;
            boolean z = this.Z;
            if (z && this.a0) {
                Float f = new Float(1.0f);
                lj7 lj7VarF = u2a.f((int) ((1.0f - ((Number) ljVar.e()).floatValue()) * fB), 0, nm2.d, 2);
                this.Y = 1;
                if (lj.c(this.b0, f, lj7VarF, null, null, this, 12) == hr1Var) {
                    return hr1Var;
                }
            } else if (!z) {
                if (!this.c0 || ((Number) ljVar.e()).floatValue() < 1.0f) {
                    Float f2 = new Float(0.0f);
                    lj7 lj7VarF2 = u2a.f((int) (((Number) ljVar.e()).floatValue() * fB), 0, nm2.d, 2);
                    this.Y = 3;
                    if (lj.c(this.b0, f2, lj7VarF2, null, null, this, 12) == hr1Var) {
                        return hr1Var;
                    }
                } else {
                    Float f3 = new Float(0.0f);
                    this.Y = 2;
                    if (ljVar.h(this, f3) == hr1Var) {
                        return hr1Var;
                    }
                }
            }
        }
        return mm7Var;
    }
}
