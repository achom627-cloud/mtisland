package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class cv0 implements t13 {
    public final /* synthetic */ int U;
    public final /* synthetic */ t13[] V;

    public /* synthetic */ cv0(t13[] t13VarArr, int i) {
        this.U = i;
        this.V = t13VarArr;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0062  */
    /* JADX WARN: Code duplicated, block: B:39:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:9:0x0023  */
    @Override // defpackage.t13
    public final Object a(u13 u13Var, rp1 rp1Var) {
        zu0 zu0Var;
        sg1 sg1Var;
        yw4 yw4Var;
        int i = this.U;
        mm7 mm7Var = mm7.a;
        int i2 = 3;
        t13[] t13VarArr = this.V;
        hr1 hr1Var = hr1.U;
        int i3 = 1;
        rp1 rp1Var2 = null;
        switch (i) {
            case 0:
                if (rp1Var instanceof zu0) {
                    zu0Var = (zu0) rp1Var;
                    int i4 = zu0Var.Y;
                    if ((i4 & Integer.MIN_VALUE) != 0) {
                        zu0Var.Y = i4 - Integer.MIN_VALUE;
                    } else {
                        zu0Var = new zu0(this, rp1Var);
                    }
                } else {
                    zu0Var = new zu0(this, rp1Var);
                }
                Object obj = zu0Var.X;
                int i5 = zu0Var.Y;
                if (i5 != 0) {
                    if (i5 == 1) {
                        fy9.e(obj);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                av0 av0Var = new av0(t13VarArr, 0);
                bv0 bv0Var = new bv0(i2, 0, rp1Var2);
                zu0Var.Y = 1;
                return o19.a(zu0Var, u13Var, av0Var, bv0Var, t13VarArr) == hr1Var ? hr1Var : mm7Var;
            case 1:
                if (rp1Var instanceof sg1) {
                    sg1Var = (sg1) rp1Var;
                    int i6 = sg1Var.Y;
                    if ((i6 & Integer.MIN_VALUE) != 0) {
                        sg1Var.Y = i6 - Integer.MIN_VALUE;
                    } else {
                        sg1Var = new sg1(this, rp1Var);
                    }
                } else {
                    sg1Var = new sg1(this, rp1Var);
                }
                Object obj2 = sg1Var.X;
                int i7 = sg1Var.Y;
                if (i7 != 0) {
                    if (i7 == 1) {
                        fy9.e(obj2);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj2);
                av0 av0Var2 = new av0(t13VarArr, 1);
                bv0 bv0Var2 = new bv0(i2, i3, rp1Var2);
                sg1Var.Y = 1;
                return o19.a(sg1Var, u13Var, av0Var2, bv0Var2, t13VarArr) == hr1Var ? hr1Var : mm7Var;
            default:
                if (rp1Var instanceof yw4) {
                    yw4Var = (yw4) rp1Var;
                    int i8 = yw4Var.Y;
                    if ((i8 & Integer.MIN_VALUE) != 0) {
                        yw4Var.Y = i8 - Integer.MIN_VALUE;
                    } else {
                        yw4Var = new yw4(this, rp1Var);
                    }
                } else {
                    yw4Var = new yw4(this, rp1Var);
                }
                Object obj3 = yw4Var.X;
                int i9 = yw4Var.Y;
                if (i9 != 0) {
                    if (i9 == 1) {
                        fy9.e(obj3);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj3);
                av0 av0Var3 = new av0(t13VarArr, 2);
                bv0 bv0Var3 = new bv0(i2, 2, rp1Var2);
                yw4Var.Y = 1;
                return o19.a(yw4Var, u13Var, av0Var3, bv0Var3, t13VarArr) == hr1Var ? hr1Var : mm7Var;
        }
    }
}
