package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class x72 implements t13 {
    public final /* synthetic */ int U;
    public final /* synthetic */ t13 V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ Object X;

    public x72(Object obj, t13 t13Var, o93 o93Var) {
        this.U = 1;
        this.W = obj;
        this.V = t13Var;
        this.X = o93Var;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0048  */
    /* JADX WARN: Code duplicated, block: B:33:0x00aa  */
    @Override // defpackage.t13
    public final Object a(u13 u13Var, rp1 rp1Var) {
        v72 v72Var;
        f33 f33Var;
        j26 j26VarJ;
        u13 u13Var2 = u13Var;
        int i = this.U;
        int i2 = 0;
        mm7 mm7Var = mm7.a;
        hr1 hr1Var = hr1.U;
        Object obj = this.X;
        Object obj2 = this.W;
        t13 t13Var = this.V;
        rp1 rp1Var2 = null;
        switch (i) {
            case 0:
                if (rp1Var instanceof v72) {
                    v72Var = (v72) rp1Var;
                    int i3 = v72Var.Y;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        v72Var.Y = i3 - Integer.MIN_VALUE;
                    } else {
                        v72Var = new v72(this, rp1Var);
                    }
                } else {
                    v72Var = new v72(this, rp1Var);
                }
                Object obj3 = v72Var.X;
                int i4 = v72Var.Y;
                if (i4 == 0) {
                    fy9.e(obj3);
                    gr grVar = new gr(u13Var2, (c82) obj2, (String) obj);
                    v72Var.Y = 1;
                    return t13Var.a(grVar, v72Var) == hr1Var ? hr1Var : mm7Var;
                }
                if (i4 == 1) {
                    fy9.e(obj3);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 1:
                if (rp1Var instanceof f33) {
                    f33Var = (f33) rp1Var;
                    int i5 = f33Var.Y;
                    if ((i5 & Integer.MIN_VALUE) != 0) {
                        f33Var.Y = i5 - Integer.MIN_VALUE;
                    } else {
                        f33Var = new f33(this, rp1Var);
                    }
                } else {
                    f33Var = new f33(this, rp1Var);
                }
                Object obj4 = f33Var.X;
                int i6 = f33Var.Y;
                if (i6 == 0) {
                    j26VarJ = kq5.j(obj4);
                    j26VarJ.U = obj2;
                    f33Var.a0 = u13Var2;
                    f33Var.b0 = j26VarJ;
                    f33Var.c0 = 0;
                    f33Var.Y = 1;
                    if (u13Var2.b(obj2, f33Var) != hr1Var) {
                    }
                    return hr1Var;
                }
                if (i6 != 1) {
                    if (i6 == 2) {
                        fy9.e(obj4);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                i2 = f33Var.c0;
                j26 j26Var = f33Var.b0;
                u13 u13Var3 = f33Var.a0;
                fy9.e(obj4);
                j26VarJ = j26Var;
                u13Var2 = u13Var3;
                hl hlVar = new hl(7, j26VarJ, (o93) obj, u13Var2);
                f33Var.a0 = null;
                f33Var.b0 = null;
                f33Var.c0 = i2;
                f33Var.Y = 2;
                if (t13Var.a(hlVar, f33Var) != hr1Var) {
                    return mm7Var;
                }
                return hr1Var;
            default:
                Object objA = o19.a(rp1Var, u13Var2, px.b0, new t23((o93) obj, rp1Var2, 4), new t13[]{t13Var, (t13) obj2});
                return objA == hr1Var ? objA : mm7Var;
        }
    }

    public /* synthetic */ x72(t13 t13Var, Object obj, Object obj2, int i) {
        this.U = i;
        this.V = t13Var;
        this.W = obj;
        this.X = obj2;
    }
}
