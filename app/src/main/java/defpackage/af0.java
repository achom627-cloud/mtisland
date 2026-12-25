package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class af0 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public int Z;
    public final /* synthetic */ cf0 a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ af0(cf0 cf0Var, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.a0 = cf0Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.Y;
        hr1 hr1Var = hr1.U;
        mm7 mm7Var = mm7.a;
        gr1 gr1Var = (gr1) obj;
        rp1 rp1Var = (rp1) obj2;
        switch (i) {
            case 0:
                ((af0) v(rp1Var, gr1Var)).x(mm7Var);
                return hr1Var;
            case 1:
                ((af0) v(rp1Var, gr1Var)).x(mm7Var);
                return hr1Var;
            default:
                return ((af0) v(rp1Var, gr1Var)).x(mm7Var);
        }
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        cf0 cf0Var = this.a0;
        switch (i) {
            case 0:
                return new af0(cf0Var, rp1Var, 0);
            case 1:
                return new af0(cf0Var, rp1Var, 1);
            default:
                return new af0(cf0Var, rp1Var, 2);
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        cv7 cv7Var;
        m11 m11Var;
        Object objA;
        int i = 1;
        switch (this.Y) {
            case 0:
                hr1 hr1Var = hr1.U;
                int i2 = this.Z;
                if (i2 == 0) {
                    fy9.e(obj);
                    cf0 cf0Var = this.a0;
                    g06 g06Var = cf0Var.g.a0;
                    ze0 ze0Var = new ze0(cf0Var, 0);
                    this.Z = 1;
                    if (g06Var.U.a(ze0Var, this) == hr1Var) {
                        return hr1Var;
                    }
                } else {
                    if (i2 != 1) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fy9.e(obj);
                }
                ev2.q();
                return null;
            case 1:
                hr1 hr1Var2 = hr1.U;
                int i3 = this.Z;
                if (i3 == 0) {
                    fy9.e(obj);
                    cf0 cf0Var2 = this.a0;
                    e06 e06Var = cf0Var2.g.c0;
                    ze0 ze0Var2 = new ze0(cf0Var2, i);
                    this.Z = 1;
                    if (e06Var.U.a(ze0Var2, this) == hr1Var2) {
                        return hr1Var2;
                    }
                } else {
                    if (i3 != 1) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fy9.e(obj);
                }
                ev2.q();
                return null;
            default:
                hr1 hr1Var3 = hr1.U;
                int i4 = this.Z;
                if (i4 == 0) {
                    fy9.e(obj);
                    cf0 cf0Var3 = this.a0;
                    this.Z = 1;
                    j26 j26Var = new j26();
                    synchronized (cf0Var3.q) {
                        cv7Var = cf0Var3.y;
                        m11Var = cf0Var3.z;
                        j26Var.U = m11Var;
                    }
                    if (cv7Var == null || m11Var == null || (objA = cv7Var.i.a(new gr(3, j26Var, cf0Var3), this)) != hr1Var3) {
                        objA = mm7.a;
                    }
                    if (objA == hr1Var3) {
                        return hr1Var3;
                    }
                } else {
                    if (i4 != 1) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fy9.e(obj);
                }
                return mm7.a;
        }
    }
}
