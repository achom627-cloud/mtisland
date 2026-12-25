package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class s23 implements u13 {
    public final /* synthetic */ int U = 0;
    public final /* synthetic */ u13 V;
    public final /* synthetic */ n93 W;

    public s23(u13 u13Var, n93 n93Var) {
        this.V = u13Var;
        this.W = n93Var;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x007b  */
    /* JADX WARN: Code duplicated, block: B:9:0x0026  */
    @Override // defpackage.u13
    public final Object b(Object obj, rp1 rp1Var) {
        r23 r23Var;
        e33 e33Var;
        int i = this.U;
        mm7 mm7Var = mm7.a;
        n93 n93Var = this.W;
        int i2 = 0;
        u13 u13Var = this.V;
        hr1 hr1Var = hr1.U;
        switch (i) {
            case 0:
                if (rp1Var instanceof r23) {
                    r23Var = (r23) rp1Var;
                    int i3 = r23Var.Y;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        r23Var.Y = i3 - Integer.MIN_VALUE;
                    } else {
                        r23Var = new r23(this, rp1Var);
                    }
                } else {
                    r23Var = new r23(this, rp1Var);
                }
                Object objK = r23Var.X;
                int i4 = r23Var.Y;
                if (i4 == 0) {
                    fy9.e(objK);
                    r23Var.a0 = obj;
                    r23Var.b0 = 0;
                    r23Var.Y = 1;
                    objK = n93Var.k(obj, r23Var);
                    if (objK != hr1Var) {
                    }
                    return hr1Var;
                }
                if (i4 != 1) {
                    if (i4 == 2) {
                        fy9.e(objK);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                i2 = r23Var.b0;
                obj = r23Var.a0;
                fy9.e(objK);
                if (!((Boolean) objK).booleanValue()) {
                    throw new e(this);
                }
                r23Var.a0 = null;
                r23Var.b0 = i2;
                r23Var.Y = 2;
                if (u13Var.b(obj, r23Var) != hr1Var) {
                    return mm7Var;
                }
                return hr1Var;
            default:
                if (rp1Var instanceof e33) {
                    e33Var = (e33) rp1Var;
                    int i5 = e33Var.Y;
                    if ((i5 & Integer.MIN_VALUE) != 0) {
                        e33Var.Y = i5 - Integer.MIN_VALUE;
                    } else {
                        e33Var = new e33(this, rp1Var);
                    }
                } else {
                    e33Var = new e33(this, rp1Var);
                }
                Object obj2 = e33Var.X;
                int i6 = e33Var.Y;
                if (i6 == 0) {
                    fy9.e(obj2);
                    e33Var.a0 = obj;
                    e33Var.b0 = u13Var;
                    e33Var.c0 = 0;
                    e33Var.Y = 1;
                    if (n93Var.k(obj, e33Var) != hr1Var) {
                    }
                    return hr1Var;
                }
                if (i6 != 1) {
                    if (i6 == 2) {
                        fy9.e(obj2);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                i2 = e33Var.c0;
                u13Var = e33Var.b0;
                obj = e33Var.a0;
                fy9.e(obj2);
                e33Var.a0 = null;
                e33Var.b0 = null;
                e33Var.c0 = i2;
                e33Var.Y = 2;
                if (u13Var.b(obj, e33Var) != hr1Var) {
                    return mm7Var;
                }
                return hr1Var;
        }
    }

    public s23(n93 n93Var, u13 u13Var) {
        this.W = n93Var;
        this.V = u13Var;
    }
}
