package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class tn0 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public int Z;
    public /* synthetic */ Object a0;
    public final /* synthetic */ xl b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ tn0(xl xlVar, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.b0 = xlVar;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        gr1 gr1Var = (gr1) obj;
        rp1 rp1Var = (rp1) obj2;
        switch (i) {
            case 0:
                break;
        }
        return ((tn0) v(rp1Var, gr1Var)).x(mm7Var);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        xl xlVar = this.b0;
        switch (i) {
            case 0:
                tn0 tn0Var = new tn0(xlVar, rp1Var, 0);
                tn0Var.a0 = obj;
                return tn0Var;
            default:
                tn0 tn0Var2 = new tn0(xlVar, rp1Var, 1);
                tn0Var2.a0 = obj;
                return tn0Var2;
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        xl xlVar = this.b0;
        hr1 hr1Var = hr1.U;
        mm7 mm7Var = mm7.a;
        switch (i) {
            case 0:
                gr1 gr1Var = (gr1) this.a0;
                int i2 = this.Z;
                if (i2 == 0) {
                    fy9.e(obj);
                    this.a0 = null;
                    this.Z = 1;
                    ei1 ei1Var = new ei1();
                    ro0.g(gr1Var, xlVar, null, new o8(14, ei1Var));
                    Object objK = ei1Var.k(this);
                    if (objK != hr1Var) {
                        objK = mm7Var;
                    }
                    if (objK == hr1Var) {
                        return hr1Var;
                    }
                } else {
                    if (i2 != 1) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fy9.e(obj);
                }
                return mm7Var;
            default:
                gr1 gr1Var2 = (gr1) this.a0;
                int i3 = this.Z;
                if (i3 == 0) {
                    fy9.e(obj);
                    this.a0 = null;
                    this.Z = 1;
                    ei1 ei1Var2 = new ei1();
                    ro0.e(gr1Var2, xlVar, new e4(20), new o8(14, ei1Var2));
                    Object objK2 = ei1Var2.k(this);
                    if (objK2 != hr1Var) {
                        objK2 = mm7Var;
                    }
                    if (objK2 == hr1Var) {
                        return hr1Var;
                    }
                } else {
                    if (i3 != 1) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fy9.e(obj);
                }
                return mm7Var;
        }
    }
}
