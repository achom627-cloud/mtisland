package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class kb2 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public int Z;
    public final /* synthetic */ lb2 a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kb2(lb2 lb2Var, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.a0 = lb2Var;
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
        return ((kb2) v(rp1Var, gr1Var)).x(mm7Var);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        lb2 lb2Var = this.a0;
        switch (i) {
            case 0:
                return new kb2(lb2Var, rp1Var, 0);
            case 1:
                return new kb2(lb2Var, rp1Var, 1);
            default:
                return new kb2(lb2Var, rp1Var, 2);
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        lb2 lb2Var = this.a0;
        hr1 hr1Var = hr1.U;
        switch (i) {
            case 0:
                int i2 = this.Z;
                if (i2 != 0) {
                    if (i2 == 1) {
                        fy9.e(obj);
                        return obj;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                ip7 ip7VarJ = lb2.j(lb2Var);
                this.Z = 1;
                Object objF = ip7VarJ.f(this);
                return objF == hr1Var ? hr1Var : objF;
            case 1:
                int i3 = this.Z;
                if (i3 != 0) {
                    if (i3 == 1) {
                        fy9.e(obj);
                        return obj;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                eb2 eb2VarG = lb2.j(lb2Var).g();
                this.Z = 1;
                Object objK = ((ei1) eb2VarG).k(this);
                return objK == hr1Var ? hr1Var : objK;
            default:
                int i4 = this.Z;
                if (i4 != 0) {
                    if (i4 == 1) {
                        fy9.e(obj);
                        return obj;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                eb2 eb2VarE = lb2.j(lb2Var).e();
                this.Z = 1;
                Object objK2 = ((ei1) eb2VarE).k(this);
                return objK2 == hr1Var ? hr1Var : objK2;
        }
    }
}
