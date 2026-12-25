package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class u extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public int Z;
    public final /* synthetic */ w a0;
    public final /* synthetic */ us5 b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ u(w wVar, us5 us5Var, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.a0 = wVar;
        this.b0 = us5Var;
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
            case 2:
                break;
        }
        return ((u) v(rp1Var, gr1Var)).x(mm7Var);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        us5 us5Var = this.b0;
        w wVar = this.a0;
        switch (i) {
            case 0:
                return new u(wVar, us5Var, rp1Var, 0);
            case 1:
                return new u(wVar, us5Var, rp1Var, 1);
            case 2:
                return new u(wVar, us5Var, rp1Var, 2);
            default:
                return new u(wVar, us5Var, rp1Var, 3);
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        us5 us5Var = this.b0;
        w wVar = this.a0;
        hr1 hr1Var = hr1.U;
        switch (i) {
            case 0:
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
                nx4 nx4Var = wVar.k0;
                if (nx4Var == null) {
                    return mm7Var;
                }
                ts5 ts5Var = new ts5(us5Var);
                this.Z = 1;
                return nx4Var.a(ts5Var, this) == hr1Var ? hr1Var : mm7Var;
            case 1:
                int i3 = this.Z;
                if (i3 != 0) {
                    if (i3 == 1) {
                        fy9.e(obj);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                nx4 nx4Var2 = wVar.k0;
                if (nx4Var2 == null) {
                    return mm7Var;
                }
                ts5 ts5Var2 = new ts5(us5Var);
                this.Z = 1;
                return nx4Var2.a(ts5Var2, this) == hr1Var ? hr1Var : mm7Var;
            case 2:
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
                nx4 nx4Var3 = wVar.k0;
                if (nx4Var3 == null) {
                    return mm7Var;
                }
                this.Z = 1;
                return nx4Var3.a(us5Var, this) == hr1Var ? hr1Var : mm7Var;
            default:
                int i5 = this.Z;
                if (i5 != 0) {
                    if (i5 == 1) {
                        fy9.e(obj);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                nx4 nx4Var4 = wVar.k0;
                if (nx4Var4 == null) {
                    return mm7Var;
                }
                vs5 vs5Var = new vs5(us5Var);
                this.Z = 1;
                return nx4Var4.a(vs5Var, this) == hr1Var ? hr1Var : mm7Var;
        }
    }
}
