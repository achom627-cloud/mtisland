package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class tg5 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public int Z;
    public final /* synthetic */ ug5 a0;
    public final /* synthetic */ int b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ tg5(ug5 ug5Var, int i, rp1 rp1Var, int i2) {
        super(2, rp1Var);
        this.Y = i2;
        this.a0 = ug5Var;
        this.b0 = i;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        switch (i) {
            case 0:
                return ((tg5) v((rp1) obj2, (xe6) obj)).x(mm7Var);
            case 1:
                return ((tg5) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case 2:
                return ((tg5) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            default:
                return ((tg5) v((rp1) obj2, (gr1) obj)).x(mm7Var);
        }
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        switch (this.Y) {
            case 0:
                return new tg5(this.a0, this.b0, rp1Var, 0);
            case 1:
                return new tg5(this.a0, this.b0, rp1Var, 1);
            case 2:
                return new tg5(this.a0, this.b0, rp1Var, 2);
            default:
                return new tg5(this.a0, this.b0, rp1Var, 3);
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        int i2 = this.b0;
        ug5 ug5Var = this.a0;
        hr1 hr1Var = hr1.U;
        int i3 = 1;
        rp1 rp1Var = null;
        switch (i) {
            case 0:
                int i4 = this.Z;
                if (i4 == 0) {
                    fy9.e(obj);
                    this.Z = 1;
                    if (ug5Var.i(this) == hr1Var) {
                        return hr1Var;
                    }
                } else {
                    if (i4 != 1) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fy9.e(obj);
                }
                ug5Var.t(ug5Var.j(i2), 0.0f, true);
                return mm7Var;
            case 1:
                int i5 = this.Z;
                if (i5 != 0) {
                    if (i5 == 1) {
                        fy9.e(obj);
                        return obj;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                tw0 tw0VarO = a5a.o(new ht1(ug5Var, i2, 3));
                oq0 oq0Var = new oq0(2, 7, null);
                this.Z = 1;
                Object objL = pz9.l(tw0VarO, oq0Var, this);
                return objL == hr1Var ? hr1Var : objL;
            case 2:
                int i6 = this.Z;
                if (i6 == 0) {
                    fy9.e(obj);
                    tg5 tg5Var = new tg5(ug5Var, i2, rp1Var, i3);
                    this.Z = 1;
                    if (i70.h(400L, tg5Var, this) != hr1Var) {
                    }
                    return hr1Var;
                }
                if (i6 != 1) {
                    if (i6 == 2) {
                        fy9.e(obj);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                xy6 xy6VarE = u2a.e(1.0f, 400.0f, null, 4);
                this.Z = 2;
                if (ug5.g(ug5Var, i2, xy6VarE, this, 2) != hr1Var) {
                    return mm7Var;
                }
                return hr1Var;
            default:
                int i7 = this.Z;
                if (i7 == 0) {
                    fy9.e(obj);
                    this.Z = 1;
                    return ug5.g(ug5Var, i2, null, this, 6) == hr1Var ? hr1Var : mm7Var;
                }
                if (i7 == 1) {
                    fy9.e(obj);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
