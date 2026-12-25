package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class hw0 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public int Z;
    public final /* synthetic */ qx0 a0;
    public final /* synthetic */ gr0 b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hw0(qx0 qx0Var, gr0 gr0Var, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.a0 = qx0Var;
        this.b0 = gr0Var;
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
        return ((hw0) v(rp1Var, gr1Var)).x(mm7Var);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        gr0 gr0Var = this.b0;
        qx0 qx0Var = this.a0;
        switch (i) {
            case 0:
                return new hw0(qx0Var, gr0Var, rp1Var, 0);
            default:
                return new hw0(qx0Var, gr0Var, rp1Var, 1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0051  */
    /* JADX WARN: Code duplicated, block: B:23:0x0062  */
    /* JADX WARN: Code duplicated, block: B:38:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.u00
    public final Object x(Object obj) {
        ju0 ju0Var;
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        gr0 gr0Var = this.b0;
        hr1 hr1Var = hr1.U;
        qx0 qx0Var = this.a0;
        switch (i) {
            case 0:
                int i2 = this.Z;
                if (i2 == 0) {
                    fy9.e(obj);
                    this.Z = 1;
                    return qx0.a(qx0Var, gr0Var, this) == hr1Var ? hr1Var : mm7Var;
                }
                if (i2 == 1) {
                    fy9.e(obj);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                tz6 tz6Var = qx0Var.w0;
                int i3 = this.Z;
                if (i3 != 0) {
                    if (i3 == 1) {
                        fy9.e(obj);
                        if (((Boolean) obj) != null) {
                            ju0Var = new ju0(6, qx0Var, null);
                            this.Z = 2;
                            if (i70.h(1500L, ju0Var, this) != hr1Var) {
                            }
                        }
                    } else {
                        if (i3 != 2) {
                            if (i3 == 3) {
                                fy9.e(obj);
                                return mm7Var;
                            }
                            ev2.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        fy9.e(obj);
                    }
                    this.Z = 3;
                    if (qx0.a(qx0Var, gr0Var, this) != hr1Var) {
                        return mm7Var;
                    }
                } else {
                    fy9.e(obj);
                    if (tz6Var.getValue() != null) {
                        tz6Var.k(null);
                        ju0 ju0Var2 = new ju0(7, qx0Var, null);
                        this.Z = 1;
                        obj = i70.h(300L, ju0Var2, this);
                        if (obj != hr1Var) {
                            if (((Boolean) obj) != null) {
                                ju0Var = new ju0(6, qx0Var, null);
                                this.Z = 2;
                                if (i70.h(1500L, ju0Var, this) != hr1Var) {
                                    this.Z = 3;
                                    if (qx0.a(qx0Var, gr0Var, this) != hr1Var) {
                                        return mm7Var;
                                    }
                                }
                            } else {
                                this.Z = 3;
                                if (qx0.a(qx0Var, gr0Var, this) != hr1Var) {
                                    return mm7Var;
                                }
                            }
                        }
                    } else {
                        this.Z = 3;
                        if (qx0.a(qx0Var, gr0Var, this) != hr1Var) {
                            return mm7Var;
                        }
                    }
                }
                return hr1Var;
        }
    }
}
