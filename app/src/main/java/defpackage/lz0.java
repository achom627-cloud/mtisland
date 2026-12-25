package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class lz0 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public int Z;
    public final /* synthetic */ an0 a0;
    public final /* synthetic */ bn0 b0;
    public final /* synthetic */ xy6 c0;
    public final /* synthetic */ float d0;
    public final /* synthetic */ float e0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lz0(an0 an0Var, bn0 bn0Var, xy6 xy6Var, float f, float f2, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.a0 = an0Var;
        this.b0 = bn0Var;
        this.c0 = xy6Var;
        this.d0 = f;
        this.e0 = f2;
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
        return ((lz0) v(rp1Var, gr1Var)).x(mm7Var);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        switch (this.Y) {
            case 0:
                return new lz0(this.a0, this.b0, this.c0, this.d0, this.e0, rp1Var, 0);
            case 1:
                return new lz0(this.a0, this.b0, this.c0, this.d0, this.e0, rp1Var, 1);
            default:
                return new lz0(this.a0, this.b0, this.c0, this.d0, this.e0, rp1Var, 2);
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        float f = this.e0;
        float f2 = this.d0;
        bn0 bn0Var = this.b0;
        an0 an0Var = this.a0;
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
                lj ljVar = an0Var.a;
                float f3 = bn0Var.e;
                float fC = qz0.c(ljVar, f2, f, f3);
                this.Z = 1;
                return qz0.B(ljVar, f3, this.c0, fC, 0.0f, null, null, null, null, this, 1016) == hr1Var ? hr1Var : mm7Var;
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
                lj ljVar2 = an0Var.c;
                float f4 = bn0Var.i;
                float fC2 = qz0.c(ljVar2, f2, f, f4);
                this.Z = 1;
                return qz0.B(ljVar2, f4, this.c0, fC2, 0.0f, null, null, null, null, this, 1016) == hr1Var ? hr1Var : mm7Var;
            default:
                int i4 = this.Z;
                if (i4 != 0) {
                    if (i4 == 1) {
                        fy9.e(obj);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                lj ljVar3 = an0Var.d;
                float f5 = bn0Var.j;
                float fC3 = qz0.c(ljVar3, f2, f, f5);
                this.Z = 1;
                return qz0.B(ljVar3, f5, this.c0, fC3, 0.0f, null, null, null, null, this, 1016) == hr1Var ? hr1Var : mm7Var;
        }
    }
}
