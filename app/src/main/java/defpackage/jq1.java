package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class jq1 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public int Z;
    public final /* synthetic */ pq5 a0;
    public final /* synthetic */ ka7 b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jq1(pq5 pq5Var, ka7 ka7Var, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.a0 = pq5Var;
        this.b0 = ka7Var;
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
        return ((jq1) v(rp1Var, gr1Var)).x(mm7Var);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        switch (this.Y) {
            case 0:
                return new jq1(this.a0, this.b0, rp1Var, 0);
            case 1:
                return new jq1(this.a0, this.b0, rp1Var, 1);
            default:
                return new jq1(this.a0, this.b0, rp1Var, 2);
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        ka7 ka7Var = this.b0;
        pq5 pq5Var = this.a0;
        hr1 hr1Var = hr1.U;
        mm7 mm7Var = mm7.a;
        rp1 rp1Var = null;
        int i2 = 1;
        switch (i) {
            case 0:
                int i3 = this.Z;
                if (i3 == 0) {
                    fy9.e(obj);
                    this.Z = 1;
                    Object objD = l69.d(new wc3(pq5Var, ka7Var, rp1Var, i2), this);
                    if (objD != hr1Var) {
                        objD = mm7Var;
                    }
                    if (objD == hr1Var) {
                        return hr1Var;
                    }
                } else {
                    if (i3 != 1) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fy9.e(obj);
                }
                return mm7Var;
            case 1:
                int i4 = this.Z;
                if (i4 == 0) {
                    fy9.e(obj);
                    this.Z = 1;
                    Object objB = w0a.b(pq5Var, new vt1(ka7Var, null, 2), this);
                    if (objB != hr1Var) {
                        objB = mm7Var;
                    }
                    if (objB == hr1Var) {
                        return hr1Var;
                    }
                } else {
                    if (i4 != 1) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fy9.e(obj);
                }
                return mm7Var;
            default:
                int i5 = this.Z;
                if (i5 == 0) {
                    fy9.e(obj);
                    this.Z = 1;
                    qg4 qg4Var = new qg4(ka7Var, 0);
                    rg4 rg4Var = new rg4(ka7Var, 0);
                    rg4 rg4Var2 = new rg4(ka7Var, 1);
                    a0 a0Var = new a0(26, ka7Var);
                    float f = hi2.a;
                    Object objB2 = w0a.b(pq5Var, new bi2(new gg1(29), new g8(8, qg4Var), a0Var, rg4Var2, new ip1(7, rg4Var), (rp1) null), this);
                    if (objB2 != hr1Var) {
                        objB2 = mm7Var;
                    }
                    if (objB2 != hr1Var) {
                        objB2 = mm7Var;
                    }
                    if (objB2 != hr1Var) {
                        objB2 = mm7Var;
                    }
                    if (objB2 == hr1Var) {
                        return hr1Var;
                    }
                } else {
                    if (i5 != 1) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fy9.e(obj);
                }
                return mm7Var;
        }
    }
}
