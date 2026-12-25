package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ve7 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public int Z;
    public final /* synthetic */ we7 a0;
    public final /* synthetic */ float b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ve7(we7 we7Var, float f, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.a0 = we7Var;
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
        }
        return ((ve7) v(rp1Var, gr1Var)).x(mm7Var);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        float f = this.b0;
        we7 we7Var = this.a0;
        switch (i) {
            case 0:
                return new ve7(we7Var, f, rp1Var, 0);
            default:
                return new ve7(we7Var, f, rp1Var, 1);
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        Object objC;
        Object objC2;
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        cw6 cw6Var = et9.a;
        float f = this.b0;
        hr1 hr1Var = hr1.U;
        we7 we7Var = this.a0;
        switch (i) {
            case 0:
                int i2 = this.Z;
                if (i2 == 0) {
                    fy9.e(obj);
                    lj ljVar = we7Var.n0;
                    if (ljVar == null) {
                        return mm7Var;
                    }
                    Float f2 = new Float(f);
                    d03 d03Var = we7Var.l0 ? cw6Var : we7Var.k0;
                    this.Z = 1;
                    objC = lj.c(ljVar, f2, d03Var, null, null, this, 12);
                    if (objC == hr1Var) {
                        return hr1Var;
                    }
                } else {
                    if (i2 != 1) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fy9.e(obj);
                    objC = obj;
                }
                return mm7Var;
            default:
                int i3 = this.Z;
                if (i3 == 0) {
                    fy9.e(obj);
                    lj ljVar2 = we7Var.m0;
                    if (ljVar2 == null) {
                        return mm7Var;
                    }
                    Float f3 = new Float(f);
                    d03 d03Var2 = we7Var.l0 ? cw6Var : we7Var.k0;
                    this.Z = 1;
                    objC2 = lj.c(ljVar2, f3, d03Var2, null, null, this, 12);
                    if (objC2 == hr1Var) {
                        return hr1Var;
                    }
                } else {
                    if (i3 != 1) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fy9.e(obj);
                    objC2 = obj;
                }
                return mm7Var;
        }
    }
}
