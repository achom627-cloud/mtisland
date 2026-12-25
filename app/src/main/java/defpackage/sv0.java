package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class sv0 implements t13 {
    public final /* synthetic */ int U;
    public final /* synthetic */ s33 V;

    public /* synthetic */ sv0(s33 s33Var, int i) {
        this.U = i;
        this.V = s33Var;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x005d  */
    /* JADX WARN: Code duplicated, block: B:39:0x0098  */
    /* JADX WARN: Code duplicated, block: B:9:0x0022  */
    @Override // defpackage.t13
    public final Object a(u13 u13Var, rp1 rp1Var) {
        pv0 pv0Var;
        xo2 xo2Var;
        w75 w75Var;
        int i = this.U;
        mm7 mm7Var = mm7.a;
        s33 s33Var = this.V;
        hr1 hr1Var = hr1.U;
        switch (i) {
            case 0:
                if (rp1Var instanceof pv0) {
                    pv0Var = (pv0) rp1Var;
                    int i2 = pv0Var.Y;
                    if ((i2 & Integer.MIN_VALUE) != 0) {
                        pv0Var.Y = i2 - Integer.MIN_VALUE;
                    } else {
                        pv0Var = new pv0(this, rp1Var);
                    }
                } else {
                    pv0Var = new pv0(this, rp1Var);
                }
                Object obj = pv0Var.X;
                int i3 = pv0Var.Y;
                if (i3 == 0) {
                    fy9.e(obj);
                    rv0 rv0Var = new rv0(u13Var, 0);
                    pv0Var.Y = 1;
                    return s33Var.a(rv0Var, pv0Var) == hr1Var ? hr1Var : mm7Var;
                }
                if (i3 == 1) {
                    fy9.e(obj);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 1:
                if (rp1Var instanceof xo2) {
                    xo2Var = (xo2) rp1Var;
                    int i4 = xo2Var.Y;
                    if ((i4 & Integer.MIN_VALUE) != 0) {
                        xo2Var.Y = i4 - Integer.MIN_VALUE;
                    } else {
                        xo2Var = new xo2(this, rp1Var);
                    }
                } else {
                    xo2Var = new xo2(this, rp1Var);
                }
                Object obj2 = xo2Var.X;
                int i5 = xo2Var.Y;
                if (i5 == 0) {
                    fy9.e(obj2);
                    rv0 rv0Var2 = new rv0(u13Var, 28);
                    xo2Var.Y = 1;
                    return s33Var.a(rv0Var2, xo2Var) == hr1Var ? hr1Var : mm7Var;
                }
                if (i5 == 1) {
                    fy9.e(obj2);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                if (rp1Var instanceof w75) {
                    w75Var = (w75) rp1Var;
                    int i6 = w75Var.Y;
                    if ((i6 & Integer.MIN_VALUE) != 0) {
                        w75Var.Y = i6 - Integer.MIN_VALUE;
                    } else {
                        w75Var = new w75(this, rp1Var);
                    }
                } else {
                    w75Var = new w75(this, rp1Var);
                }
                Object obj3 = w75Var.X;
                int i7 = w75Var.Y;
                if (i7 == 0) {
                    fy9.e(obj3);
                    od3 od3Var = new od3(u13Var, 12);
                    w75Var.Y = 1;
                    return s33Var.a(od3Var, w75Var) == hr1Var ? hr1Var : mm7Var;
                }
                if (i7 == 1) {
                    fy9.e(obj3);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
