package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ge6 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public int Z;
    public final /* synthetic */ boolean a0;
    public final /* synthetic */ oy4 b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ge6(boolean z, oy4 oy4Var, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.a0 = z;
        this.b0 = oy4Var;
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
        return ((ge6) v(rp1Var, gr1Var)).x(mm7Var);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        switch (this.Y) {
            case 0:
                return new ge6(this.a0, this.b0, rp1Var, 0);
            default:
                return new ge6(this.a0, this.b0, rp1Var, 1);
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        oy4 oy4Var = this.b0;
        hr1 hr1Var = hr1.U;
        boolean z = this.a0;
        switch (i) {
            case 0:
                int i2 = this.Z;
                if (i2 == 0) {
                    fy9.e(obj);
                    if (!z) {
                        return mm7Var;
                    }
                    ib4 ib4Var = new ib4(5);
                    this.Z = 1;
                    xq1 xq1Var = this.V;
                    xq1Var.getClass();
                    if (op8.b(xq1Var).a(ib4Var, this) == hr1Var) {
                        return hr1Var;
                    }
                } else {
                    if (i2 != 1) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fy9.e(obj);
                }
                xy6 xy6Var = ie6.a;
                oy4Var.setValue(Boolean.TRUE);
                return mm7Var;
            default:
                int i3 = this.Z;
                if (i3 == 0) {
                    fy9.e(obj);
                    if (!z) {
                        this.Z = 1;
                        if (u99.b(1700L, this) == hr1Var) {
                            return hr1Var;
                        }
                    }
                } else {
                    if (i3 != 1) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fy9.e(obj);
                }
                oy4Var.setValue(Boolean.valueOf(z));
                return mm7Var;
        }
    }
}
