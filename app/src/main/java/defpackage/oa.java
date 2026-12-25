package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class oa implements u13 {
    public final /* synthetic */ int U;
    public final /* synthetic */ j26 V;
    public final /* synthetic */ gr1 W;
    public final /* synthetic */ n93 X;

    public /* synthetic */ oa(j26 j26Var, gr1 gr1Var, n93 n93Var, int i) {
        this.U = i;
        this.V = j26Var;
        this.W = gr1Var;
        this.X = n93Var;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0087  */
    /* JADX WARN: Code duplicated, block: B:9:0x002a  */
    @Override // defpackage.u13
    public final Object b(Object obj, rp1 rp1Var) {
        ma maVar;
        na naVar;
        Object obj2 = obj;
        int i = this.U;
        mm7 mm7Var = mm7.a;
        jr1 jr1Var = jr1.X;
        hr1 hr1Var = hr1.U;
        j26 j26Var = this.V;
        switch (i) {
            case 0:
                if (rp1Var instanceof ma) {
                    maVar = (ma) rp1Var;
                    int i2 = maVar.a0;
                    if ((i2 & Integer.MIN_VALUE) != 0) {
                        maVar.a0 = i2 - Integer.MIN_VALUE;
                    } else {
                        maVar = new ma(this, rp1Var);
                    }
                } else {
                    maVar = new ma(this, rp1Var);
                }
                Object obj3 = maVar.Y;
                int i3 = maVar.a0;
                if (i3 == 0) {
                    fy9.e(obj3);
                    t04 t04Var = (t04) j26Var.U;
                    if (t04Var != null) {
                        t04Var.m(new aa());
                        maVar.X = obj2;
                        maVar.a0 = 1;
                        if (t04Var.s0(maVar) == hr1Var) {
                            return hr1Var;
                        }
                    }
                } else {
                    if (i3 != 1) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    obj2 = maVar.X;
                    fy9.e(obj3);
                }
                n93 n93Var = this.X;
                gr1 gr1Var = this.W;
                j26Var.U = t7a.e(gr1Var, null, jr1Var, new la(n93Var, obj2, gr1Var, null, 0), 1);
                return mm7Var;
            default:
                if (rp1Var instanceof na) {
                    naVar = (na) rp1Var;
                    int i4 = naVar.a0;
                    if ((i4 & Integer.MIN_VALUE) != 0) {
                        naVar.a0 = i4 - Integer.MIN_VALUE;
                    } else {
                        naVar = new na(this, rp1Var);
                    }
                } else {
                    naVar = new na(this, rp1Var);
                }
                Object obj4 = naVar.Y;
                int i5 = naVar.a0;
                if (i5 == 0) {
                    fy9.e(obj4);
                    t04 t04Var2 = (t04) j26Var.U;
                    if (t04Var2 != null) {
                        t04Var2.m(new ba());
                        naVar.X = obj2;
                        naVar.a0 = 1;
                        if (t04Var2.s0(naVar) == hr1Var) {
                            return hr1Var;
                        }
                    }
                } else {
                    if (i5 != 1) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    obj2 = naVar.X;
                    fy9.e(obj4);
                }
                n93 n93Var2 = this.X;
                gr1 gr1Var2 = this.W;
                j26Var.U = t7a.e(gr1Var2, null, jr1Var, new la(n93Var2, obj2, gr1Var2, null, 1), 1);
                return mm7Var;
        }
    }
}
