package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class c32 implements t13 {
    public final /* synthetic */ int U;
    public final /* synthetic */ t13 V;
    public final /* synthetic */ g32 W;

    public /* synthetic */ c32(t13 t13Var, g32 g32Var, int i) {
        this.U = i;
        this.V = t13Var;
        this.W = g32Var;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x005d  */
    /* JADX WARN: Code duplicated, block: B:9:0x0024  */
    @Override // defpackage.t13
    public final Object a(u13 u13Var, rp1 rp1Var) {
        z22 z22Var;
        d32 d32Var;
        int i = this.U;
        mm7 mm7Var = mm7.a;
        g32 g32Var = this.W;
        t13 t13Var = this.V;
        hr1 hr1Var = hr1.U;
        switch (i) {
            case 0:
                if (rp1Var instanceof z22) {
                    z22Var = (z22) rp1Var;
                    int i2 = z22Var.Y;
                    if ((i2 & Integer.MIN_VALUE) != 0) {
                        z22Var.Y = i2 - Integer.MIN_VALUE;
                    } else {
                        z22Var = new z22(this, rp1Var);
                    }
                } else {
                    z22Var = new z22(this, rp1Var);
                }
                Object obj = z22Var.X;
                int i3 = z22Var.Y;
                if (i3 == 0) {
                    fy9.e(obj);
                    b32 b32Var = new b32(u13Var, g32Var, 0);
                    z22Var.Y = 1;
                    return t13Var.a(b32Var, z22Var) == hr1Var ? hr1Var : mm7Var;
                }
                if (i3 == 1) {
                    fy9.e(obj);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                if (rp1Var instanceof d32) {
                    d32Var = (d32) rp1Var;
                    int i4 = d32Var.Y;
                    if ((i4 & Integer.MIN_VALUE) != 0) {
                        d32Var.Y = i4 - Integer.MIN_VALUE;
                    } else {
                        d32Var = new d32(this, rp1Var);
                    }
                } else {
                    d32Var = new d32(this, rp1Var);
                }
                Object obj2 = d32Var.X;
                int i5 = d32Var.Y;
                if (i5 == 0) {
                    fy9.e(obj2);
                    b32 b32Var2 = new b32(u13Var, g32Var, 1);
                    d32Var.Y = 1;
                    return t13Var.a(b32Var2, d32Var) == hr1Var ? hr1Var : mm7Var;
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
