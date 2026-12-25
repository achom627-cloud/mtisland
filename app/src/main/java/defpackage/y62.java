package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class y62 implements u13 {
    public final /* synthetic */ int U;
    public final /* synthetic */ u13 V;
    public final /* synthetic */ j21 W;

    public /* synthetic */ y62(u13 u13Var, j21 j21Var, int i) {
        this.U = i;
        this.V = u13Var;
        this.W = j21Var;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0065  */
    /* JADX WARN: Code duplicated, block: B:38:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:39:0x00af  */
    /* JADX WARN: Code duplicated, block: B:42:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:52:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:9:0x0028  */
    @Override // defpackage.u13
    public final Object b(Object obj, rp1 rp1Var) {
        x62 x62Var;
        vc3 vc3Var;
        xc3 xc3Var;
        vw4 vw4Var;
        int i = this.U;
        mm7 mm7Var = mm7.a;
        j21 j21Var = this.W;
        u13 u13Var = this.V;
        hr1 hr1Var = hr1.U;
        Object obj2 = null;
        switch (i) {
            case 0:
                if (rp1Var instanceof x62) {
                    x62Var = (x62) rp1Var;
                    int i2 = x62Var.Y;
                    if ((i2 & Integer.MIN_VALUE) != 0) {
                        x62Var.Y = i2 - Integer.MIN_VALUE;
                    } else {
                        x62Var = new x62(this, rp1Var);
                    }
                } else {
                    x62Var = new x62(this, rp1Var);
                }
                Object obj3 = x62Var.X;
                int i3 = x62Var.Y;
                if (i3 != 0) {
                    if (i3 == 1) {
                        fy9.e(obj3);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj3);
                vy3 vy3VarW = ((v9) obj).w();
                vy3VarW.getClass();
                for (Object obj4 : vy3VarW) {
                    vc3 vc3Var2 = (vc3) obj4;
                    vc3Var2.getClass();
                    if (e58.h(vc3Var2).b == j21Var) {
                        obj2 = obj4;
                        vc3Var = (vc3) obj2;
                        if (vc3Var != null) {
                            xc3Var = e58.h(vc3Var);
                        } else {
                            xc3Var = new xc3(false, this.W, 0, null, null, null, null, 67108861);
                        }
                        x62Var.Y = 1;
                        if (u13Var.b(xc3Var, x62Var) == hr1Var) {
                            return hr1Var;
                        }
                        return mm7Var;
                    }
                }
                vc3Var = (vc3) obj2;
                if (vc3Var != null) {
                    xc3Var = e58.h(vc3Var);
                } else {
                    xc3Var = new xc3(false, this.W, 0, null, null, null, null, 67108861);
                }
                x62Var.Y = 1;
                if (u13Var.b(xc3Var, x62Var) == hr1Var) {
                    return hr1Var;
                }
                return mm7Var;
            default:
                if (rp1Var instanceof vw4) {
                    vw4Var = (vw4) rp1Var;
                    int i4 = vw4Var.Y;
                    if ((i4 & Integer.MIN_VALUE) != 0) {
                        vw4Var.Y = i4 - Integer.MIN_VALUE;
                    } else {
                        vw4Var = new vw4(this, rp1Var);
                    }
                } else {
                    vw4Var = new vw4(this, rp1Var);
                }
                Object obj5 = vw4Var.X;
                int i5 = vw4Var.Y;
                if (i5 == 0) {
                    fy9.e(obj5);
                    ch5 ch5Var = new ch5(j21Var, (xc3) obj);
                    vw4Var.Y = 1;
                    return u13Var.b(ch5Var, vw4Var) == hr1Var ? hr1Var : mm7Var;
                }
                if (i5 == 1) {
                    fy9.e(obj5);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
