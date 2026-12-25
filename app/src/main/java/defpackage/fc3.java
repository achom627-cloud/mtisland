package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class fc3 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public int Z;
    public final /* synthetic */ qc3 a0;
    public final /* synthetic */ boolean b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fc3(qc3 qc3Var, boolean z, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.a0 = qc3Var;
        this.b0 = z;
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
        return ((fc3) v(rp1Var, gr1Var)).x(mm7Var);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        qc3 qc3Var = this.a0;
        boolean z = this.b0;
        switch (i) {
            case 0:
                return new fc3(qc3Var, z, rp1Var, 0);
            case 1:
                return new fc3(qc3Var, z, rp1Var, 1);
            default:
                return new fc3(z, qc3Var, rp1Var);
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
                xc3 xc3VarA = xc3.a((xc3) qc3Var.i.U.getValue(), 0, null, null, null, null, 0, 0, 0, this.b0, false, 0, null, 0, null, 0, 0, 0, null, null, null, 0L, null, 0L, 67106815);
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
                xc3 xc3VarA2 = xc3.a((xc3) qc3Var.i.U.getValue(), 0, null, null, null, null, 0, 0, 0, false, this.b0, 0, null, 0, null, 0, 0, 0, null, null, null, 0L, null, 0L, 67104767);
                this.Z = 1;
                return h72Var2.h(xc3VarA2, this) == hr1Var ? hr1Var : mm7Var;
            default:
                int i4 = this.Z;
                if (i4 != 0) {
                    if (i4 == 1 || i4 == 2) {
                        fy9.e(obj);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                dq6 dq6Var = qc3Var.k;
                if (this.b0) {
                    jl7 jl7Var = new jl7("barcode_scanner");
                    this.Z = 1;
                    if (dq6Var.b(jl7Var, this) != hr1Var) {
                        return mm7Var;
                    }
                } else {
                    this.Z = 2;
                    if (dq6Var.b(sl7.a, this) != hr1Var) {
                        return mm7Var;
                    }
                }
                return hr1Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fc3(boolean z, qc3 qc3Var, rp1 rp1Var) {
        super(2, rp1Var);
        this.Y = 2;
        this.b0 = z;
        this.a0 = qc3Var;
    }
}
