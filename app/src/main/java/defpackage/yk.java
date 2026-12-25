package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class yk extends e67 implements n93 {
    public final /* synthetic */ int Y = 0;
    public int Z;
    public final /* synthetic */ lj a0;
    public final /* synthetic */ float b0;
    public final /* synthetic */ float c0;
    public final /* synthetic */ Object d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yk(lj ljVar, float f, xy6 xy6Var, float f2, rp1 rp1Var) {
        super(2, rp1Var);
        this.a0 = ljVar;
        this.b0 = f;
        this.d0 = xy6Var;
        this.c0 = f2;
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
        }
        return ((yk) v(rp1Var, gr1Var)).x(mm7Var);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        Object obj2 = this.d0;
        switch (i) {
            case 0:
                return new yk((dt7) obj2, this.a0, this.b0, this.c0, rp1Var);
            default:
                float f = this.c0;
                return new yk(this.a0, this.b0, (xy6) obj2, f, rp1Var);
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        lj ljVar;
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        float f = this.b0;
        float f2 = this.c0;
        Object obj2 = this.d0;
        hr1 hr1Var = hr1.U;
        switch (i) {
            case 0:
                dt7 dt7Var = (dt7) obj2;
                int i2 = this.Z;
                lj ljVar2 = this.a0;
                if (i2 == 0) {
                    fy9.e(obj);
                    dt7Var.d();
                    Float f3 = new Float(f);
                    ljVar = ljVar2;
                    xy6 xy6VarE = u2a.e(0.0f, 0.0f, null, 7);
                    this.Z = 1;
                    if (lj.c(ljVar, f3, xy6VarE, null, null, this, 12) != hr1Var) {
                    }
                    return hr1Var;
                }
                if (i2 != 1) {
                    if (i2 == 2) {
                        fy9.e(obj);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                ljVar = ljVar2;
                dt7Var.e();
                Float f4 = new Float(f2);
                xy6 xy6VarE2 = u2a.e(0.0f, 0.0f, null, 7);
                this.Z = 2;
                if (lj.c(ljVar, f4, xy6VarE2, null, null, this, 12) != hr1Var) {
                    return mm7Var;
                }
                return hr1Var;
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
                lj ljVar3 = this.a0;
                float fL = qz0.l(ljVar3) + ((f - ((Number) ljVar3.e()).floatValue()) * f2);
                this.Z = 1;
                return qz0.B(ljVar3, this.b0, (xy6) obj2, fL, 0.0f, null, null, null, null, this, 1016) == hr1Var ? hr1Var : mm7Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yk(dt7 dt7Var, lj ljVar, float f, float f2, rp1 rp1Var) {
        super(2, rp1Var);
        this.d0 = dt7Var;
        this.a0 = ljVar;
        this.b0 = f;
        this.c0 = f2;
    }
}
