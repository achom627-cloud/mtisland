package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class wg1 implements t13 {
    public final /* synthetic */ int U;
    public final /* synthetic */ s33 V;
    public final /* synthetic */ fh1 W;

    public /* synthetic */ wg1(s33 s33Var, fh1 fh1Var, int i) {
        this.U = i;
        this.V = s33Var;
        this.W = fh1Var;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x005e  */
    /* JADX WARN: Code duplicated, block: B:39:0x0098  */
    /* JADX WARN: Code duplicated, block: B:54:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:9:0x0024  */
    @Override // defpackage.t13
    public final Object a(u13 u13Var, rp1 rp1Var) {
        tg1 tg1Var;
        xg1 xg1Var;
        zg1 zg1Var;
        bh1 bh1Var;
        int i = this.U;
        mm7 mm7Var = mm7.a;
        fh1 fh1Var = this.W;
        s33 s33Var = this.V;
        hr1 hr1Var = hr1.U;
        int i2 = 1;
        switch (i) {
            case 0:
                if (rp1Var instanceof tg1) {
                    tg1Var = (tg1) rp1Var;
                    int i3 = tg1Var.Y;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        tg1Var.Y = i3 - Integer.MIN_VALUE;
                    } else {
                        tg1Var = new tg1(this, rp1Var);
                    }
                } else {
                    tg1Var = new tg1(this, rp1Var);
                }
                Object obj = tg1Var.X;
                int i4 = tg1Var.Y;
                if (i4 == 0) {
                    fy9.e(obj);
                    vg1 vg1Var = new vg1(u13Var, fh1Var, 0);
                    tg1Var.Y = 1;
                    return s33Var.a(vg1Var, tg1Var) == hr1Var ? hr1Var : mm7Var;
                }
                if (i4 == 1) {
                    fy9.e(obj);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 1:
                if (rp1Var instanceof xg1) {
                    xg1Var = (xg1) rp1Var;
                    int i5 = xg1Var.Y;
                    if ((i5 & Integer.MIN_VALUE) != 0) {
                        xg1Var.Y = i5 - Integer.MIN_VALUE;
                    } else {
                        xg1Var = new xg1(this, rp1Var);
                    }
                } else {
                    xg1Var = new xg1(this, rp1Var);
                }
                Object obj2 = xg1Var.X;
                int i6 = xg1Var.Y;
                if (i6 == 0) {
                    fy9.e(obj2);
                    vg1 vg1Var2 = new vg1(u13Var, fh1Var, i2);
                    xg1Var.Y = 1;
                    return s33Var.a(vg1Var2, xg1Var) == hr1Var ? hr1Var : mm7Var;
                }
                if (i6 == 1) {
                    fy9.e(obj2);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 2:
                if (rp1Var instanceof zg1) {
                    zg1Var = (zg1) rp1Var;
                    int i7 = zg1Var.Y;
                    if ((i7 & Integer.MIN_VALUE) != 0) {
                        zg1Var.Y = i7 - Integer.MIN_VALUE;
                    } else {
                        zg1Var = new zg1(this, rp1Var);
                    }
                } else {
                    zg1Var = new zg1(this, rp1Var);
                }
                Object obj3 = zg1Var.X;
                int i8 = zg1Var.Y;
                if (i8 == 0) {
                    fy9.e(obj3);
                    vg1 vg1Var3 = new vg1(u13Var, fh1Var, 2);
                    zg1Var.Y = 1;
                    return s33Var.a(vg1Var3, zg1Var) == hr1Var ? hr1Var : mm7Var;
                }
                if (i8 == 1) {
                    fy9.e(obj3);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                if (rp1Var instanceof bh1) {
                    bh1Var = (bh1) rp1Var;
                    int i9 = bh1Var.Y;
                    if ((i9 & Integer.MIN_VALUE) != 0) {
                        bh1Var.Y = i9 - Integer.MIN_VALUE;
                    } else {
                        bh1Var = new bh1(this, rp1Var);
                    }
                } else {
                    bh1Var = new bh1(this, rp1Var);
                }
                Object obj4 = bh1Var.X;
                int i10 = bh1Var.Y;
                if (i10 == 0) {
                    fy9.e(obj4);
                    vg1 vg1Var4 = new vg1(u13Var, fh1Var, 3);
                    bh1Var.Y = 1;
                    return s33Var.a(vg1Var4, bh1Var) == hr1Var ? hr1Var : mm7Var;
                }
                if (i10 == 1) {
                    fy9.e(obj4);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
