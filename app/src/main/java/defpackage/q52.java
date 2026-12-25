package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class q52 implements t13 {
    public final /* synthetic */ int U;
    public final /* synthetic */ t13 V;
    public final /* synthetic */ rv2 W;

    public /* synthetic */ q52(t13 t13Var, rv2 rv2Var, int i) {
        this.U = i;
        this.V = t13Var;
        this.W = rv2Var;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x005d  */
    /* JADX WARN: Code duplicated, block: B:9:0x0024  */
    @Override // defpackage.t13
    public final Object a(u13 u13Var, rp1 rp1Var) {
        n52 n52Var;
        r52 r52Var;
        int i = this.U;
        mm7 mm7Var = mm7.a;
        rv2 rv2Var = this.W;
        t13 t13Var = this.V;
        hr1 hr1Var = hr1.U;
        int i2 = 1;
        switch (i) {
            case 0:
                if (rp1Var instanceof n52) {
                    n52Var = (n52) rp1Var;
                    int i3 = n52Var.Y;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        n52Var.Y = i3 - Integer.MIN_VALUE;
                    } else {
                        n52Var = new n52(this, rp1Var);
                    }
                } else {
                    n52Var = new n52(this, rp1Var);
                }
                Object obj = n52Var.X;
                int i4 = n52Var.Y;
                if (i4 == 0) {
                    fy9.e(obj);
                    p52 p52Var = new p52(u13Var, rv2Var, 0);
                    n52Var.Y = 1;
                    return t13Var.a(p52Var, n52Var) == hr1Var ? hr1Var : mm7Var;
                }
                if (i4 == 1) {
                    fy9.e(obj);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                if (rp1Var instanceof r52) {
                    r52Var = (r52) rp1Var;
                    int i5 = r52Var.Y;
                    if ((i5 & Integer.MIN_VALUE) != 0) {
                        r52Var.Y = i5 - Integer.MIN_VALUE;
                    } else {
                        r52Var = new r52(this, rp1Var);
                    }
                } else {
                    r52Var = new r52(this, rp1Var);
                }
                Object obj2 = r52Var.X;
                int i6 = r52Var.Y;
                if (i6 == 0) {
                    fy9.e(obj2);
                    p52 p52Var2 = new p52(u13Var, rv2Var, i2);
                    r52Var.Y = 1;
                    return t13Var.a(p52Var2, r52Var) == hr1Var ? hr1Var : mm7Var;
                }
                if (i6 == 1) {
                    fy9.e(obj2);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
