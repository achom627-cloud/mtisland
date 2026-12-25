package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ec3 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public int Z;
    public final /* synthetic */ qc3 a0;
    public final /* synthetic */ long b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ec3(qc3 qc3Var, long j, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.a0 = qc3Var;
        this.b0 = j;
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
        return ((ec3) v(rp1Var, gr1Var)).x(mm7Var);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        switch (this.Y) {
            case 0:
                return new ec3(this.a0, this.b0, rp1Var, 0);
            default:
                return new ec3(this.a0, this.b0, rp1Var, 1);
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
                xc3 xc3VarA = xc3.a((xc3) qc3Var.i.U.getValue(), 0, null, null, null, null, 0, 0, 0, false, false, 0, null, 0, null, 0, 0, 0, null, null, null, this.b0, null, 0L, 58720255);
                this.Z = 1;
                return h72Var.h(xc3VarA, this) == hr1Var ? hr1Var : mm7Var;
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
                h72 h72Var2 = qc3Var.b;
                xc3 xc3VarA2 = xc3.a((xc3) qc3Var.i.U.getValue(), 0, null, null, null, null, 0, 0, 0, false, false, 0, null, 0, null, 0, 0, 0, null, null, null, 0L, null, this.b0, 33554431);
                this.Z = 1;
                return h72Var2.h(xc3VarA2, this) == hr1Var ? hr1Var : mm7Var;
        }
    }
}
