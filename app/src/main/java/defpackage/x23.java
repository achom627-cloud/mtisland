package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class x23 implements u13 {
    public final /* synthetic */ int U;
    public final /* synthetic */ n93 V;
    public final /* synthetic */ j26 W;

    public /* synthetic */ x23(n93 n93Var, j26 j26Var, int i) {
        this.U = i;
        this.V = n93Var;
        this.W = j26Var;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x006d  */
    /* JADX WARN: Code duplicated, block: B:9:0x0024  */
    @Override // defpackage.u13
    public final Object b(Object obj, rp1 rp1Var) {
        w23 w23Var;
        a33 a33Var;
        int i = this.U;
        j26 j26Var = this.W;
        mm7 mm7Var = mm7.a;
        n93 n93Var = this.V;
        hr1 hr1Var = hr1.U;
        switch (i) {
            case 0:
                if (rp1Var instanceof w23) {
                    w23Var = (w23) rp1Var;
                    int i2 = w23Var.Y;
                    if ((i2 & Integer.MIN_VALUE) != 0) {
                        w23Var.Y = i2 - Integer.MIN_VALUE;
                    } else {
                        w23Var = new w23(this, rp1Var);
                    }
                } else {
                    w23Var = new w23(this, rp1Var);
                }
                Object objK = w23Var.X;
                int i3 = w23Var.Y;
                if (i3 == 0) {
                    fy9.e(objK);
                    w23Var.a0 = obj;
                    w23Var.Y = 1;
                    objK = n93Var.k(obj, w23Var);
                    if (objK == hr1Var) {
                        return hr1Var;
                    }
                } else {
                    if (i3 != 1) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    obj = w23Var.a0;
                    fy9.e(objK);
                }
                if (!((Boolean) objK).booleanValue()) {
                    return mm7Var;
                }
                j26Var.U = obj;
                throw new e(this);
            default:
                if (rp1Var instanceof a33) {
                    a33Var = (a33) rp1Var;
                    int i4 = a33Var.Y;
                    if ((i4 & Integer.MIN_VALUE) != 0) {
                        a33Var.Y = i4 - Integer.MIN_VALUE;
                    } else {
                        a33Var = new a33(this, rp1Var);
                    }
                } else {
                    a33Var = new a33(this, rp1Var);
                }
                Object objK2 = a33Var.X;
                int i5 = a33Var.Y;
                if (i5 == 0) {
                    fy9.e(objK2);
                    a33Var.a0 = obj;
                    a33Var.Y = 1;
                    objK2 = n93Var.k(obj, a33Var);
                    if (objK2 == hr1Var) {
                        return hr1Var;
                    }
                } else {
                    if (i5 != 1) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    obj = a33Var.a0;
                    fy9.e(objK2);
                }
                if (!((Boolean) objK2).booleanValue()) {
                    return mm7Var;
                }
                j26Var.U = obj;
                throw new e(this);
        }
    }
}
