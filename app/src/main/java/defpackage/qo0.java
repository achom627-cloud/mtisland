package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class qo0 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public int Z;
    public final /* synthetic */ xl a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qo0(xl xlVar, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.a0 = xlVar;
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
        return ((qo0) v(rp1Var, gr1Var)).x(mm7Var);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        xl xlVar = this.a0;
        switch (i) {
            case 0:
                return new qo0(xlVar, rp1Var, 0);
            case 1:
                return new qo0(xlVar, rp1Var, 1);
            default:
                return new qo0(xlVar, rp1Var, 2);
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        xl xlVar = this.a0;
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
                an0 an0Var = (an0) xlVar.X;
                bn0 bn0Var = ((ed0) xlVar.W).h;
                this.Z = 1;
                return an0Var.a(bn0Var, 0.0f, this) == hr1Var ? hr1Var : mm7Var;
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
                an0 an0Var2 = (an0) xlVar.X;
                bn0 bn0Var2 = ((ed0) xlVar.W).k;
                this.Z = 1;
                return an0Var2.a(bn0Var2, 0.0f, this) == hr1Var ? hr1Var : mm7Var;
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
                an0 an0Var3 = (an0) xlVar.X;
                bn0 bn0Var3 = ((ed0) xlVar.W).m;
                this.Z = 1;
                return an0Var3.a(bn0Var3, 1.0f, this) == hr1Var ? hr1Var : mm7Var;
        }
    }
}
