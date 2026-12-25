package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class hc3 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public int Z;
    public final /* synthetic */ qc3 a0;
    public final /* synthetic */ String b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hc3(qc3 qc3Var, String str, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.a0 = qc3Var;
        this.b0 = str;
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
        }
        return ((hc3) v(rp1Var, gr1Var)).x(mm7Var);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        String str = this.b0;
        qc3 qc3Var = this.a0;
        switch (i) {
            case 0:
                return new hc3(qc3Var, str, rp1Var, 0);
            case 1:
                return new hc3(qc3Var, str, rp1Var, 1);
            case 2:
                return new hc3(qc3Var, str, rp1Var, 2);
            case 3:
                return new hc3(qc3Var, str, rp1Var, 3);
            default:
                return new hc3(qc3Var, str, rp1Var, 4);
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        qc3 qc3Var = this.a0;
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
                h72 h72Var = qc3Var.b;
                xc3 xc3VarA = xc3.a((xc3) qc3Var.i.U.getValue(), 0, null, null, null, null, 0, 0, 0, false, false, 0, this.b0, 0, null, 0, 0, 0, null, null, null, 0L, null, 0L, 67092479);
                this.Z = 1;
                return h72Var.h(xc3VarA, this) == hr1Var ? hr1Var : mm7Var;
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
                h72 h72Var2 = qc3Var.b;
                xc3 xc3VarA2 = xc3.a((xc3) qc3Var.i.U.getValue(), 0, this.b0, null, null, null, 0, 0, 0, false, false, 0, null, 0, null, 0, 0, 0, null, null, null, 0L, null, 0L, 67108847);
                this.Z = 1;
                return h72Var2.h(xc3VarA2, this) == hr1Var ? hr1Var : mm7Var;
            case 2:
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
                h72 h72Var3 = qc3Var.b;
                xc3 xc3VarA3 = xc3.a((xc3) qc3Var.i.U.getValue(), 0, null, this.b0, null, null, 0, 0, 0, false, false, 0, null, 0, null, 0, 0, 0, null, null, null, 0L, null, 0L, 67108831);
                this.Z = 1;
                return h72Var3.h(xc3VarA3, this) == hr1Var ? hr1Var : mm7Var;
            case 3:
                int i5 = this.Z;
                if (i5 != 0) {
                    if (i5 == 1) {
                        fy9.e(obj);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                h72 h72Var4 = qc3Var.b;
                xc3 xc3VarA4 = xc3.a((xc3) qc3Var.i.U.getValue(), 0, null, null, this.b0, null, 0, 0, 0, false, false, 0, null, 0, null, 0, 0, 0, null, null, null, 0L, null, 0L, 67108799);
                this.Z = 1;
                return h72Var4.h(xc3VarA4, this) == hr1Var ? hr1Var : mm7Var;
            default:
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
                h72 h72Var5 = qc3Var.b;
                xc3 xc3VarA5 = xc3.a((xc3) qc3Var.i.U.getValue(), 0, null, null, null, null, 0, 0, 0, false, false, 0, null, 0, null, 0, 0, 0, this.b0, null, null, 0L, null, 0L, 66060287);
                this.Z = 1;
                return h72Var5.h(xc3VarA5, this) == hr1Var ? hr1Var : mm7Var;
        }
    }
}
