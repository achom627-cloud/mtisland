package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class pd3 implements t13 {
    public final /* synthetic */ int U;
    public final /* synthetic */ xv0 V;

    public /* synthetic */ pd3(xv0 xv0Var, int i) {
        this.U = i;
        this.V = xv0Var;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x005d  */
    /* JADX WARN: Code duplicated, block: B:9:0x0022  */
    @Override // defpackage.t13
    public final Object a(u13 u13Var, rp1 rp1Var) {
        md3 md3Var;
        j65 j65Var;
        int i = this.U;
        mm7 mm7Var = mm7.a;
        xv0 xv0Var = this.V;
        hr1 hr1Var = hr1.U;
        switch (i) {
            case 0:
                if (rp1Var instanceof md3) {
                    md3Var = (md3) rp1Var;
                    int i2 = md3Var.Y;
                    if ((i2 & Integer.MIN_VALUE) != 0) {
                        md3Var.Y = i2 - Integer.MIN_VALUE;
                    } else {
                        md3Var = new md3(this, rp1Var);
                    }
                } else {
                    md3Var = new md3(this, rp1Var);
                }
                Object obj = md3Var.X;
                int i3 = md3Var.Y;
                if (i3 == 0) {
                    fy9.e(obj);
                    od3 od3Var = new od3(u13Var, 0);
                    md3Var.Y = 1;
                    return xv0Var.a(od3Var, md3Var) == hr1Var ? hr1Var : mm7Var;
                }
                if (i3 == 1) {
                    fy9.e(obj);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                if (rp1Var instanceof j65) {
                    j65Var = (j65) rp1Var;
                    int i4 = j65Var.Y;
                    if ((i4 & Integer.MIN_VALUE) != 0) {
                        j65Var.Y = i4 - Integer.MIN_VALUE;
                    } else {
                        j65Var = new j65(this, rp1Var);
                    }
                } else {
                    j65Var = new j65(this, rp1Var);
                }
                Object obj2 = j65Var.X;
                int i5 = j65Var.Y;
                if (i5 == 0) {
                    fy9.e(obj2);
                    od3 od3Var2 = new od3(u13Var, 9);
                    j65Var.Y = 1;
                    return xv0Var.a(od3Var2, j65Var) == hr1Var ? hr1Var : mm7Var;
                }
                if (i5 == 1) {
                    fy9.e(obj2);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
