package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class lx0 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public int Z;
    public /* synthetic */ Object a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lx0(int i, int i2, rp1 rp1Var) {
        super(i, rp1Var);
        this.Y = i2;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        switch (i) {
            case 0:
                return ((lx0) v((rp1) obj2, (u13) obj)).x(mm7Var);
            case 1:
                return ((lx0) v((rp1) obj2, (u13) obj)).x(mm7Var);
            case 2:
                return ((lx0) v((rp1) obj2, (u13) obj)).x(mm7Var);
            case 3:
                return ((lx0) v((rp1) obj2, (bv5) obj)).x(mm7Var);
            default:
                return ((lx0) v((rp1) obj2, (gr1) obj)).x(mm7Var);
        }
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        switch (this.Y) {
            case 0:
                lx0 lx0Var = new lx0(2, 0, rp1Var);
                lx0Var.a0 = obj;
                return lx0Var;
            case 1:
                lx0 lx0Var2 = new lx0(2, 1, rp1Var);
                lx0Var2.a0 = obj;
                return lx0Var2;
            case 2:
                lx0 lx0Var3 = new lx0(2, 2, rp1Var);
                lx0Var3.a0 = obj;
                return lx0Var3;
            case 3:
                lx0 lx0Var4 = new lx0(2, 3, rp1Var);
                lx0Var4.a0 = obj;
                return lx0Var4;
            default:
                lx0 lx0Var5 = new lx0(2, 4, rp1Var);
                lx0Var5.a0 = obj;
                return lx0Var5;
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        gr1 gr1Var;
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        hr1 hr1Var = hr1.U;
        switch (i) {
            case 0:
                u13 u13Var = (u13) this.a0;
                int i2 = this.Z;
                if (i2 != 0) {
                    if (i2 == 1) {
                        fy9.e(obj);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                ch5 ch5Var = new ch5("", "");
                this.a0 = null;
                this.Z = 1;
                return u13Var.b(ch5Var, this) == hr1Var ? hr1Var : mm7Var;
            case 1:
                u13 u13Var2 = (u13) this.a0;
                int i3 = this.Z;
                if (i3 == 0) {
                    fy9.e(obj);
                    this.a0 = null;
                    this.Z = 1;
                    return u13Var2.b("", this) == hr1Var ? hr1Var : mm7Var;
                }
                if (i3 == 1) {
                    fy9.e(obj);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 2:
                u13 u13Var3 = (u13) this.a0;
                int i4 = this.Z;
                if (i4 != 0) {
                    if (i4 == 1) {
                        fy9.e(obj);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                Boolean bool = Boolean.FALSE;
                this.a0 = null;
                this.Z = 1;
                return u13Var3.b(bool, this) == hr1Var ? hr1Var : mm7Var;
            case 3:
                bv5 bv5Var = (bv5) this.a0;
                int i5 = this.Z;
                if (i5 == 0) {
                    fy9.e(obj);
                    bv5Var.setValue(Boolean.TRUE);
                    this.a0 = bv5Var;
                    this.Z = 1;
                    if (u99.b(1500L, this) == hr1Var) {
                        return hr1Var;
                    }
                } else {
                    if (i5 != 1) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fy9.e(obj);
                }
                bv5Var.setValue(Boolean.FALSE);
                return mm7Var;
            default:
                int i6 = this.Z;
                if (i6 == 0) {
                    fy9.e(obj);
                    gr1Var = (gr1) this.a0;
                } else {
                    if (i6 != 1) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    gr1Var = (gr1) this.a0;
                    fy9.e(obj);
                }
                while (u6a.g(gr1Var.g())) {
                    ib4 ib4Var = new ib4(5);
                    this.a0 = gr1Var;
                    this.Z = 1;
                    xq1 xq1Var = this.V;
                    xq1Var.getClass();
                    if (op8.b(xq1Var).a(ib4Var, this) == hr1Var) {
                        return hr1Var;
                    }
                }
                return mm7Var;
        }
    }
}
