package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class hg5 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public int Z;
    public final /* synthetic */ ug5 a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hg5(ug5 ug5Var, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.a0 = ug5Var;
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
            case 1:
                break;
        }
        return ((hg5) v(rp1Var, gr1Var)).x(mm7Var);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        switch (this.Y) {
            case 0:
                return new hg5(this.a0, rp1Var, 0);
            case 1:
                return new hg5(this.a0, rp1Var, 1);
            default:
                return new hg5(this.a0, rp1Var, 2);
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        Object objG;
        Object objG2;
        int i = this.Y;
        ug5 ug5Var = this.a0;
        hr1 hr1Var = hr1.U;
        mm7 mm7Var = mm7.a;
        switch (i) {
            case 0:
                int i2 = this.Z;
                if (i2 == 0) {
                    fy9.e(obj);
                    this.Z = 1;
                    vg5 vg5Var = wg5.a;
                    if (ug5Var.k() - 1 < 0 || (objG = ug5.g(ug5Var, ug5Var.k() - 1, null, this, 6)) != hr1Var) {
                        objG = mm7Var;
                    }
                    if (objG == hr1Var) {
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
            case 1:
                int i3 = this.Z;
                if (i3 == 0) {
                    fy9.e(obj);
                    this.Z = 1;
                    vg5 vg5Var2 = wg5.a;
                    if (ug5Var.k() + 1 >= ug5Var.m() || (objG2 = ug5.g(ug5Var, ug5Var.k() + 1, null, this, 6)) != hr1Var) {
                        objG2 = mm7Var;
                    }
                    if (objG2 == hr1Var) {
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
            default:
                int i4 = this.Z;
                if (i4 == 0) {
                    fy9.e(obj);
                    this.Z = 1;
                    ai aiVar = new ai(2, 4, null);
                    ug5Var.getClass();
                    Object objR = ug5.r(ug5Var, vy4.U, aiVar, this);
                    if (objR != hr1Var) {
                        objR = mm7Var;
                    }
                    if (objR == hr1Var) {
                        return hr1Var;
                    }
                } else {
                    if (i4 != 1) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fy9.e(obj);
                }
                return mm7Var;
        }
    }
}
