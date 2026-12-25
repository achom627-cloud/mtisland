package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class vz1 implements t13 {
    public final /* synthetic */ int U;
    public final /* synthetic */ t13 V;
    public final /* synthetic */ d12 W;

    public /* synthetic */ vz1(t13 t13Var, d12 d12Var, int i) {
        this.U = i;
        this.V = t13Var;
        this.W = d12Var;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x005e  */
    /* JADX WARN: Code duplicated, block: B:39:0x0097  */
    /* JADX WARN: Code duplicated, block: B:9:0x0024  */
    @Override // defpackage.t13
    public final Object a(u13 u13Var, rp1 rp1Var) {
        sz1 sz1Var;
        wz1 wz1Var;
        yz1 yz1Var;
        int i = this.U;
        mm7 mm7Var = mm7.a;
        d12 d12Var = this.W;
        t13 t13Var = this.V;
        hr1 hr1Var = hr1.U;
        int i2 = 1;
        switch (i) {
            case 0:
                if (rp1Var instanceof sz1) {
                    sz1Var = (sz1) rp1Var;
                    int i3 = sz1Var.Y;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        sz1Var.Y = i3 - Integer.MIN_VALUE;
                    } else {
                        sz1Var = new sz1(this, rp1Var);
                    }
                } else {
                    sz1Var = new sz1(this, rp1Var);
                }
                Object obj = sz1Var.X;
                int i4 = sz1Var.Y;
                if (i4 == 0) {
                    fy9.e(obj);
                    uz1 uz1Var = new uz1(u13Var, d12Var, 0);
                    sz1Var.Y = 1;
                    return t13Var.a(uz1Var, sz1Var) == hr1Var ? hr1Var : mm7Var;
                }
                if (i4 == 1) {
                    fy9.e(obj);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 1:
                if (rp1Var instanceof wz1) {
                    wz1Var = (wz1) rp1Var;
                    int i5 = wz1Var.Y;
                    if ((i5 & Integer.MIN_VALUE) != 0) {
                        wz1Var.Y = i5 - Integer.MIN_VALUE;
                    } else {
                        wz1Var = new wz1(this, rp1Var);
                    }
                } else {
                    wz1Var = new wz1(this, rp1Var);
                }
                Object obj2 = wz1Var.X;
                int i6 = wz1Var.Y;
                if (i6 == 0) {
                    fy9.e(obj2);
                    uz1 uz1Var2 = new uz1(u13Var, d12Var, i2);
                    wz1Var.Y = 1;
                    return t13Var.a(uz1Var2, wz1Var) == hr1Var ? hr1Var : mm7Var;
                }
                if (i6 == 1) {
                    fy9.e(obj2);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                if (rp1Var instanceof yz1) {
                    yz1Var = (yz1) rp1Var;
                    int i7 = yz1Var.Y;
                    if ((i7 & Integer.MIN_VALUE) != 0) {
                        yz1Var.Y = i7 - Integer.MIN_VALUE;
                    } else {
                        yz1Var = new yz1(this, rp1Var);
                    }
                } else {
                    yz1Var = new yz1(this, rp1Var);
                }
                Object obj3 = yz1Var.X;
                int i8 = yz1Var.Y;
                if (i8 == 0) {
                    fy9.e(obj3);
                    uz1 uz1Var3 = new uz1(u13Var, d12Var, 2);
                    yz1Var.Y = 1;
                    return t13Var.a(uz1Var3, yz1Var) == hr1Var ? hr1Var : mm7Var;
                }
                if (i8 == 1) {
                    fy9.e(obj3);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
